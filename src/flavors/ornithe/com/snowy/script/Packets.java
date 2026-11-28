package com.snowy.script;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashSet;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_04411667;
import net.minecraft.unmapped.C_07273679;
import net.minecraft.unmapped.C_10931475;
import net.minecraft.unmapped.C_11134548;
import net.minecraft.unmapped.C_16198061;
import net.minecraft.unmapped.C_18902094;
import net.minecraft.unmapped.C_20099658;
import net.minecraft.unmapped.C_21412062;
import net.minecraft.unmapped.C_21829382;
import net.minecraft.unmapped.C_24866764;
import net.minecraft.unmapped.C_27971442;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_36877109;
import net.minecraft.unmapped.C_39385348;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_43232316;
import net.minecraft.unmapped.C_44929569;
import net.minecraft.unmapped.C_47185453;
import net.minecraft.unmapped.C_48895263;
import net.minecraft.unmapped.C_65195890;
import net.minecraft.unmapped.C_75191757;
import net.minecraft.unmapped.C_77068734;
import net.minecraft.unmapped.C_81132206;
import net.minecraft.unmapped.C_88033048;
import net.minecraft.unmapped.C_92666871;
import net.minecraft.unmapped.C_94816707;
import net.minecraft.unmapped.C_98608386;
import net.minecraft.unmapped.C_36877109.C_29575995;

public final class Packets {
   private Packets() {
   }

   static CPacket sent(C_03562565<?> var0) {
      CPacket var1;
      if (var0 instanceof C_16198061) {
         var1 = new C01(((C_16198061)var0).m_62454108());
      } else if (var0 instanceof C_94816707) {
         C_94816707 var2 = (C_94816707)var0;
         Minecraft var3 = Minecraft.m_20213497();
         var1 = new C02(Entity.of(var3.f_26407825 == null ? null : var2.m_22189017(var3.f_26407825)), var2.m_62746061().name(), Vec3.of(var2.m_68672576()));
      } else if (var0 instanceof C_20099658) {
         C_20099658 var4 = (C_20099658)var0;
         C03 var10 = new C03(var4.m_65644426());
         if (var4.m_30439642()) {
            var10.position = new Vec3(var4.m_45198588(), var4.m_73525502(), var4.m_66475275());
         }

         if (var4.m_03809661()) {
            var10.yaw = var4.m_37512315();
            var10.pitch = var4.m_64854918();
         }

         var1 = var10;
      } else if (var0 instanceof C_98608386) {
         C_98608386 var5 = (C_98608386)var0;
         var1 = new C07(Vec3.of(var5.m_92482729()), var5.m_94032130().name(), var5.m_91614300() == null ? null : var5.m_91614300().name());
      } else if (var0 instanceof C_18902094) {
         C_18902094 var6 = (C_18902094)var0;
         boolean var11 = var6.m_16292275() == 255;
         var1 = new C08(
            ItemStack.of(var6.m_52538235()),
            var11 ? null : Vec3.of(var6.m_75135913()),
            var6.m_16292275(),
            new Vec3(var6.m_67084381(), var6.m_65351486(), var6.m_62926051())
         );
      } else if (var0 instanceof C_21412062) {
         var1 = new C09(((C_21412062)var0).m_93632128());
      } else if (var0 instanceof C_48895263) {
         var1 = new C0A();
      } else if (var0 instanceof C_39385348) {
         C_39385348 var7 = (C_39385348)var0;
         var1 = new C0B(var7.m_16305494().name(), var7.m_12658728());
      } else if (var0 instanceof C_07273679) {
         var1 = new C0D(intField(var0));
      } else if (var0 instanceof C_88033048) {
         C_88033048 var8 = (C_88033048)var0;
         C0E var12 = new C0E(var8.m_91376518(), var8.m_35864179(), var8.m_15381659(), var8.m_71444258(), ItemStack.of(var8.m_62315148()));
         var12.action = var8.m_35732472();
         var1 = var12;
      } else if (var0 instanceof C_77068734) {
         C_77068734 var9 = (C_77068734)var0;
         var1 = new C0F(var9.m_68274083(), var9.m_20660413());
      } else if (var0 instanceof C_43232316) {
         var1 = new C16(((C_43232316)var0).m_16524218().name());
      } else {
         var1 = new CPacket();
      }

      var1.name = var0.getClass().getSimpleName();
      var1.original = var0;
      return var1;
   }

