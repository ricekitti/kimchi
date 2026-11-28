package org.codehaus.commons.compiler;

import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.security.ProtectionDomain;
import java.util.ArrayList;
import java.util.StringTokenizer;
import org.codehaus.commons.compiler.util.resource.ResourceFinder;
import org.codehaus.commons.nullanalysis.NotNullByDefault;
import org.codehaus.commons.nullanalysis.Nullable;

public abstract class AbstractJavaSourceClassLoader extends ClassLoader {
   @Nullable
   protected AbstractJavaSourceClassLoader.ProtectionDomainFactory protectionDomainFactory;

   public AbstractJavaSourceClassLoader() {
   }

   public AbstractJavaSourceClassLoader(ClassLoader var1) {
      super(var1);
   }

   @NotNullByDefault(false)
   @Override
   public InputStream getResourceAsStream(String var1) {
      return super.getParent().getResourceAsStream(var1);
   }

   public abstract void setSourcePath(File[] var1);

   public abstract void setSourceFinder(ResourceFinder var1);

   public void setSourceFileCharacterEncoding(@Nullable String var1) {
      this.setSourceCharset(var1 == null ? Charset.defaultCharset() : Charset.forName(var1));
   }

   public abstract void setSourceCharset(Charset var1);

   public abstract void setDebuggingInfo(boolean var1, boolean var2, boolean var3);

   public final void setProtectionDomainFactory(@Nullable AbstractJavaSourceClassLoader.ProtectionDomainFactory var1) {
      this.protectionDomainFactory = var1;
   }

   public static void main(String[] var0) throws Exception {
      File[] var1 = null;
      String var2 = null;
      boolean var3 = false;
      boolean var4 = false;
      boolean var5 = false;
      boolean var6 = false;

      int var7;
      for (var7 = 0; var7 < var0.length; var7++) {
         String var8 = var0[var7];
         if (!var8.startsWith("-")) {
            break;
         }

         if ("-sourcepath".equals(var8)) {
            var1 = splitPath(var0[++var7]);
         } else if ("-encoding".equals(var8)) {
            var2 = var0[++var7];
         } else if ("-g".equals(var8)) {
            var3 = true;
            var4 = true;
            var5 = true;
            var6 = true;
         } else if ("-g:none".equals(var8)) {
            var3 = false;
            var4 = false;
            var5 = false;
            var6 = true;
         } else if ("-g:".startsWith(var8)) {
            var3 = var8.indexOf("lines") != -1;
            var4 = var8.indexOf("vars") != -1;
            var5 = var8.indexOf("source") != -1;
            var6 = true;
         } else if ("-help".equals(var8)) {
            System.out.println("Usage:");
            System.out.println("  java " + AbstractJavaSourceClassLoader.class.getName() + " { <option> } <class-name> { <argument> }");
            System.out.println("Loads the named class by name and invoke its \"main(String[])\" method, passing");
            System.out.println("the given <argument>s.");
            System.out.println("  <option>:");
            System.out.println("    -sourcepath <" + File.pathSeparator + "-separated-list-of-source-directories>");
            System.out.println("    -encoding <character-encoding>");
            System.out.println("    -g                     Generate all debugging info");
            System.out.println("    -g:none                Generate no debugging info");
            System.out.println("    -g:{source,lines,vars} Generate only some debugging info");
            System.exit(0);
         } else {
            System.err.println("Invalid command line option \"" + var8 + "\"; try \"-help\"");
            System.exit(1);
         }
      }

      if (var7 == var0.length) {
         System.err.println("No class name given, try \"-help\"");
         System.exit(1);
      }

      String var16 = var0[var7++];
      String[] var9 = new String[var0.length - var7];
      System.arraycopy(var0, var7, var9, 0, var0.length - var7);
      AbstractJavaSourceClassLoader var10 = CompilerFactoryFactory.getDefaultCompilerFactory(AbstractJavaSourceClassLoader.class.getClassLoader())
         .newJavaSourceClassLoader();
      if (var6) {
         var10.setDebuggingInfo(var3, var4, var5);
      }

      if (var2 != null) {
         var10.setSourceFileCharacterEncoding(var2);
      }

      if (var1 != null) {
         var10.setSourcePath(var1);
      }

      Class var11 = var10.loadClass(var16);

      Method var12;
      try {
         var12 = var11.getMethod("main", String[].class);
      } catch (NoSuchMethodException var14) {
         System.err.println("Class \"" + var16 + "\" has not public method \"main(String[])\".");
         System.exit(1);
         return;
      }

      var12.invoke(null, var9);
   }

   private static File[] splitPath(String var0) {
      ArrayList var1 = new ArrayList();
      StringTokenizer var2 = new StringTokenizer(var0, File.pathSeparator);

      while (var2.hasMoreTokens()) {
         var1.add(new File(var2.nextToken()));
      }

      return var1.toArray(new File[var1.size()]);
   }

   public interface ProtectionDomainFactory {
      ProtectionDomain getProtectionDomain(String var1);
   }
}
