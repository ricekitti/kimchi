package com.snowy.inject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.instrument.Instrumentation;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.net.URL;
import java.nio.file.Path;
import java.util.jar.JarFile;

public final class SnowyInjectAgent {
   private static volatile boolean started;

   private SnowyInjectAgent() {
   }

   public static synchronized void agentmain(String args, Instrumentation inst) {
      start(args, inst);
   }

   public static synchronized void premain(String args, Instrumentation inst) {
      start(args, inst);
   }

   private static void start(String args, Instrumentation inst) {
      InjectLog.session(args);
      if (started) {
         if (!injectAgain(inst, args)) {
            InjectLog.out("[Rice] already injected; ignoring a second attach.");
            InjectLog.failed("Rice is already injected into this Minecraft process.");
         }
      } else {
         started = true;

         try {
            InjectLog.out("[Rice] agent entered; writing status to " + InjectLog.path());
            InjectLog.progress(4, "Rice is in the game");
            ClassLoader gameLoader = findGameLoader(inst);
            if (gameLoader == null) {
               InjectLog.err("[Rice] could not find the game's class loader; is this Minecraft 1.8.9, and has it reached the title screen?");
               InjectLog.failed("Could not find the game - is it 1.8.9, at the title screen?");
               started = false;
               return;
            }

            String flavor = detectFlavor(inst);
            InjectLog.out("[Rice] detected client name set: " + flavor);
            InjectLog.progress(6, "Reading the game");
            InjectLog.progress(7, "Waiting for the title screen");
            if (!waitForReady(gameLoader, flavor)) {
               InjectLog.failed("Minecraft did not reach the title screen within two minutes. Start the game first, then inject again.");
               started = false;
               return;
            }
            File jar = unpackFlavor(flavor);
            addToLoader(gameLoader, jar, inst);
            InjectLog.progress(9, "Loading Rice");
            Class<?> bootstrap = Class.forName("com.snowy.inject.InjectBootstrap", true, gameLoader);
            Method startMethod = bootstrap.getMethod("start", Instrumentation.class, String.class);
            startMethod.invoke(null, inst, args == null ? "" : args);
         } catch (Throwable t) {
            started = false;
            Throwable cause = t.getCause() == null ? t : t.getCause();
            InjectLog.err("[Rice] injection failed: " + t, cause);
            InjectLog.failed("Injection failed: " + cause);
         }
      }
   }

   private static boolean injectAgain(Instrumentation inst, String args) {
      try {
         ClassLoader gameLoader = findGameLoader(inst);
         if (gameLoader == null) {
            return false;
         }

         Class<?> bootstrap = Class.forName("com.snowy.inject.InjectBootstrap", true, gameLoader);
         Object again = bootstrap.getMethod("reinject", Instrumentation.class, String.class).invoke(null, inst, args == null ? "" : args);
         return Boolean.TRUE.equals(again);
      } catch (Throwable t) {
         InjectLog.err("[Rice] could not inject again: " + t, t.getCause() == null ? t : t.getCause());
         return false;
      }
   }

   /** Avoid retransformation while Minecraft and other clients are still bootstrapping. */
   private static boolean waitForReady(ClassLoader loader, String flavor) throws InterruptedException {
      String minecraftName = "notch".equals(flavor) ? "ave" : "net.minecraft.client.Minecraft";
      String getter = "notch".equals(flavor) ? "A" : "ornithe".equals(flavor) ? "m_20213497" : "mcp".equals(flavor) ? "getMinecraft" : "func_71410_x";
      String screenField = "notch".equals(flavor) ? "m" : "ornithe".equals(flavor) ? "f_70816363" : "mcp".equals(flavor) ? "currentScreen" : "field_71462_r";
      String worldField = "notch".equals(flavor) ? "f" : "ornithe".equals(flavor) ? "f_28396371" : "mcp".equals(flavor) ? "theWorld" : "field_71441_e";
      long deadline = System.currentTimeMillis() + 120000L;
      while (System.currentTimeMillis() < deadline) {
         try {
            Class<?> minecraft = Class.forName(minecraftName, false, loader);
            Method method = minecraft.getDeclaredMethod(getter);
            method.setAccessible(true);
            Object game = method.invoke(null);
            if (game != null && (readField(minecraft, game, screenField) != null || readField(minecraft, game, worldField) != null)) {
               InjectLog.out("[Rice] game ready; installing hooks.");
               return true;
            }
         } catch (ReflectiveOperationException | LinkageError ignored) {
            // The game can still be loading or its mapped fields may not be available yet.
         }
         Thread.sleep(250L);
      }
      return false;
   }

