package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.module.Mod;
import com.snowy.util.BedWarsGame;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_04419417;
import net.minecraft.unmapped.C_43616774;
import net.minecraft.unmapped.C_49122968;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_87711245;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_97448347;
import net.minecraft.unmapped.C_98888256;

public final class Recovered_10 extends Mod {
   private static Recovered_10 instance;
   private static final String[] SHOP_TITLES = new String[]{
      S.d("7aKNI5N/z0j5/K+/9qNk3Uyq", 66897516),
      S.d("0qM6sg/XhbUllBDOsdd3Ehft1uKMig0kf2wunTR5c1A=", 279372739),
      S.d("YfmNOo+oj+/crtni", -508326702),
      S.d("erS+IKqVoRTj1Q==", 1148504279),
      S.d("dDjbZqOwYza29w==", -1108521575),
      S.d("or/Sw4i5D8RpGg==", -1676208675),
      S.d("zL92g49jnKQ1z/T9", -1334105088),
      S.d("LAf+gc872/Ino8c6upU=", 401978639),
      S.d("9AsjegGsOnLBcWkaF3w=", -1549192547),
      S.d("sajDSOaXfV6xioz4mylDnq4xa1EDXcKLMMr1Vg==", 912162817)
   };
   private static final String[] SLOTS = new String[]{
      S.d("dSlxGZsp71yz/k+ZNZQFRQ==", -1412867259),
      S.d("7HA=", 1075141942),
      S.d("LeQ=", -1670081122),
      S.d("4iw=", 588541647),
      S.d("GzE=", -784050189),
      S.d("1Ps=", -636622034),
      S.d("DTw=", -2092743412),
      S.d("AwM=", -245340483),
      S.d("2U0=", 1646764820),
      S.d("RkU=", 952553019)
   };
   private final List<Recovered_10.Entry> entries = new ArrayList<>();
   private final Property purchaseDelay;
   private long[] lastBuy;
   private boolean[] keyWas;
   private final Deque<int[]> queue = new ArrayDeque<>();
   private long nextClickAt;

