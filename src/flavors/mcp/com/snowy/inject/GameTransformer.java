package com.snowy.inject;

import com.snowy.auth.S;
import java.lang.instrument.ClassFileTransformer;
import java.security.ProtectionDomain;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.LineNumberNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

final class GameTransformer implements ClassFileTransformer {
   private final Names names;
   private final ClassLoader gameLoader;
   private final Map<String, List<Hook>> byOwner = new HashMap<>();
   private final Set<String> owners = new HashSet<>();
   private final List<Hook> propagateHooks = new ArrayList<>();
   private final Set<String> propagateBases = new HashSet<>();
   private int applied;
   private final List<Hook> allHooks;
   private final Set<Hook> bound = Collections.synchronizedSet(new HashSet<>());
   private final Set<String> seenOwners = Collections.synchronizedSet(new HashSet<>());

   GameTransformer(Names var1, List<Hook> var2) {
      this.names = var1;
      this.gameLoader = GameTransformer.class.getClassLoader();
      this.allHooks = var2;

      for (Hook var4 : var2) {
         String var5 = var1.type(var4.owner);
         this.owners.add(var5);
         List var6 = this.byOwner.get(var5);
         if (var6 == null) {
            var6 = new ArrayList();
            this.byOwner.put(var5, var6);
         }

         var6.add(var4);
         if (var4.propagateToSubclasses) {
            this.propagateHooks.add(var4);
            this.propagateBases.add(var5);
         }
      }
   }

   boolean handles(String var1) {
      return this.owners.contains(var1);
   }

   boolean handlesSubclass(Class<?> var1) {
      if (this.propagateBases.isEmpty()) {
         return false;
      }

      for (Class var2 = var1.getSuperclass(); var2 != null; var2 = var2.getSuperclass()) {
         if (this.propagateBases.contains(var2.getName().replace('.', '/'))) {
            return true;
         }
      }

      return false;
   }

   int appliedCount() {
      return this.applied;
   }

   void report() {
      ArrayList var1 = new ArrayList();
      ArrayList var2 = new ArrayList();
      HashSet var3 = new HashSet();

      for (Hook var5 : this.allHooks) {
         if (!this.bound.contains(var5) && this.seenOwners.contains(this.names.type(var5.owner))) {
            String var6 = var5.owner.substring(var5.owner.lastIndexOf(47) + 1) + S.d("wpE=", -330261464) + var5.method;
            String var7 = var5.hookMethod + S.d("Z8rSyQ==", -1042177051) + var6 + S.d("X1k=", -161612556);
            if (var3.add(var7)) {
               (!var5.optional && !var5.optionalTarget ? var1 : var2).add(var7);
            }
         }
      }

      if (!var1.isEmpty()) {
         InjectLog.err(
            S.d("iC5uxT/Nr/jY9uB10fE6S7Od", 1617817376)
               + var1.size()
               + S.d(
                  "xbNGvfTDCDWGiqmx71NVQhFvUGxbeF0p1sYaLmHDQ1qixYr3Dqk029UNggOXStPujoG9YRVX/C14ZVuwYRQF9B0D7os126XO4zG+O4aAEBbPzwUKMQ8YJdoqCu93xZr6TuZ0yiPR3k5eN77KMY1Za6FPBatCCtDsKwoaA0Jwp/7HhHaF8r7n531sh3HrmCzVbjTo/G/0BzHMdANJx2jdiz0B0HU=",
                  -1526919527
               )
               + var1
         );
      }

      if (!var2.isEmpty()) {
         InjectLog.out(
            S.d("Rr++7edMxXEJaUO6NJ593WRi", -585242839)
               + var2.size()
               + S.d(
                  "OifcgDP+Ww3nJB2rNP1eU2Ig40zLlpIS1jIwCR9TWmNx5fkyAbfUMojeud1i5fc2oB3RGZ0zv0Pqn391+wztYExdG2IPqmxMN+9udzekZ2AFe4dlwalbphYEgHp2YWrk2sEetklN9G5404pSSnd96Aq7MLh8fb4AB90hhK5oMJW7hcXeardYZLOXqNY68A==",
                  -1589519074
               )
               + var2
         );
      }
   }

