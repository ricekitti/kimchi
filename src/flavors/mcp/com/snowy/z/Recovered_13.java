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

public final class Recovered_13 {
   public static final String CAT = S.d("BvxQl4UEAAw3eX1q588cUAxaQeV4Og==", -637767963);
   public static final String LEGIT = S.d("/HAiNcM5/motcw==", -402618249);
   public static final String BLATANT = S.d("P5DvGCRkJFT7EJTeSyU=", -632853914);
   private static final double REACH = 4.5;
   private static final int BED_RANGE = 8;
   public static final String END_WOOL_LONG = S.d("O2VAd4uJ6CF3JKJ95YiZUBs+J/UNqEoDZZg=", 940540187);
   public static final String WOOD_WOOL = S.d("yjMGH3t/6hLdRGE5Yu0JVlHj", -339081866);
   public static final String END_GLASS = S.d("kVKBxsc78iL2+gRmnhVBAZ8/", -631907823);
   public static final String WOOL = S.d("Cx/JyATUqg8=", -1839233530);
   public static final String DYNAMIC = S.d("/ljI18Sdm4RBC6ZIi3M=", 443967340);
   private static final Object[][] PAT_END_WOOL_LONG = new Object[][]{
      {S.d("H75ImuyGvx6he4M2y0K5V6CB", -1478855314), 0, 0, -1},
      {S.d("UtXLAD+seaImUP7mvlvl802E", -1339491079), -1, 0, 2},
      {S.d("hydYBlgVutCJB9nmPtzof0jL", 172106118), -1, 0, 1},
      {S.d("ukGgzoZovTwkISaEz0PbIEDb", -528845202), -1, 0, 0},
      {S.d("oL/frlNVxLqcWX2W1ZJyRWee", -1009859243), 0, 0, 3},
      {S.d("0/Q0vc/QrVyb+j9tAwunOqLw", 1085972272), 0, 0, 2},
      {S.d("OAafCSAP6Jbtxv+GBsjbIvPV", 571299550), 0, 1, 2},
      {S.d("GPVG4aNwGPSdvNEeyfmD8EQk", -1319092181), 0, 1, 1},
      {S.d("k9xkKIPEiBxL2uCjM5/vF6oA", -1103001276), 0, 1, 0},
      {S.d("wI+CMkpAuYOgMvTFM49PeltX", 210103019), 1, 0, 2},
      {S.d("fGEOyPJY54eF/GwEHemEYfPZ", 1562206873), 1, 0, 1},
      {S.d("TNXXaUFPgUqRJ8nUKoaa/yfd", -1890893830), 1, 0, 0},
      {S.d("JC9Wae96vC0=", 1634979710), -2, 0, 2},
      {S.d("/cq5d0FqTcg=", 387347337), -2, 0, 1},
      {S.d("uIdHtPOjZAU=", -1498983980), -2, 0, 0},
      {S.d("ntvtl4W9zLU=", -1214367741), -1, 1, 2},
      {S.d("am2R+kDHx8o=", 741252359), -1, 1, 1},
      {S.d("ei3WCeOfllU=", 1031856769), -1, 1, 0},
      {S.d("pljDFfgHqZo=", -583022133), 0, 2, 2},
      {S.d("AK+z8F1fKwk=", -2140486854), 0, 2, 1},
      {S.d("hZCK6Es/Sl0=", 806982707), 0, 2, 0},
      {S.d("zMZkwNYQsx4=", -1553933216), 2, 0, 2},
      {S.d("8L0UDmGK3BI=", -295230834), 2, 0, 1},
      {S.d("f5EOfjE0efo=", -1459196920), 2, 0, 0},
      {S.d("T0n7U4yjpks=", 1790767225), 1, 1, 2},
      {S.d("nQRprepXI5c=", 1617015314), 1, 1, 1},
      {S.d("5UJRldB0eNQ=", -340789004), 1, 1, 0},
      {S.d("Ns12i9pzmlk=", 663226667), -1, 0, -1},
      {S.d("EykMZRhN8mo=", 1065806732), 0, 1, -1},
      {S.d("TyYjMSvacW0=", -741711265), 1, 0, -1},
      {S.d("kZLUldle+kM=", 1147694032), 0, 0, -2},
      {S.d("5EnkyTXJfxo=", 1187218649), -1, 0, 3},
      {S.d("poP/atvJXnE=", 1041883052), 0, 0, 4},
      {S.d("add32jag6Bw=", -1005998152), 0, 1, 3},
      {S.d("G9O2KQMYEAk=", 410876002), 1, 0, 3}
   };
   private static final Object[][] PAT_WOOD_WOOL = new Object[][]{
      {S.d("2Q5QwSqWyqOqswby", 152597035), -1, 0, -1},
      {S.d("32O6c95GBvnOyvzG", 1051310904), -1, 0, 0},
      {S.d("cGGEj5FjWxkzsx0R", 1288130100), -1, 0, 1},
      {S.d("nCCBpI/cgVXHtAWf", -388814320), -1, 0, 2},
      {S.d("T/HTc0AMIi+ib5cl", -1966467911), 1, 0, -1},
      {S.d("i/k6A6wtQNJxfRia", -1685808760), 1, 0, 0},
      {S.d("TY9ehX/EVIpVwyl0", -758420012), 1, 0, 1},
      {S.d("imXwuRIkO+iAI3O9", -440168107), 1, 0, 2},
      {S.d("fnaOkupcXMdlo5ZQ", -1059209599), 0, 0, 2},
      {S.d("ouV2w/bY+MuYBZTU", -2075421447), 0, 0, 3},
      {S.d("sdLWbRfK1hz5UzWh", -2107759346), 0, 0, -2},
      {S.d("Q2LJ3yKazuQRhcjs", 555857401), 0, 0, -1},
      {S.d("u9haWpokm6Exj8VL", -907630580), 0, 1, -1},
      {S.d("kgoVwk0LVwMRMotr", 35530312), 0, 1, 0},
      {S.d("zuuZQyT/NxihkJG+", -959152247), 0, 1, 1},
      {S.d("/AE7IC5M/TWUw6pT", -985859966), 0, 1, 2},
      {S.d("hkr0jnIq2/o=", -755718445), -2, 0, 0},
      {S.d("odAYO5LpWGw=", -984898269), -2, 0, 1},
      {S.d("cdpx0ankS4s=", 957953316), -1, 1, 0},
      {S.d("QZKE2nWY1v0=", -1456171286), -1, 1, 1},
      {S.d("NDwfxSW0TOM=", -1236441634), 0, 2, 0},
      {S.d("oQojlvV9iaQ=", -1841054211), 0, 2, 1},
      {S.d("tBFEgvgRKyE=", -2091168452), 1, 1, 0},
      {S.d("mbdc1CPvTkw=", -1548597103), 1, 1, 1},
      {S.d("zPitw86sVMw=", 971900077), 2, 0, 0},
      {S.d("JSdMo2H7KpM=", -2051542751), 2, 0, 1}
   };
   private static final Object[][] PAT_END_GLASS = new Object[][]{
      {S.d("m39PqGD5yXx77OW+iEsoUqIt", -101895634), 0, 0, 2},
      {S.d("C6EpxMRpadufONmmDzZbWisP", -2095176331), 0, 0, -1},
      {S.d("KBwlg7xZPyT9qVucZ9sK1JRh", -1689436068), -2, 0, 0},
      {S.d("bguUIfM6QyeUZYSS1gd5Z8CF", 745369353), -2, 0, 1},
      {S.d("KSOXJ3HLVrtacGaveL3OgxSZ", 1090713882), -1, 0, 0},
      {S.d("V7thxHHfP4PG5tbavY7qtyep", -1261613921), -1, 0, 1},
      {S.d("4FrEDyX4DYg5C3cUeNfLnl8T", -1296790783), 2, 0, 0},
      {S.d("6UIOhc//bL/NNQtHqON5CGT9", -480254480), 2, 0, 1},
      {S.d("CsEd1vxUI/ImkNEcWGwjbuao", 1554440682), 1, 0, 0},
      {S.d("J2yrYMX422AUkYlXxYALFKnj", 919600608), 1, 0, 1},
      {S.d("t2zB/6IH/WmZhCCIoAlGWY4V", -586631848), 0, 1, 0},
      {S.d("34XnPNIUdfKIWUwFxmAoGrGx", 1170936998), 0, 1, 1},
      {S.d("QGNmgkNzA3ZCjUtASZ+RQ04Xlq00p1C06Tw=", 1478972306), 0, 0, 3},
      {S.d("KfQ8cDbNs31VS5WwDtPai82wKy/ZlAbWKSQ=", 958077629), -1, 0, -1},
      {S.d("5VrE0MQsigfwISULMVVPwSXKqzmB4bhCnbA=", 1564544674), 0, 0, -2},
      {S.d("OBryMQ6bguBsZshJEKxV3L+2scGZknG2yNo=", -776325470), 1, 0, -1},
      {S.d("942zNoT1SN4O+3oy01e9BWDFSWgWab02l9U=", 749852824), -1, 1, 0},
      {S.d("IuLv2MrjK877VYC3hQBE+Bb0LfZaqeTScAQ=", -837533017), -1, 1, 1},
      {S.d("eFzliES3U1xXx5GcmdRXzunnt3PKfcYZTv8=", -2125062455), -1, 0, 2},
      {S.d("UbgR1s/VRuboMdtCoAHDTHCsv0btzyUVLuY=", -300311203), 0, 1, -1},
      {S.d("pz9Kr28kVT6WIc9r2Rc0LQrAlGrjasisOXA=", 1476583383), 1, 1, 0},
      {S.d("fsM2qNgvpZIkL9PSoWM1SR9KEEOMwCm1KNc=", -1488519569), 1, 1, 1},
      {S.d("TYj8QIYP209k9FbKDZ+eb2tlnOHzjXO6rH0=", 1734303431), 1, 0, 2},
      {S.d("MU498f/gIwfwZOjrLgPiYNZ8I9OvyMEwaY0=", 1077414621), 0, 2, 0},
      {S.d("GufPQlnS2iVhZfDTrBmXFB4LRmiEvQHWDpY=", 1414153599), 0, 2, 1},
      {S.d("UUwAoVUXEvF7ARIKKf87JmpuB3JEWfVCRYk=", 1014804216), 0, 1, 2}
   };
   private static final Object[][] PAT_WOOL = new Object[][]{
      {S.d("U8niDbNx2io=", 1227461449), 0, 0, -1},
      {S.d("/tYDLXshBfo=", -1217748593), -1, 0, 0},
      {S.d("neIXqRDLUtU=", -975116193), -1, 0, 1},
      {S.d("r7OBc+iAkHE=", -120048851), 1, 0, 0},
      {S.d("3cBVx/3RpRM=", 486911375), 1, 0, 1},
      {S.d("wfS0EXqhKsE=", -312509094), 0, 0, 2},
      {S.d("OeRS5Qquwig=", 711708518), 0, 1, 0},
      {S.d("WvrBADeSUnM=", 1848736053), 0, 1, 1}
   };
   private static final String[] STRONGEST_FIRST = new String[]{
      S.d("hUROtr55hBlWoSjlwtFv8VQF", -1406511467), S.d("eyl863k5FENyYGPy4nkSqbcK9StGzdNKeVc=", -841463312), S.d("msVEMf6Z2n7o5mM98W0bi64s", 1405985638)
   };
   private Object[][] pattern = PAT_END_WOOL_LONG;
   private String outer = S.d("5ebZZj6yt38=", -13276749);
   private String laying = S.d("4GweyiAhWbAr275mH+SSod+Cndeuy+ZQclk=", -1517334748);
   private static Recovered_13 instance;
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
      if (S.d("IdDFfp6PluYCSDloYYIP6yL0", 2041265561).equals(var0)) {
         return PAT_WOOD_WOOL;
      } else if (S.d("TnzK4Bvh5PX+IDfae0aFECvx", -1322384903).equals(var0)) {
         return PAT_END_GLASS;
      } else {
         return S.d("WqtOOKBVw7A=", 369389649).equals(var0) ? PAT_WOOL : PAT_END_WOOL_LONG;
      }
   }

   private String styleFor(EntityPlayerSP var1) {
      String var2 = this.style.getString();
      return S.d("oPRBzPO2COYf2rezzTM=", 2071468724).equals(var2) ? dynamicStyle(var1) : var2;
   }

   static String dynamicStyle(EntityPlayerSP var0) {
      return dynamicStyle(var0, null);
   }

   private String dynamicStyleAtBed(EntityPlayerSP var1) {
      return dynamicStyle(var1, this);
   }

   private static String dynamicStyle(EntityPlayerSP var0, Recovered_13 var1) {
      if (var0 == null) {
         return S.d("k6NwZN7kYPY=", 1743259199);
      }

      Minecraft var2 = Minecraft.getMinecraft();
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

      return var3 != null ? var3 : S.d("2XdAFa7txdg=", 1733619024);
   }

   private static int hotbarBlocks(EntityPlayerSP var0, String var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var0.inventory.getStackInSlot(var3);
         if (var4 != null && var4.stackSize > 0 && var4.getItem() instanceof ItemBlock && matchesMaterial(((ItemBlock)var4.getItem()).getBlock(), var1)) {
            var2 += var4.stackSize;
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
      return this.styleFor(Minecraft.getMinecraft().thePlayer);
   }

   private static String outerFor(String var0) {
      return S.d("6J0l7nO8tLo0YMC4zeHV3N1B", 592555038).equals(var0)
         ? S.d("x3mbll33UoFz/8RiIypBR6IxSqmpf6WfCug=", 1306839151)
         : S.d("83afgytVJq4=", -475764701);
   }

   public Recovered_13(Configuration var1) {
      instance = this;
      Claims.register(this, 90, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return Recovered_13.this.enabled.getBoolean() && Recovered_13.this.started;
         }
      });
      this.enabled = var1.get(
         S.d("XOoX9GkuVEXl3HaNQx6nkfdHBofbew==", -1527210069),
         S.d("88/mai8bEqUe5/7jXHw=", -1362414476),
         false,
         S.d(
            "D0AGTgn13vhpa8OK7FyFGHOtoHz8MnCuU41e8n/6iY1kBFGF9BXMUtJbeKrvmWdAko8GIXLg7KiVlR80MDCExry99Fv9w5dmHpA7ZIfwJPIeQnU2H4eHzR77HEaZS61l2jhO/xvDeL9xbLQHYvg=",
            1819009664
         )
      );
      this.style = var1.get(
         S.d("N13wVKsbq7QwL2nhMvPNOcD5e7XvEA==", 386034077),
         S.d("kZETzd6HjS2N0g==", 1524159863),
         S.d("YnonTclsjgMBLl+M88dCNBxEqwP25y6WoiA=", 938986350),
         S.d(
            "+73qdBg5FlpvZy2EuozqmeLtntYtxsvo/QLSxUb/yFmG8R7IrBGooBXWs4B3yL+naT3q11KMZafLkxr8dqopLjPQMusGFjPiYo5kw0z1eghKT+u4VkvMxFfS5NlfYXDk1SdQdymDwOFpgelX0qBDsvDFKQPPaUUckvAlIW2vu04yRHSnyULNwt+yv+3OrMtbPcC+DXij0Ng6f6tRJDcYLi4VytnCdUhcGq19l85Z1O0TkDj3RWeWMXYVa6Vi2n2SLl89PRls7Ki4vqu4s3Q/tQATyyPWeQCujsgfQIfDlS6jOdR88Q53VF4wJAOBzRNpq0dTy4Gk7Dc/8Q9JXK33CtacR30xgcrDphCsTJa+of+0aG925ZByeCbCRHnv/CVrzrRU7sNAlHb8j1l4kh52Tc5ZZT/i6FhTu46/eL8vPd+/1JoVOsLJBKX1gqYqa6F8nQhI8P3/dT7u4m1ssVZgN/fi+YiqZI/7NGmoPVF8",
            80037503
         ),
         new String[]{
            S.d("4kzluMZxs9BdkRiiV135/2h9P3k6cWXXUAQ=", -1089905685),
            S.d("u5yAh0fKw9hD0+SEjKTZmg0l", 636139107),
            S.d("kgBRJNNi+lEWKo1C4m80Kxgd", -819915485),
            S.d("VOxncOiRfEU=", -717550758),
            S.d("6DpsvQY2bEs0AaUA/TE=", 326338303)
         }
      );
      this.mode = var1.get(
         S.d("hYEjh0PpEEChQhQIvjxM9E9rbk7Hgw==", 668178701),
         S.d("a9GoXkSTzHU=", 1962197630),
         S.d("7Cbmpbj6nvJBSg==", 1340568651),
         S.d(
            "noOzXjUZ4QBbhviMW7+AOy86zdiADSa0QYGfjGppx5QiloMdp1+YtT/77uB42MaSBwRHOdYvT8ncbtrpHSXtfyBrUrMqWpM7zwqCOY6rXpxWAnd015vCoEMM7MiRGu4lTfa+ron1SXkwWK9JRqgGp+WjyHK1KrsHPrAlz667bdiApNwexRLUmqWKhlWY44BVeY21LU6hd6CmMxzG68bFdf/TsuPV2hbL9eU8Ny9KZBAwzIxAx5TXX5Gw+vTBiEJ7tmHtIOR3XlbZA8PWO5lN8prJ",
            -2030493954
         ),
         new String[]{S.d("7lYRsHRb5TuM/w==", -454236676), S.d("y9NByVGKaC/8XGD1Z6E=", -2051597692)}
      );
      this.swapSpeed = var1.get(
         S.d("pu5df/0UpsbFYNM96MjKclF7+eHzOg==", 1382748183),
         S.d("yhgAiRLG5dDnKUTsl4W4+yOaSVw=", 646644769),
         100,
         S.d("3PSP6HqZ2kl5zufOrlAkuNR9LMTGkKPhNC3dZx61P4wWa5UpQwEGLsXvXFVmOICuJX9dTwriHq4pY98P1hj1E0EOQu+qfWqo", -1504687956),
         0,
         100
      );
      this.aimSpeed = var1.get(
         S.d("NMJ3IHsdlbAD6Mpp1kE79O0GbcJFIA==", 50059229),
         S.d("jQxBPAnC5+zZTjn4FCcxy2u9", 1314366010),
         100,
         S.d("dMWiYOBfuOpCxtZsOVZ5F5Cb2XEnFHYI57ETDSnZ4eFhhZJ392FGb46NUyDW0uyj+1ydr1L/WFIkWWL5ITCOfE6RFq08MjnYnOtNWTRe1/fSE4eclXQ=", -263404068),
         0,
         100
      );
      this.sneakSpeed = var1.get(
         S.d("H+zk43Vbn4190aB71ab5dJcAZGckuQ==", 1045257705),
         S.d("niDUE36zF4IngXFZejKRKH1G3UDL3w==", -2117018989),
         100,
         S.d("qhvOAP50xsIFpLHiMfsGXdg+CSjtkMqrSSy2wu8W6C+P8n5ab5ZIZbqrhLQcRxS0SZlo9PYjLSHmqX9huOszET2OaAKXmg00fgtZqA==", -440145053),
         0,
         100
      );
      this.blatantDelay = var1.get(
         S.d("2ujsAKWTCP45ibCw14DAJHHRbkS7xg==", -1484180414),
         S.d("XUEyl28TLPsBrEdlOnC69AqcAUltCoQE1Tw=", -1034194080),
         0,
         S.d("rHHJSFDANBAM+V4xVCfEiwCrajY3E3+RdSm5/rne5RIivEn+kAl+1EC6P0THoHOFK+M=", 2101064216),
         0,
         1000
      );
      this.fov = var1.get(
         S.d("QP01bDem+Kh+SBExeWzNXTpVVB59EQ==", -2005990110),
         S.d("zSt4sHSz", 588522407),
         360,
         S.d(
            "sfByZK7p1KLADtq/ybxkhPYbp0c00Xq0W1n5TPb61DcV7iDDyh14X67FvtM6dg8wfuzF0icHN85xY2FPwOPxaEDeLoM15iTD5tNTyNfqV8Vg+yj/Kxz6gG2eDn9qKeINj8BkgZecUcuNE6XlVbSATPT5QvFXKmQACwGmRfmKsLa8E5DldzTKG6dSSKxYRffLvxVaX6mr93Y=",
            1403989106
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
            return var3x != 0 ? var3x : Double.compare(Recovered_13.fromBed(var3[var2x]), Recovered_13.fromBed(var3[var1]));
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
      return S.d("JJ56JVwx5A3RHDUGibs=", -76070003).equals(this.mode.getString());
   }

   public static boolean working() {
      Recovered_13 var0 = instance;
      return var0 != null && var0.enabled.getBoolean() && var0.started;
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.thePlayer && var2.theWorld != null) {
         boolean var3 = this.enabled.getBoolean();
         if (var3 != this.wasOn) {
            this.wasOn = var3;
            this.reset(var2);
         }

         if (var3) {
            if (var2.currentScreen == null) {
               this.pending = false;
               float[] var4 = this.plan(var2);
               if (var4 != null && !Float.isNaN(var4[0]) && RotationManager.get().aim(this, 90, var4[0], var4[1], true)) {
                  j.ensurePlaced();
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
      this.lay(this.styleFor(var1.thePlayer));
      this.active = -1;
      this.pending = false;
      this.shown = null;
      this.swapWait = 0;
      this.aimWait = 0;
      this.sneakWait = 0;
      this.warned = false;
   }

   private boolean place(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      ItemStack var3 = var2.getHeldItem();
      if (var3 != null && this.clickPos != null) {
         MovingObjectPosition var4 = trace(var1, RotationManager.get().getYaw(), RotationManager.get().getPitch());
         if (var4 != null && var4.typeOfHit == MovingObjectType.BLOCK && var4.getBlockPos().equals(this.clickPos) && var4.sideHit == this.clickFace) {
            this.clickVec = var4.hitVec;
            if (var1.playerController.onPlayerRightClick(var2, var1.theWorld, var3, this.clickPos, this.clickFace, this.clickVec)) {
               PlaceWatch.placed(S.d("Mp6RRwGTF3SUiKcJHoABaBZeSdJDhz2f", -1517140346), this.clickPos.offset(this.clickFace));
               var2.swingItem();
               this.active = -1;
               this.releaseSneak();
               if (this.complete()) {
                  this.finish(S.d("QPP2fEyTm2x0r4jzSJc6+R/qasFQPB7kzwNE2g==", -641392565));
               }

               return true;
            } else {
               return false;
            }
         } else {
            PlaceWatch.missed(S.d("Z0icuYJTIw1vtt3txLarYQy4tfCZPbo9", 1896957151));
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
                  S.d("Fub4fUwNBuvLl7ReSsDbadq+fcq0N8Rc", -1754329023), S.d("W9DlzbrqIYSOOzPWh/sQdNmjaIM9tpsrnRmuIkimlXHz2TS8xJ5UZdFuOajBRoBgvOE=", -370943474)
               );
            }

            return null;
         }

         this.started = true;
         if (S.d("lsb/W9oCjINlQUOHH84=", -750108251).equals(this.style.getString())) {
            this.lay(this.dynamicStyleAtBed(var1.thePlayer));
            Conditions.message(S.d("GjrPRmMcQtyPPzNyHVZ8mvlc9TabVQ2c", 1303364915), S.d("Dk1wYp/Q2p5Ixrn0B5EWGeIZM1aa1KrgcWE=", 1539956855) + this.laying);
         }

         this.legitOrder = this.legitOrder(var1.thePlayer);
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
         this.finish(S.d("R9M1fGtnmBqvP6X8JxAd4KIFhauRhtPwACC1BA==", -1975018592));
         return null;
      }

      boolean var4 = false;

      for (int var3 = 0; var3 < this.pattern.length && !var4; var3++) {
         var4 = !this.done[var3] && materialSlot(var1.thePlayer, (String)this.pattern[var3][0]) >= 0;
      }

      if (!var4) {
         this.finish(
            S.d("k1lv165WK1flV7VItBTDNQov4ThrI+knhfV6u+ml2XBVog==", -844079498)
               + this.placedCount()
               + S.d("JnM=", 587742499)
               + this.pattern.length
               + S.d("HxwYOODMGV5RJlr4muVilA==", -1179789717)
         );
         return null;
      }

      Recovered_13.Candidate var5 = this.choose(var1);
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

   private float[] aimAt(Minecraft var1, Recovered_13.Candidate var2) {
      boolean var3 = !this.blatant();
      EntityPlayerSP var4 = var1.thePlayer;
      if (var2.layer != this.active) {
         this.releaseSneak();
         this.active = var2.layer;
         this.aimWait = var3 ? delay(this.aimSpeed) : 0;
         this.sneakWait = 0;
      }

      if (var4.inventory.currentItem != var2.slot) {
         var4.inventory.currentItem = var2.slot;
         GameAccess.syncHeldItem(var1.playerController);
         this.swapWait = var3 ? delay(this.swapSpeed) : 0;
      }

      if (this.swapWait > 0) {
         this.swapWait--;
         return new float[]{Float.NaN, Float.NaN};
      }

      MovingObjectPosition var5 = trace(var1, var2.yaw, var2.pitch);
      if (var5 != null
         && var5.typeOfHit == MovingObjectType.BLOCK
         && var5.getBlockPos().offset(var5.sideHit).equals(var2.spot)
         && canPlace(var1, var4.getHeldItem(), var5.getBlockPos(), var5.sideHit)) {
         if (var1.theWorld.getBlockState(var5.getBlockPos()).getBlock() instanceof BlockBed) {
            if (!this.sneaking) {
               KeyBinding.setKeyBindState(var1.gameSettings.keyBindSneak.getKeyCode(), true);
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
            this.clickPos = var5.getBlockPos();
            this.clickFace = var5.sideHit;
            this.clickVec = var5.hitVec;
            this.pending = true;
            return new float[]{var2.yaw, var2.pitch};
         }
      } else {
         return null;
      }
   }

   private Recovered_13.Candidate choose(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      boolean var3 = !this.blatant();
      float var4 = var3 ? this.fov.getInt(360) : 360.0F;
      float var5 = wrap(var2.rotationYaw);
      float var6 = var2.rotationPitch;
      float var7 = wrap(RotationManager.get().getSentYaw());
      float var8 = RotationManager.get().getSentPitch();
      Vec3 var9 = var2.getPositionEyes(1.0F);
      ArrayList var10 = var3 ? new ArrayList<>(this.legitOrder) : new ArrayList();

      for (int var11 = 0; var11 < this.pattern.length && !var3; var11++) {
         var10.add(var11);
      }

      if (!var3) {
         final Vec3 var22 = var9;
         Collections.sort(var10, new Comparator<Integer>() {
            public int compare(Integer var1, Integer var2x) {
               int var3x = Integer.compare((Integer)Recovered_13.this.pattern[var2x][3], (Integer)Recovered_13.this.pattern[var1][3]);
               if (var3x != 0) {
                  return var3x;
               }

               double var4x = Recovered_13.centre(Recovered_13.this.target(var1)).squareDistanceTo(var22);
               double var6x = Recovered_13.centre(Recovered_13.this.target(var2x)).squareDistanceTo(var22);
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

            if (var23 < 0 || centre(this.target(var23)).squareDistanceTo(var9) > 20.25) {
               return null;
            }

            this.blatantBegun = true;
            break;
         }
      }

      for (int var25 : var10) {
         if (!this.done[var25]) {
            BlockPos var26 = this.target(var25);
            if ((var3 || !(centre(var26).squareDistanceTo(var9) > 30.25)) && (var3 || !this.keptForWayOut(var2, var25)) && (var3 || !this.openBelow(var25))) {
               int var14 = materialSlot(var2, (String)this.pattern[var25][0]);
               if (var14 >= 0) {
                  if (var2.getEntityBoundingBox().intersectsWith(new AxisAlignedBB(var26, var26.add(1, 1, 1)))) {
                     if (var3) {
                        return null;
                     }
                  } else {
                     ItemStack var15 = var2.inventory.getStackInSlot(var14);
                     ArrayList var16 = new ArrayList();

                     for (EnumFacing var20 : EnumFacing.values()) {
                        BlockPos var21 = var26.offset(var20.getOpposite());
                        if (!replaceable(var1, var21) && canPlace(var1, var15, var21, var20)) {
                           this.faceCandidates(var1, var16, var25, var26, var21, var20, var14, var9, var5, var6, var7, var8, var4);
                        }
                     }

                     Collections.sort(var16, new Comparator<Recovered_13.Candidate>() {
                        public int compare(Recovered_13.Candidate var1, Recovered_13.Candidate var2x) {
                           return Double.compare(var1.cost, var2x.cost);
                        }
                     });

                     for (Recovered_13.Candidate var28 : var16) {
                        MovingObjectPosition var29 = trace(var1, var28.yaw, var28.pitch);
                        if (var29 != null && var29.typeOfHit == MovingObjectType.BLOCK && var29.getBlockPos().offset(var29.sideHit).equals(var26)) {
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
      List<Recovered_13.Candidate> var2,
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
      AxisAlignedBB var14 = var1.theWorld.getBlockState(var5).getBlock().getSelectedBoundingBox(var1.theWorld, var5);
      if (var14 == null) {
         var14 = new AxisAlignedBB(var5, var5.add(1, 1, 1));
      }

      for (double var15 = 0.1; var15 <= 0.9; var15 += 0.2) {
         for (double var17 = 0.1; var17 <= 0.9; var17 += 0.2) {
            double var19;
            double var21;
            double var23;
            if (var6.getAxis() == Axis.Y) {
               var19 = var14.minX + (var14.maxX - var14.minX) * var15;
               var23 = var14.minZ + (var14.maxZ - var14.minZ) * var17;
               var21 = var6 == EnumFacing.UP ? var14.maxY - 0.001 : var14.minY + 0.001;
            } else if (var6.getAxis() == Axis.Z) {
               var19 = var14.minX + (var14.maxX - var14.minX) * var15;
               var21 = var14.minY + (var14.maxY - var14.minY) * var17;
               var23 = var6 == EnumFacing.SOUTH ? var14.maxZ - 0.001 : var14.minZ + 0.001;
            } else {
               var23 = var14.minZ + (var14.maxZ - var14.minZ) * var15;
               var21 = var14.minY + (var14.maxY - var14.minY) * var17;
               var19 = var6 == EnumFacing.EAST ? var14.maxX - 0.001 : var14.minX + 0.001;
            }

            if (!(var8.squareDistanceTo(new Vec3(var19, var21, var23)) > 20.25)) {
               double var25 = var19 - var8.xCoord;
               double var27 = var21 - var8.yCoord;
               double var29 = var23 - var8.zCoord;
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

                  if (var1.theWorld.getBlockState(var5).getBlock() instanceof BlockBed) {
                     var33 += 1000.0;
                  }

                  float var35 = RotationManager.get().getSentYaw() + delta(RotationManager.get().getSentYaw(), var31);
                  var2.add(new Recovered_13.Candidate(var3, var4, var7, var35, var32, var33));
               }
            }
         }
      }
   }

   private boolean findBed(Minecraft var1) {
      BlockPos var2 = new BlockPos(var1.thePlayer);

      for (int var3 = -8; var3 <= 8; var3++) {
         for (int var4 = -8; var4 <= 8; var4++) {
            for (int var5 = -8; var5 <= 8; var5++) {
               BlockPos[] var6 = bedParts(var1, var2.add(var3, var4, var5));
               if (var6 != null) {
                  BlockPos var7 = var6[0];
                  BlockPos var8 = var6[1];
                  Vec3 var9 = var1.thePlayer.getPositionVector();
                  boolean var10 = centre(var7).squareDistanceTo(var9) <= centre(var8).squareDistanceTo(var9);
                  BlockPos var11 = var10 ? var7 : var8;
                  BlockPos var12 = var10 ? var8 : var7;
                  this.origin = var11;
                  this.advance = EnumFacing.getFacingFromVector(var12.getX() - var11.getX(), 0.0F, var12.getZ() - var11.getZ());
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
      IBlockState var2 = var0.theWorld.getBlockState(var1);
      if (!(var2.getBlock() instanceof BlockBed)) {
         return null;
      } else {
         EnumFacing var3 = (EnumFacing)var2.getValue(BlockBed.FACING);
         BlockPos var4 = var2.getValue(BlockBed.PART) == EnumPartType.FOOT ? var1 : var1.offset(var3.getOpposite());
         IBlockState var5 = var0.theWorld.getBlockState(var4);
         if (var5.getBlock() instanceof BlockBed && var5.getValue(BlockBed.PART) == EnumPartType.FOOT) {
            EnumFacing var6 = (EnumFacing)var5.getValue(BlockBed.FACING);
            BlockPos var7 = var4.offset(var6);
            IBlockState var8 = var0.theWorld.getBlockState(var7);
            return var8.getBlock() instanceof BlockBed && var8.getValue(BlockBed.PART) == EnumPartType.HEAD ? new BlockPos[]{var4, var7} : null;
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
      return (var1.getX() - this.origin.getX()) * this.advance.getFrontOffsetX() + (var1.getZ() - this.origin.getZ()) * this.advance.getFrontOffsetZ();
   }

   private int across(BlockPos var1) {
      return (var1.getX() - this.origin.getX()) * this.row.getFrontOffsetX() + (var1.getZ() - this.origin.getZ()) * this.row.getFrontOffsetZ();
   }

   private boolean keptForWayOut(EntityPlayerSP var1, int var2) {
      int var3 = (Integer)this.pattern[var2][2];
      int var4 = (Integer)this.pattern[var2][1];
      if (var3 >= 1 && var4 == 0) {
         BlockPos var5 = new BlockPos(var1.posX, var1.posY, var1.posZ);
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
      double var2 = (var1.posX - (this.origin.getX() + 0.5)) * this.row.getFrontOffsetX()
         + (var1.posZ - (this.origin.getZ() + 0.5)) * this.row.getFrontOffsetZ();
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
      if (S.d("1ALeVAbfQFY=", 1896265916).equals(var2)) {
         return innerRound(var0, "", var6);
      }

      ArrayList var7 = new ArrayList();
      if (!S.d("V+tlZUynfDKDKAPTXh5LiY3n", 68190144).equals(var2) && !S.d("US9SZvgLhn0JMLD0A1l+A06dSLXpVBjFONE=", -1857628261).equals(var2)) {
         for (int var8 = 0; var8 < var0.length; var8++) {
            if (!var1.equals(var0[var8][0])) {
               var7.add(var8);
            }
         }
      } else {
         var7.addAll(innerRound(var0, var1, var6));
      }

      if (S.d("tZ6wpNK37dWg0Q+VqeACQ4Ak", -813421161).equals(var2)) {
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
      BlockPos var2 = this.target(var1).down();

      for (int var3 = 0; var3 < this.pattern.length; var3++) {
         if (!this.done[var3] && var3 != var1 && this.target(var3).equals(var2)) {
            return true;
         }
      }

      return false;
   }

   private static Vec3 centre(BlockPos var0) {
      return new Vec3(var0.getX() + 0.5, var0.getY() + 0.5, var0.getZ() + 0.5);
   }

   private BlockPos target(int var1) {
      return this.spotOf(this.pattern[var1]);
   }

   private BlockPos spotOf(Object[] var1) {
      int var2 = (Integer)var1[1];
      int var3 = (Integer)var1[2];
      int var4 = (Integer)var1[3];
      return this.origin
         .add(
            this.advance.getFrontOffsetX() * var4 + this.row.getFrontOffsetX() * var2,
            var3,
            this.advance.getFrontOffsetZ() * var4 + this.row.getFrontOffsetZ() * var2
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
      Conditions.message(S.d("EssZkzavBX7/mbJFDf7JqKzwFva0JYWU", -1909178194), var1);
   }

   private static boolean replaceable(Minecraft var0, BlockPos var1) {
      return var0.theWorld.getBlockState(var1).getBlock().isReplaceable(var0.theWorld, var1);
   }

   private static boolean canPlace(Minecraft var0, ItemStack var1, BlockPos var2, EnumFacing var3) {
      return var1 != null
         && var1.getItem() instanceof ItemBlock
         && ((ItemBlock)var1.getItem()).canPlaceBlockOnSide(var0.theWorld, var2, var3, var0.thePlayer, var1);
   }

   private static int materialSlot(EntityPlayerSP var0, String var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var0.inventory.getStackInSlot(var2);
         if (var3 != null && var3.stackSize > 0 && var3.getItem() instanceof ItemBlock && matchesMaterial(((ItemBlock)var3.getItem()).getBlock(), var1)) {
            return var2;
         }
      }

      return -1;
   }

   private static boolean matchesMaterial(Block var0, String var1) {
      if (S.d("9wtVQ0/dywg=", 1758477438).equals(var1)) {
         return var0 == Blocks.wool;
      } else if (S.d("7j+RCpkXFl4sNNz1", 658594994).equals(var1)) {
         return var0 == Blocks.planks || var0 == Blocks.log || var0 == Blocks.log2;
      } else {
         return !S.d("N5jgQv4p38ZXdH612PRRR4gX9iT7C+SHhPQ=", 1000548914).equals(var1)
            ? var0 == Blocks.end_stone
            : var0 == Blocks.stained_glass || var0 == Blocks.glass;
      }
   }

   private static MovingObjectPosition trace(Minecraft var0, float var1, float var2) {
      float var3 = MathHelper.cos(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var4 = MathHelper.sin(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = -MathHelper.cos(-var2 * (float) (Math.PI / 180.0));
      float var6 = MathHelper.sin(-var2 * (float) (Math.PI / 180.0));
      Vec3 var7 = var0.thePlayer.getPositionEyes(1.0F);
      Vec3 var8 = var7.addVector(var4 * var5 * 4.5, var6 * 4.5, var3 * var5 * 4.5);
      return var0.theWorld.rayTraceBlocks(var7, var8, false, false, false);
   }

   private void releaseSneak() {
      if (this.sneaking) {
         Minecraft var1 = Minecraft.getMinecraft();
         KeyBinding.setKeyBindState(var1.gameSettings.keyBindSneak.getKeyCode(), Keyboard.isKeyDown(var1.gameSettings.keyBindSneak.getKeyCode()));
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
      return MathHelper.wrapAngleTo180_float(var1 - var0);
   }

   @SubscribeEvent
   public void onRenderOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && this.started
         && var2.thePlayer != null
         && !var2.gameSettings.showDebugInfo
         && this.done != null) {
         int var3 = 0;

         for (boolean var7 : this.done) {
            if (var7) {
               var3++;
            }
         }

         ProgressBar.draw(
            var1.resolution,
            S.d("gXCrPzRiaiTpRhczEONyA4aBrKjt3DjMdAk=", 1214756383) + var3 + S.d("Jpw=", 503137543) + this.done.length,
            (float)var3 / this.done.length
         );
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      BlockPos var3 = this.shown;
      if (this.enabled.getBoolean() && var3 != null && var2.theWorld != null) {
         Theme.refresh();
         int var4 = Theme.accent();
         double var5 = var2.getRenderManager().viewerPosX;
         double var7 = var2.getRenderManager().viewerPosY;
         double var9 = var2.getRenderManager().viewerPosZ;
         AxisAlignedBB var11 = new AxisAlignedBB(
            var3.getX() - var5, var3.getY() - var7, var3.getZ() - var9, var3.getX() + 1 - var5, var3.getY() + 1 - var7, var3.getZ() + 1 - var9
         );
         GlStateManager.pushMatrix();
         GlStateManager.disableTexture2D();
         GlStateManager.disableLighting();
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.disableDepth();
         GlStateManager.depthMask(false);
         GlStateManager.color((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, 0.9F);
         GL11.glLineWidth(1.5F);
         RenderGlobal.drawSelectionBoundingBox(var11);
         GL11.glLineWidth(1.0F);
         GlStateManager.depthMask(true);
         GlStateManager.enableDepth();
         GlStateManager.disableBlend();
         GlStateManager.enableTexture2D();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.popMatrix();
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
