package com.snowy.inject;

import java.io.File;
import java.lang.management.ManagementFactory;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.List;

final class Attach {
   private static Class<?> vmClass;
   private static Class<?> descriptorClass;

   private Attach() {
   }

   static synchronized void ensureAvailable() {
      if (vmClass == null) {
         try {
            vmClass = Class.forName("com.sun.tools.attach.VirtualMachine");
         } catch (ClassNotFoundException notBuiltIn) {
            File toolsJar = findToolsJar();
            if (toolsJar == null) {
               throw new IllegalStateException(
                  "This Java cannot attach to other JVMs. Run the loader with a JDK (any Java 11+, or a Java 8 JDK with tools.jar)."
               );
            }

            try {
               addToSystemClassLoader(toolsJar);
               vmClass = Class.forName("com.sun.tools.attach.VirtualMachine");
            } catch (Exception e) {
               throw new IllegalStateException("Could not load the Attach API from " + toolsJar + ": " + e);
            }
         }

         try {
            descriptorClass = Class.forName("com.sun.tools.attach.VirtualMachineDescriptor");
         } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Attach API is incomplete: " + e);
         }
      }
   }

   static List<Attach.Vm> list() {
      ensureAvailable();

      try {
         Method listMethod = vmClass.getMethod("list");
         Method id = descriptorClass.getMethod("id");
         Method displayName = descriptorClass.getMethod("displayName");
         List<?> descriptors = (List<?>)listMethod.invoke(null);
         List<Attach.Vm> result = new ArrayList<>();

         for (Object descriptor : descriptors) {
            result.add(new Attach.Vm((String)id.invoke(descriptor), (String)displayName.invoke(descriptor)));
         }

         return result;
      } catch (Exception e) {
         throw new IllegalStateException("Could not list running JVMs: " + unwrap(e), e);
      }
   }

   static void loadAgent(String pid, File agentJar, String options) {
      ensureAvailable();
      Object vm = null;

      try {
         Method attach = vmClass.getMethod("attach", String.class);
         Method loadAgent = vmClass.getMethod("loadAgent", String.class, String.class);
         Method detach = vmClass.getMethod("detach");
         vm = attach.invoke(null, pid);
         loadAgent.invoke(vm, agentJar.getPath(), options);
         detach.invoke(vm);
         vm = null;
         return;
      } catch (Exception e) {
         Throwable cause = e instanceof InvocationTargetException && e.getCause() != null ? e.getCause() : e;
         if (!cause.getClass().getSimpleName().equals("AgentLoadException") || !"0".equals(cause.getMessage())) {
            throw new IllegalStateException("Attach failed: " + unwrap(e), e);
         }
      } finally {
         if (vm != null) {
            try {
               vmClass.getMethod("detach").invoke(vm);
            } catch (Exception var14) {
            }
         }
      }
   }

   static String ownPid() {
      String name = ManagementFactory.getRuntimeMXBean().getName();
      int at = name.indexOf(64);
      return at > 0 ? name.substring(0, at) : name;
   }

   private static String unwrap(Exception e) {
      Throwable cause = e instanceof InvocationTargetException && e.getCause() != null ? e.getCause() : e;
      return cause.getClass().getSimpleName() + ": " + cause.getMessage();
   }

   private static File findToolsJar() {
      String home = System.getProperty("java.home");
      if (home == null) {
         return null;
      }

      File javaHome = new File(home);
      File[] tries = new File[]{new File(javaHome, "lib/tools.jar"), new File(javaHome.getParentFile(), "lib/tools.jar")};

      for (File tools : tries) {
         if (tools.isFile()) {
            return tools;
         }
      }

      return null;
   }

   private static void addToSystemClassLoader(File jar) throws Exception {
      ClassLoader system = ClassLoader.getSystemClassLoader();
      if (system instanceof URLClassLoader) {
         Method add = URLClassLoader.class.getDeclaredMethod("addURL", URL.class);
         add.setAccessible(true);
         add.invoke(system, jar.toURI().toURL());
      } else {
         throw new IllegalStateException("Cannot extend the class path on this JVM; run on Java 11+ instead, where the Attach API is built in.");
      }
   }

   static final class Vm {
      final String id;
      final String display;

      Vm(String id, String display) {
         this.id = id;
         this.display = display;
      }
   }
}