   @Override
   public byte[] transform(ClassLoader var1, String var2, Class<?> var3, ProtectionDomain var4, byte[] var5) {
      if (var2 != null && var1 == this.gameLoader) {
         boolean var6 = this.owners.contains(var2);
         if (var6) {
            this.seenOwners.add(var2);
         }

         Set var7 = null;

         ClassReader var9;
         ClassNode var10;
         try {
            var9 = new ClassReader(var5);
            var10 = new ClassNode();
            var9.accept(var10, 0);
         } catch (Throwable var16) {
            return null;
         }

         List var8;
         if (var6) {
            var8 = this.byOwner.get(var2);
         } else {
            if (this.propagateBases.isEmpty() || !this.chainHitsBase(var3, var10.superName)) {
               return null;
            }

            var8 = this.propagateHooks;
            var7 = var3 != null ? chainNames(var3) : this.chainNames(var10.superName, var2);
         }

         try {
            boolean var11 = false;

            for (Hook var13 : var8) {
               MethodNode var14 = this.findMethod(var10, var13);
               if (var14 == null) {
                  if (!var13.optionalTarget && var6) {
                     InjectLog.err(
                        S.d("SHHXMsNvwfBOB7U1pqOJn6s+NKBs/3NyBUBz1OT70sSKJU7tnYuvAy7OwTHzcKmmSofJl9FIeJc7HoSIwT3lOQ==", -1196629255)
                           + var13.owner
                           + S.d("l3k=", -404212440)
                           + var13.method
                           + var13.desc
                           + S.d("dFeBjg==", 788804335)
                           + var13.hookMethod
                           + S.d("PwA=", -1170750195)
                     );
                  }
               } else if (this.apply(var13, var14, var7)) {
                  var11 = true;
                  this.applied++;
                  this.bound.add(var13);
                  if (!var6) {
                     InjectLog.out(
                        S.d("HbFRh4/Jpb41i0FkNuNhwplLdZxDZxl5lVQgTenu/SO5ig==", -582484471)
                           + var13.hookMethod
                           + S.d("bKGS9UQPubiIbKOSRoPBbh2IYY6ygjY/UHE=", 1852570206)
                           + var2
                     );
                  }
               }
            }

            if (!var11) {
               return null;
            }

            ClassWriter var17 = new ClassWriter(var9, 2) {
               @Override
               protected String getCommonSuperClass(String var1, String var2x) {
                  return GameTransformer.this.commonSuperClass(var1, var2x);
               }
            };
            var10.accept(var17);
            return var17.toByteArray();
         } catch (Throwable var15) {
            InjectLog.err(
               S.d("/BxwhLQjugKsfthFHXPxXyxJPR/s6EMFFL504S4GfUzYvv2LsxsvBm2+iHM=", 106829087) + var2 + S.d("WmZeYfq5ea2Vjtu/phlqygIY", -345917606) + var15, var15
            );
            return null;
         }
      } else {
         return null;
      }
   }

   private String commonSuperClass(String var1, String var2) {
      if (var1.equals(var2)) {
         return var1;
      }

      try {
         Class var3 = Class.forName(var1.replace('/', '.'), false, this.gameLoader);
         Class var4 = Class.forName(var2.replace('/', '.'), false, this.gameLoader);
         if (var3.isAssignableFrom(var4)) {
            return var1;
         }

         if (var4.isAssignableFrom(var3)) {
            return var2;
         }

         if (!var3.isInterface() && !var4.isInterface()) {
            Class var5 = var3;

            do {
               var5 = var5.getSuperclass();
            } while (var5 != null && !var5.isAssignableFrom(var4));

            return var5 == null ? S.d("lW6L8zGk8eWAUwxJaPh8cEZPFG8Iuk8ukW/3q2V/NOg=", -768024401) : var5.getName().replace('.', '/');
         } else {
            return S.d("hoGv7sg2oPz/ykxsebA/LUZAoWYRsfNC9Zutt8h8mWo=", 846662103);
         }
      } catch (Throwable var6) {
         return S.d("lsA1n+ObxHCq6QMYITmBipKKJX3k9/K3D4QSuFBw+X0=", 260698919);
      }
   }

