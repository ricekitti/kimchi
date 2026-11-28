package com.snowy.gui;

import com.mojang.authlib.GameProfile;
import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Profiles;
import com.snowy.config.Property;
import com.snowy.module.utility.statustracker.StatusTracker;
import com.snowy.rotation.RotationManager;
import com.snowy.util.GameAccess;
import com.snowy.util.InputLock;
import com.snowy.z.Recovered_1c;
import com.snowy.z.Recovered_1h;
import com.snowy.z.Recovered_2d;
import com.snowy.z.Recovered_2g;
import com.snowy.z.Recovered_2i;
import com.snowy.z.Recovered_3j;
import com.snowy.z.Recovered_41;
import com.snowy.z.c;
import com.snowy.z.n;
import com.snowy.z.q;
import com.snowy.z.u;
import com.snowy.z.z;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_01281220;
import net.minecraft.unmapped.C_04419417;
import net.minecraft.unmapped.C_20396934;
import net.minecraft.unmapped.C_22967193;
import net.minecraft.unmapped.C_23708450;
import net.minecraft.unmapped.C_29057998;
import net.minecraft.unmapped.C_30593188;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_46155730;
import net.minecraft.unmapped.C_51094326;
import net.minecraft.unmapped.C_51413985;
import net.minecraft.unmapped.C_53524147;
import net.minecraft.unmapped.C_54810664;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_66561723;
import net.minecraft.unmapped.C_69136080;
import net.minecraft.unmapped.C_73166169;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_85589673;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_97147141;
import net.minecraft.unmapped.C_97448347;
import net.minecraft.unmapped.C_98888256;

final class BatchTest {
   private final StringBuilder log = new StringBuilder();
   private final Recovered_2d breaks = new Recovered_2d();
   private int flags;
   private double stasisX;
   private int chatBefore;
   private int blockX;
   private int ladderX;
   private int placementsBefore;
   private int missesBefore;
   private int snaps;
   private float lastSent;
   private int bedX;
   private int bedZ;
   private C_97147141 testInfo;
   private C_97147141 otherInfo;
   private boolean blockInShot;
   private int nukeX;
   private int nukeZ;
   private boolean nukeAway;
   private boolean nukeBrokeAway;
   private int[] wireSeen = new int[5];

   private static int blockCount(Minecraft var0, int var1, int var2) {
      int var3 = 0;

      for (int var4 = var1 - 1; var4 <= var1 + 1; var4++) {
         for (int var5 = 4; var5 <= 6; var5++) {
            for (int var6 = var2 - 1; var6 <= var2 + 1; var6++) {
               if (var0.f_26407825.m_77852500(new C_32594356(var4, var5, var6)).m_41958956() == C_53524147.f_06064716) {
                  var3++;
               }
            }
         }
      }

      return var3;
   }

   private static String name(C_88708284 var0) {
      return var0 == null ? S.d("xBc=", -851013671) : var0.m_33380262();
   }

   private int defenceCount(Minecraft var1) {
      int var2 = 0;

      for (int var3 = this.bedX - 4; var3 <= this.bedX + 4; var3++) {
         for (int var4 = 4; var4 <= 7; var4++) {
            for (int var5 = this.bedZ - 4; var5 <= this.bedZ + 5; var5++) {
               C_81592558 var6 = var1.f_26407825.m_77852500(new C_32594356(var3, var4, var5)).m_41958956();
               if (var6 == C_53524147.f_97447241 || var6 == C_53524147.f_06064716) {
                  var2++;
               }
            }
         }
      }

      return var2;
   }

   private void line(String var1) {
      this.log.append(var1).append(System.lineSeparator());
   }

   private void wire(String var1) {
      int[] var2 = new int[]{u.placements(), u.sameLookAgain(), u.restored(), u.serverMisses(), u.turnedAfterPlacement()};
      this.line(
         String.format(
            S.d(
               "MCsC6JL3QIiy2sqAP9djMEWYMRKO/Yi1nfYtbNjiE32Q7duHJ8HFa7vA0CnUOUjBMhCx2s/iy9FcN9HNFVH+ibJor/Ohx85HrHp7EpL9fUTbZP2p/h0+MtpNfZ+vC8SlaLebtFf9214oRrweIK0yQWgwY6n3jKrAIvY07c1ZrrR4YWxZuqICtehEW93k0cyiF9Q44FlODDAo4svDp+lXkw6BfOw9Pb2OTA9uw86Bsm8FAF/X",
               -657155690
            ),
            var1,
            var2[0] - this.wireSeen[0],
            var2[1] - this.wireSeen[1],
            var2[2] - this.wireSeen[2],
            var2[3] - this.wireSeen[3],
            var2[4] - this.wireSeen[4]
         )
      );
      this.wireSeen = var2;
   }

