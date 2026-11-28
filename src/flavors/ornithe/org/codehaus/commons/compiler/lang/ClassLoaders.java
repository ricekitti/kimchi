package org.codehaus.commons.compiler.lang;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import org.codehaus.commons.compiler.java8.java.util.function.Consumer;
import org.codehaus.commons.compiler.java9.java.lang.module.ModuleFinder;
import org.codehaus.commons.compiler.java9.java.lang.module.ModuleReference;
import org.codehaus.commons.compiler.util.resource.LocatableResource;
import org.codehaus.commons.compiler.util.resource.Resource;
import org.codehaus.commons.compiler.util.resource.ResourceFinder;
import org.codehaus.commons.nullanalysis.NotNullByDefault;
import org.codehaus.commons.nullanalysis.Nullable;

public final class ClassLoaders {
   public static final ClassLoader CLASSPATH_CLASS_LOADER = ClassLoader.getSystemClassLoader();
   public static final ClassLoader BOOTCLASSPATH_CLASS_LOADER = ClassLoader.getSystemClassLoader().getParent();
   private static final ClassLoaders.SubresourceGetter BOOTCLASSPATH_SUBRESOURCES_OF;

   private ClassLoaders() {
   }

   public static ClassLoader getsResourceAsStream(final ResourceFinder var0, @Nullable ClassLoader var1) {
      return new ClassLoader(var1) {
         @NotNullByDefault(false)
         @Override
         public URL getResource(String var1) {
            URL var2 = super.getResource(var1);
            if (var2 != null) {
               return var2;
            }

            Resource var5 = var0.findResource(var1);
            if (var5 == null) {
               return null;
            }

            if (var5 instanceof LocatableResource) {
               try {
                  return ((LocatableResource)var5).getLocation();
               } catch (IOException var4) {
                  return null;
               }
            } else {
               return null;
            }
         }

         @NotNullByDefault(false)
         @Override
         public InputStream getResourceAsStream(String var1) {
            InputStream var2 = super.getResourceAsStream(var1);
            if (var2 != null) {
               return var2;
            }

            try {
               return var0.findResourceAsStream(var1);
            } catch (IOException var3) {
               return null;
            }
         }
      };
   }

   public static Map<String, URL> getSubresources(@Nullable ClassLoader var0, String var1, boolean var2, boolean var3) throws IOException {
      if (var0 == null) {
         var0 = ClassLoader.getSystemClassLoader();
      }

      assert var0 != null;
      HashMap var4 = new HashMap();

      for (URL var6 : Collections.list(var0.getResources(var1))) {
         var4.putAll(getSubresourcesOf(var6, var1, var2, var3));
      }

      if (!var4.isEmpty()) {
         return var4;
      }

      var4.putAll(getBootclasspathSubresourcesOf(var1, var2, var3));
      return var4;
   }

   private static Map<? extends String, ? extends URL> getBootclasspathSubresourcesOf(String var0, boolean var1, boolean var2) throws IOException {
      return BOOTCLASSPATH_SUBRESOURCES_OF.get(var0, var1, var2);
   }

   public static Map<String, URL> getSubresourcesOf(URL var0, String var1, boolean var2, boolean var3) throws IOException {
      String var4 = var0.getProtocol();
      if ("jar".equalsIgnoreCase(var4)) {
         JarURLConnection var5 = (JarURLConnection)var0.openConnection();
         var5.setUseCaches(false);
         if (!var5.getJarEntry().isDirectory()) {
            return Collections.singletonMap(var1, var0);
         }

         URL var6 = var5.getJarFileURL();
         JarFile var7 = var5.getJarFile();
         Map var8 = getSubresources(var6, var7, var1, var2, var3);
         if (var2) {
            var8.put(var1, var0);
         }

         return var8;
      } else {
         return "file".equalsIgnoreCase(var4) ? getFileResources(var0, var1, var2, var3) : Collections.singletonMap(var1, var0);
      }
   }

