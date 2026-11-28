package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.AngleUtils;
import com.snowy.rotation.RotationManager;
import com.snowy.script.ScriptManager;
import com.snowy.util.Bots;
import com.snowy.util.Claims;
import com.snowy.util.Conditions;
import com.snowy.util.GameAccess;
import com.snowy.util.InputLock;
import com.snowy.util.ServerSprint;
import com.snowy.util.Teams;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_20099658;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_26934808;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_47465897;
import net.minecraft.unmapped.C_48895263;
import net.minecraft.unmapped.C_54206210;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88014908;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_24654288.C_25850426;
import org.lwjgl.opengl.GL11;

public final class e {
   public static final String CAT = S.d("KCmUVVxFFElm3Y+jsA1mtA==", 1095852057);
   public static final String DYNAMIC = S.d("1LcBwKe8m4UUU1eCxb+SWyHI", 2052998298);
   public static final String LEFT = S.d("Pk0Z/7aEXOM=", 1689558984);
   public static final String RIGHT = S.d("FuL1BRkyhVTedA==", 162859198);
   private static final String[] DIRECTIONS = new String[]{
      S.d("OIlGY/K1U5NaKRhsLz1oL6l+", 534037737), S.d("keiZfB0oG6w=", 1115528846), S.d("23cOgoebJfJJwg==", 1342609708)
   };
   public static final String NORMAL = S.d("4fL+GwPrLu4bEw==", 2036746255);
   public static final String BLATANT = S.d("FoqMm3u++24=", 1322445463);
   private static final String[] MODES = new String[]{S.d("sC5/o4b4GnLDWQ==", 620804017), S.d("lKVrhzsBRgY=", -315537702)};
   private static final double REACH = 3.0;
   private static final double HELD_REACH_LEEWAY = 0.3;
   private boolean heldHit;
   private static final int SCAN_DIRECTIONS = 32;
   private static final double SCAN_STEP = 0.5;
   private static final double SCAN_DISTANCE = 12.0;
   private static final double SCAN_SIDE = 0.45;
   private static final double WALL_STEP = 0.25;
   private static final int VOID_DEPTH = 10;
   private static final long ARROW_FADE_MS = 250L;
   private static final int IDLE = 0;
   private static final int AIM = 1;
   private static final int ATTACK = 2;
   private static e instance;
   private final Property enabled;
   private final Property direction;
   private final Property yawOffset;
   private final Property targetHurtTime;
   private final Property ignoreTeammates;
   private final Property hasKnockback;
   private final Property showDirection;
   private final Property debug;
   private final Property maxTurn;
   private final Property randomOffset;
   private final Random random = new Random();
   private final Property delay;
   private final Property autoHurtTime;
   private final Property autoSprint;
   private final Property mode;
   private final Property blatantDelay;
   private int lastClickTick = -100;
   private final Map<Integer, Integer> blatantRounds = new HashMap<>();
   private static final int ROUND_TICKS = 10;
   private long lastDisplaceAt;
   private int waitTargetId = -1;
   private int waitSince;
   private int tickCounter;
   private static final int HIT_WAIT_TICKS = 12;
   private int state = 0;
   private int targetId = -1;
   private float displaceYaw;
   private float turnYaw;
   private float turnPitch;
   private boolean turnPitchForced;
   private boolean displaceLeft;
   private boolean forceForward;
   private boolean sprintWanted;
   private boolean sprintResetDone;
   private int retries;
   private static final int MAX_RETRIES = 3;
   private int preferredId = -1;
   private int preferredTick;
   private boolean forceForwardWasUsed;
   private boolean compensateNext;
   private boolean armWire;
   private Float arrowYaw;
   private C_40996800 arrowTarget;
   private long arrowSeenAt;
   private int swallowedTick = -100;
   private double measuredRtt = -1.0;
   private final int[] rttSamples = new int[7];
   private int rttSampleCount;
   private int rttSampleNext;
   private int probeTargetId = -1;
   private int probeSentTick;
   private int probePrevHurt;
   private C_03562565<?> pendingSwing;
   private boolean releasingSwing;
   private boolean swingOwed;
   private boolean spamSwingOwed;
   private boolean reissuing;
   private static final int CHECK_TICKS = 20;
   private static final int FOLLOW_TICKS = 6;
   private int checkTargetId = -1;
   private int checkSentTick;
   private boolean checkHurtSeen;
   private int checkPrevHurt;
   private int checkHurtTick;
   private double checkStartX;
   private double checkStartZ;
   private float checkTurnYaw;
   private float checkAwayYaw;
   private boolean checkServerSprint;
   private boolean checkKnockbackItem;
   private long sentCheckAt;
   private int sentCheckTick;
   private boolean fishing;
   private String skipModule = S.d("lzaa71zYQ+GKWXadX86r1g==", -1535407775);
   private String lastWhyNot = "";
   private String lastSkip;
   private long lastSkipAt;
   private static final long COMBO_MS = 1000L;
   private final Map<Integer, e.Combo> combos = new HashMap<>();
   private static final int LAND_RADIUS = 8;
   private static final int LAND_UP = 1;
   private static final int LAND_DOWN = 3;

   private float[] jittered(float var1, float var2, float var3) {
      float var4 = this.randomOffset.getInt(5);
      if (var4 <= 0.0F) {
         return new float[]{var1, var3};
      }

      float var5 = C_45510667.m_83449261(var1 - var2);
      float var6 = Math.min(Math.abs(var5), this.random.nextFloat() * var4);
      float var7 = var2 + Math.signum(var5) * (Math.abs(var5) - var6);
      float var8 = var4 * (0.2F + this.random.nextFloat() * 0.3F);
      float var9 = C_45510667.m_08389758(var3 + (this.random.nextBoolean() ? var8 : -var8), -90.0F, 90.0F);
      return new float[]{var7, var9};
   }

   private static boolean inSight(Minecraft var0, C_57778754 var1, C_42232651 var2) {
      C_94584382 var3 = var1.m_53162711(1.0F);
      double var4 = var2.m_27118460();
      C_82690114 var6 = var2.m_41837471().m_76425512(var4, var4, var4);
      C_94584382 var7 = new C_94584382(
         Math.max(var6.f_87518512, Math.min(var3.f_96140729, var6.f_89130367)),
         Math.max(var6.f_80314167, Math.min(var3.f_95060918, var6.f_98553650)),
         Math.max(var6.f_85940458, Math.min(var3.f_88390642, var6.f_24562106))
      );
      C_94584382 var8 = new C_94584382(
         (var6.f_87518512 + var6.f_89130367) / 2.0, (var6.f_80314167 + var6.f_98553650) / 2.0, (var6.f_85940458 + var6.f_24562106) / 2.0
      );
      return var0.f_26407825.m_39818017(var3, var7, false, true, false) == null || var0.f_26407825.m_39818017(var3, var8, false, true, false) == null;
   }

   private static boolean underCrosshair(Minecraft var0, C_42232651 var1) {
      C_24654288 var2 = var0.f_81460813;
      return var2 != null && var2.f_92820457 == C_25850426.f_19478796 && var2.f_38514196 == var1 ? true : Recovered_22.target() == var1;
   }

