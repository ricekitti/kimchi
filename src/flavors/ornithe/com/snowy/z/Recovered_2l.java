package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.GameAccess;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_03839261;
import net.minecraft.unmapped.C_18902094;
import net.minecraft.unmapped.C_19120995;
import net.minecraft.unmapped.C_23969718;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_41649100;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_66522575;
import net.minecraft.unmapped.C_69835601;
import net.minecraft.unmapped.C_70629407;
import net.minecraft.unmapped.C_71827890;
import net.minecraft.unmapped.C_73452336;
import net.minecraft.unmapped.C_75957563;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_24654288.C_25850426;
import org.lwjgl.input.Mouse;

public final class Recovered_2l extends Mod {
   private final Property delay;
   private final Property holdTime;
   private final Property blocksOnly;
   private final Property placeable;
   private final Property skipInteractables;
   private final Property pitchCheck;
   private final Property fewerPackets;
   private final Random random = new Random();
   private long heldSince;
   private boolean fast;

   public Recovered_2l(Configuration var1) {
      super(
         var1,
         S.d("QYNRzXlO0iO81MdGpxGD8VenO28=", -1727851029),
         S.d("NgSNBmw8qEW31Wl0", -292139319),
         S.d("Ul0Y22WM5bAsRfFWaCrv8Z8va2Vk2b4a4RTv39sk713BwoyKTTLpqngmAaqcyMLl8wOodY/F1BsFBN0U5syGsquOmdv0FMv8C8Rua+LfIlDA17SV3XC0BEe2An4PNw==", 1004425135)
      );
      this.delay = this.num(
         S.d("+H/Rg4tFR6m1P/A+ULk=", 1213781231),
         S.d("g0t4jKScxzLzng==", 964533893),
         1,
         1,
         3,
         S.d("cVF7xRQwbH/iahoM", -971211393),
         S.d("UHGE9Vu0CJeKFTM8qmkk7ksRCSriY/kJjcVM66EhmevtfMIbq5JindOsDNxaYcYIl/miqj5UlFa99kcKhrE37rUhUtiBqRkCuRvFiOj9gts=", 1453955254)
      );
      this.holdTime = this.num(
         S.d("0fZAjcMLU9DcmHf8toU=", -2082405833),
         S.d("HKCrZmRx0h/kLSANVeRMztJK", -464670668),
         0,
         0,
         500,
         S.d("WObydw==", -1088475805),
         S.d("n+WomtTFMVOKK34Um9M8rbZsGUxvvuV8sdVIyg79AJP/zrhtoJ2J+amIrQrdma+pvRA6EK+81PqZvuXM3xDzB9NaPpH9m0VlrbI4ZjfIVNY1WSleabardtaURR0=", -1066956435)
      );
      this.fewerPackets = this.bool(
         S.d("tzyiZqvpglIIea8WScg=", 917546719),
         S.d("nu3HTWmqjlAuYZdWTRB89Akbrf1ObP89XdA=", 78759810),
         true,
         S.d("IgHmo36Pd9Y6Js/w9Nk7Gg6Rk1O3H/Nxs0Iglbqri6xA8ognn4Nel+VaymTBb8qk2pBh4R1woKT7jCxIJY4MJT0V/PQn8rDMpKA1+Gts3QbMD+WtQC8=", 970003663)
      );
      this.blocksOnly = this.bool(
         S.d("FOHDh2wsY9Dagux4e8W02yMvt9w=", 623385240),
         S.d("nwbc3YGHMo+SjA33tQ1W8uDL+Z6hLw==", 765961102),
         true,
         S.d("saA5Rs2qQ/F5ScdvrhVybHnD5e0wD1jj7fSIoNmPKrlVzJowM4HMtPpdr9Ph/gWGhqj+tQ==", 630984982)
      );
      this.placeable = this.bool(
         S.d("2b0DJOCF88HlhBA5TOZFiHaKQw0=", -1616164952),
         S.d("w2Tz0usG3jWHAOnBwS04rjwZwdkpepTYQaA56g==", 505912081),
         true,
         S.d("kCRTSvJ7X73d3/ySzczPHHx92xDtvzzhzx1vsckqOP3+eBWa15+u0GEnjevOBZW4acY9OiPMECX8qhjZP5OrcIrPyYuQKdTmPOw=", -287212064)
      );
      this.skipInteractables = this.bool(
         S.d("C0wOmOrojLJy1NJxH5ekNVDRVcE=", -1042094281),
         S.d("koQkEZ0/A5mBWJ/G2SmYd2MMQ+6TvchSvrTBJhuuBJ4uBdBf", -964214646),
         true,
         S.d(
            "WG+tD85NKBQl3bTMQvMfOJFRrrrBGMl+iRFS/qyr9n/Ol72vZ2UyGUjCz5JlGaTj6ouNpnaBFYgJw0LFHnQI2fvUHnFgZ1vUDEnXUmxjfG4xTG2a/q5xLzCh+/g6a9Wpg5+S5w==",
            1545163501
         )
      );
      this.pitchCheck = this.bool(
         S.d("zTNCeJVkbnRoM2Xdvk29IUsi1Ug=", 1732193985),
         S.d("62sU+aw2JCf5cC01GmGbg41xyy5n6C2m", 79504270),
         false,
         S.d("jQ0imX4wCQMj4FoDFdlgtLR8YD4MRKRqvkHaxbjbIosdPs6rUAM2KzLK8oBBzzuf", -273430204)
      );
   }