   private static Map<String, URL> getSubresources(URL var0, JarFile var1, String var2, boolean var3, boolean var4) {
      HashMap var5 = new HashMap();
      Enumeration var6 = var1.entries();

      while (var6.hasMoreElements()) {
         JarEntry var7 = (JarEntry)var6.nextElement();
         if ((!var7.isDirectory() || var3) && var7.getName().startsWith(var2) && (var4 || var7.getName().indexOf(47, var2.length()) == -1)) {
            URL var8;
            try {
               var8 = new URL("jar", null, var0.toString() + "!/" + var7.getName());
            } catch (MalformedURLException var10) {
               throw new AssertionError(var10);
            }

            var5.put(var7.getName(), var8);
         }
      }

      return var5;
   }

   private static Map<String, URL> getFileResources(URL var0, String var1, boolean var2, boolean var3) {
      File var4 = new File(var0.getFile());
      if (var4.isFile()) {
         return Collections.singletonMap(var1, var0);
      }

      if (var4.isDirectory()) {
         if (!var1.isEmpty() && !var1.endsWith("/")) {
            var1 = var1 + '/';
         }

         HashMap var5 = new HashMap();
         if (var2) {
            var5.put(var1, var0);
         }

         for (File var9 : var4.listFiles()) {
            String var10 = var1 + var9.getName();
            URL var11 = fileUrl(var9);
            if (var3) {
               var5.putAll(getFileResources(var11, var10, var2, var3));
            } else if (var9.isFile()) {
               var5.put(var10, var11);
            }
         }

         return var5;
      } else {
         return Collections.emptyMap();
      }
   }

   private static URL fileUrl(File var0) {
      try {
         return var0.toURI().toURL();
      } catch (MalformedURLException var2) {
         throw new AssertionError(var2);
      }
   }

   static {
      URL var0 = ClassLoader.getSystemClassLoader().getResource("java/lang/Object.class");
      assert var0 != null;
      String var1 = var0.getProtocol();
      if ("jar".equalsIgnoreCase(var1)) {
         final URL var2;
         final JarFile var3;
         try {
            JarURLConnection var4 = (JarURLConnection)var0.openConnection();
            var4.setUseCaches(false);
            var2 = var4.getJarFileURL();
            var3 = var4.getJarFile();
         } catch (IOException var5) {
            throw new AssertionError(var5);
         }

         BOOTCLASSPATH_SUBRESOURCES_OF = new ClassLoaders.SubresourceGetter() {
            @Override
            public Map<? extends String, ? extends URL> get(String var1, boolean var2x, boolean var3x) {
               return ClassLoaders.getSubresources(var2, var3, var1, var2x, var3x);
            }
         };
      } else {
         if (!"jrt".equalsIgnoreCase(var1)) {
            throw new AssertionError("\"java/lang/Object.class\" is not in a \"jar:\" location nor in a \"jrt:\" location");
         }

         final Set var6 = ModuleFinder.ofSystem().findAll();
         BOOTCLASSPATH_SUBRESOURCES_OF = new ClassLoaders.SubresourceGetter() {
            @Override
            public Map<? extends String, ? extends URL> get(final String var1, boolean var2, final boolean var3) throws IOException {
               final HashMap var4 = new HashMap();

               for (ModuleReference var6x : var6) {
                  final URI var7 = var6x.location().get();
                  var6x.open().list().forEach(new Consumer<Object>() {
                     @Override
                     public void accept(Object var1x) {
                        String var2x = (String)var1x;

                        try {
                           this.accept2(var2x);
                        } catch (MalformedURLException var4x) {
                           throw new AssertionError(var4x);
                        }
                     }

                     public void accept2(String var1x) throws MalformedURLException {
                        if (!"module-info.class".equals(var1x)) {
                           if (!"_imported.marker".equals(var1x)) {
                              if (var1x.startsWith(var1) && (var3 || var1x.lastIndexOf(47) == var1.length() - 1)) {
                                 URL var2x = new URL(var7 + "/" + var1x);
                                 URL var3x = var4.put(var1x, var2x);
                                 assert var3x == null : "prev=" + var3x + ", resourceName=" + var1x + ", classFileUrl=" + var2x;
                              }
                           }
                        }
                     }
                  });
               }

               return var4;
            }
         };
      }
   }

   interface SubresourceGetter {
      Map<? extends String, ? extends URL> get(String var1, boolean var2, boolean var3) throws IOException;
   }
}
