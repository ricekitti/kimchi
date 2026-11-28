package org.codehaus.commons.compiler.util.reflect;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.security.AccessControlException;
import java.security.ProtectionDomain;
import java.util.Collections;
import java.util.Map;
import org.codehaus.commons.nullanalysis.Nullable;

public class ByteArrayClassLoader extends ClassLoader {
   private final Map<String, byte[]> classes;
   private Map<String, byte[]> resources = Collections.emptyMap();

   public ByteArrayClassLoader(Map<String, byte[]> var1) {
      this.classes = var1;
   }

   public ByteArrayClassLoader(Map<String, byte[]> var1, ClassLoader var2) {
      super(var2);
      this.classes = var1;
   }

   public void setResources(Map<String, byte[]> var1) {
      this.resources = var1;
   }

   @Override
   protected Class<?> findClass(@Nullable String var1) throws ClassNotFoundException {
      assert var1 != null;
      byte[] var2 = this.classes.get(var1);
      if (var2 == null) {
         var2 = this.classes.get(var1.replace('.', '/') + ".class");
         if (var2 == null) {
            throw new ClassNotFoundException(var1);
         }
      }

      ProtectionDomain var3;
      try {
         var3 = this.getClass().getProtectionDomain();
      } catch (AccessControlException var5) {
         var3 = null;
      }

      return super.defineClass(var1, var2, 0, var2.length, var3);
   }

   @Override
   public InputStream getResourceAsStream(String var1) {
      InputStream var2 = super.getResourceAsStream(var1);
      if (var2 != null) {
         return var2;
      }

      byte[] var3 = this.resources.get(var1);
      return var3 == null ? null : new ByteArrayInputStream(var3);
   }
}