   public Recovered_10(Configuration var1) {
      super(
         var1,
         S.d("CXyGP1H3xhIlzQmPbRfKHNhp", -1664427423),
         S.d("k18v9OhMERvdIhoLNTM=", -1850840860),
         S.d("MPTlHYoCRmyrAcnD2FV1TjXmdDtpXJPQargeJrh+5albNOuaVHWKzxb8nP2qk5vxAuwiYvn7tmE9Vf+dWgz7FcqctuDIIVkKJgq5veiO", 2120771052)
      );
      this.partOf(Recovered_1i.master(var1));
      instance = this;
      this.purchaseDelay = this.num(
         S.d("geWCnc9UwQDDEP0Q", -339354158),
         S.d("0ORLMsgMR/LrEx9LIGsQPtptart+v2MVDcreNw==", 1215846378),
         100,
         50,
         400,
         S.d("PiBq9A==", 1956094101),
         S.d("XCSrPJ8mIXi2atpg2bWuWkrHOowh45M4IMbzcyJ7Xv9MVemOE/KRc7dP0dxgpwDEGIqzbgefUa4rkKOM/jyAyz8w8FcFMA==", 1067045999)
      );
      this.add(S.d("AANsIzOJRoo=", -1221029533), false, block(C_53524147.f_06064716));
      this.add(S.d("ySsNOLAftDo9irqTkNP2xrMO3JAaew==", -1307233602), false, C_97448347.f_83523079);
      this.add(S.d("XctwHQj6epyPlpsEa4EWIeim/p0=", -1031096483), false, C_97448347.f_14704983);
      this.add(S.d("Vs+V9TQfnT9dMk9RyxqFAx830AFkqHIsEtk=", -1477969883), false, C_97448347.f_77207181);
      this.add(S.d("ZcdL3zS2n5FFvXtOBu3tV/nnVMkBGldAKo1KW5A3", -504120425), false, C_97448347.f_62555155);
      this.add(S.d("uCsJKG5P3d2v1WmexqEkstFUSvyq5doO", -1563978753), false, C_97448347.f_75193511);
      this.add(S.d("8CMf/o7yGb3auQU3HRDq8A==", 6269816), false, C_97448347.f_46810376);
      this.add(S.d("ZRVr7q1y", 1556378264), false, block(C_53524147.f_21795054));
      this.add(S.d("5YS1+PS33ef3LSFkB01SAi6lzF3X6w==", 884373657), false, C_97448347.f_77023302);
      this.add(S.d("dr+nEmTjaxDfSsIT", -738875907), false, C_97448347.f_33874951);
      this.add(
         S.d("1zZcq50RuCdAbSDxeAs=", -1909965672),
         false,
         C_97448347.f_68344420,
         C_97448347.f_86397207,
         C_97448347.f_77243835,
         C_97448347.f_67164687,
         C_97448347.f_05572024
      );
      this.add(
         S.d("8agOEqSt", 560287494), false, C_97448347.f_71420813, C_97448347.f_94763654, C_97448347.f_60116864, C_97448347.f_97109095, C_97448347.f_15965166
      );
      this.add(S.d("cF2dCRfnfcvHCKp1", -1097404056), false, C_97448347.f_27794265);
      this.add(S.d("83dkaLCeZHAvLCTET69pGXnlRxc2coRjjfFr3aXL", -1930564079), false, C_97448347.f_74353995);
      this.add(S.d("Sg/2hB84Dsx410KUwqgqYfn3uEU=", -1342004434), false, C_97448347.f_01813703);
      this.add(S.d("ydUYHRi1ufcT5z3bV+RJcQ+vdyLAoy9Xs8k=", -741072301), false, C_97448347.f_26066323);
      this.add(S.d("DoFYqUoExzzmWa2x0htfs3UW", 941108917), true, C_97448347.f_14704983);
      this.add(S.d("p3aQAzP75m9BE312j2sqI1NbdHk=", -1864699991), true, C_97448347.f_58688586);
      this.add(S.d("N9uKYvT4DUmqydBn7LNQcuVTEudBhIxf0c6HPA==", 1909061611), true, C_97448347.f_77243835);
      this.add(S.d("4/97z8J1GxmKxw==", -1044728254), true, C_97448347.f_67164687);
      this.add(S.d("GOEEKARZo5vqDlc8brIflSVCTeyUDB6E/nPwMKN3", -334514671), true, C_97448347.f_26066323);
      this.lastBuy = new long[this.entries.size()];
      this.keyWas = new boolean[this.entries.size()];
   }

   private static C_98888256 block(C_81592558 var0) {
      return C_98888256.m_11873116(var0);
   }

   private void add(String var1, boolean var2, C_98888256... var3) {
      Recovered_10.Entry var4 = new Recovered_10.Entry(var1, var2, var3);
      var4.key = this.key(
         var1,
         var1 + S.d("vpnyICbC+J0=", -1461359452),
         0,
         S.d("loNz3DQVw7w=", 1659309956) + var1 + S.d("iA24Z8Bk0Vx2oKXs67ZLgjPjbsjQLM5hgyZ/4xmPQ18XG0EKN4Lqmz2QEAdY5yCI", -697125921)
      );
      var4.slot = this.mode(
         var1,
         var1 + S.d("3Q3AoyNrJquZLQ==", 577066311),
         S.d("3/Btpwn7n8y2B0c42LdT3g==", -1597384992),
         SLOTS,
         S.d(
            "hLFAe5VkUG8Y63gIF+qdtmqZwIEw+RiVnbqjIu9aFxHYboDcGg1m3E0ksN9N3fyny/EKcUBvf21h4jXpvKQPxAOSlrGH527QrQ2qayY+at3UUkFNkd/Vh9lEf8B2+I2bEC/qva7e7e8vyECMUpEgepoKWcTWjvEyGJyAzoyMhuPPRQWdevfQacDDkYhXiKEt",
            1919733429
         )
      );
      if (!var2) {
         var4.turbo = this.bool(
            var1,
            var1 + S.d("PM0eKZKO4x3U28RY", -1304362689),
            false,
            S.d(
               "8bKwEsRYqtBpH5Hts+WtGbhax6dsOFoGyOJGC6KDcrErbVeiR6ZHNtVMqJaBNXASKGryD1OjeTRtnJdfMfX6P44cM2GmQWrpWsjLI1JzLSa2Kuly3+vjaWuN3jewbpET8Dpqk6Nm",
               -730218490
            )
         );
      }

      this.entries.add(var4);
   }

