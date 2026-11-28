package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.core.event.WorldEvent;
import com.snowy.gui.ProgressBar;
import com.snowy.gui.Theme;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.Gradient;
import com.snowy.util.InboundPackets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_04411667;
import net.minecraft.unmapped.C_11134548;
import net.minecraft.unmapped.C_15815210;
import net.minecraft.unmapped.C_19265696;
import net.minecraft.unmapped.C_23708450;
import net.minecraft.unmapped.C_24384787;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_24720596;
import net.minecraft.unmapped.C_24866764;
import net.minecraft.unmapped.C_26036426;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_27971442;
import net.minecraft.unmapped.C_28786548;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_47465897;
import net.minecraft.unmapped.C_49122968;
import net.minecraft.unmapped.C_50456764;
import net.minecraft.unmapped.C_53672520;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_64041439;
import net.minecraft.unmapped.C_75957563;
import net.minecraft.unmapped.C_76792751;
import net.minecraft.unmapped.C_81592558;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_89604096;
import net.minecraft.unmapped.C_90362304;
import net.minecraft.unmapped.C_93396801;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_96603444;
import net.minecraft.unmapped.C_97448347;
import net.minecraft.unmapped.C_98608386;
import net.minecraft.unmapped.C_98888256;
import net.minecraft.unmapped.C_75957563.C_68309369;
import net.minecraft.unmapped.C_98608386.C_61305662;
import org.lwjgl.opengl.GL11;

public final class z {
   public static final String CAT = S.d("SeV4yE2vohqZE+xFPB4l0Q==", 780874425);
   private static final String NAME = S.d("U0b5wVzVkntmfY4OpxmRsSyP", 79260767);
   public static final String NONE = S.d("3cz9jJsmPE0=", -2089110358);
   public static final String CANCEL = S.d("RJeDCLVa5xRpMD7G", -847445103);
   public static final String DELAY = S.d("k/Re0fjURvZtJQ==", -65186591);
   public static final String SILENT = S.d("rNMScdpcTPlUtWAd", 1772177856);
   public static final String LEGIT = S.d("jvaNXcB48mBzYw==", 391498229);
   public static final String SWAP = S.d("hjnTnpXjsxA=", -911980422);
   public static final String BLUETOOTH = S.d("hsfcPMU6oyfmUoRzJzS+DlaP", -378694438);
   private static z instance;
   private final Property enabled;
   private final Property range;
   private final Property speed;
   private final Property ignoreVelocity;
   private final Property surroundings;
   private final Property toolCheck;
   private final Property whitelist;
   private final Property blockZapper;
   private final Property moveFix;
   private final Property showTarget;
   private final Property showProgress;
   private final Property mode;
   private final Property bluetoothNuke;
   private C_32594356 swapPos;
   private C_28786548 swapFace;
   private float swapProgress;
   private z.Operation operation;
   private z.MiningState lastState = z.MiningState.IDLE;
   private String lastReason = "";
   private final List<C_32594356> bedWhitelist = Collections.synchronizedList(new ArrayList<>());
   private volatile C_32594356 targetBed;
   private boolean isBed;
   private int savedSlot = -1;
   private int ourSlot = -1;
   private C_32594356 failedPos;
   private long failedAt;
   private static final long FAILED_COOLDOWN_MS = 3000L;
   private int aimedTick = Integer.MIN_VALUE;
   private boolean engaged;
   private boolean heldAttack;
   private boolean heldUse;
   private volatile boolean waitingForStart;
   private volatile int whitelistIn;
   private long lastBedBrokenAt;
   private volatile InboundPackets.Hold delayHold;

