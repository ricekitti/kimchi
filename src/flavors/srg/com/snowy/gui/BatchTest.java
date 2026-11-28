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
import com.snowy.z.Recovered_10;
import com.snowy.z.Recovered_1b;
import com.snowy.z.Recovered_1n;
import com.snowy.z.Recovered_2d;
import com.snowy.z.Recovered_2g;
import com.snowy.z.Recovered_2j;
import com.snowy.z.Recovered_3j;
import com.snowy.z.Recovered_3x;
import com.snowy.z.b;
import com.snowy.z.l;
import com.snowy.z.q;
import com.snowy.z.t;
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
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.ChatLine;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.S25PacketBlockBreakAnim;
import net.minecraft.network.play.server.S28PacketEffect;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ScreenShotHelper;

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
   private NetworkPlayerInfo testInfo;
   private NetworkPlayerInfo otherInfo;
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
               if (var0.field_71441_e.func_180495_p(new BlockPos(var4, var5, var6)).func_177230_c() == Blocks.field_150325_L) {
                  var3++;
               }
            }
         }
      }

      return var3;
   }

   private static String name(ItemStack var0) {
      return var0 == null ? S.d("WZU=", 1348766116) : var0.func_82833_r();
   }

   private int defenceCount(Minecraft var1) {
      int var2 = 0;

      for (int var3 = this.bedX - 4; var3 <= this.bedX + 4; var3++) {
         for (int var4 = 4; var4 <= 7; var4++) {
            for (int var5 = this.bedZ - 4; var5 <= this.bedZ + 5; var5++) {
               Block var6 = var1.field_71441_e.func_180495_p(new BlockPos(var3, var4, var5)).func_177230_c();
               if (var6 == Blocks.field_150377_bs || var6 == Blocks.field_150325_L) {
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
      int[] var2 = new int[]{t.placements(), t.sameLookAgain(), t.restored(), t.serverMisses(), t.turnedAfterPlacement()};
      this.line(
         String.format(
            S.d(
               "USAm/z/sl8oAACFm2EdkO2Ek1Y/EEzBQ53vj5NL0VmvtghlOVVLLqzv0/82RAUpNjlDN24neBAR9TNlxpvj0/kGFUigEb/EKkFYg2a5TbYMBK+sFH0MVYnDXLOGZDD9UO41zChMq9w1YngmIHyzvVuGkg+/HL52A5Ih5VlNEGiwudY3U1tCyMXIvh01W/WNKhzlg/VTxsgur/itBh8hXyeESGJOhrKbxmuilZmB4EhtoS2eQ",
               -108128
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
      EntityPlayerSP var3 = var1.field_71439_g;
      Snowy var4 = Snowy.instance;

      try {
         int var5 = Integer.getInteger(S.d("QKP4e4Klt1iHyYAzi1EHs++8i7hbbG8zgv7QPHX2", -472321944), 0);
         if (var5 > 0 && var2 > 1 && var2 < var5) {
            if (var2 == var5 - 1) {
               var3.func_71165_d(S.d("3aL+Ym47G4l7offEpW08q34hzrq18Q==", -620508306));
               this.ladderX = (int)Math.floor(var3.field_70165_t) + 10;
               this.bedZ = (int)Math.floor(var3.field_70161_v);
            }

            return false;
         } else {
            if (var2 == 1) {
               var1.field_71474_y.field_82881_y = false;
               var3.func_71165_d(S.d("Ld/5D4zFCB50Z8JZaHvxidswG6SjdD7l/t4=", -2146095514));
               var3.func_71165_d(S.d("geZMXex4s3yyPMcMnhu62ZKeJYWOSGlQY9iCYJcLh2P6wsKLbc43GcUnfL9m3txnjgLkbYh/7b9NOTykLOk=", -351896479));
               var3.func_71165_d(S.d("p+XwWG7pw5avQttyiGb224oDRzVPcViksZx6Bw==", -1361008579));
               var3.func_71165_d(S.d("G64Gm1CfkyhGx9Fq/Z6QCDlXU1r+1Q==", 926152102));
               var3.func_71165_d(String.format(S.d("w2zMmoOXYU0S7AD/nUtRMUvUotaBoN05oYfZ2Q==", -43002219), (int)var3.field_70165_t, (int)var3.field_70161_v));
            }

            if (var2 == 10) {
               var4.getStasis().modeProp().set(S.d("w1F/c1zsA5SC0Q==", 1406434972));
               var4.getStasis().pulseProp().set(20);
               var4.getStasis().enabledProp().set(true);
               KeyBinding.func_74510_a(var1.field_71474_y.field_74351_w.func_151463_i(), true);
               this.stasisX = var3.field_70165_t;
            }

            if (var2 == 25) {
               ScreenShotHelper.func_148259_a(
                  var1.field_71412_D,
                  S.d("RcwHxgJlBnN/g6rsQMeSwlYXSUO1a8ZOK/6e270M8X4SZI/8+JE1fEgv", -1039781447),
                  var1.field_71443_c,
                  var1.field_71440_d,
                  var1.func_147110_a()
               );
            }

            if (var2 >= 10 && var2 <= 40 && var2 % 3 == 1) {
               this.line(
                  String.format(
                     S.d("6SeC/9njCkG+59M8ICw3pXSriw9R6TN+cGmF+tV13mX26ha0aLpErN1hU0zmKWSHM2jwpfEjf3NxZg==", 1243725780),
                     var2 - 10,
                     var3.field_70165_t - this.stasisX,
                     Recovered_2g.isFrozen()
                  )
               );
            }

            if (var2 == 41) {
               KeyBinding.func_74510_a(var1.field_71474_y.field_74351_w.func_151463_i(), false);
               var4.getStasis().enabledProp().set(false);
               var4.getStasis().modeProp().set(S.d("U7kGu5tgT4L5sSO39E75jZqtmsq40yjr", 1164961964));
            }

            if (var2 == 45) {
               Profiles var32 = var4.getProfiles();
               int var54 = var4.getClutchAssist().minimumFallProp().getInt();
               this.line(
                  S.d("BqyzkjIfMW6rifQqpBLFhJFIfJ87lmQB6EU=", 1700380317)
                     + var32.create(S.d("EVQKdtmveKHjmtkix4rQuXP2", -1353660709))
                     + S.d("98Xg2IauvombPG5r", 384260371)
                     + var32.list()
               );
               var4.getClutchAssist().minimumFallProp().set(7);
               this.line(
                  S.d("A/CNecKMl7i+gjnbnELEHGwVxcWXYB1T4Kw=", -535460895)
                     + var32.load(S.d("3PtJAFx/1OqWXBGHQL60u8fm", -2109604339))
                     + S.d("wspd7yRo3YS1BSsE0zY=", 839314166)
                     + var54
                     + S.d("xP6X/2Hw+qN5xIG7mK5DQr3R", 791363941)
                     + var4.getClutchAssist().minimumFallProp().getInt()
               );
               this.line(
                  S.d("xkB8aKi7dqC1reCcvkjjTFIk5CWnW8RDa5+mGeDu", -1341430797)
                     + var32.delete(S.d("D3Dz93gjRj0r4AadhwTzYx/x", 703034467))
                     + S.d("b7Ye5cKoYqrmBpu8", -1910604256)
                     + var32.list()
               );
            }

            if (var2 == 50) {
               var4.getNickHider().nameProp().set(S.d("Nw3otvfmgG22fjZ134bnBw==", -1619762348));
               var4.getNickHider().enabledProp().set(true);
               var4.getNickHider().shownLevelProp().set(250);
               var4.getNickHider().shownFillProp().set(40);
               var3.func_71165_d(S.d("xWUf7X2dkFz8zrDg9t8od2paFAGNNQ==", 232832294));
               var3.func_71165_d(S.d("jpTTRjMEj7MPhMh2b7P9Iqhq/Ik=", -682552166));
               Scoreboard var33 = var1.field_71441_e.func_96441_U();
               ScoreObjective var55 = var33.func_96535_a(S.d("r5x3U+VLQLMRn3DW", 1326457552), IScoreObjectiveCriteria.field_96641_b);
               var55.func_96681_a(S.d("Mxueh6CDWPFgCu7IfknIEHPyllMmzaMx", 128823993));
               var33.func_96529_a(S.d("UfYZfz3WzWYmlc7j6ocqZu0shFeSvW27rR88amFYRZkhRL02lDct0Q==", -1137290101), var55).func_96647_c(3);
               var33.func_96529_a(S.d("foMs/RIqKBDdGRn1wenvWQ==", -756876764), var55).func_96647_c(2);
               var33.func_96530_a(1, var55);
            }

            if (var2 == 53) {
               String var34 = var3.func_70005_c_();

               for (String var10 : new String[]{
                  var34 + S.d("buW/F0Jqqzw=", 449370562),
                  S.d("N12xU9Rbn5TW5P17Y+7qtHUAyE7c0Q==", -331062053) + var34 + S.d("B/WO4PWc/UrnCDIV", -1569826683),
                  S.d("/1iQ3EPKieW4pDMRR1sAsYYgeZaLrK8H7gDOjaRvG3PT5hGg1ys=", -1116458723),
                  S.d("tZ3rr2Ye3fowfvpjDYw5SrwsI294AITj7EgBBhfQ5wkOZU2wBNckqg==", 599717918),
                  S.d("/sq9HVnguvUSeg==", 1063851451),
                  S.d("7Yp3/G+pDZ0ehmcsUVw=", 107134343),
                  S.d("4lJvF6tNorGXDQDqti7pmIvQcZNBYTlTXhA=", 1996246468),
                  S.d("irD7lTE4Wpii5EmWkhxlIQBJpGxfgwYg4/zfkGTzp0A=", -1914840104),
                  var34 + S.d("oig=", 565014189)
               }) {
                  this.line(
                     S.d("KdR2GHyM4x9cNyIHAII=", 463348514)
                        + var10
                        + S.d("3KIraWOOQznK5VxQ", -817985754)
                        + Recovered_1n.transform(var10)
                        + S.d("p80=", 390988377)
                  );
               }

               var3.func_145747_a(
                  new ChatComponentText(
                     S.d("ylKPCkMY2yhzlAR2kMJ/7ll4M1uukg==", -1698880982) + var34 + S.d("Jwi4DoYgUWXrH7Sa82n2BMunlvM3zNO7u6exalvRsTDfTHLyaLg=", -607156930)
                  )
               );
               Field var57 = Recovered_1n.class.getDeclaredField(S.d("zuUYJRhR6NB6TcLcpwogZA==", 50284827));
               var57.setAccessible(true);
               Object var74 = var57.get(var4.getNickHider());
               var57.set(var4.getNickHider(), S.d("m1c77LeOHn5NWISbG+FKFt6x", -1370135201));
               this.line(
                  S.d(
                        "+oekdo/x1HuqL2/wUdz5hDOJHhcRHeCU2eRcWgWIVjJb7Pe+rFx9N66I8HhZo4SfvbAtYyejBVa9bIA3Ukls1aMijX8sShC9dPVseXuin4kJaCGhUYtmDXYp7fN45cEOJ92oDDrijJui6w==",
                        1468682468
                     )
                     + Recovered_1n.transform(S.d("iIAK9WxivlO8ZdERa2TCu2mRefl8BJQXs2OaMU6mmnBuOpS1NLZPNjyUVLE56O6pVmrj7ah9kDI=", 1760640423))
                     + S.d("kFw=", 1873572214)
               );
               var57.set(var4.getNickHider(), var74);
               this.line(
                  S.d("LtWtaAA26f0ofbZAMGjU8euI", -1696185823) + var3.field_71068_ca + S.d("XJoZkpvpeLyRV80WUrgDJudm", 1882369051) + Recovered_1n.hidesLevel()
               );
            }

            if (var2 == 56) {
               ScreenShotHelper.func_148259_a(
                  var1.field_71412_D,
                  S.d("GEA3uj6AT6dqMX/XXUoVwUrYnNZgLJJq2Rj7Ntr3nOz1cRuXISDs5Q==", -1440736821),
                  var1.field_71443_c,
                  var1.field_71440_d,
                  var1.func_147110_a()
               );
               var4.getNickHider().enabledProp().set(false);
               var1.field_71441_e.func_96441_U().func_96530_a(1, null);
               this.line(
                  S.d("P1Z5ZYBmTdJAP9YWqbAhN1zWX3cAXAImb13L9PIQphnuYBLMoVvYdL/tEWJkXAr1", -1590711177)
                     + var3.field_71068_ca
                     + S.d("C4wztcvNggbnQil3qvH/xpL8AWXWhbSEm5M=", 858828470)
               );
            }

            if (var2 == 60) {
               Scoreboard var35 = var1.field_71441_e.func_96441_U();
               ScoreObjective var58 = var35.func_96518_b(S.d("aAlT7FTurriATy++", -2040272593));
               if (var58 == null) {
                  var58 = var35.func_96535_a(S.d("qolChZuvPyAnD/YJ", 1621592257), IScoreObjectiveCriteria.field_96641_b);
               }

               var58.func_96681_a(S.d("UuFtmVdNUYWWoMqODBY=", 489006212));
               var35.func_96529_a(S.d("elzGMpOPtMRRdtVyrHFrqHCvj3PudVL9/ziSkv9s", 149791158), var58).func_96647_c(1);
               var35.func_96530_a(1, var58);
               var4.getAutoLeave().enabledProp().set(true);
               this.chatBefore = chat(var1).size();
               var3.func_70606_j(4.0F);
            }

            if (var2 == 63) {
               this.line(S.d("8gIIvrf5iEsRCX7rX3dB6cL4Ijy/Xsum", -1168418187) + newChat(var1, this.chatBefore));
               var4.getAutoLeave().enabledProp().set(false);
               var1.field_71441_e.func_96441_U().func_96530_a(1, null);
               var3.func_70606_j(20.0F);
            }

            if (var2 == 65) {
               EntityOtherPlayerMP var36 = new EntityOtherPlayerMP(var1.field_71441_e, new GameProfile(UUID.randomUUID(), S.d("IIEQ8e6ihtXg6A==", -678156915)));
               var36.func_70107_b(var3.field_70165_t + 2.0, var3.field_70163_u, var3.field_70161_v);
               var1.field_71441_e.func_73027_a(-4242, var36);
               int var59 = Block.func_176210_f(Blocks.field_150348_b.func_176223_P());

               for (int var75 = 0; var75 < 4; var75++) {
                  BlockPos var90 = new BlockPos(var3.field_70165_t + 2.0, 3.0, var3.field_70161_v + var75);
                  this.breaks.onPacket(new S25PacketBlockBreakAnim(-4242, var90, 0));
                  this.breaks.onPacket(new S28PacketEffect(2001, var90, var59, false));
               }

               this.breaks
                  .process(
                     var1,
                     true,
                     true,
                     new Recovered_2d.Flagger() {
                        @Override
                        public void flag(EntityPlayer var1, String var2x, int var3x) {
                           BatchTest.this.flags++;
                           BatchTest.this.line(
                              S.d("xsJ2ve1yjDyenOLgMPKGW4Yspdq6I5tFLS2osvJeRBU=", -127954700)
                                 + var1.func_70005_c_()
                                 + S.d("vJ8=", 1395200201)
                                 + var2x
                                 + S.d("eFv8iR8eTH4WWMOGBjId+ctQ", -1257516617)
                                 + var3x
                                 + S.d("9HE=", -1146318618)
                           );
                        }
                     }
                  );
               this.line(S.d("S35+VKjtTmA8moX2tR8MPORh+VdyrmoLWu7L06EbzmFjIQ==", 992737560) + this.flags);
               var1.field_71441_e.func_73028_b(-4242);
            }

            if (var2 == 150) {
               this.chatBefore = chat(var1).size();
               var4.getStatusTracker().enabledProp().set(true);
            }

            if (var2 == 155) {
               this.line(S.d("AsD3Vgq2x2WKHc1Em6VjpaoPm71CdG7s5xBakvSRQVc=", 1331712033) + newChat(var1, this.chatBefore));
               StatusTracker var37 = var4.getStatusTracker();
               var37.targetsProp()
                  .set(new String[]{S.d("yUudU1H7LDIRAzaN", -1710898867), S.d("j+rBY6SybhPBuiU9", 1299063202), S.d("f/yY+wA/Dpg=", 1319317755)});
               Class var60 = Class.forName(
                  S.d(
                     "8OI7S1sNavHgN5sS9SQLNduj2xSdKon3rpKju1sDSlDu0U5e5HQOWiyAyPFT0jgrc7Hc/iLdEfj3OzAreYxPE5LxqRsLHr33akwQ9ol0CIMFm7DTizMmfS2cptZPQGKarAkIayJ6gd1mLP3AGK7zvqeVo20J5w==",
                     1114965375
                  )
               );
               Constructor var76 = var60.getDeclaredConstructor(boolean.class, String.class, String.class, String.class);
               var76.setAccessible(true);
               Field var91 = var37.getClass().getDeclaredField(S.d("7euVJfAVayMOkUf/we4+7A==", 948022643));
               var91.setAccessible(true);
               Map var100 = (Map)var91.get(var37);
               var100.put(
                  S.d("i4B9FTxCOWnCAmkN", -774810713),
                  var76.newInstance(
                     true,
                     S.d("7TrNXEzbq8Hzap0DtPU=", 845224883),
                     S.d("2/ltqFRkst/Lqbk+RXGKsWfxkJnn2NnJDadb9mymGc6OZg==", 1412618825),
                     S.d("3j1T8w2X7VexwSVxh1sIUfXMAjc=", -1919418986)
                  )
               );
               var100.put(
                  S.d("poIzuNcJWXJLNliU", 263253630),
                  var76.newInstance(true, S.d("sowPiGGXqSrKq9XgtSE=", 1839420986), S.d("ig82YROX2xBjXQ==", 958917767), null)
               );
               var100.put(S.d("9cATI5i0ows=", 1776506150), var76.newInstance(false, null, null, null));
               Field var11 = var37.getClass().getDeclaredField(S.d("X1CtQL1a", 762389633));
               var11.setAccessible(true);
               var11.set(
                  var37,
                  var76.newInstance(
                     true,
                     S.d("JRUAcYGjVBP7QDCadr0=", 576251632),
                     S.d("oNpiE/4W5GTZ7NrQ+vIGBV8YY1AV69sBi45ERDyPzH4xCQ==", -590479687),
                     S.d("pvBBYJHy4rduoZ9EXGo17fdlPLg=", 513317746)
                  )
               );
               Field var12 = var37.getClass().getDeclaredField(S.d("ROoedUMRy7Qd6gOb/rMh7IZX", -572441842));
               var12.setAccessible(true);
               var12.set(var37, System.currentTimeMillis() - 7000L);
               var37.showHudProp().set(true);
               var37.hudScaleProp().set(150);
               var37.intervalProp().set(300);
            }

            if (var2 == 160) {
               ScreenShotHelper.func_148259_a(
                  var1.field_71412_D,
                  S.d("B28fEeLOMz457aGcowqRFagoFHRHR/J5fqhBAJnybCc7ZpVFNjOmWgvxEnE=", 1792353491),
                  var1.field_71443_c,
                  var1.field_71440_d,
                  var1.func_147110_a()
               );
               var4.getStatusTracker().enabledProp().set(false);
               var4.getStatusTracker().targetsProp().set(new String[0]);
               var4.getStatusTracker().hudScaleProp().set(100);
            }

            if (var2 == 165) {
               Profiles var38 = var4.getProfiles();
               this.line(
                  S.d("NHJdMxpBBP8VUpWYGCLdDdzcomNyK2Mj2OPGH+C2Ni8=", 1046454523)
                     + var38.create(S.d("KbDc7+rPIn73QKVaUvgquA==", 745527281))
                     + S.d("KzfdsYcrQi0v1ASQ", 80007749)
                     + var38.list()
               );
               this.line(
                  S.d("T+ZCgI494cPubIjg2IoHv5Ao2f7tN+UoYTinHSAoPn0=", -546480660)
                     + var38.rename(S.d("OfQ28z2ubOQJU9EVAJ5IdQ==", 57952355), S.d("BBTVXOnYvOFtMTyE5zhLoiys", 894304223))
                     + S.d("2xHYYRuuRHT5jUEU", 121857296)
                     + var38.list()
               );
               var38.setDefault(S.d("C0Yw6H48d5HLlmEqMQiURCyC", 2124804364), true);
               this.line(S.d("Uq3NTfKLh7K2kIaHi2GLficX0LOnSIhsFBlVFEhYs1J2VQ==", -1573128019) + var38.isDefault(S.d("m4usmgbwhoCXPz9VP/W/aY1j", 759531787)));
               var38.keyProp(S.d("uhY7hrQEcXFaCQtZGOy/QO8H", 1619084643)).set(66);
               var4.getClutchAssist().minimumFallProp().set(6);
               this.line(
                  S.d("2u5DZT7rm6lFCJpP+DnBD5qATAsB1BBl8d7Kr0lIKETfVRoUod+CQw==", -341127496)
                     + var38.onKey(66)
                     + S.d("/Ln6oZEU2uyq8kuWUIl3YuOQBLmQdYUPA8tlKwZ5", -1214684134)
                     + var4.getClutchAssist().minimumFallProp().getInt()
               );
               StringBuilder var61 = new StringBuilder();
               StringBuilder var77 = new StringBuilder();

               for (Tab var101 : ClickGui.allTabs()) {
                  var77.append(var101.title).append(' ');

                  for (Tab.Module var113 : var101.modules) {
                     if (var113.config || S.d("+E1IIxuwr87EHNO2/pOWo9VGfNiRdciesjNRBTeH/xg=", -1702046225).equals(var113.name)) {
                        var61.append(var101.title)
                           .append('/')
                           .append(var113.name)
                           .append(var113.getter != null && var113.getter.get() ? S.d("llYvWaa4vhrlJ88Dcr6XjQyVIWs=", 1024825540) : "")
                           .append(var113.bind != null ? S.d("1I5bfPF5RrIkJRkGMfE=", -501574303) : "")
                           .append(S.d("gfEiXw==", -404511340));
                     }
                  }
               }

               this.line(
                  S.d("M3Ti/CB2taGHFHT5", 644271872)
                     + var77
                     + S.d("vNJrfj1oUm3PizyhNOIsXEWJXDCkuNmAvWudOvdVWRcH/dd7KAjp4TqMnMdjHC9NTM+mduCRmaVcF28gRbg+hPMFUXmhopNt", 1497700621)
                     + var61
               );
               this.line(
                  S.d("O2Y51EIe9kOdr8fuVRPaLDWOml/0Oi3i2KBQkZUwXrM=", 1256897752)
                     + var38.delete(S.d("YHiOwWPWzYqzS7qmBBqYs3Ap", 1778841878))
                     + S.d("971/ilVRhkLcalXd", -202687161)
                     + var38.list()
                     + S.d("NNx5blv/PhN+j7urleQ2OAqz4aiBdRSJLQkHMrTg", -836657808)
                     + var38.isDefault(S.d("wrMDWaO/TaePBe1tbFtdFdFG", -1348565760))
               );
            }

            if (var2 == 170) {
               var3.func_71165_d(S.d("RfDSCGWAIPVw+cKcS/4/vkjRO5YrwQ==", -1773267382));
               var4.getInvManager().enabledProp().set(true);
               var4.getInvManager().allowManualProp().set(false);
               var4.getInvManager().sortHotbarProp().set(true);

               for (int var39 = 0; var39 < 9; var39++) {
                  var4.getInvManager().slotProp(var39).set(S.d("scC/rw6H+0g=", 442612273));
               }

               var4.getInvManager().slotProp(2).set(S.d("LLrf0J4Y++Z7xw==", -852840516));
               var4.getInvManager().slotProp(4).set(S.d("qL+R4ghTL2hGoRAB", -160326716));
               var3.field_71071_by.func_174888_l();
               var3.func_71165_d(S.d("RYc3+UnjuyeV6hxdysGI/89g", -359394957));
            }

            if (var2 == 175) {
               var3.func_71165_d(
                  S.d("LEDKVX/NRahTdXWir/mL4HziP3SBI/F7D6/6woyrfzGiPnYE0Hp5r1RkOnMGFJxunoClYAcglgInLcBQqP/0Cte9qakno6Y4thtCVipuF4yUk0731Y7BfQ==", 1220233378)
               );
               var3.func_71165_d(
                  S.d(
                     "sWTXE5ig1VQX7pqWHiu+e4DUNkjWEBGOXvogZ0UXpByh/KsQtCzYlBaYesPZgTINDF4l6EuyWZFZ4iOZpqBAjEyOAUHyZfWCc4JB4S05eoUM77IUL7RQ9EzPp5gb/pR+EUcbWw==",
                     -250891810
                  )
               );
            }

            if (var2 == 180) {
               var1.func_147108_a(new GuiInventory(var3));
            }

            if (var2 == 200) {
               this.line(
                  S.d("j3uT46j+6ZPQ9mvAqPiQ/WGNZurEQCTtkVi1dwAwYZvaW1JmpBzB4jLH+eCx0ZBdf4cqqCTPva3DUuhKHa4l6+SuTSW/pZwEeCyp8JcY/nsbiWHfyZY=", -1498239413)
                     + name(var3.field_71071_by.func_70301_a(2))
                     + S.d("gqkZmXfs48h2lbLfQEk=", 2000217740)
                     + name(var3.field_71071_by.func_70301_a(4))
               );
               var1.func_147108_a(null);
               var3.func_71165_d(S.d("G3XYJxHHuHcdntj10NB0mHyv", 1541663567));
            }

            if (var2 == 205) {
               var3.func_71165_d(
                  S.d("1W4P0zbtE474YAH5yPORj231Hx38YTPBqRt9CAzx83lRX6sFdTd/bWXXnqGARIELxlQR6I7Eh1Y2e088yftfrTe2652kWU3wJEp3sVhKFRxVbLr0Y6XQog==", -120039511)
               );
            }

            if (var2 == 210) {
               var1.func_147108_a(new GuiInventory(var3));
            }

            if (var2 == 230) {
               this.line(
                  S.d("NHMxtgrz78+sGXQWYlD5CIBAITd+2dhwlrG35i8QkPuePGuKBH+xhhj/m6tX6BQD4ncX0JjEOvXBpHoRLT2t+mRIz0rB5H1K5ee9+sS9n/wKWA==", 798579050)
                     + name(var3.field_71071_by.func_70301_a(2))
                     + S.d("4LvUazP/X+3F+WzVc6o=", -2127490383)
                     + name(var3.field_71071_by.func_70301_a(4))
               );
               var1.func_147108_a(null);
               var4.getInvManager().enabledProp().set(false);
            }

            if (var2 == 235 || var2 == 404 || var2 == 521 || var2 == 534 || var2 == 621 || var2 == 761) {
               this.wire(
                  var2 == 235
                     ? S.d("Bo0BFfIddynnrQ==", -2090415028)
                     : (
                        var2 == 404
                           ? S.d("e0CftGk7zpcAwSX/OcBz1MBy7OHNhZYcaqBdc9V6E0mAgTN4q4zwVA==", -1309640487)
                           : (
                              var2 == 521
                                 ? S.d("Qc/0mOV6oLL85mL4L97CQSCFRhTQHeRAtbSmxKEKeUuyyjYK", 1084632410)
                                 : (
                                    var2 == 534
                                       ? S.d("xaMDQfmxT3pXdXHOP/Q=", -399843394)
                                       : (
                                          var2 == 621
                                             ? S.d("gN8qziuJYME1WO2UKYYxlA==", 880069092)
                                             : S.d("VrQ+ZNpisjD60cHN8a6fzhfW8pcvuFmGOv3aJE0MSTqvdlSI2WdpftHdUEzgmSfATu/kxARIZarIMi3gwCBpKg==", -4161707)
                                       )
                                 )
                           )
                     )
               );
            }

            if (var2 == 235) {
               var3.func_71165_d(S.d("mgfvcL4XXxExaTMYbO4GovhkyJgTfA==", -1739409238));
               var3.func_71165_d(S.d("uxqb0sEEcR35nwHO1e1HzecD", 38422069));
               this.bedX = (int)Math.floor(var3.field_70165_t) + 40;
               this.bedZ = (int)Math.floor(var3.field_70161_v);
               var3.func_71165_d(
                  String.format(
                     S.d("8LwJSTE8SRJ05lQkxpLHGAKO88SVF8BHhajSYx4g194EI1Pw9+8Ls17siLGyiizO9PU=", 2080799912),
                     this.bedX - 6,
                     this.bedZ - 6,
                     this.bedX + 6,
                     this.bedZ + 6
                  )
               );
               var3.func_71165_d(String.format(S.d("GeTg2N8jxrW2grnxvMFg2K5lVKrqMFCb7bC40wcyeBICAjYyzQtJJvqVxSRxeg==", 1478751667), this.bedX, this.bedZ));
               var3.func_71165_d(String.format(S.d("cVsbE1O0UzVx7Yvbc5F8+A1Xr2sbwFNGhPzcVeKUDjTY1Q4Sns9OvGaNYbq30Q==", 1606602358), this.bedX, this.bedZ + 1));
               var3.func_71165_d(
                  String.format(S.d("NaNe5zAbuGK8ykrzfeMKdvgP5QQzyzIu7yeehYLMaSHOYH4VlaHyZExdU7dNpA==", -1146713755), this.bedX + 0.5, this.bedZ + 4.5)
               );
            }

            if (var2 == 245) {
               var3.func_71165_d(
                  S.d(
                     "Q8Jr0XWKOyF6Y/WI4/9HkQgd6J6iLPM81TasbmPG2a9MfwOpLEiY1UdObzHhQdzAlqPRfXUlIWqEPU7iBuLFh+mmGvHphwc8h9LzZ0Sv2Il3GrcB9hGx1G+i7ky1d3K/9RM=",
                     1792019146
                  )
               );
               var3.func_71165_d(
                  S.d("ybd/BwI6NUHhVFkM+NiBU5Qcj90sPsoMMPahVAL9PyzMgGPnq3fktuo/PoDitS/vkicAMQR36Vil46hTi/NhqOK4hLixTWMGJaviaPqwTos1kXjtXUIzuw==", 1938029057)
               );
               var4.getBedDefender().modeProp().set(S.d("ZFwsueCn7ddkYMcK+uw=", 1200061401));
               var4.getBedDefender().styleProp().set(S.d("5Aanr3BITZ8jpKZLt8/ciKQcDpZ49OCMvrA=", -591203897));
            }

            if (var2 == 250) {
               var1.field_71474_y.field_74320_O = 1;
               var4.getBedDefender().enabledProp().set(true);
            }

            if (var2 == 262) {
               this.line(
                  S.d(
                        "b+ttVCmPqmA+EXODM5F/6dGRGsQHVT8FDLtl0owVvrzWkqnvyjU2ppvQZ0jFB46Etli9mX2SkvDpuTcwj+QsIjy/mqfPHWzEEHhn4HTtbst4C/Fm0Oyi0nEh3+YHbBUyZvqxZPTBfJTYGaPxVKosupg73pedVFwVeAiTp2XTOp02P/+qfzdfhn2F",
                        441343147
                     )
                     + this.defenceCount(var1)
                     + S.d("ap9bgNmrksnVkbBjjers5tcfycBw63q8qezueyCIDmyDvjfzM1/L+/uF", 555980994)
               );
               var3.func_71165_d(
                  String.format(S.d("Xg4igRN8XBHeKEOMHJ/nEytLOBDWs4b2KdSyM+dY4EMmMj0Tua6GwaM2APAAvzhk1Gs=", -443064161), this.bedX + 0.5, this.bedZ + 1.5)
               );
            }

            if (var2 == 268) {
               this.line(
                  S.d(
                        "aoQAFPnZqmHo5jM+EfWcp3Z6cIjun7W2DfrhV3EqWWQSiEBxf+6odwUyaVmStLkTq6MAKARCO18roEk06WbCa0yZh+0/at/W2EM6Ltfw65OANvqiCgHKy4nWvIe7o3PJhWioxfYfMXwcHG5Dj0GSqCMZRc1bgtaC",
                        183388586
                     )
                     + var1.field_71441_e.func_180495_p(new BlockPos(this.bedX, 4, this.bedZ - 3)).func_177230_c().func_149732_F()
                     + S.d("dVwrN+mheaqqXA==", -1097169231)
                     + var1.field_71441_e.func_180495_p(new BlockPos(this.bedX, 4, this.bedZ - 2)).func_177230_c().func_149732_F()
                     + S.d("M3ttwitLCKXV5DCLSFWbuQjeEV3OzLmSDj/xE5wrhXE=", 917001271)
                     + var1.field_71441_e.func_180495_p(new BlockPos(this.bedX, 4, this.bedZ + 3)).func_177230_c().func_149732_F()
               );
            }

            if (var2 == 400 || var2 == 585 || var2 == 701 || var2 == 760) {
               this.line(
                  S.d("xbY6KMpJ2pbHDKhw", 111632191)
                     + t.placements()
                     + S.d("3YmVOHd0MDytIM8sGzrXJxboLkLJhDYDHjY=", -435486701)
                     + t.turnedAfterPlacement()
                     + S.d(
                        "PGAeKz9LYsP5zsDtUaRjtGwXLRa6bpwWI5hairgKIQag0x8THS9uFCjQBj2A0jcoB1QfDZ2+DE/Qab7+FKprvV8aycNbUW1j4j0V6F/quTP5YclrT0lO5YmpFM5av7KFql0kfaXT/nzGrf7zEI+OBH+Ega9WB7P+04oDx2yofxS94GQkdwM=",
                        103382110
                     )
                     + t.serverMisses()
                     + S.d(
                        "GSU9VN8677PjGqW48FcEYm4H7oQ7uY5nyGb+L8OIpG9RBODvrNWjKhwIWnaYKfI4j0lsResKRlQ08y235QTx83Q0HSj53qorbxqqlfcu7MwoviMAHh3y5MJzEzot+A==",
                        -32678945
                     )
               );
            }

            if (var2 == 330 || var2 == 400) {
               this.line(
                  S.d("I2DdDA2xATSV+HMIS5Slsa5alTWxdM4w+Vb7zhgLSMacMXJjSXSBAz1Mwg82EA==", -1471555577)
                     + var2
                     + S.d("0rZI6w==", 1123816926)
                     + this.defenceCount(var1)
                     + S.d("JpHm1l5Tz2CxciotlBwuv34V/khitKSRDMaElkrW", -1402249058)
                     + var4.getBedDefender().enabledProp().getBoolean()
                     + S.d("MTk=", -1424738241)
               );
            }

            if (var2 == 290) {
            }

            if (var2 == 288 || var2 == 308 || var2 == 368) {
               ScreenShotHelper.func_148259_a(
                  var1.field_71412_D,
                  S.d("xunUvDWlu78QnAiUjhr/u6YWMv+OvjpPNnYjv7MGdpA=", -2065046631) + var2 + S.d("s5M4wcxOwpk=", -149866200),
                  var1.field_71443_c,
                  var1.field_71440_d,
                  var1.func_147110_a()
               );
               this.line(
                  String.format(
                     S.d(
                        "s30UCuAP8G+TiO2Vtd2/FdqyKAGtdecyqR92T6SyzCv/sRND2mV253D4c/xAcEnbVs+2TtOjJGADUhLL/Bz+rDTcoJbpTbdca7F3YNFBMNqLjHFlF+lfA+HcABw=",
                        798951263
                     ),
                     var2,
                     var3.field_70165_t - this.bedX,
                     var3.field_70163_u,
                     var3.field_70161_v - this.bedZ,
                     this.defenceCount(var1)
                  )
               );
            }

            if (var2 == 310) {
               var3.func_71165_d(
                  String.format(S.d("282Ta7XmwqAyRlAzh/C0ghoVoIX4I+PuBfyhYOkNZFneo18k2wpmDfg8RjKOq/iUyBA=", -1725042971), this.bedX + 0.5, this.bedZ + 2.5)
               );
            }

            if (var2 == 330) {
               var3.func_71165_d(
                  String.format(S.d("PWiAgUGkUd59j2ZPctDpWtiYft2LlBk/DAGtVIhwNa5iGi+0Zvl0Ws0XjtNpW/feYQI=", -1843707755), this.bedX + 0.5, this.bedZ + 3.5)
               );
            }

            if (var2 == 350) {
               var3.func_71165_d(
                  String.format(S.d("ZGtXDAw5KOjuiPT0kwfdnJh3Rpp/LpBy2uZW/HoiVcw6M8Ay3ORp35cTfFDlRX/awKM=", -1450265872), this.bedX + 0.5, this.bedZ + 4.5)
               );
            }

            if (var2 == 289) {
               this.line(
                  S.d(
                        "VClazBgE8A9MTqNtIz6PwvwPoVedKBwsak2oNor17jBsESUFOIoY7nlLKrqExiWFOMS07ohARpPyZypGa/9rOe4JO6/aTf3BkTr74aahYKZuJqXmwIWkn3mzagCQXgmDgLnQmJZzpblm9W4OSGaZ5PsNjw3LvJHujHXl1TxMc4K7Km+jCz8zXlXJsUA/+/q5fw/yWvW0",
                        1919122534
                     )
                     + var1.field_71441_e.func_175623_d(new BlockPos(this.bedX, 5, this.bedZ + 2))
                     + S.d("pcyoO9EN2Ik=", -117185878)
                     + var1.field_71441_e.func_175623_d(new BlockPos(this.bedX, 6, this.bedZ + 2))
                     + S.d("QeOuj1UZR7OrTtWw79Bk+IMlkrVAQd0py4vexixcJ3curYBaY6UuMXoYOYuyBaYYS+82RMdWBtvHrS5eq343qFfdTHh17zO/gUJ3pw==", -1810962281)
                     + var1.field_71441_e.func_180495_p(new BlockPos(this.bedX, 4, this.bedZ - 3)).func_177230_c().func_149732_F()
               );
            }

            if (var2 == 290 || var2 == 360) {
               this.line(
                  S.d("kabmirwb7BXecZXKqqnrHmHiFtjLmSjR+Yh7SfBPrTkQ5472Nx5zOONooZCCNw==", 1125387003)
                     + var2
                     + S.d("XT8i4w==", 802857824)
                     + this.defenceCount(var1)
                     + S.d("qVU3OtvI/SQ=", 1232598072)
                     + String.format(
                        S.d("wPSN5qfKYqBbyJMW13lOG8Mdt6j16AyKSvxvw4p6MTFF/W91iXWPCWZXJs4SsldzFPtq4755xmg=", 830963811),
                        var3.field_70165_t,
                        var3.field_70163_u,
                        var3.field_70161_v,
                        this.bedX,
                        this.bedZ
                     )
               );
            }

            if (var2 == 401) {
               this.line(
                  S.d(
                        "3iLqd6ydSMqxNnMRiCFW3H3VyEW8UNX3pDtamGaxtJyy1xZDxety8GSqq1qhToShin37ckuqo1qDHCLXS/Vn/HK+aEkmRPmug1yVeCgNeBgXyIvTmzDzME1z0CLEgnuU6PcD7HlMtzNO2AHvdJOPtDC7HR6x2qvD",
                        -1855027719
                     )
                     + var1.field_71441_e.func_180495_p(new BlockPos(this.bedX, 4, this.bedZ - 3)).func_177230_c().func_149732_F()
                     + S.d("Zz1eXOG4hApwqH0/SR7hkpVZiNrsrGMTHdUmAg1gOC412qefBTviKw==", 1523402039)
                     + var1.field_71441_e.func_180495_p(new BlockPos(this.bedX, 4, this.bedZ + 4)).func_177230_c().func_149732_F()
                     + S.d("S9AkVIvPwRaDK1sM", 1600628428)
                     + var1.field_71441_e.func_180495_p(new BlockPos(this.bedX, 4, this.bedZ + 3)).func_177230_c().func_149732_F()
                     + S.d("E4k=", 1906841439)
               );
               ScreenShotHelper.func_148259_a(
                  var1.field_71412_D,
                  S.d("MVr3DOShtTIX4IUCxYmjgkh9TkzYMlSxHUvUy5yfbnIH4KzFfpw=", -1349328411),
                  var1.field_71443_c,
                  var1.field_71440_d,
                  var1.func_147110_a()
               );
            }

            if (var2 == 404) {
               var1.field_71474_y.field_74320_O = 0;
            }

            if (var2 == 405) {
               var4.getBedDefender().enabledProp().set(false);
               this.bedX += 20;
               var3.func_71165_d(
                  String.format(
                     S.d("YoXZE7qf3GxCyTHDlROtF1bzXdLj0ap5CpVUb4HZn+V84m2CcWUdQIV2dO/a3QhcP4c=", 645013159),
                     this.bedX - 6,
                     this.bedZ - 6,
                     this.bedX + 6,
                     this.bedZ + 6
                  )
               );
               var3.func_71165_d(String.format(S.d("CPeVfqT0dAauF7OHofw8qiA4MZ8cdFYjipDao5k0ANsn0oFfUPxrH39BNeXuFA==", -1040822981), this.bedX, this.bedZ));
               var3.func_71165_d(String.format(S.d("j4BHheKR8OFf3jMKAB5UyxxEzsI68aOfZoOCkQRhnSYlyDARD5+VgNCIGj1lag==", -1549079999), this.bedX, this.bedZ + 1));
               var3.func_71165_d(
                  String.format(S.d("cumi5jvf/7bzIDDtYirjK4htJ9z2H4i4YZ4HeKBJ1AJT8B8h9qb1bgaVuGleNi1qM68=", 2001466545), this.bedX + 0.5, this.bedZ + 0.5)
               );
               var4.getBedDefender().modeProp().set(S.d("PK4wwcbdYs+UhQ==", -947993584));
            }

            if (var2 == 415) {
               var4.getBedDefender().enabledProp().set(true);
            }

            if (var2 == 430) {
               Field var40 = var4.getBedDefender().getClass().getDeclaredField(S.d("jA6YPBkBAxAtcYT1h5M31dne9fI=", -354516167));
               var40.setAccessible(true);
               Field var62 = var4.getBedDefender().getClass().getDeclaredField(S.d("ZXqrwJbBS0ja8QelRJs=", -1221255928));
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
                     .append(S.d("a8/VvQ==", 1524764961));
               }

               this.line(S.d("0RYG0a95/WhGU0f9R9x+zUQyVfqzsr/PONSOePw045Jrza6YzhlK4AoMytegfWsGg3Llu2pwmfuYZFtsPbXudymEoH9Jz9F6pXTeog==", 1061318285) + var93);
               this.line(
                  String.format(
                        S.d(
                           "0sXu4Vdx34lY+cJfQRD7e3Qc8SFqvpob0k6/Wg9YM5FcoTyvfhEtCngV4+Tk2v6pUWrYrqiJnguSA/NLOeeAs1qDOQwfyHOeX2s229ar8Ibg+/ZjRoZfHl+5fED2tMT+",
                           998995673
                        ),
                        var3.field_70165_t,
                        var3.field_70163_u,
                        var3.field_70161_v,
                        var3.field_70163_u + var3.func_70047_e(),
                        var3.field_70177_z
                     )
                     + S.d("I14=", -1915248593)
               );
            }

            if (var2 == 520) {
               this.line(
                  S.d("OwD0lTUyy5s9gNBS7HXA1hIY9VN1CA8N16Pli/AubOUdrHHWOETYMw==", 1255757302)
                     + this.defenceCount(var1)
                     + S.d("CSro2lGz06V+q4ZZSif2wshKqDcoY59nGcfr47xT", 1442317892)
                     + var4.getBedDefender().enabledProp().getBoolean()
                     + S.d("W0c=", -1531001265)
               );
               var4.getBedDefender().enabledProp().set(false);
            }

            if (var2 == 522) {
               Method var41 = l.class.getDeclaredMethod(S.d("vrpkoyrsEJQRNfCU87GSTw==", -895699680), List.class, List.class);
               var41.setAccessible(true);
               ArrayList var63 = new ArrayList();
               ArrayList var79 = new ArrayList();

               for (int var94 = 0; var94 < 21; var94++) {
                  var63.add(S.d("kfoWTrTvHTM=", -316454065) + var94);
                  var79.add(var94 % 3 == 0 ? S.d("yck5kCRmYROBRg==", 2122186239) + var94 : S.d("H7QkHmqHdMY=", -1886390787) + (20 - var94));
               }

               var79.set(5, "");
               this.line(S.d("YPyzDyatGYvme3abgHZSKKKJzZi6R8Uu", -830159385) + var41.invoke(null, var63, var79));
            }

            if (var2 == 526) {
               Field var42 = var4.getBuildLimit().getClass().getDeclaredField(S.d("I6h2v7Wpq1o5vf5m", 973238860));
               var42.setAccessible(true);
               var42.set(var4.getBuildLimit(), null);
               this.line(S.d("O1W8p+2nKssdGmFdL35lp2N/sRPJiNtDNcOoAvt5AyL6WIJ1qOOp0Pm9onbUHFxcqcNWZoZM", -1183329284) + var4.getBuildLimit().hudLines(false));
            }

            if (var2 == 528) {
               Scoreboard var43 = var1.field_71441_e.func_96441_U();
               ScoreObjective var64 = var43.func_96535_a(S.d("yEGqzmAPhTYS5hR7", 1205781164), IScoreObjectiveCriteria.field_96641_b);
               var64.func_96681_a(S.d("1+/V5hAt/2hUa3OqeUS/FERa5Yc=", -1882422233));
               var43.func_96529_a(S.d("5PM03J6vlA6h1ms3l4a3BuCbsK7EyRiJkDXU+JtkMtc=", 1168419572), var64).func_96647_c(5);
               var43.func_96529_a(S.d("zMbGrWALnGXWiAJnyDoyL9829+upiMgV", -909751296), var64).func_96647_c(4);
               var43.func_96530_a(1, var64);
               Method var80 = Recovered_3x.class.getDeclaredMethod(S.d("RRnyveiw0DMUUf/67r6Prw==", 975295513));
               var80.setAccessible(true);
               this.line(S.d("ZXSUZFrH5U2d1iwSliDmH3VVAVve+wR3DHgQSCKNqLauqWdTkZ9aZUbh", -1459518640) + var80.invoke(null));
               var43.func_96530_a(1, null);
            }

            if (var2 == 530) {
               Recovered_1b var44 = var4.getVelocity();
               Field var65 = var44.getClass().getDeclaredField(S.d("P0AbaaSO8xdI8CD2cJNut8uhcKGL5QINSoj2hg==", 1852019800));
               var65.setAccessible(true);
               Property var81 = (Property)var65.get(var44);
               boolean var95 = var81.getBoolean();
               var81.set(true);
               Method var103 = var44.getClass().getDeclaredMethod(S.d("NiwjUwIfJDdDtS7E", -1786726735), Minecraft.class, EntityPlayerSP.class);
               var103.setAccessible(true);
               String var109 = (String)var103.invoke(var44, var1, var3);
               EntityArrow var115 = new EntityArrow(var1.field_71441_e, var3.field_70165_t + 2.0, var3.field_70163_u + 1.0, var3.field_70161_v);
               var115.field_70159_w = -1.0;
               var1.field_71441_e.func_73027_a(-4343, var115);
               String var13 = (String)var103.invoke(var44, var1, var3);
               var1.field_71441_e.func_73028_b(-4343);
               var81.set(var95);
               this.line(
                  S.d("I5cDWGK8v5iX5pWK2dNfD9vY58rWDoOq+/jMCafaAgBHWcfF6oCmvIye/QgEaVZEhQ8HZaijvtPdpkSnVRNFKw==", -854617164)
                     + var109
                     + S.d("1Dh3r63tKt6CYXw90LZYl80ECSHhEeZ7r9M49RqSoQLtrB59", -1417035246)
                     + var13
               );
            }

            if (var2 == 535) {
               var4.getBedDefender().enabledProp().set(false);
               var3.func_71165_d(S.d("5oOiTpVNJ/Dppyl+tRJErl/o", -1796715784));
               this.blockX = (int)Math.floor(var3.field_70165_t) + 30;
               var3.func_71165_d(
                  String.format(
                     S.d("Gv/PIWgOhwj6A9I16BqVsBIMyPXRvbMVNGkrW7eirIl2cZl/reqW/SOzGvqTyRfgUGw=", 1718278693),
                     this.blockX - 3,
                     this.bedZ - 3,
                     this.blockX + 3,
                     this.bedZ + 3
                  )
               );
               var3.func_71165_d(
                  String.format(S.d("hwJFN7BKooW20jp5r3ehvDs6HmfuDEAZfYDbrpz5IRIZ1Y5DztI1NBaaHLje4g==", -2093536349), this.blockX + 0.8, this.bedZ + 0.25)
               );
               var3.func_71165_d(
                  String.format(
                     S.d("hZcxkZ8KQR59SEynZqpkNperon8xEZMy3uwANwkXJUYGp6xOvVdqqCikF7RXq10AlziDjAsR", 1922422540),
                     this.blockX + 2,
                     this.bedZ,
                     this.blockX + 2,
                     this.bedZ
                  )
               );
            }

            if (var2 == 540) {
               var3.func_71165_d(
                  S.d("wIIkm2wB9TksET8gyn8CEU3rNY21/u+58aJ3O1PR1Dq4yNJe60dd3aYg4tKOIfPwYrCyUb/WGH2Cztf7v/pmPaeNS9J65HgOgWur9gqGpQeof98EY+sxig==", 1331833188)
               );
            }

            if (var2 == 545) {
               var4.getBlockIn().enabledProp().set(true);
            }

            if (var2 == 565) {
               this.line(
                  String.format(
                     S.d(
                        "kciftiFZWIibtYvMoiFh/qvTV3rn88KM6pbQ7QbGW9mAtu03guTx6Pa1Ttbw50DVo90Nq59fEH0ZEMyG+NiIXYxB9qSaqUw5k4swogu5GD33k0cP7HP85r69ufAIRBDhn80JU4BT5ctoUSmnULw2Yg==",
                        -1199026250
                     ),
                     var1.field_71441_e.func_180495_p(new BlockPos(this.blockX, 6, this.bedZ)).func_177230_c().func_149732_F(),
                     var1.field_71441_e.func_180495_p(new BlockPos(this.blockX + 1, 6, this.bedZ)).func_177230_c().func_149732_F(),
                     var4.getBlockIn().enabledProp().getBoolean()
                  )
               );
            }

            if (var2 > 545 && var2 <= 560) {
               this.line(
                  String.format(
                     S.d(
                        "XNNlRVVa0dIbSohXIQ8scwoP0WOtUEHsPxfeSf4xa7Ehtbd2abo9GTZLQFKZaJDm5QzrBijn5k0D96xXIhCHDyrjmexzDSro6GlI/JDmyT/Qnaob8/S2NiZK0Qkf4xVz7Dn+W4BAqfk=",
                        -1384386036
                     ),
                     var2 - 545,
                     var3.field_70165_t - Math.floor(var3.field_70165_t),
                     var3.field_70161_v - Math.floor(var3.field_70161_v),
                     var3.field_71158_b.field_78900_b,
                     var3.field_71158_b.field_78902_a,
                     blockCount(var1, this.blockX, this.bedZ)
                  )
               );
            }

            if (var2 == 585) {
               this.line(
                  String.format(
                     S.d(
                        "L1OFo+GePlQJtJ6QZUkt78Gds1/T6k6RvGZvZYNEwvHlp4n0NEdD8QtqioHX1xetumcCajtu5XqgUE63DDByck78php3DqAMzl6H0t1Bp6TB3JT7UmS1vqZUWYRoTSEpzW1+H5fyXoAp4FZ6948Hv/nzNV5NpwDSwsTGAYD05znY2eT7AZTjD+k1haMylbtkU4EhMvfrqamqKEM7ckUaQ+TEdjloKPeDzgSs/xwmIy37we1OAIWMctn7N6CA9Sw5zu8NOg==",
                        -558058296
                     ),
                     blockCount(var1, this.blockX, this.bedZ),
                     var1.field_71441_e.func_180495_p(new BlockPos(this.blockX, 6, this.bedZ)).func_177230_c().func_149732_F(),
                     var4.getBlockIn().enabledProp().getBoolean(),
                     var3.field_70165_t - Math.floor(var3.field_70165_t),
                     var3.field_70161_v - Math.floor(var3.field_70161_v)
                  )
               );
               ScreenShotHelper.func_148259_a(
                  var1.field_71412_D,
                  S.d("3u5ci8EMeC/6SWxBq0t8ccET6lPtyngI1+ZVt1tAC5B8p0KxL3iYeSS2+eDPKw==", -103387354),
                  var1.field_71443_c,
                  var1.field_71440_d,
                  var1.func_147110_a()
               );
               var4.getBlockIn().enabledProp().set(false);
               this.blockX += 10;
               var3.func_71165_d(
                  String.format(
                     S.d("F8vXpZVPgKWKJ2zXcVNfbgEUQjtAWagDqMC62jBkrODgjZMt80fTpx3LC4VvS6l8eWw=", 1311206167),
                     this.blockX - 3,
                     this.bedZ - 3,
                     this.blockX + 3,
                     this.bedZ + 3
                  )
               );
               var3.func_71165_d(
                  String.format(S.d("bvNpZblxs5hW5FVqJqZXvdfe5FsBG5DUn7cpbowZf+R642+/KysIKIP4ezkShg==", 499500180), this.blockX + 0.5, this.bedZ + 0.5)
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
               var3.func_71165_d(
                  String.format(
                     S.d("FjWGeW6f2PnDTCo2eRqdYMWnvkZDkIsM39VyWIXoLe7sccoHayqlo6brBI3BnfGWKOI=", 855324907),
                     this.blockX - 1,
                     this.bedZ - 1,
                     this.blockX + 1,
                     this.bedZ + 1
                  )
               );
            }

            if (var2 == 620) {
               this.line(
                  S.d("n3xWv8UjfssayKjVDd/81KOUyNPUiyq+WsWydhToxSBt3PQSoF+zMZ2bcJ880ctlE7jji6g47DOtjBll2qg=", 92860895)
                     + blockCount(var1, this.blockX, this.bedZ)
                     + S.d("lNRPS+IUsnJGH93QfA7AZVB79Vm+3eu23Fdua0D1+ZO/8E0FwrF8ASAEs/Uf13WLZys=", -1815413076)
               );
               this.line(
                  S.d("jE1unSb56VTR3uUdrdwsmY9qR6LSkVVC4LsR+jzWHJ+aoXDZ21pDGspxI79zHwQzZot/gZabWPqGi/Q3F0gcR3cpymeQJXplJKIWNu1XC9srHQ==", -1923278814)
                     + newChat(var1, this.chatBefore)
               );
            }

            if (var2 == 625) {
               var4.getBlockIn().enabledProp().set(false);
               var3.func_71165_d(S.d("5+x8Bp4kEQzylQ3V9ftFKUhiBrD3qA==", -524223832));
               var3.func_71165_d(S.d("/coDcwpOLuzVdxVqcbGSfXM6", 1188838575));
               this.ladderX = (int)Math.floor(var3.field_70165_t) + 20;
               var3.func_71165_d(
                  String.format(
                     S.d("gxPHzLqa0+NZVC0Qlh7o1Hl2uWvcc69JALGRxwhFe7jgfqROlBkXfOBU1CDItQBpVaDQiA==", -855928555),
                     this.ladderX - 4,
                     this.bedZ - 4,
                     this.ladderX + 4,
                     this.bedZ + 4
                  )
               );
               var3.func_71165_d(
                  String.format(
                     S.d("JeNGAXXFsO+vkCz8ePjMDjK6G2lCX3WzfPmhCjrJPlSm9JxJ3hxwUwnCuq6lcyjG/0H1SI3t0uM=", 1687273703),
                     this.ladderX + 1,
                     this.bedZ,
                     this.ladderX + 1,
                     this.bedZ
                  )
               );
            }

            if (var2 == 630) {
               var3.func_71165_d(
                  S.d("DtY0FauxrW8Y9kOoTYRyZzaanBS6iJDT8iQ7cBzOsTY7ANDW8phKNdPyGs990Zxj8hIKUAPZQpNvH5SQdsq2KWhDfBJcCO9J6JhQQWCZtrYLsW4c/cGuIA==", 1029114998)
               );
               var3.func_71165_d(
                  S.d("EIiODFHbr/hFeO+CH1HrHXtYGFWysdUzNawH3GjtiAcn+HZcaxFyCsX1YW+Hkw2r1c28Po++1kaO2Up/z1GSjiRQALkC/vMVkolE+BSvJfhNc33ePHa5ob89sfc=", 772391386)
               );
               var4.getClutchAssist().ladderProp().set(true);
               var4.getClutchAssist().enabledProp().set(true);
            }

            if (var2 == 635) {
               var3.func_71165_d(
                  String.format(S.d("97ojsO/MnC+DzM4UKwJ4JjN7TtCmO25VwelC3AEVjyPJSuatAWt5R9Yn+vEdHz72gf4=", -1300375541), this.ladderX + 0.5, this.bedZ + 0.5)
               );
               var3.func_70606_j(20.0F);
            }

            if (var2 == 638) {
               var3.field_70181_x = -2.0;
            }

            if (var2 >= 636 && var2 <= 700 && (var2 % 5 == 1 || var2 >= 638 && var2 <= 650)) {
               this.line(
                  String.format(
                     S.d(
                        "hDa+NEJX+U1ienyXrKKMf3DjWTP/dEMqWrQ2S+PpZyWWzbSYLjpSXD+5l0V+ax1+TkyWK49b+cdK16yk/nwizKJFKI094K6oKcDrujSPA/8nJPOJrCrAdptJrKafm6e213a/gUXKtjPUFKaMWhyJdkw93SxKnd1and0Wg/nlIFv8R1v6z3xb33p9hHsj5KUhPmNO8Wh12yftQLJV7+eeEyOi0b9hY5crmbejow==",
                        498579106
                     ),
                     var2,
                     var3.field_70163_u,
                     var3.field_70181_x,
                     var3.func_70617_f_(),
                     var3.func_70093_af(),
                     var3.func_110143_aJ(),
                     name(var3.func_70694_bm()),
                     var1.field_71462_r == null ? S.d("VPk=", -1501256446) : var1.field_71462_r.getClass().getSimpleName()
                  )
               );
            }

            if (var2 == 701) {
               StringBuilder var45 = new StringBuilder();

               for (int var66 = 4; var66 <= 34; var66++) {
                  for (int var82 = -1; var82 <= 1; var82++) {
                     Block var96 = var1.field_71441_e.func_180495_p(new BlockPos(this.ladderX + var82, var66, this.bedZ)).func_177230_c();
                     if (var96 == Blocks.field_150468_ap || var96 == Blocks.field_150325_L) {
                        var45.append(var96 == Blocks.field_150468_ap ? S.d("g1G9QmpjMbGaWhTW", -1443298649) : S.d("d+jn9JLzLLg=", -738882449))
                           .append('@')
                           .append(var82)
                           .append(',')
                           .append(var66)
                           .append(' ');
                     }
                  }
               }

               this.line(
                  S.d("5H/XjXdfUtSjA7qd6msmHlWm56uCKDsLDg7TN94il+0ZkR4JJpnFtJdFE0M=", -59418336)
                     + var45
                     + String.format(
                        S.d("gRbFrYydhvKDAjs/bPJ/o9ideHxDoOr3Y2Y1kguGpu4zuY/4FRvB40OD76fbHvQo", -2111773851), var3.field_70163_u, var3.func_110143_aJ()
                     )
               );
               ScreenShotHelper.func_148259_a(
                  var1.field_71412_D,
                  S.d("mfYsrVSum/yCVQq6BTk7pkM/cfb2QdqgBfCnRunJFXkTvnhoai/3ifR1wXY=", -410594933),
                  var1.field_71443_c,
                  var1.field_71440_d,
                  var1.func_147110_a()
               );
            }

            if (var2 == 705) {
               this.ladderX += 12;
               var3.func_71165_d(
                  String.format(
                     S.d("2qI2RKCtJ15XKhPim2Az4aqUcnaT98NXE997JzH4LbcOxkDF50qIzBNJq1KMC5J8qH2Cjg==", 1071180704),
                     this.ladderX - 4,
                     this.bedZ - 4,
                     this.ladderX + 4,
                     this.bedZ + 4
                  )
               );
               var3.func_71165_d(
                  String.format(
                     S.d("SlmPmJ8YWLcvFGTEW1P6o/6BbTJkFizWi9Jf15jYnjaK+ryntfm1yCBGw205aFFM4o//WNuGZmE=", 1746073858),
                     this.ladderX + 2,
                     this.bedZ,
                     this.ladderX + 2,
                     this.bedZ
                  )
               );
            }

            if (var2 == 710) {
               var3.func_71165_d(
                  String.format(S.d("dol+XNUvjuozvSvoSK4vy3GbRxIY4qTvwOKSpWZMnxgMElVyZ+gDreY0o7Qs9sBY7cE=", 864035481), this.ladderX + 0.5, this.bedZ + 0.5)
               );
               var3.func_70606_j(20.0F);
            }

            if (var2 == 760) {
               StringBuilder var46 = new StringBuilder();

               for (int var67 = 4; var67 <= 34; var67++) {
                  for (int var83 = -1; var83 <= 1; var83++) {
                     Block var97 = var1.field_71441_e.func_180495_p(new BlockPos(this.ladderX + var83, var67, this.bedZ)).func_177230_c();
                     if (var97 == Blocks.field_150468_ap || var97 == Blocks.field_150325_L) {
                        var46.append(var97 == Blocks.field_150468_ap ? S.d("A1J9jkYp9rbRQdRO", -1862528377) : S.d("8IMaZwyXwqw=", 1309309452))
                           .append('@')
                           .append(var83)
                           .append(',')
                           .append(var67)
                           .append(' ');
                     }
                  }
               }

               this.line(
                  S.d("hFAI5s3mhB/HGNp1kipQEiDL//GBR/wboYhGZYHHOpJ7/6yJ1yu8oKhkmUn3QZ2D2oYmoDK/", 204712130)
                     + var46
                     + String.format(
                        S.d("cQ5ilDAKTaT2fy9iFGIAeiKwBObOYB75IjpVZiCdrRxQGpj4YKnq5o6ZR29qQ7dg", 1033801769), var3.field_70163_u, var3.func_110143_aJ()
                     )
               );
               var4.getClutchAssist().enabledProp().set(false);
            }

            if (var2 == 762 && (var3.field_70128_L || var3.func_110143_aJ() <= 0.0F)) {
               var3.func_71004_bE();
               var1.func_147108_a(null);
            }

            if (var2 == 765) {
               this.ladderX += 12;
               var3.func_71165_d(
                  String.format(
                     S.d("3TxBSiinMYw+cEFUAGsXzCBnLgYvLsMpFFKpLD6s049B0hAchkK509GV2t9V2EXpr4Gf5g==", -1551524402),
                     this.ladderX - 2,
                     this.bedZ - 4,
                     this.ladderX + 20,
                     this.bedZ + 4
                  )
               );
               var3.func_71165_d(
                  String.format(
                     S.d("yInY14azgHggw4s47clPkgV9Xj1KQHqVKY9BO1yY9gpQD+uF+kMXJN094iULJY1doXq2u4YKhJKQ5g==", 1622399753),
                     this.ladderX - 2,
                     this.bedZ,
                     this.ladderX,
                     this.bedZ
                  )
               );
               var3.func_71165_d(
                  S.d("kbttNYc7UDQon6g0lgPQo84Idc13x017A0KGE3tpAirUJf3NOjiV+NyPJp5piI9h21wWrtJpaHUgi0+rFOh25X3hcQTUsiPhri9zr8yVzNBPp3minA/R8Q==", 1666947575)
               );
               var4.getClutchAssist().enabledProp().set(true);
            }

            if (var2 == 770) {
               var3.func_71165_d(
                  String.format(
                     S.d("8M98OewoYvIV6cK2sXEx3HTHnjH4H+wOtVxlOshbsS96QnH/SB8jEQxDS/spj8zcO4soFQ==", -388957656), this.ladderX - 1.5, this.bedZ + 0.5
                  )
               );
               var3.func_70606_j(20.0F);
            }

            if (var2 == 775) {
               KeyBinding.func_74510_a(var1.field_71474_y.field_74351_w.func_151463_i(), true);
               KeyBinding.func_74510_a(var1.field_71474_y.field_151444_V.func_151463_i(), true);
               var3.func_70031_b(true);
            }

            if (var2 == 778) {
               KeyBinding.func_74510_a(var1.field_71474_y.field_74314_A.func_151463_i(), true);
            }

            if (var2 == 780) {
            }

            if (var2 >= 776 && var2 <= 805) {
               Field var47 = Minecraft.class.getDeclaredField(S.d("UQglo+7FRPG3qeF5xmrSZkErWSq0KqZnJDWCbbWlCjdoRVLly7G8JA==", 1232414890));
               var47.setAccessible(true);
               var47.setInt(var1, 0);
               GameAccess.rightClickMouse(var1);
               boolean var68 = var47.getInt(var1) == 4;
               this.line(
                  String.format(
                     S.d(
                        "98BplNLGT7ZzzKNfeq3hmSjqxObf2ECHvRoKeYuNWS0rumz5xXk1szvX9BGB6Np1RHCGmv+ydmubsKVdNKSH9sFUNp4ajZXqbJfJ2KJLzjBPLnpED10olqknXjcs8I6US8E6F3h/WYWIsUW9trLX4oXiK77mSvpHOV92c+pYxiXTmw==",
                        -1923755547
                     ),
                     var2,
                     var68 ? S.d("MliTjb2A+Zmy49LmIwzfJAt1uXJySW7x", 1781041880) : S.d("iz+qJtXATVM=", -1310717853),
                     b.isRotating(),
                     InputLock.locked()
                  )
               );
               RotationManager var84 = RotationManager.get();
               if (var2 > 776 && Math.abs(MathHelper.func_76142_g(var84.getSentYaw() - this.lastSent)) > 30.0F) {
                  this.snaps++;
               }

               this.lastSent = var84.getSentYaw();
               this.line(
                  String.format(
                     S.d(
                        "WGZqz8vAPzdoxM0iKt3htarpPAUlVL7u3Yg8R161fQkun2UBX7u1WAp8zxZzAqKKq7vF6x3pTtb54ntaQT0d4lUEnhSmcwLk0vkdeTXV9Pzu8w/DNfEnLhd0ei+a4Nvq2C8n/bT6FJsnhWay2eFqZaOfy3U/nMOQmfdD92MdtUx2klSJpsgZGeZcsSjZjnZ6KQV/p1+3jC0alrint+UI9NIMZ938prXlUnXgw84Mg9eBLsS8/VbTWMR62rJPpvnxjsrs4mYseTcz8F7TM3LpOr1J4FHl1vPb3RJQ+hOKeQ6DTXXBQhQxpJ4GbWz2Ye5AL1fRkS/2YXtd7FMs7MoQYHxWZ1Y=",
                        1915574431
                     ),
                     var2,
                     var3.field_70165_t - this.ladderX,
                     var3.field_70163_u,
                     var3.field_70181_x,
                     var3.field_70159_w,
                     var3.field_70179_y,
                     var3.field_70177_z,
                     var84.getSentYaw(),
                     var3.field_71158_b.field_78900_b,
                     var3.field_71158_b.field_78902_a,
                     var3.field_71158_b.field_78901_c,
                     var3.func_70051_ag(),
                     t.serverSprinting(),
                     var3.field_70122_E
                  )
               );
            }

            if (var2 == 806) {
               KeyBinding.func_74510_a(var1.field_71474_y.field_74314_A.func_151463_i(), false);
               this.line(
                  S.d(
                        "xda5ZpN1+yJ8x9wvcwGTXnDxU9l8zuiw4A7YRdGX6Jl/1iEtfFqA1vYv7n0Prn75CElhjDO7XWEybli9z97+S8PF7ntl2hI4YjYonvyu+r2yokZr/nJ/YbQsnHHYr04bDtskvn/31sqRqyRcLgTSD2AcS0YLHPfzdPQvantsy3yNUIwy",
                        1118748731
                     )
                     + this.snaps
                     + S.d("HUyNkmPu4yM8uzyY", -1520105474)
               );
               this.line(
                  S.d("iw15hxYwLil9M7XADpyJP8ZxZBBxcXXI5OsQ0B9DeARdpgVwMxO+bmc/VsLSsW3GtSiSg52q+C0=", -972991271)
                     + t.placements()
                     + S.d("PYKp13kuyBbdCvjL5ZgzaWoxY/EhO7qPCpA=", -1978047280)
                     + t.serverMisses()
                     + S.d(
                        "wNZUcZR8GFkCZLc8E96bFfToS6FbGEJtejm8NhCfbUPnLj/v5ibumiP+odQkW3HMp5y0+dJuYaN6Zg6fja/JKgRHXiBk+YYoatvPep9JOCtcNsBwCcWH8mY4e3SRww==",
                        -1738918520
                     )
               );
               StringBuilder var48 = new StringBuilder();

               for (int var69 = this.ladderX - 2; var69 <= this.ladderX + 10; var69++) {
                  for (int var85 = 30; var85 <= 40; var85++) {
                     if (var1.field_71441_e.func_180495_p(new BlockPos(var69, var85, this.bedZ)).func_177230_c() == Blocks.field_150325_L) {
                        var48.append(var69 - this.ladderX).append(',').append(var85).append(' ');
                     }
                  }
               }

               this.line(S.d("yuw3OHcQDKgzY4KKX+YfI0VocChzjMQ6Aj0FRtry2dVHp4wrs23jG0oYi5QDRQ==", 409437805) + var48);
               KeyBinding.func_74510_a(var1.field_71474_y.field_74351_w.func_151463_i(), false);
               KeyBinding.func_74510_a(var1.field_71474_y.field_151444_V.func_151463_i(), false);
               var4.getClutchAssist().enabledProp().set(false);
            }

            if (var2 == 900) {
               var3.func_71165_d(S.d("k4M0OtiO63RmXWSzw3JTwYHIdcMMTQ==", -832235669));
               Recovered_2j var49 = var4.getAutoChest();
               Method var70 = null;

               for (Method var110 : var49.getClass().getDeclaredMethods()) {
                  if (var110.getName().equals(S.d("TnX1iKzlLH3ZB5h6", -801969759))) {
                     var70 = var110;
                  }
               }

               var70.setAccessible(true);
               Class var87 = var70.getParameterTypes()[1];
               Item[] var99 = new Item[]{
                  Items.field_151041_m,
                  Items.field_151050_s,
                  Items.field_151046_w,
                  Items.field_151006_E,
                  Items.field_151036_c,
                  Items.field_151097_aZ,
                  Items.field_151111_aL,
                  Items.field_151052_q,
                  Items.field_151166_bC,
                  Item.func_150898_a(Blocks.field_150325_L)
               };

               for (Object var118 : var87.getEnumConstants()) {
                  StringBuilder var14 = new StringBuilder(S.d("KeZ+ufly1Afi9efBeWKcS6XgRO9Y/A==", 1210147837) + var118 + S.d("t14=", 1085970900));

                  for (Item var18 : var99) {
                     var14.append(' ')
                        .append(var18.func_77658_a().replace(S.d("TUmIIy9qJrjxJQ==", 910579919), "").replace(S.d("rE8hZS29FJZnLA==", 1235145373), ""))
                        .append('=')
                        .append(var70.invoke(var49, new ItemStack(var18), var118));
                  }

                  this.line(var14.toString());
               }

               q var106 = var4.getPartyDodge();
               var106.mapsProp()
                  .set(
                     new String[]{
                        S.d("udhL8XKBGDM=", -1206022506),
                        S.d("J9mV7UYS099zlbRAeaolC8KbpkY=", 672910100),
                        S.d("Gf3wb1xKYI9p4oqIDHjIFA==", 47636682),
                        S.d("O1BVUMpniQErazJnZFuW7cSor/g=", 1494515354),
                        ""
                     }
                  );
               Method var112 = var106.getClass().getDeclaredMethod(S.d("WlsQrXhOy/Y=", -1521826710));
               var112.setAccessible(true);
               this.line(S.d("RST9/8VwnxGLMT2lhTZ8mhvdYRR2BTa3yrQHKi7f9rM9tdvS", 1655886590) + var112.invoke(var106));
               Field var117 = var106.getClass().getDeclaredField(S.d("Ld85/f/Xy2Vbua6G7CHbpxgT9H2EBXabAde2ng==", -734047330));
               var117.setAccessible(true);
               Object var119 = var117.get(var106);
               InventoryBasic var120 = new InventoryBasic(S.d("+O6gj3jjpRzT09MZQDyKqioRkjsZgOrLxFRoGfALD+0=", 89162267), true, 54);
               var120.func_70299_a(10, new ItemStack(Items.field_151121_aF).func_151001_c(S.d("K36A/19tUR0wGIVbDAAAhg==", 691699013)));
               var120.func_70299_a(11, new ItemStack(Items.field_151121_aF).func_151001_c(S.d("9AfffMsiI/BksTLlJqvsrVwWoGSBssMG", -1522844320)));
               var120.func_70299_a(12, new ItemStack(Items.field_151121_aF).func_151001_c(S.d("qV+y6KvVhMcJR1kDa5hpK9Ki", -41995584)));
               var120.func_70299_a(50, new ItemStack(Items.field_151032_g).func_151001_c(S.d("Sg7tkG/mQpGTnbylHEb0uQBAh957iA==", 570862580)));
               ContainerChest var121 = new ContainerChest(var3.field_71071_by, var120, var3);
               Method var122 = var119.getClass().getDeclaredMethod(S.d("11mY3LnCxMY5uDwqLDpQpzo9TlZKgA==", 410708851), ContainerChest.class, List.class);
               var122.setAccessible(true);
               List var123 = (List)var112.invoke(var106);
               this.line(
                  S.d("wmG3VSaaDDlRTu9gNUZHiQBGXGkUXqe6G/ZGMxfhKLnx3cAdvPQ=", 301381698)
                     + var122.invoke(var119, var121, var123)
                     + S.d("yodwF0tvdysI5bJ2", 92255437)
                     + var122.invoke(var119, var121, var123)
                     + S.d("ExUHc3OvRtFgtaMH", -539152332)
                     + var122.invoke(var119, var121, var123)
                     + S.d("r/CmahX3qvJSDzStq3vxSm1RtluZm29WB9WIpr89BeAnbj8amEc9BhZ7dOOR12C11cynKw==", 994121438)
               );
               this.line(
                  S.d("Vu3GNpfAkKbgTjlms4ksg6qqySUcORrsWOKyPbRwco9flhAfaMhoTY+6M3WNGgEJSKFveJzagGQ=", 2078184301)
                     + var122.invoke(var119, var121, Arrays.asList(S.d("c+yvA96BKKo=", -1050171201)))
               );
               Method var124 = var119.getClass().getDeclaredMethod(S.d("MCraEyKGaUlm54NSOEx6gM6r", -332063426), ContainerChest.class, String.class);
               var124.setAccessible(true);
               this.line(
                  S.d("0j3UmVH1I6cp6T6RZB4j/9BHLVOaM9lnPPyUxjNPO7g5K61LBp7ymFTK6jZCynfANXCVnw==", 607196507)
                     + var124.invoke(null, var121, S.d("usCXGSFcbttlXXp3DHyQCIA2", -2115029972))
               );
               var106.mapsProp().set(new String[0]);
               Recovered_3j var19 = var4.getTimerWaterBeacon();
               Method var20 = var19.getClass().getDeclaredMethod(S.d("vSvIwRrOo3s=", 1852692571));
               var20.setAccessible(true);
               Method var21 = var19.getClass().getDeclaredMethod(S.d("tDAPc0YKUusPGVDid53YuEG8bFA=", -819822791), EntityPlayer.class);
               var21.setAccessible(true);
               boolean var22 = (Boolean)var21.invoke(null, var3);
               var3.field_71075_bZ.field_75101_c = true;
               boolean var23 = (Boolean)var21.invoke(null, var3);
               var3.field_71075_bZ.field_75101_c = false;
               this.line(
                  S.d("ctZfjukgcGdqV6wHzlqszrD4O/hj0eCyTIp4bOy87QQsWyl8", 2063660096)
                     + var20.invoke(var19)
                     + S.d("Ip8MyTJxMXLKPPOUqZczoBd2qSmzxErBC9RcVDEa51DvVUs9anmYHD02D/o=", 1624277334)
                     + var4.getTimerWaterBeacon().maxYProp().getInt()
                     + S.d("Y6ocA9SdGt2viyT+km73yq1um8LVF/4qLXF3jMUl", 1397399021)
                     + var1.field_71441_e.func_72800_K()
                     + S.d("rUflqNI+LMVGdzgRP0fCOE7LxVYbUP29xtVIHDf92Xi58MjyMSWIdV+M", -818358871)
                     + var22
                     + S.d("L1cUb4cldCzKT22l/S+rnYW4", 1466443577)
                     + var23
               );
               var4.getNickHider().originalSkinProp().set(true);
               var4.getNickHider().enabledProp().set(true);
               this.testInfo = new NetworkPlayerInfo(new GameProfile(UUID.randomUUID(), S.d("+XL31Q0Ew6buSBMCWt17Ew==", -875918453)));
               this.otherInfo = new NetworkPlayerInfo(new GameProfile(UUID.randomUUID(), S.d("/aQMkIBOLOY7E7ga", 104898871)));
               this.chatBefore = chat(var1).size();
               var4.getProfiles().create(S.d("pQEBgiEthJy//C9CNtBYLA==", 1710669662));
               ClickGui.rebuildForTest();
               StringBuilder var24 = new StringBuilder();

               for (Tab var26 : ClickGui.allTabs()) {
                  if (S.d("e/rU0Cn8mh1z/Cvm", -1114206117).equals(var26.title)) {
                     for (Tab.Module var28 : var26.modules) {
                        var24.append(var28.name);
                        if (var28.config) {
                           var24.append(S.d("gfyAGlzBWvhJh8a4D7QzRQ==", -1490684484));

                           for (Tab.Section var30 : var28.sections) {
                              var24.append(' ').append(var30.title).append('(').append(var30.settings.size()).append(')');
                           }

                           var24.append(']');
                        }

                        var24.append(S.d("tKNDlg==", 935325606));
                     }
                  }
               }

               this.line(S.d("KVNnjw6NyjatjBs7NeoPlPovRjJhnJds", 1994784908) + var24);
               ModernGui.showPage(S.d("b/nHOpZQC7UajLo7", -1114933895), S.d("VJPFdFVyVYa1bMClK2Y=", -2113150479));
               var1.func_147108_a(new ModernGui());
            }

            if (var2 >= 901 && var2 <= 960 && var2 % 5 == 1) {
               this.line(
                  String.format(
                     S.d("J4xQWU543jXgprKRQnybLyhto39hrdWB5fUWR2VaThBSCko40ixbHbh18y2IwTcDVy8cEXvcqzExsigqVEljRvBHQ2oPQSxDFiW7LdLDMlMC01FZ86BHAxKE", 36037575),
                     var2,
                     this.testInfo.func_178837_g(),
                     this.testInfo.func_178851_f(),
                     this.otherInfo.func_178837_g(),
                     var3.func_110306_p()
                  )
               );
            }

            if (var2 == 912) {
               ScreenShotHelper.func_148259_a(
                  var1.field_71412_D,
                  S.d("zunpN0Pi89egUI3ZKz5+NqLlc+m4wc3/2WOJl34skGJ94bhFiuam89zw16JLXg==", -1523366085),
                  var1.field_71443_c,
                  var1.field_71440_d,
                  var1.func_147110_a()
               );
               var1.func_147108_a(null);
               var4.getProfiles().delete(S.d("/1Ikch/8DC+aJrtYDBz1mQ==", 55965366));
               this.blockX = (int)Math.floor(var3.field_70165_t) + 30;
               var3.func_71165_d(
                  String.format(
                     S.d("wrle3ijwTWhueO+1cWyefZ3k4tFkH15ACvoHZADpucgmsOmIlmQ/EXaGALfuu3dpYmA=", -1796118970),
                     this.blockX - 3,
                     this.bedZ - 3,
                     this.blockX + 3,
                     this.bedZ + 3
                  )
               );
               var3.func_71165_d(
                  S.d("IVdPKifmVSxFNogK4PU31QBvent2G+ek7Lyd8TDdnGSQ7oCSnFL8N1FO4GCSAwPn2tDYrIJ86lzY6pDFKQ1A/wHtK3RBO8evxB4Y7lv4hhSTKDc5EYBR+A==", 542085112)
               );
            }

            if (var2 == 915) {
               var3.func_71165_d(
                  String.format(S.d("GxaJOxgCdANSX1bMPLt4M20GenDvGeTPxrJH166CUXO3cAkgkN4asje+EaTXhw==", -1848421919), this.blockX + 0.8, this.bedZ + 0.3)
               );
            }

            if (var2 == 920) {
               var4.getBlockIn().enabledProp().set(true);
            }

            if (var2 >= 920 && var2 <= 950) {
               Method var50 = var4.getBlockIn().getClass().getDeclaredMethod(S.d("OAnqOfHj1V6/IxQi6zABog==", -2066884005), Minecraft.class);
               var50.setAccessible(true);
               int[] var71 = (int[])var50.invoke(var4.getBlockIn(), var1);
               if (var2 % 2 == 0) {
                  this.line(
                     String.format(
                        S.d("e/6E3n1IiyfyTPHBDlJ9vV9RzC8zhW7zlvlSAxznGD1B0df/t/OJIrotSkZSKDkYf3mLC0POE8VjaYvWADU=", 2144783926),
                        var2,
                        var4.getBlockIn().enabledProp().getBoolean(),
                        var71 == null ? S.d("gHo=", -438591390) : var71[0] + S.d("5cg=", -1518248884) + var71[1]
                     )
                  );
               }

               if (var71 != null && var71[0] >= 3 && !this.blockInShot) {
                  this.blockInShot = true;
                  ScreenShotHelper.func_148259_a(
                     var1.field_71412_D,
                     S.d("CTJ7le9oR5FPtiQRnH5vrqGEcOMXtVo6oqGvvqRodMRpIPFjjLrcEmkU8cV2jA==", 854376938),
                     var1.field_71443_c,
                     var1.field_71440_d,
                     var1.func_147110_a()
                  );
               }
            }

            if (var2 == 951) {
               var4.getBlockIn().enabledProp().set(false);
               this.line(
                  S.d("hqr3+9PugGlcZ97C/L45ruQxuxZphscKMO/xIohBjAi1ClkiO5Dsnrwu/0pYdNhiJ6Wh1o8FXlKPYpycTvMrgQ==", 962800667)
                     + blockCount(var1, this.blockX, this.bedZ)
               );
            }

            if (var2 == 960) {
               this.line(S.d("DR2DTYRbSKeSNO2zbQ12vYJvJXpIagbFFEm6meKx4Ws1pQ==", 1884547110) + newChat(var1, this.chatBefore));
               var4.getNickHider().enabledProp().set(false);
               var4.getNickHider().originalSkinProp().set(false);
            }

            if (var2 == 970) {
               var3.func_71165_d(S.d("O47cE1TIvKVr0vUfmDQKU3AHLYAY8w==", -1740835131));
               var3.func_71165_d(S.d("GxO7x8f6iqNBp3BSWjPi1SHcPdR+Fjd+02g=", 1188895859));
               this.nukeX = (int)Math.floor(var3.field_70165_t) + 20;
               this.nukeZ = (int)Math.floor(var3.field_70161_v);
               var3.func_71165_d(
                  String.format(
                     S.d("kpRLXH3ki4HmZfk3yPYiUtYWiEJk2y3kPRN5q23mS7wIsO6/aCOmnQW5w7iTO08WH4k=", -1989607691),
                     this.nukeX - 6,
                     this.nukeZ - 6,
                     this.nukeX + 50,
                     this.nukeZ + 6
                  )
               );
               var3.func_71165_d(
                  String.format(
                     S.d("cK1X62zfobGSTY8GreJOomc5AW4wWFN76RqjsmzDOYagkI1ONSetZzwFvROy7YiJ4e+O0tBQ", -951710250),
                     this.nukeX - 6,
                     this.nukeZ - 6,
                     this.nukeX + 50,
                     this.nukeZ + 6
                  )
               );
               var3.func_71165_d(String.format(S.d("ZDFmxYQImohZPizs45vTeJTlq0MUxGri6DHbExXLh0ClcC6aYykYJRZDAXpZcg==", -643060878), this.nukeX, this.nukeZ));
               var3.func_71165_d(
                  S.d(
                     "RPaTxabWpbf6LfuGL6R0XT1Xz4jedz7YEmz8jojCrV8kXyV9r6XW7SDSQ4U1DYgxBM07j/OtfHWJHsEByOhLFhrwLqaW6xi8xImYCF4LnhW5ZZ4XzPzBGhAH2KkoRgC0jIn2JZZIUJv2Mo8y",
                     -1638569435
                  )
               );
               Recovered_10 var51 = var4.getBedNuker();
               var51.surroundingsProp().set(false);
               var51.whitelistProp().set(false);
               var51.toolCheckProp().set(false);
               var51.rangeProp().set(4.5);
               var51.modeProp().set(S.d("IdVzNyZ/+iiuLWBKY1OIqpX+", -18288535));
               var51.showProgressProp().set(true);
               var51.enabledProp().set(false);
               this.nukeAway = false;
               this.nukeBrokeAway = false;
            }

            if (var2 == 973) {
               var3.func_71165_d(
                  String.format(S.d("Hf65Lz/VBB/d2Flmj8TKCXh6tCcEr7qyKhB+QkMgJTILvYpMPmKIbbB7kWOBhg==", -1244263642), this.nukeX + 0.5, this.nukeZ - 2.5)
               );
               var3.func_70606_j(20.0F);
            }

            if (var2 == 976) {
               var3.field_71071_by.field_70461_c = 0;
               var4.getBedNuker().enabledProp().set(true);
            }

            if (var2 >= 977 && var2 <= 1010) {
               String var52 = Recovered_10.bluetoothState();
               boolean var72 = var1.field_71441_e.func_175623_d(new BlockPos(this.nukeX, 4, this.nukeZ));
               double var88 = Math.sqrt(var3.func_70092_e(this.nukeX + 0.5, 4.3, this.nukeZ + 0.5));
               if (var52.startsWith(S.d("0NiOwKsMXdPJibux", -1524296196)) && !this.nukeAway) {
                  this.nukeAway = true;
                  var3.func_71165_d(
                     String.format(S.d("N4a1d+KGNgG2fEO7nFSMAUdyRDE21rApvF+jNRUGpgF25haKUI7EVNM2hWvrPw==", 623617319), this.nukeX + 40.5, this.nukeZ + 0.5)
                  );
                  this.line(
                     S.d(
                        "SDk3YybTWDpIZ0lr5BjC78eBDQm5kEcto/wLtMl8LzitkiLVmJoMCCbrXQFNw8YBsQ0/PfUU6McpOwcHnSv0GtLVqwzq0KNFV4HM9OoVSKJ0aikenMxBZ5fqXWR7LMbwTtIWKnJrk6gBZq6q",
                        -814485747
                     )
                  );
               }

               if (this.nukeAway && var72 && !this.nukeBrokeAway) {
                  this.nukeBrokeAway = true;
                  this.line(
                     String.format(
                        S.d(
                           "7458nJT8UsX3Me3wy4gL/j4D1qk1aQ2rncdF3mkU9a2O+38qF9477/MIksCMXAeGxvjMBB+kEwY8ve6cGg3O+HO+nyjhVdknaoepbEg2mqrPsqw4Xqi7x/tzHFBULalf3MkBhZmniCTUONddB41IXWNbMk/JECfQGEAhx64G",
                           969700323
                        ),
                        var2,
                        var88
                     )
                  );
               }

               if (var2 % 2 == 1 || this.nukeBrokeAway) {
                  this.line(
                     String.format(
                        S.d("GJ2CDJ3XztfYYXIyABDCW4ADZBBZO0HZgE1Vb090iO16BijKw4uZSCyV3Ys2b7sF9Puhk5tS0Ap63quzSErpdwOP8ej2p0Ps", 527847793),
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
                  S.d("At5CoNd05/jM2BwR/71iX4DsLPbGRz+Iw0/sBR0tA5t16Q==", 477488040)
                     + var1.field_71441_e.func_175623_d(new BlockPos(this.nukeX, 4, this.nukeZ))
                     + S.d("nVvQXbotXSkE/+HzlEhOFEKebd6acrKo2dEEaW9Qofg=", 874391778)
                     + this.nukeBrokeAway
                     + S.d("sOovRzK0", -842155997)
                     + Recovered_10.bluetoothState()
               );
            }

            if (var2 == 1015) {
               var3.func_71165_d(String.format(S.d("YiJnbiNTdWM1Sl208DmpYu6Ze7lXM1Qvv5FLb2ZmqTVzTEfaldot9p8GbiTZGA==", -1244405654), this.nukeX, this.nukeZ));
               var3.func_71165_d(
                  String.format(S.d("IZWQ1Xjd0cu40U/ycyapsSj9Gu/HZA9w1u41hRV2CSda3ClZIxujHTcIvklmSA==", 390760244), this.nukeX + 40.5, this.nukeZ + 0.5)
               );
               var3.func_70606_j(20.0F);
            }

            if (var2 >= 1020 && var2 <= 1035 && var2 % 3 == 0) {
               this.line(
                  String.format(
                     S.d("qHjh7O2MBXRQawCfGLTOvBolOAKDVcEh2XUy+upf1ZilXCu9cK6pzwVaYVZe5il2qcRDVTTqPR+F50NAj/b+IAxj2tqRUQV+584Pa18nth/KZg==", 726182433),
                     var2,
                     var1.field_71441_e.func_175623_d(new BlockPos(this.nukeX, 4, this.nukeZ)),
                     Recovered_10.bluetoothState()
                  )
               );
            }

            if (var2 == 1036) {
               this.line(
                  S.d(
                        "flALyseO8rPMt3FlVtjE14BmqGz/2M7t4r6BoZgQzcxZ67iKYP8ciGfWR3HXRqhTELbUimqPKU9TLMu4JOTszu7+7gC+NiNQM3yoh1ZESWDLluuGQcuaGtgDG9gLUoJ22+Hn8efcIXcQzGr5R6QkTzS6",
                        1703335357
                     )
                     + !var1.field_71441_e.func_175623_d(new BlockPos(this.nukeX, 4, this.nukeZ))
               );
            }

            if (var2 == 1040) {
               var3.func_71165_d(
                  String.format(S.d("n5YDFdt0vOTOKii5WFKkXxsWkViJhXSKatksDZ31M7MSetHvVmNBxAr34VsY4g==", -750816400), this.nukeX + 0.5, this.nukeZ - 2.5)
               );
               var3.func_70606_j(20.0F);
               this.nukeAway = false;
            }

            if (var2 >= 1044 && var2 <= 1060) {
               String var53 = Recovered_10.bluetoothState();
               if (var53.startsWith(S.d("MAaDS3tqYG7MmeUl", 1132694857)) && !this.nukeAway) {
                  this.nukeAway = true;
                  var3.func_71165_d(String.format(S.d("kMkMDa+Z8rkZNpQ8BJ+4kxXHooWNuzAmxJ7pkoL7EEF1gGXHTniNp9ha", -1902140358), this.nukeX, this.nukeZ));
                  this.line(
                     S.d(
                        "9pGSg3loAoF/JoeGZDzlCsReWt/vakLSW6B8lqDW+rIiQ5K4C4Y59BnA3rE6CPd0Mmz2Ntgk+dETHrB3ih7NqBTk09xposNoAZEgBSWwjAFm0Z2WTGprccDucuDehXPdQw0ca8sstmZK2NIG",
                        779037947
                     )
                  );
               }

               if (var2 % 2 == 0) {
                  this.line(S.d("LXl8e8/x6ISyjDls/lnJvFvI", 1176056219) + var2 + S.d("3/VwKpp+", 1594742058) + var53);
               }
            }

            if (var2 == 1061) {
               this.line(
                  S.d("2pIw477u16QzfXYFrjaLFfCF6H1Fdmyk79H3hxIH16kkMR+AQNUyutSbmwHgTDUJeJEUrxL3GC7c7B8LLUkut5KyKc0=", -167272167)
                     + Recovered_10.bluetoothState()
               );
               var4.getBedNuker().enabledProp().set(false);
               var4.getBedNuker().modeProp().set(S.d("RupgNAAqn7VSjQ==", -2054787954));
               ScreenShotHelper.func_148259_a(
                  var1.field_71412_D,
                  S.d("MduIK0eKe3KQIiBTO16otanFOU/u+zq1GQt1ycv7BSa1IRvksx7G3A==", -1595250821),
                  var1.field_71443_c,
                  var1.field_71440_d,
                  var1.func_147110_a()
               );
            }

            return var2 >= 1063;
         }
      } catch (Throwable var31) {
         this.line(S.d("AR267NVG/ohV95mG+pLm1N6cSZTREA==", -108630286) + var2 + S.d("vrXEfg==", 991176362) + var31);

         for (StackTraceElement var9 : var31.getStackTrace()) {
            this.line(S.d("k8KkYz45GsU=", -1116682047) + var9);
         }

         return true;
      }
   }

   void write(Minecraft var1) {
      try {
         Files.write(
            new File(var1.field_71412_D, S.d("2rw7tXjJVYqTjd6ssgYmqYda", -370032580)).toPath(),
            this.log.toString().getBytes(S.d("H7SfaGoo3cugKw==", 326453227))
         );
      } catch (IOException var3) {
      }
   }

   private static List<ChatLine> chat(Minecraft var0) {
      try {
         Field var1 = GuiNewChat.class.getDeclaredField(S.d("HQQvuKWW9XQalALpSVmafQfH", -1320776033));
         var1.setAccessible(true);
         return (List<ChatLine>)var1.get(var0.field_71456_v.func_146158_b());
      } catch (Exception var2) {
         return Collections.emptyList();
      }
   }

   private static String newChat(Minecraft var0, int var1) {
      List var2 = chat(var0);
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < var2.size() - var1; var4++) {
         var3.append(S.d("E9pwoisN", 1740829169)).append(((ChatLine)var2.get(var4)).func_151461_a().func_150260_c());
      }

      return var3.length() == 0 ? S.d("ycpt7EacVRfI3hU2zRy8t3bO", -623416060) : var3.toString();
   }
}
