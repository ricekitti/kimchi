package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.gui.ProgressBar;
import com.snowy.gui.Theme;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Claims;
import com.snowy.util.Conditions;
import com.snowy.util.GameAccess;
import com.snowy.util.PlaceWatch;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockBed.EnumPartType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.EnumFacing.Axis;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public final class Recovered_26 {
   public static final String CAT = S.d("27l4PDI8fyxd9FvOHrVROk1Xf7E62w==", 774229996);
   public static final String LEGIT = S.d("73bhHmjOigGdlA==", -1226603170);
   public static final String BLATANT = S.d("ixFNRd0YS9B9JSXXYAM=", -691822524);
   private static final double REACH = 4.5;
   private static final int BED_RANGE = 8;
   public static final String END_WOOL_LONG = S.d("PBL3ypjW2Z/mp0kxoV2C0Xi2+upqggIFJbg=", -1262264713);
   public static final String WOOD_WOOL = S.d("Uh65HF+tZm8JnQn2HamixrmL", 757684581);
   public static final String END_GLASS = S.d("N4bHwTfubVKkuu/3pBb7gv9p", -1730850694);
   public static final String WOOL = S.d("sVUzCfNhNWs=", -549968469);
   public static final String DYNAMIC = S.d("riKKGF4G8LIBSI8n5T8=", 2057012999);
   private static final Object[][] PAT_END_WOOL_LONG = new Object[][]{
      {S.d("lscfnrIc0WLPcR7kdAmgAEVn", -399333770), 0, 0, -1},
      {S.d("FEXz22egoQ45b8MLbmlI0nOI", -943100804), -1, 0, 2},
      {S.d("00emSlygndYvJa2PxL8UG9Ss", 1271129569), -1, 0, 1},
      {S.d("OMcZ+6K8Fy3uA+FCiJn5DD7A", -1393255248), -1, 0, 0},
      {S.d("dodaz26ZeZj81WwUoXb6HJYt", -1004160120), 0, 0, 3},
      {S.d("Owe3ObdhLE10bW2PC5F0KbpZ", -248137185), 0, 0, 2},
      {S.d("hBykksAky2qfL+xh71tqhS9G", 753899671), 0, 1, 2},
      {S.d("eqQelnyMnQ+tpz+37t1X7QQW", 413103354), 0, 1, 1},
      {S.d("nMA5O/JGotQgGGTxOnpR13sH", 10244336), 0, 1, 0},
      {S.d("UV4jBJx+uUH0KunhmpOAklHl", 2059787805), 1, 0, 2},
      {S.d("HbiJp9vTMIOnliysc83IV/j+", -908801509), 1, 0, 1},
      {S.d("h6CnF2boXLg/OjCjGIljxgmx", 2007887082), 1, 0, 0},
      {S.d("JmuejfX1qQo=", 1597190617), -2, 0, 2},
      {S.d("IBmLD7+x0q4=", 1453445366), -2, 0, 1},
      {S.d("brW/QT3C8fQ=", 513930771), -2, 0, 0},
      {S.d("+/RsIUmyxM8=", -919381570), -1, 1, 2},
      {S.d("G+4W+Rv4tik=", -1626668737), -1, 1, 1},
      {S.d("UT+DnHtWOxg=", -2040435009), -1, 1, 0},
      {S.d("wU6Z00GGjrM=", 1484736885), 0, 2, 2},
      {S.d("YnMhG+TL57w=", 639851685), 0, 2, 1},
      {S.d("4Cxnqdkc9Yk=", 1590910402), 0, 2, 0},
      {S.d("c41m3v3/PE0=", 996880491), 2, 0, 2},
      {S.d("ViqDH488IkI=", 2064030849), 2, 0, 1},
      {S.d("xl78HkgUZ3I=", 82347940), 2, 0, 0},
      {S.d("vzETtKbaIHw=", -163320131), 1, 1, 2},
      {S.d("8rdLVhAMqWk=", -1750158005), 1, 1, 1},
      {S.d("PGmVJxFSib0=", 1156356080), 1, 1, 0},
      {S.d("XatbOPRM1B8=", -255464259), -1, 0, -1},
      {S.d("J6WfIGQrVGs=", 1584443031), 0, 1, -1},
      {S.d("03RGXfDSvUs=", -1312825129), 1, 0, -1},
      {S.d("ejXILZaSHkA=", -1258653331), 0, 0, -2},
      {S.d("6cWEut0aUqU=", 1101003597), -1, 0, 3},
      {S.d("4ewjhzRLSJ0=", -1184364968), 0, 0, 4},
      {S.d("sqV9YsXB/gA=", 610242734), 0, 1, 3},
      {S.d("2H2oDrTsCg4=", 1048259396), 1, 0, 3}
   };
   private static final Object[][] PAT_WOOD_WOOL = new Object[][]{
      {S.d("vKyWaXq4d5XJ0YVF", 1672171445), -1, 0, -1},
      {S.d("AaPl75y5cKD8r+3K", -1990291841), -1, 0, 0},
      {S.d("boBcZfnHwwwZ5bXj", 1993027291), -1, 0, 1},
      {S.d("2ImnYkWwlN58qVUW", 2134221657), -1, 0, 2},
      {S.d("FIfIz3ufK+9XnqJh", 1699109181), 1, 0, -1},
      {S.d("3VVETKzG+f40h4B3", 1200982290), 1, 0, 0},
      {S.d("xq81cq+opHBCifVH", 1358734425), 1, 0, 1},
      {S.d("VfXhuJ3pFAHxTzIZ", -63324838), 1, 0, 2},
      {S.d("taCMucJeu7I22gC/", -1507001804), 0, 0, 2},
      {S.d("9XDRQ4Xjkr5j5H9F", 946235637), 0, 0, 3},
      {S.d("5xJnszkxhNw9XcHX", -1181192231), 0, 0, -2},
      {S.d("k+w4UuuVAvmdvlVe", 1566835768), 0, 0, -1},
      {S.d("fBYcvKHg+BXlaMqz", -461142437), 0, 1, -1},
      {S.d("20LI7WPtfmWEYWQp", 363788927), 0, 1, 0},
      {S.d("mQlwik0oIqOKxeMJ", -1830820671), 0, 1, 1},
      {S.d("eYTQRopKUpVb/RB5", -724558126), 0, 1, 2},
      {S.d("t98xPW1Z3kQ=", 1680393091), -2, 0, 0},
      {S.d("qkpUUZn8EZA=", 1216282954), -2, 0, 1},
      {S.d("Hbf41xVFYVQ=", 2094651000), -1, 1, 0},
      {S.d("fTo9lAWyB3I=", -826747917), -1, 1, 1},
      {S.d("eMTxHI8XxoI=", 1368707187), 0, 2, 0},
      {S.d("1h8AD/Wlmmo=", -677290166), 0, 2, 1},
      {S.d("XiYUZl7TozA=", -45861920), 1, 1, 0},
      {S.d("m+MR+w12PIk=", -624961154), 1, 1, 1},
      {S.d("X6/LK2nQglc=", -1249569264), 2, 0, 0},
      {S.d("qD+iNNQVaDw=", 665327904), 2, 0, 1}
   };
   private static final Object[][] PAT_END_GLASS = new Object[][]{
      {S.d("wSX+OHiudVgNhGDBYX/s/RoH", -435857629), 0, 0, 2},
      {S.d("AcsApzevjl+Z82yJu/gDWGH2", -1735990552), 0, 0, -1},
      {S.d("0RpVc2QaHgthYZxa4GCUWTfR", -1609324873), -2, 0, 0},
      {S.d("q+IUa9DALoiRwzDXPcGltSqF", -71054416), -2, 0, 1},
      {S.d("g+ObrmzdRvFpb9gzVWinruh2", 16518578), -1, 0, 0},
      {S.d("U8lRp7l0OCsdBgb2szZfofEO", -1574526235), -1, 0, 1},
      {S.d("Hml3oDmoSiaP1lHyd1SgSd7c", -1831161875), 2, 0, 0},
      {S.d("8tFc7VybEdx5xNIJD7xNaPe6", 2049206000), 2, 0, 1},
      {S.d("QRhVk1FNvC5YzAMf1wIvYL73", -394683253), 1, 0, 0},
      {S.d("/qSuzne9y4RG4rHdsR1/Aibk", 1051178085), 1, 0, 1},
      {S.d("p0zWdEtpaKVqq7luDN4LcWg1", 2024464954), 0, 1, 0},
      {S.d("37ah4Z8kKSelXeVa0uylQtXL", 69878275), 0, 1, 1},
      {S.d("97/3QRQAbYRdDClwlqNkxnJ07hhnJiOiY9M=", 111232186), 0, 0, 3},
      {S.d("jjctRwT7Gp2NEmSDbHLTM1i+AbY0vhjad8c=", -1871929663), -1, 0, -1},
      {S.d("4VVJ3fNgWcayahRw5PcjNw0wgEMhB80ulMM=", -1603931311), 0, 0, -2},
      {S.d("DZtMuhgaYi1ycwowoJ+y38fftXqlkV86m+U=", -2020877179), 1, 0, -1},
      {S.d("uBzlieC2KZZqK4AIJ7LAoqSCgADciLuV64s=", 530385953), -1, 1, 0},
      {S.d("jeS1K0UoHyhaUoHtLF8cTyknEReZR5tXlqM=", -423925455), -1, 1, 1},
      {S.d("8uhGQj9lV8r3ytaPN+Q4WCbzrel0ErXfLJI=", -1778606476), -1, 0, 2},
      {S.d("xfVsfrCPTEGxn1rbVTtXO7f7YgMJYpd73oY=", 721805608), 0, 1, -1},
      {S.d("NCafDtl7UJpiX2Cqcn3zpBjXPGXrfaPYIYM=", -1286615430), 1, 1, 0},
      {S.d("6+pSePHJuFUuNNcdNitNTPCUhViVC2RCHMY=", 2038985089), 1, 1, 1},
      {S.d("XkZOE76jyjY7eXvwnSR/ohoBtZMIsO3i3A8=", 1520551702), 1, 0, 2},
      {S.d("bu+VT+1Fo4SyFfDaKq+w4ut6QUHz6s172O0=", 1416641919), 0, 2, 0},
      {S.d("QkNlcKDnVrJm2DpcoeP0YoD9rIGEoKUhRi0=", 1462295197), 0, 2, 1},
      {S.d("G2wgtihqXnw0hcOOp6V2mq5bP6ACdAlmAaU=", -1165264380), 0, 1, 2}
   };
   private static final Object[][] PAT_WOOL = new Object[][]{
      {S.d("xwtPrDx0RVo=", 1245356481), 0, 0, -1},
      {S.d("fe7ryX8E4ks=", -2006162663), -1, 0, 0},
      {S.d("OYXQpGTkPEo=", -667049986), -1, 0, 1},
      {S.d("aihK0clW9ds=", 1505960648), 1, 0, 0},
      {S.d("FpyVUYWDo8k=", -97646791), 1, 0, 1},
      {S.d("BAgtmqKcbyM=", 1787692498), 0, 0, 2},
      {S.d("LTWMWBm+AIM=", 890384506), 0, 1, 0},
      {S.d("vN+RJNAifcg=", 1562001931), 0, 1, 1}
   };
   private static final String[] STRONGEST_FIRST = new String[]{
      S.d("gQUuwVGb7R/5G8S4jLwnNiZp", -80521758), S.d("WjoDrLrtnjIqscj9Ls2ndD52HX9ETmKfzc8=", -1591678107), S.d("5LJAAk/AiGG0kvIZTtkgJqcD", 96574034)
   };
   private Object[][] pattern = PAT_END_WOOL_LONG;
   private String outer = S.d("CGfblwbVNPw=", -1812126892);
   private String laying = S.d("UKIQtsKRlBPxsKbWP22USFqwdaan0gZ5eIo=", 1111231620);
   private static Recovered_26 instance;
   private boolean blatantBegun;
   private long lastPlaceMs;
   private List<Integer> legitOrder = new ArrayList<>();
   private final Property enabled;
   private final Property style;
   private final Property mode;
   private final Property swapSpeed;
   private final Property aimSpeed;
   private final Property sneakSpeed;
   private final Property blatantDelay;
   private final Property fov;
   private boolean wasOn;
   private boolean started;
   private BlockPos origin;
   private EnumFacing advance;
   private EnumFacing row;
   private BlockPos head;
   private BlockPos foot;
   private boolean[] done;
   private int active = -1;
   private BlockPos clickPos;
   private EnumFacing clickFace;
   private Vec3 clickVec;
   private boolean pending;
   private BlockPos shown;
   private int swapWait;
   private int aimWait;
   private int sneakWait;
   private boolean sneaking;
   private boolean warned;

   private static Object[][] patternFor(String var0) {
      if (S.d("BLPG97vvDjiBkTlpcSLVR4gf", 1627528543).equals(var0)) {
         return PAT_WOOD_WOOL;
      } else if (S.d("sx4Qx7eJg1SP59RVGbgcldxU", -56165276).equals(var0)) {
         return PAT_END_GLASS;
      } else {
         return S.d("ztbAkeeR2RA=", 273061955).equals(var0) ? PAT_WOOL : PAT_END_WOOL_LONG;
      }
   }

   private String styleFor(EntityPlayerSP var1) {
      String var2 = this.style.getString();
      return S.d("XFWMHVd7DbV+IjXEjzY=", 984229746).equals(var2) ? dynamicStyle(var1) : var2;
   }

   static String dynamicStyle(EntityPlayerSP var0) {
      return dynamicStyle(var0, null);
   }

   private String dynamicStyleAtBed(EntityPlayerSP var1) {
      return dynamicStyle(var1, this);
   }

   private static String dynamicStyle(EntityPlayerSP var0, Recovered_26 var1) {
      if (var0 == null) {
         return S.d("ixYTZ7ELerw=", 1815111539);
      }

      Minecraft var2 = Minecraft.func_71410_x();
      String var3 = null;
      int var4 = -1;

      for (String var8 : STRONGEST_FIRST) {
         Object[][] var9 = patternFor(var8);
         String var10 = (String)var9[0][0];
         String var11 = null;
         int var12 = 0;
         int var13 = 0;

         for (Object[] var17 : var9) {
            if (var1 == null || replaceable(var2, var1.spotOf(var17))) {
               if (var10.equals(var17[0])) {
                  var12++;
               } else {
                  var11 = (String)var17[0];
                  var13++;
               }
            }
         }

         if (hotbarBlocks(var0, var10) >= var12) {
            int var18 = var11 == null ? 0 : Math.min(var13, hotbarBlocks(var0, var11));
            if (var18 >= var13) {
               return var8;
            }

            if (var18 > var4) {
               var3 = var8;
               var4 = var18;
            }
         }
      }

      return var3 != null ? var3 : S.d("EPEIPICoLZg=", -362583756);
   }

   private static int hotbarBlocks(EntityPlayerSP var0, String var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var0.field_71071_by.func_70301_a(var3);
         if (var4 != null
            && var4.field_77994_a > 0
            && var4.func_77973_b() instanceof ItemBlock
            && matchesMaterial(((ItemBlock)var4.func_77973_b()).func_179223_d(), var1)) {
            var2 += var4.field_77994_a;
         }
      }

      return var2;
   }

   private void lay(String var1) {
      this.laying = var1;
      this.pattern = patternFor(var1);
      this.outer = outerFor(var1);
      this.done = new boolean[this.pattern.length];
   }

   private String previewStyle() {
      return this.styleFor(Minecraft.func_71410_x().field_71439_g);
   }

   private static String outerFor(String var0) {
      return S.d("qfco63Ftr39aIxhkQ7E26mwD", 1489064472).equals(var0)
         ? S.d("gJ3KYWxRaCfqvqzdL+MUSkCfSEUpC2/QXHU=", 474930280)
         : S.d("N3XYlWoGfSg=", -613113245);
   }

   public Recovered_26(Configuration var1) {
      instance = this;
      Claims.register(this, 90, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return Recovered_26.this.enabled.getBoolean() && Recovered_26.this.started;
         }
      });
      this.enabled = var1.get(
         S.d("sMtlllqxnE6P590ViVDprID07OvucA==", -1680269446),
         S.d("V6ZU5sr6Gft/ghLQz+Y=", -170109706),
         false,
         S.d(
            "vdCewbM/fWO83CmDfVihSK0h7oCfkvDV9GwayyXTwb1u3N0m3BI1Yq9QPIwZ9D+/cVEHjtw0vkO5yc8k5c1bUpivcqi6PWLcBsorEC4Y950whsV93NVtcmpDc77NB+hCUoTxPfT8xPc0wnOTTQs=",
            2077864309
         )
      );
      this.style = var1.get(
         S.d("xd+vtyEfn7wYBhsRStW2InCqG6Tsaw==", 1667777970),
         S.d("121kjZlcjxc/FQ==", -952919202),
         S.d("dHYfHzLD3LZ0+mld6C+Kf3asMSEbgEYwTE0=", -1633718716),
         S.d(
            "UE8xcbskYZP9VX3010zLhGollfGUzCGu/v0rVOzFqqWLwYieHeSlmRjkSLwsG+XZILTjuRAp8TsMaSOR1G3zMdFpVNozzpO4+9o769h5kMGpyQ3PzZxaq9uThfqIbylpjKwmBwHZYnvU7DI3VQMe7VNCJNAuRPrRHEw4+SPmD2p9NN7RqTCxFPenilQB636AH5QlgsfQ5nepMsSrx9yA9qJ6A2oelctbr/x8umkg/HI2cnCogsG2V8sJcc2gxxpRSlWi4ony/7tS96e3z+qteft7pxLyzsHYLx1PJlpsH7i6CYSDqxP4axVVxbBBZ44bkMrvMjx4eA2yCu/VT4Jh8W7J7/9i1tdVluepopyts+TVOVR6/LU79BqsyxKzyMKmskVrN9iNzy0jmalMOuYwA4rSvPIHLe1zZqIRcMnHb/NJ+CrRHX3nEDm9nFVI/Zlaq6+L9tT0gLAjq35nSvUazUB9qvCMDEPq2xpNJsFZ",
            961787816
         ),
         new String[]{
            S.d("Uju7pjksoL5M7VNze/b2FMhwe++QgjBBHdQ=", 1694994651),
            S.d("okEbbBwAON1qb/6N12HG4sYo", -726679717),
            S.d("XBB6vn7s2SOO2Ga64Vszlx+r", -1397158207),
            S.d("tEikwhDPdNE=", -787339760),
            S.d("WuAcbIZCusRvlK+wiQ4=", 418394346)
         }
      );
      this.mode = var1.get(
         S.d("Sw0jdtIQsgIdj34efez+OcpgYB2a/Q==", -635769057),
         S.d("2AiI5ZnbtWY=", -682271367),
         S.d("rc2q+iJwAyEjug==", -1609097511),
         S.d(
            "HVH/MBijVJklvfOa5M8NJbUZHpDlmwulpMg91bWmEAssq8FPYwiYn7aNpMKjx9hG3UtgWLCqElc1BPlwPkhoWYqYbIGyeKsH2nOgc0pCqUs6dcSuj3SsdQ9p2V5XSBt74e1PHE+rGzkkvTnlG+Yc3Un097o1T7/5fcMlj/Qzu33mTS+E65+mOO2eu0jVLeLhaikbvm1J2+LqnbvM01EPCd0PnNFf2ml82cZQMPlTyr8sGfo+AjMfCsRL4pRxavFhZ9IphgNZ3Zd0996rJbaY+JDx",
            -2031208094
         ),
         new String[]{S.d("WIC2B1EPSqKwww==", -1772725298), S.d("9/x/xgJZkHX7+n1rY0g=", 1861283228)}
      );
      this.swapSpeed = var1.get(
         S.d("EngiGCjfov7DGHb1Y90K9vNkv8CNDQ==", 1896007528),
         S.d("+DwP4eyEs2FOlcVPt/CMaUoGe0k=", -165979777),
         100,
         S.d("5dCFFmkG8/N9jzL/fcjysczlz0XnwAD1fEb8Bfs+8C95gNPrLwEwAQqkk/V60z6H2BM5MO1/sr0s1uh3XuWYvv0A5efHjA7I", -915744162),
         0,
         100
      );
      this.aimSpeed = var1.get(
         S.d("RPyCDYYlkhvhYSeu8JCA/EyZTRC8Eg==", 499808317),
         S.d("9T/YJAkuk15eF1wKEwAmbnBU", -770344749),
         100,
         S.d("Y3R3YDn+GGZIAhhgInw+WvsE63XAvSzkXTryWE6qgXn5A06c1kXHeNm0rCc2bWd8uW9jkJrkAJfEq3KviOjptGCRXeR3PZFkQqTpODqfgcS+JWVOahk=", -968510053),
         0,
         100
      );
      this.sneakSpeed = var1.get(
         S.d("WTNZ4ntOJAnYPheMKi4jhu5F4G096g==", 1288915745),
         S.d("x0Sqq0W5tenWyXdOF4aiWI2+xWNrhA==", -317723050),
         100,
         S.d("fg/C37ZhsTDaPftU+jYZxQyiRtnB3NIN6HFHh6adck/dVnJj/hJbyT9oCWu+twX/y7DR1T7C/duVna7c6PhdLALJ4k19tXknfJi2+A==", -616561773),
         0,
         100
      );
      this.blatantDelay = var1.get(
         S.d("JLsvirCW9Betbo7F+8vlxmjsS6cSXg==", -476024109),
         S.d("4mF4B4Kn0Q1kqqhVcRXJ8TifbzSBJVgra0k=", -431135069),
         0,
         S.d("HBwZ/6FTLAeB52YxoT7lIrvtDDfusNtTAuUwETtoOxvl8iBjmyKGe771/4cKJdG3wQE=", 1262233359),
         0,
         1000
      );
      this.fov = var1.get(
         S.d("e4LlzkxN9OVW5gEk5+jaMhubXZAIKQ==", -1387791752),
         S.d("n2wzRWLC", 897505514),
         360,
         S.d(
            "hDtOPcWawnNN+Dev5/YZHosrU4HenPtstcrWuLyrcOxCcrCRPJWD9ibqM+YdphJj6Wr5W6mstwYq6zpJVtjNQrSwsvQdL1JuxkvbL6jYoueJ82BhBejikCA8F6F2sW/FmUsgRtbj/TMkz3eDRWeMlzpWGcIxrpRJWGmGI7b2BUlYCHAQcxu2hQPML9QGVw83UIX15jfn204=",
            -2077621323
         ),
         0,
         360
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property styleProp() {
      return this.style;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property swapSpeedProp() {
      return this.swapSpeed;
   }

   public Property aimSpeedProp() {
      return this.aimSpeed;
   }

   public Property sneakSpeedProp() {
      return this.sneakSpeed;
   }

   public Property blatantDelayProp() {
      return this.blatantDelay;
   }

   public Property fovProp() {
      return this.fov;
   }

   public int placedCount() {
      if (this.started && this.done != null) {
         int var1 = 0;

         for (boolean var5 : this.done) {
            if (var5) {
               var1++;
            }
         }

         return var1;
      } else {
         return 0;
      }
   }

   public Object[][] previewPattern() {
      return patternFor(this.previewStyle());
   }

   public List<Integer> previewOrder() {
      String var1 = this.previewStyle();
      Object[][] var2 = patternFor(var1);
      if (!this.blatant()) {
         return legitOrder(var2, outerFor(var1), var1, -2.5);
      }

      final Object[][] var3 = var2;
      ArrayList var4 = new ArrayList();

      for (int var5 = 0; var5 < var3.length; var5++) {
         var4.add(var5);
      }

      Collections.sort(var4, new Comparator<Integer>() {
         public int compare(Integer var1, Integer var2x) {
            int var3x = Integer.compare((Integer)var3[var2x][3], (Integer)var3[var1][3]);
            return var3x != 0 ? var3x : Double.compare(Recovered_26.fromBed(var3[var2x]), Recovered_26.fromBed(var3[var1]));
         }
      });
      ArrayList var10 = new ArrayList();
      boolean[] var6 = new boolean[var3.length];

      while (var10.size() < var3.length) {
         int var7 = -1;

         for (int var9 : var4) {
            if (!var6[var9] && !openUnder(var3, var6, var9)) {
               var7 = var9;
               break;
            }
         }

         if (var7 < 0) {
            break;
         }

         var6[var7] = true;
         var10.add(var7);
      }

      return var10;
   }

   private static double fromBed(Object[] var0) {
      double var1 = ((Integer)var0[1]).intValue();
      double var3 = ((Integer)var0[2]).intValue() + 0.5 - 1.62;
      double var5 = (Integer)var0[3] - 1;
      return var1 * var1 + var3 * var3 + var5 * var5;
   }

   private static boolean openUnder(Object[][] var0, boolean[] var1, int var2) {
      for (int var3 = 0; var3 < var0.length; var3++) {
         if (!var1[var3] && var0[var3][1].equals(var0[var2][1]) && var0[var3][3].equals(var0[var2][3]) && (Integer)var0[var3][2] == (Integer)var0[var2][2] - 1) {
            return true;
         }
      }

      return false;
   }

   private boolean blatant() {
      return S.d("tjLEQEYzd16XhvFLaP8=", -878006721).equals(this.mode.getString());
   }

   public static boolean working() {
      Recovered_26 var0 = instance;
      return var0 != null && var0.enabled.getBoolean() && var0.started;
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.field_71439_g && var2.field_71441_e != null) {
         boolean var3 = this.enabled.getBoolean();
         if (var3 != this.wasOn) {
            this.wasOn = var3;
            this.reset(var2);
         }

         if (var3) {
            if (var2.field_71462_r == null) {
               this.pending = false;
               float[] var4 = this.plan(var2);
               if (var4 != null && !Float.isNaN(var4[0]) && RotationManager.get().aim(this, 90, var4[0], var4[1], true)) {
                  t.ensurePlaced();
                  if (this.pending) {
                     this.pending = false;
                     if (!this.blatant() || System.currentTimeMillis() - this.lastPlaceMs >= this.blatantDelay.getInt(0)) {
                        RotationManager.get().notePlacing();
                        if (this.place(var2)) {
                           this.lastPlaceMs = System.currentTimeMillis();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void reset(Minecraft var1) {
      this.releaseSneak();
      this.started = false;
      this.origin = null;
      this.blatantBegun = false;
      this.head = null;
      this.lay(this.styleFor(var1.field_71439_g));
      this.active = -1;
      this.pending = false;
      this.shown = null;
      this.swapWait = 0;
      this.aimWait = 0;
      this.sneakWait = 0;
      this.warned = false;
   }

   private boolean place(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      ItemStack var3 = var2.func_70694_bm();
      if (var3 != null && this.clickPos != null) {
         MovingObjectPosition var4 = trace(var1, RotationManager.get().getYaw(), RotationManager.get().getPitch());
         if (var4 != null
            && var4.field_72313_a == MovingObjectType.BLOCK
            && var4.func_178782_a().equals(this.clickPos)
            && var4.field_178784_b == this.clickFace) {
            this.clickVec = var4.field_72307_f;
            if (var1.field_71442_b.func_178890_a(var2, var1.field_71441_e, var3, this.clickPos, this.clickFace, this.clickVec)) {
               PlaceWatch.placed(S.d("p1lNBGIcxwTORpmUO7Ze52ZvijTaE4yA", 965029484), this.clickPos.func_177972_a(this.clickFace));
               var2.func_71038_i();
               this.active = -1;
               this.releaseSneak();
               if (this.complete()) {
                  this.finish(S.d("fWSMnbzqRM7HGVmMiB36VHfW2LYk3gcRuq+88Q==", 1611868873));
               }

               return true;
            } else {
               return false;
            }
         } else {
            PlaceWatch.missed(S.d("E65XT9+BXtd6kGfJVFdCTnEV6czlLNk4", -1460586276));
            return false;
         }
      } else {
         return false;
      }
   }

   private float[] plan(Minecraft var1) {
      if (!this.started) {
         if (!this.findBed(var1)) {
            this.shown = null;
            if (!this.warned) {
               this.warned = true;
               Conditions.message(
                  S.d("3jatXMR5acdvzaux2wliZSDV80MvZr0g", -1816430798),
                  S.d("Pd91n1k+WTse1B7j7fWEBIaaRPkI6jautb4VEwh/K1ODxNUyQefEbp0OqS7PS/JU5is=", -1099098085)
               );
            }

            return null;
         }

         this.started = true;
         if (S.d("aqaAMQAdYy07gGxJm90=", 97039126).equals(this.style.getString())) {
            this.lay(this.dynamicStyleAtBed(var1.field_71439_g));
            Conditions.message(S.d("dMwVBKGCujNKXJFFK77qg+vPOCGbYdEj", 768576129), S.d("uNgkdtrTJGKDALExWoIKj4jTzndxB05Jwn8=", -1355253844) + this.laying);
         }

         this.legitOrder = this.legitOrder(var1.field_71439_g);
      }

      for (int var2 = 0; var2 < this.pattern.length; var2++) {
         if (!this.done[var2] && !replaceable(var1, this.target(var2))) {
            this.done[var2] = true;
         }
      }

      if (this.active >= 0 && this.done[this.active]) {
         this.active = -1;
         this.releaseSneak();
      }

      if (this.complete()) {
         this.finish(S.d("RKiqDg/FkUorX/CX6V+CSqgXWIB3X+ZVPgNVjA==", 98764866));
         return null;
      }

      boolean var4 = false;

      for (int var3 = 0; var3 < this.pattern.length && !var4; var3++) {
         var4 = !this.done[var3] && materialSlot(var1.field_71439_g, (String)this.pattern[var3][0]) >= 0;
      }

      if (!var4) {
         this.finish(
            S.d("Qgt0RKXx7+cnR/Ot110wEUfg6FwlJ1ZQSAQDvIfAxUcY9g==", -804627339)
               + this.placedCount()
               + S.d("6ak=", -1812979327)
               + this.pattern.length
               + S.d("umdDmIj+Kr33iggcxalofA==", -531927250)
         );
         return null;
      }

      Recovered_26.Candidate var5 = this.choose(var1);
      if (var5 == null) {
         if (this.active >= 0) {
            this.releaseSneak();
         }

         this.active = -1;
         return null;
      } else {
         this.shown = var5.spot;
         return this.aimAt(var1, var5);
      }
   }

   private float[] aimAt(Minecraft var1, Recovered_26.Candidate var2) {
      boolean var3 = !this.blatant();
      EntityPlayerSP var4 = var1.field_71439_g;
      if (var2.layer != this.active) {
         this.releaseSneak();
         this.active = var2.layer;
         this.aimWait = var3 ? delay(this.aimSpeed) : 0;
         this.sneakWait = 0;
      }

      if (var4.field_71071_by.field_70461_c != var2.slot) {
         var4.field_71071_by.field_70461_c = var2.slot;
         GameAccess.syncHeldItem(var1.field_71442_b);
         this.swapWait = var3 ? delay(this.swapSpeed) : 0;
      }

      if (this.swapWait > 0) {
         this.swapWait--;
         return new float[]{Float.NaN, Float.NaN};
      }

      MovingObjectPosition var5 = trace(var1, var2.yaw, var2.pitch);
      if (var5 != null
         && var5.field_72313_a == MovingObjectType.BLOCK
         && var5.func_178782_a().func_177972_a(var5.field_178784_b).equals(var2.spot)
         && canPlace(var1, var4.func_70694_bm(), var5.func_178782_a(), var5.field_178784_b)) {
         if (var1.field_71441_e.func_180495_p(var5.func_178782_a()).func_177230_c() instanceof BlockBed) {
            if (!this.sneaking) {
               KeyBinding.func_74510_a(var1.field_71474_y.field_74311_E.func_151463_i(), true);
               this.sneaking = true;
               this.sneakWait = Math.max(1, var3 ? delay(this.sneakSpeed) : 1);
            }

            if (this.sneakWait > 0) {
               this.sneakWait--;
               return new float[]{var2.yaw, var2.pitch};
            }
         }

         float var6 = RotationManager.get().getSentYaw();
         float var7 = RotationManager.get().getSentPitch();
         boolean var8 = Math.abs(var2.yaw - var6) <= 25.0F && Math.abs(var2.pitch - var7) <= 25.0F;
         if (!this.blatant() && (this.aimWait > 0 || !var8)) {
            if (this.aimWait > 0) {
               this.aimWait--;
            }

            return new float[]{var2.yaw, var2.pitch};
         } else {
            this.clickPos = var5.func_178782_a();
            this.clickFace = var5.field_178784_b;
            this.clickVec = var5.field_72307_f;
            this.pending = true;
            return new float[]{var2.yaw, var2.pitch};
         }
      } else {
         return null;
      }
   }

   private Recovered_26.Candidate choose(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      boolean var3 = !this.blatant();
      float var4 = var3 ? this.fov.getInt(360) : 360.0F;
      float var5 = wrap(var2.field_70177_z);
      float var6 = var2.field_70125_A;
      float var7 = wrap(RotationManager.get().getSentYaw());
      float var8 = RotationManager.get().getSentPitch();
      Vec3 var9 = var2.func_174824_e(1.0F);
      ArrayList var10 = var3 ? new ArrayList<>(this.legitOrder) : new ArrayList();

      for (int var11 = 0; var11 < this.pattern.length && !var3; var11++) {
         var10.add(var11);
      }

      if (!var3) {
         final Vec3 var22 = var9;
         Collections.sort(var10, new Comparator<Integer>() {
            public int compare(Integer var1, Integer var2x) {
               int var3x = Integer.compare((Integer)Recovered_26.this.pattern[var2x][3], (Integer)Recovered_26.this.pattern[var1][3]);
               if (var3x != 0) {
                  return var3x;
               }

               double var4x = Recovered_26.centre(Recovered_26.this.target(var1)).func_72436_e(var22);
               double var6x = Recovered_26.centre(Recovered_26.this.target(var2x)).func_72436_e(var22);
               return Double.compare(var6x, var4x);
            }
         });
      }

      if (!var3 && !this.blatantBegun) {
         int var23 = -1;
         Iterator var12 = var10.iterator();

         while (true) {
            if (var12.hasNext()) {
               int var13 = (Integer)var12.next();
               if (this.done[var13]) {
                  continue;
               }

               var23 = var13;
            }

            if (var23 < 0 || centre(this.target(var23)).func_72436_e(var9) > 20.25) {
               return null;
            }

            this.blatantBegun = true;
            break;
         }
      }

      for (int var25 : var10) {
         if (!this.done[var25]) {
            BlockPos var26 = this.target(var25);
            if ((var3 || !(centre(var26).func_72436_e(var9) > 30.25)) && (var3 || !this.keptForWayOut(var2, var25)) && (var3 || !this.openBelow(var25))) {
               int var14 = materialSlot(var2, (String)this.pattern[var25][0]);
               if (var14 >= 0) {
                  if (var2.func_174813_aQ().func_72326_a(new AxisAlignedBB(var26, var26.func_177982_a(1, 1, 1)))) {
                     if (var3) {
                        return null;
                     }
                  } else {
                     ItemStack var15 = var2.field_71071_by.func_70301_a(var14);
                     ArrayList var16 = new ArrayList();

                     for (EnumFacing var20 : EnumFacing.values()) {
                        BlockPos var21 = var26.func_177972_a(var20.func_176734_d());
                        if (!replaceable(var1, var21) && canPlace(var1, var15, var21, var20)) {
                           this.faceCandidates(var1, var16, var25, var26, var21, var20, var14, var9, var5, var6, var7, var8, var4);
                        }
                     }

                     Collections.sort(var16, new Comparator<Recovered_26.Candidate>() {
                        public int compare(Recovered_26.Candidate var1, Recovered_26.Candidate var2x) {
                           return Double.compare(var1.cost, var2x.cost);
                        }
                     });

                     for (Recovered_26.Candidate var28 : var16) {
                        MovingObjectPosition var29 = trace(var1, var28.yaw, var28.pitch);
                        if (var29 != null
                           && var29.field_72313_a == MovingObjectType.BLOCK
                           && var29.func_178782_a().func_177972_a(var29.field_178784_b).equals(var26)) {
                           return var28;
                        }
                     }

                     if (var3) {
                        return null;
                     }
                  }
               }
            }
         }
      }

      return null;
   }

   private void faceCandidates(
      Minecraft var1,
      List<Recovered_26.Candidate> var2,
      int var3,
      BlockPos var4,
      BlockPos var5,
      EnumFacing var6,
      int var7,
      Vec3 var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      AxisAlignedBB var14 = var1.field_71441_e.func_180495_p(var5).func_177230_c().func_180646_a(var1.field_71441_e, var5);
      if (var14 == null) {
         var14 = new AxisAlignedBB(var5, var5.func_177982_a(1, 1, 1));
      }

      for (double var15 = 0.1; var15 <= 0.9; var15 += 0.2) {
         for (double var17 = 0.1; var17 <= 0.9; var17 += 0.2) {
            double var19;
            double var21;
            double var23;
            if (var6.func_176740_k() == Axis.Y) {
               var19 = var14.field_72340_a + (var14.field_72336_d - var14.field_72340_a) * var15;
               var23 = var14.field_72339_c + (var14.field_72334_f - var14.field_72339_c) * var17;
               var21 = var6 == EnumFacing.UP ? var14.field_72337_e - 0.001 : var14.field_72338_b + 0.001;
            } else if (var6.func_176740_k() == Axis.Z) {
               var19 = var14.field_72340_a + (var14.field_72336_d - var14.field_72340_a) * var15;
               var21 = var14.field_72338_b + (var14.field_72337_e - var14.field_72338_b) * var17;
               var23 = var6 == EnumFacing.SOUTH ? var14.field_72334_f - 0.001 : var14.field_72339_c + 0.001;
            } else {
               var23 = var14.field_72339_c + (var14.field_72334_f - var14.field_72339_c) * var15;
               var21 = var14.field_72338_b + (var14.field_72337_e - var14.field_72338_b) * var17;
               var19 = var6 == EnumFacing.EAST ? var14.field_72336_d - 0.001 : var14.field_72340_a + 0.001;
            }

            if (!(var8.func_72436_e(new Vec3(var19, var21, var23)) > 20.25)) {
               double var25 = var19 - var8.field_72450_a;
               double var27 = var21 - var8.field_72448_b;
               double var29 = var23 - var8.field_72449_c;
               float var31 = wrap((float)Math.toDegrees(Math.atan2(var29, var25)) - 90.0F);
               float var32 = (float)Math.toDegrees(-Math.atan2(var27, Math.sqrt(var25 * var25 + var29 * var29)));
               if (AngleUtils.inFov(var13, var31, var32, var9, var10)) {
                  double var33 = Math.abs(delta(var11, var31)) + Math.abs(var32 - var12) + var3 * 0.05;
                  if (var3 == this.active) {
                     var33 -= 4.0;
                  }

                  if (var6 == EnumFacing.UP) {
                     var33 -= 0.25;
                  }

                  if (var1.field_71441_e.func_180495_p(var5).func_177230_c() instanceof BlockBed) {
                     var33 += 1000.0;
                  }

                  float var35 = RotationManager.get().getSentYaw() + delta(RotationManager.get().getSentYaw(), var31);
                  var2.add(new Recovered_26.Candidate(var3, var4, var7, var35, var32, var33));
               }
            }
         }
      }
   }

   private boolean findBed(Minecraft var1) {
      BlockPos var2 = new BlockPos(var1.field_71439_g);

      for (int var3 = -8; var3 <= 8; var3++) {
         for (int var4 = -8; var4 <= 8; var4++) {
            for (int var5 = -8; var5 <= 8; var5++) {
               BlockPos[] var6 = bedParts(var1, var2.func_177982_a(var3, var4, var5));
               if (var6 != null) {
                  BlockPos var7 = var6[0];
                  BlockPos var8 = var6[1];
                  Vec3 var9 = var1.field_71439_g.func_174791_d();
                  boolean var10 = centre(var7).func_72436_e(var9) <= centre(var8).func_72436_e(var9);
                  BlockPos var11 = var10 ? var7 : var8;
                  BlockPos var12 = var10 ? var8 : var7;
                  this.origin = var11;
                  this.advance = EnumFacing.func_176737_a(var12.func_177958_n() - var11.func_177958_n(), 0.0F, var12.func_177952_p() - var11.func_177952_p());
                  this.row = rowOf(this.advance);
                  this.head = var8;
                  this.foot = var7;
                  return true;
               }
            }
         }
      }

      return false;
   }

   private static BlockPos[] bedParts(Minecraft var0, BlockPos var1) {
      IBlockState var2 = var0.field_71441_e.func_180495_p(var1);
      if (!(var2.func_177230_c() instanceof BlockBed)) {
         return null;
      } else {
         EnumFacing var3 = (EnumFacing)var2.func_177229_b(BlockBed.field_176387_N);
         BlockPos var4 = var2.func_177229_b(BlockBed.field_176472_a) == EnumPartType.FOOT ? var1 : var1.func_177972_a(var3.func_176734_d());
         IBlockState var5 = var0.field_71441_e.func_180495_p(var4);
         if (var5.func_177230_c() instanceof BlockBed && var5.func_177229_b(BlockBed.field_176472_a) == EnumPartType.FOOT) {
            EnumFacing var6 = (EnumFacing)var5.func_177229_b(BlockBed.field_176387_N);
            BlockPos var7 = var4.func_177972_a(var6);
            IBlockState var8 = var0.field_71441_e.func_180495_p(var7);
            return var8.func_177230_c() instanceof BlockBed && var8.func_177229_b(BlockBed.field_176472_a) == EnumPartType.HEAD
               ? new BlockPos[]{var4, var7}
               : null;
         } else {
            return null;
         }
      }
   }

   private static EnumFacing rowOf(EnumFacing var0) {
      switch (var0) {
         case NORTH:
            return EnumFacing.WEST;
         case EAST:
            return EnumFacing.NORTH;
         case SOUTH:
            return EnumFacing.EAST;
         case WEST:
            return EnumFacing.SOUTH;
         default:
            return EnumFacing.EAST;
      }
   }

   private int along(BlockPos var1) {
      return (var1.func_177958_n() - this.origin.func_177958_n()) * this.advance.func_82601_c()
         + (var1.func_177952_p() - this.origin.func_177952_p()) * this.advance.func_82599_e();
   }

   private int across(BlockPos var1) {
      return (var1.func_177958_n() - this.origin.func_177958_n()) * this.row.func_82601_c()
         + (var1.func_177952_p() - this.origin.func_177952_p()) * this.row.func_82599_e();
   }

   private boolean keptForWayOut(EntityPlayerSP var1, int var2) {
      int var3 = (Integer)this.pattern[var2][2];
      int var4 = (Integer)this.pattern[var2][1];
      if (var3 >= 1 && var4 == 0) {
         BlockPos var5 = new BlockPos(var1.field_70165_t, var1.field_70163_u, var1.field_70161_v);
         if (this.across(var5) != 0) {
            return false;
         }

         byte var6 = -1;
         int var7 = (Integer)this.pattern[var2][3];
         return (var7 - this.along(var5)) * var6 >= 1;
      } else {
         return false;
      }
   }

   private List<Integer> legitOrder(EntityPlayerSP var1) {
      double var2 = (var1.field_70165_t - (this.origin.func_177958_n() + 0.5)) * this.row.func_82601_c()
         + (var1.field_70161_v - (this.origin.func_177952_p() + 0.5)) * this.row.func_82599_e();
      return legitOrder(this.pattern, this.outer, this.laying, var2);
   }

   static List<Integer> legitOrder(final Object[][] var0, String var1, String var2, double var3) {
      final int var5 = var3 < 0.0 ? 1 : -1;
      Comparator var6 = new Comparator<Integer>() {
         public int compare(Integer var1, Integer var2x) {
            int var3x = Integer.compare((Integer)var0[var1][1] * var5, (Integer)var0[var2x][1] * var5);
            return var3x != 0 ? var3x : Integer.compare((Integer)var0[var2x][3], (Integer)var0[var1][3]);
         }
      };
      if (S.d("ANvdq1aj8Lg=", -970096635).equals(var2)) {
         return innerRound(var0, "", var6);
      }

      ArrayList var7 = new ArrayList();
      if (!S.d("ohlm+mR9AF5IS9d8jzL6UKpd", 1557018828).equals(var2) && !S.d("z3HU5pK/aqpPQww1BkpOpf5GazIjZz78NzA=", 1573794188).equals(var2)) {
         for (int var8 = 0; var8 < var0.length; var8++) {
            if (!var1.equals(var0[var8][0])) {
               var7.add(var8);
            }
         }
      } else {
         var7.addAll(innerRound(var0, var1, var6));
      }

      if (S.d("dU6V2Nt6U134rfo0zr3LOJm7", 2138201719).equals(var2)) {
         ArrayList var14 = new ArrayList();

         for (int var15 = 0; var15 < var0.length; var15++) {
            if (var1.equals(var0[var15][0])) {
               var14.add(var15);
            }
         }

         Collections.sort(var14, var6);
         var7.addAll(var14);
         return var7;
      } else {
         ArrayList var13 = new ArrayList();
         ArrayList var9 = new ArrayList();
         ArrayList var10 = new ArrayList();

         for (int var11 = 0; var11 < var0.length; var11++) {
            if (!var1.equals(var0[var11][0])) {
               var7.add(var11);
            } else {
               int var12 = (Integer)var0[var11][3];
               if (var12 >= 3) {
                  var13.add(var11);
               } else if (var12 < 0) {
                  var9.add(var11);
               } else {
                  var10.add(var11);
               }
            }
         }

         Collections.sort(var10, var6);
         var7.addAll(var13);
         var7.addAll(var10);
         var7.addAll(var9);
         return var7;
      }
   }

   private static List<Integer> innerRound(final Object[][] var0, String var1, Comparator<Integer> var2) {
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();

      for (int var8 = 0; var8 < var0.length; var8++) {
         if (!var1.equals(var0[var8][0])) {
            int var9 = (Integer)var0[var8][1];
            int var10 = (Integer)var0[var8][2];
            int var11 = (Integer)var0[var8][3];
            if (var10 > 0 && var9 == 0) {
               var6.add(var8);
            } else if (var10 == 0 && var9 != 0) {
               var4.add(var8);
            } else if (var10 == 0 && var11 < 0) {
               var3.add(var8);
            } else if (var10 == 0 && var11 > 1) {
               var5.add(var8);
            } else {
               var7.add(var8);
            }
         }
      }

      Comparator var12 = new Comparator<Integer>() {
         public int compare(Integer var1, Integer var2x) {
            int var3x = var0[var1][3] < 0 ? -(Integer)var0[var1][3] : (Integer)var0[var1][3] - 1;
            int var4x = var0[var2x][3] < 0 ? -(Integer)var0[var2x][3] : (Integer)var0[var2x][3] - 1;
            return Integer.compare(var3x, var4x);
         }
      };
      Comparator var13 = new Comparator<Integer>() {
         public int compare(Integer var1, Integer var2) {
            return Integer.compare((Integer)var0[var2][3], (Integer)var0[var1][3]);
         }
      };
      Collections.sort(var3, var12);
      Collections.sort(var4, var2);
      Collections.sort(var5, Collections.reverseOrder(var12));
      Collections.sort(var6, var13);
      ArrayList var14 = new ArrayList();
      var14.addAll(var3);
      var14.addAll(var4);
      var14.addAll(var5);
      var14.addAll(var6);
      var14.addAll(var7);
      return var14;
   }

   private boolean openBelow(int var1) {
      BlockPos var2 = this.target(var1).func_177977_b();

      for (int var3 = 0; var3 < this.pattern.length; var3++) {
         if (!this.done[var3] && var3 != var1 && this.target(var3).equals(var2)) {
            return true;
         }
      }

      return false;
   }

   private static Vec3 centre(BlockPos var0) {
      return new Vec3(var0.func_177958_n() + 0.5, var0.func_177956_o() + 0.5, var0.func_177952_p() + 0.5);
   }

   private BlockPos target(int var1) {
      return this.spotOf(this.pattern[var1]);
   }

   private BlockPos spotOf(Object[] var1) {
      int var2 = (Integer)var1[1];
      int var3 = (Integer)var1[2];
      int var4 = (Integer)var1[3];
      return this.origin
         .func_177982_a(
            this.advance.func_82601_c() * var4 + this.row.func_82601_c() * var2, var3, this.advance.func_82599_e() * var4 + this.row.func_82599_e() * var2
         );
   }

   private boolean complete() {
      for (boolean var4 : this.done) {
         if (!var4) {
            return false;
         }
      }

      return true;
   }

   private void finish(String var1) {
      this.releaseSneak();
      this.enabled.set(false);
      Conditions.message(S.d("VuW1qXpBqCLDIwA2h7+mpXQw3U+gZKxq", 430012406), var1);
   }

   private static boolean replaceable(Minecraft var0, BlockPos var1) {
      return var0.field_71441_e.func_180495_p(var1).func_177230_c().func_176200_f(var0.field_71441_e, var1);
   }

   private static boolean canPlace(Minecraft var0, ItemStack var1, BlockPos var2, EnumFacing var3) {
      return var1 != null
         && var1.func_77973_b() instanceof ItemBlock
         && ((ItemBlock)var1.func_77973_b()).func_179222_a(var0.field_71441_e, var2, var3, var0.field_71439_g, var1);
   }

   private static int materialSlot(EntityPlayerSP var0, String var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var0.field_71071_by.func_70301_a(var2);
         if (var3 != null
            && var3.field_77994_a > 0
            && var3.func_77973_b() instanceof ItemBlock
            && matchesMaterial(((ItemBlock)var3.func_77973_b()).func_179223_d(), var1)) {
            return var2;
         }
      }

      return -1;
   }

   private static boolean matchesMaterial(Block var0, String var1) {
      if (S.d("1ihQEr64yeU=", 147561530).equals(var1)) {
         return var0 == Blocks.field_150325_L;
      } else if (S.d("NEJrXIvkUGPaYnez", 504156110).equals(var1)) {
         return var0 == Blocks.field_150344_f || var0 == Blocks.field_150364_r || var0 == Blocks.field_150363_s;
      } else {
         return !S.d("BntnwfrqMx3Y7mZ1w2DtD8F+Hecf18p4zhw=", -104500403).equals(var1)
            ? var0 == Blocks.field_150377_bs
            : var0 == Blocks.field_150399_cn || var0 == Blocks.field_150359_w;
      }
   }

   private static MovingObjectPosition trace(Minecraft var0, float var1, float var2) {
      float var3 = MathHelper.func_76134_b(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var4 = MathHelper.func_76126_a(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = -MathHelper.func_76134_b(-var2 * (float) (Math.PI / 180.0));
      float var6 = MathHelper.func_76126_a(-var2 * (float) (Math.PI / 180.0));
      Vec3 var7 = var0.field_71439_g.func_174824_e(1.0F);
      Vec3 var8 = var7.func_72441_c(var4 * var5 * 4.5, var6 * 4.5, var3 * var5 * 4.5);
      return var0.field_71441_e.func_147447_a(var7, var8, false, false, false);
   }

   private void releaseSneak() {
      if (this.sneaking) {
         Minecraft var1 = Minecraft.func_71410_x();
         KeyBinding.func_74510_a(var1.field_71474_y.field_74311_E.func_151463_i(), Keyboard.isKeyDown(var1.field_71474_y.field_74311_E.func_151463_i()));
         this.sneaking = false;
         this.sneakWait = 0;
      }
   }

   private static int delay(Property var0) {
      int var1 = Math.max(0, Math.min(100, var0.getInt(100)));
      return Math.round((100 - var1) / 10.0F);
   }

   private static float wrap(float var0) {
      var0 = (var0 % 360.0F + 360.0F) % 360.0F;
      return var0 > 180.0F ? var0 - 360.0F : var0;
   }

   private static float delta(float var0, float var1) {
      return MathHelper.func_76142_g(var1 - var0);
   }

   @SubscribeEvent
   public void onRenderOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && this.started
         && var2.field_71439_g != null
         && !var2.field_71474_y.field_74330_P
         && this.done != null) {
         int var3 = 0;

         for (boolean var7 : this.done) {
            if (var7) {
               var3++;
            }
         }

         ProgressBar.draw(
            var1.resolution,
            S.d("Wv3UEeGl2xIxBt42HnU728z8ktCnYoHCOOc=", -737811212) + var3 + S.d("Y/k=", -2007991268) + this.done.length,
            (float)var3 / this.done.length
         );
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      BlockPos var3 = this.shown;
      if (this.enabled.getBoolean() && var3 != null && var2.field_71441_e != null) {
         Theme.refresh();
         int var4 = Theme.accent();
         double var5 = var2.func_175598_ae().field_78730_l;
         double var7 = var2.func_175598_ae().field_78731_m;
         double var9 = var2.func_175598_ae().field_78728_n;
         AxisAlignedBB var11 = new AxisAlignedBB(
            var3.func_177958_n() - var5,
            var3.func_177956_o() - var7,
            var3.func_177952_p() - var9,
            var3.func_177958_n() + 1 - var5,
            var3.func_177956_o() + 1 - var7,
            var3.func_177952_p() + 1 - var9
         );
         GlStateManager.func_179094_E();
         GlStateManager.func_179090_x();
         GlStateManager.func_179140_f();
         GlStateManager.func_179147_l();
         GlStateManager.func_179120_a(770, 771, 1, 0);
         GlStateManager.func_179097_i();
         GlStateManager.func_179132_a(false);
         GlStateManager.func_179131_c((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, 0.9F);
         GL11.glLineWidth(1.5F);
         RenderGlobal.func_181561_a(var11);
         GL11.glLineWidth(1.0F);
         GlStateManager.func_179132_a(true);
         GlStateManager.func_179126_j();
         GlStateManager.func_179084_k();
         GlStateManager.func_179098_w();
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.func_179121_F();
      }
   }

   private static final class Candidate {
      final int layer;
      final BlockPos spot;
      final int slot;
      final float yaw;
      final float pitch;
      final double cost;

      Candidate(int var1, BlockPos var2, int var3, float var4, float var5, double var6) {
         this.layer = var1;
         this.spot = var2;
         this.slot = var3;
         this.yaw = var4;
         this.pitch = var5;
         this.cost = var6;
      }
   }
}
