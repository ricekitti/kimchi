package org.codehaus.janino;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.compiler.ErrorHandler;
import org.codehaus.commons.compiler.Location;
import org.codehaus.commons.compiler.WarningHandler;
import org.codehaus.commons.compiler.util.resource.Resource;
import org.codehaus.commons.compiler.util.resource.ResourceFinder;
import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.util.ClassFile;

public class JavaSourceIClassLoader extends IClassLoader {
   private static final Logger LOGGER = Logger.getLogger(JavaSourceIClassLoader.class.getName());
   private ResourceFinder sourceFinder;
   private Charset sourceCharset;
   private EnumSet<JaninoOption> options = EnumSet.noneOf(JaninoOption.class);
   private final Set<UnitCompiler> unitCompilers = new HashSet<>();
   private int sourceVersion = -1;
   private int targetVersion = -1;
   @Nullable
   private ErrorHandler compileErrorHandler;
   @Nullable
   private WarningHandler warningHandler;

   public JavaSourceIClassLoader(ResourceFinder var1, @Nullable String var2, @Nullable IClassLoader var3) {
      super(var3);
      this.sourceFinder = var1;
      this.sourceCharset = var2 == null ? Charset.defaultCharset() : Charset.forName(var2);
      super.postConstruct();
   }

   public void setSourceVersion(int var1) {
      this.sourceVersion = var1;
   }

   public void setTargetVersion(int var1) {
      this.targetVersion = var1;
   }

   public Set<UnitCompiler> getUnitCompilers() {
      return this.unitCompilers;
   }

   public void setSourceFinder(ResourceFinder var1) {
      this.sourceFinder = var1;
   }

   public ResourceFinder getSourceFinder() {
      return this.sourceFinder;
   }

   @Deprecated
   public void setCharacterEncoding(@Nullable String var1) {
      this.setSourceCharset(var1 == null ? Charset.defaultCharset() : Charset.forName(var1));
   }

   public void setSourceCharset(Charset var1) {
      this.sourceCharset = var1;
   }

   public void setCompileErrorHandler(@Nullable ErrorHandler var1) {
      this.compileErrorHandler = var1;
   }

   public void setWarningHandler(@Nullable WarningHandler var1) {
      this.warningHandler = var1;
   }

   public EnumSet<JaninoOption> options() {
      return this.options;
   }

   public JavaSourceIClassLoader options(EnumSet<JaninoOption> var1) {
      this.options = var1;
      return this;
   }

   @Nullable
   @Override
   public IClass findIClass(String var1) throws ClassNotFoundException {
      LOGGER.entering(null, "findIClass", var1);
      String var2 = Descriptor.toClassName(var1);
      LOGGER.log(Level.FINE, "className={0}", var2);
      if (var2.startsWith("java.")) {
         return null;
      }

      int var4 = var2.indexOf(36);
      String var3 = var4 == -1 ? var2 : var2.substring(0, var4);

      for (UnitCompiler var5 : this.unitCompilers) {
         IClass var6 = var5.findClass(var3);
         if (var6 != null) {
            if (!var2.equals(var3)) {
               var6 = var5.findClass(var2);
               if (var6 == null) {
                  return null;
               }
            }

            this.defineIClass(var6);
            return var6;
         }
      }

      try {
         Java.AbstractCompilationUnit var10 = this.findCompilationUnit(var2);
         if (var10 == null) {
            return null;
         } else {
            UnitCompiler var11 = new UnitCompiler(var10, this).options(this.options);
            var11.setTargetVersion(this.targetVersion);
            var11.setCompileErrorHandler(this.compileErrorHandler);
            var11.setWarningHandler(this.warningHandler);
            this.unitCompilers.add(var11);
            IClass var12 = var11.findClass(var2);
            if (var12 != null) {
               this.defineIClass(var12);
               return var12;
            } else if (var2.equals(var3)) {
               throw new CompileException("Compilation unit '" + var2 + "' does not declare a class with the same name", (Location)null);
            } else {
               return null;
            }
         }
      } catch (IOException var7) {
         throw new ClassNotFoundException("Parsing compilation unit '" + var2 + "'", var7);
      } catch (CompileException var8) {
         throw new ClassNotFoundException("Parsing compilation unit '" + var2 + "'", var8);
      }
   }

   @Nullable
   protected Java.AbstractCompilationUnit findCompilationUnit(String var1) throws IOException, CompileException {
      Resource var2 = this.sourceFinder.findResource(ClassFile.getSourceResourceName(var1));
      LOGGER.log(Level.FINE, "sourceResource={0}", var2);
      if (var2 == null) {
         return null;
      }

      InputStream var3 = var2.open();

      try {
         Scanner var4 = new Scanner(var2.getFileName(), new InputStreamReader(var3, this.sourceCharset));
         Parser var5 = new Parser(var4);
         var5.setSourceVersion(this.sourceVersion);
         var5.setWarningHandler(this.warningHandler);
         return var5.parseAbstractCompilationUnit();
      } finally {
         try {
            var3.close();
         } catch (IOException var13) {
         }
      }
   }
}
