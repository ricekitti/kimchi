package org.codehaus.janino;

import java.io.File;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.codehaus.commons.compiler.AbstractJavaSourceClassLoader;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.compiler.ErrorHandler;
import org.codehaus.commons.compiler.InternalCompilerException;
import org.codehaus.commons.compiler.WarningHandler;
import org.codehaus.commons.compiler.util.Disassembler;
import org.codehaus.commons.compiler.util.resource.DirectoryResourceFinder;
import org.codehaus.commons.compiler.util.resource.PathResourceFinder;
import org.codehaus.commons.compiler.util.resource.ResourceFinder;
import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.util.ClassFile;

public class JavaSourceClassLoader extends AbstractJavaSourceClassLoader {
   private final Set<UnitCompiler> compiledUnitCompilers = new HashSet<>();
   private final Map<String, byte[]> precompiledClasses = new HashMap<>();
   private final JavaSourceIClassLoader iClassLoader;
   private boolean debugSource = Boolean.getBoolean("org.codehaus.janino.source_debugging.enable");
   private boolean debugLines = this.debugSource;
   private boolean debugVars = this.debugSource;

   public JavaSourceClassLoader() {
      this(ClassLoader.getSystemClassLoader());
   }

   public JavaSourceClassLoader(ClassLoader var1) {
      this(var1, (File[])null, null);
   }

   public JavaSourceClassLoader(ClassLoader var1, @Nullable File[] var2, @Nullable String var3) {
      this(var1, var2 == null ? new DirectoryResourceFinder(new File(".")) : new PathResourceFinder(var2), var3);
   }

   public JavaSourceClassLoader(ClassLoader var1, ResourceFinder var2, @Nullable String var3) {
      this(var1, new JavaSourceIClassLoader(var2, var3, new ClassLoaderIClassLoader(var1)));
   }

   public JavaSourceClassLoader(ClassLoader var1, JavaSourceIClassLoader var2) {
      super(var1);
      this.iClassLoader = var2;
   }

   @Override
   public void setSourcePath(File[] var1) {
      this.setSourceFinder(new PathResourceFinder(var1));
   }

   @Override
   public void setSourceFinder(ResourceFinder var1) {
      this.iClassLoader.setSourceFinder(var1);
   }

   @Override
   public void setSourceCharset(Charset var1) {
      this.iClassLoader.setSourceCharset(var1);
   }

   @Override
   public void setDebuggingInfo(boolean var1, boolean var2, boolean var3) {
      this.debugSource = var1;
      this.debugLines = var2;
      this.debugVars = var3;
   }

   public void setTargetVersion(int var1) {
      this.iClassLoader.setTargetVersion(var1);
   }

   public void setCompileErrorHandler(@Nullable ErrorHandler var1) {
      this.iClassLoader.setCompileErrorHandler(var1);
   }

   public void setWarningHandler(@Nullable WarningHandler var1) {
      this.iClassLoader.setWarningHandler(var1);
   }

   @Override
   protected Class<?> findClass(@Nullable String var1) throws ClassNotFoundException {
      assert var1 != null;
      byte[] var2 = this.precompiledClasses.remove(var1);
      if (var2 == null) {
         Map var3 = this.generateBytecodes(var1);
         if (var3 == null) {
            throw new ClassNotFoundException(var1);
         }

         this.precompiledClasses.putAll(var3);
         var2 = this.precompiledClasses.remove(var1);
         if (var2 == null) {
            throw new InternalCompilerException("SNO: Scanning, parsing and compiling class \"" + var1 + "\" did not create a class file!?");
         }
      }

      if (Boolean.getBoolean("disasm")) {
         Disassembler.disassembleToStdout(var2);
      }

      return this.defineBytecode(var1, var2);
   }

   @Nullable
   protected Map<String, byte[]> generateBytecodes(String var1) throws ClassNotFoundException {
      if (this.iClassLoader.loadIClass(Descriptor.fromClassName(var1)) == null) {
         return null;
      }

      final HashMap var2 = new HashMap();

      label29:
      while (true) {
         for (UnitCompiler var4 : this.iClassLoader.getUnitCompilers()) {
            if (!this.compiledUnitCompilers.contains(var4)) {
               try {
                  var4.compileUnit(this.debugSource, this.debugLines, this.debugVars, new UnitCompiler.ClassFileConsumer() {
                     @Override
                     public void consume(ClassFile var1) {
                        var2.put(var1.getThisClassName(), var1.toByteArray());
                     }
                  });
               } catch (CompileException var6) {
                  throw new ClassNotFoundException(var6.getMessage(), var6);
               }

               this.compiledUnitCompilers.add(var4);
               continue label29;
            }
         }

         return var2;
      }
   }

   private Class<?> defineBytecode(String var1, byte[] var2) {
      return this.defineClass(
         var1,
         var2,
         0,
         var2.length,
         this.protectionDomainFactory != null ? this.protectionDomainFactory.getProtectionDomain(ClassFile.getSourceResourceName(var1)) : null
      );
   }
}
