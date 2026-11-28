package org.objectweb.asm.commons;

import org.objectweb.asm.signature.SignatureVisitor;

public class RemappingSignatureAdapter extends SignatureVisitor {
   private final SignatureVisitor v;
   private final Remapper remapper;
   private String className;

   public RemappingSignatureAdapter(SignatureVisitor var1, Remapper var2) {
      this(327680, var1, var2);
   }

   protected RemappingSignatureAdapter(int var1, SignatureVisitor var2, Remapper var3) {
      super(var1);
      this.v = var2;
      this.remapper = var3;
   }

   @Override
   public void visitClassType(String var1) {
      this.className = var1;
      this.v.visitClassType(this.remapper.mapType(var1));
   }

   @Override
   public void visitInnerClassType(String var1) {
      String var2 = this.remapper.mapType(this.className) + '$';
      this.className = this.className + '$' + var1;
      String var3 = this.remapper.mapType(this.className);
      int var4 = var3.startsWith(var2) ? var2.length() : var3.lastIndexOf(36) + 1;
      this.v.visitInnerClassType(var3.substring(var4));
   }

   @Override
   public void visitFormalTypeParameter(String var1) {
      this.v.visitFormalTypeParameter(var1);
   }

   @Override
   public void visitTypeVariable(String var1) {
      this.v.visitTypeVariable(var1);
   }

   @Override
   public SignatureVisitor visitArrayType() {
      this.v.visitArrayType();
      return this;
   }

   @Override
   public void visitBaseType(char var1) {
      this.v.visitBaseType(var1);
   }

   @Override
   public SignatureVisitor visitClassBound() {
      this.v.visitClassBound();
      return this;
   }

   @Override
   public SignatureVisitor visitExceptionType() {
      this.v.visitExceptionType();
      return this;
   }

   @Override
   public SignatureVisitor visitInterface() {
      this.v.visitInterface();
      return this;
   }

   @Override
   public SignatureVisitor visitInterfaceBound() {
      this.v.visitInterfaceBound();
      return this;
   }

   @Override
   public SignatureVisitor visitParameterType() {
      this.v.visitParameterType();
      return this;
   }

   @Override
   public SignatureVisitor visitReturnType() {
      this.v.visitReturnType();
      return this;
   }

   @Override
   public SignatureVisitor visitSuperclass() {
      this.v.visitSuperclass();
      return this;
   }

   @Override
   public void visitTypeArgument() {
      this.v.visitTypeArgument();
   }

   @Override
   public SignatureVisitor visitTypeArgument(char var1) {
      this.v.visitTypeArgument(var1);
      return this;
   }

   @Override
   public void visitEnd() {
      this.v.visitEnd();
   }
}