   private static double reachTo(C_57778754 var0, C_42232651 var1) {
      C_94584382 var2 = var0.m_53162711(1.0F);
      double var3 = var1.m_27118460();
      C_82690114 var5 = var1.m_41837471().m_76425512(var3, var3, var3);
      double var6 = Math.max(var5.f_87518512, Math.min(var2.f_96140729, var5.f_89130367));
      double var8 = Math.max(var5.f_80314167, Math.min(var2.f_95060918, var5.f_98553650));
      double var10 = Math.max(var5.f_85940458, Math.min(var2.f_88390642, var5.f_24562106));
      double var12 = var2.f_96140729 - var6;
      double var14 = var2.f_95060918 - var8;
      double var16 = var2.f_88390642 - var10;
      return Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16);
   }

   public e(Configuration var1) {
      Claims.register(this, 60, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 == Claims.Resource.LOOK ? e.this.state != 0 : var1 == Claims.Resource.ATTACK && e.isBusy();
         }
      });
      instance = this;
      this.enabled = var1.get(
         S.d("JlxIIk9aa4dgroL7Dzpv+A==", 401715797),
         S.d("VJZPwQnAavfqQxMMq84=", 2118225619),
         false,
         S.d(
            "NJdWENkQk6PEfCiA+4TouGWYttfa8AfsHRJKqlNZDhrwKLAs7C0A488kY4llZ6FCkf2XSDuvtor4VoZ/OdKFhEYLNm11rpL3GqtPrNMn7+Q4A3WVcwHjq5+EXZyS3ncKaOT9qblGnXbU47F+N6s=",
            -1393411442
         )
      );
      this.direction = var1.get(
         S.d("oZ1JG8e46nm9yL2xxpXsVw==", -1539121151),
         S.d("+kxuVhsfcMWyRbABZtzYYCRA", 2141452736),
         S.d("apjJUTc6nbCeAFw881FNkjFX", -716889076),
         S.d(
            "+TMj31yPsff2XFvAHbg9+K9uCclaZBZWU/1sH/0SGYb4q/5MknYKcsrwkhNPP79KLjACirEx+Tb8WFnsm8IRnafRdyDux5wH2gr56aPMoL6tpgDWOoTqhROxWRVeI9osJieE+GlYXOsahek/r0oa5mmLkLjezOcnTvLDgFdJ0CQM3Fztqio2Hu7JH01oCIMVvl7F9lE92J+FawQrtiS+oOtsu1p0k4NAHVb6DXvuYR2+MT3kEzTXPb/2n9J1TgB1WptBuO+tvtY/d72cMWRUbIDJfwiR/vkuQ9oZu7NBtwXntwW7IdPUTq1RLcmofBfZhR0Zi+QPRdlM5iq6NPRZhlZnViFPCQAwJQVnXWND4eM=",
            -1326193643
         ),
         DIRECTIONS
      );
      this.yawOffset = var1.get(
         S.d("i3GhgiePKJnlsbmZWIBEGA==", 1545746860),
         S.d("j+9PQtFowxSp5IG/BvU5UbS5l2U=", 232909232),
         90,
         S.d("6WIpN7FgGil4QtD+33v0JH+MTXvwJlvDCYOMI5Wg7PVWQkEY2b+F5Pjv9QA+Ad5Md5BFz9SF80yiUkPQUbs=", 502006741),
         0,
         180
      );
      this.targetHurtTime = var1.get(
         S.d("LHpBOPhsInDumtUtLjaYQQ==", -1619879332),
         S.d("zBoEdVfEHdt7HO/Z2A7I6KVIWFigFVhvN0cgqjlhNyM=", -1573509834),
         0,
         S.d(
            "kX60a2jSJKJjcDzV73T0TDBz49PwTtQRvKRaGGJ6FI0YfIRZ6p/l+u+dEcIzJnLzlU8wZDwQtNoRiTX3ownkGN7IsfRbm5kMLWHvH1TljbBYEiTw47tdW48WnGqFj83V50s2ECZEMmJDjPjGX/Xxem2L+yo+59yHpxw5wKmAgWtIOGG5I+vAvCl+lMT2S5U3",
            1083968205
         ),
         0,
         10
      );
      var1.getCategory(S.d("fx0lBH04oRMlzUB5T+YZwA==", 262309400)).remove(S.d("JeV+WiI89I3rFgYaU0c5vA==", -726633985));
      this.maxTurn = var1.get(
         S.d("nKG3rZbf415Q2Kxu619fuw==", 1377520807),
         S.d("BU1QQxbR0LJVt2jDvi8rHCUHNmdWaBMaEwlJZy2OQbM=", -1452643204),
         180,
         S.d("mnUgNgHmiczoraubojwEwd6fZtfzAQyDn7DBmFdj7gF4kr1O43HDNzipVN0lts9bw69GyVSGZcdSrAiFv4ZOeOaI/HnMggL/hS/nobZF", -1794624084),
         10,
         180
      );
      this.randomOffset = var1.get(
         S.d("OrjFmrtMHmcHCmiRyWGoEA==", 1218526348),
         S.d("LcB2PI8D0V2FletIzqgWUqj9OWexyRzWRb4=", -440169410),
         5,
         S.d(
            "zKK+6M1hRLMSS5nL8kTJ+K/gUptM4ezcCEckq4StS4+PpEcei981/eL4FKHcpxodYnQ9LyNmL23GaXLAHbc4eCxT5ij0R5iiORl8SoAbw2QhXDDCXxotII69nqjW1dprsBB2USETVhT9jlygY5UObgDEe+VTxl6OvoXLmjcttW4S+7g3aCK9VwNYZI360LnXFWCoLDkV0gk5TdI0tRU3+J7JEay6pmv8aN+QM52A2HLWz6jkdYvDY+BAQuH1qjvkd3eMvGVU+jrnli2cWCJjZyZZxcQE0Fvf",
            581241241
         ),
         0,
         15
      );
      var1.getCategory(S.d("De6bPbsyFxHDbYeKFoI2LA==", 1069312251)).remove(S.d("JVbHg5MS1qK2GQ==", -1654989226));
      this.delay = var1.get(
         S.d("PjevtTjPJd/lpgNwG3JB3w==", 2144794041),
         S.d("GhknKjfY4xha3ek0TsjjzEy+", 1582384227),
         0,
         S.d("In6Yymo/YOTvaZ7Tquppx5+RmtkKS2SaQQ4Th7cD0Ioud9QqtRLJuNNvDRjBBC7IQmnWFeddI9Kft8M1FPw3kw==", 1573470436),
         0,
         2000
      );
      this.autoHurtTime = var1.get(
         S.d("EPrKCEdrtpBi9bsQIt+Slg==", 282373512),
         S.d("FoqZeQ8FTHQcpDGA1dEzRcvYutTX2eOcmp/ZzQ==", -938785837),
         true,
         S.d("lJTB49684/auXd5SX/EvAzMEK4exHJfZKKXSFbZhLMo+viVGUTnbMzzvPUsG3unx6hGhFqnbR6zM6tdzgdgf6Dr/2YbT2w4xPsk=", 1054256567)
      );
      this.autoSprint = var1.get(
         S.d("E9yxCCcIssJQX8NU6IP9hw==", -444255775),
         S.d("xjc5cIFQ/PbcQdLc4Ac+tjszU4VRGA==", 844443260),
         true,
         S.d(
            "A3tuBYO+a3PkTtm+92GcPxxLJcH0exqPggv3ZRQisfN7EZf33YZA+SdupR6t6YR0fY8zO5pewVVwPBQLzltt7I3psJZTm3Dfehvn+mQGCCDmHvjR2qxucGnJpcGSJWxWITrwKWKNkTVqV5iOnkA134T+fnOqa8XEg+tmzRqqie99nTULTGzDx+WWmhgqQviFSA9gMG5OZHVHnIhbO3kj0L9M0nVzUy7RrxWVRkkf0omUfnyDqKDCCg==",
            931168782
         )
      );
      Property var2 = var1.getCategory(S.d("FuoUYQhSjcqgj1V8GVI8Tw==", 970754945)).get(S.d("LC0AKMCKMeE=", 530676588));
      if (var2 != null && S.d("j21qj2u2pBwCCP4/", 302956877).equals(var2.getString())) {
         var2.set(S.d("tSKqv2KIbYobSw==", 2128211122));
      } else if (var2 != null && S.d("moPvIkTj7VIKcI01i18=", 634704495).equals(var2.getString())) {
         var2.set(S.d("qWqkmgQmatY=", 1369321886));
      }

      this.mode = var1.get(
         S.d("Tdu7UPpVESc0kcbfLZLbiQ==", 811668650),
         S.d("9pQzr7M9Vls=", -441037547),
         S.d("KSa/5JE2ugknnw==", 164660966),
         S.d(
            "d4iaHCKeIwR/vDnoWIq85r3GHiEmt0tBU4xH07Qz36ZhALVKudDdzQxNWUlAzHUOaoeTq/SALv8ValcH+coxT2tHexqfhLELZcUvg9hwhYemj3kQjHFJLs1aTackeYSWqhZmC37UX5ilu5ob6S/JDbzZIpfrzw64UQHSvHnAjmgA1chlKH6fo7hO8BE63JcvMs0bxQC8rnI9YShMYGOpsyDKtVAQeL6UWZqk4f1pdesq7/DwVcal8H1rRis8WzNrNUt15U6Oa7MrY58DS6bwjyxchjj/ZAQabD6dc9THVzx8RzUmC79Ub+kO3J0fVQ+pts1Mag==",
            54705433
         ),
         MODES
      );
      Property var3 = var1.getCategory(S.d("i/3pludd7t+oOruvxHnkIQ==", -214011411)).get(S.d("ce8iV9RliaWiSA5ILkAEaHH/I4lvQTU6Gfs=", -1013230053));
      int var4 = var3 != null ? var3.getInt(0) : 0;
      var1.getCategory(S.d("tyAEiYsfeCG5hlowyif6uw==", -796608199)).remove(S.d("w5VaTWLfBSbV7WBW7WF/NKwjcsGuUBxVBV0=", 1245967656));
      this.blatantDelay = var1.get(
         S.d("3k1CSZsYQlHr4D2MD5zqEQ==", 1754347115),
         S.d("+ujOLHLyVnQQegZ4ree319hdZlQ=", 563856640),
         var4,
         S.d("oSCa5K/H//X2MK0KGak+E1uzb3usu1S5+JItQj9fJITA8rTbF5lOGX2KzttBZzmUtvTqbGS381yRJKeLCXOQtWmnnsHc+gFybZOVoz/xf8DekAoDr9E=", -1977183976),
         0,
         500
      );
      this.ignoreTeammates = var1.get(
         S.d("jsxVwIv7fXeYS0qEDm5RnA==", -1372637148),
         S.d("PM/hKe/hB9RuUBkwTy5+Aj1rGU9Uxd7D/AeIxlMGqPc=", -1116795379),
         true,
         S.d("pWq6BLNO3wBa72AP+m7O/VqqO0AU82pW1nf5PNJ2Tq77zVixi0lWEVEb", -633845164)
      );
      this.hasKnockback = var1.get(
         S.d("q+WsocBcLdlUla7Ii+qp9Q==", 1480072262),
         S.d("lTBoSUvTuwVjKgoHNaMMspmMXP2XWzeeuYA=", 910435865),
         false,
         S.d("rn70uVhPyrYtL9L2BnrpPjLgRHIILEhxU/9FMYQy4Nu7mX8H5YxJISI3hoUfaghpG8PdYj5aQAI10LAGbrklVAYL+5ZS8eNv", 145539871)
      );
      this.showDirection = var1.get(
         S.d("A3gQ2smjfpQsBV6vF3eI6A==", 376930119),
         S.d("6xv3r1uto9kqbSHPZTa9t2uYSyCf203ry1gdeA==", 1237767310),
         true,
         S.d("1/4h0lIcJ0szsvFo8KpIM3PVQ2sjH1cRwq8SPQ6JItYcciWRtc5gm181lU45cdHAIB5HZLU0VC1EFr0LdNvlnSElz7mXb5gEgCbK1iTaoPi+jUwyoUD3CKaC", 1901912488)
      );
      var1.getCategory(S.d("CTO24uj/tS1MNzBDrqd08w==", -583092377)).remove(S.d("pt1wbPk5WaAU3Q==", 1144089382));
      this.debug = Property.alwaysOff(S.d("INnKdgi1LW5RUg==", -1590161161));
   }

   public Property debugProp() {
      return this.debug;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property blatantDelayProp() {
      return this.blatantDelay;
   }

   private boolean blatant() {
      return this.enabled.getBoolean() && S.d("r3SgPklxZlA=", 1335819054).equals(this.mode.getString());
   }

   public static boolean isBusy() {
      e var0 = instance;
      return var0 == null ? false : var0.state != 0 || var0.tickCounter - var0.swallowedTick <= 1;
   }

   public static void noteClick() {
      e var0 = instance;
      if (var0 != null) {
         var0.lastClickTick = var0.tickCounter;
      }
   }

   public Property randomOffsetProp() {
      return this.randomOffset;
   }

   public Property maxTurnProp() {
      return this.maxTurn;
   }

   public Property delayProp() {
      return this.delay;
   }

   public Property autoSprintProp() {
      return this.autoSprint;
   }

   private boolean withinMaxTurn(Minecraft var1, float var2) {
      return Math.abs(C_45510667.m_83449261(var2 - RotationManager.get().getSentYaw())) <= this.maxTurn.getInt(180);
   }

   public static boolean sentLastTick() {
      e var0 = instance;
      return var0 != null && RotationManager.get().sentBy(var0);
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property directionProp() {
      return this.direction;
   }

   public Property yawOffsetProp() {
      return this.yawOffset;
   }

   public Property targetHurtTimeProp() {
      return this.targetHurtTime;
   }

   public Property autoHurtTimeProp() {
      return this.autoHurtTime;
   }

   private int hurtTimeLimit(Minecraft var1) {
      return this.autoHurtTime.getBoolean() && !(this.measuredRtt < 0.0)
         ? C_45510667.m_42950628((int)Math.round(this.measuredRtt) + 1, 0, 10)
         : this.targetHurtTime.getInt(0);
   }

   public static int roundTripTicks() {
      e var0 = instance;
      return var0 != null && !(var0.measuredRtt < 0.0) ? (int)Math.round(var0.measuredRtt) : -1;
   }

   private void probeHit(C_42232651 var1) {
      if (this.probeTargetId < 0 && var1 instanceof C_40996800 && ((C_40996800)var1).f_51635995 == 0) {
         this.probeTargetId = var1.m_27036738();
         this.probeSentTick = this.tickCounter;
         this.probePrevHurt = 0;
      }
   }

   private void updateProbe(Minecraft var1) {
      if (this.probeTargetId >= 0) {
         C_42232651 var2 = var1.f_26407825 != null ? var1.f_26407825.m_99124674(this.probeTargetId) : null;
         if (var2 instanceof C_40996800 && this.tickCounter - this.probeSentTick <= 20) {
            int var3 = ((C_40996800)var2).f_51635995;
            if (var3 > this.probePrevHurt) {
               this.addRttSample(this.tickCounter - this.probeSentTick - 1);
               this.probeTargetId = -1;
            } else {
               this.probePrevHurt = var3;
            }
         } else {
            this.probeTargetId = -1;
         }
      }
   }

   private void addRttSample(int var1) {
      if (var1 >= 1 && var1 <= 10) {
         this.rttSamples[this.rttSampleNext] = var1;
         this.rttSampleNext = (this.rttSampleNext + 1) % this.rttSamples.length;
         this.rttSampleCount = Math.min(this.rttSampleCount + 1, this.rttSamples.length);
         int[] var2 = Arrays.copyOf(this.rttSamples, this.rttSampleCount);
         Arrays.sort(var2);
         this.measuredRtt = var2.length % 2 == 1 ? var2[var2.length / 2] : (var2[var2.length / 2 - 1] + var2[var2.length / 2]) / 2.0;
      }
   }

   public Property ignoreTeammatesProp() {
      return this.ignoreTeammates;
   }

   public Property hasKnockbackProp() {
      return this.hasKnockback;
   }

   public Property showDirectionProp() {
      return this.showDirection;
   }

   public static boolean onAttack(C_42232651 var0) {
      e var1 = instance;
      if (var1 == null) {
         return false;
      }

      e.Combo var2 = var0 != null ? var1.combos.get(var0.m_27036738()) : null;
      if (var2 != null && System.currentTimeMillis() - var2.at <= 1000L) {
         var2.at = System.currentTimeMillis();
      }

      boolean var3 = var1.state == 0;
      boolean var4 = var1.attackHeld(var0);
      if (var4) {
         if (var3 && var1.state == 1) {
            var1.swingOwed = var1.pendingSwing != null;
         } else if (var1.state == 0 && var1.pendingSwing != null) {
            var1.spamSwingOwed = true;
         }

         var1.pendingSwing = null;
      } else {
         var1.releaseSwing();
         var1.probeHit(var0);
      }

      return var4;
   }

   public static boolean deferSend(C_03562565<?> var0) {
      e var1 = instance;
      if (var1 != null && !var1.releasingSwing) {
         Minecraft var2 = Minecraft.m_20213497();
         if (!var2.m_33616981()) {
            return false;
         }

         if (ScriptManager.isSendingNoEvent()) {
            if (var1.pendingSwing != null) {
               var1.releaseSwing();
            }

            return false;
         } else {
            if (var0 instanceof C_48895263
               && var1.active()
               && var2.f_28396371 != null
               && var2.f_81460813 != null
               && var2.f_81460813.f_38514196 instanceof C_40996800) {
               var1.releaseSwing();
               var1.pendingSwing = var0;
               return true;
            }

            if (var1.pendingSwing != null) {
               var1.releaseSwing();
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private void releaseSwing() {
      C_03562565 var1 = this.pendingSwing;
      this.pendingSwing = null;
      C_88014908 var2 = Minecraft.m_20213497().m_55181026();
      if (var1 != null && var2 != null) {
         this.releasingSwing = true;

         try {
            var2.m_43500316(var1);
         } finally {
            this.releasingSwing = false;
         }
      }
   }

   private void payOwedSwing(Minecraft var1) {
      if (this.swingOwed && var1.f_28396371 != null && !var1.f_28396371.m_14571956()) {
         var1.f_28396371.m_68509015();
      }

      this.swingOwed = false;
   }

   private void followUpHit(Minecraft var1) {
      if (this.checkTargetId >= 0) {
         C_42232651 var2 = var1.f_26407825 != null ? var1.f_26407825.m_99124674(this.checkTargetId) : null;
         if (!(var2 instanceof C_40996800)) {
            this.checkTargetId = -1;
         } else {
            C_40996800 var3 = (C_40996800)var2;
            if (!this.checkHurtSeen) {
               boolean var14 = var3.f_51635995 > this.checkPrevHurt;
               this.checkPrevHurt = var3.f_51635995;
               if (var14) {
                  this.checkHurtSeen = true;
                  this.checkHurtTick = this.tickCounter;
                  this.checkStartX = var3.f_78826675;
                  this.checkStartZ = var3.f_97691941;
               } else if (this.tickCounter - this.checkSentTick > 20) {
                  this.checkTargetId = -1;
                  if (this.debug.getBoolean()) {
                     Conditions.message(
                        this.fishing ? S.d("uiNAD6kyFCVuUsvI5hmp3moo", -352363911) : S.d("e1reLn7Jni0cSQ1S3hDVog==", -967877339),
                        S.d(
                           "ULqMT8VOIBw4xMJLA+Mz2FEMIul73oAqIvNKoEbCbYFP/drOKRfg1eLPYUZuesooqS7d9fV/lLUCbn7xyD3Y4OTsGHXzWNO2s6pLTUzKW6qy5BIhTS+Lvso/hl8F1Z71719QjBpOq0Lm1H/w4v33rBOPCL9kl7Prvn+oK1gb0KFEDkjiNtCzvilkoDMGb7K9Zsop7xWtrLx7X/9JMxjx5Od08ZA=",
                           -170994122
                        )
                     );
                  }
               }
            } else if (this.tickCounter - this.checkHurtTick >= 6) {
               this.checkTargetId = -1;
               if (this.debug.getBoolean()) {
                  double var4 = var3.f_78826675 - this.checkStartX;
                  double var6 = var3.f_97691941 - this.checkStartZ;
                  double var8 = Math.hypot(var4, var6);
                  float var10 = (float)Math.toDegrees(Math.atan2(-var4, var6));
                  float var11 = Math.abs(C_45510667.m_83449261(var10 - this.checkTurnYaw));
                  float var12 = Math.abs(C_45510667.m_83449261(var10 - this.checkAwayYaw));
                  String var13 = var8 < 0.3
                     ? S.d("dJ+VLEOv3lixDq8y9nSd+yoFkRk2riFexOlX1g==", 1689086501)
                     : (
                        var11 + 20.0F < var12
                           ? S.d("GoObSMRTJJ1VUE4A1RDtPjh0wu964wdf/i2nKzyYoVg=", -1271516855)
                           : (
                              var12 + 20.0F < var11
                                 ? S.d(
                                    "VhDhN+LcJR2QRVR5O4D1mGZ3NDkwMqy81rE6vV8XDN+qid3pugjb9gjY9UtTGBPEyOGxmWekxHOMWInFU5YZwfH4enOeKemprIMiS6YUaiAKEUMcop4=",
                                    -460775842
                                 )
                                 : S.d("xdWgGfhXNnGP1GUW4H6u7L53BTFPjVCYexTrJWE+fxW2SCFuedGPbwSrtmeD6kX6", -707151261)
                           )
                     );
                  Conditions.message(
                     this.fishing ? S.d("OOe9rn3lX8c6OiCaCRs3OIPI", 834025674) : S.d("PjH6vT0aaASgLZ9u2XtHHw==", -791723263),
                     String.format(
                        S.d(
                           "xBiE8pC52JrfVfcZTCh0GYUthy1SB9tMkSht0/dMnb8fcV4XeB76dsUTYxi6T1jHlGzYbm30T63LkwT6WSmC+v3YwJ6/WmgpCLwB3V0x/eEXQIlU+zpAWTPQsLqNw84p5h1fYnsuehHfr5H/f3eSNWXu0oAOSwuMaY1QXDO2w4pMsd0mq9bpTaKTDuUyin6ptTODfXTfU30QZtM0ijV7j3yP5QRavRbQABpCODpDcVKbit/uurozehgyfaezSEbZ28qg8BOVaC/DQxFNyRt0Lg==",
                           1630847001
                        ),
                        var13,
                        var11,
                        var12,
                        var8,
                        this.checkKnockbackItem
                           ? S.d("+LofWLlv16Zx5Vp0EekVOUNTvt1OfRd5bJsRbcezrpzUd+1U", 1647235056)
                           : (
                              this.checkServerSprint
                                 ? S.d("Fn/bFIurPPj/3V6HOqNqR3E5g8y64wIdJd4=", -549665280)
                                 : S.d(
                                    "YdYr+orC9mbL+CUqCynm7Gi/adMBCtIn839clXO6SdSqVXXCFnKSJFDF96Pt42dr3OhhpYPPIhPzXvIKMDfmBp+htDp2evpIVyMUqnreQltJpDNJcRZGrbdWWl3ij2+qfKOZYQNkFkU=",
                                    920387349
                                 )
                           ),
                        this.measuredRtt < 0.0
                           ? S.d("4Zi8GQ+OQpbu1oMA8SCT78zaElvoAubom2O+17lrqnc=", -1722906034)
                           : String.format(S.d("sq5pPi5bb12mn6SSi39QGS/2NAs=", 1803996118), this.measuredRtt),
                        this.hurtTimeLimit(var1)
                     )
                  );
               }
            }
         }
      }
   }

   private boolean active() {
      return this.enabled.getBoolean() || Recovered_20.isEnabled();
   }

   private Float chooseYaw(Minecraft var1, C_40996800 var2) {
      return this.chooseYaw(var1, var2, true);
   }

   private Float chooseYaw(Minecraft var1, C_40996800 var2, boolean var3) {
      StringBuilder var4 = new StringBuilder();
      if (this.enabled.getBoolean() && var3) {
         boolean var5 = this.displaceLeft;
         String var6 = this.displaceAllowed(var1, var2);
         Float var7 = null;
         if (var6 == null) {
            var7 = this.pushYaw(var1, var2);
            if (var7 != null && !this.withinMaxTurn(var1, var7) && this.combos.remove(var2.m_27036738()) != null) {
               var7 = this.pushYaw(var1, var2);
            }

            if (var7 == null) {
               var6 = S.d("F3iy0cODHCyHI9QRRCCfz9T9cdnjGUrpwT2sMM5FAgnU1f+sFtBA2g3zjaCEbbBczEk=", -248790668);
            } else if (!this.withinMaxTurn(var1, var7)) {
               var6 = String.format(
                  S.d("k1sPBob+8qvMJBZLRIal/alYGk729kbpipwLXnpLVDh2MjKmPJKNXSFGZVJgj0YLBVAnV0+EqUnDsxlr", -1208749933),
                  Math.abs(C_45510667.m_83449261(var7 - RotationManager.get().getSentYaw())),
                  this.maxTurn.getInt(180)
               );
            }
         }

         if (var6 == null) {
            this.fishing = false;
            return var7;
         }

         this.displaceLeft = var5;
         var4.append(var6);
      }

      if (Recovered_20.isEnabled()) {
         String var8 = fisherAllowed(var1, var2);
         if (var8 == null) {
            var8 = Recovered_20.whyNot(var1, var2);
         }

         if (var8 == null) {
            this.fishing = true;
            if (Recovered_20.voidOn()) {
               Float var9 = this.voidYawNear(var1, var2, 6);
               if (var9 != null) {
                  return var9;
               }
            }

            return Recovered_20.pullYaw(var1, var2);
         }

         var4.append(var4.length() == 0 ? "" : S.d("XmCTTQ==", -248328601)).append(S.d("FNvfYnAVYiI+BjMAU5dMa8+QCD48pg==", -173548784)).append(var8);
      }

      this.lastWhyNot = var4.toString();
      return null;
   }

   private String displaceAllowed(Minecraft var1, C_40996800 var2) {
      if (Bots.isBot(var1, var2)) {
         return S.d("xQtDRnHt", -87538176);
      } else if (this.ignoreTeammates.getBoolean() && Teams.isTeammate(var1, var2)) {
         return S.d("HedQNmySuUJmTz+bLL5ztg==", 362599103);
      } else {
         return this.hasKnockback.getBoolean() && !holdsKnockback(var1.f_28396371) ? S.d("d/t+Hlc087e2IfG8u0os3VEtTY84qE7B6R4+dqt+UGp9EQ==", 1474011721) : null;
      }
   }

   private static String fisherAllowed(Minecraft var0, C_40996800 var1) {
      if (Bots.isBot(var0, var1)) {
         return S.d("5vPvO/xp", 1852037964);
      } else if (Recovered_20.ignoresTeammates() && Teams.isTeammate(var0, var1)) {
         return S.d("vewWdpgLAItmTkOUD2PhUg==", -841894316);
      } else {
         return Recovered_20.needsKnockbackItem() && !holdsKnockback(var0.f_28396371)
            ? S.d("TFdusQkhWQG4UnHp+LUOwr0WEB1KrLed5hJ7U4+TXVPWnw==", 1363598047)
            : null;
      }
   }

   private boolean attackHeld(C_42232651 var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (!this.reissuing
         && this.active()
         && var2.f_28396371 != null
         && var2.f_26407825 != null
         && !Claims.blocked(this, Claims.Resource.LOOK)
         && var1 instanceof C_40996800) {
         C_40996800 var3 = (C_40996800)var1;
         if (this.state != 0) {
            return var3.m_27036738() == this.targetId;
         }

         if (this.blatant()) {
            boolean var4 = this.displaceLeft;
            boolean var5 = this.blatantSkip(var2, var3) == null && this.chooseYaw(var2, var3) != null && !this.fishing;
            this.displaceLeft = var4;
            this.preferredId = var3.m_27036738();
            this.preferredTick = this.tickCounter;
            if (var5) {
               this.swallowedTick = this.tickCounter;
               return true;
            }

            if (!Recovered_20.isEnabled()) {
               return false;
            }
         }

         boolean var9 = this.blatant();
         this.skipModule = this.enabled.getBoolean() && !var9 ? S.d("5frm1XOBVPF05/GvkRMeCQ==", -418330731) : S.d("hTj1XI5O9CW8AK1j6blJZhI0", 376761056);
         if (!underCrosshair(var2, var3)) {
            this.noteSkip(var3, S.d("32bUS8EQ26nRZ+aJ3S0iojLkJuTNbtz+mAIDkczluh2+xVmkUdxhOe5+dU+bjoF8", -1766834221));
            return false;
         } else {
            String var10 = this.skipReason(var2, var3);
            if (var10 != null) {
               this.noteSkip(var3, var10);
               return false;
            } else {
               Float var6 = this.chooseYaw(var2, var3, !var9);
               if (var6 == null) {
                  this.noteSkip(var3, this.lastWhyNot);
                  return false;
               } else {
                  long var7 = System.currentTimeMillis();
                  this.lastDisplaceAt = var7;
                  this.waitTargetId = var3.m_27036738();
                  this.waitSince = this.tickCounter;
                  this.targetId = var3.m_27036738();
                  this.displaceYaw = var6;
                  this.state = 1;
                  this.sprintResetDone = false;
                  this.heldHit = true;
                  this.retries = 0;
                  return true;
               }
            }
         }
      } else {
         return false;
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.f_28396371 && this.state == 1) {
         if (Claims.blocked(this, Claims.Resource.LOOK)) {
            this.state = 0;
            this.payOwedSwing(var2);
         } else if (var2.f_70816363 != null && !Recovered_3o.walking()) {
            this.state = 0;
            this.swingOwed = false;
         } else if (this.autoSprint.getBoolean() && !this.sprintResetDone && ServerSprint.spent() && GameAccess.serverSprinting(var2.f_28396371)) {
            ServerSprint.requestStop();
            this.sprintResetDone = true;
         } else {
            this.sprintResetDone = false;
            float var3 = RotationManager.get().getSentYaw();
            float var4 = var3 + C_45510667.m_83449261(this.displaceYaw - var3);
            float var5 = RotationManager.get().getSentPitch();
            float[] var6 = this.jittered(var4, var3, var5);
            float var7 = var2.f_58088711.f_92231362;
            this.turnYaw = AngleUtils.quantize(var6[0], var3, var7, true);
            this.turnPitch = AngleUtils.clampPitch(AngleUtils.quantize(var6[1], var5, var7, false));
            this.turnPitchForced = this.randomOffset.getInt(5) > 0;
            RotationManager.get().aim(this, 60, this.turnYaw, this.turnPitch, true);
            this.forceForwardWasUsed = false;
            boolean var8 = true;
            this.sprintWanted = var8 && this.autoSprint.getBoolean();
            this.forceForward = var8 && (movementKeyDown(var2) || this.autoSprint.getBoolean());
            this.armWire = true;
            this.state = 2;
         }
      }
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase != TickEvent.Phase.START) {
         this.releaseSwing();
         this.forceForward = false;
         this.sprintWanted = false;
         this.armWire = false;
         this.tickCounter++;
         this.updateHitWait(var2);
         if (this.sentCheckAt != 0L && this.tickCounter - this.sentCheckTick >= 2) {
            if (u.lastAttackOnWire() < this.sentCheckAt) {
               this.checkTargetId = -1;
               Conditions.message(
                  this.fishing ? S.d("tVV2P5ni5dAFgYC+8NASNzz6", 2035165114) : S.d("rZIc/PLDyyrMX8CUE8QVoQ==", -622287897),
                  S.d(
                     "2qXMjBkMAoFEu2kMCZcR0MbLtwN0av+nGUwDxrpHlnUH1lDb72zr8B1YF+SpLKbHdCetfLEf1evAMR4PzwMCGiBLQwyb0hLOjqkIJzFCWDd2f5WGMd5EyvAj8pX6ZGUHMhUO1f5ScBaOg7d5VS/PccUseX+c0SnJeXA=",
                     -1470469906
                  )
               );
            }

            this.sentCheckAt = 0L;
         }

         this.followUpHit(var2);
         this.updateProbe(var2);
         this.blatantTick(var2);
         if (this.active()) {
            u.ensurePlaced();
         }

         if (this.spamSwingOwed) {
            this.spamSwingOwed = false;
            if (this.state != 0) {
               this.swingOwed = true;
            } else if (var2.f_28396371 != null && !var2.f_28396371.m_14571956()) {
               var2.f_28396371.m_68509015();
               this.releaseSwing();
            }
         }

         this.updateArrow(var2);
      } else {
         if (this.state == 2 && !RotationManager.get().sentBy(this)) {
            this.state = ++this.retries <= 3 && var2.f_28396371 != null && this.active() ? 1 : 0;
            if (this.state == 0) {
               this.payOwedSwing(var2);
            }

            if (this.state == 0 && this.debug.getBoolean()) {
               Conditions.message(
                  this.fishing ? S.d("JRJ1zwQD2Y478fo2EH15ClRQ", -672969902) : S.d("SzXzqY0omkrBxl2w6+mgGw==", -1458027734),
                  S.d(
                     "dCeobittx0x4rQlg+K5eTf4Haf9pBC+pZdQ8GG9DkNwfDsnu02MBjNirtg1o4PqA/Ep7lxiJM21IDi1cunPNBAIWlKvrYJpGHRLZg2x1Baxi18AdrV9o6oAuw7Izt5tgkNjEBbQUfW2MDrrLC6X37v2+",
                     -75594758
                  )
               );
            }
         } else if (this.state == 2) {
            this.state = 0;
            this.attack(var2);
         } else if (this.state == 1 && (var2.f_28396371 == null || !this.active())) {
            this.state = 0;
            this.payOwedSwing(var2);
         }
      }
   }

   private void updateHitWait(Minecraft var1) {
      if (this.waitTargetId >= 0) {
         C_42232651 var2 = var1.f_26407825 != null ? var1.f_26407825.m_99124674(this.waitTargetId) : null;
         boolean var3 = var2 instanceof C_40996800 && ((C_40996800)var2).f_51635995 > this.hurtTimeLimit(var1);
         if (var3 || var2 == null || this.tickCounter - this.waitSince >= 12) {
            this.waitTargetId = -1;
         }
      }
   }

   public static void onQueued(C_03562565<?> var0) {
      e var1 = instance;
      if (var1 != null && var1.armWire && var0 instanceof C_20099658) {
         var1.armWire = false;
         if (!RotationManager.get().isOwner(var1)) {
            return;
         }

         C_57778754 var2 = Minecraft.m_20213497().f_28396371;
         u.forceNextMovementLook(
            var1.turnYaw,
            var1.turnPitchForced ? var1.turnPitch : Float.NaN,
            var2 != null ? var2.f_80130373 : var1.turnYaw,
            var2 != null ? var2.f_03549461 : 0.0F
         );
      }
   }

   private void attack(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      if (var2 != null && var1.f_26407825 != null && var1.f_17639899 != null) {
         C_42232651 var3 = var1.f_26407825.m_99124674(this.targetId);
         if (var2.m_14571956()) {
            this.swingOwed = false;
         } else {
            boolean var4 = !(var3 instanceof C_40996800) || var3.f_42219270;
            boolean var5 = !var4 && (this.heldHit ? reachTo(var2, var3) > 3.0 || !inSight(var1, var2, var3) : reachTo(var2, var3) > 3.3);
            if (!var4 && !var5) {
               if (this.debug.getBoolean()) {
                  this.sentCheckAt = System.nanoTime();
                  this.sentCheckTick = this.tickCounter;
                  float var6 = C_45510667.m_83449261(this.turnYaw - var2.f_80130373);
                  Float var7 = u.lastForcedYaw();
                  Conditions.message(
                     this.fishing ? S.d("xQIjL1XwRB3xyVoTlKdOln+V", 615340230) : S.d("JRdWmtSiKKYhTnR7SeYuiw==", -548121192),
                     String.format(
                        S.d(
                           "ob7orOnKSwExSQC+bCIE/x+2JQdvZEZacZVCzEgcyaIeNsK7NkFmgVUMtVgOAb71fABIKQuMV7WaNDKlrWbU6J6iKDqjpoO7s9UINDTsST4j+czfxxa0BGVQty0M1b278y7GU7nZ7JA1Jln+l3I=",
                           1184140931
                        ),
                        var6,
                        this.turnYaw,
                        var7 == null ? S.d("rIEVRCWZeeQ3F2W0/bmIEmEA", 459301378) : String.format(S.d("QE9uf9ZO1LjDwPPR", 1384756852), var7),
                        var3.m_98997855()
                     )
                  );
               }

               this.checkServerSprint = ServerSprint.sprinting(var2);
               this.checkKnockbackItem = holdsKnockback(var2);
               this.swingOwed = false;
               var2.m_68509015();
               this.reissuing = true;

               try {
                  var1.f_17639899.m_41462154(var2, var3);
               } finally {
                  this.reissuing = false;
               }

               double var12 = var3.f_78826675 - var2.f_78826675;
               double var8 = var3.f_97691941 - var2.f_97691941;
               this.checkAwayYaw = (float)Math.toDegrees(Math.atan2(-var12, var8));
               this.checkTurnYaw = this.turnYaw;
               this.checkSentTick = this.tickCounter;
               this.checkHurtSeen = false;
               this.checkPrevHurt = ((C_40996800)var3).f_51635995;
               this.checkTargetId = var3.m_27036738();
               this.compensateNext = this.forceForwardWasUsed && !this.fishing;
               this.forceForwardWasUsed = false;
            } else {
               this.payOwedSwing(var1);
               if (this.debug.getBoolean()) {
                  Conditions.message(
                     this.fishing ? S.d("Y15IKXypxQeRZ7TdJU9B+crO", -735537381) : S.d("LRwCndyTAHE/uhjVxNVZhw==", -1655290233),
                     var4
                        ? S.d("rrhTEZneH3eSmPSh8S10efZNu7nYND57PSD2Vbamxdx0ezF+pGGN+XdiqDhJ2iJ/dXAJxM+bKXADO6CGaDYJTCMEbCkTQtGl", 569967467)
                        : S.d(
                           "77H9T+PWA5EAcsLxeaSBEFdnXr1s99MsLJ+QT8r6ZLsAtHD6K/thm6ObuznhjjpJeuIkP8eyKZJcjdX3Htl3pw7sXrWH7sYIs4XzQnEMpqhhqoq26qaskamBzoQ4POlfLMDcPAxfDT83XRkG/F0HR+JhNnqpgAXaq4LmqLOt//xdzIsNY8cWFhvZCeI=",
                           -78356530
                        )
                  );
               }
            }
         }
      } else {
         this.swingOwed = false;
      }
   }

   public static boolean keepsSprint() {
      e var0 = instance;
      return var0 != null && var0.sprintWanted && RotationManager.get().isOwner(var0);
   }

   public static void adjustInput(C_54206210 var0) {
      float[] var1 = adjust(var0.f_81168741, var0.f_54482307, var0.f_28813338);
      var0.f_81168741 = var1[0];
      var0.f_54482307 = var1[1];
   }

   public static void adjustMovement(C_57778754 var0) {
      float[] var1 = adjust(var0.f_21699669, var0.f_33223369, var0.m_40164672() || var0.m_14571956());
      var0.f_21699669 = var1[0];
      var0.f_33223369 = var1[1];
   }

   private static float[] adjust(float var0, float var1, boolean var2) {
      e var3 = instance;
      if (var3 != null && var2) {
         var3.compensateNext = false;
         return new float[]{var0, var1};
      }

      if (var3 != null) {
         boolean var4 = RotationManager.get().isOwner(var3);
         if (var4 && var3.sprintWanted) {
            C_57778754 var5 = Minecraft.m_20213497().f_28396371;
            if (var5 != null && !var5.m_27780286() && canStartSprint(var5)) {
               var5.m_48388745(true);
            }
         }

         var3.compensateNext = false;
      }

      return new float[]{var0, var1};
   }

   private void blatantTick(Minecraft var1) {
      C_57778754 var2 = var1.f_28396371;
      if (this.blatant() && this.state == 0 && var2 != null && var1.f_26407825 != null && var1.f_70816363 == null) {
         boolean var3 = var1.f_58088711.f_16700522.m_70603120() || this.tickCounter - this.lastClickTick <= 1;
         if (var3 && !var2.m_14571956() && !InputLock.locked() && !Claims.blocked(this, Claims.Resource.LOOK)) {
            if (var1.f_81460813 == null || var1.f_81460813.f_92820457 != C_25850426.f_13890456) {
               long var4 = System.currentTimeMillis();
               this.blatantRounds.values().removeIf(var1x -> this.tickCounter - var1x > 100);
               ArrayList var6 = new ArrayList();

               for (C_40996800 var8 : var1.f_26407825.f_51003174) {
                  if (var8 != var2 && this.blatantSkip(var1, var8) == null) {
                     var6.add(var8);
                  }
               }

               var6.sort((var1x, var2x) -> Double.compare(reachTo(var2, var1x), reachTo(var2, var2x)));
               if (this.preferredId >= 0 && this.tickCounter - this.preferredTick <= 10) {
                  for (int var14 = 0; var14 < var6.size(); var14++) {
                     if (((C_40996800)var6.get(var14)).m_27036738() == this.preferredId) {
                        C_40996800 var16 = (C_40996800)var6.get(var14);
                        var6.clear();
                        var6.add(var16);
                        break;
                     }
                  }
               }

               for (C_40996800 var17 : var6) {
                  Integer var9 = this.blatantRounds.get(var17.m_27036738());
                  boolean var10 = var9 == null || this.tickCounter - var9 >= 10;
                  int var11 = (int)Math.ceil(this.blatantDelay.getInt(0) / 50.0);
                  if (var10 || var11 <= 0 || this.tickCounter - var9 >= var11) {
                     boolean var12 = this.displaceLeft;
                     Float var13 = this.chooseYaw(var1, var17);
                     if (var13 != null && !this.fishing) {
                        if (var10) {
                           this.blatantRounds.put(var17.m_27036738(), this.tickCounter);
                        }

                        this.lastDisplaceAt = var4;
                        this.targetId = var17.m_27036738();
                        this.displaceYaw = var13;
                        this.state = 1;
                        this.sprintResetDone = false;
                        this.heldHit = false;
                        this.retries = 0;
                        return;
                     }

                     this.displaceLeft = var12;
                  }
               }
            }
         }
      }
   }

   private String blatantSkip(Minecraft var1, C_40996800 var2) {
      if (!var2.f_42219270 && var2.f_74213954 == 0 && !var2.m_13836848()) {
         if (reachTo(var1.f_28396371, var2) > 3.0) {
            return S.d("6+8d9XrFXKSMKTkQ7d6GfpI9uhRAK1BF", 394981308);
         } else {
            String var3 = this.displaceAllowed(var1, var2);
            if (var3 != null) {
               return var3;
            } else {
               boolean var4 = holdsKnockback(var1.f_28396371);
               if (var4 || var1.f_28396371.m_27780286() || this.autoSprint.getBoolean() && canStartSprint(var1.f_28396371)) {
                  return !var4 && !this.autoSprint.getBoolean() && ServerSprint.spent()
                     ? S.d("QjyF0xB9AbZoA5GpoIBt/SIo7tSUQRy5u3xPnSWOTxaPQwA//2/qpRaKN+gwKn8YwpbsmSNgzcAo+EX01oI=", -192174390)
                     : null;
               } else {
                  return S.d("tP9MzoPQvGRcS9KjQzbheI3L5caZ0CoCArG/a7A1sAtKQyw1U3bOrfA6y8T/IetRPtyOvRxL5BDWAv6gY41ytQ==", -1618264683);
               }
            }
         }
      } else {
         return S.d("kt05fkNH6l4=", 618263313);
      }
   }

   private String skipReason(Minecraft var1, C_40996800 var2) {
      if (Claims.blocked(this, Claims.Resource.LOOK)) {
         return S.d("IOVcU3m7Vi4Fc8HL/32Fp+dPaUWeJ8HzOYr8MjvMP/nzSFAAXMOHfxtzFr5k/sCQ15ldPMNz", 1452638211);
      }

      if (!var2.f_42219270 && var2.f_74213954 == 0) {
         if (reachTo(var1.f_28396371, var2) > 3.0) {
            return S.d("hFEdoEFWNjRIxbcP0Ap3OQx5S1oMmX4UJ80uoKGUyExN6jl4wQs=", 1378015524);
         } else {
            int var3 = this.hurtTimeLimit(var1);
            if (var2.f_51635995 > var3) {
               return S.d("VkkAOdBcieNkMKm6kWtlzQsvb5ngXBSYLlKzcFEUK2U=", 1752746253)
                  + var2.f_51635995
                  + S.d("hprAaUMS", 1651915978)
                  + var3
                  + S.d("SgEnov3M8fShfy8rxSC+ritoLW5kAxTXo/G/upG4jndaa0RIDC0=", 1844120971);
            } else if (var2.m_27036738() == this.waitTargetId) {
               return S.d("FNwsgcqTmrpBKa6V451OI27Jb2J4cz3v3oRhSztKeZq+lpQl+j/GViO95cwmnxKtHBH9ZEoovFoXxBA5jaRiXoUWN7euaGX1", 1881260261);
            } else if (System.currentTimeMillis() - this.lastDisplaceAt < this.delay.getInt(0)) {
               return S.d("sUk2w7tahtEc9z38GyCEVnWr", -331675691);
            } else {
               boolean var4 = holdsKnockback(var1.f_28396371);
               if (var4 || var1.f_28396371.m_27780286() || this.autoSprint.getBoolean() && canStartSprint(var1.f_28396371)) {
                  return !var4 && !this.autoSprint.getBoolean() && ServerSprint.spent()
                     ? S.d("uEhuGHjkBbR6wjHidixfQdo5WTZRxgAr3YGNM9LySfhAs0rASrNN2hyTw16HQySVN49ytjPL4JsEJ0Sa3GU=", 677768957)
                     : null;
               } else {
                  return S.d("i8sNdfgIRWVJaYqJAiTMrDBVQxifSvjZme9YRgcuIVvpbndnH0M2Ihh7FNLae7pub+Y/l9BkUVcvcqtimzhVkw==", 600524725);
               }
            }
         }
      } else {
         return S.d("mcXXHvuB+r7muN6hd6/KD0ut2751dw==", -1585691424);
      }
   }

   private void noteSkip(C_40996800 var1, String var2) {
      if (this.debug.getBoolean()) {
         long var3 = System.currentTimeMillis();
         if (!var2.equals(this.lastSkip) || var3 - this.lastSkipAt >= 500L) {
            this.lastSkip = var2;
            this.lastSkipAt = var3;
            Conditions.message(
               this.skipModule, S.d("d1P/ZdXcaRflVO9fzVylfbslyM6yhSnVcf7I9Q==", -514326549) + var1.m_98997855() + S.d("0NpPy2Wz", 2099786496) + var2
            );
         }
      }
   }

   private static boolean canStartSprint(C_57778754 var0) {
      return (var0.m_78327552().m_29515665() > 6 || var0.f_77844715.f_77637162)
         && !var0.m_14571956()
         && !var0.m_27258118(C_26934808.f_80991810)
         && !var0.m_40164672()
         && !var0.f_76585361;
   }

   private static boolean holdsKnockback(C_57778754 var0) {
      return C_47465897.m_81396724(var0) > 0;
   }

   private static boolean movementKeyDown(Minecraft var0) {
      return var0.f_58088711.f_15607202.m_70603120()
         || var0.f_58088711.f_46759128.m_70603120()
         || var0.f_58088711.f_20678369.m_70603120()
         || var0.f_58088711.f_25268871.m_70603120();
   }

   private C_40996800 crosshairPlayer(Minecraft var1) {
      C_24654288 var2 = var1.f_81460813;
      if (var2 != null && var2.f_92820457 == C_25850426.f_19478796 && var2.f_38514196 instanceof C_40996800) {
         C_40996800 var3 = (C_40996800)var2.f_38514196;
         return !var3.f_42219270 && var3.f_74213954 == 0 && !(reachTo(var1.f_28396371, var3) > 3.0) ? var3 : null;
      } else {
         return null;
      }
   }

   private Float pushYaw(Minecraft var1, C_40996800 var2) {
      String var3 = this.direction.getString();
      if (!S.d("Fa0VYyDcVRQ=", 1308713452).equals(var3) && !S.d("9c1my+ZELqbxZg==", 1248420144).equals(var3)) {
         long var13 = System.currentTimeMillis();
         e.Combo var6 = this.combos.get(var2.m_27036738());
         if (var6 != null && var13 - var6.at <= 1000L) {
            double var14 = var2.f_78826675 - var1.f_28396371.f_78826675;
            double var9 = var2.f_97691941 - var1.f_28396371.f_97691941;
            double var11 = Math.toRadians(var6.yaw);
            this.displaceLeft = var14 * Math.cos(var11) + var9 * Math.sin(var11) < 0.0;
            return var6.yaw;
         }

         Float var7 = this.dynamicYaw(var1, var2);
         if (var7 != null) {
            if (this.combos.size() > 32) {
               Iterator var8 = this.combos.values().iterator();

               while (var8.hasNext()) {
                  if (var13 - ((e.Combo)var8.next()).at > 1000L) {
                     var8.remove();
                  }
               }
            }

            this.combos.put(var2.m_27036738(), new e.Combo(var7, var13));
         }

         return var7;
      } else {
         this.displaceLeft = S.d("p3zZDze4sgo=", 259115431).equals(var3);
         float var4 = var1.f_28396371.f_80130373;
         float var5 = this.yawOffset.getInt(90);
         return this.displaceLeft ? var4 - var5 : var4 + var5;
      }
   }

   private Float dynamicYaw(Minecraft var1, C_40996800 var2) {
      double var3 = this.kbTravel(var1);
      double var5 = 0.0;
      double var7 = 0.0;
      double var9 = 0.0;

      for (int var11 = 0; var11 < 32; var11++) {
         double var12 = (Math.PI * 2) * var11 / 32.0;
         double var14 = Math.cos(var12);
         double var16 = Math.sin(var12);
         double var18 = this.scorePath(var1, var2, var14, var16);
         if (var18 > 0.0) {
            var18 *= this.landingOpenness(var1, var2, var14, var16, var3);
         }

         if (var18 > var9) {
            var9 = var18;
            var5 = var14;
            var7 = var16;
         }
      }

      if (var9 <= 0.0) {
         return null;
      }

      double var20 = var2.f_78826675 - var1.f_28396371.f_78826675;
      double var13 = var2.f_97691941 - var1.f_28396371.f_97691941;
      double var15 = var2.f_78826675 + var5 - var1.f_28396371.f_78826675;
      double var17 = var2.f_97691941 + var7 - var1.f_28396371.f_97691941;
      this.displaceLeft = var20 * var17 - var13 * var15 < 0.0;
      return (float)(Math.toDegrees(Math.atan2(var7, var5)) - 90.0);
   }

   private double scorePath(Minecraft var1, C_40996800 var2, double var3, double var5) {
      double var7 = -var5;
      double var9 = var3;
      double var11 = 0.0;
      double var13 = 0.0;
      int var15 = 0;
      C_82690114 var16 = var2.m_41837471().m_06884845(0.03, 0.0, 0.03);

      for (int var17 = 1; var17 <= 24; var17++) {
         double var18 = var17 * 0.5;
         if (!pathClear(var1, var2, var16, var3, var5, var13, var18)) {
            break;
         }

         var13 = var18;
         boolean var20 = false;

         for (int var21 = -1; var21 <= 1; var21++) {
            double var22 = var2.f_78826675 + var3 * var18 + var7 * var21 * 0.45;
            double var24 = var2.f_97691941 + var5 * var18 + var9 * var21 * 0.45;
            if (isVoidColumn(var1, var22, var2.f_31030949, var24)) {
               var11 += (var21 == 0 ? 1.4 : 1.0) * (12.5 - var18);
               var20 |= var21 == 0;
            }
         }

         if (var20) {
            var11 += ++var15 * 2.0;
         } else {
            var15 = 0;
         }
      }

      return var11;
   }

   private static boolean pathClear(Minecraft var0, C_40996800 var1, C_82690114 var2, double var3, double var5, double var7, double var9) {
      for (double var11 = var7 + 0.25; var11 <= var9 + 1.0E-4; var11 += 0.25) {
         if (!var0.f_26407825.m_96987242(var1, var2.m_64578311(var3 * var11, 0.0, var5 * var11)).isEmpty()) {
            return false;
         }
      }

      return true;
   }

   private static boolean isVoidColumn(Minecraft var0, double var1, double var3, double var5) {
      int var7 = C_45510667.m_80489169(var1);
      int var8 = C_45510667.m_80489169(var5);
      int var9 = C_45510667.m_80489169(var3) - 1;
      int var10 = Math.max(0, var9 - 10);

      for (int var11 = var9; var11 >= var10; var11--) {
         if (!var0.f_26407825.m_64558657(new C_32594356(var7, var11, var8))) {
            return false;
         }
      }

      return true;
   }

   private Float voidYawNear(Minecraft var1, C_40996800 var2, int var3) {
      int var4 = C_45510667.m_80489169(var2.f_78826675);
      int var5 = C_45510667.m_80489169(var2.f_97691941);
      double var6 = Double.MAX_VALUE;
      int var8 = 0;
      int var9 = 0;

      for (int var10 = -var3; var10 <= var3; var10++) {
         for (int var11 = -var3; var11 <= var3; var11++) {
            double var12 = var10 * var10 + var11 * var11;
            if (!(var12 < 1.0) && !(var12 > (double)var3 * var3) && var12 < var6 && isVoidColumn(var1, var4 + var10 + 0.5, var2.f_31030949, var5 + var11 + 0.5)
               )
             {
               var6 = var12;
               var8 = var10;
               var9 = var11;
            }
         }
      }

      return var6 == Double.MAX_VALUE ? null : (float)(Math.toDegrees(Math.atan2(var9, var8)) - 90.0);
   }

   private double kbTravel(Minecraft var1) {
      int var2 = 1;
      if (var1.f_28396371 != null) {
         var2 += C_47465897.m_81396724(var1.f_28396371);
      }

      return 2.0 + var2 * 2.5;
   }

   private double landingOpenness(Minecraft var1, C_40996800 var2, double var3, double var5, double var7) {
      int var9 = C_45510667.m_80489169(var2.f_78826675 + var3 * var7);
      int var10 = C_45510667.m_80489169(var2.f_97691941 + var5 * var7);
      int var11 = C_45510667.m_80489169(var2.f_31030949);
      double var12 = 64.0;

      for (int var14 = -8; var14 <= 8; var14++) {
         for (int var15 = -8; var15 <= 8; var15++) {
            double var16 = var14 * var14 + var15 * var15;
            if (var16 < var12 && landColumn(var1, var9 + var14, var11, var10 + var15)) {
               var12 = var16;
            }
         }
      }

      return 0.25 + 0.75 * Math.min(1.0, Math.sqrt(var12) / 8.0);
   }

   private static boolean landColumn(Minecraft var0, int var1, int var2, int var3) {
      for (int var4 = var2 + 1; var4 >= var2 - 3; var4--) {
         C_32594356 var5 = new C_32594356(var1, var4, var3);
         if (!var0.f_26407825.m_64558657(var5) && var0.f_26407825.m_77852500(var5).m_41958956().m_80029306().m_99009358()) {
            return true;
         }
      }

      return false;
   }

   private void updateArrow(Minecraft var1) {
      if (this.active() && this.showDirection.getBoolean() && var1.f_28396371 != null && var1.f_26407825 != null) {
         C_40996800 var2 = this.crosshairPlayer(var1);
         boolean var3 = this.displaceLeft;
         boolean var4 = this.fishing;
         Float var5 = var2 != null ? this.chooseYaw(var1, var2) : null;
         this.displaceLeft = var3;
         this.fishing = var4;
         if (var5 != null) {
            this.arrowTarget = var2;
            this.arrowYaw = var5;
            this.arrowSeenAt = System.currentTimeMillis();
         }
      } else {
         this.arrowTarget = null;
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      C_40996800 var3 = this.arrowTarget;
      Float var4 = this.arrowYaw;
      if (var3 != null && var4 != null && !var3.f_42219270 && this.showDirection.getBoolean() && this.active()) {
         long var5 = System.currentTimeMillis() - this.arrowSeenAt;
         float var7 = var5 <= 60L ? 1.0F : 1.0F - (float)(var5 - 60L) / 250.0F;
         if (var7 <= 0.0F) {
            this.arrowTarget = null;
         } else {
            float var8 = var1.partialTicks;
            double var9 = var3.f_09368719 + (var3.f_78826675 - var3.f_09368719) * var8 - var2.m_64046137().f_38088493;
            double var11 = var3.f_93723721 + (var3.f_31030949 - var3.f_93723721) * var8 + var3.f_80245663 * 0.5 - var2.m_64046137().f_85335818;
            double var13 = var3.f_84066837 + (var3.f_97691941 - var3.f_84066837) * var8 - var2.m_64046137().f_51446732;
            double var15 = Math.toRadians(var4.floatValue());
            double var17 = -Math.sin(var15);
            double var19 = Math.cos(var15);
            double var21 = var3.f_89295741 * 0.5 + 0.24;
            double var23 = var9 + var17 * var21;
            double var25 = var13 + var19 * var21;
            double var27 = var23 + var17 * 0.74;
            double var29 = var25 + var19 * 0.74;
            double var31 = var23 + var17 * 0.56;
            double var33 = var25 + var19 * 0.56;
            double var35 = var27 + var17 * 0.52;
            double var37 = var29 + var19 * 0.52;
            GL11.glPushMatrix();
            GL11.glPushAttrib(24837);
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 771);
            GL11.glDisable(3553);
            GL11.glDisable(2896);
            GL11.glDisable(2929);
            GL11.glDisable(2884);
            GL11.glDepthMask(false);
            GL11.glEnable(2848);
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 0.82F * var7);
            GL11.glBegin(4);
            GL11.glVertex3d(var23, var11, var25);
            GL11.glVertex3d(var27, var11 - 0.08, var29);
            GL11.glVertex3d(var27, var11 + 0.08, var29);
            GL11.glVertex3d(var31, var11 - 0.3, var33);
            GL11.glVertex3d(var35, var11, var37);
            GL11.glVertex3d(var31, var11 + 0.3, var33);
            GL11.glEnd();
            GL11.glLineWidth(2.0F);
            GL11.glColor4f(0.0F, 0.0F, 0.0F, 0.95F * var7);
            GL11.glBegin(2);
            GL11.glVertex3d(var23, var11, var25);
            GL11.glVertex3d(var27, var11 - 0.08, var29);
            GL11.glVertex3d(var31, var11 - 0.3, var33);
            GL11.glVertex3d(var35, var11, var37);
            GL11.glVertex3d(var31, var11 + 0.3, var33);
            GL11.glVertex3d(var27, var11 + 0.08, var29);
            GL11.glEnd();
            GL11.glDepthMask(true);
            GL11.glPopAttrib();
            GL11.glPopMatrix();
         }
      }
   }

   private static final class Combo {
      final float yaw;
      long at;

      Combo(float var1, long var2) {
         this.yaw = var1;
         this.at = var2;
      }
   }
}
