package org.codehaus.janino;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.codehaus.commons.compiler.AbstractCompiler;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.compiler.ICompiler;
import org.codehaus.commons.compiler.InternalCompilerException;
import org.codehaus.commons.compiler.Location;
import org.codehaus.commons.compiler.WarningHandler;
import org.codehaus.commons.compiler.java9.java.lang.module.ModuleFinder;
import org.codehaus.commons.compiler.java9.java.lang.module.ModuleReference;
import org.codehaus.commons.compiler.util.Benchmark;
import org.codehaus.commons.compiler.util.StringPattern;
import org.codehaus.commons.compiler.util.StringUtil;
import org.codehaus.commons.compiler.util.resource.DirectoryResourceFinder;
import org.codehaus.commons.compiler.util.resource.FileResource;
import org.codehaus.commons.compiler.util.resource.FileResourceCreator;
import org.codehaus.commons.compiler.util.resource.JarDirectoriesResourceFinder;
import org.codehaus.commons.compiler.util.resource.MultiResourceFinder;
import org.codehaus.commons.compiler.util.resource.PathResourceFinder;
import org.codehaus.commons.compiler.util.resource.Resource;
import org.codehaus.commons.compiler.util.resource.ResourceCreator;
import org.codehaus.commons.compiler.util.resource.ResourceFinder;
import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.util.ClassFile;

public class Compiler extends AbstractCompiler {
   private static final Logger LOGGER = Logger.getLogger(Compiler.class.getName());
   private EnumSet<JaninoOption> options = EnumSet.noneOf(JaninoOption.class);
   @Nullable
   private IClassLoader iClassLoader;
   private Benchmark benchmark = new Benchmark(false);
   private final List<UnitCompiler> parsedCompilationUnits = new ArrayList<>();
   public static final StringPattern[] DEFAULT_WARNING_HANDLE_PATTERNS = StringPattern.PATTERNS_NONE;

   public Compiler() {
   }

   @Deprecated
   public Compiler(ResourceFinder var1, IClassLoader var2) {
      this();
      this.setSourceFinder(var1);
      this.setIClassLoader(var2);
   }

   @Deprecated
   public Compiler(
      File[] var1,
      File[] var2,
      @Nullable File[] var3,
      @Nullable File[] var4,
      @Nullable File var5,
      @Nullable String var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      StringPattern[] var11,
      boolean var12
   ) {
      this.setSourcePath(var1);
      this.setClassPath(var2);
      this.setExtensionDirectories(nullToEmptyArray(var3, File.class));
      this.setBootClassPath(nullToEmptyArray(var4, File.class));
      this.setDestinationDirectory(var5, var12);
      this.setCharacterEncoding(var6);
      this.setVerbose(var7);
      this.setDebugSource(var8);
      this.setDebugLines(var9);
      this.setDebugVars(var10);
      this.setClassFileFinder(
         var12 ? ResourceFinder.EMPTY_RESOURCE_FINDER : (var5 == null ? ICompiler.FIND_NEXT_TO_SOURCE_FILE : new DirectoryResourceFinder(var5))
      );
      this.setVerbose(var7);
      this.setDebugSource(var8);
      this.setDebugLines(var9);
      this.setDebugVars(var10);
      this.setCharacterEncoding(var6);
      this.setWarningHandler(new FilterWarningHandler(var11, new WarningHandler() {
         @Override
         public void handleWarning(@Nullable String var1, String var2x, @Nullable Location var3x) {
            StringBuilder var4x = new StringBuilder();
            if (var3x != null) {
               var4x.append(var3x).append(": ");
            }

            if (var1 == null) {
               var4x.append("Warning: ");
            } else {
               var4x.append("Warning ").append(var1).append(": ");
            }

            var4x.append(var2x);
            System.err.println(var4x.toString());
         }
      }));
      this.benchmark.report("*** JANINO - an embedded compiler for the Java(TM) programming language");
      this.benchmark.report("*** For more information visit http://janino.codehaus.org");
      this.benchmark.report("Source path", var1);
      this.benchmark.report("Class path", var2);
      this.benchmark.report("Ext dirs", var3);
      this.benchmark.report("Boot class path", var4);
      this.benchmark.report("Destination directory", var5);
      this.benchmark.report("Character encoding", var6);
      this.benchmark.report("Verbose", var7);
      this.benchmark.report("Debug source", var8);
      this.benchmark.report("Debug lines", var8);
      this.benchmark.report("Debug vars", var8);
      this.benchmark.report("Warning handle patterns", var11);
      this.benchmark.report("Rebuild", var12);
   }

