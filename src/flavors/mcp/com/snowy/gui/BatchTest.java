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
import com.snowy.z.Recovered_14;
import com.snowy.z.Recovered_1h;
import com.snowy.z.Recovered_1k;
import com.snowy.z.Recovered_1z;
import com.snowy.z.Recovered_28;
import com.snowy.z.Recovered_2r;
import com.snowy.z.Recovered_3b;
import com.snowy.z.Recovered_3t;
import com.snowy.z.g;
import com.snowy.z.j;
import com.snowy.z.v;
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
   private final Recovered_28 breaks = new Recovered_28();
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
               if (var0.theWorld.getBlockState(new BlockPos(var4, var5, var6)).getBlock() == Blocks.wool) {
                  var3++;
               }
            }
         }
      }

      return var3;
   }

   private static String name(ItemStack var0) {
      return var0 == null ? S.d("6vI=", 139090620) : var0.getDisplayName();
   }

   private int defenceCount(Minecraft var1) {
      int var2 = 0;

      for (int var3 = this.bedX - 4; var3 <= this.bedX + 4; var3++) {
         for (int var4 = 4; var4 <= 7; var4++) {
            for (int var5 = this.bedZ - 4; var5 <= this.bedZ + 5; var5++) {
               Block var6 = var1.theWorld.getBlockState(new BlockPos(var3, var4, var5)).getBlock();
               if (var6 == Blocks.end_stone || var6 == Blocks.wool) {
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
      int[] var2 = new int[]{j.placements(), j.sameLookAgain(), j.restored(), j.serverMisses(), j.turnedAfterPlacement()};
      this.line(
         String.format(
            S.d(
               "uBvK5tHhFNfyyc0dEuIFuFMGDhPydY3T6VS9IAYhBDpqPaHENWMrQplGTaPDTDDez60UcPI6gYCUS20k3zJ+8PEHQH7545o+YKyyUPSJUL+pI9Ron8Z+2+k2JkTV10yd6xVd64NWCwc35vXuQoRSzAGxEr6R6UyvMlepsORyercWLIQFP008lhJ1ChgIx/li0zA9xwEnH2QwQ6zCySqg44VO+w6vIANho9C0dytAe7b86Tno",
               -1261439374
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
      EntityPlayerSP var3 = var1.thePlayer;
      Snowy var4 = Snowy.instance;

      try {
         int var5 = Integer.getInteger(S.d("eCCl3p7UImmItvnbDuUgXT2ICvYUHdgd0om8f+JJ", -1298700259), 0);
         if (var5 > 0 && var2 > 1 && var2 < var5) {
            if (var2 == var5 - 1) {
               var3.sendChatMessage(S.d("++/cV2PeCbLW4ZcEE6fIIrYjEmN/vw==", 1281729679));
               this.ladderX = (int)Math.floor(var3.posX) + 10;
               this.bedZ = (int)Math.floor(var3.posZ);
            }

            return false;
         } else {
            if (var2 == 1) {
               var1.gameSettings.pauseOnLostFocus = false;
               var3.sendChatMessage(S.d("Ha/aYHLEQNR3aNLFbnqRktRIZIfX7J6ke34=", -2067885730));
               var3.sendChatMessage(S.d("emiROSulsxkZ7oiqLiQuD2SxX5yyJDYAv78URTwKAEtx8qV+xO4uHjUTSiHKLcnKpAudnNA4RjaXKHrApzI=", -564671058));
               var3.sendChatMessage(S.d("IhlEPsVmEg18mkCP2CUXWBqTQgo9aeRZ9Z01zA==", 336533200));
               var3.sendChatMessage(S.d("VT6TXAKNeqPc/mZZnVSKoCtPNmqKwg==", -109411891));
               var3.sendChatMessage(String.format(S.d("/tyQIYe3q1aMqLB6AkCnJu3qd98E12MDKokl9Q==", -225998944), (int)var3.posX, (int)var3.posZ));
            }

            if (var2 == 10) {
               var4.getStasis().modeProp().set(S.d("mhm9MSjLz0fo+g==", -764190699));
               var4.getStasis().pulseProp().set(20);
               var4.getStasis().enabledProp().set(true);
               KeyBinding.setKeyBindState(var1.gameSettings.keyBindForward.getKeyCode(), true);
               this.stasisX = var3.posX;
            }

            if (var2 == 25) {
               ScreenShotHelper.saveScreenshot(
                  var1.mcDataDir,
                  S.d("LLCEjTJ+YfI91VGUGJqVJxC+6m4brfY9IH/5F9xX8abuJ7uXNUOkZUea", 1342946387),
                  var1.displayWidth,
                  var1.displayHeight,
                  var1.getFramebuffer()
               );
            }

            if (var2 >= 10 && var2 <= 40 && var2 % 3 == 1) {
               this.line(
                  String.format(
                     S.d("Tn9J5j+fP3s5A7yObzIfwGeQsB4LGex45aD6HFeSA/VQ3G5s/6flzYBlQyBlFXgCy/Ii6j6XpkTj/A==", -1663106392),
                     var2 - 10,
                     var3.posX - this.stasisX,
                     Recovered_1h.isFrozen()
                  )
               );
            }

            if (var2 == 41) {
               KeyBinding.setKeyBindState(var1.gameSettings.keyBindForward.getKeyCode(), false);
               var4.getStasis().enabledProp().set(false);
               var4.getStasis().modeProp().set(S.d("0B+8qF+RrnLoBHMbB7d6kdfaAy1kUBzE", -1288848629));
            }

            if (var2 == 45) {
               Profiles var32 = var4.getProfiles();
               int var54 = var4.getClutchAssist().minimumFallProp().getInt();
               this.line(
                  S.d("BxPICEFMx0LbyvRqbNGqxn9tSm4MAGkVtXY=", -796122064)
                     + var32.create(S.d("CszbOZs7jbDEDpyISCIkzYjc", -742804835))
                     + S.d("dDYYB/SCriL8R0+G", 1254205756)
                     + var32.list()
               );
               var4.getClutchAssist().minimumFallProp().set(7);
               this.line(
                  S.d("VLbGg14KmSBnCdfxz37KJ+fVuKZx4dhCVqk=", -1249172998)
                     + var32.load(S.d("+sJuayeGziGvyhAW5z/ETQ5Q", -1379788108))
                     + S.d("OFIVgUGEaV2/hgeT+/w=", -327154805)
                     + var54
                     + S.d("rJ7e7t87tw2vXgpNh15OkkZk", -640855068)
                     + var4.getClutchAssist().minimumFallProp().getInt()
               );
               this.line(
                  S.d("0zoEel7fx3ukR//4uw8V4K7Eh0LylqKLsTmMU78Y", -666697637)
                     + var32.delete(S.d("eVfcQuuJdEK962GGtlyBG9V+", -2016838154))
                     + S.d("nnUxujfoU5fda5Nf", 1928746316)
                     + var32.list()
               );
            }

            if (var2 == 50) {
               var4.getNickHider().nameProp().set(S.d("MtqZgPV6V3AossAtr+OfEg==", 1148238797));
               var4.getNickHider().enabledProp().set(true);
               var4.getNickHider().shownLevelProp().set(250);
               var4.getNickHider().shownFillProp().set(40);
               var3.sendChatMessage(S.d("s1lWmyPCLEy78x3NkEwKusDekl87xw==", -1722039118));
               var3.sendChatMessage(S.d("hs6hR/5O/ObH2UEAFWEJ7GvfGgg=", -38832994));
               Scoreboard var33 = var1.theWorld.getScoreboard();
               ScoreObjective var55 = var33.addScoreObjective(S.d("s4kRCyPHVECMWYUH", -2061321986), IScoreObjectiveCriteria.DUMMY);
               var55.setDisplayName(S.d("GUWsJO6LkY+Y4WWzsfsetYDQRRF+KqH7", 872859845));
               var33.getValueFromObjective(S.d("MdCTxI4AKWOKnTIm8IB5xy4P49ZJRnXiNmKRpZFo9dwAyJhRPK3pkg==", -1322569373), var55).setScorePoints(3);
               var33.getValueFromObjective(S.d("hdz2Iz9CJYqZDpzvf0qmnA==", 1445641114), var55).setScorePoints(2);
               var33.setObjectiveInDisplaySlot(1, var55);
            }

            if (var2 == 53) {
               String var34 = var3.getName();

               for (String var10 : new String[]{
                  var34 + S.d("xv9qqb9TEeQ=", -1804386407),
                  S.d("Bs4SJ7i89jerxLwCTQbf3hLrrJMQGw==", 705678936) + var34 + S.d("MbQS9UgeYBp7H8yx", -1291495888),
                  S.d("Lv2Q4WMAKpiYyzjA7tCR67vCeOU8DrDLnV7DdjQ7mcTiDbtkEVM=", -1678214314),
                  S.d("Doi7grMt0bXUqk6vhAYwRixVkQnHQ7gS7Zh4ny5HbE7Hvqb3fyKyBg==", -2067695348),
                  S.d("O9A84UOErkR2Cg==", 1176045085),
                  S.d("JI9x9/waxWun1+R5cbY=", -433906177),
                  S.d("rfXxXJOVxls9yM+uexOHRNLnknZprA3dOj0=", -1005274071),
                  S.d("A5UJJdr5ul5EXScLxNMCi9xEeRHeI6OVlLzSczGs/0M=", -1645461083),
                  var34 + S.d("w84=", 1659951949)
               }) {
                  this.line(
                     S.d("v+R9sSdlgpk1GB8uDe0=", -1254263584)
                        + var10
                        + S.d("sjYmxcjlG6UXIQNU", 446770706)
                        + Recovered_1z.transform(var10)
                        + S.d("33A=", 1937146293)
                  );
               }

               var3.addChatMessage(
                  new ChatComponentText(
                     S.d("EHZnmCVViZCqMosz16IejYi/byPRjw==", 949738388) + var34 + S.d("7p8ypmYoIep+3T2BSeeGXLWJPUrR2CBPk4Ivx+Zgvk5/adKBs+w=", 262556239)
                  )
               );
               Field var57 = Recovered_1z.class.getDeclaredField(S.d("Xg+oVa8ZIjfFNhcHCreMlQ==", 558118819));
               var57.setAccessible(true);
               Object var74 = var57.get(var4.getNickHider());
               var57.set(var4.getNickHider(), S.d("6bVTEqBYbCz5QP/IzmfvSK6R", 1533002611));
               this.line(
                  S.d(
                        "SEN0HcVvPgqcPKxHos1oHGr/RKyH8V4lp7NAXjQXeRG9izaJKsUuHJw8MV8Ubobe72PP1twct6wSWQJS4Y63ShP2hgEBBI/xl3VUvowF43oQIZBubgOSqCcHvk/9RNbBWyJntz557AQgvw==",
                        1936154923
                     )
                     + Recovered_1z.transform(S.d("hTsjqUzqS30vLjoFKUXXlYpJe4enSYa2zqldc1GB6DZdL1gSnvieqKQUi4obkI9atmGv7ZLtzvY=", 595129269))
                     + S.d("IkQ=", -1745518532)
               );
               var57.set(var4.getNickHider(), var74);
               this.line(
                  S.d("ynEGIH3VdUkowrSWMi6Trdlb", 1901445920) + var3.experienceLevel + S.d("3AeRj9UYxne8duBB8X8pRYVG", -1330361818) + Recovered_1z.hidesLevel()
               );
            }

            if (var2 == 56) {
               ScreenShotHelper.saveScreenshot(
                  var1.mcDataDir,
                  S.d("02d920TDy7KvbmypdkqsKyORAfxI0YAGNhz9fzEf85o9041WxWBdpA==", -99634380),
                  var1.displayWidth,
                  var1.displayHeight,
                  var1.getFramebuffer()
               );
               var4.getNickHider().enabledProp().set(false);
               var1.theWorld.getScoreboard().setObjectiveInDisplaySlot(1, null);
               this.line(
                  S.d("x2kLYrH3Xvm74qC0HqzpW6bLuPRt+OfUFUpwetP5UIxQIfln+/7K16/UlAlnGPmT", -422811268)
                     + var3.experienceLevel
                     + S.d("lwt0j5imkiW7Z40MGVGUeQCbynRdFeYjBmk=", -1280549524)
               );
            }

            if (var2 == 60) {
               Scoreboard var35 = var1.theWorld.getScoreboard();
               ScoreObjective var58 = var35.getObjective(S.d("40NhDZ308loZdKBi", 283463946));
               if (var58 == null) {
                  var58 = var35.addScoreObjective(S.d("eifuU25NOJ4nuX5J", -1098619228), IScoreObjectiveCriteria.DUMMY);
               }

               var58.setDisplayName(S.d("iX5XsCNtqLimMB59y0k=", -1883755531));
               var35.getValueFromObjective(S.d("CHWwfTgWcXt/UMUFIheyuJTrhrsKYjlMapyxWD/s", 1719369752), var58).setScorePoints(1);
               var35.setObjectiveInDisplaySlot(1, var58);
               var4.getAutoLeave().enabledProp().set(true);
               this.chatBefore = chat(var1).size();
               var3.setHealth(4.0F);
            }

            if (var2 == 63) {
               this.line(S.d("BIdexaDycdFyvh5zhYAG+zujv3jJGAjz", 1619122850) + newChat(var1, this.chatBefore));
               var4.getAutoLeave().enabledProp().set(false);
               var1.theWorld.getScoreboard().setObjectiveInDisplaySlot(1, null);
               var3.setHealth(20.0F);
            }

            if (var2 == 65) {
               EntityOtherPlayerMP var36 = new EntityOtherPlayerMP(var1.theWorld, new GameProfile(UUID.randomUUID(), S.d("ZT7/SlI8OUBQfA==", 501129943)));
               var36.setPosition(var3.posX + 2.0, var3.posY, var3.posZ);
               var1.theWorld.addEntityToWorld(-4242, var36);
               int var59 = Block.getStateId(Blocks.stone.getDefaultState());

               for (int var75 = 0; var75 < 4; var75++) {
                  BlockPos var90 = new BlockPos(var3.posX + 2.0, 3.0, var3.posZ + var75);
                  this.breaks.onPacket(new S25PacketBlockBreakAnim(-4242, var90, 0));
                  this.breaks.onPacket(new S28PacketEffect(2001, var90, var59, false));
               }

               this.breaks
                  .process(
                     var1,
                     true,
                     true,
                     new Recovered_28.Flagger() {
                        @Override
                        public void flag(EntityPlayer var1, String var2x, int var3x) {
                           BatchTest.this.flags++;
                           BatchTest.this.line(
                              S.d("ZfNx3DXmR1YGPwI0Iay7RW9mzsuMk0Tg/DB61R4cbQ0=", 256269216)
                                 + var1.getName()
                                 + S.d("tnY=", -184742829)
                                 + var2x
                                 + S.d("7PdTovWPOtBQ1WxGro6cXBnO", 1486578218)
                                 + var3x
                                 + S.d("Nuc=", -1741715325)
                           );
                        }
                     }
                  );
               this.line(S.d("6gkYzNmr/s8czLsnYFiL9/Z8JN6qGlwMF00THH6d+Mf1JQ==", -1454339298) + this.flags);
               var1.theWorld.removeEntityFromWorld(-4242);
            }

            if (var2 == 150) {
               this.chatBefore = chat(var1).size();
               var4.getStatusTracker().enabledProp().set(true);
            }

            if (var2 == 155) {
               this.line(S.d("Q/ci18cZgvIQOuIhMwZJmdxt50x/LJRUvcfy5nvQons=", 1561919707) + newChat(var1, this.chatBefore));
               StatusTracker var37 = var4.getStatusTracker();
               var37.targetsProp().set(new String[]{S.d("2XfobNLmT9lFND06", -1437119214), S.d("aCYwsBiKEJRTExwq", 301055780), S.d("cic0etzlqjQ=", -748071795)});
               Class var60 = Class.forName(
                  S.d(
                     "rNzINDxS9yIjg5i0ssNg7KEfwt45087ik4TNThtqbqMIB/Obtoo/C/7Fx0jYOCqzINUu0M3pLf6VLRXKA6EAeOqZS0yiihT8NiTm1Y6U+jslbkbDKqATzvhrj7+THpQb0TOvOMBXp+/YdDXgqxNRp+QeZba0tA==",
                     -48333174
                  )
               );
               Constructor var76 = var60.getDeclaredConstructor(boolean.class, String.class, String.class, String.class);
               var76.setAccessible(true);
               Field var91 = var37.getClass().getDeclaredField(S.d("uhusB8aVbzFaX5fliTihAw==", -1905245140));
               var91.setAccessible(true);
               Map var100 = (Map)var91.get(var37);
               var100.put(
                  S.d("BFfhL5jaXN2BUp3q", 387028259),
                  var76.newInstance(
                     true,
                     S.d("RocFIogUyhaOXW7120w=", 973217381),
                     S.d("3evkTrYiz/DM9ouwGonBWC50ApWQPs+SH2zyz63SFr7FeQ==", 243904626),
                     S.d("dc3GgrETTNiwAQrWvEok27C/eN0=", -816171262)
                  )
               );
               var100.put(
                  S.d("nibH+AR1Zp41Hf2q", -504563531),
                  var76.newInstance(true, S.d("1rUDzInBP2cp0joJl3I=", 1724840204), S.d("m4Q0ZsQPn/vHAA==", -1400387576), null)
               );
               var100.put(S.d("hTA0835pVd0=", -844668229), var76.newInstance(false, null, null, null));
               Field var11 = var37.getClass().getDeclaredField(S.d("+ou2cVlB", 38349894));
               var11.setAccessible(true);
               var11.set(
                  var37,
                  var76.newInstance(
                     true,
                     S.d("kMwNwj3rT9/FinvbPX4=", 472778785),
                     S.d("fihqZrGpptFYAiKSr/Xt6RguOOv/oEcSSBXhAmvqXmmMkw==", -1067267900),
                     S.d("t+rPLMUAXQ0HWT3llHBqckJwgFA=", -635171158)
                  )
               );
               Field var12 = var37.getClass().getDeclaredField(S.d("J2lSy5ZX9fgUzaosb+k9mLZE", -649472683));
               var12.setAccessible(true);
               var12.set(var37, System.currentTimeMillis() - 7000L);
               var37.showHudProp().set(true);
               var37.hudScaleProp().set(150);
               var37.intervalProp().set(300);
            }

            if (var2 == 160) {
               ScreenShotHelper.saveScreenshot(
                  var1.mcDataDir,
                  S.d("LVFkvDj2HROnYnMF2tQSQl4DGoAJQ6gEBQYSk/NikcsCC1vaQ+8W3ErGXNg=", -1188481363),
                  var1.displayWidth,
                  var1.displayHeight,
                  var1.getFramebuffer()
               );
               var4.getStatusTracker().enabledProp().set(false);
               var4.getStatusTracker().targetsProp().set(new String[0]);
               var4.getStatusTracker().hudScaleProp().set(100);
            }

            if (var2 == 165) {
               Profiles var38 = var4.getProfiles();
               this.line(
                  S.d("9cQ/XHA87qnZrEpmU3zhkVhv+fiHhhvUcj8COn0+aHQ=", 1444018761)
                     + var38.create(S.d("XINloHxMEhhXAQaaNCGRpw==", 1863548316))
                     + S.d("1DQHY6xuj/CU5gLX", 178599220)
                     + var38.list()
               );
               this.line(
                  S.d("Z3Mhg7ffvLr2wblaa+BSlfj6qLfEAEXtugHQri69PZE=", -1537049961)
                     + var38.rename(S.d("YrGgJmcw0DOtr92VwG6iGg==", 777836744), S.d("cdJNlWgyiVdTcls/QfskB7GU", 557457520))
                     + S.d("o5J2+BzcYo6e3GrG", 1071426060)
                     + var38.list()
               );
               var38.setDefault(S.d("u7XFK7oI2AV5ZD67r6No/16X", -1766040739), true);
               this.line(S.d("KNOJcDYY1wNBnbTNaFUIYQ0SOauw8wN5hAMi6Xiy+AZwKQ==", 932325286) + var38.isDefault(S.d("DTgyOOrknwljtAFRnn0sfP/Z", -406856211)));
               var38.keyProp(S.d("iPWPn1UaMvVd9gFhNk3i1p6H", 529382436)).set(66);
               var4.getClutchAssist().minimumFallProp().set(6);
               this.line(
                  S.d("E584qhbQFsC2gtqFcymxE3qS+cZIfPoWZzNeC/F3m3SwDV//XqkchQ==", -310923263)
                     + var38.onKey(66)
                     + S.d("a5+gd5dCK0rnb9N3LPVQCwwEAcj4djNngfZdt7Fh", -238351779)
                     + var4.getClutchAssist().minimumFallProp().getInt()
               );
               StringBuilder var61 = new StringBuilder();
               StringBuilder var77 = new StringBuilder();

               for (Tab var101 : ClickGui.allTabs()) {
                  var77.append(var101.title).append(' ');

                  for (Tab.Module var113 : var101.modules) {
                     if (var113.config || S.d("MxqpHlE1cZhUlvPypsFOyQf2/4jbI1rMan3tDIZ9uE4=", -1085373489).equals(var113.name)) {
                        var61.append(var101.title)
                           .append('/')
                           .append(var113.name)
                           .append(var113.getter != null && var113.getter.get() ? S.d("o+ZCSUtMFpjwuY2rUikDUwSCiKY=", -1318044830) : "")
                           .append(var113.bind != null ? S.d("XbDOiOgX6iadGgIS17g=", 966445120) : "")
                           .append(S.d("lncYKA==", 1087129503));
                     }
                  }
               }

               this.line(
                  S.d("AwI98X3OhEvNoHwg", -2038581981)
                     + var77
                     + S.d("zh5bIG8itVHcnXDnAVjYl4o3F7d++BdUzSy9BIyyu+n47EhJ8OSTIF8ocAhPjPchcE3VPjeW5GURKCFBxrvzxkU10Hq9bKlE", -1109774063)
                     + var61
               );
               this.line(
                  S.d("a3I+0hlrE7QknTsSoq/Edk53t4FUC9X7kypO8z5BntY=", 1325757705)
                     + var38.delete(S.d("iZvLbqf8+XpUJAhdaqSNI4xW", 974527168))
                     + S.d("oVBYVHlBPcZ5W/an", -1327568428)
                     + var38.list()
                     + S.d("SJ23Q4gdHn7WAycTmKmKVcuQ11gCkIpmUiEbqkxp", -974476828)
                     + var38.isDefault(S.d("gusPxV7zklnyKxBmZrG6Xu6z", 332964909))
               );
            }

            if (var2 == 170) {
               var3.sendChatMessage(S.d("rvfSyClBgnBh+rSIJAEE68fDViHZSQ==", 735393620));
               var4.getInvManager().enabledProp().set(true);
               var4.getInvManager().allowManualProp().set(false);
               var4.getInvManager().sortHotbarProp().set(true);

               for (int var39 = 0; var39 < 9; var39++) {
                  var4.getInvManager().slotProp(var39).set(S.d("DjZXDhGyYPE=", 1477530500));
               }

               var4.getInvManager().slotProp(2).set(S.d("lFBCUGpEezKDSw==", -200762310));
               var4.getInvManager().slotProp(4).set(S.d("SJvfJ24X89mG5we9", 672105298));
               var3.inventory.clear();
               var3.sendChatMessage(S.d("f3ap+tOdSxVW5afwy23vdykh", 1601037079));
            }

            if (var2 == 175) {
               var3.sendChatMessage(
                  S.d("5mVDxzdSE4AbTBK771jH+NuAR1xzuV/pFyVd7kOIXvRTQWnid06Ysk64MKpco3HDPdSPhIcyFs6tBIlW3DNy45r6Bo7iNnfL0qyvvdw9iSKOZmKBsY0GoQ==", -1603355744)
               );
               var3.sendChatMessage(
                  S.d(
                     "Uxzvu4UYPMTxFoOcd6QfqW5RDS+xzbBWoL2OZcbLLItk/XowVoCHNfZBQAs3lSXJyxHQmiGMFCcWxZKZrblqFpQmI0CAfeyqTveXeO2+GJOFQkqbxa64du/tsaOC7uYvBpP+bg==",
                     1534291619
                  )
               );
            }

            if (var2 == 180) {
               var1.displayGuiScreen(new GuiInventory(var3));
            }

            if (var2 == 200) {
               this.line(
                  S.d("lzNQ6J1zDm4iAlCOIE+xx6dloVWOLoHpV4VAPEvsErNt68QNBBvTwrTFdbwYRMq0AlEfQ1u95X5IbiWCdyZK74QmqCRXuqfAXcti5CB/EzPWeQitDX4=", 1217617453)
                     + name(var3.inventory.getStackInSlot(2))
                     + S.d("nnpTMKFYXhd+8EOBdro=", 310659597)
                     + name(var3.inventory.getStackInSlot(4))
               );
               var1.displayGuiScreen(null);
               var3.sendChatMessage(S.d("3uWESrckTTGOcCpbHalg/oBV", 106933934));
            }

            if (var2 == 205) {
               var3.sendChatMessage(
                  S.d("okk1D7n6V9cKvMRdNtVV7UQYS8PpjBnA+vf/htNhv2w39IBHKojj8fMqnOP9MdlTmeJZZDWyHd8bsNCCd8tsF5F2o2xnpNX29vGCZsLMU3dPxYn3rNZxcg==", 1299636898)
               );
            }

            if (var2 == 210) {
               var1.displayGuiScreen(new GuiInventory(var3));
            }

            if (var2 == 230) {
               this.line(
                  S.d("U5j1ufUKlf8utUhxj9fFzxRm+ADHxbrHLaJKZq3tgexBfPi7uvn8tDKAJHMWLg+UV5Hz4E6xNIlaZbjiEbfskR4QpB0KjnH/jNoogkfSkEF4yA==", -1611486225)
                     + name(var3.inventory.getStackInSlot(2))
                     + S.d("Pq8jk04tLePLfxAgZGY=", 1240690922)
                     + name(var3.inventory.getStackInSlot(4))
               );
               var1.displayGuiScreen(null);
               var4.getInvManager().enabledProp().set(false);
            }

            if (var2 == 235 || var2 == 404 || var2 == 521 || var2 == 534 || var2 == 621 || var2 == 761) {
               this.wire(
                  var2 == 235
                     ? S.d("iYDtZcgdhVX+PA==", 997624040)
                     : (
                        var2 == 404
                           ? S.d("CELix+SghQl4JeyAz/kJbMX0E/9jesDFOgLROFKnKPElBlisI2sIuw==", -1146329164)
                           : (
                              var2 == 521
                                 ? S.d("G9vCLsR2OUq/rHav2kak6oEOPQAudXGfT7mPNXZSwY7W9VCZ", 1282867200)
                                 : (
                                    var2 == 534
                                       ? S.d("xyQvxq0KDt/YuerADZ4=", -1655281229)
                                       : (
                                          var2 == 621
                                             ? S.d("zrz75VRBzNyYjZcPNbCrIw==", -732547058)
                                             : S.d("LGKdZ1ub9TqOGS+wNXa4GWWHT4ZIwkBofKutGN3OrW3ilEG9TUkr8ooOOqA9SLPLaB0V3Ui5tDpqZ0mxK62hFA==", 483400336)
                                       )
                                 )
                           )
                     )
               );
            }

            if (var2 == 235) {
               var3.sendChatMessage(S.d("9ilt0K2s1I1gZa4sSOsFCRkraUTZsg==", 1994183146));
               var3.sendChatMessage(S.d("Jq0CxHOUmCNE3zxG8Mv6JxKP", -304238940));
               this.bedX = (int)Math.floor(var3.posX) + 40;
               this.bedZ = (int)Math.floor(var3.posZ);
               var3.sendChatMessage(
                  String.format(
                     S.d("h6WtQy1rFNnu4JoloyQvq8YjDwYaLfp0LM/4mK8wxFi5yhk4SfctXZtUzS9nJ7w7Mmc=", 1398982264),
                     this.bedX - 6,
                     this.bedZ - 6,
                     this.bedX + 6,
                     this.bedZ + 6
                  )
               );
               var3.sendChatMessage(String.format(S.d("kr+qYScAPogrswQCxeWO0eoGbuy3GgP9zJ45R3B1LxhMFpFrngXLhEcDWRCgwA==", 625996977), this.bedX, this.bedZ));
               var3.sendChatMessage(
                  String.format(S.d("xzIESh867UKfOXnBuU2RFvwJT2KnOlEAsJD5H7s5yQqQd7CiMUvnfRGvyyqjNQ==", -777301865), this.bedX, this.bedZ + 1)
               );
               var3.sendChatMessage(
                  String.format(S.d("+MeQ4BEF+BlS6g0isTn8jqZd274XF9tX4Pydgsf57MfgsX3+COAbFRaT0c/H/A==", 1382336340), this.bedX + 0.5, this.bedZ + 4.5)
               );
            }

            if (var2 == 245) {
               var3.sendChatMessage(
                  S.d(
                     "067vIuJ/dTJjG8AkSe9viEGTcLWgvaiVE1TYukoNft5pLQMyDnzRC7yWnbPItff4I98bZ7T3IL+z/Vm3U+OeowM0lkAhpeK5q+nEbPjjtxO9H9mBTdDlE6OkcWZ4AABNebU=",
                     -1786313878
                  )
               );
               var3.sendChatMessage(
                  S.d("i3ee5/OGYouNisNTnaFjfCz8kD1KL9CFPWWv4oUEqYQJ8tX3N44xEDW78hC9g4IL7Ih44fNhobafqRRKRyKa1kQsn5eArQX/VpVsSxEnz+P43BKArKxD/g==", -1306529775)
               );
               var4.getBedDefender().modeProp().set(S.d("N3MqXG1xO9a85Kq6qko=", 509195455));
               var4.getBedDefender().styleProp().set(S.d("D01GcRkrjYyhsk/DUy4OG6yVDnbtZfFQBFM=", -346383338));
            }

            if (var2 == 250) {
               var1.gameSettings.thirdPersonView = 1;
               var4.getBedDefender().enabledProp().set(true);
            }

            if (var2 == 262) {
               this.line(
                  S.d(
                        "Aot0gO4+5y1FgnV+e47qkMvmhyQjouhjUQ5hdM3EMWD6cC1dsyAATGwqSx1TdpXGvXoDsv7CNT87SZ0rm8QXC2LKESSbLGbGBu/pRIiir7hqRXJWksjH4M5y/ysQZpPTzPGIhngganbAyQZGP/jE6WejkAY81kHwNqEeold5OsPDPfuYDXM2uaKB",
                        1597758635
                     )
                     + this.defenceCount(var1)
                     + S.d("2yr3SFVQQi2yBHdIdKpnWO4Wt8q2JvwBIYTqWgojwuXvJVJpaJICVDeV", 1539711798)
               );
               var3.sendChatMessage(
                  String.format(S.d("WoX+AjBdzLf9tuFdMXiE4681Z0/BP1VEo+p0Fqun27KyxnRDFP2sj7LsfhQAtXpa8Pc=", -162347365), this.bedX + 0.5, this.bedZ + 1.5)
               );
            }

            if (var2 == 268) {
               this.line(
                  S.d(
                        "szeItWni7obUNf7PwpR+rsbOv7C4yrnW1h5GkyymmVk/1V/GYUPGjZBxSkNvcaPJNS//Fsj0VUIKlQ/oyXBDxeCy62Eh3dqJBCyvQ0VutBuO07VkqT4JyMmktU0UOX1viebFfRCLSaN1XVUpq1b2/G/ZBmdglou/",
                        -45016157
                     )
                     + var1.theWorld.getBlockState(new BlockPos(this.bedX, 4, this.bedZ - 3)).getBlock().getLocalizedName()
                     + S.d("6aGliySIs98nXg==", -1514980008)
                     + var1.theWorld.getBlockState(new BlockPos(this.bedX, 4, this.bedZ - 2)).getBlock().getLocalizedName()
                     + S.d("dAoDKiE0InH0iE7KwbCN6re2pZu2zp0L+dSuAlwPzPw=", 1698568561)
                     + var1.theWorld.getBlockState(new BlockPos(this.bedX, 4, this.bedZ + 3)).getBlock().getLocalizedName()
               );
            }

            if (var2 == 400 || var2 == 585 || var2 == 701 || var2 == 760) {
               this.line(
                  S.d("MVHLIqhmOAwcZjEB", 431917790)
                     + j.placements()
                     + S.d("fDzlb3lAGYlGYuae/Qek0fviohz2nIz8xrk=", -1221650699)
                     + j.turnedAfterPlacement()
                     + S.d(
                        "0xvHcC6PEERfY8AgyBRQkwmy3fil9C4zo2ix0cyv7TADloEx2Rv06EMNUVzb7T9fkoO3ieS4jwrv25ShMTJ1qcLm1Ulwyhz1ExgODo0lxO7sN+vWsaLnb8ndjpJyRITT/qDB8ARQ5ARoTHnHx3S2fvse5qhdX+SKFAuH7y0IUNA5hePlEcI=",
                        735151605
                     )
                     + j.serverMisses()
                     + S.d(
                        "DexCeZO/oWkwCd/M3tXgeCsWESlxsRBy2RmeiQL5eDrrlOmWlQEqME+NeGuC6eIocehf8rnIyhzM3nbvTX4XpQDnAL57uUkwd3lsqTzn4Srb2YA373kkPfFNBbd6ng==",
                        -1098716315
                     )
               );
            }

            if (var2 == 330 || var2 == 400) {
               this.line(
                  S.d("IYJGz+Kpt3qffvthIDSxH3BeRi2rVs6HIyds4G3cOd6FyU2u4lEjrRIwHv5YDg==", -1476048155)
                     + var2
                     + S.d("JQJJZg==", -1555466379)
                     + this.defenceCount(var1)
                     + S.d("3ymeYOVheQ8Es2Tk6E0JTcPNJ2B6xntBw/8cGCVb", 1908273604)
                     + var4.getBedDefender().enabledProp().getBoolean()
                     + S.d("JFE=", 25418694)
               );
            }

            if (var2 == 290) {
            }

            if (var2 == 288 || var2 == 308 || var2 == 368) {
               ScreenShotHelper.saveScreenshot(
                  var1.mcDataDir,
                  S.d("XIQlbv2ZYoNSA87fKGJ5lTupmEYcoZqEVaEJ5J2z5V0=", 360606764) + var2 + S.d("Evx4v1jCiw4=", -1890110633),
                  var1.displayWidth,
                  var1.displayHeight,
                  var1.getFramebuffer()
               );
               this.line(
                  String.format(
                     S.d(
                        "WrTh8j6MxBuWePdMQ00ueM3FcwsSUrKzjV0HCFsLAwNtwKyf/QPmgn7w1Kn9/hVgFWrQTjqOIblpeV6eMV38biHDFbXsggBSc3fpfLxsWUDkU7GM6COlalNxABk=",
                        -1451000486
                     ),
                     var2,
                     var3.posX - this.bedX,
                     var3.posY,
                     var3.posZ - this.bedZ,
                     this.defenceCount(var1)
                  )
               );
            }

            if (var2 == 310) {
               var3.sendChatMessage(
                  String.format(S.d("11sfPY7xSznAVGmYeznDD0Ufqo809VXl9O1NGyRex6GqzcpqGT1rGHzr42bOOHl+MoY=", 306150498), this.bedX + 0.5, this.bedZ + 2.5)
               );
            }

            if (var2 == 330) {
               var3.sendChatMessage(
                  String.format(S.d("FWTvk3bOexEpNocHl+lor51l8cETJnAWQ4OvlhH22pDyDIKlhAO/pl1CECuUzeDCkLE=", 1374735108), this.bedX + 0.5, this.bedZ + 3.5)
               );
            }

            if (var2 == 350) {
               var3.sendChatMessage(
                  String.format(S.d("Rp0jHMi0yMqgGX5QlcfSQyPm9rTUP38ErjZNcn1h2RVbAuAfqk2cxmGYQcmetNdUlpk=", -125459387), this.bedX + 0.5, this.bedZ + 4.5)
               );
            }

            if (var2 == 289) {
               this.line(
                  S.d(
                        "bTgVGqD4O1aC8udt6WHWnWVacDIMMP3KbjHTN2s5XmD36rj6x6LjgtRrL7D3bhyN4f/E1fGcjQ93e3Wf/4HfN4T7W6WAQWvYM8JvV1O0BrCCH/qxfdf8NRbDtvKUvx/dapHtWan61bQ94jrKLk4r63GpwwGjYEcsFbfoqgx39Lfsfh58tDUzdb0IKhqPGiSc0gga7K2/",
                        415310446
                     )
                     + var1.theWorld.isAirBlock(new BlockPos(this.bedX, 5, this.bedZ + 2))
                     + S.d("jneHXAhR1pQ=", 201170789)
                     + var1.theWorld.isAirBlock(new BlockPos(this.bedX, 6, this.bedZ + 2))
                     + S.d("DqliTaPybfSvnajlcFMlnmjp8WEktcHlLg4MMedN6FGKn7tew3zq90NpIXD875PKaSl5d6SAUkRxKlLiBO3ZELqKcX0F1Famj/WsaQ==", 1001491586)
                     + var1.theWorld.getBlockState(new BlockPos(this.bedX, 4, this.bedZ - 3)).getBlock().getLocalizedName()
               );
            }

            if (var2 == 290 || var2 == 360) {
               this.line(
                  S.d("mAX1iWcs47CGsd1oG3kXAFkzGtXqNJj+1iPCUXd63PtkyKoxCbENYrS47ylf9g==", -450288582)
                     + var2
                     + S.d("bEmmwg==", -805208844)
                     + this.defenceCount(var1)
                     + S.d("SR7gtHPhPNg=", -1772054312)
                     + String.format(
                        S.d("UpEw9j072oZdnYb3cTW92T00VTQYHOwpPonLYdTiuP97lNIKjZhp5Cocml2imeNtMCG+id/DDsY=", 914987962),
                        var3.posX,
                        var3.posY,
                        var3.posZ,
                        this.bedX,
                        this.bedZ
                     )
               );
            }

            if (var2 == 401) {
               this.line(
                  S.d(
                        "l8OXa92fmYN5oMyqk5lZ+0w5CCQTxy+B0xoSZ4r17h3v0LSM+mfPZIwNjWGvcgphlZQsm6pR0r87XNYdVSAzLYLUIPaY3WrrakzVJ3YvBUSQHjjdH7NHvhWVjylD00mmeneD3YU6ncx1eDQisX/3it+ERFbwtDyI",
                        -689957712
                     )
                     + var1.theWorld.getBlockState(new BlockPos(this.bedX, 4, this.bedZ - 3)).getBlock().getLocalizedName()
                     + S.d("RTwYMJV4sVkBRg9UE6eWdFQUrRoCLwPBiyp1GdWyteTmxlaxUguLqA==", 155135338)
                     + var1.theWorld.getBlockState(new BlockPos(this.bedX, 4, this.bedZ + 4)).getBlock().getLocalizedName()
                     + S.d("yixj1DXZOOU8IVRt", -1853189014)
                     + var1.theWorld.getBlockState(new BlockPos(this.bedX, 4, this.bedZ + 3)).getBlock().getLocalizedName()
                     + S.d("UhY=", 190400045)
               );
               ScreenShotHelper.saveScreenshot(
                  var1.mcDataDir,
                  S.d("2M+tuds61b9pg1FxTiPFy0+ban2nYObyM3pzbHcjOrBr3pOB084=", -725830658),
                  var1.displayWidth,
                  var1.displayHeight,
                  var1.getFramebuffer()
               );
            }

            if (var2 == 404) {
               var1.gameSettings.thirdPersonView = 0;
            }

            if (var2 == 405) {
               var4.getBedDefender().enabledProp().set(false);
               this.bedX += 20;
               var3.sendChatMessage(
                  String.format(
                     S.d("LMqMBjHrbLx9XVZ7sNJs639JY7jCZYoAx0AHjavDeEzjxZdYcvJZTaDkQexDMujpoCk=", -2120446864),
                     this.bedX - 6,
                     this.bedZ - 6,
                     this.bedX + 6,
                     this.bedZ + 6
                  )
               );
               var3.sendChatMessage(String.format(S.d("RFaSgmZCwV/Rvqbs9K+sKUD+RTtrCweF/Rtz9C00rTPx4ftghUJQZA+LGtnbUg==", 958137203), this.bedX, this.bedZ));
               var3.sendChatMessage(
                  String.format(S.d("BaGRLrmljTrOezURXl/9dY+qejyup5VkdVSelvmcpzh7iJvEloFdumMermRO5g==", 1223994239), this.bedX, this.bedZ + 1)
               );
               var3.sendChatMessage(
                  String.format(S.d("GkCKHPFFhdZknQPkTKDxv/7Bi3V0X1ROAHzlKxMUvRYJiThc03NV8JGJJE0WqdIl1AY=", -949197574), this.bedX + 0.5, this.bedZ + 0.5)
               );
               var4.getBedDefender().modeProp().set(S.d("8Udza8Z4Uhr3kg==", 1135248286));
            }

            if (var2 == 415) {
               var4.getBedDefender().enabledProp().set(true);
            }

            if (var2 == 430) {
               Field var40 = var4.getBedDefender().getClass().getDeclaredField(S.d("YsL7b+RzmNFUWMo0QnrQk7iTNaA=", -1499699403));
               var40.setAccessible(true);
               Field var62 = var4.getBedDefender().getClass().getDeclaredField(S.d("hXrPnDChA+SOzwjXELM=", 1596650604));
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
                     .append(S.d("2HegAQ==", -1214690075));
               }

               this.line(S.d("hxOTZO9jeiNuF3crnUplh3uuLAqiUPnJuZVz0571vjAzPmTISpZolFDISMoyeDnwVMTPoCeH/mEYcCKEokUuO2ZyT2IzvznfTGUNiw==", 822321041) + var93);
               this.line(
                  String.format(
                        S.d(
                           "hRrGElpU4QeN/dYUYLHZ01G6xEMjeg1RXV18+UiG5pRhqfRoFLfGtDNC9ZNq0fr4s0qtiPsebvWyS5niOWMA8AOYqPKzMO4gYiyLiofhBvmdhdsKFr8o9LQGlbnIyyIr",
                           -1120994460
                        ),
                        var3.posX,
                        var3.posY,
                        var3.posZ,
                        var3.posY + var3.getEyeHeight(),
                        var3.rotationYaw
                     )
                     + S.d("qeA=", -174750467)
               );
            }

            if (var2 == 520) {
               this.line(
                  S.d("c8onKeMkavaoGuRctx6NJu4T2OwJFCEBSEwHXQjJT7VNRuG9rp8ZzA==", 1261267848)
                     + this.defenceCount(var1)
                     + S.d("vpA5IGz3z3j2sTGDwmmJH80fcIZXvwDfNjnxg4i4", 415084359)
                     + var4.getBedDefender().enabledProp().getBoolean()
                     + S.d("qlQ=", -2037840664)
               );
               var4.getBedDefender().enabledProp().set(false);
            }

            if (var2 == 522) {
               Method var41 = Recovered_2r.class.getDeclaredMethod(S.d("gKyDurZEty/vDHQj10GnBQ==", 1609276918), List.class, List.class);
               var41.setAccessible(true);
               ArrayList var63 = new ArrayList();
               ArrayList var79 = new ArrayList();

               for (int var94 = 0; var94 < 21; var94++) {
                  var63.add(S.d("D4rkpL3YlZI=", -554921574) + var94);
                  var79.add(var94 % 3 == 0 ? S.d("hDjlOBVax+MhcQ==", -846887764) + var94 : S.d("487YpDCX2Yg=", 1815595232) + (20 - var94));
               }

               var79.set(5, "");
               this.line(S.d("wucV1B5cfYG7vAcMF+G50t61mqdokUsH", 208282002) + var41.invoke(null, var63, var79));
            }

            if (var2 == 526) {
               Field var42 = var4.getBuildLimit().getClass().getDeclaredField(S.d("HYcAhiqOu9bus2ft", 827119972));
               var42.setAccessible(true);
               var42.set(var4.getBuildLimit(), null);
               this.line(S.d("Y4Fqj5P3gzbPu45bINO31HIm24bE24QwqFyEicRRLhe5NEWNWDzGXwHFlUJWOBDUUHz53+9q", -815945100) + var4.getBuildLimit().hudLines(false));
            }

            if (var2 == 528) {
               Scoreboard var43 = var1.theWorld.getScoreboard();
               ScoreObjective var64 = var43.addScoreObjective(S.d("bCalH4xT0r57qqPb", 1285582826), IScoreObjectiveCriteria.DUMMY);
               var64.setDisplayName(S.d("H4Dhean798SK0O1LJEL11TR3ngI=", -710512783));
               var43.getValueFromObjective(S.d("3t+kUNZuQ5S7mkI8LW/RgxQvz+Z/FGiLfgcCJx/Qc8A=", 130778535), var64).setScorePoints(5);
               var43.getValueFromObjective(S.d("2qvgvEbXFLGycFUzDiXpIq17iInLCAaI", 590488363), var64).setScorePoints(4);
               var43.setObjectiveInDisplaySlot(1, var64);
               Method var80 = Recovered_3b.class.getDeclaredMethod(S.d("nik2i7OyMOkwUaKDZPSXyQ==", -2130421343));
               var80.setAccessible(true);
               this.line(S.d("PwEnRu8rv2d8FBzDvRSKRmhkIovK5Dq+yXno0EZLUKsdtmAkbGksWh2b", -350319663) + var80.invoke(null));
               var43.setObjectiveInDisplaySlot(1, null);
            }

            if (var2 == 530) {
               v var44 = var4.getVelocity();
               Field var65 = var44.getClass().getDeclaredField(S.d("gKpNvnojGcL0xyyOVnFXYkuT40drvkmkYgqyFA==", -210343235));
               var65.setAccessible(true);
               Property var81 = (Property)var65.get(var44);
               boolean var95 = var81.getBoolean();
               var81.set(true);
               Method var103 = var44.getClass().getDeclaredMethod(S.d("+bWjpOv+E9iQIM9W", -1694464631), Minecraft.class, EntityPlayerSP.class);
               var103.setAccessible(true);
               String var109 = (String)var103.invoke(var44, var1, var3);
               EntityArrow var115 = new EntityArrow(var1.theWorld, var3.posX + 2.0, var3.posY + 1.0, var3.posZ);
               var115.motionX = -1.0;
               var1.theWorld.addEntityToWorld(-4343, var115);
               String var13 = (String)var103.invoke(var44, var1, var3);
               var1.theWorld.removeEntityFromWorld(-4343);
               var81.set(var95);
               this.line(
                  S.d("GvpnabyNtmwvgJJzTSha4KPvpEj91IxViMIanPfuYMx+B2qy1kcTNJYL4GRtMp4T9B5OwX85GrQYTnXNHRv2YA==", -1787255706)
                     + var109
                     + S.d("T1utKL1xiqfGKDsnDwO4ieaveDt8rTxZT/S6GNHuO8bAdfqK", -1438120452)
                     + var13
               );
            }

            if (var2 == 535) {
               var4.getBedDefender().enabledProp().set(false);
               var3.sendChatMessage(S.d("Emu69m463nXZovOYCQpyHDPM", 708855293));
               this.blockX = (int)Math.floor(var3.posX) + 30;
               var3.sendChatMessage(
                  String.format(
                     S.d("9S+MRx30g0Y47vtALNhq4Umv4MTiMnV/WD5aUYweQ6bLoBqati/F74vtmlZgaRZ+f+s=", 1836386827),
                     this.blockX - 3,
                     this.bedZ - 3,
                     this.blockX + 3,
                     this.bedZ + 3
                  )
               );
               var3.sendChatMessage(
                  String.format(S.d("epmo0TOG6jdQSHgy1VXU1g1orz66XJIo1QEcjLL6gsvht2Cshl7tn3Ha76lgwQ==", -848827037), this.blockX + 0.8, this.bedZ + 0.25)
               );
               var3.sendChatMessage(
                  String.format(
                     S.d("PBFR3zENgKvFthnfa99TQsrXkhboeRWGQVYMYO9bBuI/vxUWumrOAPOGcq8a1D2z6P3AdrM8", 402805249),
                     this.blockX + 2,
                     this.bedZ,
                     this.blockX + 2,
                     this.bedZ
                  )
               );
            }

            if (var2 == 540) {
               var3.sendChatMessage(
                  S.d("809Snx3Ncsqm4BrTI6yLH64xAoTrA4ayLf0lUWiMGFEZpox8OhPixwotpXW9Mgp3vbzGC5eizqoTYCtLB2bqKcQ8tnCwPwrD+fBSJvPCeIXCxr/pl30I0A==", -1019697309)
               );
            }

            if (var2 == 545) {
               var4.getBlockIn().enabledProp().set(true);
            }

            if (var2 == 565) {
               this.line(
                  String.format(
                     S.d(
                        "eVWiZfVcHllt/RXKR52mdZZfbLJYZa/dtODDjMp9usOzeQlnxklQwgxWl4WiV4qc+tc5wH0J8gNpEl1OJL8w2Po788cnavJ2TltT/PflDRbrMlRWS5VGXEUM5MorApVFlppj++LN1jSyhtaqT9Foww==",
                        -1328390722
                     ),
                     var1.theWorld.getBlockState(new BlockPos(this.blockX, 6, this.bedZ)).getBlock().getLocalizedName(),
                     var1.theWorld.getBlockState(new BlockPos(this.blockX + 1, 6, this.bedZ)).getBlock().getLocalizedName(),
                     var4.getBlockIn().enabledProp().getBoolean()
                  )
               );
            }

            if (var2 > 545 && var2 <= 560) {
               this.line(
                  String.format(
                     S.d(
                        "sBH5tC6JSA4MSzfOuQblRV3WKhLrU6c8pcjBkxA6AOnzPdUvh+Hfy2f9TM19oTMy8OQhZaohVF15DZRpE+kLRIjk4q1aOs+8i71IB8kLT2QNE06mcRhMoKY3C8PMGuq+mk8If4bgPrY=",
                        -215905075
                     ),
                     var2 - 545,
                     var3.posX - Math.floor(var3.posX),
                     var3.posZ - Math.floor(var3.posZ),
                     var3.movementInput.moveForward,
                     var3.movementInput.moveStrafe,
                     blockCount(var1, this.blockX, this.bedZ)
                  )
               );
            }

            if (var2 == 585) {
               this.line(
                  String.format(
                     S.d(
                        "m843tcvhqJfcOP/53A+eu68IBe9S0mSydcNrPYCOLXtMlg/vuQfYUGYJLy3B0DSSreS3R+tJeTHp71RgPvFAj+BtGbVZCtz5g7J+0yDDYGjYaS23X7Fn48EjD5LLjDI2PYc9Qtz+293880zK0LFdciSGilpSgtQMcf5ngU8BuxT934XhUdgoB8/n7e3h/J+G51Rt4VHVqADUt12KzHUA3PJUmCNGndtQYsGyzY085nnWOKwwXxnVGH0in+EDvPC5Zw8keQ==",
                        2003339686
                     ),
                     blockCount(var1, this.blockX, this.bedZ),
                     var1.theWorld.getBlockState(new BlockPos(this.blockX, 6, this.bedZ)).getBlock().getLocalizedName(),
                     var4.getBlockIn().enabledProp().getBoolean(),
                     var3.posX - Math.floor(var3.posX),
                     var3.posZ - Math.floor(var3.posZ)
                  )
               );
               ScreenShotHelper.saveScreenshot(
                  var1.mcDataDir,
                  S.d("eqpFML5A+lVzEnepjWJR81e7fzBTfZ2HXcPoEzEdy2iTojklWP92pTypEMvJYw==", -635022992),
                  var1.displayWidth,
                  var1.displayHeight,
                  var1.getFramebuffer()
               );
               var4.getBlockIn().enabledProp().set(false);
               this.blockX += 10;
               var3.sendChatMessage(
                  String.format(
                     S.d("kWu6EQhd8w/o4rtvaANLeWCxRBQg60Vb42aeVcgiUV6X8drdu+m7XjWwQm/hbv7fPLk=", 1409502813),
                     this.blockX - 3,
                     this.bedZ - 3,
                     this.blockX + 3,
                     this.bedZ + 3
                  )
               );
               var3.sendChatMessage(
                  String.format(S.d("Xioe/2rDNIhbs/vYE85+p898DJXpKozXzkmLtA1TOzsTzTc3QKew3C/ZPN20LA==", 1063899752), this.blockX + 0.5, this.bedZ + 0.5)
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
               var3.sendChatMessage(
                  String.format(
                     S.d("o0gUPTRJ6g6x3MXLwxD/uCh0E1sHxesb6Fdun8YVARiASpx5+Lo7Giyoc5ZOF6PH244=", -1169569636),
                     this.blockX - 1,
                     this.bedZ - 1,
                     this.blockX + 1,
                     this.bedZ + 1
                  )
               );
            }

            if (var2 == 620) {
               this.line(
                  S.d("CcmacLnEp2z6L4nyNeXdJkrogxB+vbBN2goG/PHBIxbTsOGXIGn2z+CcgJiJnEMQx/LboVoD6imShyVx2EM=", -1383255217)
                     + blockCount(var1, this.blockX, this.bedZ)
                     + S.d("OgmEGrYAdiu9zSCTv3Yc8GWpn5OBxnKXprE3irBtHYJaklI/zJycSmMe28QfTQ/6hds=", 387097502)
               );
               this.line(
                  S.d("TSNJzPewdYqNk/EvuVr4xphmSX2vsHJvYGU5iIok4TEJSFvlChyGCn2xYnTh/X9hbPco3uuLHx6qUkDBeF96IJHYCEWGYirwLMOMy0kt9nF+Aw==", 53675600)
                     + newChat(var1, this.chatBefore)
               );
            }

            if (var2 == 625) {
               var4.getBlockIn().enabledProp().set(false);
               var3.sendChatMessage(S.d("BaZE4TeX65o++2b5rK2DN/GEEqJ0PQ==", -1471244300));
               var3.sendChatMessage(S.d("7rAy/fhEXrvSnkyvUhRWduE7", -1894293191));
               this.ladderX = (int)Math.floor(var3.posX) + 20;
               var3.sendChatMessage(
                  String.format(
                     S.d("DA+Hb2KDtlaVeO9Crcw5lEeReUVxS/Krx89XOt9HG/r4vK34pI2k85v0NSpsptIw6WLrKw==", -348735032),
                     this.ladderX - 4,
                     this.bedZ - 4,
                     this.ladderX + 4,
                     this.bedZ + 4
                  )
               );
               var3.sendChatMessage(
                  String.format(
                     S.d("Ynaqr/FCmDgiz/7D4wiDBE+ZdhgkOS5Pn0Vn6fvAi/SZlDnTnLVXm58Tr6q7DveCZk191Fi5Cy8=", -773901835),
                     this.ladderX + 1,
                     this.bedZ,
                     this.ladderX + 1,
                     this.bedZ
                  )
               );
            }

            if (var2 == 630) {
               var3.sendChatMessage(
                  S.d("4rED0iB+wN31KVOYTiJP38VHA80kjEkRjvWIdEEUeUt+ovFkrl3v6dbveHyVhYGKfQR518ftNRx1SJBCYU8G/NJgCEqATXWiIU/cPEQ/EiM9tDqLB0zzlw==", -1085989679)
               );
               var3.sendChatMessage(
                  S.d("UrdobhrgZ5VmwhJM7NOKNMevdS3Bn8ZkIcL3Q9K8MmPsvAQGOeeITa5uAV0j6fhZvP/YVMwde63sW1jTHrUolpGGIoXYNlpC7TIUJfvKjOeXtjOWF6kI2aMVWLs=", -68505831)
               );
               var4.getClutchAssist().ladderProp().set(true);
               var4.getClutchAssist().enabledProp().set(true);
            }

            if (var2 == 635) {
               var3.sendChatMessage(
                  String.format(S.d("aXkkka62qKl5TRWfhabPJSFN7IS5fRoWLq+yp8Q0QOJa/EwUuwpzxDXFp089RgJIGjM=", -10243703), this.ladderX + 0.5, this.bedZ + 0.5)
               );
               var3.setHealth(20.0F);
            }

            if (var2 == 638) {
               var3.motionY = -2.0;
            }

            if (var2 >= 636 && var2 <= 700 && (var2 % 5 == 1 || var2 >= 638 && var2 <= 650)) {
               this.line(
                  String.format(
                     S.d(
                        "ccLSN/3DBdy74DS+CvTzMtHeMfCPNpxW1nmPuLfUWWOQX3OMH1L2gt3PpPd34A1TCdTQwhcM0Tz3ElJuGv189QnP6Rx4++LoPVqOPiLxfiCzATgpqwfmB+ZGHXcSEz9eavfet7X9vdIdgMb2OL+KJZMmu2IFGuzJyOd1fVEqEFJgNXPM5ZFNKnbGvxo7a67NJAdjCn633n+8rOJtTWMybNW9lPikWhq0juuYEw==",
                        568784231
                     ),
                     var2,
                     var3.posY,
                     var3.motionY,
                     var3.isOnLadder(),
                     var3.isSneaking(),
                     var3.getHealth(),
                     name(var3.getHeldItem()),
                     var1.currentScreen == null ? S.d("Img=", 276102751) : var1.currentScreen.getClass().getSimpleName()
                  )
               );
            }

            if (var2 == 701) {
               StringBuilder var45 = new StringBuilder();

               for (int var66 = 4; var66 <= 34; var66++) {
                  for (int var82 = -1; var82 <= 1; var82++) {
                     Block var96 = var1.theWorld.getBlockState(new BlockPos(this.ladderX + var82, var66, this.bedZ)).getBlock();
                     if (var96 == Blocks.ladder || var96 == Blocks.wool) {
                        var45.append(var96 == Blocks.ladder ? S.d("iWkUNd7Q5NT5pZ/c", -823471758) : S.d("oJ4JUapl+EE=", -1708111611))
                           .append('@')
                           .append(var82)
                           .append(',')
                           .append(var66)
                           .append(' ');
                     }
                  }
               }

               this.line(
                  S.d("5m2YZGNnntXtilYkTYW+0nAwmpI8JU/2zTT7/M/b0vUwekK8SK9oMUOu3LU=", 616688851)
                     + var45
                     + String.format(S.d("jyTHYpAyghnrwTe9acidT/WYTaEBrl8r5PnobzRiZTix6Ugs18AixWQt/9Pu2PUY", 125253379), var3.posY, var3.getHealth())
               );
               ScreenShotHelper.saveScreenshot(
                  var1.mcDataDir,
                  S.d("Q9KdTpsh8lMpKdX2/r4U1AFXvgel6upj7EK1a1PdIsaXrPcQzmSzZuRdy6w=", -998102912),
                  var1.displayWidth,
                  var1.displayHeight,
                  var1.getFramebuffer()
               );
            }

            if (var2 == 705) {
               this.ladderX += 12;
               var3.sendChatMessage(
                  String.format(
                     S.d("K+sp3hAJlMyySnAcy2hmuvn2oU+zob9kal4Ta1DgpKJDqtkLPyXbi9Yrz7pPBCHPkGmk5w==", 436646450),
                     this.ladderX - 4,
                     this.bedZ - 4,
                     this.ladderX + 4,
                     this.bedZ + 4
                  )
               );
               var3.sendChatMessage(
                  String.format(
                     S.d("7QiBBu+yg9M/YASYB+qt3jCaCrZFIJyImxUMRRthl+J4WzUusmmT7B4iegvc433dr7eLGmuqBp0=", 699492940),
                     this.ladderX + 2,
                     this.bedZ,
                     this.ladderX + 2,
                     this.bedZ
                  )
               );
            }

            if (var2 == 710) {
               var3.sendChatMessage(
                  String.format(S.d("pX6SCGLSoI/2cfV6jKDI7Avlo0AHChZ5cJq2S1XtCUgBQdMlQDIXE//JRcqVRtbOOA4=", -702724908), this.ladderX + 0.5, this.bedZ + 0.5)
               );
               var3.setHealth(20.0F);
            }

            if (var2 == 760) {
               StringBuilder var46 = new StringBuilder();

               for (int var67 = 4; var67 <= 34; var67++) {
                  for (int var83 = -1; var83 <= 1; var83++) {
                     Block var97 = var1.theWorld.getBlockState(new BlockPos(this.ladderX + var83, var67, this.bedZ)).getBlock();
                     if (var97 == Blocks.ladder || var97 == Blocks.wool) {
                        var46.append(var97 == Blocks.ladder ? S.d("to5HRjnMUvlYCyc4", 1686739357) : S.d("Po/5ED7UHtU=", -94635422))
                           .append('@')
                           .append(var83)
                           .append(',')
                           .append(var67)
                           .append(' ');
                     }
                  }
               }

               this.line(
                  S.d("hPn/nJMRpfeMVOKazJf3FI8NuLy/mHv6d8n3JJvUNi9uMW4cWET7FLaRO3pBeK4Cw/hiCqEG", 1909884879)
                     + var46
                     + String.format(S.d("2lR8GeJwSunPPtf9MP3Qub2+Ua3xdQjX5MZX/FkEP4KlhQmLkovv232JkHsceH2t", -1447662263), var3.posY, var3.getHealth())
               );
               var4.getClutchAssist().enabledProp().set(false);
            }

            if (var2 == 762 && (var3.isDead || var3.getHealth() <= 0.0F)) {
               var3.respawnPlayer();
               var1.displayGuiScreen(null);
            }

            if (var2 == 765) {
               this.ladderX += 12;
               var3.sendChatMessage(
                  String.format(
                     S.d("/F9iEdQGF/lqnaQIuSnEWk0LdesoX+4z+T8URhtrdH01MN7/PHfa12osApSvabvCHm2t6Q==", 1837767398),
                     this.ladderX - 2,
                     this.bedZ - 4,
                     this.ladderX + 20,
                     this.bedZ + 4
                  )
               );
               var3.sendChatMessage(
                  String.format(
                     S.d("XxYBsLJELK3kdHdrurgJC8OGKs/1jRGWdIfcEaoK60YIzG9I+7KxjF04HOKUsIxZAxTATpMaxb6CsA==", 1430116129),
                     this.ladderX - 2,
                     this.bedZ,
                     this.ladderX,
                     this.bedZ
                  )
               );
               var3.sendChatMessage(
                  S.d("3wWHrOdEqees/JTp0c8WVSOKkqCi9w7QW2QcbCvDVDzPT8mYx9gZxysoowKquRWCCs5OzEFXPf5l5rZnC64pWTJXxOHcaT28mwrOUxwHp/4Ag7B93qZmxQ==", 1795741057)
               );
               var4.getClutchAssist().enabledProp().set(true);
            }

            if (var2 == 770) {
               var3.sendChatMessage(
                  String.format(S.d("eXAaj1fDlEez7HLQzTl9aT0O7+ckIMr0h94x6fTVCcL93gcyGHo0SgmaqqPH5KFyrNZmnw==", 934873138), this.ladderX - 1.5, this.bedZ + 0.5)
               );
               var3.setHealth(20.0F);
            }

            if (var2 == 775) {
               KeyBinding.setKeyBindState(var1.gameSettings.keyBindForward.getKeyCode(), true);
               KeyBinding.setKeyBindState(var1.gameSettings.keyBindSprint.getKeyCode(), true);
               var3.setSprinting(true);
            }

            if (var2 == 778) {
               KeyBinding.setKeyBindState(var1.gameSettings.keyBindJump.getKeyCode(), true);
            }

            if (var2 == 780) {
            }

            if (var2 >= 776 && var2 <= 805) {
               Field var47 = Minecraft.class.getDeclaredField(S.d("JOaGs/uHL5v61X2Pj48xl748XlwV62eJcW4lIsPOowMNIDZW95C7UQ==", -2095524578));
               var47.setAccessible(true);
               var47.setInt(var1, 0);
               GameAccess.rightClickMouse(var1);
               boolean var68 = var47.getInt(var1) == 4;
               this.line(
                  String.format(
                     S.d(
                        "fmTxd0VKZW2YC1ok3jJ9GSEA0AqYn3r1jBhLB1TcdDGtwh5gfDKoKuwTyWYltAmYr2Sx1/x7/MuTxnmoa0LzYFdOtInevJ2z6ArRVKwWRLrjhwFXen48EHt94H3n0SDLu5mKQj5VhUwoDaIUq3j0tEuSRRv7B5BUdK57MnWteV16lg==",
                        -584061888
                     ),
                     var2,
                     var68 ? S.d("fhen2P+uPhlB+MwZKAq5H5zcHmG9/3W0", -764204998) : S.d("+gDgNIq1M0U=", 901842412),
                     g.isRotating(),
                     InputLock.locked()
                  )
               );
               RotationManager var84 = RotationManager.get();
               if (var2 > 776 && Math.abs(MathHelper.wrapAngleTo180_float(var84.getSentYaw() - this.lastSent)) > 30.0F) {
                  this.snaps++;
               }

               this.lastSent = var84.getSentYaw();
               this.line(
                  String.format(
                     S.d(
                        "QC86yAeXDokaNQ3GNjApp64d+Nx8v+MjO1sq30et5biMqmak6S+aswoY7memJSriUjUWF2mgSLFndvnIgnkK3OH5YqmuPJQQ7/saTuJj1Z610MiXHbl+mWGqCo6IIP9b1OVbGXhXuhxva5W2luZBORY274dPQR+AoHcuitY2HHVU9jFLa493JhLerYpLovzaGwu4Hv1ch6eDJ+RChvAujZ9oq94YoDQvIuzevwNwj/ohj8OMZ/kFcI5tR5bI1d7nfazAG+1yEtFZdPiNZwFeIq8RufBPfm1gXCJ1VJrFa/KGGBFhuIAgIaZIWaqP7rWv4olQ3ez0O4frvhXqMJl/NFcdngA=",
                        -1044840495
                     ),
                     var2,
                     var3.posX - this.ladderX,
                     var3.posY,
                     var3.motionY,
                     var3.motionX,
                     var3.motionZ,
                     var3.rotationYaw,
                     var84.getSentYaw(),
                     var3.movementInput.moveForward,
                     var3.movementInput.moveStrafe,
                     var3.movementInput.jump,
                     var3.isSprinting(),
                     j.serverSprinting(),
                     var3.onGround
                  )
               );
            }

            if (var2 == 806) {
               KeyBinding.setKeyBindState(var1.gameSettings.keyBindJump.getKeyCode(), false);
               this.line(
                  S.d(
                        "2kaHfPwD/UyQZIVLVU0Fu+F+pZNnZirYY9NeoTyvCqAvp85rP6v4YRi4MvhKUw3p2zUf5RcSld3mORvl5Ksdrja/wwg5jTY3o6uWKQ5XroUJj5WDWXl4ZXZtuR6NCz33DXUukzHv+RqF9U46cT1vsP7CmbaE4C2xsp9F6/5rH+bciIjc",
                        -380707023
                     )
                     + this.snaps
                     + S.d("fy6C2zmJryjvcyiL", 206588998)
               );
               this.line(
                  S.d("YNz/BTBsdXs2+SCy0sSMJdBSDlms6DwcZ+YbG2U9Dmn8vL4GmXrkdLOzaYrj4lOGl/ZC2TK5BQo=", 36971727)
                     + j.placements()
                     + S.d("PwESU3kBpFSsTxTNYqLz/s4RAeefRTtJtHA=", -205726788)
                     + j.serverMisses()
                     + S.d(
                        "lv20GTbijH6IueAeBtTf3DqpNOD/KnntWtfZzxPcxbuV2cZtOH9CSU6+4CIXW2rdzeBn+DJabBflnMDV8TqoAWZ9US9PKgijtUtbCvkt/KePvnii7gdyOqugwmtYlQ==",
                        -1505703019
                     )
               );
               StringBuilder var48 = new StringBuilder();

               for (int var69 = this.ladderX - 2; var69 <= this.ladderX + 10; var69++) {
                  for (int var85 = 30; var85 <= 40; var85++) {
                     if (var1.theWorld.getBlockState(new BlockPos(var69, var85, this.bedZ)).getBlock() == Blocks.wool) {
                        var48.append(var69 - this.ladderX).append(',').append(var85).append(' ');
                     }
                  }
               }

               this.line(S.d("SMZnoecvouGAaFYj+9uCOTvPn1pVyrlwP1RjIhODtLR3z5Q1VpCeLL/bHgEsAg==", -747003799) + var48);
               KeyBinding.setKeyBindState(var1.gameSettings.keyBindForward.getKeyCode(), false);
               KeyBinding.setKeyBindState(var1.gameSettings.keyBindSprint.getKeyCode(), false);
               var4.getClutchAssist().enabledProp().set(false);
            }

            if (var2 == 900) {
               var3.sendChatMessage(S.d("NH4iuJyZffxRMm/5xsODnMZ9RA11QA==", -487618069));
               Recovered_10 var49 = var4.getAutoChest();
               Method var70 = null;

               for (Method var110 : var49.getClass().getDeclaredMethods()) {
                  if (var110.getName().equals(S.d("/xS20iauGyl9HHvC", 374435692))) {
                     var70 = var110;
                  }
               }

               var70.setAccessible(true);
               Class var87 = var70.getParameterTypes()[1];
               Item[] var99 = new Item[]{
                  Items.wooden_sword,
                  Items.stone_pickaxe,
                  Items.diamond_pickaxe,
                  Items.golden_axe,
                  Items.iron_axe,
                  Items.shears,
                  Items.compass,
                  Items.stone_sword,
                  Items.emerald,
                  Item.getItemFromBlock(Blocks.wool)
               };

               for (Object var118 : var87.getEnumConstants()) {
                  StringBuilder var14 = new StringBuilder(S.d("7zS27Zq2PuR8xOL8TycngXaUJZ8Ixw==", 1725951251) + var118 + S.d("IUY=", 1310055715));

                  for (Item var18 : var99) {
                     var14.append(' ')
                        .append(var18.getUnlocalizedName().replace(S.d("HFm/Eekkm+1CrQ==", -2056670988), "").replace(S.d("7sbsvLjasXey2A==", 846653988), ""))
                        .append('=')
                        .append(var70.invoke(var49, new ItemStack(var18), var118));
                  }

                  this.line(var14.toString());
               }

               Recovered_3t var106 = var4.getPartyDodge();
               var106.mapsProp()
                  .set(
                     new String[]{
                        S.d("77qlURi/HJQ=", 285577835),
                        S.d("fmjbVxPGw45pethT9CVrTg1HBiw=", 618040374),
                        S.d("kHKQIQIA0PJQVKoYQ9dX/A==", -1024530566),
                        S.d("j7xDB3MRc9On1fUjHxHYwsZxHqM=", -312356605),
                        ""
                     }
                  );
               Method var112 = var106.getClass().getDeclaredMethod(S.d("puYRo08vlpk=", -1163350582));
               var112.setAccessible(true);
               this.line(S.d("Hx7oY/lIYpU3bNf1xKbF1k8UG/CqQa6GQFIam/80vm+N7gyB", -1005128603) + var112.invoke(var106));
               Field var117 = var106.getClass().getDeclaredField(S.d("eDE7Lq1vTjv6284aabZgTt7RYUOY/UrlKJBpBg==", 1934477148));
               var117.setAccessible(true);
               Object var119 = var117.get(var106);
               InventoryBasic var120 = new InventoryBasic(S.d("Gwj9MFylF+4Bo7U9bEZ48Wu8N3Iwi0aURQmPaBHiGrA=", -1394648474), true, 54);
               var120.setInventorySlotContents(10, new ItemStack(Items.paper).setStackDisplayName(S.d("S4yDmG/VtDLrcXoZXofvbA==", 1256494687)));
               var120.setInventorySlotContents(11, new ItemStack(Items.paper).setStackDisplayName(S.d("nX6bcnBFG38V/DPCLrGlCVUZhetbWeAV", -904430211)));
               var120.setInventorySlotContents(12, new ItemStack(Items.paper).setStackDisplayName(S.d("QYtNnBOLrkaSkw2hT5SZzRdZ", 1672242302)));
               var120.setInventorySlotContents(50, new ItemStack(Items.arrow).setStackDisplayName(S.d("RcCU4OiJuag4LTj1cVaD3pwkQgiLMw==", 1897503627)));
               ContainerChest var121 = new ContainerChest(var3.inventory, var120, var3);
               Method var122 = var119.getClass().getDeclaredMethod(S.d("uUfHtA1lX6nufj0HlGFcfXUb0us0YQ==", -1095643347), ContainerChest.class, List.class);
               var122.setAccessible(true);
               List var123 = (List)var112.invoke(var106);
               this.line(
                  S.d("go7SLXshn8z32Q7zcyVGy0w63PX7HfT8b2tk2qB17JYQO835nmU=", 1874645144)
                     + var122.invoke(var119, var121, var123)
                     + S.d("xdy6XmdjlR3GdLIT", 1570120121)
                     + var122.invoke(var119, var121, var123)
                     + S.d("RHk24KBt2nR4nbtl", 733899894)
                     + var122.invoke(var119, var121, var123)
                     + S.d("chCnWy6Nfhcl7BPuQfsHjXRZcP2DDC98rIxkPNXvV6tD5B4i8muCZZ7bv+ds+GTrdSZx9w==", 56878883)
               );
               this.line(
                  S.d("ZjvuZ4QX3AY32o1Nt5bhqOVvlOZyxbCSd+gY0LhAU4OnGWDmwQX7O/QUnGaNXPcGkDikvjh5pWg=", -1846921056)
                     + var122.invoke(var119, var121, Arrays.asList(S.d("9WHQ0LxPCLM=", -958570221)))
               );
               Method var124 = var119.getClass().getDeclaredMethod(S.d("cob+LPkOWdO8KJreOKquXkMj", 525739543), ContainerChest.class, String.class);
               var124.setAccessible(true);
               this.line(
                  S.d("IyjQ21BUT2evjs37MWneUS3A9m7WprJQuucDr+bIW5ltIdumTWiVjkOx/U66l7qlHjEyIg==", -23280023)
                     + var124.invoke(null, var121, S.d("0YZnKGELGBXLIOQTuhz+lb+l", -855439598))
               );
               var106.mapsProp().set(new String[0]);
               Recovered_1k var19 = var4.getTimerWaterBeacon();
               Method var20 = var19.getClass().getDeclaredMethod(S.d("QEFNc80d9KI=", 1961591599));
               var20.setAccessible(true);
               Method var21 = var19.getClass().getDeclaredMethod(S.d("YZO9Tk1khxt857WJGypdPsymkqg=", -825909588), EntityPlayer.class);
               var21.setAccessible(true);
               boolean var22 = (Boolean)var21.invoke(null, var3);
               var3.capabilities.allowFlying = true;
               boolean var23 = (Boolean)var21.invoke(null, var3);
               var3.capabilities.allowFlying = false;
               this.line(
                  S.d("3sOxLUI6grnByWHrwptSvoepbZUC7xPmw0iqpdZQZ0icSyYc", -1248396036)
                     + var20.invoke(var19)
                     + S.d("VjLLxjGxbwg0ivWpl7GnQ6seW9fb42SMfzpf2H7EohdGb5lCV5LnFJV70jQ=", -1030291196)
                     + var4.getTimerWaterBeacon().maxYProp().getInt()
                     + S.d("jH4FKJiDuPInKxsHBqzbyUtVQ+BiDxxkaLQQk7kM", 952953350)
                     + var1.theWorld.getHeight()
                     + S.d("EN0tMGC4On6f89+gz8NnpVLJPIjNfJ9ITSUjTkPspGED0xbiM7XZLsvY", -20379548)
                     + var22
                     + S.d("zbsceoB9wF8oPhz5wgb0Aadv", -911350148)
                     + var23
               );
               var4.getNickHider().originalSkinProp().set(true);
               var4.getNickHider().enabledProp().set(true);
               this.testInfo = new NetworkPlayerInfo(new GameProfile(UUID.randomUUID(), S.d("iEMX3rPK8MthS3fNmj+VKg==", 1325013096)));
               this.otherInfo = new NetworkPlayerInfo(new GameProfile(UUID.randomUUID(), S.d("XVfYctOmFGkF1KGw", -1007815977)));
               this.chatBefore = chat(var1).size();
               var4.getProfiles().create(S.d("6it7LD0d2J9hOtd1t5vVog==", -403990971));
               ClickGui.rebuildForTest();
               StringBuilder var24 = new StringBuilder();

               for (Tab var26 : ClickGui.allTabs()) {
                  if (S.d("9Gg+/Xp5ob8pzy3o", -148654268).equals(var26.title)) {
                     for (Tab.Module var28 : var26.modules) {
                        var24.append(var28.name);
                        if (var28.config) {
                           var24.append(S.d("MTRxE+SbyKUY5BvVLSoMOw==", -641206894));

                           for (Tab.Section var30 : var28.sections) {
                              var24.append(' ').append(var30.title).append('(').append(var30.settings.size()).append(')');
                           }

                           var24.append(']');
                        }

                        var24.append(S.d("hgvGwQ==", 1532566364));
                     }
                  }
               }

               this.line(S.d("OmNTKQQdTN6mfyizPc67O5gt+4G/Y+6N", -1051063474) + var24);
               ModernGui.showPage(S.d("I6T63H6oYi5nbNxX", -1970092357), S.d("eeC6jPp6aGMfw7uxRVo=", 2102924535));
               var1.displayGuiScreen(new ModernGui());
            }

            if (var2 >= 901 && var2 <= 960 && var2 % 5 == 1) {
               this.line(
                  String.format(
                     S.d("mGEjww24hrriLELkUnpeos4rKMSBzNcQRY9Xr5FCvnPxxrSy2NKKrySSgC1ozv27e6wuW9Fl3/38ciVaUbFsMBFs6NgaypZxiM02g2jiMScgbR/Us2BAg5tK", 1603651134),
                     var2,
                     this.testInfo.getLocationSkin(),
                     this.testInfo.getSkinType(),
                     this.otherInfo.getLocationSkin(),
                     var3.getLocationSkin()
                  )
               );
            }

            if (var2 == 912) {
               ScreenShotHelper.saveScreenshot(
                  var1.mcDataDir,
                  S.d("YWnyQwZ4IvvWQPZYKg2xZyWvBO0xZclcpfc0mkC8mZi6JYh0mL4ZL9tLCNs/lw==", 1915525087),
                  var1.displayWidth,
                  var1.displayHeight,
                  var1.getFramebuffer()
               );
               var1.displayGuiScreen(null);
               var4.getProfiles().delete(S.d("46/vD8rGHfykuxdPejAgnQ==", 175680233));
               this.blockX = (int)Math.floor(var3.posX) + 30;
               var3.sendChatMessage(
                  String.format(
                     S.d("akZOaPSw0io6WpA0lbS2BiVPp7s0zBWoTn8GcCLLem3ZhJrlPe2iVfvqCW6WkemInEE=", -164659913),
                     this.blockX - 3,
                     this.bedZ - 3,
                     this.blockX + 3,
                     this.bedZ + 3
                  )
               );
               var3.sendChatMessage(
                  S.d("vgxgliZNT57MUSdOqpxfx2qu2N7yB2FZyVz6nsQndakh18r3sMB/Guu0J7Hgffsbx+D3wJM56wauM7i4a9QbPDKWrzcZZc+0k6D85b9r5x44XN2c72eLfQ==", -1387638071)
               );
            }

            if (var2 == 915) {
               var3.sendChatMessage(
                  String.format(S.d("YVAvNq2he7a3lV7jBw1O9fg03JONem+pRgaeLcK8a9EAo67i5daxzeqaHsy67A==", 1235659097), this.blockX + 0.8, this.bedZ + 0.3)
               );
            }

            if (var2 == 920) {
               var4.getBlockIn().enabledProp().set(true);
            }

            if (var2 >= 920 && var2 <= 950) {
               Method var50 = var4.getBlockIn().getClass().getDeclaredMethod(S.d("fQ8fbLvSk1O4lfpgMSteBw==", -1575028403), Minecraft.class);
               var50.setAccessible(true);
               int[] var71 = (int[])var50.invoke(var4.getBlockIn(), var1);
               if (var2 % 2 == 0) {
                  this.line(
                     String.format(
                        S.d("x6sM8tjq3iRnpjgsXCUi+UW2stH+KgeLB6V9OeO9FNf5VnkUXM5R5Qqee39zs3+1YEJhsMUFzgszo70QnTM=", -523677348),
                        var2,
                        var4.getBlockIn().enabledProp().getBoolean(),
                        var71 == null ? S.d("Rd4=", -306480157) : var71[0] + S.d("asc=", -709783551) + var71[1]
                     )
                  );
               }

               if (var71 != null && var71[0] >= 3 && !this.blockInShot) {
                  this.blockInShot = true;
                  ScreenShotHelper.saveScreenshot(
                     var1.mcDataDir,
                     S.d("x9rHyJ4nk+rc8bhQoB39rHP2vIuFp8cxIc33JPPvkQstfZOvy2YIkR9pzO47HA==", 1259258092),
                     var1.displayWidth,
                     var1.displayHeight,
                     var1.getFramebuffer()
                  );
               }
            }

            if (var2 == 951) {
               var4.getBlockIn().enabledProp().set(false);
               this.line(
                  S.d("tdZ4uXN1Nq7mT0McDpZkXbcD9DLlp+NVcvW+rZBgd9czJdxlMXUGRIKG52GO25cEjiyJNu9JQbp9BnNtG/48qA==", 31441764)
                     + blockCount(var1, this.blockX, this.bedZ)
               );
            }

            if (var2 == 960) {
               this.line(S.d("Vx6FEf5T1lgqKRFm9oiTX+N3yMh88CcfuvWlhEInVCj2Aw==", -244436422) + newChat(var1, this.chatBefore));
               var4.getNickHider().enabledProp().set(false);
               var4.getNickHider().originalSkinProp().set(false);
            }

            if (var2 == 970) {
               var3.sendChatMessage(S.d("lf44P/0Th0h4XAFF8mdGUAociDPLpA==", 599858985));
               var3.sendChatMessage(S.d("0ZSVNDgomZPk19Y5Si3bGMBTYS/vGi2wIS4=", -1351020115));
               this.nukeX = (int)Math.floor(var3.posX) + 20;
               this.nukeZ = (int)Math.floor(var3.posZ);
               var3.sendChatMessage(
                  String.format(
                     S.d("qvr926poTYah8JK500o7sbgAgmPVQJsVmfIKbX34/k5SDv18Dptey8lYeXzdEQLGlcY=", 804465404),
                     this.nukeX - 6,
                     this.nukeZ - 6,
                     this.nukeX + 50,
                     this.nukeZ + 6
                  )
               );
               var3.sendChatMessage(
                  String.format(
                     S.d("+J63pkvBqACzXQPqwG7d4PAp6hZX5R+NNApYYfSVIc//6SykEB3RK4JgBLX2MDy+LFmPwnRU", 1909482940),
                     this.nukeX - 6,
                     this.nukeZ - 6,
                     this.nukeX + 50,
                     this.nukeZ + 6
                  )
               );
               var3.sendChatMessage(String.format(S.d("Z8TXZrZQsYVxQZEwr8IifXo4BnDCdZrXRHG7CCsaM2Kpvoze0jINfJrOzLFsSQ==", 698330001), this.nukeX, this.nukeZ));
               var3.sendChatMessage(
                  S.d(
                     "E7lkN507azT+4gQ+0Y9T8OOlQF1qUd8eWKgfEp9T6yIdYttEtEUGbgJi+L9q8AVQzNXZI3EVdSER21k34ayZ60555zZd22KrFNTKMU+ZxzBXep+hjQGtfNg9i3P6fr0DvyxLTH0EcuSfTRqT",
                     1271932132
                  )
               );
               Recovered_14 var51 = var4.getBedNuker();
               var51.surroundingsProp().set(false);
               var51.whitelistProp().set(false);
               var51.toolCheckProp().set(false);
               var51.rangeProp().set(4.5);
               var51.modeProp().set(S.d("6TbstX4INcFkxr4I1VztAW3v", -60472178));
               var51.showProgressProp().set(true);
               var51.enabledProp().set(false);
               this.nukeAway = false;
               this.nukeBrokeAway = false;
            }

            if (var2 == 973) {
               var3.sendChatMessage(
                  String.format(S.d("BcF8sLfIlVjzKnw4ZlU5qGOI7csB2WUpR/qFZhWAl6t8sPkXaq0VRoDBKENmrg==", 471888460), this.nukeX + 0.5, this.nukeZ - 2.5)
               );
               var3.setHealth(20.0F);
            }

            if (var2 == 976) {
               var3.inventory.currentItem = 0;
               var4.getBedNuker().enabledProp().set(true);
            }

            if (var2 >= 977 && var2 <= 1010) {
               String var52 = Recovered_14.bluetoothState();
               boolean var72 = var1.theWorld.isAirBlock(new BlockPos(this.nukeX, 4, this.nukeZ));
               double var88 = Math.sqrt(var3.getDistanceSq(this.nukeX + 0.5, 4.3, this.nukeZ + 0.5));
               if (var52.startsWith(S.d("em7a/GoAsAZEcQVY", -1550775286)) && !this.nukeAway) {
                  this.nukeAway = true;
                  var3.sendChatMessage(
                     String.format(S.d("H3tinLvJAwkLY90yIL3b7TMC3YqbBHdCHgiLeGG9b4h5lc8nFH1/5jccmHI3Jg==", 1165097772), this.nukeX + 40.5, this.nukeZ + 0.5)
                  );
                  this.line(
                     S.d(
                        "vl1RnsPbFmTi5FmONPgJNOgx0DL6j5oY1dHcbf868KAMZt+Uclhj9O6eaQfFalWpqvSGRNVDkOZE76tZX4d+s4A1jLGwmmoGZKvapPm8A3kcRMERUXS2whPcsTthdyjtzDBCSdMgGQugfskX",
                        -1151673219
                     )
                  );
               }

               if (this.nukeAway && var72 && !this.nukeBrokeAway) {
                  this.nukeBrokeAway = true;
                  this.line(
                     String.format(
                        S.d(
                           "VcOlGpRMYcn87dTIoHfw+eJtxvZT7DxdtJFogag7Ah7fzVk6GGxf6XATsTw3ZHHSl3FBo3F2FqvwODh6MwTV0KyvU48RhHoq8zgJRzDizJaspZxbrANPD6NDkZSc7gjko6CN1ektTWAWaut+51xBfE1RXlQV/quzH4BuuOrS",
                           -2028854350
                        ),
                        var2,
                        var88
                     )
                  );
               }

               if (var2 % 2 == 1 || this.nukeBrokeAway) {
                  this.line(
                     String.format(
                        S.d("l3XcDednFnJjSf/yWdML/n2i1/4GooGXKErYQYf6Cos4gRantDKUalZx96V4SlXHwRpH/naqGiAzvA9RehZICWf2dvUNM+e8", 705855580),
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
                  S.d("4wmBqhg7taTfRodxMp/ja8BD9smUMlkQNbz4YqTGjTolxA==", -1459715207)
                     + var1.theWorld.isAirBlock(new BlockPos(this.nukeX, 4, this.nukeZ))
                     + S.d("7N+dZUOFKlqrdKWcEgc/ECCbwgCNGNrpzhYXV5j94Ig=", -738825553)
                     + this.nukeBrokeAway
                     + S.d("3Lq/I54O", -651459374)
                     + Recovered_14.bluetoothState()
               );
            }

            if (var2 == 1015) {
               var3.sendChatMessage(String.format(S.d("oBgKxygnrvJ8XP+682qg18V+mxR1H1snoJRS/Sac4cKcEnJ8bDH1ZArf3yWgcQ==", -2055757207), this.nukeX, this.nukeZ));
               var3.sendChatMessage(
                  String.format(S.d("l+FttBItpM2a7NfH/j7Gq0muGwMP3TgGicYbN0R4KF0k3I3JHqedLenytl6WOA==", -1979670676), this.nukeX + 40.5, this.nukeZ + 0.5)
               );
               var3.setHealth(20.0F);
            }

            if (var2 >= 1020 && var2 <= 1035 && var2 % 3 == 0) {
               this.line(
                  String.format(
                     S.d("PIasBRLgGLEeB0SJ3UH9kI+1L/Md4Bj4PZqSQ/XpZt9ZyXXCd12TkeyNwHEBsCdyo5msphCs5PqekgzoGk3cqqcBNq8YPgEN1Yodg8JCifMxgQ==", -358456757),
                     var2,
                     var1.theWorld.isAirBlock(new BlockPos(this.nukeX, 4, this.nukeZ)),
                     Recovered_14.bluetoothState()
                  )
               );
            }

            if (var2 == 1036) {
               this.line(
                  S.d(
                        "LRinUflT9WuZ2ia9STHZEZvn14dJr0YXkaAnbaE451zu8eb4ZKtoWX1wdT6ydQ5NEB38B5nnQdT6OVH31hlNaPFK/3NPvX8cKWWTJdoo52n5MrnkOBHhcQUcKfhqeZt8CjpuLlnz7OcV1OeBmYZkQbK5",
                        247655968
                     )
                     + !var1.theWorld.isAirBlock(new BlockPos(this.nukeX, 4, this.nukeZ))
               );
            }

            if (var2 == 1040) {
               var3.sendChatMessage(
                  String.format(S.d("0IOjD3nnaS7aLD4VyufEH5JZl3Eys+OsDKX3V9XibyFqsB91c9gCJ64mQI3IGA==", -1492990575), this.nukeX + 0.5, this.nukeZ - 2.5)
               );
               var3.setHealth(20.0F);
               this.nukeAway = false;
            }

            if (var2 >= 1044 && var2 <= 1060) {
               String var53 = Recovered_14.bluetoothState();
               if (var53.startsWith(S.d("HxEtQor3VqooOhmp", -1607296791)) && !this.nukeAway) {
                  this.nukeAway = true;
                  var3.sendChatMessage(String.format(S.d("+dnWCc7n2T9GZ4MmAVO/ZlpFvKHa7flaoOfc7DxVqgXP9xP7t0jGNlHQ", 357185987), this.nukeX, this.nukeZ));
                  this.line(
                     S.d(
                        "NMCIjr85NA9CsgrsmllzioNY3p56CxPGBz7WqAuakW2NOOKhnDW8HKlBgP93RZhHOCxMdILZuXqZmhGgCAv2elrgAms9FHTY+34RgYkWVUl0dGlyxN+5DyAf54CsCjSQEexVfjSpTlE2DXJH",
                        1328219987
                     )
                  );
               }

               if (var2 % 2 == 0) {
                  this.line(S.d("V6Tki6008THB01jpec0Gs7Fb", 538536024) + var2 + S.d("MD0Z1TiF", 572251366) + var53);
               }
            }

            if (var2 == 1061) {
               this.line(
                  S.d("nK7hyX5PF3tnUZC4PtnBaGY3PU+Y9pIcoFVwW2qq0IU6mZ0Z+ptyDbehLxxsEitvtguGbWIg0shi9v5svBzA829Za5Q=", -1177719020)
                     + Recovered_14.bluetoothState()
               );
               var4.getBedNuker().enabledProp().set(false);
               var4.getBedNuker().modeProp().set(S.d("TuAW1Qbd1N8a3Q==", -533680040));
               ScreenShotHelper.saveScreenshot(
                  var1.mcDataDir,
                  S.d("sEysrFhDPzT9UJWIJEVWJHzWk7jCQiJMIRosl4hXorG6FWVkNtnWTg==", 1192991814),
                  var1.displayWidth,
                  var1.displayHeight,
                  var1.getFramebuffer()
               );
            }

            return var2 >= 1063;
         }
      } catch (Throwable var31) {
         this.line(S.d("qDPOrrj99kpce9eLypy3Fag/09f7Qg==", 2052001669) + var2 + S.d("9ucozQ==", 1508379724) + var31);

         for (StackTraceElement var9 : var31.getStackTrace()) {
            this.line(S.d("HKkDmj9YLLY=", -2133195383) + var9);
         }

         return true;
      }
   }

   void write(Minecraft var1) {
      try {
         Files.write(
            new File(var1.mcDataDir, S.d("LMPwZjklVwIeRHTIlTj55CrD", 1886357518)).toPath(), this.log.toString().getBytes(S.d("sj4qCEIf65GHNQ==", 426560869))
         );
      } catch (IOException var3) {
      }
   }

   private static List<ChatLine> chat(Minecraft var0) {
      try {
         Field var1 = GuiNewChat.class.getDeclaredField(S.d("VDe3aEr6k7OOw8D/63t8T/x6", -1988071348));
         var1.setAccessible(true);
         return (List<ChatLine>)var1.get(var0.ingameGUI.getChatGUI());
      } catch (Exception var2) {
         return Collections.emptyList();
      }
   }

   private static String newChat(Minecraft var0, int var1) {
      List var2 = chat(var0);
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < var2.size() - var1; var4++) {
         var3.append(S.d("AsiFlE9H", 932508446)).append(((ChatLine)var2.get(var4)).getChatComponent().getUnformattedText());
      }

      return var3.length() == 0 ? S.d("3l7y/IOMwYPAkaW6nA6wBtcC", 398485490) : var3.toString();
   }
}
