package org.objectweb.asm.xml;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.TypePath;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class ASMContentHandler extends DefaultHandler implements Opcodes {
   private final ArrayList<Object> stack = new ArrayList<>();
   String match = "";
   protected ClassVisitor cv;
   protected Map<Object, Label> labels;
   private static final String BASE = "class";
   private final ASMContentHandler.RuleSet RULES = new ASMContentHandler.RuleSet();
   static final HashMap<String, ASMContentHandler.Opcode> OPCODES = new HashMap<>();
   static final HashMap<String, Integer> TYPES = new HashMap<>();

   private static void addOpcode(String var0, int var1, int var2) {
      OPCODES.put(var0, new ASMContentHandler.Opcode(var1, var2));
   }

   public ASMContentHandler(ClassVisitor var1) {
      this.RULES.add("class", new ASMContentHandler.ClassRule());
      this.RULES.add("class/interfaces/interface", new ASMContentHandler.InterfaceRule());
      this.RULES.add("class/interfaces", new ASMContentHandler.InterfacesRule());
      this.RULES.add("class/outerclass", new ASMContentHandler.OuterClassRule());
      this.RULES.add("class/innerclass", new ASMContentHandler.InnerClassRule());
      this.RULES.add("class/source", new ASMContentHandler.SourceRule());
      this.RULES.add("class/field", new ASMContentHandler.FieldRule());
      this.RULES.add("class/method", new ASMContentHandler.MethodRule());
      this.RULES.add("class/method/exceptions/exception", new ASMContentHandler.ExceptionRule());
      this.RULES.add("class/method/exceptions", new ASMContentHandler.ExceptionsRule());
      this.RULES.add("class/method/parameter", new ASMContentHandler.MethodParameterRule());
      this.RULES.add("class/method/annotationDefault", new ASMContentHandler.AnnotationDefaultRule());
      this.RULES.add("class/method/code/*", new ASMContentHandler.OpcodesRule());
      this.RULES.add("class/method/code/frame", new ASMContentHandler.FrameRule());
      this.RULES.add("class/method/code/frame/local", new ASMContentHandler.FrameTypeRule());
      this.RULES.add("class/method/code/frame/stack", new ASMContentHandler.FrameTypeRule());
      this.RULES.add("class/method/code/TABLESWITCH", new ASMContentHandler.TableSwitchRule());
      this.RULES.add("class/method/code/TABLESWITCH/label", new ASMContentHandler.TableSwitchLabelRule());
      this.RULES.add("class/method/code/LOOKUPSWITCH", new ASMContentHandler.LookupSwitchRule());
      this.RULES.add("class/method/code/LOOKUPSWITCH/label", new ASMContentHandler.LookupSwitchLabelRule());
      this.RULES.add("class/method/code/INVOKEDYNAMIC", new ASMContentHandler.InvokeDynamicRule());
      this.RULES.add("class/method/code/INVOKEDYNAMIC/bsmArg", new ASMContentHandler.InvokeDynamicBsmArgumentsRule());
      this.RULES.add("class/method/code/Label", new ASMContentHandler.LabelRule());
      this.RULES.add("class/method/code/TryCatch", new ASMContentHandler.TryCatchRule());
      this.RULES.add("class/method/code/LineNumber", new ASMContentHandler.LineNumberRule());
      this.RULES.add("class/method/code/LocalVar", new ASMContentHandler.LocalVarRule());
      this.RULES.add("class/method/code/Max", new ASMContentHandler.MaxRule());
      this.RULES.add("*/annotation", new ASMContentHandler.AnnotationRule());
      this.RULES.add("*/typeAnnotation", new ASMContentHandler.TypeAnnotationRule());
      this.RULES.add("*/parameterAnnotation", new ASMContentHandler.AnnotationParameterRule());
      this.RULES.add("*/insnAnnotation", new ASMContentHandler.InsnAnnotationRule());
      this.RULES.add("*/tryCatchAnnotation", new ASMContentHandler.TryCatchAnnotationRule());
      this.RULES.add("*/localVariableAnnotation", new ASMContentHandler.LocalVariableAnnotationRule());
      this.RULES.add("*/annotationValue", new ASMContentHandler.AnnotationValueRule());
      this.RULES.add("*/annotationValueAnnotation", new ASMContentHandler.AnnotationValueAnnotationRule());
      this.RULES.add("*/annotationValueEnum", new ASMContentHandler.AnnotationValueEnumRule());
      this.RULES.add("*/annotationValueArray", new ASMContentHandler.AnnotationValueArrayRule());
      this.cv = var1;
   }

   @Override
   public final void startElement(String var1, String var2, String var3, Attributes var4) throws SAXException {
      String var5 = var2 != null && var2.length() != 0 ? var2 : var3;
      StringBuffer var6 = new StringBuffer(this.match);
      if (this.match.length() > 0) {
         var6.append('/');
      }

      var6.append(var5);
      this.match = var6.toString();
      ASMContentHandler.Rule var7 = (ASMContentHandler.Rule)this.RULES.match(this.match);
      if (var7 != null) {
         var7.begin(var5, var4);
      }
   }

   @Override
   public final void endElement(String var1, String var2, String var3) throws SAXException {
      String var4 = var2 != null && var2.length() != 0 ? var2 : var3;
      ASMContentHandler.Rule var5 = (ASMContentHandler.Rule)this.RULES.match(this.match);
      if (var5 != null) {
         var5.end(var4);
      }

      int var6 = this.match.lastIndexOf(47);
      if (var6 >= 0) {
         this.match = this.match.substring(0, var6);
      } else {
         this.match = "";
      }
   }

   final Object peek() {
      int var1 = this.stack.size();
      return var1 == 0 ? null : this.stack.get(var1 - 1);
   }

   final Object pop() {
      int var1 = this.stack.size();
      return var1 == 0 ? null : this.stack.remove(var1 - 1);
   }

   final void push(Object var1) {
      this.stack.add(var1);
   }

   static {
      addOpcode("NOP", 0, 0);
      addOpcode("ACONST_NULL", 1, 0);
      addOpcode("ICONST_M1", 2, 0);
      addOpcode("ICONST_0", 3, 0);
      addOpcode("ICONST_1", 4, 0);
      addOpcode("ICONST_2", 5, 0);
      addOpcode("ICONST_3", 6, 0);
      addOpcode("ICONST_4", 7, 0);
      addOpcode("ICONST_5", 8, 0);
      addOpcode("LCONST_0", 9, 0);
      addOpcode("LCONST_1", 10, 0);
      addOpcode("FCONST_0", 11, 0);
      addOpcode("FCONST_1", 12, 0);
      addOpcode("FCONST_2", 13, 0);
      addOpcode("DCONST_0", 14, 0);
      addOpcode("DCONST_1", 15, 0);
      addOpcode("BIPUSH", 16, 1);
      addOpcode("SIPUSH", 17, 1);
      addOpcode("LDC", 18, 7);
      addOpcode("ILOAD", 21, 2);
      addOpcode("LLOAD", 22, 2);
      addOpcode("FLOAD", 23, 2);
      addOpcode("DLOAD", 24, 2);
      addOpcode("ALOAD", 25, 2);
      addOpcode("IALOAD", 46, 0);
      addOpcode("LALOAD", 47, 0);
      addOpcode("FALOAD", 48, 0);
      addOpcode("DALOAD", 49, 0);
      addOpcode("AALOAD", 50, 0);
      addOpcode("BALOAD", 51, 0);
      addOpcode("CALOAD", 52, 0);
      addOpcode("SALOAD", 53, 0);
      addOpcode("ISTORE", 54, 2);
      addOpcode("LSTORE", 55, 2);
      addOpcode("FSTORE", 56, 2);
      addOpcode("DSTORE", 57, 2);
      addOpcode("ASTORE", 58, 2);
      addOpcode("IASTORE", 79, 0);
      addOpcode("LASTORE", 80, 0);
      addOpcode("FASTORE", 81, 0);
      addOpcode("DASTORE", 82, 0);
      addOpcode("AASTORE", 83, 0);
      addOpcode("BASTORE", 84, 0);
      addOpcode("CASTORE", 85, 0);
      addOpcode("SASTORE", 86, 0);
      addOpcode("POP", 87, 0);
      addOpcode("POP2", 88, 0);
      addOpcode("DUP", 89, 0);
      addOpcode("DUP_X1", 90, 0);
      addOpcode("DUP_X2", 91, 0);
      addOpcode("DUP2", 92, 0);
      addOpcode("DUP2_X1", 93, 0);
      addOpcode("DUP2_X2", 94, 0);
      addOpcode("SWAP", 95, 0);
      addOpcode("IADD", 96, 0);
      addOpcode("LADD", 97, 0);
      addOpcode("FADD", 98, 0);
      addOpcode("DADD", 99, 0);
      addOpcode("ISUB", 100, 0);
      addOpcode("LSUB", 101, 0);
      addOpcode("FSUB", 102, 0);
      addOpcode("DSUB", 103, 0);
      addOpcode("IMUL", 104, 0);
      addOpcode("LMUL", 105, 0);
      addOpcode("FMUL", 106, 0);
      addOpcode("DMUL", 107, 0);
      addOpcode("IDIV", 108, 0);
      addOpcode("LDIV", 109, 0);
      addOpcode("FDIV", 110, 0);
      addOpcode("DDIV", 111, 0);
      addOpcode("IREM", 112, 0);
      addOpcode("LREM", 113, 0);
      addOpcode("FREM", 114, 0);
      addOpcode("DREM", 115, 0);
      addOpcode("INEG", 116, 0);
      addOpcode("LNEG", 117, 0);
      addOpcode("FNEG", 118, 0);
      addOpcode("DNEG", 119, 0);
      addOpcode("ISHL", 120, 0);
      addOpcode("LSHL", 121, 0);
      addOpcode("ISHR", 122, 0);
      addOpcode("LSHR", 123, 0);
      addOpcode("IUSHR", 124, 0);
      addOpcode("LUSHR", 125, 0);
      addOpcode("IAND", 126, 0);
      addOpcode("LAND", 127, 0);
      addOpcode("IOR", 128, 0);
      addOpcode("LOR", 129, 0);
      addOpcode("IXOR", 130, 0);
      addOpcode("LXOR", 131, 0);
      addOpcode("IINC", 132, 8);
      addOpcode("I2L", 133, 0);
      addOpcode("I2F", 134, 0);
      addOpcode("I2D", 135, 0);
      addOpcode("L2I", 136, 0);
      addOpcode("L2F", 137, 0);
      addOpcode("L2D", 138, 0);
      addOpcode("F2I", 139, 0);
      addOpcode("F2L", 140, 0);
      addOpcode("F2D", 141, 0);
      addOpcode("D2I", 142, 0);
      addOpcode("D2L", 143, 0);
      addOpcode("D2F", 144, 0);
      addOpcode("I2B", 145, 0);
      addOpcode("I2C", 146, 0);
      addOpcode("I2S", 147, 0);
      addOpcode("LCMP", 148, 0);
      addOpcode("FCMPL", 149, 0);
      addOpcode("FCMPG", 150, 0);
      addOpcode("DCMPL", 151, 0);
      addOpcode("DCMPG", 152, 0);
      addOpcode("IFEQ", 153, 6);
      addOpcode("IFNE", 154, 6);
      addOpcode("IFLT", 155, 6);
      addOpcode("IFGE", 156, 6);
      addOpcode("IFGT", 157, 6);
      addOpcode("IFLE", 158, 6);
      addOpcode("IF_ICMPEQ", 159, 6);
      addOpcode("IF_ICMPNE", 160, 6);
      addOpcode("IF_ICMPLT", 161, 6);
      addOpcode("IF_ICMPGE", 162, 6);
      addOpcode("IF_ICMPGT", 163, 6);
      addOpcode("IF_ICMPLE", 164, 6);
      addOpcode("IF_ACMPEQ", 165, 6);
      addOpcode("IF_ACMPNE", 166, 6);
      addOpcode("GOTO", 167, 6);
      addOpcode("JSR", 168, 6);
      addOpcode("RET", 169, 2);
      addOpcode("IRETURN", 172, 0);
      addOpcode("LRETURN", 173, 0);
      addOpcode("FRETURN", 174, 0);
      addOpcode("DRETURN", 175, 0);
      addOpcode("ARETURN", 176, 0);
      addOpcode("RETURN", 177, 0);
      addOpcode("GETSTATIC", 178, 4);
      addOpcode("PUTSTATIC", 179, 4);
      addOpcode("GETFIELD", 180, 4);
      addOpcode("PUTFIELD", 181, 4);
      addOpcode("INVOKEVIRTUAL", 182, 5);
      addOpcode("INVOKESPECIAL", 183, 5);
      addOpcode("INVOKESTATIC", 184, 5);
      addOpcode("INVOKEINTERFACE", 185, 5);
      addOpcode("NEW", 187, 3);
      addOpcode("NEWARRAY", 188, 1);
      addOpcode("ANEWARRAY", 189, 3);
      addOpcode("ARRAYLENGTH", 190, 0);
      addOpcode("ATHROW", 191, 0);
      addOpcode("CHECKCAST", 192, 3);
      addOpcode("INSTANCEOF", 193, 3);
      addOpcode("MONITORENTER", 194, 0);
      addOpcode("MONITOREXIT", 195, 0);
      addOpcode("MULTIANEWARRAY", 197, 9);
      addOpcode("IFNULL", 198, 6);
      addOpcode("IFNONNULL", 199, 6);
      String[] var0 = SAXCodeAdapter.TYPES;

      for (int var1 = 0; var1 < var0.length; var1++) {
         TYPES.put(var0[var1], new Integer(var1));
      }
   }

   final class AnnotationDefaultRule extends ASMContentHandler.Rule {
      @Override
      public void begin(String var1, Attributes var2) {
         MethodVisitor var3 = (MethodVisitor)ASMContentHandler.this.peek();
         ASMContentHandler.this.push(var3 == null ? null : var3.visitAnnotationDefault());
      }

      @Override
      public void end(String var1) {
         AnnotationVisitor var2 = (AnnotationVisitor)ASMContentHandler.this.pop();
         if (var2 != null) {
            var2.visitEnd();
         }
      }
   }

   final class AnnotationParameterRule extends ASMContentHandler.Rule {
      @Override
      public void begin(String var1, Attributes var2) {
         int var3 = Integer.parseInt(var2.getValue("parameter"));
         String var4 = var2.getValue("desc");
         boolean var5 = Boolean.valueOf(var2.getValue("visible"));
         ASMContentHandler.this.push(((MethodVisitor)ASMContentHandler.this.peek()).visitParameterAnnotation(var3, var4, var5));
      }

      @Override
      public void end(String var1) {
         AnnotationVisitor var2 = (AnnotationVisitor)ASMContentHandler.this.pop();
         if (var2 != null) {
            var2.visitEnd();
         }
      }
   }

   final class AnnotationRule extends ASMContentHandler.Rule {
      @Override
      public void begin(String var1, Attributes var2) {
         String var3 = var2.getValue("desc");
         boolean var4 = Boolean.valueOf(var2.getValue("visible"));
         Object var5 = ASMContentHandler.this.peek();
         if (var5 instanceof ClassVisitor) {
            ASMContentHandler.this.push(((ClassVisitor)var5).visitAnnotation(var3, var4));
         } else if (var5 instanceof FieldVisitor) {
            ASMContentHandler.this.push(((FieldVisitor)var5).visitAnnotation(var3, var4));
         } else if (var5 instanceof MethodVisitor) {
            ASMContentHandler.this.push(((MethodVisitor)var5).visitAnnotation(var3, var4));
         }
      }

      @Override
      public void end(String var1) {
         AnnotationVisitor var2 = (AnnotationVisitor)ASMContentHandler.this.pop();
         if (var2 != null) {
            var2.visitEnd();
         }
      }
   }

   final class AnnotationValueAnnotationRule extends ASMContentHandler.Rule {
      @Override
      public void begin(String var1, Attributes var2) {
         AnnotationVisitor var3 = (AnnotationVisitor)ASMContentHandler.this.peek();
         ASMContentHandler.this.push(var3 == null ? null : var3.visitAnnotation(var2.getValue("name"), var2.getValue("desc")));
      }

      @Override
      public void end(String var1) {
         AnnotationVisitor var2 = (AnnotationVisitor)ASMContentHandler.this.pop();
         if (var2 != null) {
            var2.visitEnd();
         }
      }
   }

   final class AnnotationValueArrayRule extends ASMContentHandler.Rule {
      @Override
      public void begin(String var1, Attributes var2) {
         AnnotationVisitor var3 = (AnnotationVisitor)ASMContentHandler.this.peek();
         ASMContentHandler.this.push(var3 == null ? null : var3.visitArray(var2.getValue("name")));
      }

      @Override
      public void end(String var1) {
         AnnotationVisitor var2 = (AnnotationVisitor)ASMContentHandler.this.pop();
         if (var2 != null) {
            var2.visitEnd();
         }
      }
   }

   final class AnnotationValueEnumRule extends ASMContentHandler.Rule {
      @Override
      public void begin(String var1, Attributes var2) {
         AnnotationVisitor var3 = (AnnotationVisitor)ASMContentHandler.this.peek();
         if (var3 != null) {
            var3.visitEnum(var2.getValue("name"), var2.getValue("desc"), var2.getValue("value"));
         }
      }
   }

   final class AnnotationValueRule extends ASMContentHandler.Rule {
      @Override
      public void begin(String var1, Attributes var2) throws SAXException {
         AnnotationVisitor var3 = (AnnotationVisitor)ASMContentHandler.this.peek();
         if (var3 != null) {
            var3.visit(var2.getValue("name"), this.getValue(var2.getValue("desc"), var2.getValue("value")));
         }
      }
   }

   final class ClassRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) {
         int var3 = Integer.parseInt(var2.getValue("major"));
         int var4 = Integer.parseInt(var2.getValue("minor"));
         HashMap var5 = new HashMap();
         var5.put("version", new Integer(var4 << 16 | var3));
         var5.put("access", var2.getValue("access"));
         var5.put("name", var2.getValue("name"));
         var5.put("parent", var2.getValue("parent"));
         var5.put("source", var2.getValue("source"));
         var5.put("signature", var2.getValue("signature"));
         var5.put("interfaces", new ArrayList());
         ASMContentHandler.this.push(var5);
      }
   }

   final class ExceptionRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) {
         ((ArrayList)((HashMap)ASMContentHandler.this.peek()).get("exceptions")).add(var2.getValue("name"));
      }
   }

   final class ExceptionsRule extends ASMContentHandler.Rule {
      @Override
      public final void end(String var1) {
         HashMap var2 = (HashMap)ASMContentHandler.this.pop();
         int var3 = this.getAccess((String)var2.get("access"));
         String var4 = (String)var2.get("name");
         String var5 = (String)var2.get("desc");
         String var6 = (String)var2.get("signature");
         ArrayList var7 = (ArrayList)var2.get("exceptions");
         String[] var8 = var7.toArray(new String[var7.size()]);
         ASMContentHandler.this.push(ASMContentHandler.this.cv.visitMethod(var3, var4, var5, var6, var8));
      }
   }

   final class FieldRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) throws SAXException {
         int var3 = this.getAccess(var2.getValue("access"));
         String var4 = var2.getValue("name");
         String var5 = var2.getValue("signature");
         String var6 = var2.getValue("desc");
         Object var7 = this.getValue(var6, var2.getValue("value"));
         ASMContentHandler.this.push(ASMContentHandler.this.cv.visitField(var3, var4, var6, var5, var7));
      }

      @Override
      public void end(String var1) {
         ((FieldVisitor)ASMContentHandler.this.pop()).visitEnd();
      }
   }

   final class FrameRule extends ASMContentHandler.Rule {
      @Override
      public void begin(String var1, Attributes var2) {
         HashMap var3 = new HashMap();
         var3.put("local", new ArrayList());
         var3.put("stack", new ArrayList());
         ASMContentHandler.this.push(var2.getValue("type"));
         ASMContentHandler.this.push(var2.getValue("count") == null ? "0" : var2.getValue("count"));
         ASMContentHandler.this.push(var3);
      }

      @Override
      public void end(String var1) {
         HashMap var2 = (HashMap)ASMContentHandler.this.pop();
         ArrayList var3 = (ArrayList)var2.get("local");
         int var4 = var3.size();
         Object[] var5 = var3.toArray();
         ArrayList var6 = (ArrayList)var2.get("stack");
         int var7 = var6.size();
         Object[] var8 = var6.toArray();
         String var9 = (String)ASMContentHandler.this.pop();
         String var10 = (String)ASMContentHandler.this.pop();
         if ("NEW".equals(var10)) {
            this.getCodeVisitor().visitFrame(-1, var4, var5, var7, var8);
         } else if ("FULL".equals(var10)) {
            this.getCodeVisitor().visitFrame(0, var4, var5, var7, var8);
         } else if ("APPEND".equals(var10)) {
            this.getCodeVisitor().visitFrame(1, var4, var5, 0, null);
         } else if ("CHOP".equals(var10)) {
            this.getCodeVisitor().visitFrame(2, Integer.parseInt(var9), null, 0, null);
         } else if ("SAME".equals(var10)) {
            this.getCodeVisitor().visitFrame(3, 0, null, 0, null);
         } else if ("SAME1".equals(var10)) {
            this.getCodeVisitor().visitFrame(4, 0, null, var7, var8);
         }
      }
   }

   final class FrameTypeRule extends ASMContentHandler.Rule {
      @Override
      public void begin(String var1, Attributes var2) {
         ArrayList var3 = (ArrayList)((HashMap)ASMContentHandler.this.peek()).get(var1);
         String var4 = var2.getValue("type");
         if ("uninitialized".equals(var4)) {
            var3.add(this.getLabel(var2.getValue("label")));
         } else {
            Integer var5 = ASMContentHandler.TYPES.get(var4);
            if (var5 == null) {
               var3.add(var4);
            } else {
               var3.add(var5);
            }
         }
      }
   }

   final class InnerClassRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) {
         int var3 = this.getAccess(var2.getValue("access"));
         String var4 = var2.getValue("name");
         String var5 = var2.getValue("outerName");
         String var6 = var2.getValue("innerName");
         ASMContentHandler.this.cv.visitInnerClass(var4, var5, var6, var3);
      }
   }

   final class InsnAnnotationRule extends ASMContentHandler.Rule {
      @Override
      public void begin(String var1, Attributes var2) {
         String var3 = var2.getValue("desc");
         boolean var4 = Boolean.valueOf(var2.getValue("visible"));
         int var5 = Integer.parseInt(var2.getValue("typeRef"));
         TypePath var6 = TypePath.fromString(var2.getValue("typePath"));
         ASMContentHandler.this.push(((MethodVisitor)ASMContentHandler.this.peek()).visitInsnAnnotation(var5, var6, var3, var4));
      }

      @Override
      public void end(String var1) {
         AnnotationVisitor var2 = (AnnotationVisitor)ASMContentHandler.this.pop();
         if (var2 != null) {
            var2.visitEnd();
         }
      }
   }

   final class InterfaceRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) {
         ((ArrayList)((HashMap)ASMContentHandler.this.peek()).get("interfaces")).add(var2.getValue("name"));
      }
   }

   final class InterfacesRule extends ASMContentHandler.Rule {
      @Override
      public final void end(String var1) {
         HashMap var2 = (HashMap)ASMContentHandler.this.pop();
         int var3 = (Integer)var2.get("version");
         int var4 = this.getAccess((String)var2.get("access"));
         String var5 = (String)var2.get("name");
         String var6 = (String)var2.get("signature");
         String var7 = (String)var2.get("parent");
         ArrayList var8 = (ArrayList)var2.get("interfaces");
         String[] var9 = var8.toArray(new String[var8.size()]);
         ASMContentHandler.this.cv.visit(var3, var4, var5, var6, var7, var9);
         ASMContentHandler.this.push(ASMContentHandler.this.cv);
      }
   }

   final class InvokeDynamicBsmArgumentsRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) throws SAXException {
         ArrayList var3 = (ArrayList)ASMContentHandler.this.peek();
         var3.add(this.getValue(var2.getValue("desc"), var2.getValue("cst")));
      }
   }

   final class InvokeDynamicRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) throws SAXException {
         ASMContentHandler.this.push(var2.getValue("name"));
         ASMContentHandler.this.push(var2.getValue("desc"));
         ASMContentHandler.this.push(this.decodeHandle(var2.getValue("bsm")));
         ASMContentHandler.this.push(new ArrayList());
      }

      @Override
      public final void end(String var1) {
         ArrayList var2 = (ArrayList)ASMContentHandler.this.pop();
         Handle var3 = (Handle)ASMContentHandler.this.pop();
         String var4 = (String)ASMContentHandler.this.pop();
         String var5 = (String)ASMContentHandler.this.pop();
         this.getCodeVisitor().visitInvokeDynamicInsn(var5, var4, var3, var2.toArray());
      }
   }

   final class LabelRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) {
         this.getCodeVisitor().visitLabel(this.getLabel(var2.getValue("name")));
      }
   }

   final class LineNumberRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) {
         int var3 = Integer.parseInt(var2.getValue("line"));
         Label var4 = this.getLabel(var2.getValue("start"));
         this.getCodeVisitor().visitLineNumber(var3, var4);
      }
   }

   final class LocalVarRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) {
         String var3 = var2.getValue("name");
         String var4 = var2.getValue("desc");
         String var5 = var2.getValue("signature");
         Label var6 = this.getLabel(var2.getValue("start"));
         Label var7 = this.getLabel(var2.getValue("end"));
         int var8 = Integer.parseInt(var2.getValue("var"));
         this.getCodeVisitor().visitLocalVariable(var3, var4, var5, var6, var7, var8);
      }
   }

   final class LocalVariableAnnotationRule extends ASMContentHandler.Rule {
      @Override
      public void begin(String var1, Attributes var2) {
         String var3 = var2.getValue("desc");
         boolean var4 = Boolean.valueOf(var2.getValue("visible"));
         int var5 = Integer.parseInt(var2.getValue("typeRef"));
         TypePath var6 = TypePath.fromString(var2.getValue("typePath"));
         String[] var7 = var2.getValue("start").split(" ");
         Label[] var8 = new Label[var7.length];

         for (int var9 = 0; var9 < var8.length; var9++) {
            var8[var9] = this.getLabel(var7[var9]);
         }

         String[] var14 = var2.getValue("end").split(" ");
         Label[] var10 = new Label[var14.length];

         for (int var11 = 0; var11 < var10.length; var11++) {
            var10[var11] = this.getLabel(var14[var11]);
         }

         String[] var15 = var2.getValue("index").split(" ");
         int[] var12 = new int[var15.length];

         for (int var13 = 0; var13 < var12.length; var13++) {
            var12[var13] = Integer.parseInt(var15[var13]);
         }

         ASMContentHandler.this.push(((MethodVisitor)ASMContentHandler.this.peek()).visitLocalVariableAnnotation(var5, var6, var8, var10, var12, var3, var4));
      }

      @Override
      public void end(String var1) {
         AnnotationVisitor var2 = (AnnotationVisitor)ASMContentHandler.this.pop();
         if (var2 != null) {
            var2.visitEnd();
         }
      }
   }

   final class LookupSwitchLabelRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) {
         HashMap var3 = (HashMap)ASMContentHandler.this.peek();
         ((ArrayList)var3.get("labels")).add(this.getLabel(var2.getValue("name")));
         ((ArrayList)var3.get("keys")).add(var2.getValue("key"));
      }
   }

   final class LookupSwitchRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) {
         HashMap var3 = new HashMap();
         var3.put("dflt", var2.getValue("dflt"));
         var3.put("labels", new ArrayList());
         var3.put("keys", new ArrayList());
         ASMContentHandler.this.push(var3);
      }

      @Override
      public final void end(String var1) {
         HashMap var2 = (HashMap)ASMContentHandler.this.pop();
         Label var3 = this.getLabel(var2.get("dflt"));
         ArrayList var4 = (ArrayList)var2.get("keys");
         ArrayList var5 = (ArrayList)var2.get("labels");
         Label[] var6 = var5.toArray(new Label[var5.size()]);
         int[] var7 = new int[var4.size()];

         for (int var8 = 0; var8 < var7.length; var8++) {
            var7[var8] = Integer.parseInt((String)var4.get(var8));
         }

         this.getCodeVisitor().visitLookupSwitchInsn(var3, var7, var6);
      }
   }

   final class MaxRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) {
         int var3 = Integer.parseInt(var2.getValue("maxStack"));
         int var4 = Integer.parseInt(var2.getValue("maxLocals"));
         this.getCodeVisitor().visitMaxs(var3, var4);
      }
   }

   final class MethodParameterRule extends ASMContentHandler.Rule {
      @Override
      public void begin(String var1, Attributes var2) {
         String var3 = var2.getValue("name");
         int var4 = this.getAccess(var2.getValue("access"));
         this.getCodeVisitor().visitParameter(var3, var4);
      }
   }

   final class MethodRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) {
         ASMContentHandler.this.labels = new HashMap<>();
         HashMap var3 = new HashMap();
         var3.put("access", var2.getValue("access"));
         var3.put("name", var2.getValue("name"));
         var3.put("desc", var2.getValue("desc"));
         var3.put("signature", var2.getValue("signature"));
         var3.put("exceptions", new ArrayList());
         ASMContentHandler.this.push(var3);
      }

      @Override
      public final void end(String var1) {
         ((MethodVisitor)ASMContentHandler.this.pop()).visitEnd();
         ASMContentHandler.this.labels = null;
      }
   }

   static final class Opcode {
      public final int opcode;
      public final int type;

      Opcode(int var1, int var2) {
         this.opcode = var1;
         this.type = var2;
      }
   }

   private interface OpcodeGroup {
      int INSN = 0;
      int INSN_INT = 1;
      int INSN_VAR = 2;
      int INSN_TYPE = 3;
      int INSN_FIELD = 4;
      int INSN_METHOD = 5;
      int INSN_JUMP = 6;
      int INSN_LDC = 7;
      int INSN_IINC = 8;
      int INSN_MULTIANEWARRAY = 9;
   }

   final class OpcodesRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) throws SAXException {
         ASMContentHandler.Opcode var3 = ASMContentHandler.OPCODES.get(var1);
         if (var3 == null) {
            throw new SAXException("Invalid element: " + var1 + " at " + ASMContentHandler.this.match);
         }

         switch (var3.type) {
            case 0:
               this.getCodeVisitor().visitInsn(var3.opcode);
               break;
            case 1:
               this.getCodeVisitor().visitIntInsn(var3.opcode, Integer.parseInt(var2.getValue("value")));
               break;
            case 2:
               this.getCodeVisitor().visitVarInsn(var3.opcode, Integer.parseInt(var2.getValue("var")));
               break;
            case 3:
               this.getCodeVisitor().visitTypeInsn(var3.opcode, var2.getValue("desc"));
               break;
            case 4:
               this.getCodeVisitor().visitFieldInsn(var3.opcode, var2.getValue("owner"), var2.getValue("name"), var2.getValue("desc"));
               break;
            case 5:
               this.getCodeVisitor()
                  .visitMethodInsn(var3.opcode, var2.getValue("owner"), var2.getValue("name"), var2.getValue("desc"), var2.getValue("itf").equals("true"));
               break;
            case 6:
               this.getCodeVisitor().visitJumpInsn(var3.opcode, this.getLabel(var2.getValue("label")));
               break;
            case 7:
               this.getCodeVisitor().visitLdcInsn(this.getValue(var2.getValue("desc"), var2.getValue("cst")));
               break;
            case 8:
               this.getCodeVisitor().visitIincInsn(Integer.parseInt(var2.getValue("var")), Integer.parseInt(var2.getValue("inc")));
               break;
            case 9:
               this.getCodeVisitor().visitMultiANewArrayInsn(var2.getValue("desc"), Integer.parseInt(var2.getValue("dims")));
               break;
            default:
               throw new Error("Internal error");
         }
      }
   }

   final class OuterClassRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) {
         String var3 = var2.getValue("owner");
         String var4 = var2.getValue("name");
         String var5 = var2.getValue("desc");
         ASMContentHandler.this.cv.visitOuterClass(var3, var4, var5);
      }
   }

   protected abstract class Rule {
      public void begin(String var1, Attributes var2) throws SAXException {
      }

      public void end(String var1) {
      }

      protected final Object getValue(String var1, String var2) throws SAXException {
         Object var3 = null;
         if (var2 != null) {
            if ("Ljava/lang/String;".equals(var1)) {
               var3 = this.decode(var2);
            } else if ("Ljava/lang/Integer;".equals(var1) || "I".equals(var1) || "S".equals(var1) || "B".equals(var1) || "C".equals(var1) || "Z".equals(var1)) {
               var3 = new Integer(var2);
            } else if ("Ljava/lang/Short;".equals(var1)) {
               var3 = new Short(var2);
            } else if ("Ljava/lang/Byte;".equals(var1)) {
               var3 = new Byte(var2);
            } else if ("Ljava/lang/Character;".equals(var1)) {
               var3 = new Character(this.decode(var2).charAt(0));
            } else if ("Ljava/lang/Boolean;".equals(var1)) {
               var3 = Boolean.valueOf(var2);
            } else if ("Ljava/lang/Long;".equals(var1) || "J".equals(var1)) {
               var3 = new Long(var2);
            } else if ("Ljava/lang/Float;".equals(var1) || "F".equals(var1)) {
               var3 = new Float(var2);
            } else if (!"Ljava/lang/Double;".equals(var1) && !"D".equals(var1)) {
               if (Type.getDescriptor(Type.class).equals(var1)) {
                  var3 = Type.getType(var2);
               } else {
                  if (!Type.getDescriptor(Handle.class).equals(var1)) {
                     throw new SAXException("Invalid value:" + var2 + " desc:" + var1 + " ctx:" + this);
                  }

                  var3 = this.decodeHandle(var2);
               }
            } else {
               var3 = new Double(var2);
            }
         }

         return var3;
      }

      Handle decodeHandle(String var1) throws SAXException {
         try {
            int var2 = var1.indexOf(46);
            int var3 = var1.indexOf(40, var2 + 1);
            int var4 = var1.lastIndexOf(40);
            int var5 = Integer.parseInt(var1.substring(var4 + 1, var1.length() - 1));
            String var6 = var1.substring(0, var2);
            String var7 = var1.substring(var2 + 1, var3);
            String var8 = var1.substring(var3, var4 - 1);
            return new Handle(var5, var6, var7, var8);
         } catch (RuntimeException var9) {
            throw new SAXException("Malformed handle " + var1, var9);
         }
      }

      private final String decode(String var1) throws SAXException {
         StringBuffer var2 = new StringBuffer(var1.length());

         try {
            for (int var3 = 0; var3 < var1.length(); var3++) {
               char var4 = var1.charAt(var3);
               if (var4 == '\\') {
                  var4 = var1.charAt(++var3);
                  if (var4 == '\\') {
                     var2.append('\\');
                  } else {
                     var2.append((char)Integer.parseInt(var1.substring(++var3, var3 + 4), 16));
                     var3 += 3;
                  }
               } else {
                  var2.append(var4);
               }
            }
         } catch (RuntimeException var5) {
            throw new SAXException(var5);
         }

         return var2.toString();
      }

      protected final Label getLabel(Object var1) {
         Label var2 = ASMContentHandler.this.labels.get(var1);
         if (var2 == null) {
            var2 = new Label();
            ASMContentHandler.this.labels.put(var1, var2);
         }

         return var2;
      }

      protected final MethodVisitor getCodeVisitor() {
         return (MethodVisitor)ASMContentHandler.this.peek();
      }

      protected final int getAccess(String var1) {
         int var2 = 0;
         if (var1.indexOf("public") != -1) {
            var2 |= 1;
         }

         if (var1.indexOf("private") != -1) {
            var2 |= 2;
         }

         if (var1.indexOf("protected") != -1) {
            var2 |= 4;
         }

         if (var1.indexOf("static") != -1) {
            var2 |= 8;
         }

         if (var1.indexOf("final") != -1) {
            var2 |= 16;
         }

         if (var1.indexOf("super") != -1) {
            var2 |= 32;
         }

         if (var1.indexOf("synchronized") != -1) {
            var2 |= 32;
         }

         if (var1.indexOf("volatile") != -1) {
            var2 |= 64;
         }

         if (var1.indexOf("bridge") != -1) {
            var2 |= 64;
         }

         if (var1.indexOf("varargs") != -1) {
            var2 |= 128;
         }

         if (var1.indexOf("transient") != -1) {
            var2 |= 128;
         }

         if (var1.indexOf("native") != -1) {
            var2 |= 256;
         }

         if (var1.indexOf("interface") != -1) {
            var2 |= 512;
         }

         if (var1.indexOf("abstract") != -1) {
            var2 |= 1024;
         }

         if (var1.indexOf("strict") != -1) {
            var2 |= 2048;
         }

         if (var1.indexOf("synthetic") != -1) {
            var2 |= 4096;
         }

         if (var1.indexOf("annotation") != -1) {
            var2 |= 8192;
         }

         if (var1.indexOf("enum") != -1) {
            var2 |= 16384;
         }

         if (var1.indexOf("deprecated") != -1) {
            var2 |= 131072;
         }

         if (var1.indexOf("mandated") != -1) {
            var2 |= 32768;
         }

         return var2;
      }
   }

   static final class RuleSet {
      private final HashMap<String, Object> rules = new HashMap<>();
      private final ArrayList<String> lpatterns = new ArrayList<>();
      private final ArrayList<String> rpatterns = new ArrayList<>();

      public void add(String var1, Object var2) {
         String var3 = var1;
         if (var1.startsWith("*/")) {
            var3 = var1.substring(1);
            this.lpatterns.add(var3);
         } else if (var1.endsWith("/*")) {
            var3 = var1.substring(0, var1.length() - 1);
            this.rpatterns.add(var3);
         }

         this.rules.put(var3, var2);
      }

      public Object match(String var1) {
         if (this.rules.containsKey(var1)) {
            return this.rules.get(var1);
         }

         int var2 = var1.lastIndexOf(47);

         for (String var4 : this.lpatterns) {
            if (var1.substring(var2).endsWith(var4)) {
               return this.rules.get(var4);
            }
         }

         for (String var6 : this.rpatterns) {
            if (var1.startsWith(var6)) {
               return this.rules.get(var6);
            }
         }

         return null;
      }
   }

   final class SourceRule extends ASMContentHandler.Rule {
      @Override
      public void begin(String var1, Attributes var2) {
         String var3 = var2.getValue("file");
         String var4 = var2.getValue("debug");
         ASMContentHandler.this.cv.visitSource(var3, var4);
      }
   }

   final class TableSwitchLabelRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) {
         ((ArrayList)((HashMap)ASMContentHandler.this.peek()).get("labels")).add(this.getLabel(var2.getValue("name")));
      }
   }

   final class TableSwitchRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) {
         HashMap var3 = new HashMap();
         var3.put("min", var2.getValue("min"));
         var3.put("max", var2.getValue("max"));
         var3.put("dflt", var2.getValue("dflt"));
         var3.put("labels", new ArrayList());
         ASMContentHandler.this.push(var3);
      }

      @Override
      public final void end(String var1) {
         HashMap var2 = (HashMap)ASMContentHandler.this.pop();
         int var3 = Integer.parseInt((String)var2.get("min"));
         int var4 = Integer.parseInt((String)var2.get("max"));
         Label var5 = this.getLabel(var2.get("dflt"));
         ArrayList var6 = (ArrayList)var2.get("labels");
         Label[] var7 = var6.toArray(new Label[var6.size()]);
         this.getCodeVisitor().visitTableSwitchInsn(var3, var4, var5, var7);
      }
   }

   final class TryCatchAnnotationRule extends ASMContentHandler.Rule {
      @Override
      public void begin(String var1, Attributes var2) {
         String var3 = var2.getValue("desc");
         boolean var4 = Boolean.valueOf(var2.getValue("visible"));
         int var5 = Integer.parseInt(var2.getValue("typeRef"));
         TypePath var6 = TypePath.fromString(var2.getValue("typePath"));
         ASMContentHandler.this.push(((MethodVisitor)ASMContentHandler.this.peek()).visitTryCatchAnnotation(var5, var6, var3, var4));
      }

      @Override
      public void end(String var1) {
         AnnotationVisitor var2 = (AnnotationVisitor)ASMContentHandler.this.pop();
         if (var2 != null) {
            var2.visitEnd();
         }
      }
   }

   final class TryCatchRule extends ASMContentHandler.Rule {
      @Override
      public final void begin(String var1, Attributes var2) {
         Label var3 = this.getLabel(var2.getValue("start"));
         Label var4 = this.getLabel(var2.getValue("end"));
         Label var5 = this.getLabel(var2.getValue("handler"));
         String var6 = var2.getValue("type");
         this.getCodeVisitor().visitTryCatchBlock(var3, var4, var5, var6);
      }
   }

   final class TypeAnnotationRule extends ASMContentHandler.Rule {
      @Override
      public void begin(String var1, Attributes var2) {
         String var3 = var2.getValue("desc");
         boolean var4 = Boolean.valueOf(var2.getValue("visible"));
         int var5 = Integer.parseInt(var2.getValue("typeRef"));
         TypePath var6 = TypePath.fromString(var2.getValue("typePath"));
         Object var7 = ASMContentHandler.this.peek();
         if (var7 instanceof ClassVisitor) {
            ASMContentHandler.this.push(((ClassVisitor)var7).visitTypeAnnotation(var5, var6, var3, var4));
         } else if (var7 instanceof FieldVisitor) {
            ASMContentHandler.this.push(((FieldVisitor)var7).visitTypeAnnotation(var5, var6, var3, var4));
         } else if (var7 instanceof MethodVisitor) {
            ASMContentHandler.this.push(((MethodVisitor)var7).visitTypeAnnotation(var5, var6, var3, var4));
         }
      }

      @Override
      public void end(String var1) {
         AnnotationVisitor var2 = (AnnotationVisitor)ASMContentHandler.this.pop();
         if (var2 != null) {
            var2.visitEnd();
         }
      }
   }
}
