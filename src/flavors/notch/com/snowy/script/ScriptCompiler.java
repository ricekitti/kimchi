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
   private static final Pattern LINE = Pattern.compile(S.d("sHORVG1smkcI7rlw9reVwP/vZbv4U9tPyfA=", -1781295184));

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
            && !var4.contains(S.d("8yshsbzZvvfRgo2/EvXO1V68", -384741282))
            && !var4.contains(S.d("oResKvlPJ9oQhM6qBQRzIL6z3nI=", 290597928))
            && !var4.contains(S.d("xPxWbeXMbDBBiRVl4dHGvZtVsFUmpERTH98=", -1352305171))) {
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
         var3.cook(var2 + S.d("hoO9P74YWTOsFw==", 1547659882), var1);
         return var3.getClassLoader().loadClass(var0);
      } catch (CompileException var6) {
         throw new ScriptCompiler.CompileError(var6.getMessage());
      } catch (ClassNotFoundException var7) {
         throw new ScriptCompiler.CompileError(
            S.d("IXWTa5UQ4AiD5QlaoU5bEcXA0nZBjYNDka5PgTyj+xN48hophCHBs3CjJsiVMfOmG4WT5RZC8Ahd6k1mX7xD3ZvmR61MMgp6EMKf5Yq9", 745468069) + var7.getMessage()
         );
      } catch (RuntimeException var8) {
         Throwable var5 = var8;

         while (var5.getCause() != null && var5.getCause() != var5) {
            var5 = var5.getCause();
         }

         throw new ScriptCompiler.CompileError(var8.getMessage() + (var5 != var8 ? S.d("mo1hM5r/", 321032677) + var5 : ""));
      }
   }

   private static Class<?> withJavac(JavaCompiler var0, String var1, final String var2) throws Exception {
      File var3 = Files.createTempDirectory(S.d("Yi/5h682OO6kjssuZ28Bs5x8u0jjn3jQ", 1710788065)).toFile();
      var3.deleteOnExit();
      SimpleJavaFileObject var4 = new SimpleJavaFileObject(
         URI.create(S.d("zx3hWxowhsR8v4QLJM2PEdXs+Ho=", -1730248758) + var1.replace('.', '/') + Kind.SOURCE.extension), Kind.SOURCE
      ) {
         @Override
         public CharSequence getCharContent(boolean var1) {
            return var2;
         }
      };
      DiagnosticCollector var5 = new DiagnosticCollector();
      StandardJavaFileManager var6 = var0.getStandardFileManager(var5, null, StandardCharsets.UTF_8);
      var6.setLocation(StandardLocation.CLASS_OUTPUT, Arrays.asList(var3));
      String var7 = snowyClasspath() + File.pathSeparator + System.getProperty(S.d("kwaPBM+mDwcqfiOwPYebPX31VoiGoC5A0xUR+5Zr", 690946433), "");
      boolean var8 = var0.getTask(
            null,
            var6,
            var5,
            Arrays.asList(
               S.d("e2nDMGC6dg7qKRzVITM9MaW+XJU=", 717354571),
               S.d("Fbb7rSwiJDuihAYofL7HJOujRiw=", -68601627),
               var7,
               S.d("GWRDSmuhR0/WPOHGpOo=", 695357533),
               S.d("qudrmw==", 1512852791),
               S.d("3nUkaIC6kN8h+dxh+0o=", -1918853750),
               S.d("m8zMVKsh", -1682135902),
               S.d("+3RrkBMBTj8PMvyAeyQ=", 112476251),
               S.d("ETSA0pge", 1498201697)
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
            var9.append(S.d("w4iNJbuwX670KQ==", -987610830)).append(var11.getLineNumber()).append(S.d("u6zOEA==", -144471086)).append(var11.getMessage(null));
            break;
         }
      }

      throw new ScriptCompiler.CompileError(var9.length() == 0 ? S.d("miPZiBaUr/1NkAxrA9nSVS9P64dldipW/AJyigDQ", 394694793) : var9.toString());
   }

   private static String snowyClasspath() throws Exception {
      URL var0 = ScriptDefaults.class.getProtectionDomain().getCodeSource().getLocation();
      String var1 = URLDecoder.decode(var0.getPath(), S.d("7tF9nC/bBrXa/g==", 1768794353));
      if (var1.startsWith(S.d("bGKrkGcR9/QGhg==", 2038611688))) {
         var1 = var1.substring(5);
      }

      int var2 = var1.indexOf(S.d("ETQ=", 1182683361));
      if (var2 >= 0) {
         var1 = var1.substring(0, var2);
      }

      if (var1.matches(S.d("FVzteNFt1zf6YuP4YdwxVJU5cy3Rw3bpfashng==", 1796410902))) {
         var1 = var1.substring(1);
      }

      if (!new File(var1).exists()) {
         throw new IllegalStateException(
            S.d(
               "0rsH8AlgbR9AbFysDsgAxldjmo8FobadFn+n8pgJxmml7yu7c/2qxIbYyjJf4BeB1uxFaQVbJ9EwGewHjZwdx5J4HQCI7VZ+ysHqku46GUKheraO+I6ktfsAQQqHq1GsvCIIje/P4KYhLHm9bIoAW5TNm/pHVA==",
               -1227022475
            )
         );
      } else {
         return var1;
      }
   }

   private static String fixLines(String var0, int var1) {
      if (var0 == null) {
         return S.d("SllUe83O/DLIFpuuQZKszTnUJ6JnMvr5qU5cbtIj", 2060090966);
      }

      Matcher var2 = LINE.matcher(var0);
      StringBuffer var3 = new StringBuffer();

      while (var2.find()) {
         int var4 = Integer.parseInt(var2.group(1)) - var1;
         var2.appendReplacement(var3, S.d("r1RiKThFkOE99Q==", 1056284369) + Math.max(1, var4));
      }

      var2.appendTail(var3);
      return var3.toString()
         .replaceAll(S.d("Fa1ybZvk5sm2tj66oVBB2uuTOMr3YO3yO7ELjnHi0h6WaQ==", 1015311272), "")
         .replaceAll(S.d("b/47Cx7MYakYCpPkr6LWvAj95Nnp2d4cdQmcJtRT", -373499749), "")
         .replaceFirst(S.d("g8jIoEbchCn2obsqKe7ezEyhcOgVH0kAarB1viTYooltVQ==", -53558685), S.d("Fz5D+OCXpUg=", -570313635));
   }

   static final class CompileError extends Exception {
      CompileError(String var1) {
         super(var1);
      }
   }
}