   public static void onFrame(C_87711245 var0) {
      Recovered_10 var1 = instance;
      if (var1 != null) {
         Minecraft var2 = Minecraft.m_20213497();
         boolean var3 = var1.on() && var2.f_28396371 != null && var0.f_76651046 instanceof C_04419417 && BedWarsGame.running();
         C_43616774 var4 = var3 ? ((C_04419417)var0.f_76651046).m_95200425() : null;
         if (var3 && isShop(var4)) {
            C_04419417 var16 = (C_04419417)var0.f_76651046;
            boolean var6 = title(var4).contains(S.d("tqWpS8boeNL5x8bgmbw9+g==", -749025520));
            int var7 = var4.m_54518913();
            long var8 = System.currentTimeMillis();

            for (int var10 = 0; var10 < var1.entries.size(); var10++) {
               Recovered_10.Entry var11 = var1.entries.get(var10);
               boolean var12 = Mod.keyDown(var11.key.getInt(0));
               boolean var13 = var12 && !var1.keyWas[var10];
               var1.keyWas[var10] = var12;
               if (var11.upgrade == var6 && var12) {
                  boolean var14 = var11.turbo != null && var11.turbo.getBoolean();
                  if ((var14 || var13) && var8 - var1.lastBuy[var10] >= (var11.upgrade ? 300L : 90L)) {
                     int var15 = findSlot(var4, var7, var11);
                     if (var15 >= 0) {
                        var1.lastBuy[var10] = var8;
                        var1.queue.offer(new int[]{var15, quickslot(var11.slot.getString())});
                     }
                  }
               }
            }

            if (var8 >= var1.nextClickAt && !var1.queue.isEmpty()) {
               int[] var17 = var1.queue.poll();
               if (var17[1] < 0) {
                  var2.f_17639899.m_01117962(var16.f_66294390, var17[0], 2, 3, var2.f_28396371);
               } else {
                  var2.f_17639899.m_01117962(var16.f_66294390, var17[0], var17[1], 2, var2.f_28396371);
               }

               var1.nextClickAt = var8 + var1.purchaseDelay.getInt(100);
            }
         } else {
            for (int var5 = 0; var5 < var1.entries.size(); var5++) {
               var1.keyWas[var5] = Mod.keyDown(var1.entries.get(var5).key.getInt(0));
            }

            var1.queue.clear();
         }
      }
   }

   private static int findSlot(C_43616774 var0, int var1, Recovered_10.Entry var2) {
      for (int var3 = 0; var3 < var1; var3++) {
         C_88708284 var4 = var0.m_87969967(var3);
         if (var4 != null && var2.icons.contains(var4.m_23235460())) {
            return var3;
         }
      }

      return -1;
   }

   private static int quickslot(String var0) {
      if (var0 != null && !S.d("ZzjujuhyYlPvMqPwUealnA==", 1557609097).equals(var0)) {
         try {
            return Integer.parseInt(var0) - 1;
         } catch (NumberFormatException var2) {
            return -1;
         }
      } else {
         return -1;
      }
   }

   private static boolean isShop(C_43616774 var0) {
      if (var0 == null) {
         return false;
      }

      String var1 = title(var0);

      for (String var5 : SHOP_TITLES) {
         if (var1.contains(var5)) {
            return true;
         }
      }

      return false;
   }

   private static String title(C_43616774 var0) {
      return C_49122968.m_43649046(var0.m_33641726().m_30058393()).toLowerCase(Locale.ROOT);
   }

   private static final class Entry {
      final String name;
      final boolean upgrade;
      final Set<C_98888256> icons;
      Property key;
      Property slot;
      Property turbo;

      Entry(String var1, boolean var2, C_98888256... var3) {
         this.name = var1;
         this.upgrade = var2;
         this.icons = new HashSet<>(Arrays.asList(var3));
      }
   }
}