   private MethodNode findMethod(ClassNode var1, Hook var2) {
      String var3 = this.names.method(var2.owner, var2.method, var2.desc);
      String var4 = this.names.desc(var2.desc);

      for (Object var6 : var1.methods) {
         MethodNode var7 = (MethodNode)var6;
         if (var7.name.equals(var3) && var7.desc.equals(var4)) {
            return var7;
         }
      }

      return null;
   }

   private static Set<String> chainNames(Class<?> var0) {
      HashSet var1 = new HashSet();

      for (Class var2 = var0; var2 != null; var2 = var2.getSuperclass()) {
         var1.add(var2.getName().replace('.', '/'));
      }

      return var1;
   }

   private Set<String> chainNames(String var1, String var2) {
      HashSet var3 = new HashSet();
      var3.add(var2);
      var3.addAll(this.ancestorNames(var1));
      return var3;
   }

   private Set<String> ancestorNames(String var1) {
      HashSet var2 = new HashSet();
      String var3 = var1;

      while (var3 != null) {
         var2.add(var3);

         try {
            Class var4 = Class.forName(var3.replace('/', '.'), false, this.gameLoader).getSuperclass();
            var3 = var4 == null ? null : var4.getName().replace('.', '/');
         } catch (Throwable var5) {
            break;
         }
      }

      return var2;
   }

   private boolean chainHitsBase(Class<?> var1, String var2) {
      if (var1 != null) {
         return this.handlesSubclass(var1);
      }

      for (String var4 : this.ancestorNames(var2)) {
         if (this.propagateBases.contains(var4)) {
            return true;
         }
      }

      return false;
   }

   private boolean apply(Hook var1, MethodNode var2, Set<String> var3) {
      switch (var1.kind) {
         case VOID_HEAD:
            var2.instructions.insert(var1.typed ? this.callTyped(var1, var2) : this.call(var1));
            return true;
         case CANCEL_VOID_HEAD:
            var2.instructions.insert(this.cancel(var1, var2));
            return true;
         case VOID_RETURN:
            return this.insertBeforeReturns(var1, var2);
         case AFTER_INVOKE:
         case BEFORE_INVOKE:
            return this.insertAroundInvoke(var1, var2);
         case FIELD_REDIRECT:
            return this.redirectField(var1, var2, var3);
         case LOCAL_WRAP_HEAD:
            var2.instructions.insert(this.wrapLocal(var1));
            return true;
         case RETURN_MODIFY:
            return this.modifyReturns(var1, var2);
         case HEAD_RETURN_OVERRIDE:
            var2.instructions.insert(this.headOverride(var1, var2));
            return true;
         default:
            return false;
      }
   }

   private InsnList headOverride(Hook var1, MethodNode var2) {
      int var3 = var2.maxLocals;
      InsnList var4 = new InsnList();
      LabelNode var5 = new LabelNode();

      for (int var9 : var1.args) {
         var4.add(new VarInsnNode(25, var9));
      }

      var4.add(
         new MethodInsnNode(
            184, S.d("KC2/3ZVM0XaLihFy0ZEy9jtjcjeMCj+TKGVPozRxkunS8zC7X9Jpl/unIhEL4RNRTrXM09vM", 239946604), var1.hookMethod, var1.hookDesc, false
         )
      );
      var4.add(new VarInsnNode(58, var3));
      var4.add(new VarInsnNode(25, var3));
      var4.add(new JumpInsnNode(198, var5));
      var4.add(new VarInsnNode(25, var3));
      var4.add(new TypeInsnNode(192, this.names.type(var1.refOwner)));
      var4.add(new InsnNode(176));
      var4.add(var5);
      var4.add(new FrameNode(3, 0, null, 0, null));
      return var4;
   }

   private InsnList wrapLocal(Hook var1) {
      int var2 = var1.args[0];
      InsnList var3 = new InsnList();
      var3.add(new VarInsnNode(25, var2));
      var3.add(
         new MethodInsnNode(
            184, S.d("zmU8Jjp6jl88zDgXXe9+Iy7mIwP5O17C28SVzihX0a00p3bqZk9PPppX+rEZWHi3SyISmm3R", 495017894), var1.hookMethod, var1.hookDesc, false
         )
      );
      var3.add(new VarInsnNode(58, var2));
      return var3;
   }