   public static SPacket received(C_03562565<?> var0) {
      SPacket var1;
      if (var0 instanceof C_47185453) {
         C_47185453 var2 = (C_47185453)var0;
         var1 = new S02(var2.m_75486485(), var2.m_02570234() == null ? "" : var2.m_02570234().m_42269114());
      } else if (var0 instanceof C_21829382) {
         C_21829382 var7 = (C_21829382)var0;
         var1 = new S04(var7.m_17125344(), var7.m_70397643(), ItemStack.of(var7.m_10776202()));
      } else if (var0 instanceof C_65195890) {
         C_65195890 var8 = (C_65195890)var0;
         var1 = new S06(var8.m_42302586(), var8.m_08381935(), var8.m_21616677());
      } else if (var0 instanceof C_24866764) {
         C_24866764 var9 = (C_24866764)var0;
         HashSet var3 = new HashSet();

         for (Object var5 : var9.m_29989547()) {
            var3.add(var5.toString());
         }

         var1 = new S08(new Vec3(var9.m_08637855(), var9.m_74552989(), var9.m_29318203()), var9.m_20242117(), var9.m_51934531(), var3);
      } else if (var0 instanceof C_44929569) {
         C_44929569 var10 = (C_44929569)var0;
         var1 = new S0B(var10.m_18157545(), var10.m_87015290());
      } else if (var0 instanceof C_27971442) {
         C_27971442 var11 = (C_27971442)var0;
         var1 = new S12(var11.m_74342766(), new Vec3(var11.m_07745354() / 8000.0, var11.m_20197962() / 8000.0, var11.m_21923455() / 8000.0));
      } else if (var0 instanceof C_11134548) {
         C_11134548 var12 = (C_11134548)var0;
         Minecraft var19 = Minecraft.m_20213497();
         C_42232651 var22 = var19.f_26407825 == null ? null : var12.m_16748207(var19.f_26407825);
         var1 = new S19(var12.m_59227312(), var22 == null ? -1 : var22.m_27036738());
      } else if (var0 instanceof C_36877109) {
         ArrayList var13 = new ArrayList();

         for (C_29575995 var6 : ((C_36877109)var0).m_20124707()) {
            var13.add(new Block(Vec3.of(var6.m_83138081()), var6.m_22058575()));
         }

         var1 = new S22(var13);
      } else if (var0 instanceof C_92666871) {
         C_92666871 var14 = (C_92666871)var0;
         var1 = new S23(Vec3.of(var14.m_55588133()), var14.m_57300253());
      } else if (var0 instanceof C_04411667) {
         C_04411667 var15 = (C_04411667)var0;
         ArrayList var21 = new ArrayList();

         for (C_32594356 var26 : var15.m_75239164()) {
            var21.add(Vec3.of(var26));
         }

         var1 = new S27(
            var15.m_19351554(),
            new Vec3(var15.m_50487949(), var15.m_14237130(), var15.m_40151697()),
            new Vec3(var15.m_40370179(), var15.m_03717471(), var15.m_62577504()),
            var21
         );
      } else if (var0 instanceof C_81132206) {
         C_81132206 var16 = (C_81132206)var0;
         var1 = new S29(var16.m_80028015(), new Vec3(var16.m_95170897(), var16.m_07144161(), var16.m_87756637()), var16.m_23694751(), var16.m_90047334());
      } else if (var0 instanceof C_75191757) {
         C_75191757 var17 = (C_75191757)var0;
         var1 = new S2F(var17.m_39751523(), var17.m_40505239(), ItemStack.of(var17.m_64707080()));
      } else if (var0 instanceof C_10931475) {
         C_10931475 var18 = (C_10931475)var0;
         var1 = new S45(
            var18.m_22270316().name(),
            var18.m_10572881() == null ? "" : var18.m_10572881().m_42269114(),
            var18.m_17612824(),
            var18.m_34104954(),
            var18.m_39816585()
         );
      } else {
         var1 = new SPacket();
      }

      var1.name = var0.getClass().getSimpleName();
      return var1;
   }

   private static int intField(Object var0) {
      for (Field var4 : var0.getClass().getDeclaredFields()) {
         if (var4.getType() == int.class && !Modifier.isStatic(var4.getModifiers())) {
            try {
               var4.setAccessible(true);
               return var4.getInt(var0);
            } catch (Exception var6) {
               return 0;
            }
         }
      }

      return 0;
   }
}