   private static Object readField(Class<?> owner, Object instance, String name) throws ReflectiveOperationException {
      Field field = owner.getDeclaredField(name);
      field.setAccessible(true);
      return field.get(instance);
   }

   private static String detectFlavor(Instrumentation inst) {
      for (Class<?> loaded : inst.getAllLoadedClasses()) {
         if (loaded.getName().startsWith("net.minecraft.unmapped.")) {
            return "ornithe";
         }
      }

      for (Class<?> loaded : inst.getAllLoadedClasses()) {
         if (loaded.getName().equals("net.minecraft.client.Minecraft")) {
            for (Method m : loaded.getDeclaredMethods()) {
               if (m.getName().equals("runTick")) {
                  return "mcp";
               }
            }

            return "srg";
         }
      }

      return "notch";
   }

   private static ClassLoader findGameLoader(Instrumentation inst) {
      ClassLoader best = null;

      for (Class<?> loaded : inst.getAllLoadedClasses()) {
         String name = loaded.getName();
         if (name.startsWith("net.minecraft.") && loaded.getClassLoader() != null) {
            if (name.equals("net.minecraft.client.Minecraft")) {
               return loaded.getClassLoader();
            }

            best = loaded.getClassLoader();
         }
      }

      return best;
   }

   private static File unpackFlavor(String flavor) throws Exception {
      String resource = "/flavors/snowy-" + flavor + ".jar";
      InputStream in = SnowyInjectAgent.class.getResourceAsStream(resource);
      if (in == null) {
         throw new IllegalStateException("flavor missing from the injector jar: " + resource);
      }

      File out = File.createTempFile("snowy-" + flavor + "-", ".jar");
      out.deleteOnExit();

      try {
         OutputStream os = new FileOutputStream(out);

         try {
            byte[] buffer = new byte[8192];

            int n;
            while ((n = in.read(buffer)) != -1) {
               os.write(buffer, 0, n);
            }
         } finally {
            os.close();
         }
      } finally {
         in.close();
      }

      return out;
   }

   private static void addToLoader(ClassLoader loader, File jar, Instrumentation inst) throws Exception {
      if (!addViaFabricLauncher(jar)) {
         Method addUrl = findAddUrl(loader.getClass());
         if (addUrl != null) {
            addUrl.setAccessible(true);
            addUrl.invoke(loader, jar.toURI().toURL());
         } else if (loader == ClassLoader.getSystemClassLoader()) {
            inst.appendToSystemClassLoaderSearch(new JarFile(jar));
         } else {
            throw new IllegalStateException(
               "The game's class loader (" + loader.getClass().getName() + ") has no addURL and is not the system loader; cannot make Rice visible to it."
            );
         }
      }
   }

   private static boolean addViaFabricLauncher(File jar) {
      String[] launcherBases = new String[]{"net.fabricmc.loader.impl.launch.FabricLauncherBase", "org.quiltmc.loader.impl.launch.common.QuiltLauncherBase"};

      for (String baseName : launcherBases) {
         Object launcher;
         try {
            Class<?> base = Class.forName(baseName);
            launcher = base.getMethod("getLauncher").invoke(null);
         } catch (ClassNotFoundException notThisLoader) {
            continue;
         } catch (Throwable t) {
            continue;
         }

         if (launcher != null) {
            try {
               Method add = launcher.getClass().getMethod("addToClassPath", Path.class, String[].class);
               add.setAccessible(true);
               add.invoke(launcher, jar.toPath(), new String[0]);
               InjectLog.out("[Rice] added the flavor to the game's Knot class loader (" + baseName + ").");
               return true;
            } catch (Throwable t) {
               InjectLog.err("[Rice] addToClassPath via " + baseName + " failed: " + t, t.getCause() == null ? t : t.getCause());
               return false;
            }
         }
      }

      return false;
   }

   private static Method findAddUrl(Class<?> type) {
      for (Class<?> c = type; c != null; c = c.getSuperclass()) {
         try {
            return c.getDeclaredMethod("addURL", URL.class);
         } catch (NoSuchMethodException var3) {
         }
      }

      return null;
   }
}