   private static <T> T[] nullToEmptyArray(@Nullable T[] var0, Class<T> var1) {
      return (T[])(var0 != null ? var0 : (Object[])Array.newInstance(var1, 0));
   }

   public EnumSet<JaninoOption> options() {
      return this.options;
   }

   public Compiler options(EnumSet<JaninoOption> var1) {
      this.options = var1;
      return this;
   }

   @Override
   public void compile(Resource[] var1) throws CompileException, IOException {
      try {
         this.compile2(var1);
      } catch (StackOverflowError var3) {
         throw new CompileException("Compilation unit is nested too deeply", null, var3);
      }
   }

   private void compile2(Resource[] var1) throws CompileException, IOException {
      this.benchmark.beginReporting();

      try {
         Compiler.CompilerIClassLoader var2 = new Compiler.CompilerIClassLoader(this.sourceFinder, this.classFileFinder, this.getIClassLoader());
         this.parsedCompilationUnits.clear();

         for (Resource var6 : var1) {
            LOGGER.log(Level.FINE, "Compiling \"{0}\"", var6);
            UnitCompiler var7 = new UnitCompiler(
               this.parseAbstractCompilationUnit(var6.getFileName(), new BufferedInputStream(var6.open()), this.sourceCharset), var2
            );
            var7.setTargetVersion(this.targetVersion);
            var7.setCompileErrorHandler(this.compileErrorHandler);
            var7.setWarningHandler(this.warningHandler);
            var7.options(this.options);
            this.parsedCompilationUnits.add(var7);
         }

         for (int var16 = 0; var16 < this.parsedCompilationUnits.size(); var16++) {
            UnitCompiler var17 = this.parsedCompilationUnits.get(var16);
            Java.AbstractCompilationUnit var19 = var17.getAbstractCompilationUnit();
            if (var19.fileName == null) {
               throw new InternalCompilerException();
            }

            final File var18 = new File(var19.fileName);
            var17.setTargetVersion(this.targetVersion);
            var17.setCompileErrorHandler(this.compileErrorHandler);
            var17.setWarningHandler(this.warningHandler);
            this.benchmark.beginReporting("Compiling compilation unit \"" + var18 + "\"");

            try {
               var17.compileUnit(this.debugSource, this.debugLines, this.debugVars, new UnitCompiler.ClassFileConsumer() {
                  @Override
                  public void consume(ClassFile var1) throws IOException {
                     Compiler.this.storeClassFile(var1, var18);
                  }
               });
            } finally {
               this.benchmark.endReporting();
            }
         }
      } finally {
         this.benchmark.endReporting("Compiled " + this.parsedCompilationUnits.size() + " compilation unit(s)");
      }
   }

   private Java.AbstractCompilationUnit parseAbstractCompilationUnit(String var1, InputStream var2, Charset var3) throws CompileException, IOException {
      try {
         Scanner var4 = new Scanner(var1, new InputStreamReader(var2, var3));
         Parser var5 = new Parser(var4);
         var5.setSourceVersion(this.sourceVersion);
         var5.setWarningHandler(this.warningHandler);
         this.benchmark.beginReporting("Parsing \"" + var1 + "\"");

         try {
            return var5.parseAbstractCompilationUnit();
         } finally {
            this.benchmark.endReporting();
         }
      } finally {
         var2.close();
      }
   }

   public static File getClassFile(String var0, File var1, @Nullable File var2) {
      if (var2 != null) {
         return new File(var2, ClassFile.getClassFileResourceName(var0));
      }

      int var3 = var0.lastIndexOf(46);
      return new File(var1.getParentFile(), ClassFile.getClassFileResourceName(var0.substring(var3 + 1)));
   }