   private boolean modifyReturns(Hook var1, MethodNode var2) {
      boolean var3 = false;

      for (AbstractInsnNode var4 = var2.instructions.getFirst(); var4 != null; var4 = var4.getNext()) {
         if (var4.getOpcode() == 176) {
            InsnList var5 = new InsnList();

            for (int var9 : var1.args) {
               var5.add(new VarInsnNode(25, var9));
            }

            var5.add(
               new MethodInsnNode(
                  184, S.d("qxBpu6MjHYq2WU/Vc02Aqy/Qbk4UBTZNoVAw2Z6q67JiUL6K5ZDv4pNTKK3lbOabhwf3QOsD", -626553837), var1.hookMethod, var1.hookDesc, false
               )
            );
            var5.add(new TypeInsnNode(192, this.names.type(var1.refOwner)));
            var2.instructions.insertBefore(var4, var5);
            var3 = true;
         }
      }

      return var3;
   }

   private InsnList call(Hook var1) {
      InsnList var2 = new InsnList();

      for (int var6 : var1.args) {
         var2.add(new VarInsnNode(25, var6));
      }

      var2.add(
         new MethodInsnNode(
            184, S.d("tz2YwsUK3+/B9FFenld23gCJsUVjNkjLqvxFIyOreDj7fDy1svehApcEr43aFIhn1j25VCLH", -1371695621), var1.hookMethod, var1.hookDesc, false
         )
      );
      return var2;
   }

   private InsnList callTyped(Hook var1, MethodNode var2) {
      HashMap var3 = new HashMap();
      int var4 = (var2.access & 8) != 0 ? 0 : 1;

      for (Type var8 : Type.getArgumentTypes(var2.desc)) {
         var3.put(var4, var8);
         var4 += var8.getSize();
      }

      InsnList var11 = new InsnList();

      for (int var9 : var1.args) {
         Type var10 = (Type)var3.get(var9);
         var11.add(new VarInsnNode(var10 == null ? 25 : var10.getOpcode(21), var9));
      }

      var11.add(
         new MethodInsnNode(
            184, S.d("IoFq5isJnLcZFDfIKiYsg7SjpSNRGH+8sy/UcjwNEKZtPu6Lq27PZ+otCubKR7ayDfahgV7k", -1186667730), var1.hookMethod, var1.hookDesc, false
         )
      );
      return var11;
   }

   private InsnList cancel(Hook var1, MethodNode var2) {
      InsnList var3 = new InsnList();
      LabelNode var4 = new LabelNode();
      HashMap var5 = new HashMap();
      int var6 = (var2.access & 8) != 0 ? 0 : 1;

      for (Type var10 : Type.getArgumentTypes(var2.desc)) {
         var5.put(var6, var10);
         var6 += var10.getSize();
      }

      for (int var15 : var1.args) {
         Type var11 = (Type)var5.get(var15);
         var3.add(new VarInsnNode(var11 == null ? 25 : var11.getOpcode(21), var15));
      }

      var3.add(
         new MethodInsnNode(
            184, S.d("e9bbBMLXlH0UduPUXIDTKnTz/VeCYGVl6G7WaUZ+ywTpjnnUYlmJHP3wzr+uR1N4gX0yLgJf", -1065255394), var1.hookMethod, var1.hookDesc, false
         )
      );
      var3.add(new JumpInsnNode(153, var4));
      var3.add(new InsnNode(177));
      var3.add(var4);
      var3.add(new FrameNode(3, 0, null, 0, null));
      return var3;
   }

   private boolean insertBeforeReturns(Hook var1, MethodNode var2) {
      boolean var3 = false;

      for (AbstractInsnNode var4 = var2.instructions.getFirst(); var4 != null; var4 = var4.getNext()) {
         int var5 = var4.getOpcode();
         if (var5 >= 172 && var5 <= 177) {
            var2.instructions.insertBefore(var4, this.call(var1));
            var3 = true;
         }
      }

      return var3;
   }

   private static boolean precededByLdc(AbstractInsnNode var0, String var1) {
      AbstractInsnNode var2 = var0.getPrevious();

      while (var2 != null && (var2 instanceof LabelNode || var2 instanceof LineNumberNode || var2 instanceof FrameNode)) {
         var2 = var2.getPrevious();
      }

      return var2 instanceof LdcInsnNode && var1.equals(((LdcInsnNode)var2).cst);
   }

