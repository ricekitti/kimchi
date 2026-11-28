package com.snowy.script;

import com.snowy.auth.S;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.net.URLClassLoader;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.SimpleJavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.StandardLocation;
import javax.tools.ToolProvider;
import javax.tools.JavaFileObject.Kind;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.janino.SimpleCompiler;

final class ScriptCompiler {
   private static final Pattern LINE = Pattern.compile(S.d("vGwy4sTrH+Zzt/exChBTB+5tvAWDrsbiqOI=", -1823773312));

   private ScriptCompiler() {
   }

   static Class<?> compile(String var0, String var1, int var2, String var3) throws ScriptCompiler.CompileError {
      String var4 = null;
      JavaCompiler var5 = null;

      try {
         var5 = ToolProvider.getSystemJavaCompiler();
      } catch (Throwable var9) {
      }

      if (var5 != null) {
         try {
            return withJavac(var5, var0, var1);
         } catch (ScriptCompiler.CompileError var7) {
            var4 = fixLines(var7.getMessage(), var2);
         } catch (Throwable var8) {
            var4 = null;
         }
      }

      try {
         return withJanino(var0, var1, var3);
      } catch (ScriptCompiler.CompileError var10) {
         if (var4 != null
            && !var4.contains(S.d("OSnTASdpuqozjlr5fXiuGvEs", -1807371980))
            && !var4.contains(S.d("uU0SqEkRs1ftvgdLD46r6nMlx6E=", 1660110836))
            && !var4.contains(S.d("eRy2crV6Z/zcOEB9NfXrDn1zZsL88w5+8dA=", 1001734569))) {
            throw new ScriptCompiler.CompileError(var4);
         } else {
            throw new ScriptCompiler.CompileError(fixLines(var10.getMessage(), var2));
         }
      }
   }

   private static Class<?> withJanino(String var0, String var1, String var2) throws ScriptCompiler.CompileError {
      SimpleCompiler var3 = new SimpleCompiler();
      var3.setParentClassLoader(new ClassLoader(ScriptCompiler.class.getClassLoader()) {
         @Override
         protected Class<?> loadClass(String var1, boolean var2x) throws ClassNotFoundException {
            Class var3x;
            try {
               var3x = super.loadClass(var1, var2x);
            } catch (ClassNotFoundException var5) {
               throw new ClassNotFoundException(var1);
            }

            if (var1.indexOf(46) < 0 && var3x != null && var3x.getName().indexOf(46) >= 0) {
               throw new ClassNotFoundException(var1);
            } else {
               return var3x;
            }
         }
      });
      var3.setDebuggingInformation(true, true, true);

      try {
         var3.cook(var2 + S.d("/2bQFuBzPIGTvg==", -861258997), var1);
         return var3.getClassLoader().loadClass(var0);
      } catch (CompileException var6) {
         throw new ScriptCompiler.CompileError(var6.getMessage());
      } catch (ClassNotFoundException var7) {
         throw new ScriptCompiler.CompileError(
            S.d("Hz0NZEto3hYlWawhKBoLZh8Hxgov3ewlTQ4t0DojpDzAvjHrV8BPMU6PeJxZNIeIJG5eZG4Gm+rq3NOej7nkLSV4tIpe5KxxuRB3a4fU", 686717064) + var7.getMessage()
         );
      } catch (RuntimeException var8) {
         Throwable var5 = var8;

         while (var5.getCause() != null && var5.getCause() != var5) {
            var5 = var5.getCause();
         }

         throw new ScriptCompiler.CompileError(var8.getMessage() + (var5 != var8 ? S.d("r/TV7Z9H", -1010017447) + var5 : ""));
      }
   }

