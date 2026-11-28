package org.codehaus.commons.compiler;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.codehaus.commons.compiler.util.Disassembler;
import org.codehaus.commons.compiler.util.StringUtil;
import org.codehaus.commons.compiler.util.SystemProperties;
import org.codehaus.commons.compiler.util.resource.DirectoryResourceCreator;
import org.codehaus.commons.compiler.util.resource.DirectoryResourceFinder;
import org.codehaus.commons.compiler.util.resource.FileResource;
import org.codehaus.commons.compiler.util.resource.PathResourceFinder;
import org.codehaus.commons.compiler.util.resource.Resource;
import org.codehaus.commons.compiler.util.resource.ResourceCreator;
import org.codehaus.commons.compiler.util.resource.ResourceFinder;
import org.codehaus.commons.nullanalysis.Nullable;

public abstract class AbstractCompiler implements ICompiler {
   private static final boolean disassembleClassFilesToStdout = SystemProperties.getBooleanClassProperty(
      AbstractCompiler.class, "disassembleClassFilesToStdout"
   );
   private static final Pattern disassembleClassNames = Pattern.compile(
      SystemProperties.getClassProperty(AbstractCompiler.class, "disassembleClassNames", ".*")
   );
   protected ResourceFinder sourceFinder = ResourceFinder.EMPTY_RESOURCE_FINDER;
   protected ResourceFinder classFileFinder = ICompiler.FIND_NEXT_TO_SOURCE_FILE;
   protected ResourceCreator classFileCreator = ICompiler.CREATE_NEXT_TO_SOURCE_FILE;
   public Charset sourceCharset = Charset.defaultCharset();
   protected boolean debugSource;
   protected boolean debugLines;
   protected boolean debugVars;
   protected int sourceVersion = -1;
   protected int targetVersion = -1;
   protected File[] extensionDirectories = StringUtil.parsePath(System.getProperty("java.ext.dirs", ""));
   protected File[] classPath = StringUtil.parsePath(System.getProperty("java.class.path"));
   @Nullable
   protected File[] bootClassPath = StringUtil.parseOptionalPath(System.getProperty("sun.boot.class.path"));
   @Nullable
   protected ErrorHandler compileErrorHandler;
   @Nullable
   protected WarningHandler warningHandler;

   @Override
   public void setSourceFinder(ResourceFinder var1) {
      this.sourceFinder = var1;
   }

   @Override
   public final void setClassFileFinder(ResourceFinder var1, boolean var2) {
      this.setClassFileFinder(var2 ? ResourceFinder.EMPTY_RESOURCE_FINDER : var1);
   }

   @Override
   public void setClassFileFinder(ResourceFinder var1) {
      this.classFileFinder = var1;
   }

   @Override
   public final void setClassFileCreator(ResourceCreator var1) {
      if (disassembleClassFilesToStdout) {
         final ResourceCreator var2 = var1;
         var1 = new ResourceCreator() {
            @Override
            public OutputStream createResource(String var1) throws IOException {
               final OutputStream var2x = var2.createResource(var1);
               assert var1.endsWith(".class");
               String var3 = var1.substring(0, var1.length() - 6).replace('/', '.');
               return AbstractCompiler.disassembleClassNames.matcher(var3).matches() ? new ByteArrayOutputStream() {
                  @Override
                  public void close() throws IOException {
                     byte[] var1x = this.toByteArray();
                     Disassembler.disassembleToStdout(var1x);
                     var2x.write(var1x);
                     var2x.close();
                  }
               } : var2x;
            }

            @Override
            public boolean deleteResource(String var1) {
               return var2.deleteResource(var1);
            }
         };
      }

      this.classFileCreator = var1;
   }

   @Override
   public final boolean compile(File[] var1) throws CompileException, IOException {
      Resource[] var2 = new Resource[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = new FileResource(var1[var3]);
      }

      this.compile(var2);
      return true;
   }

   @Override
   public final void setEncoding(Charset var1) {
      this.setSourceCharset(var1);
   }

   @Override
   public void setSourceCharset(Charset var1) {
      this.sourceCharset = var1;
   }

   @Override
   public final void setCharacterEncoding(@Nullable String var1) {
      this.setSourceCharset(var1 == null ? Charset.defaultCharset() : Charset.forName(var1));
   }

   @Override
   public void setDebugLines(boolean var1) {
      this.debugLines = var1;
   }

   @Override
   public void setDebugVars(boolean var1) {
      this.debugVars = var1;
   }

   @Override
   public void setDebugSource(boolean var1) {
      this.debugSource = var1;
   }

   @Override
   public void setSourceVersion(int var1) {
      this.sourceVersion = var1;
   }

   @Override
   public void setTargetVersion(int var1) {
      this.targetVersion = var1;
   }

   @Override
   public void setSourcePath(File[] var1) {
      this.setSourceFinder(new PathResourceFinder(var1));
   }

   @Override
   public void setBootClassPath(File[] var1) {
      this.bootClassPath = var1;
   }

   @Override
   public void setExtensionDirectories(File[] var1) {
      this.extensionDirectories = var1;
   }

   @Override
   public void setClassPath(File[] var1) {
      this.classPath = var1;
   }

   @Override
   public final void setDestinationDirectory(@Nullable File var1, boolean var2) {
      if (var1 == ICompiler.NO_DESTINATION_DIRECTORY) {
         this.setClassFileCreator(ICompiler.CREATE_NEXT_TO_SOURCE_FILE);
         this.setClassFileFinder(ICompiler.FIND_NEXT_TO_SOURCE_FILE, var2);
      } else {
         assert var1 != null;
         this.setClassFileCreator(new DirectoryResourceCreator(var1));
         this.setClassFileFinder(new DirectoryResourceFinder(var1), var2);
      }
   }

   @Override
   public void setCompileErrorHandler(@Nullable ErrorHandler var1) {
      this.compileErrorHandler = var1;
   }

   @Override
   public void setWarningHandler(@Nullable WarningHandler var1) {
      this.warningHandler = var1;
   }
}