   private boolean insertAroundInvoke(Hook var1, MethodNode var2) {
      for (AbstractInsnNode var3 = var2.instructions.getFirst(); var3 != null; var3 = var3.getNext()) {
         if (var3 instanceof MethodInsnNode) {
            MethodInsnNode var4 = (MethodInsnNode)var3;
            if (var4.owner.equals(this.names.type(var1.refOwner))
               && var4.name.equals(this.names.method(var1.refOwner, var1.refName, var1.refDesc))
               && var4.desc.equals(this.names.desc(var1.refDesc))
               && (var1.ldcArg == null || precededByLdc(var4, var1.ldcArg))) {
               if (var1.kind == Hook.Kind.AFTER_INVOKE) {
                  var2.instructions.insert(var4, this.call(var1));
               } else {
                  var2.instructions.insertBefore(var4, this.call(var1));
               }

               return true;
            }
         }
      }

      if (!var1.optional) {
         StringBuilder var6 = new StringBuilder();

         for (AbstractInsnNode var7 = var2.instructions.getFirst(); var7 != null; var7 = var7.getNext()) {
            if (var7 instanceof MethodInsnNode) {
               MethodInsnNode var5 = (MethodInsnNode)var7;
               var6.append(S.d("w+gzlclkN94BHEbcuys=", 1386270933)).append(var5.owner).append('.').append(var5.name).append(var5.desc);
            }
         }

         InjectLog.err(
            S.d("dXDKRejEYWr8A6YN4b0Vm90srmG8CupwvIMADU4TFcvcLHA+QNTPUcijHi5h596Ymo8wYx9qVl9Ysl6p45OrN8UFoYc=", 303493724)
               + var1.owner
               + S.d("yXY=", -1416493055)
               + var1.method
               + S.d("uUZv1A==", -82193109)
               + var1.refOwner
               + S.d("2yU=", 1928813482)
               + var1.refName
               + var1.refDesc
               + S.d("v8+hKCY3L49v8V6tSKhkbf9T2+JlyjQXr1tPSgpbFRRtZhpF0soo7rwf4Ojcp0U/U5YisiBKiJBL7pXmIF8pf8lTwu7YpQjdNFjj7Q==", 1446687067)
               + var6
         );
      }

      return false;
   }

   private boolean redirectField(Hook var1, MethodNode var2, Set<String> var3) {
      boolean var4 = false;
      AbstractInsnNode var5 = var2.instructions.getFirst();

      while (var5 != null) {
         AbstractInsnNode var6 = var5.getNext();
         if (var5 instanceof FieldInsnNode && var5.getOpcode() == 180) {
            FieldInsnNode var7 = (FieldInsnNode)var5;
            boolean var8 = var3 == null ? var7.owner.equals(this.names.type(var1.refOwner)) : var3.contains(var7.owner);
            if (var8 && var7.name.equals(this.names.field(var1.refName)) && var7.desc.equals(this.names.desc(var1.refDesc))) {
               MethodInsnNode var9 = new MethodInsnNode(
                  184, S.d("UvM6f1YMn5byUebpPyj/ubpVKEJPxDrBCO9AoVNl4IM8pNp0U5Z8gQ/cqCi1VO1ki4XmdYzB", 72622836), var1.hookMethod, var1.hookDesc, false
               );
               var2.instructions.set(var5, var9);
               if (var1.refDesc.startsWith(S.d("gJ8=", -1789924315))) {
                  var2.instructions.insert(var9, new TypeInsnNode(192, this.names.type(var1.refDesc.substring(1, var1.refDesc.length() - 1))));
               }

               var4 = true;
            }
         }

         var5 = var6;
      }

      if (!var4 && !var1.optional) {
         InjectLog.err(
            S.d("BUQ8MYldoBqMntXaVa00y53nfUQMjKFssZ7lFSsPTzmt9c8DVm7oKjxPtAIfsyyFevSwKDdmdjCzI5gNLp8cxYbdFYu09ZS673wCH6Q0nvw=", 1730889476)
               + var1.owner
               + S.d("cDg=", 1110719776)
               + var1.method
               + S.d("hDdNBw==", 1779303474)
               + var1.refOwner
               + S.d("xdU=", -1250867663)
               + var1.refName
               + S.d("7RQ=", 1765880232)
               + var1.refDesc
         );
      }

      return var4;
   }
}
