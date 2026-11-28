package org.codehaus.janino.samples;

import java.io.FileReader;
import java.io.IOException;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.janino.Java;
import org.codehaus.janino.Parser;
import org.codehaus.janino.Scanner;
import org.codehaus.janino.util.AbstractTraverser;

public class DeclarationCounter extends AbstractTraverser<RuntimeException> {
   private int classDeclarationCount;
   private int interfaceDeclarationCount;
   private int fieldCount;
   private int localVariableCount;

   public static void main(String[] var0) throws CompileException, IOException {
      DeclarationCounter var1 = new DeclarationCounter();

      for (String var5 : var0) {
         FileReader var6 = new FileReader(var5);

         Java.AbstractCompilationUnit var7;
         try {
            var7 = new Parser(new Scanner(var5, var6)).parseAbstractCompilationUnit();
         } finally {
            var6.close();
         }

         var1.visitAbstractCompilationUnit(var7);
      }

      System.out.println("Class declarations:     " + var1.classDeclarationCount);
      System.out.println("Interface declarations: " + var1.interfaceDeclarationCount);
      System.out.println("Fields:                 " + var1.fieldCount);
      System.out.println("Local variables:        " + var1.localVariableCount);
   }

   @Override
   public void traverseClassDeclaration(Java.AbstractClassDeclaration var1) {
      this.classDeclarationCount++;
      super.traverseClassDeclaration(var1);
   }

   @Override
   public void traverseInterfaceDeclaration(Java.InterfaceDeclaration var1) {
      this.interfaceDeclarationCount++;
      super.traverseInterfaceDeclaration(var1);
   }

   @Override
   public void traverseFieldDeclaration(Java.FieldDeclaration var1) {
      this.fieldCount = this.fieldCount + var1.variableDeclarators.length;
      super.traverseFieldDeclaration(var1);
   }

   @Override
   public void traverseLocalVariableDeclarationStatement(Java.LocalVariableDeclarationStatement var1) {
      this.localVariableCount = this.localVariableCount + var1.variableDeclarators.length;
      super.traverseLocalVariableDeclarationStatement(var1);
   }
}
