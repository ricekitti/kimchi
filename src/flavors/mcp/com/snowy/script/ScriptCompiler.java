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
   private static final Pattern LINE = Pattern.compile(S.d("Sli2qQ/8/AJu7wYx+5WuVdZi0id97Fu4mgI=", 1221976248));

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
            && !var4.contains(S.d("iSRaMN+ThqhBBnjJeVnt59Tc", -1913493759))
            && !var4.contains(S.d("4rw3UN4rUEPoJJPeKr4nZEPuavM=", 2069136858))
            && !var4.contains(S.d("WifedyPdO6I6suzwLSlqoTKzLM5fI69EDBY=", 295189434))) {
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
         var3.cook(var2 + S.d("lYRW0dQoJbOi1g==", 522043552), var1);
         return var3.getClassLoader().loadClass(var0);
      } catch (CompileException var6) {
         throw new ScriptCompiler.CompileError(var6.getMessage());
      } catch (ClassNotFoundException var7) {
         throw new ScriptCompiler.CompileError(
            S.d("O2cFp6XuciNDzmPyvqw5tXXV4iDSudu4pM3KUhvDyH4bGkC9wEQyP7nRcZt2YHkGRzC79ZbEJt+PH0WFYVUlUNfMMz1iLcKZaGUuALVk", 437539820) + var7.getMessage()
         );
      } catch (RuntimeException var8) {
         Throwable var5 = var8;

         while (var5.getCause() != null && var5.getCause() != var5) {
            var5 = var5.getCause();
         }

         throw new ScriptCompiler.CompileError(var8.getMessage() + (var5 != var8 ? S.d("MYPHlqvb", 999420055) + var5 : ""));
      }
   }

   private static Class<?> withJavac(JavaCompiler var0, String var1, final String var2) throws Exception {
      File var3 = Files.createTempDirectory(S.d("0jSUiJhFt/4oqyhuzznxHEFxCFI7CQg2", 1676152918)).toFile();
      var3.deleteOnExit();
      SimpleJavaFileObject var4 = new SimpleJavaFileObject(
         URI.create(S.d("UlMaGHJlSsKS5wL7Vde/lENZtWI=", -701849067) + var1.replace('.', '/') + Kind.SOURCE.extension), Kind.SOURCE
      ) {
         @Override
         public CharSequence getCharContent(boolean var1) {
            return var2;
         }
      };
      DiagnosticCollector var5 = new DiagnosticCollector();
      StandardJavaFileManager var6 = var0.getStandardFileManager(var5, null, StandardCharsets.UTF_8);
      var6.setLocation(StandardLocation.CLASS_OUTPUT, Arrays.asList(var3));
      String var7 = snowyClasspath() + File.pathSeparator + System.getProperty(S.d("9ClXNKbqpiMqUbD8Ml/wnY7mFhLaZbsal1zUqyfC", -1814727472), "");
      boolean var8 = var0.getTask(
            null,
            var6,
            var5,
            Arrays.asList(
               S.d("s7xya9gM74g8sUeT0CbEfNZIIag=", 528017809),
               S.d("qms3Jy9X1OZYtnGX5F2MTIygpmA=", -1578498443),
               var7,
               S.d("hBWvfHO5OJ/s/5HH6lw=", -1745782131),
               S.d("x1+8zw==", -2021831558),
               S.d("wiD17A0GoHZqmbgqRPs=", 187907399),
               S.d("CGAfIjSg", 14174448),
               S.d("W2z8lWupwNX1v6rlPGI=", 1516213559),
               S.d("N3IqOU1M", 557409992)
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
            var9.append(S.d("Yx4uFC/G6oe+vw==", 1450978721)).append(var11.getLineNumber()).append(S.d("Hh3cFg==", 448355531)).append(var11.getMessage(null));
            break;
         }
      }

      throw new ScriptCompiler.CompileError(var9.length() == 0 ? S.d("ZnEPX8hPxxg5bIAlvlOt9E2hTk9OaGyif+rzxV9c", -1713793341) : var9.toString());
   }

   private static String snowyClasspath() throws Exception {
      URL var0 = ScriptDefaults.class.getProtectionDomain().getCodeSource().getLocation();
      String var1 = URLDecoder.decode(var0.getPath(), S.d("nOrk0t+5Xqtezg==", 1701179755));
      if (var1.startsWith(S.d("Lf5ox0UPrLUhRA==", -914778775))) {
         var1 = var1.substring(5);
      }

      int var2 = var1.indexOf(S.d("D8Q=", -207720042));
      if (var2 >= 0) {
         var1 = var1.substring(0, var2);
      }

      if (var1.matches(S.d("0IzplowtdnioKZ2IQTujtnxJoV9WWGzQUc/GRw==", 1697484784))) {
         var1 = var1.substring(1);
      }

      if (!new File(var1).exists()) {
         throw new IllegalStateException(
            S.d(
               "yjJ7pLRD8H/5S4M5UxxgOhJwpE1/ra+ebwRwH/pNOj1mKJdmvbZV491tzjKCWbLC6eudq0tyxSEMj4ECxjn0yNCh1nFVOhsbL6pdLYRhbACa3NBDEX4arfl8MlF3cE8L4bYDcE5ul84TVtk3OOGdlwvqyKYygw==",
               1002478830
            )
         );
      } else {
         return var1;
      }
   }

   private static String fixLines(String var0, int var1) {
      if (var0 == null) {
         return S.d("f7A8PiiL7/LCr+tKKLVOPmrIfKZKfi3YTB8rFKs8", -12628230);
      }

      Matcher var2 = LINE.matcher(var0);
      StringBuffer var3 = new StringBuffer();

      while (var2.find()) {
         int var4 = Integer.parseInt(var2.group(1)) - var1;
         var2.appendReplacement(var3, S.d("v61xxweD3o147g==", -1077160939) + Math.max(1, var4));
      }

      var2.appendTail(var3);
      return var3.toString()
         .replaceAll(S.d("1Qk5bNGN/yRoUXjWfynDAq9wU8xzRzGryNruDXYty3Ssmg==", -84204190), "")
         .replaceAll(S.d("zpvmK2AAaE44Jk23jOOTPE5BwOhJ/Zzw3PUTKrFo", -1745221130), "")
         .replaceFirst(S.d("Wkm5wjLN/QAXyJFt2tZ6L0+8e4r3hlZJdZCRu20V6Fbb+Q==", 110481974), S.d("xop4eByIEuE=", -14457053));
   }

   static final class CompileError extends Exception {
      CompileError(String var1) {
         super(var1);
      }
   }
}