   public void storeClassFile(ClassFile var1, final File var2) throws IOException {
      String var3 = ClassFile.getClassFileResourceName(var1.getThisClassName());
      ResourceCreator var4;
      if (this.classFileCreator != ICompiler.CREATE_NEXT_TO_SOURCE_FILE) {
         var4 = this.classFileCreator;
         assert var4 != null;
      } else {
         var4 = new FileResourceCreator() {
            @Override
            protected File getFile(String var1) {
               return new File(var2.getParentFile(), var1.substring(var1.lastIndexOf(47) + 1));
            }
         };
      }

      OutputStream var5 = var4.createResource(var3);

      try {
         var1.store(var5);
      } catch (IOException var17) {
         try {
            var5.close();
         } catch (IOException var16) {
         }

         var5 = null;
         if (!var4.deleteResource(var3)) {
            IOException var7 = new IOException("Could not delete incompletely written class file \"" + var3 + "\"");
            var7.initCause(var17);
            throw var7;
         }

         throw var17;
      } finally {
         if (var5 != null) {
            try {
               var5.close();
            } catch (IOException var15) {
            }
         }
      }
   }

   public void setIClassLoader(IClassLoader var1) {
      this.iClassLoader = var1;
   }

   @Override
   public void setVerbose(boolean var1) {
      this.benchmark = new Benchmark(var1);
   }

   private IClassLoader getIClassLoader() {
      if (this.iClassLoader != null) {
         return this.iClassLoader;
      }

      File[] var2 = this.bootClassPath;
      if (var2 == null) {
         String var3 = System.getProperty("sun.boot.class.path");
         if (var3 != null) {
            this.bootClassPath = var2 = StringUtil.parsePath(var3);
         }
      }

      MultiResourceFinder var1;
      if (var2 != null) {
         var1 = new MultiResourceFinder(
            Arrays.asList(new PathResourceFinder(var2), new JarDirectoriesResourceFinder(this.extensionDirectories), new PathResourceFinder(this.classPath))
         );
      } else {
         URL var5 = ClassLoader.getSystemClassLoader().getResource("java/lang/Object.class");
         assert var5 != null;
         assert "jrt".equalsIgnoreCase(var5.getProtocol()) : var5.toString();
         ResourceFinder var4 = new ResourceFinder() {
            @Nullable
            @Override
            public Resource findResource(final String var1) {
               try {
                  for (ModuleReference var4x : ModuleFinder.ofSystem().findAll()) {
                     final URI var5x = var4x.location().get();
                     URL var6 = new URL(var5x + "/" + var1);
                     final URLConnection var7 = var6.openConnection();

                     try {
                        var7.connect();
                        return new Resource() {
                           @Override
                           public InputStream open() throws IOException {
                              try {
                                 return var7.getInputStream();
                              } catch (IOException var2x) {
                                 throw new IOException(var5 + ", " + var1, var2x);
                              }
                           }

                           @Override
                           public String getFileName() {
                              return var1;
                           }

                           @Override
                           public long lastModified() {
                              return var7.getLastModified();
                           }
                        };
                     } catch (IOException var9) {
                     }
                  }

                  return null;
               } catch (Exception var10) {
                  throw new AssertionError(var10);
               }
            }
         };
         var1 = new MultiResourceFinder(
            Arrays.asList(var4, new JarDirectoriesResourceFinder(this.extensionDirectories), new PathResourceFinder(this.classPath))
         );
      }

      return this.iClassLoader = new ResourceFinderIClassLoader(var1, null);
   }

   private class CompilerIClassLoader extends IClassLoader {
      private final ResourceFinder sourceFinder;
      @Nullable
      private final ResourceFinder classFileFinder;

      CompilerIClassLoader(ResourceFinder var2, @Nullable ResourceFinder var3, IClassLoader var4) {
         super(var4);
         this.sourceFinder = var2;
         this.classFileFinder = var3;
         super.postConstruct();
      }

