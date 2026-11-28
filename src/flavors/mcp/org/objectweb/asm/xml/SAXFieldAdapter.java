package org.objectweb.asm.xml;

import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.TypePath;
import org.xml.sax.Attributes;

public final class SAXFieldAdapter extends FieldVisitor {
   SAXAdapter sa;

   public SAXFieldAdapter(SAXAdapter var1, Attributes var2) {
      super(327680);
      this.sa = var1;
      var1.addStart("field", var2);
   }

   @Override
   public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
      return new SAXAnnotationAdapter(this.sa, "annotation", var2 ? 1 : -1, null, var1);
   }

   @Override
   public AnnotationVisitor visitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      return new SAXAnnotationAdapter(this.sa, "typeAnnotation", var4 ? 1 : -1, null, var3, var1, var2);
   }

   @Override
   public void visitEnd() {
      this.sa.addEnd("field");
   }
}