   private static Class<?> withJavac(JavaCompiler var0, String var1, final String var2) throws Exception {
      File var3 = Files.createTempDirectory(S.d("Yik4wYkhl/uOeLnabREZPOMQN9f9gnmA", 1811518550)).toFile();
      var3.deleteOnExit();
      SimpleJavaFileObject var4 = new SimpleJavaFileObject(
         URI.create(S.d("8dLv609bfB5pYVUTJVIcMoKpvuI=", 961176811) + var1.replace('.', '/') + Kind.SOURCE.extension), Kind.SOURCE
      ) {
         @Override
         public CharSequence getCharContent(boolean var1) {
            return var2;
         }
      };
      DiagnosticCollector var5 = new DiagnosticCollector();
      StandardJavaFileManager var6 = var0.getStandardFileManager(var5, null, StandardCharsets.UTF_8);
      var6.setLocation(StandardLocation.CLASS_OUTPUT, Arrays.asList(var3));
      String var7 = snowyClasspath() + File.pathSeparator + System.getProperty(S.d("yvNu1nGMpbU/yqi+TSpxApmjq/uOcmoQE2HoZ2CF", 248861260), "");
      boolean var8 = var0.getTask(
            null,
            var6,
            var5,
            Arrays.asList(
               S.d("T6aWN9OF2MMSBoq+wGHA3vvJAVQ=", -2020657038),
               S.d("87ZqaCHm1HSR4LyV67CuRm3mKQE=", -1413026557),
               var7,
               S.d("tXHtg/doL5t4JPvbvQg=", -2012703287),
               S.d("n+0UZQ==", 846753476),
               S.d("9mzp96NEimewhMA3bEc=", -1263475552),
               S.d("lzc/czG+", -597997685),
               S.d("RnwllxzoSHhu9B3LEM4=", -1837810603),
               S.d("sfqollaD", 1259353918)
            ),
            null,
            Arrays.asList(var4)
         )
         .call();
      var6.close();
      if (var8) {
         URLClassLoader var12 = new URLClassLoader(new URL[]{var3.toURI().toURL()}, ScriptCompiler.class.getClassLoader());
         return var12.loadClass(var1);
      }

      StringBuilder var9 = new StringBuilder();

      for (Diagnostic var11 : var5.getDiagnostics()) {
         if (var11.getKind() == javax.tools.Diagnostic.Kind.ERROR) {
            var9.append(S.d("B5/Ep/n7KYFwQw==", -313977019)).append(var11.getLineNumber()).append(S.d("txlTqw==", 2074629805)).append(var11.getMessage(null));
            break;
         }
      }

      throw new ScriptCompiler.CompileError(var9.length() == 0 ? S.d("tLtA//YV1o9fK6L145V+/q+53pl59RdwQToIY+iO", 1829235475) : var9.toString());
   }

   private static String snowyClasspath() throws Exception {
      URL var0 = ScriptDefaults.class.getProtectionDomain().getCodeSource().getLocation();
      String var1 = URLDecoder.decode(var0.getPath(), S.d("5CEU7gwMmiOpNw==", 76017235));
      if (var1.startsWith(S.d("XhF0ZEdOZljouw==", 1687916220))) {
         var1 = var1.substring(5);
      }

      int var2 = var1.indexOf(S.d("7+w=", 2064639982));
      if (var2 >= 0) {
         var1 = var1.substring(0, var2);
      }

      if (var1.matches(S.d("3mHtCR37TgN2T8PUaCFzratMNWLEaBxQA1hP2Q==", -448481168))) {
         var1 = var1.substring(1);
      }

      if (!new File(var1).exists()) {
         throw new IllegalStateException(
            S.d(
               "AwuIHnmXfekgBCRkbEBcD47ZD7w1/6T5DtZL3o9eXDIpaoRYzjaRmgvEGs4MKAfRP53xdHv4sKXd4cAa0fK+yxuemxwokYpe5tEfSsHiEnJvqqSNZv/GvRRsF5qKCbrEC8RPbyBMK35ZtfdFt7oj6ssVnvOFoA==",
               875139180
            )
         );
      } else {
         return var1;
      }
   }

   private static String fixLines(String var0, int var1) {
      if (var0 == null) {
         return S.d("sAyWLYS/R0KV/yLwz9Hwv7VCvLToq5TxYPUOoo8g", 699220105);
      }

      Matcher var2 = LINE.matcher(var0);
      StringBuffer var3 = new StringBuffer();

      while (var2.find()) {
         int var4 = Integer.parseInt(var2.group(1)) - var1;
         var2.appendReplacement(var3, S.d("t1XAXjSahTlT3Q==", -1842863683) + Math.max(1, var4));
      }

      var2.appendTail(var3);
      return var3.toString()
         .replaceAll(S.d("ZSg3nVbVUHbW0YqUCL9wtHihb+fP9iJJ2NXMgqgrztAxjA==", -1873867754), "")
         .replaceAll(S.d("oLc+A/4jixEuPSdmggTTEcUXEwXPp3VzlKDnvL57", 319338631), "")
         .replaceFirst(S.d("ivJXWg6uOI3uJVx+Ua4uV8Mv5yBX9OVYUKlDQ0gEEkHfOw==", -318777135), S.d("271og1NXvgk=", -83689513));
   }

   static final class CompileError extends Exception {
      CompileError(String var1) {
         super(var1);
      }
   }
}