   boolean tick(Minecraft var1, int var2) {
      C_57778754 var3 = var1.f_28396371;
      Snowy var4 = Snowy.instance;

      try {
         int var5 = Integer.getInteger(S.d("Kwsw5jAolKBmxYENx4mIXqheQK3IqeoAtJTXP479", 1947254204), 0);
         if (var5 > 0 && var2 > 1 && var2 < var5) {
            if (var2 == var5 - 1) {
               var3.m_83442988(S.d("F9W2cOmY/ge2sQguXLEyw2MGSa5iSQ==", -632111883));
               this.ladderX = (int)Math.floor(var3.f_78826675) + 10;
               this.bedZ = (int)Math.floor(var3.f_97691941);
            }

            return false;
         } else {
            if (var2 == 1) {
               var1.f_58088711.f_30564865 = false;
               var3.m_83442988(S.d("jko3Mc23R1CB4BNNCoc0GIHVom1hJ7dkKoE=", -263325144));
               var3.m_83442988(S.d("HVEUGSLjbsSyfGj4HCb5C/YLppU57hBDwiuywMlEOAaKnMRM2DU9uVYkhD9SGltqaBrccwRT0h7OP+wpWVE=", -257372002));
               var3.m_83442988(S.d("MDGbJ8MXzEYJy858LiSf30RSRhjvOZFX25O3YQ==", 1427676186));
               var3.m_83442988(S.d("6G/1+rcLI0A6aCMkgLbPOIShtSbnjQ==", 808431138));
               var3.m_83442988(String.format(S.d("O5bm7kxCSnqJXI0lv+vlOZebNyJJ9dRKaUw8tQ==", -922672438), (int)var3.f_78826675, (int)var3.f_97691941));
            }

            if (var2 == 10) {
               var4.getStasis().modeProp().set(S.d("bfCrvGI4ZexmNw==", 1711962371));
               var4.getStasis().pulseProp().set(20);
               var4.getStasis().enabledProp().set(true);
               C_23708450.m_57566831(var1.f_58088711.f_15607202.m_31350030(), true);
               this.stasisX = var3.f_78826675;
            }

            if (var2 == 25) {
               C_51413985.m_82944719(
                  var1.f_25803373,
                  S.d("Kyg89kiOUqv5BQrRhi7rB+chQUqITINr4LfjreUJXuExKvChcr7L4tKU", 2059559170),
                  var1.f_31800787,
                  var1.f_74192110,
                  var1.m_17688331()
               );
            }

            if (var2 >= 10 && var2 <= 40 && var2 % 3 == 1) {
               this.line(
                  String.format(
                     S.d("HGw6+XEx8xjrDOVkJ25Jg3WuPVHrloEGB0MRzrg3kKDXBLA67gyWFeB4X1SbzewLpdGGjgJIzRfX6A==", 2071691239),
                     var2 - 10,
                     var3.f_78826675 - this.stasisX,
                     Recovered_2g.isFrozen()
                  )
               );
            }

            if (var2 == 41) {
               C_23708450.m_57566831(var1.f_58088711.f_15607202.m_31350030(), false);
               var4.getStasis().enabledProp().set(false);
               var4.getStasis().modeProp().set(S.d("Xex6bIHDhM4HZCsNoXWiHZdVh1+7GClH", 2104793979));
            }

            if (var2 == 45) {
               Profiles var32 = var4.getProfiles();
               int var54 = var4.getClutchAssist().minimumFallProp().getInt();
               this.line(
                  S.d("bmmd2z1Fhfz5FKLpUHN6SlWT+F7O04gp1Ww=", 1391242914)
                     + var32.create(S.d("NCqoKoHEbPRE+fOFKRaUNnkX", 78688238))
                     + S.d("ciDY6jX220blsrfT", -1490634338)
                     + var32.list()
               );
               var4.getClutchAssist().minimumFallProp().set(7);
               this.line(
                  S.d("CkcurkDA+JchU1FANrNc5t4EGFR+imZyhfU=", 282965692)
                     + var32.load(S.d("r1iXvLrTqpW464AwFYZwoNJR", -1982860697))
                     + S.d("1je/Z4li7u4xevJEPpw=", 1393878872)
                     + var54
                     + S.d("v4kbYmZkNwNmVy/ldRZiWza5", 1959456354)
                     + var4.getClutchAssist().minimumFallProp().getInt()
               );
               this.line(
                  S.d("YNiMoPD5gnSxyBL/zHdD0UFa3qs5SWhT+arLKOqQ", 2023909335)
                     + var32.delete(S.d("Gwgek3OagutkKspEXsy6H+nq", -864541697))
                     + S.d("v4rVCQ3UaV2YzqyH", 443689561)
                     + var32.list()
               );
            }

            if (var2 == 50) {
               var4.getNickHider().nameProp().set(S.d("9pJgTb14F13+U43rnlbFTw==", 1016016866));
               var4.getNickHider().enabledProp().set(true);
               var4.getNickHider().shownLevelProp().set(250);
               var4.getNickHider().shownFillProp().set(40);
               var3.m_83442988(S.d("BTPHOacntwu3aWHJZYWkb9xiJAGMug==", 1127784225));
               var3.m_83442988(S.d("HcFaUuDdd8bHSCenWwgnWOon9zs=", -1935940910));
               C_73166169 var33 = var1.f_26407825.m_63054104();
               C_30593188 var55 = var33.m_33408372(S.d("Ucc+20vv0COfWRri", -128655213), C_66561723.f_36934639);
               var55.m_54775007(S.d("eR8nO39PsA0w88vnOL8a3V8nt4l4k/TK", -1168090504));
               var33.m_82461954(S.d("nsldVZ1Fqm0xv3wN6D5kS0jpIBxiQt4Qt6yIaQhS0c/SEZruCquigg==", 132687487), var55).m_75787907(3);
               var33.m_82461954(S.d("VLT2jfnenDuBMjBJ39JGfw==", -495678928), var55).m_75787907(2);
               var33.m_17466462(1, var55);
            }

            if (var2 == 53) {
               String var34 = var3.m_98997855();

               for (String var10 : new String[]{
                  var34 + S.d("nRcIRTn9tYw=", 1663553617),
                  S.d("z3NmbrcqYz8qDiJpUBC8n5MF1rLyxQ==", -229011847) + var34 + S.d("k1xSOREoqNrO9qd2", 901399082),
                  S.d("+EFvQOcT5RnGcExJhFNdH1T8f3L3E98m5Eqo+Bfm/DMUwAmut4k=", -539673399),
                  S.d("xswJ907NwWrRRojtrKbUt/ol0wsgNYqUO7DQxKb/8dVRhqavrAnDug==", -432130324),
                  S.d("awgDvL5AKaiA0Q==", 120220366),
                  S.d("S3v0uFMMOtmcFvhnw2c=", -1911776842),
                  S.d("tZluLkUhDgxGkZBi29A1PUaGJu7C8IEEhGI=", -2048740510),
                  S.d("+920V0Bv4WQq0w66bw2UzVBFRMsrUCwc1mXS5Su4n4s=", -1967357072),
                  var34 + S.d("3T0=", 1141759171)
               }) {
                  this.line(
                     S.d("gl4V3O0VZh/MQ0k1W1w=", -1865077425)
                        + var10
                        + S.d("CVclj+4a8fy5tuS1", 2129445574)
                        + Recovered_1h.transform(var10)
                        + S.d("wk0=", 2088736638)
                  );
               }

               var3.m_28323918(
                  new C_69136080(
                     S.d("gFvaiO8xqtDJf7X6Q90mG6I7bIzL7Q==", -1581410018) + var34 + S.d("XE8AACZ2YGpi66Nggr4QzkhNU5i8lyiL4nlZCm72+GVXxJyQx9U=", -847094970)
                  )
               );
               Field var57 = Recovered_1h.class.getDeclaredField(S.d("mwXGsLn7pCaJ/SDUCkOcjw==", -1601843974));
               var57.setAccessible(true);
               Object var74 = var57.get(var4.getNickHider());
               var57.set(var4.getNickHider(), S.d("XDKzuiCBX7HipM6KhbVxscg4", -239291789));
               this.line(
                  S.d(
                        "MMu3t02+gBoSq3ztoTOuI1WwsFcPFLEdNDhZj8ieplntWn0cY2U8WKraBJCXAE/veMQgSC5AydtOnkxf/TZg4lFgQb96oizPiUkO3PNT7MO5wiG1bXbKg3pmW79JNq6TnpUiw51Nj4PbFQ==",
                        268145267
                     )
                     + Recovered_1h.transform(S.d("SfXZmO/7h/pB/W/lxBULZYhk16ShyGdO77m2n3CRvaZSNegqwmuJvEF8N5fMaCQFCIiOkKCzGn8=", -1606272565))
                     + S.d("o7U=", -486305357)
               );
               var57.set(var4.getNickHider(), var74);
               this.line(
                  S.d("FbxyKZP21Pdqej3H9N+2HU4w", 185756361) + var3.f_48390255 + S.d("+vqYq5oUqUOfV5dd9I98uaSD", -1123286858) + Recovered_1h.hidesLevel()
               );
            }

            if (var2 == 56) {
               C_51413985.m_82944719(
                  var1.f_25803373,
                  S.d("WsDYMQFreXnDn8CXkBxqPFmKZ9ng4j6FRuFgZ9XwuyD482ltKcwGEw==", -1741240068),
                  var1.f_31800787,
                  var1.f_74192110,
                  var1.m_17688331()
               );
               var4.getNickHider().enabledProp().set(false);
               var1.f_26407825.m_63054104().m_17466462(1, null);
               this.line(
                  S.d("4if63Q9I+Gls6OCt56a+4QkM1jtWQVNZbqPlOmsBnlrZ/4uJUTbGl8tqBZfa18Ev", 1582830092)
                     + var3.f_48390255
                     + S.d("+1wVs1D9R+j+6qREsRN2O0GmXFqvUv6aV8I=", 1516591549)
               );
            }

            if (var2 == 60) {
               C_73166169 var35 = var1.f_26407825.m_63054104();
               C_30593188 var58 = var35.m_51070338(S.d("9bO6p7cg8Cprt2b7", 923782674));
               if (var58 == null) {
                  var58 = var35.m_33408372(S.d("lQ+UrmGtmTF2kb6D", 338477342), C_66561723.f_36934639);
               }

               var58.m_54775007(S.d("xiP+BgacJzZ+0h8P0yA=", 1609071475));
               var35.m_82461954(S.d("oGCWYP/sUJhxoCkSytI3XxK9tMJIe3M/NB+w1tC6", 2003393842), var58).m_75787907(1);
               var35.m_17466462(1, var58);
               var4.getAutoLeave().enabledProp().set(true);
               this.chatBefore = chat(var1).size();
               var3.m_40441167(4.0F);
            }

            if (var2 == 63) {
               this.line(S.d("6Iz7Kh70IY4UAEIgFnVt07xozfxc4fk7", 1910013176) + newChat(var1, this.chatBefore));
               var4.getAutoLeave().enabledProp().set(false);
               var1.f_26407825.m_63054104().m_17466462(1, null);
               var3.m_40441167(20.0F);
            }

            if (var2 == 65) {
               C_54810664 var36 = new C_54810664(var1.f_26407825, new GameProfile(UUID.randomUUID(), S.d("7blE5ki3NxVD1A==", -1862631127)));
               var36.m_70517412(var3.f_78826675 + 2.0, var3.f_31030949, var3.f_97691941);
               var1.f_26407825.m_34714727(-4242, var36);
               int var59 = C_81592558.m_27505127(C_53524147.f_55862445.m_52891069());

               for (int var75 = 0; var75 < 4; var75++) {
                  C_32594356 var90 = new C_32594356(var3.f_78826675 + 2.0, 3.0, var3.f_97691941 + var75);
                  this.breaks.onPacket(new C_01281220(-4242, var90, 0));
                  this.breaks.onPacket(new C_20396934(2001, var90, var59, false));
               }

               this.breaks
                  .process(
                     var1,
                     true,
                     true,
                     new Recovered_2d.Flagger() {
                        @Override
                        public void flag(C_40996800 var1, String var2x, int var3x) {
                           BatchTest.this.flags++;
                           BatchTest.this.line(
                              S.d("4+AAsZkU4BAioFuyzC9rxjovV3crMPsXQFPl09SGpiE=", 530621561)
                                 + var1.m_98997855()
                                 + S.d("cNk=", 999278604)
                                 + var2x
                                 + S.d("pDx9dWuSOyDMWbCJUYyN7ntX", -384830856)
                                 + var3x
                                 + S.d("XIo=", -2051471310)
                           );
                        }
                     }
                  );
               this.line(S.d("CFhht4wC+49ofcmVF2gomLb4rm2pNu2FEqL0TJMEag2mXQ==", 1827884516) + this.flags);
               var1.f_26407825.m_89704395(-4242);
            }

            if (var2 == 150) {
               this.chatBefore = chat(var1).size();
               var4.getStatusTracker().enabledProp().set(true);
            }

            if (var2 == 155) {
               this.line(S.d("hKP5cpQLusdm8qRIQ9eA29iFD24imIz4hagknofDqj4=", 459445205) + newChat(var1, this.chatBefore));
               StatusTracker var37 = var4.getStatusTracker();
               var37.targetsProp().set(new String[]{S.d("ROAWBCbsxFr8Qxnh", -1546921094), S.d("NFbf8qDXzMLo1IMZ", 1929437577), S.d("lsirao3nqqk=", 276181338)});
               Class var60 = Class.forName(
                  S.d(
                     "FXc7n0QkWT4264agPfNgHfqmVmY/GkrjIbSVpmWWHxGDwO92x+NvR0r20jKDMtLQG7uS6vu+Tu7DGe2tMyWIQ2kTQ4YakdBWoR0BWh6y7mlBswLbZix/nMiqLY3tE4oul3U17OmSuRiqQypn1KRb7rexNlOHuQ==",
                     -1464371328
                  )
               );
               Constructor var76 = var60.getDeclaredConstructor(boolean.class, String.class, String.class, String.class);
               var76.setAccessible(true);
               Field var91 = var37.getClass().getDeclaredField(S.d("s9glS0A5h7RxPgDGGaAgkw==", 1325340632));
               var91.setAccessible(true);
               Map var100 = (Map)var91.get(var37);
               var100.put(
                  S.d("Te77LK2ciZLyUeqj", -1952452829),
                  var76.newInstance(
                     true,
                     S.d("ui2KI1QHTVdjO+bXhgg=", 1838624385),
                     S.d("CNco9m1+oRRJsmztfsiJKDSzav2+Zff1uFP9kwoI/ErERQ==", 1755298275),
                     S.d("e+1BaGyervABNytgBLLlcKI23Xw=", 1041631835)
                  )
               );
               var100.put(
                  S.d("L/QzILy6g5Gwn/4z", 1208865429),
                  var76.newInstance(true, S.d("PcqB1NQnf4Wh35FjyG4=", 1872510639), S.d("InIy4BjoVpEl9g==", -1345206431), null)
               );
               var100.put(S.d("ZKxDMStykcc=", 1743571041), var76.newInstance(false, null, null, null));
               Field var11 = var37.getClass().getDeclaredField(S.d("UtlJkeZd", -383883326));
               var11.setAccessible(true);
               var11.set(
                  var37,
                  var76.newInstance(
                     true,
                     S.d("AMGMCQ3TwHl/B3/iX38=", 28796693),
                     S.d("bCmersiD6QCVOLk3eonGTc6ZnKATNJLvYaAm6lIB8ga4XA==", 751506487),
                     S.d("2HTc2gK7THQ7M7SlLxTO3WcgwDk=", -1897999175)
                  )
               );
               Field var12 = var37.getClass().getDeclaredField(S.d("A2kipVveRwdBKBiNiLOplj7K", -1351726707));
               var12.setAccessible(true);
               var12.set(var37, System.currentTimeMillis() - 7000L);
               var37.showHudProp().set(true);
               var37.hudScaleProp().set(150);
               var37.intervalProp().set(300);
            }

            if (var2 == 160) {
               C_51413985.m_82944719(
                  var1.f_25803373,
                  S.d("q9HH7I2RE7dFZ++KxOJZTSQa0EXl349YmjN/h0aiBffFLdxCTcm68CMKx54=", 1520227121),
                  var1.f_31800787,
                  var1.f_74192110,
                  var1.m_17688331()
               );
               var4.getStatusTracker().enabledProp().set(false);
               var4.getStatusTracker().targetsProp().set(new String[0]);
               var4.getStatusTracker().hudScaleProp().set(100);
            }

            if (var2 == 165) {
               Profiles var38 = var4.getProfiles();
               this.line(
                  S.d("8EspaZoPcHPck4reSeaelLzeSn7WjwOi/+TX9zuim9s=", -311584797)
                     + var38.create(S.d("H1v1XOVf4SCsJulgNlmmcQ==", -1713340112))
                     + S.d("8Eot9sEq2sA/AmXq", -447982109)
                     + var38.list()
               );
               this.line(
                  S.d("r9oO7jbx5GYetEQHrkMN/MI5IA8KUZRDm7msUxUFPOk=", 758882951)
                     + var38.rename(S.d("kT/I1vmBfmVguV0pLsbzqA==", -529589565), S.d("82SqASrPV8pnvRZg5fmW0WLd", 2077513067))
                     + S.d("Bi0GdzoSqpMTUZ3Q", -1142362625)
                     + var38.list()
               );
               var38.setDefault(S.d("ZLF2ijWywboGiq80gloA+Qm7", -2142675569), true);
               this.line(S.d("M4el5xGHYT+FRmsdgmJeNpC4rpWNtD7SXZDXXdVo2J1MZg==", 1337801211) + var38.isDefault(S.d("AI0zygf+rci1D9nRAnKBLT0P", 2043645687)));
               var38.keyProp(S.d("XJV7WiyXPRhXCnr7DCHCSu1P", 738359016)).set(66);
               var4.getClutchAssist().minimumFallProp().set(6);
               this.line(
                  S.d("J26cr3+RKmwtlscey55dqAJF5eko8aGMrjq8235/7yqlra6RhSFxXw==", 1155220976)
                     + var38.onKey(66)
                     + S.d("XtwqBMH0LtTNh7X/N3wtVH6/dtdmUBB0DaI8fbj/", -977058404)
                     + var4.getClutchAssist().minimumFallProp().getInt()
               );
               StringBuilder var61 = new StringBuilder();
               StringBuilder var77 = new StringBuilder();

               for (Tab var101 : ClickGui.allTabs()) {
                  var77.append(var101.title).append(' ');

                  for (Tab.Module var113 : var101.modules) {
                     if (var113.config || S.d("N5OqGQxLtW4yC/IQVX/v0FYsRZjfnsaQRyayZuuk570=", -1868689762).equals(var113.name)) {
                        var61.append(var101.title)
                           .append('/')
                           .append(var113.name)
                           .append(var113.getter != null && var113.getter.get() ? S.d("zgke2+5ncximWZ7riiZut/l9Yac=", 1471864382) : "")
                           .append(var113.bind != null ? S.d("rSg6+7W0KCBW9AwHxs4=", 810022383) : "")
                           .append(S.d("Wobnig==", 514678017));
                     }
                  }
               }

               this.line(
                  S.d("MNzYVxbn0WQDjTzO", -33077508)
                     + var77
                     + S.d("04sUYRnhA4MrKP9j4PDVMaDwX22bVO5nOvPMs0UQWZD5lNr2JwQ083JHLhmwvPwxmroYACxHbI9H8eXxujD0TsYyiZDlm3zw", 867837751)
                     + var61
               );
               this.line(
                  S.d("eU/s3wABKYWhidW4PLyAgKJ8BYOw5zRKhKTW6WdyhTQ=", 1111425825)
                     + var38.delete(S.d("vU1wrKdPS3fvx6h/2QZSP7po", -225022596))
                     + S.d("Tps+xvRAa8YMe1ob", -1067777967)
                     + var38.list()
                     + S.d("7DxdXqCYTSduYVgCMBvMOvpWIOv4TE3OHGPxCFrQ", -1384234013)
                     + var38.isDefault(S.d("ueGOG4/XPR4AZDC47SzOEykk", 346789992))
               );
            }

            if (var2 == 170) {
               var3.m_83442988(S.d("qN7WrndrS5jwhC4r7ZnZFS9jiUPFNw==", -1270548686));
               var4.getInvManager().enabledProp().set(true);
               var4.getInvManager().allowManualProp().set(false);
               var4.getInvManager().sortHotbarProp().set(true);

               for (int var39 = 0; var39 < 9; var39++) {
                  var4.getInvManager().slotProp(var39).set(S.d("8AafyYQD6YY=", 2145781143));
               }

               var4.getInvManager().slotProp(2).set(S.d("87rcZecDjdTjYQ==", -872890697));
               var4.getInvManager().slotProp(4).set(S.d("IcLbn0r6Nvv9z9cQ", 584203036));
               var3.f_29439708.m_03221464();
               var3.m_83442988(S.d("dv9mhEqGheQ/sCoS+oj3i8S8", -1678459837));
            }

            if (var2 == 175) {
               var3.m_83442988(
                  S.d("CQuvTsO+8sZDSpCYWiGhZatCMZLXKgvn2IMFYmNWaBLlsCQBBk+Js6ReOhuz0RngNx6nWCbJQnyd9bhtMGOy/MMQ92RLlbMLjZ0mKNvowpjNCeLvI5l9Gw==", 1734086359)
               );
               var3.m_83442988(
                  S.d(
                     "/G1XV5inzpS7+9bPijoAvtvPBnmzBGGl/TXtwAg714ctFIB0keOeWpSIuYqFlfxxmOqpWDD0i7BWv0jziLoXHWDHNcFEC9T6By9BsqFpw00FjC55q9BeCKjuQpfuFCdk9FcsCA==",
                     -627115960
                  )
               );
            }

            if (var2 == 180) {
               var1.m_52715402(new C_85589673(var3));
            }

            if (var2 == 200) {
               this.line(
                  S.d("1+qgZobGxzH3bdEgF4R8rIXTswLXgtxlZyFTKITrSA/A5f6/b4lE0IeztNceuIwvgk0l0gyvMZX1XrxeZINVbc+9LAniHDYxV7QtDNL5JhRPgDQhlb0=", -1620496505)
                     + name(var3.f_29439708.m_87969967(2))
                     + S.d("d+jEQe12hs4VO1seLD0=", -320225747)
                     + name(var3.f_29439708.m_87969967(4))
               );
               var1.m_52715402(null);
               var3.m_83442988(S.d("tH7dGBNbUw6ygsxELQTj0sB+", 591756472));
            }

            if (var2 == 205) {
               var3.m_83442988(
                  S.d("jh1qbkXgVjWeChUdQ0WzMcVQAIAlwCQxckgbOdHClSqBQ3HuR9KLt3P+Ttd7c1NP+a4+ma44as+lqq8yOh0iB+AYYtVKV1he953MugZg+mbzbCE6QEAVXA==", 102366550)
               );
            }

            if (var2 == 210) {
               var1.m_52715402(new C_85589673(var3));
            }

            if (var2 == 230) {
               this.line(
                  S.d("ESmNPAn9ZhyhSWBc3cmO8i8Qdj5qifplGJkAO8md3/vs8NpNULgz5QLn5biwFWb83L4vMYKPcdPnoL9vlnj1gBUIk9m3FKf/UwsfvgcTx7s5Xg==", -378654569)
                     + name(var3.f_29439708.m_87969967(2))
                     + S.d("hFCWCQQ7fxUtf8hBcvU=", 694889841)
                     + name(var3.f_29439708.m_87969967(4))
               );
               var1.m_52715402(null);
               var4.getInvManager().enabledProp().set(false);
            }

            if (var2 == 235 || var2 == 404 || var2 == 521 || var2 == 534 || var2 == 621 || var2 == 761) {
               this.wire(
                  var2 == 235
                     ? S.d("qwmIiNmUSc3UiQ==", -1705723560)
                     : (
                        var2 == 404
                           ? S.d("N8bfyVSyt341RmfhouvyhSv+eAXkjudUCRVfpP4b3kSglXkFkPgdQg==", -1458620148)
                           : (
                              var2 == 521
                                 ? S.d("ZR5egGmznFfKvk2RSpSqcjBMzPKTEV30pWpPwfnlxLiXPiHH", -596414770)
                                 : (
                                    var2 == 534
                                       ? S.d("S59dv1S56nbKkfCdY5o=", 294334327)
                                       : (
                                          var2 == 621
                                             ? S.d("peE+2EBZkGs47Dty2rCnZg==", 175133278)
                                             : S.d("eOlhbQibJ39oi7m5ivrhSbpnxDo8HmzFZqmVlSkovRcd4WT7uyUSXqLfU8J+rucevOIUH6gGISGkeqKf7wyeOA==", 525043589)
                                       )
                                 )
                           )
                     )
               );
            }

            if (var2 == 235) {
               var3.m_83442988(S.d("RRZg6UWuS2QaeokZ3cHqIRjrQ18iDA==", -162985347));
               var3.m_83442988(S.d("ffJDggepRrULfvBdrEh/4MZi", -1341481298));
               this.bedX = (int)Math.floor(var3.f_78826675) + 40;
               this.bedZ = (int)Math.floor(var3.f_97691941);
               var3.m_83442988(
                  String.format(
                     S.d("tgzq+yBIYyEwiODNAL4x4PcmFM4eAjIL0EJzEQXlSO3IOZM36K+SllPLSx2cqE+AT6g=", 2105286735),
                     this.bedX - 6,
                     this.bedZ - 6,
                     this.bedX + 6,
                     this.bedZ + 6
                  )
               );
               var3.m_83442988(String.format(S.d("kjcYFcctjCmaUsdaANwNFFfSRqTFdH9SLNr6e4uUpe3DshgWOJ2Hfw3BKZVY2g==", 1378774162), this.bedX, this.bedZ));
               var3.m_83442988(String.format(S.d("/7d08YWmxbtylF8gh2d4yOhiK3XiyEZ5wmIjxEn73nnG/quAzxQMMmLdQzYfJQ==", -393773776), this.bedX, this.bedZ + 1));
               var3.m_83442988(
                  String.format(S.d("0FJK8V5cj5yLD3K0/2bbuR2il4QjVP5HYdFh5ujzojem6NYF65Tr3zfrSp04pA==", 2079729911), this.bedX + 0.5, this.bedZ + 4.5)
               );
            }

            if (var2 == 245) {
               var3.m_83442988(
                  S.d(
                     "ElyS7tu4iPBtg96rXAN6AhewnEvv49TTM39u2nBkGqXth5l8jc0bfJlxVpET/vrvbHEnkB7K7B67k/mXHiIEBoptbjBV1XACxihZTcg7SsmmgzFlq/B7ldGlZYorLzGia5Y=",
                     -21164255
                  )
               );
               var3.m_83442988(
                  S.d("9SNfAT7OQDUdMqrxRAxLVQQ2Z3yJpKCeb66aGHR24RVZqA42zWcOvKGSkpya4BjTk1bNfACWt4+tUogxO9jcJfC9hGMyR+AnA7OVPIHilv4bHd+xZwoD4w==", 1523282618)
               );
               var4.getBedDefender().modeProp().set(S.d("HjebGGP4qzVX7BXfBEM=", -1412258196));
               var4.getBedDefender().styleProp().set(S.d("DOWMUrJRusHmuP/0gw+rXcZ1GqydLQLCYZg=", -1752403901));
            }

            if (var2 == 250) {
               var1.f_58088711.f_33865429 = 1;
               var4.getBedDefender().enabledProp().set(true);
            }

            if (var2 == 262) {
               this.line(
                  S.d(
                        "fc2eT3c8UnKTeIkxd3/zQ+bNm5Amau6Yn38bbdQCMmTmENAfe11+yI/bkv19qlOi9frVv3ktVovb2EuqgE63GxB5cteVi/1gkj+1q4OaTd8RklG4cqMiXulwFspPeLIw4F5axJsHNfS8mmpRe5cS1JhgxG2lkH+5q0XykGPkNmwBFOSyyhv2kinA",
                        1935170573
                     )
                     + this.defenceCount(var1)
                     + S.d("8YBbOZgOW4WrnFFOw2dCjfSzFsrIYtFpasKP2X6yxA5HC+mGKCqmFD5k", -653003135)
               );
               var3.m_83442988(
                  String.format(S.d("KT6olRH3Z/87SrQqSSl2KSXK3nrNnF+452QQr2IwHfz9XvlX+0zLwS+RwVIdWD9zaz8=", -2081132649), this.bedX + 0.5, this.bedZ + 1.5)
               );
            }

            if (var2 == 268) {
               this.line(
                  S.d(
                        "KVyfjRY/UiAB4y5CnDx9mhXQS84wLpq/wlR0+CzY7NWGPwbu21f0iFZwIWBSxKPcwXzp8EEsLnWBTiFKWP3oPNpY3wr5l3j2/7HKTxJueIGXmSLjQgFXgwFVMcu7mR3F74K72FNC/qyMNJO8S+HnyLnS65y0hDFZ",
                        1003688314
                     )
                     + var1.f_26407825.m_77852500(new C_32594356(this.bedX, 4, this.bedZ - 3)).m_41958956().m_72526337()
                     + S.d("rtWxPLM2fixxrw==", 1596480681)
                     + var1.f_26407825.m_77852500(new C_32594356(this.bedX, 4, this.bedZ - 2)).m_41958956().m_72526337()
                     + S.d("9Mp4YD6gHuVZFXENY6RLox+IlVKy1F5hGxns/eG2XhQ=", -876879379)
                     + var1.f_26407825.m_77852500(new C_32594356(this.bedX, 4, this.bedZ + 3)).m_41958956().m_72526337()
               );
            }

            if (var2 == 400 || var2 == 585 || var2 == 701 || var2 == 760) {
               this.line(
                  S.d("BSU0oEMKbpkIDEK8", -1033290953)
                     + u.placements()
                     + S.d("ueekkGFIkYajHOw5Ts3DCsGmHcdkBriB3rk=", 1446688158)
                     + u.turnedAfterPlacement()
                     + S.d(
                        "wdNinqebPF1ZALo2fIwn4KPuYflNHvziyev9II5nyB1jAGO++mLjPN5HEYfNHKeDJ1nq6bL5Hm9ZQfoeyE6TKAxYZPcnK25upidA/aBMyLrnejSi1Fmpak7bTnCliI4YRrOY86kYVxyZ7Ol2D62yL/Q5yWdCjc4xZW+150l/pAS4iAUd0zc=",
                        1882071861
                     )
                     + u.serverMisses()
                     + S.d(
                        "x+Opp21Wwm1uTLOJlqSw8fcZp2CKZu+N5oF5Iho/n80wyTkKGI+JX5iOSp2jO5GUvLYpX8Bu3BbqgOvgdaYM4JKHKnn17vOK5EuxtfzS2eRu6KWqZKBpR9iMtFMMsA==",
                        1588599877
                     )
               );
            }

            if (var2 == 330 || var2 == 400) {
               this.line(
                  S.d("AVrA+U/+F9EqeMN2ZnWx1EIo2vlSEKiHnfrn8uIDCsPjCev7Fru18gmJvYiKPQ==", 401052511)
                     + var2
                     + S.d("8GYBfw==", -1861185232)
                     + this.defenceCount(var1)
                     + S.d("UloX+W/gE4KncPz5diokskKpTUCjpZuY+M0cBBnn", 931697716)
                     + var4.getBedDefender().enabledProp().getBoolean()
                     + S.d("mwk=", -434261477)
               );
            }

            if (var2 == 290) {
            }

            if (var2 == 288 || var2 == 308 || var2 == 368) {
               C_51413985.m_82944719(
                  var1.f_25803373,
                  S.d("6gzFDnKQpsPlCEBPOBAE2TicLJaYAOrYy9oIdRs2TNQ=", 1074776933) + var2 + S.d("m292At+NWIk=", 1652422098),
                  var1.f_31800787,
                  var1.f_74192110,
                  var1.m_17688331()
               );
               this.line(
                  String.format(
                     S.d(
                        "3IPPBtkeOpGYemsODz15DUIWBTUrhfE7w23jp+Xiw8fRwVIkbST9Z2wPbg+yaXzIS9z3G9kUEaRnDfoLv4GJ7J/RlPvF5BTV52w7mwtHnwFk0x61MDIaI6jGhAM=",
                        -1538342594
                     ),
                     var2,
                     var3.f_78826675 - this.bedX,
                     var3.f_31030949,
                     var3.f_97691941 - this.bedZ,
                     this.defenceCount(var1)
                  )
               );
            }

            if (var2 == 310) {
               var3.m_83442988(
                  String.format(S.d("qjkoS6afTn2qmRzeo+0mNmlos6Gg9OpiYFJ6JFHFT0DNV3OlluEXIk6Sku8PiQW7gAA=", -294323827), this.bedX + 0.5, this.bedZ + 2.5)
               );
            }

            if (var2 == 330) {
               var3.m_83442988(
                  String.format(S.d("8WTGtxYDWHfV1Lmvcl3tuxrVaYIjirbNqckg/ttKEaFVAVoWCgsfIRw0BO7M0QAvfwQ=", 201820376), this.bedX + 0.5, this.bedZ + 3.5)
               );
            }

            if (var2 == 350) {
               var3.m_83442988(
                  String.format(S.d("o+sFmpUvdZuzKeALNQgQBl3TMjiB0QFy6oyPgrjapH/2FLEp34uw+rVENpa9JeSsDfI=", 649910829), this.bedX + 0.5, this.bedZ + 4.5)
               );
            }

            if (var2 == 289) {
               this.line(
                  S.d(
                        "GzmBfa9RyGR1Qe2LBqT8DI1ELP5wZMPxPd8mDy5dULWQAVscNlMpAHW55gXXgZG7c378uk3TplGxDPUWsuOmulpYazf4wys3MFbsuyNcVQnpyoRtNkHnHyU+oXVjxuInz5DvZFg25RrbxCwl7+f0JTPoA90ufvxKKbnjjKY3MmcgzWOqX5uyHEkNgm5cUi81Dg6gxzxF",
                        1546951956
                     )
                     + var1.f_26407825.m_64558657(new C_32594356(this.bedX, 5, this.bedZ + 2))
                     + S.d("4P8LBz+tkqE=", 1321481926)
                     + var1.f_26407825.m_64558657(new C_32594356(this.bedX, 6, this.bedZ + 2))
                     + S.d("KomgWmYJ7w3c735igikE/xDwSxgSPBoUZ3Ykofy7VaoeHbOj2VBrnVr8VYpfgfkKC4Qnr+Ujdey17VfJ/dtNEe45BOgc5iAxeJwKaA==", -997169232)
                     + var1.f_26407825.m_77852500(new C_32594356(this.bedX, 4, this.bedZ - 3)).m_41958956().m_72526337()
               );
            }

            if (var2 == 290 || var2 == 360) {
               this.line(
                  S.d("B/aM2x85MqqGQbEp5vU19+52CqRQEDzY0tOpXR5aT+JYBjoIzysCGT3Ga0FZ6A==", -1288537068)
                     + var2
                     + S.d("tzjTtw==", -54633228)
                     + this.defenceCount(var1)
                     + S.d("LeVbrzmfBKo=", -1501985589)
                     + String.format(
                        S.d("akFl0JtaOmMMjnvFkZ9DHdhnj66mGpEs7zKszrDZJOPiJbY7sRywSCPww+iOuTtYt814mWA0Vx8=", 2036870599),
                        var3.f_78826675,
                        var3.f_31030949,
                        var3.f_97691941,
                        this.bedX,
                        this.bedZ
                     )
               );
            }

            if (var2 == 401) {
               this.line(
                  S.d(
                        "7FhJWENVz7LcQn1xCYb6dRIOlhI8/gYM7BUs4Dw0op3mM83Wsfg0d9eS+QFUXPA5OaFVmkl+jLCuaJ2CEUSuyp/8x2A8JXUI1VdwzoUnqFz5/x8w3KPCztcp1wK0yJYjF/0m4DgiJDN+IdybZfoA5rLk+qpFHryY",
                        -1752203031
                     )
                     + var1.f_26407825.m_77852500(new C_32594356(this.bedX, 4, this.bedZ - 3)).m_41958956().m_72526337()
                     + S.d("hamOS/9qPSXR0XiqlWVe9AmHaYIJMEqc+BFWwaQqOvjxfvAJTBM3HA==", 1194859311)
                     + var1.f_26407825.m_77852500(new C_32594356(this.bedX, 4, this.bedZ + 4)).m_41958956().m_72526337()
                     + S.d("B/S2U6ePnCtfB7fw", -900462988)
                     + var1.f_26407825.m_77852500(new C_32594356(this.bedX, 4, this.bedZ + 3)).m_41958956().m_72526337()
                     + S.d("Pf0=", -1112260216)
               );
               C_51413985.m_82944719(
                  var1.f_25803373, S.d("esc04bQlxJboRJNoXcJrBKzu7JlUIhUHA6t5PZqefQO/ZDTyTt0=", 1780955199), var1.f_31800787, var1.f_74192110, var1.m_17688331()
               );
            }

            if (var2 == 404) {
               var1.f_58088711.f_33865429 = 0;
            }

            if (var2 == 405) {
               var4.getBedDefender().enabledProp().set(false);
               this.bedX += 20;
               var3.m_83442988(
                  String.format(
                     S.d("6O9KXGs3wMNSGfxiS5RJ/x6KMH4pbSgORQYXTaD+YKQ5kDtizF13NG7RAJkOCTiM6uo=", -1360228616),
                     this.bedX - 6,
                     this.bedZ - 6,
                     this.bedX + 6,
                     this.bedZ + 6
                  )
               );
               var3.m_83442988(String.format(S.d("e9q/SZoTcyi5QAZUoaXY4pSPrxvetYWqjEHw/LPbw6yTQ4x8Z6IlX3NgjWt0DQ==", -901209161), this.bedX, this.bedZ));
               var3.m_83442988(String.format(S.d("VOXNfwFtont4EG4CKbTM0spJNbX5ewl/Ec77eJHKAWM6tpOMjvlbKm75oYQ4vw==", 522278885), this.bedX, this.bedZ + 1));
               var3.m_83442988(
                  String.format(S.d("jY9YhJByqBftWjal3HidhgK6CIS4bLsjAWAqJm2x74lROdQBiRSNgMQhTAP354Quv9Q=", -341449535), this.bedX + 0.5, this.bedZ + 0.5)
               );
               var4.getBedDefender().modeProp().set(S.d("g2za5YaEH2UlIw==", 1030679933));
            }

            if (var2 == 415) {
               var4.getBedDefender().enabledProp().set(true);
            }

            if (var2 == 430) {
               Field var40 = var4.getBedDefender().getClass().getDeclaredField(S.d("lr7cNVTg0NlU47BxmPh5fys9H/g=", 1537136428));
               var40.setAccessible(true);
               Field var62 = var4.getBedDefender().getClass().getDeclaredField(S.d("yXR/AmFjy86Ybk5JiAY=", 578522510));
               var62.setAccessible(true);
               Object[][] var78 = (Object[][])var62.get(var4.getBedDefender());
               StringBuilder var93 = new StringBuilder();

               for (Object var108 : (List)var40.get(var4.getBedDefender())) {
                  Object[] var114 = var78[(Integer)var108];
                  var93.append(((String)var114[0]).charAt(0))
                     .append('(')
                     .append(var114[1])
                     .append(',')
                     .append(var114[2])
                     .append(',')
                     .append(var114[3])
                     .append(S.d("AgXdVA==", -1905774767));
               }

               this.line(S.d("weT5lBsG8dqgu/ne37vxc1hYaKLGQSPx6uyowAT6+LlUnVo7ss1EjM7sdVWWV3FNjJ8yMEKBYPVzHA7HFTCqj1wrsaA1DdD78HU1WQ==", 561596475) + var93);
               this.line(
                  String.format(
                        S.d(
                           "uQwqG59XEvNqV3n3GYEG/I0yADfBTBmCdXiDjeS2vOrpNin0glFbhM2tqZbvBlQoeO7jyIKTqGYvlria73wM1wrT8ZeRFPVeK7sY/9Zw5R4YqUNoPosUMZsu+mLyWXfz",
                           1137594316
                        ),
                        var3.f_78826675,
                        var3.f_31030949,
                        var3.f_97691941,
                        var3.f_31030949 + var3.m_75246573(),
                        var3.f_80130373
                     )
                     + S.d("z74=", -65904801)
               );
            }

            if (var2 == 520) {
               this.line(
                  S.d("wA5PRaOC3C7hQij0h0jhsVW84UyP+EPSNGnh+ByPfdvwA2snfWRCoQ==", 1832134771)
                     + this.defenceCount(var1)
                     + S.d("ofXahjwy59D6snnn9YB9PXNN/ZsoBCfi58X2H5Bo", -215876466)
                     + var4.getBedDefender().enabledProp().getBoolean()
                     + S.d("I+M=", -1712428292)
               );
               var4.getBedDefender().enabledProp().set(false);
            }

            if (var2 == 522) {
               Method var41 = n.class.getDeclaredMethod(S.d("jbIsNRfSYFjgQWsCZS48eg==", -2021706215), List.class, List.class);
               var41.setAccessible(true);
               ArrayList var63 = new ArrayList();
               ArrayList var79 = new ArrayList();

               for (int var94 = 0; var94 < 21; var94++) {
                  var63.add(S.d("ronfGdHA5OQ=", 238451692) + var94);
                  var79.add(var94 % 3 == 0 ? S.d("8Zmq7pJ/EfcGVQ==", 155191431) + var94 : S.d("/8WB+myo7YQ=", 1377094346) + (20 - var94));
               }

               var79.set(5, "");
               this.line(S.d("UtIgSeKA0xfFhRg+hXD+ggKTUhAcXcbj", 412907860) + var41.invoke(null, var63, var79));
            }

            if (var2 == 526) {
               Field var42 = var4.getBuildLimit().getClass().getDeclaredField(S.d("Ve1ywaOtNSo5ehNT", 1747761830));
               var42.setAccessible(true);
               var42.set(var4.getBuildLimit(), null);
               this.line(S.d("qJT/b8How6RvZbs30T2UU7v+ByMObjp9aSFsav/0XHG8ZwVJI6G7cCk5HCJmP8GYUrKFJB1j", -2130749183) + var4.getBuildLimit().hudLines(false));
            }

            if (var2 == 528) {
               C_73166169 var43 = var1.f_26407825.m_63054104();
               C_30593188 var64 = var43.m_33408372(S.d("Oyd8jDGZEDNIXWCn", 135302261), C_66561723.f_36934639);
               var64.m_54775007(S.d("DmiRguYXHlFcDKKIaF9Oov6RjHs=", -1176085068));
               var43.m_82461954(S.d("ZcC4fqsm05CKfW0rASJm1D9kcNpkgtMCaKgKXMn41AI=", -1697653034), var64).m_75787907(5);
               var43.m_82461954(S.d("S22oSr0Ly6I6LO/hGHD6m/ljJ5Z09iwn", 2133026038), var64).m_75787907(4);
               var43.m_17466462(1, var64);
               Method var80 = Recovered_41.class.getDeclaredMethod(S.d("6k3xIkNqqQ5BhlMtZpWwIA==", -1446780110));
               var80.setAccessible(true);
               this.line(S.d("R2SF6mkKasaWHodexDzYjYREciCN80gX392WfKRfGQYpD/n1RKj+bTJY", -631381413) + var80.invoke(null));
               var43.m_17466462(1, null);
            }

            if (var2 == 530) {
               Recovered_1c var44 = var4.getVelocity();
               Field var65 = var44.getClass().getDeclaredField(S.d("sXsf/mKDBZBhbbX93WQNuz5DWGOSuIBLOHB6PQ==", 656436832));
               var65.setAccessible(true);
               Property var81 = (Property)var65.get(var44);
               boolean var95 = var81.getBoolean();
               var81.set(true);
               Method var103 = var44.getClass().getDeclaredMethod(S.d("Xfzwdte+eWQHDp44", -74995186), Minecraft.class, C_57778754.class);
               var103.setAccessible(true);
               String var109 = (String)var103.invoke(var44, var1, var3);
               C_29057998 var115 = new C_29057998(var1.f_26407825, var3.f_78826675 + 2.0, var3.f_31030949 + 1.0, var3.f_97691941);
               var115.f_24826402 = -1.0;
               var1.f_26407825.m_34714727(-4343, var115);
               String var13 = (String)var103.invoke(var44, var1, var3);
               var1.f_26407825.m_89704395(-4343);
               var81.set(var95);
               this.line(
                  S.d("bRkQ9j5k3Ryuas6TanVuqQA/DVOCU36lI8fGLRB87K98i2wOetzarp/gD2sHGbaeBX+sNB0n9MjtBhoqjIwGfg==", -1120527571)
                     + var109
                     + S.d("WyYTVBJpV3B8YVNZaWLHKKvBxdiAwnxeQtTFgxfUlFC/VcK3", -1852198498)
                     + var13
               );
            }

            if (var2 == 535) {
               var4.getBedDefender().enabledProp().set(false);
               var3.m_83442988(S.d("DlPSpv5vwet/q+BY3psPp1HP", 1382539129));
               this.blockX = (int)Math.floor(var3.f_78826675) + 30;
               var3.m_83442988(
                  String.format(
                     S.d("TTA9TRMfblYsBVztkQrZ5EIPxcIq1RXH7Ed//1ab/+pkep6IR3tq8M/XKJkdSpKoZJo=", 676519545),
                     this.blockX - 3,
                     this.bedZ - 3,
                     this.blockX + 3,
                     this.bedZ + 3
                  )
               );
               var3.m_83442988(
                  String.format(S.d("9SnF7ioGxMfnElTfBFcd/xuWDkU5yBsFuk6uT4GLfvcKudZ5a9G85VMLvCG65Q==", 395593933), this.blockX + 0.8, this.bedZ + 0.25)
               );
               var3.m_83442988(
                  String.format(
                     S.d("1NbuAPmr3yT7fAY0La0gg3369yc2P+6ll5CLcMZNbZWaS/B2V5MLWU5qf3IX24cNNhv/EPee", -1288185606),
                     this.blockX + 2,
                     this.bedZ,
                     this.blockX + 2,
                     this.bedZ
                  )
               );
            }

            if (var2 == 540) {
               var3.m_83442988(
                  S.d("Ka6Bzn+FZDbZYqN3ml/VunmALcyV4SFvR1wirNPz25BrxVHg2a0/fl5+EYXUfJHrLnQvmveon261mF2ymMuers72LER02H2SnrkfOLwQ8ZkJ2XDWUDHKsQ==", -975625330)
               );
            }

            if (var2 == 545) {
               var4.getBlockIn().enabledProp().set(true);
            }

            if (var2 == 565) {
               this.line(
                  String.format(
                     S.d(
                        "INeNFCxQyiNdMWPK1DrgiyExD3nbO5hkhr4+fUUxHWXC3N67sbAHliGy50prgYTnQx7ajqYkxVHzaSw6pueHYLs9/VsvC+vZen1+WZjcqcY+KB0uNfwBjFXPZcKztth8+CkOC2Qx5+aasttlfFGSzw==",
                        1749740541
                     ),
                     var1.f_26407825.m_77852500(new C_32594356(this.blockX, 6, this.bedZ)).m_41958956().m_72526337(),
                     var1.f_26407825.m_77852500(new C_32594356(this.blockX + 1, 6, this.bedZ)).m_41958956().m_72526337(),
                     var4.getBlockIn().enabledProp().getBoolean()
                  )
               );
            }

            if (var2 > 545 && var2 <= 560) {
               this.line(
                  String.format(
                     S.d(
                        "x4hhtmjWeK7Qfw5dSaS0MMxKo95av9Rs6qhkwpz91NO3SJQaIA47qRbo2mhxgRfslvLKPNbUEgE0NZhdG6BK2QNctSV8LdEB1dFkmFMBTCPov6p2uG5FTzg0vWkS4x2eRVmis1RmXWg=",
                        16197692
                     ),
                     var2 - 545,
                     var3.f_78826675 - Math.floor(var3.f_78826675),
                     var3.f_97691941 - Math.floor(var3.f_97691941),
                     var3.f_92990329.f_81168741,
                     var3.f_92990329.f_54482307,
                     blockCount(var1, this.blockX, this.bedZ)
                  )
               );
            }

            if (var2 == 585) {
               this.line(
                  String.format(
                     S.d(
                        "DqZiIQBS0An+kFJCuOHJq5x7a9KNsGki2sImVho48/jh0BpbdSKc5K7/XvVEWy1xi3O/h81NOcL+brpFvaRBJSLsHkziXMoHaZRUA93IOqgNaCHYDpcBVxRHxPc3g2e+/8QXEbpyTkoqY7GK5rFOYsCenhz/48naB33rkwCBgxEOLYLL8Jq6/7ABKhoJFVZSdXEV2/UY+egPN5gA3G2W1mkvD5Nn4x/nVe8e8DTG6TtosM31h+oQTdLZsiYd9yP6H5itBg==",
                        1453231176
                     ),
                     blockCount(var1, this.blockX, this.bedZ),
                     var1.f_26407825.m_77852500(new C_32594356(this.blockX, 6, this.bedZ)).m_41958956().m_72526337(),
                     var4.getBlockIn().enabledProp().getBoolean(),
                     var3.f_78826675 - Math.floor(var3.f_78826675),
                     var3.f_97691941 - Math.floor(var3.f_97691941)
                  )
               );
               C_51413985.m_82944719(
                  var1.f_25803373,
                  S.d("8ktj671FvIT2UUquz7VBYABFPTtYpUBHuy54XgE5Wp1QLxtJnsrE8ZH43QqN3A==", -1762362268),
                  var1.f_31800787,
                  var1.f_74192110,
                  var1.m_17688331()
               );
               var4.getBlockIn().enabledProp().set(false);
               this.blockX += 10;
               var3.m_83442988(
                  String.format(
                     S.d("J6Q69E17Q5cC2mARv6Tovh+hzj6Pexk4aTD/UswC3fzrouoxbcSZGqi+3cT5mHYatks=", 1208289362),
                     this.blockX - 3,
                     this.bedZ - 3,
                     this.blockX + 3,
                     this.bedZ + 3
                  )
               );
               var3.m_83442988(
                  String.format(S.d("ZmVKViX8TBfKpXDVAYNqgSc46svitEVPNg7oI30rpjVezlK0VByo4Vfs3RksNA==", -920063706), this.blockX + 0.5, this.bedZ + 0.5)
               );
            }

            if (var2 == 595) {
               var4.getBlockIn().enabledProp().set(true);
            }

            if (var2 == 598) {
               var4.getBlockIn().enabledProp().set(false);
            }

            if (var2 == 601) {
               this.chatBefore = chat(var1).size();
               var3.m_83442988(
                  String.format(
                     S.d("x7RPoTOjpViNN9ldO4wcpqYZFC6zmFmXMrVJnNNxmC2YBRXJ7WWNpmmJ4oBdwgeYMWU=", 472475696),
                     this.blockX - 1,
                     this.bedZ - 1,
                     this.blockX + 1,
                     this.bedZ + 1
                  )
               );
            }

            if (var2 == 620) {
               this.line(
                  S.d("Be56bE6ZivSc8nUftp35vZ9u7jAahbwP0LjQqMcc4xWYR02dAyqox3lc7Nwg+g64ar+HFIhel9Xkv5rGT8Q=", 1081147263)
                     + blockCount(var1, this.blockX, this.bedZ)
                     + S.d("tNOgj/eAgAfTOzIc6QovbLvB2sqZbPW928llc+S93np7zopi7bYJCca1NogBP+Chir4=", 495877805)
               );
               this.line(
                  S.d("G6JtPDLdOtJy/D0Smx1p9HPMZfJk7BBDYlL6VOBuZBGuBEcFL9ARxW9GODeCoz5bkbQ4xIg37r0YRvmS7M/dBR1NkAQ/prEgxuf9Fq46cjquqA==", -1811012929)
                     + newChat(var1, this.chatBefore)
               );
            }

            if (var2 == 625) {
               var4.getBlockIn().enabledProp().set(false);
               var3.m_83442988(S.d("7BafNdBAJaTXWTxTa5jRDAEofnA3Mw==", -389814309));
               var3.m_83442988(S.d("D9KdDgrxqCKSee0MVIA24yGF", -491754552));
               this.ladderX = (int)Math.floor(var3.f_78826675) + 20;
               var3.m_83442988(
                  String.format(
                     S.d("E6wWGHuRPxlPDuttBmeYdDxOLaU5pzAnKz+cImfxmUUkMpb2w7B7pNfzv3QwktaXNL39iQ==", -1226834278),
                     this.ladderX - 4,
                     this.bedZ - 4,
                     this.ladderX + 4,
                     this.bedZ + 4
                  )
               );
               var3.m_83442988(
                  String.format(
                     S.d("zh2aNwmie5JWMovhyZ6fTrwP8T2Y3Gr7tsH+alWDpiG9F0h/Vm8EICggE1+qxIS/zp+t1USI7t0=", -1124037621),
                     this.ladderX + 1,
                     this.bedZ,
                     this.ladderX + 1,
                     this.bedZ
                  )
               );
            }

            if (var2 == 630) {
               var3.m_83442988(
                  S.d("j7Y7ypueB8hxkOl/kvkeN5AQ/ioTJiDVOaJCiSJNr3lkresOi5sWwNJNPds6VuE5G/xpWqQdgj7viFsEY+8rnfQKrTXYT7Ap9IZ8CPL9yw13a0DvgoZL3A==", -1815543316)
               );
               var3.m_83442988(
                  S.d(
                     "buAp3VsEFbiv/9Vv+HesVhKQpAofx9gBZCDohTxWXN9NRZ7pOpPxH+cPvN5pakn/mnaLsvHYy2udi1hjeUGGGbR5j+9wOKU43dRUKYQTHFMzdIYwPNmTAdJ9mTs=", 2078815593
                  )
               );
               var4.getClutchAssist().ladderProp().set(true);
               var4.getClutchAssist().enabledProp().set(true);
            }

            if (var2 == 635) {
               var3.m_83442988(
                  String.format(S.d("Ig9tRzZsJFXxFCrlybaUxMk7a6fpg0ktnX9lf/ddbXUy9dW8WQxcx9tjmTQPMhIsUDg=", -768179186), this.ladderX + 0.5, this.bedZ + 0.5)
               );
               var3.m_40441167(20.0F);
            }

            if (var2 == 638) {
               var3.f_35148123 = -2.0;
            }

            if (var2 >= 636 && var2 <= 700 && (var2 % 5 == 1 || var2 >= 638 && var2 <= 650)) {
               this.line(
                  String.format(
                     S.d(
                        "m9qjAnZo0ntYXY7UApsq1t7yg5xk2pe7sIigRBs/76qMlU54a5ZuZfAA0o3GFbp+m9Ndq8FkKySWiJwb83Nwu31N8Y43WsGkBBiMS3ZIb+Wf35HLg+PhIXI9/OSe21J/INNyTUNYoG71WftVanoORqK7chdO5jxjbQJfBcyP1D5h7Ao9iETFgvbOivnvJhX3IqjNGX2+muXbvo6LoygiO3Qvv3RymB6OYa9bTw==",
                        1067193433
                     ),
                     var2,
                     var3.f_31030949,
                     var3.f_35148123,
                     var3.m_05676876(),
                     var3.m_40164672(),
                     var3.m_09697920(),
                     name(var3.m_68650840()),
                     var1.f_70816363 == null ? S.d("Urw=", -737468241) : var1.f_70816363.getClass().getSimpleName()
                  )
               );
            }

            if (var2 == 701) {
               StringBuilder var45 = new StringBuilder();

               for (int var66 = 4; var66 <= 34; var66++) {
                  for (int var82 = -1; var82 <= 1; var82++) {
                     C_81592558 var96 = var1.f_26407825.m_77852500(new C_32594356(this.ladderX + var82, var66, this.bedZ)).m_41958956();
                     if (var96 == C_53524147.f_29789050 || var96 == C_53524147.f_06064716) {
                        var45.append(var96 == C_53524147.f_29789050 ? S.d("kOz5Lqh6/EVvSsKG", -445322245) : S.d("p0gQdxXyRlY=", 1233792188))
                           .append('@')
                           .append(var82)
                           .append(',')
                           .append(var66)
                           .append(' ');
                     }
                  }
               }

               this.line(
                  S.d("yMaByG+jSGj2puSbvuIGGXxBjYpXkx9iRJiJqHQ9g45/yK7Py6+hcq6YMxs=", 2121336848)
                     + var45
                     + String.format(S.d("miJJLyk0iciSorePThbLF7FcUfUVqoANmJ5T+M6uAEwt/OTt51swoJScUKiFhR8d", -949556845), var3.f_31030949, var3.m_09697920())
               );
               C_51413985.m_82944719(
                  var1.f_25803373,
                  S.d("RPcGW9Msll5e0sAMQA0oKJkxDln1HkBMrNM1MCcfrjZGo0qTwYDJU77qkb0=", -478454045),
                  var1.f_31800787,
                  var1.f_74192110,
                  var1.m_17688331()
               );
            }

            if (var2 == 705) {
               this.ladderX += 12;
               var3.m_83442988(
                  String.format(
                     S.d("UUXCvQoCAhLiRM7mWX4aXKeLwdkVBrNYIeYXKTu71xXXGrX0AkwbXoGBX8GjsK4dNbBhgQ==", -989032793),
                     this.ladderX - 4,
                     this.bedZ - 4,
                     this.ladderX + 4,
                     this.bedZ + 4
                  )
               );
               var3.m_83442988(
                  String.format(
                     S.d("EfgLoDeJX/6SFWvZdtKms4M3Z8qIgQJk72PFVylyr7KIA15F5oq8TIys8w8wiF/1llwFKjhYi4I=", -318247507),
                     this.ladderX + 2,
                     this.bedZ,
                     this.ladderX + 2,
                     this.bedZ
                  )
               );
            }

            if (var2 == 710) {
               var3.m_83442988(
                  String.format(S.d("DqAi0l2gOKLHZZda1kMTm8NwOTnRu37BM64N6J/ahuurpTh4EIcvInQsGXmfs8u1raE=", -1619621931), this.ladderX + 0.5, this.bedZ + 0.5)
               );
               var3.m_40441167(20.0F);
            }

            if (var2 == 760) {
               StringBuilder var46 = new StringBuilder();

               for (int var67 = 4; var67 <= 34; var67++) {
                  for (int var83 = -1; var83 <= 1; var83++) {
                     C_81592558 var97 = var1.f_26407825.m_77852500(new C_32594356(this.ladderX + var83, var67, this.bedZ)).m_41958956();
                     if (var97 == C_53524147.f_29789050 || var97 == C_53524147.f_06064716) {
                        var46.append(var97 == C_53524147.f_29789050 ? S.d("7pZYksHm6U4iYjnQ", -1202904071) : S.d("KrwonDG6VPo=", 622683128))
                           .append('@')
                           .append(var83)
                           .append(',')
                           .append(var67)
                           .append(' ');
                     }
                  }
               }

               this.line(
                  S.d("UOdsmqlrBNjFL0JJUKAUuZsi+/vItohH4IBQYz8w14ljfFbLbaBWcVdOmzovFKsA6f7tPQCB", 1054811915)
                     + var46
                     + String.format(S.d("1eYN2wGDc/pTyJPmIzZJ1Q5GsM3OoruY9BWqOVNGifbXNw56o4qe4MnrEF+oKfz+", 623013502), var3.f_31030949, var3.m_09697920())
               );
               var4.getClutchAssist().enabledProp().set(false);
            }

            if (var2 == 762 && (var3.f_42219270 || var3.m_09697920() <= 0.0F)) {
               var3.m_74340941();
               var1.m_52715402(null);
            }

            if (var2 == 765) {
               this.ladderX += 12;
               var3.m_83442988(
                  String.format(
                     S.d("ZOsR4OsBwhwqX6nbANHGtGLV3SSZOatgooggmDEC0QUrVD6VJn7Mk+keHN2PrOQ7y8+9Ew==", -1673763735),
                     this.ladderX - 2,
                     this.bedZ - 4,
                     this.ladderX + 20,
                     this.bedZ + 4
                  )
               );
               var3.m_83442988(
                  String.format(
                     S.d("DrgnYNCw22xjLafYiX2qUjfSlLXvrZqKjVosjUC4JJ5D6gqGc7a7+SttmEGZkf8P21ltOzTyXzjmiw==", 1807589393),
                     this.ladderX - 2,
                     this.bedZ,
                     this.ladderX,
                     this.bedZ
                  )
               );
               var3.m_83442988(
                  S.d("GDOvb0D9/oSmOpidyTMkp7/3ukR+ryuQCiL8iztwUNenzZiHYC0M4JDNwGb0rEz/15lvXSyqVhd1LaiX2utX4Mah7Hxij1glXpcqRvy5X44f3iOk1eBYQQ==", -120921371)
               );
               var4.getClutchAssist().enabledProp().set(true);
            }

            if (var2 == 770) {
               var3.m_83442988(
                  String.format(
                     S.d("pzmGpFUBdHq+CMandodgkuBJqDT3pmsmlZhbWUhJgmbGQq8NEQE5UeTCp0ftLuNTTLpVxw==", -282606193), this.ladderX - 1.5, this.bedZ + 0.5
                  )
               );
               var3.m_40441167(20.0F);
            }

            if (var2 == 775) {
               C_23708450.m_57566831(var1.f_58088711.f_15607202.m_31350030(), true);
               C_23708450.m_57566831(var1.f_58088711.f_50204069.m_31350030(), true);
               var3.m_48388745(true);
            }

            if (var2 == 778) {
               C_23708450.m_57566831(var1.f_58088711.f_94470987.m_31350030(), true);
            }

            if (var2 == 780) {
            }

            if (var2 >= 776 && var2 <= 805) {
               Field var47 = Minecraft.class.getDeclaredField(S.d("sI7AeN8C18T/AkexCptlrYOkuPGaEzaFtj5Z3fFJWUq8iKJiMFif5g==", 2128942046));
               var47.setAccessible(true);
               var47.setInt(var1, 0);
               GameAccess.rightClickMouse(var1);
               boolean var68 = var47.getInt(var1) == 4;
               this.line(
                  String.format(
                     S.d(
                        "+vazAjqQKRPKIfLNEzc2kX46Nzyobtz4e6kKovaTMAkOQco1EIhlQRfLMJeCCb9RQG1PN5CjC4f/owKSzsyfNDL0rScUxjh26DVsg1FrpR/aOQWnuzZrbnLQ8+BEFdJyIZY+sI502jtzyun7xJviVDc2r4XoiRqMQq7A5RWyB23dvQ==",
                        -579452447
                     ),
                     var2,
                     var68 ? S.d("pGQp3ElUZGBdDjkwcHXcdjFgp3QXf3GI", -1851514215) : S.d("s/KuM8F0AQo=", -730073479),
                     c.isRotating(),
                     InputLock.locked()
                  )
               );
               RotationManager var84 = RotationManager.get();
               if (var2 > 776 && Math.abs(C_45510667.m_83449261(var84.getSentYaw() - this.lastSent)) > 30.0F) {
                  this.snaps++;
               }

               this.lastSent = var84.getSentYaw();
               this.line(
                  String.format(
                     S.d(
                        "J9LYM9Uf9sgBFt+bRyXtfkG/g+GeERN5H5DM80uANqkPFbYNQTLGKoHsKvIciqbUOqUBCJNflWhAwY5XSmj28LnhvvZKgPi/nXwPR0jnz0fDx9dYDKsGcJRIxI0KMTCgMsZZTyaxa8bsF5pZtkyvaTxA+to3Oip3cRUYzcQO9mOF+/YSW7MpWtyi/uoci7gFgLz6vKVSu2zOrlz1qPFodo5iUNZF4pa85PbeMJDUkwyHULVu+r/8FKwift1TUvThdWgSH08kvoLfIoL7fU0gQq93kj5eTToADhyZwV0k57ZvIpQ1XCNqx99y3ooseWQKF+DItoDmB2tv4iAOWPXJCHMqMvk=",
                        1051719132
                     ),
                     var2,
                     var3.f_78826675 - this.ladderX,
                     var3.f_31030949,
                     var3.f_35148123,
                     var3.f_24826402,
                     var3.f_21201587,
                     var3.f_80130373,
                     var84.getSentYaw(),
                     var3.f_92990329.f_81168741,
                     var3.f_92990329.f_54482307,
                     var3.f_92990329.f_92317429,
                     var3.m_27780286(),
                     u.serverSprinting(),
                     var3.f_47825615
                  )
               );
            }

            if (var2 == 806) {
               C_23708450.m_57566831(var1.f_58088711.f_94470987.m_31350030(), false);
               this.line(
                  S.d(
                        "xFe/AZLcqNG4QIku6g4UBFqtrv0Z3ES//rY10Yaa6HrsVGP2uZsqepMchAb3fun3HYNCh2xYqlPHRbINh+5FA36vH1zrKzNg7UGF59V8V+5KaFUNdX7E3cdTXsgW/AOo/1CZfu88z8qD/bGDGxqd6RppHUjUd1DKU1I7FRaZEbzVQT9p",
                        187266937
                     )
                     + this.snaps
                     + S.d("/VUbBglXLbHT42k9", -1430530002)
               );
               this.line(
                  S.d("ExVcj2aSgIIEWN1piHmRR7LZwJA43rsWrwl6cNKljOA66iZOfkK2aEbYbwet43zdR5uqMee1vmU=", -2047341614)
                     + u.placements()
                     + S.d("/VHTs9rGdFnHth4uVK05p6ttYF5ukUSFDFg=", 1622545773)
                     + u.serverMisses()
                     + S.d(
                        "SsVAMPmtXZo1fsbtMJc0DL+cH54PcWjnqWDuvVTsDfHlYqdXiJvVgoH8SIaQMGHVnFax6lqr97JCPh51yZ03ROK66fHIFussYOb63ZMARtFShjUTGHfNxskJlyBQIw==",
                        -23468321
                     )
               );
               StringBuilder var48 = new StringBuilder();

               for (int var69 = this.ladderX - 2; var69 <= this.ladderX + 10; var69++) {
                  for (int var85 = 30; var85 <= 40; var85++) {
                     if (var1.f_26407825.m_77852500(new C_32594356(var69, var85, this.bedZ)).m_41958956() == C_53524147.f_06064716) {
                        var48.append(var69 - this.ladderX).append(',').append(var85).append(' ');
                     }
                  }
               }

               this.line(S.d("9Lj6c7gXnRusfurCBViGj80rIyAsosd9jYlEbn6A5y9QErUTbIo9cCDUiIZrgQ==", -1940692840) + var48);
               C_23708450.m_57566831(var1.f_58088711.f_15607202.m_31350030(), false);
               C_23708450.m_57566831(var1.f_58088711.f_50204069.m_31350030(), false);
               var4.getClutchAssist().enabledProp().set(false);
            }

            if (var2 == 900) {
               var3.m_83442988(S.d("YXrbuF6F3H0kljazSkjvQnxeHeHJhA==", 2049824838));
               Recovered_2i var49 = var4.getAutoChest();
               Method var70 = null;

               for (Method var110 : var49.getClass().getDeclaredMethods()) {
                  if (var110.getName().equals(S.d("LWo6vtsCoRAh9JJA", 2087817983))) {
                     var70 = var110;
                  }
               }

               var70.setAccessible(true);
               Class var87 = var70.getParameterTypes()[1];
               C_98888256[] var99 = new C_98888256[]{
                  C_97448347.f_47519497,
                  C_97448347.f_86397207,
                  C_97448347.f_05572024,
                  C_97448347.f_97109095,
                  C_97448347.f_60116864,
                  C_97448347.f_27794265,
                  C_97448347.f_32542592,
                  C_97448347.f_83523079,
                  C_97448347.f_23360342,
                  C_98888256.m_11873116(C_53524147.f_06064716)
               };

               for (Object var118 : var87.getEnumConstants()) {
                  StringBuilder var14 = new StringBuilder(S.d("4/qMJitqet7ocfRHWHpOtHFRF7gwqg==", 1943875618) + var118 + S.d("CvI=", -1096032710));

                  for (C_98888256 var18 : var99) {
                     var14.append(' ')
                        .append(var18.m_27822537().replace(S.d("rj6uaRKRbSj2UA==", -839640885), "").replace(S.d("x7YRIHznLtjBrQ==", 1578298508), ""))
                        .append('=')
                        .append(var70.invoke(var49, new C_88708284(var18), var118));
                  }

                  this.line(var14.toString());
               }

               q var106 = var4.getPartyDodge();
               var106.mapsProp()
                  .set(
                     new String[]{
                        S.d("fKS9D9wEehc=", -810812242),
                        S.d("2/iDZUyLl8a4NrNfE+SNZvLf+v4=", -783140949),
                        S.d("5SU00FySnEpO+xdH+pWokA==", 995493400),
                        S.d("Zq/yu7enRmcIY9+wIsy6/PNjcpk=", 371205115),
                        ""
                     }
                  );
               Method var112 = var106.getClass().getDeclaredMethod(S.d("Nzl/An+OVvc=", -556584991));
               var112.setAccessible(true);
               this.line(S.d("0cefVVZyQWZ4MN3z9r/tRuDW+2IPG8yUXd+7dh+V4anTTtd2", -1335509316) + var112.invoke(var106));
               Field var117 = var106.getClass().getDeclaredField(S.d("8IQhLc2Ksu/HB8Jnz2C4AbBUBDzSk7b5gVhvsw==", 1382418775));
               var117.setAccessible(true);
               Object var119 = var117.get(var106);
               C_22967193 var120 = new C_22967193(S.d("hphXg0Es8SyAvZMYBEetlEOhNS7xxU+eENAwpfPU8HM=", 662005702), true, 54);
               var120.m_33431716(10, new C_88708284(C_97448347.f_15352400).m_12689347(S.d("UThaALMm+rsBB/NB176XUw==", -1288762147)));
               var120.m_33431716(11, new C_88708284(C_97448347.f_15352400).m_12689347(S.d("a4ULyiJhMJbsDK+9Y5ruEURWxtoSMVtN", 385074105)));
               var120.m_33431716(12, new C_88708284(C_97448347.f_15352400).m_12689347(S.d("bUTjmHzdtHUOJClWGnhRJ419", 725256216)));
               var120.m_33431716(50, new C_88708284(C_97448347.f_33874951).m_12689347(S.d("SZPXIu/1vFG33ShWkrG9fOut2IvWyA==", 202711516)));
               C_04419417 var121 = new C_04419417(var3.f_29439708, var120, var3);
               Method var122 = var119.getClass().getDeclaredMethod(S.d("cCH3W0R2bTiNu3aqlzhyoqpYCuTcVQ==", -1882036833), C_04419417.class, List.class);
               var122.setAccessible(true);
               List var123 = (List)var112.invoke(var106);
               this.line(
                  S.d("50KrUwvTHX2dQx6b73EPQDBSuqpFFXUae/R/xyT0mr5JpxzbECo=", 241342703)
                     + var122.invoke(var119, var121, var123)
                     + S.d("uVj1H/SXWRGuoGdh", -2125005943)
                     + var122.invoke(var119, var121, var123)
                     + S.d("XwCX7nwoSbYSR8SL", -944795449)
                     + var122.invoke(var119, var121, var123)
                     + S.d("Erj70EmUnmNVI/uN7FMhKS6FsOnl1xPrBZ9ZrnAeF8KODgInBupZNc9L2HhzH+6SNezsZQ==", -2054609072)
               );
               this.line(
                  S.d("a5YN6apw5dt4BzL6X4ad5fYI3g44XehvktKqsCinpiOYVcPZKdjidfQzWCr5DK7Spd8xn71bjh0=", 294308462)
                     + var122.invoke(var119, var121, Arrays.asList(S.d("2vNMa6v4Q2Y=", -1372403996)))
               );
               Method var124 = var119.getClass().getDeclaredMethod(S.d("RpDgyusld40y+NV1FTRjzxRm", 44584721), C_04419417.class, String.class);
               var124.setAccessible(true);
               this.line(
                  S.d("X+QuPR6TrC0vsil9DuQVGZKUmDHCZOTiSFQs3EqvUFfCblhiBwjXOuhbWJTRSC96OW1TDA==", 1946605531)
                     + var124.invoke(null, var121, S.d("Gx6+BHH/MpPih6W55ZL0+CV3", 1858440720))
               );
               var106.mapsProp().set(new String[0]);
               Recovered_3j var19 = var4.getTimerWaterBeacon();
               Method var20 = var19.getClass().getDeclaredMethod(S.d("CbctK7lCxks=", 498237736));
               var20.setAccessible(true);
               Method var21 = var19.getClass().getDeclaredMethod(S.d("TXWOKDnMJchDrQG1qDdKdoJ/BZo=", -1545442076), C_40996800.class);
               var21.setAccessible(true);
               boolean var22 = (Boolean)var21.invoke(null, var3);
               var3.f_77844715.f_77637162 = true;
               boolean var23 = (Boolean)var21.invoke(null, var3);
               var3.f_77844715.f_77637162 = false;
               this.line(
                  S.d("Disf075veboMmJD9srfszdRcGqXqOKd6DQhhNPN+PYbFGa2Z", -1073293121)
                     + var20.invoke(var19)
                     + S.d("JdXXfptrw9cWgzVDHu/BK3AIIH8u9025hf2pdiWEymbPOiskhbSZ0HufVnA=", 1126412217)
                     + var4.getTimerWaterBeacon().maxYProp().getInt()
                     + S.d("ekYQqsXsnH3Uucs/ltPSj1gDggvqAyJjahxJgtD8", 1669309963)
                     + var1.f_26407825.m_98920689()
                     + S.d("Q2PBDt0KqHiXzLPhiTrE+kM2GSnZ5448EhRkoh7J+K4APQVXPiaHWlqA", 1761738736)
                     + var22
                     + S.d("3f4+iuFTsYC+ZY1zm2MNpnIE", 1823310629)
                     + var23
               );
               var4.getNickHider().originalSkinProp().set(true);
               var4.getNickHider().enabledProp().set(true);
               this.testInfo = new C_97147141(new GameProfile(UUID.randomUUID(), S.d("FzAYI/JI696StUt5cFStuA==", -1032815137)));
               this.otherInfo = new C_97147141(new GameProfile(UUID.randomUUID(), S.d("ojF6rPHZMbW41HVt", 108388910)));
               this.chatBefore = chat(var1).size();
               var4.getProfiles().create(S.d("kjSV/uK3mNMsCdUWJ0O2fQ==", 240930192));
               ClickGui.rebuildForTest();
               StringBuilder var24 = new StringBuilder();

               for (Tab var26 : ClickGui.allTabs()) {
                  if (S.d("uql0WWui/+HJlySA", -204050123).equals(var26.title)) {
                     for (Tab.Module var28 : var26.modules) {
                        var24.append(var28.name);
                        if (var28.config) {
                           var24.append(S.d("StFPnzOiOhWhIUDsJaiPDA==", 400063052));

                           for (Tab.Section var30 : var28.sections) {
                              var24.append(' ').append(var30.title).append('(').append(var30.settings.size()).append(')');
                           }

                           var24.append(']');
                        }

                        var24.append(S.d("Nl6xAA==", -686002542));
                     }
                  }
               }

               this.line(S.d("7017GSkQIn+cvUrAjmnW8A4xEaU43pCV", 264106799) + var24);
               ModernGui.showPage(S.d("um2Z7qasTcBiYtFE", 1458407588), S.d("aSmD9GpvVsqL9EvlK6s=", -1438395614));
               var1.m_52715402(new ModernGui());
            }

            if (var2 >= 901 && var2 <= 960 && var2 % 5 == 1) {
               this.line(
                  String.format(
                     S.d("aprSf4ApJYVXutGVkJcREN6AQIN2T7YQxkJpNm6dhUQD6vbBKCnt44ddJAsLJGkwqPwsMw7Q62pv7uB3M0f5V9g5a/EFWG/wpJn5EnW5jvmW23jq5h0ksuuQ", 1519726410),
                     var2,
                     this.testInfo.m_29959732(),
                     this.testInfo.m_09190573(),
                     this.otherInfo.m_29959732(),
                     var3.m_68930603()
                  )
               );
            }

            if (var2 == 912) {
               C_51413985.m_82944719(
                  var1.f_25803373,
                  S.d("yht+QL/+mszk02RZV/FTO48flhjj9uyR1gJ1xt+vsfbXG8cRuSrpfR+2z1aqiQ==", 1807790312),
                  var1.f_31800787,
                  var1.f_74192110,
                  var1.m_17688331()
               );
               var1.m_52715402(null);
               var4.getProfiles().delete(S.d("KVJxieODT2Me+b8FYnG5Sg==", 1706400401));
               this.blockX = (int)Math.floor(var3.f_78826675) + 30;
               var3.m_83442988(
                  String.format(
                     S.d("x1xsXsxX1JFJAVzK4LgtHdyWb7RcOdUaiTPiB7a+Td4TWKLpeTerniQ0jl/zx7wH2ts=", -504305632),
                     this.blockX - 3,
                     this.bedZ - 3,
                     this.blockX + 3,
                     this.bedZ + 3
                  )
               );
               var3.m_83442988(
                  S.d("Q+ILjI82vHZwKTckz9CIcpluvCA+5KuVXEzttrb3CVFNubbn+lz4VM5uNoXgC+LEd/gkrnJZgXnemxcpdk0wwtCSyD9OhGBOi2Tc4ulOV1zSu33IDdW5sA==", -1814918798)
               );
            }

            if (var2 == 915) {
               var3.m_83442988(
                  String.format(S.d("mtco9CGs1aHmICo5mwxcVnM9/YeIh0eaJNambgNI1WqANhOvXP/JvmpHst42pQ==", -2099201428), this.blockX + 0.8, this.bedZ + 0.3)
               );
            }

            if (var2 == 920) {
               var4.getBlockIn().enabledProp().set(true);
            }

            if (var2 >= 920 && var2 <= 950) {
               Method var50 = var4.getBlockIn().getClass().getDeclaredMethod(S.d("7GpJblgSEfS6wlNNF4DOsA==", 725134481), Minecraft.class);
               var50.setAccessible(true);
               int[] var71 = (int[])var50.invoke(var4.getBlockIn(), var1);
               if (var2 % 2 == 0) {
                  this.line(
                     String.format(
                        S.d("2rR1FUlzuStMaC61TD9RoQJQ0cGF/0A8jKi8WIBoW0CIEU/bFgeezt1xwz+Du7WFdZapMJn+PfrY057dp40=", 584802339),
                        var2,
                        var4.getBlockIn().enabledProp().getBoolean(),
                        var71 == null ? S.d("Ni0=", -1937759137) : var71[0] + S.d("XYU=", -1273253336) + var71[1]
                     )
                  );
               }

               if (var71 != null && var71[0] >= 3 && !this.blockInShot) {
                  this.blockInShot = true;
                  C_51413985.m_82944719(
                     var1.f_25803373,
                     S.d("f2C28jWjlqHZM7uPK+e9YUIyRB7HdoQ8AxXRH5l2+/PKDkZqwSdve4272maMag==", 810237704),
                     var1.f_31800787,
                     var1.f_74192110,
                     var1.m_17688331()
                  );
               }
            }

            if (var2 == 951) {
               var4.getBlockIn().enabledProp().set(false);
               this.line(
                  S.d("AtZxYoyBPcaeVQGy+XfCKrlNNn4Q80m69yi3qdPK8RaLL/5lgFTurdZWNCTJSm5Zrdk7ia21VVhgHS1Bo95gJg==", -1119841554)
                     + blockCount(var1, this.blockX, this.bedZ)
               );
            }

            if (var2 == 960) {
               this.line(S.d("5+P/lmmgD0YftjfJdzp5anEhxp9PWYs5mQ9K4DZgH2PLlg==", 756681239) + newChat(var1, this.chatBefore));
               var4.getNickHider().enabledProp().set(false);
               var4.getNickHider().originalSkinProp().set(false);
            }

            if (var2 == 970) {
               var3.m_83442988(S.d("BXmgV+5Kv++EakafW87H2RwGj6jusw==", -1461603673));
               var3.m_83442988(S.d("EX2QPM3svCkAX6NA6R1vgM5oou8M+I/DOsQ=", -1077074758));
               this.nukeX = (int)Math.floor(var3.f_78826675) + 20;
               this.nukeZ = (int)Math.floor(var3.f_97691941);
               var3.m_83442988(
                  String.format(
                     S.d("QlqRV9xAf8Gim7QZ7ujNZ40WAD+38X+2WFSN71AYZph8DPlg6VIFkxrSIxiXA+5g4xo=", 1398426413),
                     this.nukeX - 6,
                     this.nukeZ - 6,
                     this.nukeX + 50,
                     this.nukeZ + 6
                  )
               );
               var3.m_83442988(
                  String.format(
                     S.d("Opbj+UlrLzuMp/ofEZyNQ+E3v4LisIbXonx9HFzGVChLHYK4orq4TVJSI/X4U+hMoQakG3fQ", -1418667261),
                     this.nukeX - 6,
                     this.nukeZ - 6,
                     this.nukeX + 50,
                     this.nukeZ + 6
                  )
               );
               var3.m_83442988(String.format(S.d("IUW5BKXF60TP+fPIpuh36hpD4FJsllh3DNiQvwYfpz5JPuSC5KGwRkGZxZF8ww==", -339539404), this.nukeX, this.nukeZ));
               var3.m_83442988(
                  S.d(
                     "+TNReHpYTpQCghEuPDC4GVVrVPPiZPEIu7ZN0LOxWvng6SQxUrztqzoPohwQwuT5+gFI+xW2QaZILyT+oxlCarcYALK8NmRqtkwJPJQG9TM9VQGSYGQ/vyxAqtPBa4368cTo0kt6Q7DqgE7K",
                     1483194273
                  )
               );
               z var51 = var4.getBedNuker();
               var51.surroundingsProp().set(false);
               var51.whitelistProp().set(false);
               var51.toolCheckProp().set(false);
               var51.rangeProp().set(4.5);
               var51.modeProp().set(S.d("cBWQpVQ4jaVo/g7pgySX/p7d", 494216374));
               var51.showProgressProp().set(true);
               var51.enabledProp().set(false);
               this.nukeAway = false;
               this.nukeBrokeAway = false;
            }

            if (var2 == 973) {
               var3.m_83442988(
                  String.format(S.d("P1SOLxKLBehho4lg2To9g9Xg9WGYhkLlHSh0u3X4kRcohoDD5+MTDsHOBijvsA==", 2140211426), this.nukeX + 0.5, this.nukeZ - 2.5)
               );
               var3.m_40441167(20.0F);
            }

            if (var2 == 976) {
               var3.f_29439708.f_13682807 = 0;
               var4.getBedNuker().enabledProp().set(true);
            }

            if (var2 >= 977 && var2 <= 1010) {
               String var52 = z.bluetoothState();
               boolean var72 = var1.f_26407825.m_64558657(new C_32594356(this.nukeX, 4, this.nukeZ));
               double var88 = Math.sqrt(var3.m_84092620(this.nukeX + 0.5, 4.3, this.nukeZ + 0.5));
               if (var52.startsWith(S.d("rJwCUwK6n8rng+QO", -557085501)) && !this.nukeAway) {
                  this.nukeAway = true;
                  var3.m_83442988(
                     String.format(S.d("p+YufBJIEcx/PNMJOEv1fY1crYdg/+jjX0jbT4cP8ZCKBbkwFOuuXYRMQltIRg==", -751651072), this.nukeX + 40.5, this.nukeZ + 0.5)
                  );
                  this.line(
                     S.d(
                        "AMNupeN5tIk/qrZrC9ltziN+KBxzRA3GukmC6nI2CKC9Qb901nCsTgpUOqlUskyNvLL76RJB5M5FrhAAyeb/9oySEvvuWqnYIXohC5nBf3KcMhPxxiKCL2UjF0MAU97lYqkBZwlGy+FipWMo",
                        -1944581358
                     )
                  );
               }

               if (this.nukeAway && var72 && !this.nukeBrokeAway) {
                  this.nukeBrokeAway = true;
                  this.line(
                     String.format(
                        S.d(
                           "lt2hniPcTApNp20veQomDFicKpxlD2a2d5ZsTwpbhLV823wm2In4NFSuWam8egfnBciolwqjGvWmc8cbF55O865yBaCdN9RHFO/3TzlSONHy4O/Y1sOupWkwRCorMpPCbYKaWuzVx7NfnOzK5KwHR8100Yb0nEybN6ebpgcY",
                           65948929
                        ),
                        var2,
                        var88
                     )
                  );
               }

               if (var2 % 2 == 1 || this.nukeBrokeAway) {
                  this.line(
                     String.format(
                        S.d("o4u7oe2b5utliBa7Wm8dzmoI0c8O251Bnx1o0LKRLgQDCCMvERxA2Iv+0N9CnvdBsg7qr+rvSKnTJjEHCB44+UgKRptEOJzm", 170303504),
                        var2,
                        var88,
                        var72,
                        var52
                     )
                  );
               }
            }

            if (var2 == 1011) {
               this.line(
                  S.d("Sdl6ED6qYootMpphST+nqhBQ5h/UCqsJIBU1f/C7Ywy3NQ==", -1415218504)
                     + var1.f_26407825.m_64558657(new C_32594356(this.nukeX, 4, this.nukeZ))
                     + S.d("dTiJDRCqiLnAALxgDac9JUAnacNssXQHV12sPIorWOE=", -817456068)
                     + this.nukeBrokeAway
                     + S.d("QsmNV6mG", -1240216152)
                     + z.bluetoothState()
               );
            }

            if (var2 == 1015) {
               var3.m_83442988(String.format(S.d("xKM1Zq35tRfRw1n9LGoTGi5egSJqV9xbn7peOZ6eu3GlBHKDfIfp1h8KDWypdw==", 129328648), this.nukeX, this.nukeZ));
               var3.m_83442988(
                  String.format(S.d("XIMZrBZ2tTDUUZGTrJuckGcY3cEvGl2LfOKssJh6PwWD3vZuOBMWLwxJhOaA4A==", 80553945), this.nukeX + 40.5, this.nukeZ + 0.5)
               );
               var3.m_40441167(20.0F);
            }

            if (var2 >= 1020 && var2 <= 1035 && var2 % 3 == 0) {
               this.line(
                  String.format(
                     S.d("1ZR2FEryp8d3ZbDks/SrvbpLWmFP6c/LoR+hGNxGIlMqkw+EKpDlNvQamTuq9EWryjtnj/nnn1Q3S5WlepKDNZuBSV4ZbFalZNnzQk7VYH5fdA==", -1975487576),
                     var2,
                     var1.f_26407825.m_64558657(new C_32594356(this.nukeX, 4, this.nukeZ)),
                     z.bluetoothState()
                  )
               );
            }

            if (var2 == 1036) {
               this.line(
                  S.d(
                        "K8RDPmGWF17Qph5cTU4QNeqkYVe81BA7dDDQMj6ZNsUjzrGxheEs0LMKbLAtPLAQmzbSu8sOnXTapFNCy9nBZ6xNU51qkkx5mu35r75b2H2TmhYglRx3dJbGjDZZoYRnmpDoEOylZZEckes5h5Ie2yom",
                        1009559255
                     )
                     + !var1.f_26407825.m_64558657(new C_32594356(this.nukeX, 4, this.nukeZ))
               );
            }

            if (var2 == 1040) {
               var3.m_83442988(
                  String.format(S.d("7mTjYbbsx8KLAr3YP0gf3u/gBiXzk271PQhzOPouM06qdt/DGbiyJiOUa4uaSw==", -1494046360), this.nukeX + 0.5, this.nukeZ - 2.5)
               );
               var3.m_40441167(20.0F);
               this.nukeAway = false;
            }

            if (var2 >= 1044 && var2 <= 1060) {
               String var53 = z.bluetoothState();
               if (var53.startsWith(S.d("j2f1FN6VSqmJDz+m", 388211323)) && !this.nukeAway) {
                  this.nukeAway = true;
                  var3.m_83442988(String.format(S.d("lmIaPdTtEXLpRKzFPfw1Nyi0MIGkPPVd6at+kET7fHETeqJ9ZYfVfs/L", -2135187066), this.nukeX, this.nukeZ));
                  this.line(
                     S.d(
                        "QTqgbZ5RJ1Nhn51hz8cECQEDyQRx6xVj0HCt3y+/nSicRipZ0d2+dDUMsaas8SpcMCPN7Pmc8dDRpeomrt3kgvYpTSJVVlh4dTvACnbdbQ1iEWfy7IPt071cCKlqL9pWL5yF5URYNj94Z9mD",
                        -1732261326
                     )
                  );
               }

               if (var2 % 2 == 0) {
                  this.line(S.d("2akB2v1M+4GKyZEqoXo47g0p", -870944604) + var2 + S.d("wxK4pGU5", 1256061135) + var53);
               }
            }

            if (var2 == 1061) {
               this.line(S.d("cO4vbqwDR8IFZazjoaVdEQt3whAlDNt/QrBYWbi5JoKwoMxMu8eVMo3/7e+nACujrraijiVUNydbBXnnlb4S2+7Z7eQ=", -440872377) + z.bluetoothState());
               var4.getBedNuker().enabledProp().set(false);
               var4.getBedNuker().modeProp().set(S.d("bDGFA2ReKh8Cmw==", 1010133561));
               C_51413985.m_82944719(
                  var1.f_25803373,
                  S.d("5PuKNMV31gzpam5YogCPN65bnOCH8nHA+OVOlk05LBlYkOPK6CJacg==", -1339729143),
                  var1.f_31800787,
                  var1.f_74192110,
                  var1.m_17688331()
               );
            }

            return var2 >= 1063;
         }
      } catch (Throwable var31) {
         this.line(S.d("ao8/dMljdo/nZ/zA25CMPUMZCsYI3g==", 1632985968) + var2 + S.d("9dtO8g==", 2029251168) + var31);

         for (StackTraceElement var9 : var31.getStackTrace()) {
            this.line(S.d("dCaqwnq36II=", 1248552123) + var9);
         }

         return true;
      }
   }

   void write(Minecraft var1) {
      try {
         Files.write(
            new File(var1.f_25803373, S.d("qEilK9oOKa1bfS80EVm2QWDE", -1816777691)).toPath(), this.log.toString().getBytes(S.d("aYAvMYuA/B2fQA==", 1183807230))
         );
      } catch (IOException var3) {
      }
   }

   private static List<C_46155730> chat(Minecraft var0) {
      try {
         Field var1 = C_51094326.class.getDeclaredField(S.d("RRyaaT2kMzg76O2bckeKmpC5", 651958861));
         var1.setAccessible(true);
         return (List<C_46155730>)var1.get(var0.f_28235293.m_20387035());
      } catch (Exception var2) {
         return Collections.emptyList();
      }
   }

   private static String newChat(Minecraft var0, int var1) {
      List var2 = chat(var0);
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < var2.size() - var1; var4++) {
         var3.append(S.d("X1PbzRT+", -2063507316)).append(((C_46155730)var2.get(var4)).m_15183391().m_30058393());
      }

      return var3.length() == 0 ? S.d("+4djQqJmXd9fyVO2vGBmju7s", 1576675686) : var3.toString();
   }
}