   public z(Configuration var1) {
      instance = this;
      Claims.register(this, 1000, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 != Claims.Resource.CLICKS && z.this.enabled.getBoolean() && z.this.targetBed != null;
         }
      });
      this.enabled = var1.get(
         S.d("DP4NA3fzqnLdnniYpE6OrA==", -861054208),
         S.d("ZpqLd6RRa3PVoiGTNDY=", 1436050871),
         false,
         S.d("CQM+LANw19lgMNo7xfR9MbWDblq0uilLqFv4w7kMwho77YKmpU5QPO/LKnQ7gFd6FQGyEeUCrAsgj5viW09crpiNFJGv4p8KX+2VUlIpV+87R7+vP1w=", -1188441678)
      );
      var1.getCategory(S.d("dpKcBSIJRqmw5nkzjOs+0w==", -1939265723)).remove(S.d("sElITT8OOb50jWpLYUUsA2KpNbC1Bq1c", 82063043));
      this.range = var1.get(
         S.d("w4KYtSktXjS+VvFKdGrmdA==", -140158045),
         S.d("gDrac4PHo4oP/A==", -473409321),
         4.5,
         S.d("55lEB5h381ecl3SQiDDjnjPwjE0aBs32M/bE5xyGGAuKRS58PqEnKBmwyL/pEg1pk33fQw==", -406737587),
         3.0,
         6.0
      );
      Property var2 = var1.getCategory(S.d("D8nycDbe3mbm9yEGZidSpg==", -2094841356)).get(S.d("JCym+QhVINF6gg==", -819002003));
      double var3 = 1.0;
      if (var2 != null && var2.getType() == Property.Type.INTEGER) {
         var3 = 1.0 / (1.0 - 0.3 * var2.getInt(0) / 100.0);
         var1.getCategory(S.d("pyjm72e1ElwWNPbcdsHuwA==", -998061093)).remove(S.d("L5fCUilLVczf2w==", -773167747));
      }

      this.speed = var1.get(
         S.d("QEmwwmAU/pssLytl7JeJlA==", 437394101),
         S.d("QsDZMfz5PCg0lA==", 1533627380),
         1.0,
         S.d("6PQc5erZGcN6Tw4bDqZ7mFua2QvT06GRDDTceDjZ1aZypmnrqfw97t/oOinnag==", -1431437916),
         1.0,
         3.0
      );
      if (var2 != null && var2.getType() == Property.Type.INTEGER) {
         this.speed.set(Math.round(var3 * 100.0) / 100.0);
      }

      this.ignoreVelocity = var1.get(
         S.d("TSrs8utp6v43G39uHC8/cA==", -641075560),
         S.d("v6dK9wLjMjqqjg+DdgxDshOrv2GeYIpchoim3kPk", -1078607557),
         S.d("NC3NZr4ds9E=", -413029325),
         S.d(
            "asbWtkjcINwpLue2fcOySJNtqFCXy1IX4MMb9QlYc95wJ7dui96qQQvv9OMj7rVVQx8TdtFFjvT3F/ReuxvuLq7oBx6gWVO3d6MwYK2owp5utT9ePv0ZyKWcUVTy30zKD2KahV7gPY0rNrufaRtr5ItnhZT8V4z1PPrn5zzf6TA7q2M6dUzQ3K8fYOA0S/cywnfaAVj1gT4IYAWDgXbFK3VKGh18nrG4eVUu3twKxhSfIkdpWm4K20il3yHU8ZV0/WRp1lPC5fIg2YBai0GRM3uWvJZCnCc/OBhxGXSiISIWfVSTmCRDz8e0RgxQfmQE",
            312862185
         ),
         new String[]{S.d("TPpuRvctbnc=", 788922545), S.d("wjrUeVodCvqLtEcW", -70687531), S.d("mGY1HAyjfmU5Qg==", -1045491206)}
      );
      this.surroundings = var1.get(
         S.d("bUnn/o01dWib5/4tGjr8fg==", 270235599),
         S.d("0Mdea860bTvOMl+igdcHbdRT4k4Jqo2n", -349251327),
         true,
         S.d("cJdUJcJSesBz6QR442HkJDEnmnNSBjvf9rJcTUIdu2cdSB06m9/Ob0bJRgIlWDYC7PYUiHKsjl6UOKME5IAJegB5HmweLpqALUkbrsoKf7Mc2A==", 1502465325)
      );
      this.toolCheck = var1.get(
         S.d("t/NMM3Djdumtg3CwuIh7fA==", 1949837792),
         S.d("WvSvJ7b3UbTVhxKiFFpzpjY73iE=", 1612103382),
         true,
         S.d(
            "gCmRH2wVXDV9czm/fe+CV7/oiMAKurE3FxqesuupUNRLJ4kxN8ZJ49k+kHTfYaRA2KnfBa+dr/cLIbKRtqGYDuaOMdJZcoL9x4rHbJ5oDQgoLY4vmKjGdpAU4HICmH0WIYDPkwud1JE=",
            -53825798
         )
      );
      this.whitelist = var1.get(
         S.d("aD8LvPEpvq0jE6eEjRrL3Q==", 88611790),
         S.d("+cyAcrgGdOuH3uq2d3aAXpp/", -1833410953),
         true,
         S.d("gK6DL/BaLek8liJgM5dTcCRP6EJWantOsDB/OOAFWoGH+GAEvlboolrg2xiDl7BhF19X3w==", 1459840502)
      );
      var1.getCategory(S.d("MsXKhujLwssrSTlVRU0Vvg==", -1857720677)).remove(S.d("BscGpd17S5wDsg==", -366173722));
      this.blockZapper = var1.get(
         S.d("wD2oDcnUnhlJRX+niN14tw==", 2088432833),
         S.d("VzK9KVJl16pny7v9fBavHpf9b4pTrN94", 1272712453),
         false,
         S.d("Sf1fkejkEwtDcvKZ0MJpAvPwnzhpudsgTarESRQ7PRdoaVpKkBYSS0XH48mkKM1WOUNklj3Q6mOuq37p7AUhzj4LHGjYxGqrB/sP92XHDVLKvw==", 357299206)
      );
      this.moveFix = var1.get(
         S.d("Fm9wiyWgSZQ7QIdUmpdzRw==", -1376072116),
         S.d("VpVtNO02CJcQbtUmrxXxqQ==", 2034695139),
         S.d("VCEQrcqUWKEsTexD", -202698661),
         S.d(
            "8s7S8kmsRYO7GcKuF2bMOn2SkYFJ7a+OG8t3Q4egHbZk2COP8sjs9CeOUjUb1AJN+xlyfPGC5lxwdRu92vlUdyVnoVTHRzesK6gw6uvfLj7Vxq2ESrgwJc/JBG708q2HgIPbyGDNxuu3mBhdn+JpPSB3+n41KbbApxhd0pr2gfeG6s/DXAVNl6KEBbLi7Wy3swvzvQeuVhyTdbKS1cFhRJUTb3SDsaF9fqO46MuEOOYiBotaLRpIUbpb",
            -1133616049
         ),
         new String[]{S.d("fJS+8mk6u2c=", 140212163), S.d("dQEj2V4PejzQRz7K", 300811288)}
      );
      Property var5 = var1.getCategory(S.d("DvzuOM6AvSlyJsRkVJ8h+A==", -1864522057)).get(S.d("BNiPTeOFOvuqxpRFFLYgiKz6LYOUGQ==", -1840332906));
      Property var6 = var1.getCategory(S.d("dBjuFNjh2ZZa6Ec84Ml8Dg==", -312277120)).get(S.d("Lq2emCwtLJx3JwtuGZi5zNYGneXs9ZuAaCs=", -979709720));
      boolean var7 = var5 == null || var5.getType() != Property.Type.STRING || !S.d("LPryKJboL4c=", 928020836).equals(var5.getString());
      boolean var8 = var6 == null || var6.getType() != Property.Type.STRING || !S.d("OoYSleDQb6w=", 1314783319).equals(var6.getString());
      if (var5 != null && var5.getType() == Property.Type.STRING) {
         var1.getCategory(S.d("eHK3xaxn1tng/7g/hPODKQ==", 1487751145)).remove(S.d("0u3et5DkKDOC0HySZjK718LkL3HFUQ==", 354187928));
      }

      if (var6 != null && var6.getType() == Property.Type.STRING) {
         var1.getCategory(S.d("vZsvKcyyCbXCb1TujAzcQA==", -1932846441)).remove(S.d("wPCxlm9Z7eymLdP422NQ155zcnY8ajGys6g=", 8084479));
      }

      this.showTarget = var1.get(
         S.d("kWIDvld6J1cryn7Ul2kb4Q==", -1046422625),
         S.d("dFGvwTpCk5qmdcQ9cOMnD4BRJ7yiDg==", -801262876),
         var7,
         S.d("jrqN2PFEGZ87IN5SKlPP93jJEl1speGquFApXUKOHECIbqytUdPN3yUwxgrovNKgCE5lIsGqsftoUxGABV3ANQ==", -1953366501)
      );
      this.showProgress = var1.get(
         S.d("ufOxH5GrKa/ZaE2vKWn9bA==", -2047969085),
         S.d("Dl6YNQn6530FPyN5jtUaOPFprPncw/IslBk=", 767860926),
         var8,
         S.d("+I2E1sJO4Yots2VbHGsWJfPJIQsUIU2cVAz4Sxoj/yOd/Fr9SjBwoyYMYljuo8KdV8fg9kpV3YeaQ/iMK2Yo6AkWevN3Ng==", 369041643)
      );
      Property var9 = var1.getCategory(S.d("tPxSrnb41Un8xiQv0S9S+g==", 1728895023)).get(S.d("miEqz8Juy2sLm3SQkZZXf05fMFgXBXNFMAfpSg==", -194073427));
      boolean var10 = var9 != null && var9.getType() == Property.Type.BOOLEAN && var9.getBoolean();
      if (var9 != null && var9.getType() == Property.Type.BOOLEAN) {
         var1.getCategory(S.d("GfkJ4h4BJc1J19dBnCFSEQ==", -1007582109)).remove(S.d("ZyiFjUP845wvrt7Tzp56VD824vcBbBAxyL3WWQ==", 981928042));
      }

      Property var11 = var1.getCategory(S.d("DtFNA596d0wvHQvAoBo49Q==", -17201490)).get(S.d("060fVD9Ia0s=", -1988716041));
      if (var11 != null
         && var11.getType() == Property.Type.STRING
         && !S.d("Tdd0qzEyWAzvmg==", -959477138).equals(var11.getString())
         && !S.d("DmZqnUPg+mQ=", -469258196).equals(var11.getString())) {
         if (S.d("W4dix/1FDyWvmvyzwhBFMPl/", 948037744).equals(var11.getString())) {
            var10 = true;
         }

         var11.set(S.d("P1VbTBbo6tdLQg==", -2142978916));
      }

      this.mode = var1.get(
         S.d("v0G9BpTxykK2sGSi2M/KUQ==", 246746504),
         S.d("l/SMBdhfOWI=", -33473599),
         S.d("hiuIk3IuJDDQ4A==", -2066921744),
         S.d(
            "2d2TNKFx7tMA1mkb9R3tD6z+443GAMf3qKcQO5p8XdhCf5J/N79PFWJWiPQpo+z3ZWkztsk37TOEaycd7eut+0dj7NaqeLIR1Q6C0w/z8KBfNj+wQ8xdwey+pbp0ILh3JN0ICDrikVnWFeV4CboLKzQFaK232mLVqnsi3Md6NKqbMq/G5tLftOmC3VcjGYL/b+NHPSgl5az0id0IKouVGjMGl9xhMj1t6X+sIwfApkao11FtxrQN5u3dev6bD9sO/3mDo6SMJlJfNT8ZRWeWEwrW5M8bi5EJ",
            -1646346965
         ),
         new String[]{S.d("At5eNE1F4aviBg==", -689210521), S.d("BzCheqjIfSk=", 1734012013)}
      );
      this.bluetoothNuke = var1.get(
         S.d("2oAkMOenZ390yyWl7OG9lA==", 722220590),
         S.d("Wr5ZZ3P4GluF/aIKCCCHn2S0naVGRMjqvO/MLg==", -2122933027),
         var10,
         S.d(
            "XrjdMCTcibu1S5u+zPnGooe9fqwWR56MdBxUNqTqXAzYZaOII72sPQBSYw9MCOWMr8y6tkmqtv9QOylFc+cn4UVBbLsEJl3pCG3c1onGhaMJmsqadMVldHuIaedKBCAcfQyzGKxOlgUskL+bIMhIqOJT2MYmWg/V1i2b0WxVmjQ5IaWV8bGQW9fZezkwQA==",
            -657649328
         )
      );
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(C_03562565<?> var1) {
            if (var1 instanceof C_24866764 && z.this.waitingForStart) {
               z.this.waitingForStart = false;
               z.this.whitelistIn = 20;
            }
         }
      });
      InboundPackets.filter(
         new InboundPackets.Filter() {
            @Override
            public boolean drop(C_03562565<?> var1) {
               Minecraft var2x = Minecraft.m_20213497();
               return z.this.enabled.getBoolean()
                  && z.this.targetBed != null
                  && S.d("3ahgIwiP6Gp6JTZ2", 27054393).equals(z.this.ignoreVelocity.getString())
                  && var1 instanceof C_27971442
                  && var2x.f_28396371 != null
                  && ((C_27971442)var1).m_74342766() == var2x.f_28396371.m_27036738()
                  && ((C_27971442)var1).m_20197962() > 0;
            }
         }
      );
      InboundPackets.watch(
         new InboundPackets.Watcher() {
            @Override
            public void seen(C_03562565<?> var1) {
               Minecraft var2 = Minecraft.m_20213497();
               if (z.this.enabled.getBoolean()
                  && z.this.targetBed != null
                  && S.d("T1Vdauj8Q2oTUw==", 1298581126).equals(z.this.ignoreVelocity.getString())
                  && z.this.delayHold == null
                  && var2.f_28396371 != null) {
                  boolean var3 = var1 instanceof C_27971442
                        && ((C_27971442)var1).m_74342766() == var2.f_28396371.m_27036738()
                        && ((C_27971442)var1).m_20197962() > 0
                     || var1 instanceof C_04411667
                        && (((C_04411667)var1).m_40370179() != 0.0F || ((C_04411667)var1).m_03717471() != 0.0F || ((C_04411667)var1).m_62577504() != 0.0F);
                  if (var3) {
                     z.this.delayHold = InboundPackets.hold(S.d("FcrzXK8nR0elHuzNl3K8LB/3", 682591970), new InboundPackets.Rule() {
                        @Override
                        public boolean matches(C_03562565<?> var1) {
                           if (var1 instanceof C_26036426) {
                              return false;
                           }

                           if (!(var1 instanceof C_11134548)) {
                              return true;
                           }

                           Minecraft var2x = Minecraft.m_20213497();
                           C_11134548 var3x = (C_11134548)var1;
                           return var2x.f_26407825 != null && var3x.m_16748207(var2x.f_26407825) == var2x.f_28396371 && var3x.m_59227312() == 2;
                        }
                     });
                  }
               }
            }
         }
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property rangeProp() {
      return this.range;
   }

   public Property speedProp() {
      return this.speed;
   }

   public Property ignoreVelocityProp() {
      return this.ignoreVelocity;
   }

   public Property surroundingsProp() {
      return this.surroundings;
   }

   public Property toolCheckProp() {
      return this.toolCheck;
   }

   public Property whitelistProp() {
      return this.whitelist;
   }

   public Property blockZapperProp() {
      return this.blockZapper;
   }

   public Property moveFixProp() {
      return this.moveFix;
   }

   public Property showTargetProp() {
      return this.showTarget;
   }

   public Property showProgressProp() {
      return this.showProgress;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property bluetoothNukeProp() {
      return this.bluetoothNuke;
   }

   public boolean isBluetooth() {
      return this.bluetoothNuke.getBoolean();
   }

   private boolean isSwap() {
      return !this.isBluetooth() && S.d("Rm4kp/PHnUc=", 1998257507).equals(this.mode.getString());
   }

   public static String bluetoothState() {
      z var0 = instance;
      if (var0 == null) {
         return S.d("RgecOIXNP+0=", 310906583);
      }

      z.Operation var1 = var0.operation;
      return (
            var1 == null
               ? S.d("ExN3vjby/3Q=", 1710100202)
               : var1.state
                  + S.d("vxw=", -463250211)
                  + var1.pos
                  + S.d("xQo=", 205754163)
                  + Math.round(var1.withTool() * 100.0F)
                  + S.d("c/6LT1WwDQw=", -1506974046)
                  + var1.elapsed
         )
         + S.d("zMjiH2gIb8XdD+US9XeGzQ==", 539333399)
         + var0.lastState
         + S.d("cYY=", 308708608)
         + var0.lastReason
         + S.d("9Zk=", -87140737);
   }

   private void startOperation(Minecraft var1, C_32594356 var2, C_28786548 var3) {
      C_57778754 var4 = var1.f_28396371;
      C_15815210 var5 = var1.f_26407825.m_77852500(var2);
      int var6 = toolSlot(var4, var5.m_41958956());
      C_88708284 var7 = var4.f_29439708.m_87969967(var6);
      boolean var8 = S.d("LP7qcI2xrH4=", -2137314564).equals(this.mode.getString());
      int var9 = var4.f_29439708.f_13682807;
      if (var8 && var6 >= 0 && var6 <= 8 && var9 != var6) {
         var4.f_29439708.f_13682807 = var6;
      }

      syncHeldItem(var1);
      var1.m_55181026().m_43500316(new C_98608386(C_61305662.f_00180718, var2, var3));
      var4.m_68509015();
      var1.m_55181026().m_43500316(new C_98608386(C_61305662.f_86491769, var2, var3));
      if (var8 && var4.f_29439708.f_13682807 != var9) {
         var4.f_29439708.f_13682807 = var9;
         syncHeldItem(var1);
      }

      z.Operation var10 = new z.Operation(
         var2, var1.f_26407825, var4.f_11819711, var5.m_41958956(), var7 == null ? null : var7.m_23235460(), var6, var5.m_41958956() instanceof C_75957563
      );
      var10.toolRate = breakDelta(var1, var5, var2, var6, var4.f_47825615);
      var10.reached = !var8 && var4.f_29439708.f_13682807 != var6 ? 0.0F : var10.toolRate;
      this.operation = var10;
      this.lastState = z.MiningState.MINING;
      this.lastReason = S.d("3mfaJGrz8qYN4yfUi60=", -1165351533);
      this.engaged = false;
      this.targetBed = null;
      if (var8) {
         this.savedSlot = -1;
         this.ourSlot = -1;
      }
   }

   private boolean tickOperation(Minecraft var1) {
      z.Operation var2 = this.operation;
      if (var2 == null) {
         return false;
      }

      C_57778754 var3 = var1.f_28396371;
      boolean var4 = var3.m_13836848() || var3.f_77844715.f_77637162 && !var3.f_77844715.f_63336874;
      if (!this.enabled.getBoolean() || !this.isBluetooth() || !var3.m_48190713() || var4) {
         this.endOperation(
            var1, z.MiningState.INVALIDATED, var3.m_48190713() && !var4 ? S.d("He+ZAsTLrQ23cOIZEWEsIduOHLUWIvoj", 989437767) : S.d("rcI/RhOyG2w=", 1630011893)
         );
         return false;
      }

      if (var1.f_26407825 != var2.world || var3.f_11819711 != var2.dimension) {
         this.endOperation(var1, z.MiningState.INVALIDATED, S.d("x1KOCqPmofL46BKgjLtZg5fVOZklvUv1w0o=", 1144406502));
         return false;
      }

      if (!var1.f_26407825.m_09893682(var2.pos)) {
         this.endOperation(var1, z.MiningState.INVALIDATED, S.d("Iox1l5QvLkHF1kFEzC3fJFNdT7S829wKbGXvhvfBs99MeRVaUGZ5Ju33APpQjA==", 573413379));
         return false;
      }

      C_81592558 var5 = var1.f_26407825.m_77852500(var2.pos).m_41958956();
      if (var5.m_80029306() == C_89604096.f_74758574) {
         boolean var11 = var2.reached >= 0.7F;
         this.endOperation(
            var1, var11 ? z.MiningState.COMPLETED : z.MiningState.INVALIDATED, var11 ? S.d("c8RTwbGg1sv+G4Zu", -8350367) : S.d("yBfREm87GGc=", 304581496)
         );
         if (var2.bed) {
            this.lastBedBrokenAt = System.currentTimeMillis();
         }

         return false;
      } else {
         if (var5 != var2.block) {
            this.endOperation(var1, z.MiningState.INVALIDATED, S.d("FphSLRgmVVXWv6ZK78I=", -530852578));
            return false;
         }

         var2.elapsed++;
         if (S.d("BvZLNjE6HHk=", 1239607259).equals(this.mode.getString())) {
            var2.state = z.MiningState.MINING;
            float var6 = var2.toolRate * (var2.elapsed + 1);
            var2.reached = Math.max(var2.reached, var6);
            if (var6 >= 1.0F && ++var2.overdue > 20) {
               this.failedPos = var2.pos;
               this.failedAt = System.currentTimeMillis();
               this.endOperation(
                  var1, z.MiningState.INVALIDATED, S.d("Y5fWaoWrZzFL0i0e57Rz/4ZjuAlXxMruQr/BYqC/QEnYuzr/hnUn1qptcL6C/EawZ6NuBvmZCA8=", -1599054112)
               );
               return false;
            }
         } else {
            C_88708284 var10 = var3.m_68650840();
            boolean var7 = (var10 == null ? null : var10.m_23235460()) == var2.tool;
            float var8 = var5.m_04780401(var3, var1.f_26407825, var2.pos);
            if (var7) {
               var2.toolRate = var8;
            }

            var2.state = var7 ? z.MiningState.MINING : z.MiningState.PAUSED;
            float var9 = var8 * (var2.elapsed + 1);
            var2.reached = Math.max(var2.reached, var9);
            if (var7 && var9 >= 1.0F && ++var2.overdue > 20) {
               this.failedPos = var2.pos;
               this.failedAt = System.currentTimeMillis();
               this.endOperation(
                  var1, z.MiningState.INVALIDATED, S.d("vZjFILRjjpAG4XiYubnvLuk87abJuvYESoZdqlP9MInBHhLLjk10AxAodneA799/7wLvlsqtKFI=", -2037585760)
               );
               return false;
            }
         }

         var1.f_26407825.m_97254881(var3.m_27036738(), var2.pos, (int)(var2.withTool() * 10.0F) - 1);
         return true;
      }
   }

   private void endOperation(Minecraft var1, z.MiningState var2, String var3) {
      z.Operation var4 = this.operation;
      this.operation = null;
      this.lastState = var2;
      this.lastReason = var3;
      if (var4 != null) {
         if (var1.f_26407825 != null && var1.f_28396371 != null) {
            var1.f_26407825.m_97254881(var1.f_28396371.m_27036738(), var4.pos, -1);
            if (var1.f_28396371.f_29439708.f_13682807 != var4.toolSlot) {
               this.savedSlot = -1;
            }
         }
      }
   }

   @SubscribeEvent
   public void onWorldLoad(WorldEvent.Load var1) {
      if (this.operation != null) {
         this.operation = null;
         this.lastState = z.MiningState.INVALIDATED;
         this.lastReason = S.d("099xnxXuXux5pKUTVfyM98KX0NKx2sttdO8=", 2043325308);
      }

      this.swapPos = null;
   }

   private void tickSwap(Minecraft var1, C_32594356 var2, C_28786548 var3) {
      C_57778754 var4 = var1.f_28396371;
      C_15815210 var5 = var1.f_26407825.m_77852500(var2);
      int var6 = toolSlot(var4, var5.m_41958956());
      this.ourSlot = var6;
      if (!var2.equals(this.swapPos)) {
         this.swapPos = var2;
         this.swapFace = var3;
         this.swapProgress = 0.0F;
         this.swapWithTool(var1, var6, new C_98608386(C_61305662.f_00180718, var2, var3));
      }

      this.swapProgress = this.swapProgress + breakDelta(var1, var5, var2, var6, var4.f_47825615) * times(var4);
      var1.f_49464910.m_96196664(var2, var3);
      if (this.swapProgress >= 1.0F) {
         this.swapWithTool(var1, var6, new C_98608386(C_61305662.f_86491769, var2, var3));
         C_81592558 var7 = var5.m_41958956();
         if (var7.m_80029306() != C_89604096.f_74758574) {
            var1.f_26407825.m_80788745(2001, var2, C_81592558.m_27505127(var5));
            var1.f_26407825.m_31139476(var2);
         }

         if (var7 instanceof C_75957563) {
            this.lastBedBrokenAt = System.currentTimeMillis();
         }

         this.swapPos = null;
         this.targetBed = null;
      }
   }

   private void swapWithTool(Minecraft var1, int var2, C_03562565<?> var3) {
      C_57778754 var4 = var1.f_28396371;
      int var5 = var4.f_29439708.f_13682807;
      if (var2 >= 0 && var2 <= 8 && var5 != var2) {
         var4.f_29439708.f_13682807 = var2;
         syncHeldItem(var1);
      }

      var4.m_68509015();
      var1.m_55181026().m_43500316(var3);
      if (var4.f_29439708.f_13682807 != var5) {
         var4.f_29439708.f_13682807 = var5;
         syncHeldItem(var1);
      }
   }

   private boolean ownsRotation() {
      if (!this.enabled.getBoolean()) {
         return false;
      }

      Minecraft var1 = Minecraft.m_20213497();
      return this.engaged || var1.f_28396371 != null && this.aimedTick == var1.f_28396371.f_41909716;
   }

   public static boolean blocksLeftClick() {
      z var0 = instance;
      return var0 != null && var0.ownsRotation();
   }

   public static boolean blocksRightClick() {
      z var0 = instance;
      return var0 != null && var0.ownsRotation() && !var0.heldUse;
   }

   public static boolean isDigging() {
      z var0 = instance;
      return var0 != null && var0.engaged && !var0.heldUse;
   }

   public static float times(C_57778754 var0) {
      z var1 = instance;
      return var1 != null && !Recovered_14.decidesSpeed(var0) ? (float)var1.speed.getDouble(1.0) : Recovered_14.fatigueSpeed(var0);
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         Minecraft var2 = Minecraft.m_20213497();
         if (var2.f_28396371 != null && var2.f_26407825 != null) {
            if (this.whitelistIn > 0 && --this.whitelistIn == 0) {
               this.noteOwnBeds(var2);
            }

            if (!this.tickOperation(var2)) {
               C_57778754 var3 = var2.f_28396371;
               if (this.enabled.getBoolean() && !var3.f_42219270 && var3.f_77844715.f_90521408 && !var3.f_77844715.f_63336874 && var2.f_70816363 == null) {
                  if (this.targetBed != null && (var2.f_26407825.m_64558657(this.targetBed) || !this.withinReach(this.targetBed, var3))) {
                     if (this.isBed && var2.f_26407825.m_64558657(this.targetBed)) {
                        this.lastBedBrokenAt = System.currentTimeMillis();
                     }

                     this.targetBed = null;
                  }

                  if (this.targetBed != null && !this.isBed) {
                     C_32594356 var4 = this.findTarget(var2);
                     if (var4 != null && var2.f_26407825.m_77852500(var4).m_41958956() instanceof C_75957563) {
                        this.targetBed = null;
                     }
                  }

                  if (this.targetBed == null && System.currentTimeMillis() - this.lastBedBrokenAt >= 500L) {
                     this.targetBed = this.findTarget(var2);
                     this.isBed = this.targetBed != null && var2.f_26407825.m_77852500(this.targetBed).m_41958956() instanceof C_75957563;
                  }

                  if (this.targetBed == null) {
                     this.stop(var2);
                     this.releaseDelay();
                  } else {
                     int var7 = this.blockZapper.getBoolean() ? zapperSlot(var3) : -1;
                     int var5 = var7 >= 0 ? var7 : toolSlot(var3, var2.f_26407825.m_77852500(this.targetBed).m_41958956());
                     this.ourSlot = var5;
                     if (!S.d("uw5xNJZ2m3Y=", -442948113).equals(this.mode.getString()) || var7 >= 0) {
                        boolean var6 = this.savedSlot == -1;
                        if (var6) {
                           this.savedSlot = var3.f_29439708.f_13682807;
                        }

                        if (!this.isBluetooth() || var6) {
                           var3.f_29439708.f_13682807 = var5;
                        }
                     }
                  }
               } else {
                  this.stop(var2);
                  this.releaseDelay();
               }
            }
         }
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.f_28396371 && this.enabled.getBoolean() && this.targetBed != null) {
         C_57778754 var3 = var2.f_28396371;
         if (this.isSwap() && this.swapPos != null && this.swapPos.equals(this.targetBed)) {
            C_15815210 var4 = var2.f_26407825.m_77852500(this.targetBed);
            float var5 = breakDelta(var2, var4, this.targetBed, toolSlot(var3, var4.m_41958956()), var3.f_47825615) * times(var3);
            if (var5 <= 0.0F || 1.0F - this.swapProgress > var5 * 4.0F) {
               return;
            }
         }

         C_94584382 var15 = var3.m_53162711(1.0F);
         C_94584382 var16 = nearestPoint(targetBox(var2, this.targetBed), var15);
         double var6 = var16.f_96140729 - var15.f_96140729;
         double var8 = var16.f_95060918 - var15.f_95060918;
         double var10 = var16.f_88390642 - var15.f_88390642;
         float var12 = RotationManager.get().getSentYaw();
         float var13 = var12 + C_45510667.m_83449261((float)Math.toDegrees(Math.atan2(var10, var6)) - 90.0F - var12);
         float var14 = C_45510667.m_08389758((float)(-Math.toDegrees(Math.atan2(var8, Math.sqrt(var6 * var6 + var10 * var10)))), -90.0F, 90.0F);
         if (RotationManager.get().aim(this, 1000, var13, var14, S.d("jVYOzhJ462vRx04j", 1153602367).equals(this.moveFix.getString()))) {
            this.aimedTick = var3.f_41909716;
         }
      }
   }

   public static void afterMouseOver(Minecraft var0) {
      z var1 = instance;
      if (var1 != null) {
         var1.engaged = false;
         C_57778754 var2 = var0.f_28396371;
         C_32594356 var3 = var1.targetBed;
         C_24654288 var4 = null;
         if (var1.enabled.getBoolean()
            && var3 != null
            && var2 != null
            && var0.f_26407825 != null
            && var0.f_70816363 == null
            && RotationManager.get().sentBy(var1)) {
            C_94584382 var5 = var2.m_53162711(1.0F);
            C_94584382 var6 = var5.m_88217972(look(RotationManager.get().getSentYaw(), RotationManager.get().getSentPitch(), var1.range.getDouble(4.5)));
            C_24654288 var7 = targetBox(var0, var3).m_06512568(var5, var6);
            if (var7 != null) {
               var4 = new C_24654288(var7.f_94083482, var7.f_72698539, var3);
            }
         }

         boolean var8 = var2 != null && var1.blockZapper.getBoolean() && isZapper(var2.m_68650840());
         if (var1.isSwap()
            && !var8
            && var1.enabled.getBoolean()
            && var2 != null
            && var0.f_26407825 != null
            && var0.f_70816363 == null
            && var3 != null
            && var3.equals(var1.swapPos)) {
            var1.letGoKeys(var0);
            var1.tickSwap(var0, var3, var1.swapFace);
         } else if (var4 == null) {
            var1.letGoKeys(var0);
         } else if (var1.isBluetooth() && !var8) {
            var1.letGoKeys(var0);
            if (var1.operation == null) {
               var1.startOperation(var0, var3, var4.f_72698539);
            }
         } else if (var1.isSwap() && !var8) {
            var1.letGoKeys(var0);
            var1.tickSwap(var0, var3, var4.f_72698539);
         } else {
            var1.engaged = true;
            var0.f_81460813 = var4;
            var0.f_30642501 = null;
            boolean var9 = var1.blockZapper.getBoolean() && isZapper(var2.m_68650840());
            C_23708450.m_57566831(var0.f_58088711.f_16700522.m_31350030(), !var9);
            C_23708450.m_57566831(var0.f_58088711.f_49149367.m_31350030(), var9);
            var1.heldAttack = !var9;
            var1.heldUse = var9;
         }
      }
   }

   private void letGoKeys(Minecraft var1) {
      if (this.heldAttack) {
         C_23708450.m_57566831(var1.f_58088711.f_16700522.m_31350030(), C_76792751.m_40094820(var1.f_58088711.f_16700522));
      }

      if (this.heldUse) {
         C_23708450.m_57566831(var1.f_58088711.f_49149367.m_31350030(), C_76792751.m_40094820(var1.f_58088711.f_49149367));
      }

      this.heldAttack = false;
      this.heldUse = false;
   }

   private void stop(Minecraft var1) {
      this.engaged = false;
      this.letGoKeys(var1);
      if (this.targetBed != null && var1.f_26407825 != null && var1.f_28396371 != null) {
         var1.f_26407825.m_97254881(var1.f_28396371.m_27036738(), this.targetBed, -1);
      }

      this.targetBed = null;
      this.isBed = false;
      this.swapPos = null;
      this.restoreSlot(var1);
   }

   private static C_94584382 look(float var0, float var1, double var2) {
      float var4 = C_45510667.m_64246150(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = C_45510667.m_61414107(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = -C_45510667.m_64246150(-var1 * (float) (Math.PI / 180.0));
      float var7 = C_45510667.m_61414107(-var1 * (float) (Math.PI / 180.0));
      return new C_94584382(var5 * var6 * var2, var7 * var2, var4 * var6 * var2);
   }

   private static C_82690114 targetBox(Minecraft var0, C_32594356 var1) {
      C_15815210 var2 = var0.f_26407825.m_77852500(var1);
      var2.m_41958956().m_98737217(var0.f_26407825, var1);
      C_82690114 var3 = var2.m_41958956().m_25332652(var0.f_26407825, var1);
      return var3 != null ? var3 : new C_82690114(var1, var1.m_78204897(1, 1, 1));
   }

   private static C_94584382 nearestPoint(C_82690114 var0, C_94584382 var1) {
      return new C_94584382(
         Math.max(var0.f_87518512, Math.min(var1.f_96140729, var0.f_89130367)),
         Math.max(var0.f_80314167, Math.min(var1.f_95060918, var0.f_98553650)),
         Math.max(var0.f_85940458, Math.min(var1.f_88390642, var0.f_24562106))
      );
   }

   private static boolean isZapper(C_88708284 var0) {
      return var0 != null
         && var0.m_23235460() == C_97448347.f_15806474
         && var0.m_26072430()
         && S.d("Faet/8FExBmRVS0d0o58e4A+S4I7U27l", 701877861).equals(C_49122968.m_43649046(var0.m_33380262()).trim());
   }

   private static int zapperSlot(C_57778754 var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         if (isZapper(var0.f_29439708.m_87969967(var1))) {
            return var1;
         }
      }

      return -1;
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      String var2 = var1.message.m_42269114();
      if (var2.contains(
            S.d("+19HxNcY3s/nZSkzTooHmIYUQmvoPN060AIHI4F+ULTVGn4kZDpaLxuYUws7zVBEsuwrw+iWR/1IllneGVMSnXbqBtBEpw06YxQ/0kTrUPdiQddpCLA1NmxNXE0=", -889310049)
         )
         || var2.contains(
            S.d(
               "a5USplXsTI0o4H+ragmCwQtSFK0sUvSupBbE/DONK9H60XNafT4a1jraKrr7tYK4kkx2XX7nChFeUbO0zMz/kZ9ymqqhCa2pHT1zoKfJzm+1YVf6nliiWhJmiUUneww4HEQ=",
               818201417
            )
         )) {
         this.waitingForStart = true;
      }
   }

   private void noteOwnBeds(Minecraft var1) {
      this.bedWhitelist.clear();
      int var2 = C_45510667.m_80489169(var1.f_28396371.f_78826675);
      int var3 = C_45510667.m_80489169(var1.f_28396371.f_31030949 + var1.f_28396371.m_75246573());
      int var4 = C_45510667.m_80489169(var1.f_28396371.f_97691941);

      for (int var5 = var2 - 25; var5 <= var2 + 25; var5++) {
         for (int var6 = var3 - 25; var6 <= var3 + 25; var6++) {
            for (int var7 = var4 - 25; var7 <= var4 + 25; var7++) {
               C_32594356 var8 = new C_32594356(var5, var6, var7);
               if (var1.f_26407825.m_77852500(var8).m_41958956() instanceof C_75957563) {
                  this.bedWhitelist.add(var8);
               }
            }
         }
      }
   }

   private C_32594356 findTarget(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      final double var3 = var2.f_78826675;
      final double var5 = var2.f_31030949 + var2.m_75246573();
      final double var7 = var2.f_97691941;
      ArrayList var9 = new ArrayList();
      int var10 = C_45510667.m_80489169(var3);
      int var11 = C_45510667.m_80489169(var5);
      int var12 = C_45510667.m_80489169(var7);

      for (int var13 = var10 - 6; var13 <= var10 + 6; var13++) {
         for (int var14 = var11 - 6; var14 <= var11 + 6; var14++) {
            for (int var15 = var12 - 6; var15 <= var12 + 6; var15++) {
               C_32594356 var16 = new C_32594356(var13, var14, var15);
               if ((!this.whitelist.getBoolean() || !this.bedWhitelist.contains(var16))
                  && (!var16.equals(this.failedPos) || System.currentTimeMillis() - this.failedAt >= 3000L)
                  && var1.f_26407825.m_77852500(var16).m_41958956() instanceof C_75957563
                  && var16.m_23389521(var3, var5, var7) < this.range.getDouble(4.5) * this.range.getDouble(4.5)) {
                  var9.add(var16);
               }
            }
         }
      }

      if (var9.isEmpty()) {
         return null;
      }

      Collections.sort(var9, new Comparator<C_32594356>() {
         public int compare(C_32594356 var1, C_32594356 var2x) {
            return Double.compare(var1.m_23389521(var3, var5, var7), var2x.m_23389521(var3, var5, var7));
         }
      });

      for (C_32594356 var18 : var9) {
         if (this.surroundings.getBoolean()) {
            C_32594356 var19 = this.guardingBlock(var1, var18);
            if (var19 != null) {
               if (this.toolCheck.getBoolean() && !hasProperTool(var2, var1.f_26407825.m_77852500(var19).m_41958956())) {
                  continue;
               }

               return var19;
            }
         }

         return var18;
      }

      return null;
   }

   private C_32594356 guardingBlock(final Minecraft var1, C_32594356 var2) {
      C_15815210 var3 = var1.f_26407825.m_77852500(var2);
      if (!(var3.m_41958956() instanceof C_75957563)) {
         return null;
      }

      ArrayList var4 = new ArrayList();
      C_68309369 var5 = (C_68309369)var3.m_55588988(C_75957563.f_65057992);
      C_28786548 var6 = (C_28786548)var3.m_55588988(C_75957563.f_68133861);

      for (C_32594356 var8 : Arrays.asList(var2, var2.m_39481470(var5 == C_68309369.f_16643053 ? var6.m_12506097() : var6))) {
         for (C_28786548 var10 : Arrays.asList(
            C_28786548.f_59813843, C_28786548.f_85894169, C_28786548.f_13837784, C_28786548.f_69435489, C_28786548.f_22873477
         )) {
            C_81592558 var11 = var1.f_26407825.m_77852500(var8.m_39481470(var10)).m_41958956();
            if (replaceable(var11)) {
               return null;
            }

            if (!(var11 instanceof C_75957563)) {
               var4.add(var8.m_39481470(var10));
            }
         }
      }

      if (var4.isEmpty()) {
         return null;
      }

      C_57778754 var14 = var1.f_28396371;
      final double var15 = var14.f_78826675;
      final double var16 = var14.f_31030949 + var14.m_75246573();
      final double var12 = var14.f_97691941;
      Collections.sort(var4, new Comparator<C_32594356>() {
         public int compare(C_32594356 var1x, C_32594356 var2x) {
            int var3x = Float.compare(z.this.strength(var1, var2x), z.this.strength(var1, var1x));
            return var3x != 0 ? var3x : Double.compare(var1x.m_23389521(var15, var16, var12), var2x.m_23389521(var15, var16, var12));
         }
      });
      return (C_32594356)var4.get(0);
   }

   private static boolean replaceable(C_81592558 var0) {
      return !var0.m_80029306().m_12141751() ? false : !(var0 instanceof C_19265696) || var0.m_34246495() <= 0.125;
   }

   private static boolean hasProperTool(C_57778754 var0, C_81592558 var1) {
      C_89604096 var2 = var1.m_80029306();
      if (var2 != C_89604096.f_16486116 && var2 != C_89604096.f_20898547 && var2 != C_89604096.f_64385500) {
         return true;
      }

      for (int var3 = 0; var3 < 9; var3++) {
         C_88708284 var4 = var0.f_29439708.m_87969967(var3);
         if (var4 != null && var4.m_23235460() instanceof C_50456764) {
            return true;
         }
      }

      return false;
   }

   private float strength(Minecraft var1, C_32594356 var2) {
      C_15815210 var3 = var1.f_26407825.m_77852500(var2);
      return breakDelta(var1, var3, var2, toolSlot(var1.f_28396371, var3.m_41958956()), var1.f_28396371.f_47825615);
   }

   private static float breakDelta(Minecraft var0, C_15815210 var1, C_32594356 var2, int var3, boolean var4) {
      C_81592558 var5 = var1.m_41958956();
      float var6 = var5.m_01230849(var0.f_26407825, var2);
      return var6 < 0.0F ? 0.0F : digSpeed(var0, var1, var3, var4) / var6 / (canHarvest(var0, var5, var3) ? 30.0F : 100.0F);
   }

   private static boolean canHarvest(Minecraft var0, C_81592558 var1, int var2) {
      if (var1.m_80029306().m_84337147()) {
         return true;
      }

      C_88708284 var3 = var0.f_28396371.f_29439708.m_87969967(var2);
      return var3 != null && var3.m_23136780(var1);
   }

   private static float digSpeed(Minecraft var0, C_15815210 var1, int var2, boolean var3) {
      C_57778754 var4 = var0.f_28396371;
      C_88708284 var5 = var4.f_29439708.m_87969967(var2);
      float var6 = var5 == null ? 1.0F : var5.m_23235460().getDigSpeed(var5, var1);
      if (var6 > 1.0F) {
         int var7 = C_47465897.m_17657909(C_24720596.f_44471445.f_24269289, var5);
         if (var7 > 0) {
            var6 += var7 * var7 + 1;
         }
      }

      if (var4.m_27258118(C_26934808.f_17080843)) {
         var6 *= 1.0F + (var4.m_71815087(C_26934808.f_17080843).m_93377630() + 1) * 0.2F;
      }

      if (var4.m_27258118(C_26934808.f_69062312)) {
         switch (var4.m_71815087(C_26934808.f_69062312).m_93377630()) {
            case 0:
               var6 *= 0.3F;
               break;
            case 1:
               var6 *= 0.09F;
               break;
            case 2:
               var6 *= 0.0027F;
               break;
            default:
               var6 *= 8.1E-4F;
         }

         var6 *= Recovered_14.fatigueSpeed(var4);
      }

      if (var4.m_52586232(C_89604096.f_99458234) && !C_47465897.m_42775109(var4)) {
         var6 /= 5.0F;
      }

      if (!var3) {
         var6 /= 5.0F;
      }

      return var6;
   }

   private static int toolSlot(C_57778754 var0, C_81592558 var1) {
      int var2 = var0.f_29439708.f_13682807;
      float var3 = toolEfficiency(var0.f_29439708.m_87969967(var2), var1);

      for (int var4 = 0; var4 < 9; var4++) {
         C_88708284 var5 = var0.f_29439708.m_87969967(var4);
         if (var5 != null) {
            float var6 = toolEfficiency(var5, var1);
            if (var6 > var3) {
               var2 = var4;
               var3 = var6;
            }
         }
      }

      return var2;
   }

   private static float toolEfficiency(C_88708284 var0, C_81592558 var1) {
      if (var0 == null) {
         return 1.0F;
      }

      float var2 = !var0.m_23136780(var1) && var0.m_23235460() instanceof C_50456764 ? 1.0F : var0.m_37796960(var1);
      if (var0.m_23235460() instanceof C_53672520 && var2 > 1.0F) {
         int var3 = C_47465897.m_17657909(C_24720596.f_44471445.f_24269289, var0);
         if (var3 > 0) {
            var2 += var3 * var3 + 1;
         }
      }

      return var2;
   }

   private float progress(Minecraft var1) {
      C_32594356 var2 = this.targetBed;
      if (var2 != null && var1.f_17639899 != null) {
         return GameAccess.hittingBlock(var1.f_17639899) && var2.equals(GameAccess.currentBlock(var1.f_17639899))
            ? Math.min(1.0F, GameAccess.blockDamage(var1.f_17639899))
            : 0.0F;
      } else {
         return 0.0F;
      }
   }

   private boolean withinReach(C_32594356 var1, C_57778754 var2) {
      double var3 = this.range.getDouble(4.5);
      return var1.m_23389521(var2.f_78826675, var2.f_31030949 + var2.m_75246573(), var2.f_97691941) < var3 * var3;
   }

   private void restoreSlot(Minecraft var1) {
      if (this.savedSlot != -1) {
         if (var1.f_28396371 != null && var1.f_28396371.f_29439708.f_13682807 == this.ourSlot) {
            var1.f_28396371.f_29439708.f_13682807 = this.savedSlot;
            syncHeldItem(var1);
         }

         this.savedSlot = -1;
         this.ourSlot = -1;
      }
   }

   private static void syncHeldItem(Minecraft var0) {
      if (var0.f_28396371.f_29439708.f_13682807 != GameAccess.currentPlayerItem(var0.f_17639899)) {
         var0.f_28396371.m_87971593();
      }

      GameAccess.syncHeldItem(var0.f_17639899);
   }

   private void releaseDelay() {
      InboundPackets.Hold var1 = this.delayHold;
      this.delayHold = null;
      if (var1 != null) {
         var1.release();
      }
   }

   private static int themeColour(float var0) {
      Theme.refresh();
      int[] var1 = Theme.stops();
      return 0xFF000000 | Gradient.at(var1, Math.max(0.0F, Math.min(1.0F, var0))) & 16777215;
   }

   @SubscribeEvent
   public void onRenderOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.m_20213497();
      z.Operation var3 = this.operation;
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && var2.f_28396371 != null
         && (this.targetBed != null || var3 != null)
         && this.showProgress.getBoolean()
         && !var2.f_58088711.f_63869242) {
         if (var3 != null) {
            float var6 = Math.min(1.0F, var3.reached);
            ProgressBar.draw(
               var1.resolution,
               S.d("Qxm5tafaYB5pTNv1EenYuA1FSKM=", -1195272153)
                  + (int)(var6 * 100.0F)
                  + S.d("+ME=", -1209107434)
                  + (var3.state == z.MiningState.PAUSED ? S.d("tnhiE5OZ18FtJKjD/p0=", -1883493688) : ""),
               var6
            );
         } else if (this.swapPos != null) {
            float var5 = Math.min(1.0F, this.swapProgress);
            ProgressBar.draw(var1.resolution, S.d("jE/dnPOXzvYNJv6pWxYnCN7RUk4=", -279947460) + (int)(var5 * 100.0F) + S.d("vK8=", 460517357), var5);
         } else {
            float var4 = this.progress(var2);
            ProgressBar.draw(var1.resolution, S.d("CyOXhQ3McTjqsLmU6rG9vRi0BUA=", 1596965263) + (int)(var4 * 100.0F) + S.d("er4=", 130019077), var4);
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      z.Operation var3 = this.operation;
      C_32594356 var4 = var3 != null ? var3.pos : this.targetBed;
      if (this.enabled.getBoolean() && var4 != null && var2.f_26407825 != null && !var2.f_26407825.m_64558657(var4)) {
         if (this.showTarget.getBoolean()) {
            boolean var5 = var3 != null ? var3.bed : this.isBed;
            boolean var6 = var3 != null || this.engaged || this.swapPos != null;
            int var7 = var6 ? -53200 : themeColour(var3 != null ? var3.withTool() : this.progress(var2));
            float var8 = (var7 >> 16 & 0xFF) / 255.0F;
            float var9 = (var7 >> 8 & 0xFF) / 255.0F;
            float var10 = (var7 & 0xFF) / 255.0F;
            double var11 = var5 ? 0.5625 : 1.0;
            double var13 = var2.m_64046137().f_38088493;
            double var15 = var2.m_64046137().f_85335818;
            double var17 = var2.m_64046137().f_51446732;
            C_82690114 var19 = new C_82690114(
               var4.m_32364273() - var13,
               var4.m_62825721() - var15,
               var4.m_23514936() - var17,
               var4.m_32364273() + 1 - var13,
               var4.m_62825721() + var11 - var15,
               var4.m_23514936() + 1 - var17
            );
            C_37925375.m_55305366();
            C_37925375.m_52015173();
            C_37925375.m_04437956();
            C_37925375.m_94088189();
            C_37925375.m_55656894(770, 771, 1, 0);
            C_37925375.m_21251773();
            C_37925375.m_94091499(false);
            C_37925375.m_96682108();
            C_37925375.m_64365553(var8, var9, var10, 0.25F);
            C_96603444 var20 = C_96603444.m_23865043();
            C_93396801 var21 = var20.m_74061400();
            var21.m_90389466(7, C_90362304.f_63729920);
            double[][] var22 = new double[][]{
               {
                     var19.f_87518512,
                     var19.f_80314167,
                     var19.f_85940458,
                     var19.f_89130367,
                     var19.f_80314167,
                     var19.f_85940458,
                     var19.f_89130367,
                     var19.f_80314167,
                     var19.f_24562106,
                     var19.f_87518512,
                     var19.f_80314167,
                     var19.f_24562106
               },
               {
                     var19.f_87518512,
                     var19.f_98553650,
                     var19.f_85940458,
                     var19.f_87518512,
                     var19.f_98553650,
                     var19.f_24562106,
                     var19.f_89130367,
                     var19.f_98553650,
                     var19.f_24562106,
                     var19.f_89130367,
                     var19.f_98553650,
                     var19.f_85940458
               },
               {
                     var19.f_87518512,
                     var19.f_80314167,
                     var19.f_85940458,
                     var19.f_87518512,
                     var19.f_98553650,
                     var19.f_85940458,
                     var19.f_89130367,
                     var19.f_98553650,
                     var19.f_85940458,
                     var19.f_89130367,
                     var19.f_80314167,
                     var19.f_85940458
               },
               {
                     var19.f_87518512,
                     var19.f_80314167,
                     var19.f_24562106,
                     var19.f_89130367,
                     var19.f_80314167,
                     var19.f_24562106,
                     var19.f_89130367,
                     var19.f_98553650,
                     var19.f_24562106,
                     var19.f_87518512,
                     var19.f_98553650,
                     var19.f_24562106
               },
               {
                     var19.f_87518512,
                     var19.f_80314167,
                     var19.f_85940458,
                     var19.f_87518512,
                     var19.f_80314167,
                     var19.f_24562106,
                     var19.f_87518512,
                     var19.f_98553650,
                     var19.f_24562106,
                     var19.f_87518512,
                     var19.f_98553650,
                     var19.f_85940458
               },
               {
                     var19.f_89130367,
                     var19.f_80314167,
                     var19.f_85940458,
                     var19.f_89130367,
                     var19.f_98553650,
                     var19.f_85940458,
                     var19.f_89130367,
                     var19.f_98553650,
                     var19.f_24562106,
                     var19.f_89130367,
                     var19.f_80314167,
                     var19.f_24562106
               }
            };

            for (double[] var26 : var22) {
               for (byte var27 = 0; var27 < 12; var27 += 3) {
                  var21.m_07150154(var26[var27], var26[var27 + 1], var26[var27 + 2]).m_27858740();
               }
            }

            var20.m_70070273();
            C_37925375.m_64365553(var8, var9, var10, 0.9F);
            GL11.glLineWidth(1.5F);
            C_24384787.m_15065293(var19);
            GL11.glLineWidth(1.0F);
            C_37925375.m_15324905();
            C_37925375.m_94091499(true);
            C_37925375.m_62426402();
            C_37925375.m_72824863();
            C_37925375.m_33736929();
            C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
            C_37925375.m_23590488();
         }
      }
   }

   public enum MiningState {
      IDLE,
      MINING,
      PAUSED,
      COMPLETED,
      INVALIDATED;
   }

   private static final class Operation {
      final C_32594356 pos;
      final C_64041439 world;
      final int dimension;
      final C_81592558 block;
      final C_98888256 tool;
      final int toolSlot;
      final boolean bed;
      int elapsed;
      float toolRate;
      float reached;
      int overdue;
      z.MiningState state = z.MiningState.MINING;

      Operation(C_32594356 var1, C_64041439 var2, int var3, C_81592558 var4, C_98888256 var5, int var6, boolean var7) {
         this.pos = var1;
         this.world = var2;
         this.dimension = var3;
         this.block = var4;
         this.tool = var5;
         this.toolSlot = var6;
         this.bed = var7;
      }

      float withTool() {
         return Math.min(1.0F, this.toolRate * (this.elapsed + 1));
      }
   }
}