   @Override
   public String suffix() {
      return String.valueOf(this.delay.getInt(1));
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.END && this.on() && var2.f_28396371 != null && var2.f_26407825 != null) {
         boolean var3 = var2.f_70816363 == null && var2.f_92501186 && (var2.f_58088711.f_49149367.m_70603120() || Mouse.isButtonDown(1));
         long var4 = System.currentTimeMillis();
         if (!var3) {
            this.heldSince = 0L;
            this.fast = false;
         } else {
            if (this.heldSince == 0L) {
               this.heldSince = var4;
            }

            this.fast = var4 - this.heldSince >= this.holdTime.getInt(0) && this.allowed(var2);
            if (this.fast) {
               int var6 = this.delay.getInt(1);
               if (GameAccess.rightClickDelay(var2) > var6) {
                  GameAccess.setRightClickDelay(var2, var6);
               }
            }
         }
      }
   }

   private boolean allowed(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      C_88708284 var3 = var2.m_68650840();
      boolean var4 = var3 != null && var3.m_23235460() instanceof C_71827890;
      if (this.blocksOnly.getBoolean() && !var4) {
         return false;
      } else if (this.pitchCheck.getBoolean() && var2.f_03549461 < 70.0F) {
         return false;
      } else {
         C_24654288 var5 = var2.m_85711859(var1.f_17639899.m_36718273(), 1.0F);
         boolean var6 = var5 != null && var5.f_92820457 == C_25850426.f_13890456;
         if (this.skipInteractables.getBoolean() && var6 && interactive(var1.f_26407825.m_77852500(var5.m_76126067()).m_41958956())) {
            return false;
         } else {
            return this.placeable.getBoolean() && var4
               ? var6 && ((C_71827890)var3.m_23235460()).m_65420170(var1.f_26407825, var5.m_76126067(), var5.f_72698539, var2, var3)
               : true;
         }
      }
   }

   private static boolean interactive(C_81592558 var0) {
      return var0 instanceof C_73452336
         || var0 instanceof C_70629407
         || var0 instanceof C_75957563
         || var0 instanceof C_23969718
         || var0 instanceof C_69835601
         || var0 instanceof C_19120995
         || var0 instanceof C_66522575
         || var0 instanceof C_03839261
         || var0 instanceof C_41649100;
   }

   @Override
   protected boolean onSend(C_03562565<?> var1) {
      if (this.fast && this.fewerPackets.getBoolean() && var1 instanceof C_18902094) {
         C_18902094 var2 = (C_18902094)var1;
         C_88708284 var3 = var2.m_52538235();
         return var2.m_16292275() == 255 && var3 != null && var3.m_23235460() instanceof C_71827890 && this.random.nextFloat() < 0.7F;
      } else {
         return false;
      }
   }

   @Override
   protected void onDisable() {
      this.heldSince = 0L;
      this.fast = false;
   }
}