      @Nullable
      @Override
      protected IClass findIClass(String var1) throws ClassNotFoundException {
         Compiler.LOGGER.entering(null, "findIClass", var1);
         String var2 = Descriptor.toClassName(var1);
         Compiler.LOGGER.log(Level.FINE, "className={0}", var2);
         if (var2.startsWith("java.")) {
            return null;
         }

         int var3 = var2.indexOf(36, var2.lastIndexOf(46) + 2);

         while (true) {
            String var4 = var3 == -1 ? var2 : var2.substring(0, var3);

            for (int var5 = 0; var5 < Compiler.this.parsedCompilationUnits.size(); var5++) {
               UnitCompiler var6 = Compiler.this.parsedCompilationUnits.get(var5);
               IClass var7 = var6.findClass(var4);
               if (var7 != null) {
                  if (!var2.equals(var4)) {
                     var7 = var6.findClass(var2);
                     if (var7 == null) {
                        return null;
                     }
                  }

                  this.defineIClass(var7);
                  return var7;
               }
            }

            if (var3 == -1) {
               Resource var8 = this.sourceFinder.findResource(ClassFile.getSourceResourceName(var2));
               if (var8 == null) {
                  return null;
               }

               ResourceFinder var9 = this.classFileFinder;
               Resource var10;
               if (var9 != ICompiler.FIND_NEXT_TO_SOURCE_FILE) {
                  assert var9 != null;
                  var10 = var9.findResource(ClassFile.getClassFileResourceName(var2));
               } else {
                  if (!(var8 instanceof FileResource)) {
                     return null;
                  }

                  File var11 = new File(
                     ((FileResource)var8).getFile().getParentFile(), ClassFile.getClassFileResourceName(var2.substring(var2.lastIndexOf(46) + 1))
                  );
                  var10 = var11.exists() ? new FileResource(var11) : null;
               }

               if (var10 != null && var8.lastModified() <= var10.lastModified()) {
                  return this.defineIClassFromClassFileResource(var10);
               }

               return this.defineIClassFromSourceResource(var8, var2);
            }

            var3 = var2.indexOf(36, var3 + 2);
         }
      }

      private IClass defineIClassFromSourceResource(Resource var1, String var2) throws ClassNotFoundException {
         UnitCompiler var3;
         try {
            Java.AbstractCompilationUnit var4 = Compiler.this.parseAbstractCompilationUnit(
               var1.getFileName(), new BufferedInputStream(var1.open()), Compiler.this.sourceCharset
            );
            var3 = new UnitCompiler(var4, this).options(Compiler.this.options);
         } catch (IOException var5) {
            throw new ClassNotFoundException("Parsing compilation unit \"" + var1 + "\"", var5);
         } catch (CompileException var6) {
            throw new ClassNotFoundException("Parsing compilation unit \"" + var1 + "\"", var6);
         }

         Compiler.this.parsedCompilationUnits.add(var3);
         IClass var7 = var3.findClass(var2);
         if (var7 == null) {
            throw new ClassNotFoundException("\"" + var1 + "\" does not declare \"" + var2 + "\"");
         }

         this.defineIClass(var7);
         return var7;
      }

      private IClass defineIClassFromClassFileResource(Resource var1) throws ClassNotFoundException {
         Compiler.this.benchmark.beginReporting("Loading class file \"" + var1.getFileName() + "\"");

         try {
            InputStream var2 = null;

            ClassFile var3;
            try {
               var2 = var1.open();
               var3 = new ClassFile(new BufferedInputStream(var2));
            } catch (IOException var19) {
               throw new ClassNotFoundException("Opening class file resource \"" + var1 + "\"", var19);
            } finally {
               if (var2 != null) {
                  try {
                     var2.close();
                  } catch (IOException var18) {
                  }
               }
            }

            ClassFileIClass var4 = new ClassFileIClass(var3, this);
            this.defineIClass(var4);
            var4.resolveAllClasses();
            return var4;
         } finally {
            Compiler.this.benchmark.endReporting();
         }
      }
   }
}
