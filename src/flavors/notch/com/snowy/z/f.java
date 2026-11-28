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
import org.lwjgl.opengl.GL11;

public final class f {
   public static final String CAT = S.d("ihis3EZ5BMsT4PpuIKBc/w==", 48371933);
   public static final String DYNAMIC = S.d("uYvPKzezlWYtIN+Vl5GDGygk", 912602029);
   public static final String LEFT = S.d("22GMZsSYT5o=", 1849375634);
   public static final String RIGHT = S.d("CpT18grwAp8PSA==", -1680912711);
   private static final String[] DIRECTIONS = new String[]{
      S.d("aO5Knsg9Myw1DP92OzEJU5K4", 2010149635), S.d("23WCv9sLRI8=", -2007943481), S.d("BUsR4DsCVB/Ghw==", 392866230)
   };
   public static final String NORMAL = S.d("680R4noPWQSIeg==", 1013630984);
   public static final String BLATANT = S.d("3Zsvu323AHQ=", 2062688419);
   private static final String[] MODES = new String[]{S.d("UH7UUX2o3ea4bw==", -1040618068), S.d("1yBkZJP9AtQ=", 1313727207)};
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
   private static f instance;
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
   private wn arrowTarget;
   private long arrowSeenAt;
   private int swallowedTick = -100;
   private double measuredRtt = -1.0;
   private final int[] rttSamples = new int[7];
   private int rttSampleCount;
   private int rttSampleNext;
   private int probeTargetId = -1;
   private int probeSentTick;
   private int probePrevHurt;
   private ff<?> pendingSwing;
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
   private String skipModule = S.d("p8A1hgYg7nF2W7wa07wOSA==", 888076429);
   private String lastWhyNot = "";
   private String lastSkip;
   private long lastSkipAt;
   private static final long COMBO_MS = 1000L;
   private final Map<Integer, f.Combo> combos = new HashMap<>();
   private static final int LAND_RADIUS = 8;
   private static final int LAND_UP = 1;
   private static final int LAND_DOWN = 3;

   private float[] jittered(float var1, float var2, float var3) {
      float var4 = this.randomOffset.getInt(5);
      if (var4 <= 0.0F) {
         return new float[]{var1, var3};
      }

      float var5 = ns.g(var1 - var2);
      float var6 = Math.min(Math.abs(var5), this.random.nextFloat() * var4);
      float var7 = var2 + Math.signum(var5) * (Math.abs(var5) - var6);
      float var8 = var4 * (0.2F + this.random.nextFloat() * 0.3F);
      float var9 = ns.a(var3 + (this.random.nextBoolean() ? var8 : -var8), -90.0F, 90.0F);
      return new float[]{var7, var9};
   }

   private static boolean inSight(ave var0, bew var1, pk var2) {
      aui var3 = var1.e(1.0F);
      double var4 = var2.ao();
      aug var6 = var2.aR().b(var4, var4, var4);
      aui var7 = new aui(Math.max(var6.a, Math.min(var3.a, var6.d)), Math.max(var6.b, Math.min(var3.b, var6.e)), Math.max(var6.c, Math.min(var3.c, var6.f)));
      aui var8 = new aui((var6.a + var6.d) / 2.0, (var6.b + var6.e) / 2.0, (var6.c + var6.f) / 2.0);
      return var0.f.a(var3, var7, false, true, false) == null || var0.f.a(var3, var8, false, true, false) == null;
   }

   private static boolean underCrosshair(ave var0, pk var1) {
      auh var2 = var0.s;
      return var2 != null && var2.a == auh.a.c && var2.d == var1 ? true : Recovered_20.target() == var1;
   }

   private static double reachTo(bew var0, pk var1) {
      aui var2 = var0.e(1.0F);
      double var3 = var1.ao();
      aug var5 = var1.aR().b(var3, var3, var3);
      double var6 = Math.max(var5.a, Math.min(var2.a, var5.d));
      double var8 = Math.max(var5.b, Math.min(var2.b, var5.e));
      double var10 = Math.max(var5.c, Math.min(var2.c, var5.f));
      double var12 = var2.a - var6;
      double var14 = var2.b - var8;
      double var16 = var2.c - var10;
      return Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16);
   }

   public f(Configuration var1) {
      Claims.register(this, 60, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 == Claims.Resource.LOOK ? f.this.state != 0 : var1 == Claims.Resource.ATTACK && f.isBusy();
         }
      });
      instance = this;
      this.enabled = var1.get(
         S.d("eOcWrk9+hk65v9si0qk5cA==", 1150275342),
         S.d("628ZU+1XkVmM+4oaMvs=", 25110941),
         false,
         S.d(
            "8yMyjxm3TZlYfPNztLAVu4Eyes1fgUrXIlKDn2YUDltknuYS+PQuspMTSLb8YBPbMX/zlsoykrQp1N7yhYV8ggU3EROSxWRqtjxX2Wsmp5Yae0c/SCSCPREBlk7LuzryhVN/r7xvcNkXX+D0zDI=",
            -493050728
         )
      );
      this.direction = var1.get(
         S.d("P+Ycm/GXGeFJ1GF5rr/slw==", 949580232),
         S.d("P8p4ILZfvhP12z72S8/DuUMR", -995074439),
         S.d("buANrLi/xKh48Dixpp4ygmGW", 1459385069),
         S.d(
            "T2Ycxqcuy2KfQ6sZk65fFaz1zm+NiGZBHOaCrscMUQBp54LxYvXYHp5gdIQD6aQn2l9HgMcvC5kZqAouhJromaq7eZNKkgXZXQNeWGMFjkSvZPpuKR7ts5Q7Pp0/4+CGxZURWcbXuJ5ZEuLyqCBS5rX70vAnoagKr8bsTXPn/58hbbJzGtd4E4jxHOi4CKF3juPtP45Dgu0rp0jihZ0LDyzI75UH5ii5IJVl298qE7/3ObTbK47AwtRqbWUE+U2cQSEKTjUo44fm40gj9qdjqdnurBFQ0h92okMNQNmq5M6Rxb4OslgVT9eubzyPjPJWZvSM65pJGaGiFQu/E/+ha23gK1Wzv5BwUTD8Uu8DCKw=",
            -217832529
         ),
         DIRECTIONS
      );
      this.yawOffset = var1.get(
         S.d("ZM0SCj9JtwPWpCcTEt5EDQ==", 210580487),
         S.d("df6kYkpzv6iYmlDmnHuCMgtYslc=", -2032006607),
         90,
         S.d("jhnS2J6vTWimAAZExnU52yaqURA4CqgfZu8H3wrbopaYl+7jbV2uAL7qXsuS3cQ66koAYIBWGYSVgZKdGrA=", 923591719),
         0,
         180
      );
      this.targetHurtTime = var1.get(
         S.d("/t5GZajYUBBCU7P22IwKew==", -729318800),
         S.d("OCbCzCBBiBdVNLb4lyOdKfUWT4yz3Z/5erK0elmXlU8=", 941577368),
         0,
         S.d(
            "1nk0HkB66KAJCgwXl5802omos5bcCcfctNkDsgKWDCmx+c21QitnrldKtKIXcqxJZE7j4HaQoYnwGWjAX7xvpW23l6XDEw1dwmmC+Km03fLowIjgsWm6OEwTbdJ1gyD7VFM3+QHOHfoTz0nA+kH12vsauvKOi1Ja1roT8k91saFg7LHA7NCYD5qdF2Z3kELS",
            1368312847
         ),
         0,
         10
      );
      var1.getCategory(S.d("Ke6+EuAGgK135ko80+TsDw==", -1342909578)).remove(S.d("xdEj24KWlVrG8QvJxixvbg==", 351015415));
      this.maxTurn = var1.get(
         S.d("k9uzRm6Aa462qsYT2f72Pg==", 958027771),
         S.d("ro+xzcnQTGNNAm82AOZ0O2n8hM4xQ13y20RZs4lEKh0=", -184463627),
         180,
         S.d("v9XxbrqSVMniDbklAR4gifGT3ApAlzA2NdJn4K/nd/yRLr1z5eVSq/7NlLSxITjMw2tv5wRUmlQsGmslcuB+YTLCXJwJMZrG06E1jvqU", 462623823),
         10,
         180
      );
      this.randomOffset = var1.get(
         S.d("a8FfVmJbezmtGVooHySwOA==", 1665294716),
         S.d("e3OiEpCIYc4iMWM8wdMV0udsxI67pLDtFbc=", -916255581),
         5,
         S.d(
            "O9xQYBciG9DLxkuEa1cTn615Ffg2SpruHM1sGnZAHBvJ+xzEE+5kuPu2vozsLEi33QQsjrVVk9XBaOQXjnfAlUHJXcpjaU8fOZE51MI0il1RVem05iQCVt0WibtDFnUj2RWwWsmdTXIyfhd/AUKlfYWILnFypJc0ZDqdJWm5OkxAKr9KJYol9rPXYCF+oipzDFeRKZG2w2gZ7s+S3BL2XsRbGH9RpBvJBWlAKpemgEE1Cdb5Yf6foWs5woD9NikbFx6h0EgfBuVD4cWsHC4irWpKmbydjF26",
            -1278071738
         ),
         0,
         15
      );
      var1.getCategory(S.d("ir0krhSGMsO2RDlwMoezQQ==", -99984938)).remove(S.d("w51Yk0CM708vUw==", 1150986984));
      this.delay = var1.get(
         S.d("kAXdYEzbMmXMETFmUPPSqA==", 1640615421),
         S.d("USHprN1asgEZ3KuL577C5HjI", 937888919),
         0,
         S.d("QFQa40rxgE1p/cCZcc1dDIasem8FEGrouIjXVVa+y1MZIGwI/TrxT08ZYAUZcF4iDA7fyO2MvK+JQpCvCyyyJw==", -1212949631),
         0,
         2000
      );
      this.autoHurtTime = var1.get(
         S.d("5XfWlmgMMfVEQQFwyy8pkQ==", 1534094507),
         S.d("sMt/KLDKRiZbANYBW5X6iOhGV9DJunSlfjOO2A==", -226593871),
         true,
         S.d("J61WsBFDTfN1sls9C7CYhvatkeIkH86SqxbS90MbwQBnQJiIiiAPFPJLovcKqzCO5OvaU0QAA8X5ZzlKeMKk6/Q9uyymWDNmWFc=", -814309466)
      );
      this.autoSprint = var1.get(
         S.d("7IDoFQYZNlwamcaCtqtLXA==", 1703223291),
         S.d("sUPHxjsMMFzm3OWuGzf14Nd20SOyAA==", 561683660),
         true,
         S.d(
            "KBfCPgNdnnStMxbVnanvSdf1ZF5HXlApS3KqEI3I7t4promcUXK5iPjDzgIAh/9En7DlmgEWf/cUf9TzARAiX8DZ1naUH4BJC56Ky1bde5uxcV757Q0jdBpDxIzQHIEi5wBxE7utDLnFBeWd11qU7zpPq4ONC4rxAbsJk0ztdG/GSM89BJkzkqABUD34HQNHgZyudZzaJ9uEA7dlaabEBEDb5DoOpYHlPqQOIFOl0EsfdJLUcDcxpA==",
            -465735385
         )
      );
      Property var2 = var1.getCategory(S.d("V1vlLu9o+2ohFFV6TcAiNA==", -46162038)).get(S.d("IIiV5fI65Sk=", -1723002294));
      if (var2 != null && S.d("0pA9HsM81is3WI4S", -136576704).equals(var2.getString())) {
         var2.set(S.d("/LatvFF7rustbw==", -1313806004));
      } else if (var2 != null && S.d("pOqlLNcNnOvqzcMGXKg=", 793793324).equals(var2.getString())) {
         var2.set(S.d("/iumXNlcN3c=", 1523238195));
      }

      this.mode = var1.get(
         S.d("veKVsxVv0gn3cs3Uv+pnnQ==", 1703950720),
         S.d("Tc1nrYbSNr4=", -1628915051),
         S.d("SkGf/NiRS3mjgg==", 1134511093),
         S.d(
            "KGlmn18JtpMRRBDHQhERh8RzDSQzGPYiwVBQc/zKQLhDnh9zmvzd1TOvrrc3+7ZaNnYaLcGSnGP2iW6/plEM0mEUXb7KdjcxbOPcWGDyk0wI9tiY/JBU6MnGYaJxibDLEZU2kwaLZM1HA7ZwVayexUdnTyfsefGyQJZyYJKt1NPztK7R0AzabyOQSaEGQVnrOsstksn3V3FMMz6wn890QxHxS8IWwpEkGckyQqQyzn9pYXeFpk5PJPSLU2T8Tsbde0KTHoeX6aIl/tXmO2l0fNPn6Ss4ff9T9r5EAugnUDY7OkFDVahkaWtgwQaHoEXMfn9vfw==",
            1709344988
         ),
         MODES
      );
      Property var3 = var1.getCategory(S.d("hHuWzFISYU11gLsbz+KoBg==", 614944085)).get(S.d("vTlNWbJO41WKRsdmPWihCbwIJ0mNkeUZUzI=", 1635305283));
      int var4 = var3 != null ? var3.getInt(0) : 0;
      var1.getCategory(S.d("1v6mwUh5Jl5GGMbj5DbRzQ==", -393405752)).remove(S.d("MAWmore69Grj8MleYZYNVNpx55WLb1U+OU0=", 928790195));
      this.blatantDelay = var1.get(
         S.d("tKz9IjALYrHsddnQ0FKVhQ==", 900388085),
         S.d("BOLldKRKpvKKSwoJC0QWXrSjEzY=", -1896022551),
         var4,
         S.d("mn8Qrci9FKoHD7YL9qZgWyP+wO9hbPdRPXURtj0RC5o9HqYIdCpXDcgOzo6Fl0kMkeeMMiXXnpnt2A7Zy5aTDuW1DN7SlzIJBfyprBVvS0J67Zbf+6o=", -1670195150),
         0,
         500
      );
      this.ignoreTeammates = var1.get(
         S.d("xoBSvEqp3OUcfjbrMlnO1g==", -1965041778),
         S.d("7tZr/mdJDM5ux9SZ2uMk9qZJpVNUE/TjVzprA++26Gw=", -492499373),
         true,
         S.d("NiLe7CEL5RI8krLT1Ut48aHp/MaXrQtssVnhrc1FfekixoGgVhR6bmeJ", -977869269)
      );
      this.hasKnockback = var1.get(
         S.d("2n6TuSFP1UIxIdQhYuSUNg==", 1105124320),
         S.d("wwEfjbICszENisrmzvD2yLl5VsqGmSxOpWc=", -996931565),
         false,
         S.d("I3WDADhk7G8bAmHHsGetutggc4GC82nyHFkIkJfRZQBX1X6Uq1zqulWXGd3Mtg8VJQQLo6DFuMfHK0unrMhTTIMp5s5atI75", 1240691635)
      );
      this.showDirection = var1.get(
         S.d("wJqQbiWXl5vhDTYSdmkRJQ==", 602977735),
         S.d("YiK97SHcRqIDJfs8WBxYs1FcKMs2WqrpPPpRog==", -782864559),
         true,
         S.d("lvrz1nW7fNTkj9aV7l4q7Ex5sCT8uMmPxHQ5tvFTJ8tG9Tu55yVEly9L5xRJgLfgZWIfFFZfAIQD+k6NcyU9bHnGiMMihb8c6UBgyUW533FRgHFw3hlL4QfW", 2031337306)
      );
      var1.getCategory(S.d("u+3yHrAohh61EM2a1liIrA==", 1771284348)).remove(S.d("p/14wcN2v2+eeQ==", 1930310105));
      this.debug = Property.alwaysOff(S.d("161NHhijfridkQ==", 2090387403));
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
      return this.enabled.getBoolean() && S.d("/FJ28m1w3Bg=", 161962960).equals(this.mode.getString());
   }

   public static boolean isBusy() {
      f var0 = instance;
      return var0 == null ? false : var0.state != 0 || var0.tickCounter - var0.swallowedTick <= 1;
   }

   public static void noteClick() {
      f var0 = instance;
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

   private boolean withinMaxTurn(ave var1, float var2) {
      return Math.abs(ns.g(var2 - RotationManager.get().getSentYaw())) <= this.maxTurn.getInt(180);
   }

   public static boolean sentLastTick() {
      f var0 = instance;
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

   private int hurtTimeLimit(ave var1) {
      return this.autoHurtTime.getBoolean() && !(this.measuredRtt < 0.0) ? ns.a((int)Math.round(this.measuredRtt) + 1, 0, 10) : this.targetHurtTime.getInt(0);
   }

   public static int roundTripTicks() {
      f var0 = instance;
      return var0 != null && !(var0.measuredRtt < 0.0) ? (int)Math.round(var0.measuredRtt) : -1;
   }

   private void probeHit(pk var1) {
      if (this.probeTargetId < 0 && var1 instanceof wn && ((wn)var1).au == 0) {
         this.probeTargetId = var1.F();
         this.probeSentTick = this.tickCounter;
         this.probePrevHurt = 0;
      }
   }

   private void updateProbe(ave var1) {
      if (this.probeTargetId >= 0) {
         pk var2 = var1.f != null ? var1.f.a(this.probeTargetId) : null;
         if (var2 instanceof wn && this.tickCounter - this.probeSentTick <= 20) {
            int var3 = ((wn)var2).au;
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

   public static boolean onAttack(pk var0) {
      f var1 = instance;
      if (var1 == null) {
         return false;
      }

      f.Combo var2 = var0 != null ? var1.combos.get(var0.F()) : null;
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

   public static boolean deferSend(ff<?> var0) {
      f var1 = instance;
      if (var1 != null && !var1.releasingSwing) {
         ave var2 = ave.A();
         if (!var2.aJ()) {
            return false;
         }

         if (ScriptManager.isSendingNoEvent()) {
            if (var1.pendingSwing != null) {
               var1.releaseSwing();
            }

            return false;
         } else {
            if (var0 instanceof iy && var1.active() && var2.h != null && var2.s != null && var2.s.d instanceof wn) {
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
      ff var1 = this.pendingSwing;
      this.pendingSwing = null;
      bcy var2 = ave.A().u();
      if (var1 != null && var2 != null) {
         this.releasingSwing = true;

         try {
            var2.a(var1);
         } finally {
            this.releasingSwing = false;
         }
      }
   }

   private void payOwedSwing(ave var1) {
      if (this.swingOwed && var1.h != null && !var1.h.bS()) {
         var1.h.bw();
      }

      this.swingOwed = false;
   }

   private void followUpHit(ave var1) {
      if (this.checkTargetId >= 0) {
         pk var2 = var1.f != null ? var1.f.a(this.checkTargetId) : null;
         if (!(var2 instanceof wn)) {
            this.checkTargetId = -1;
         } else {
            wn var3 = (wn)var2;
            if (!this.checkHurtSeen) {
               boolean var14 = var3.au > this.checkPrevHurt;
               this.checkPrevHurt = var3.au;
               if (var14) {
                  this.checkHurtSeen = true;
                  this.checkHurtTick = this.tickCounter;
                  this.checkStartX = var3.s;
                  this.checkStartZ = var3.u;
               } else if (this.tickCounter - this.checkSentTick > 20) {
                  this.checkTargetId = -1;
                  if (this.debug.getBoolean()) {
                     Conditions.message(
                        this.fishing ? S.d("zw8BkOi2TXwbJmuCNuRG2gFO", 2134034769) : S.d("Hl/RskxM4YYCNtPDpnNhNw==", -1695293350),
                        S.d(
                           "/liXbaECPqnR+/nTtVEfoMpbzdzxP8iLex81ZqREh8m2slh8ETt0DXIxCfJ6dlndjJx2/Nj8fxcB0PXh1Zp+BE+iSse55s6dPqZ9B7XsIDik9TnyE7SL9y3IaeukZPb7yEwF2CQqpUaR6xAaUvfB6WlksrUBOf0zlhEGsVtvgOEpZO4QNX39tZ3vPKT7r8shtOAXu3g8j1GU1rfntlqekXfbQKo=",
                           -1514425453
                        )
                     );
                  }
               }
            } else if (this.tickCounter - this.checkHurtTick >= 6) {
               this.checkTargetId = -1;
               if (this.debug.getBoolean()) {
                  double var4 = var3.s - this.checkStartX;
                  double var6 = var3.u - this.checkStartZ;
                  double var8 = Math.hypot(var4, var6);
                  float var10 = (float)Math.toDegrees(Math.atan2(-var4, var6));
                  float var11 = Math.abs(ns.g(var10 - this.checkTurnYaw));
                  float var12 = Math.abs(ns.g(var10 - this.checkAwayYaw));
                  String var13 = var8 < 0.3
                     ? S.d("feuj4IhTvtVLlmwYjITTTFQOvvAs4tNdXVH6TQ==", 1661409886)
                     : (
                        var11 + 20.0F < var12
                           ? S.d("9f9KwY2S9PDmhBDMh+qR99TQXhPwRxarHL93Bw+Z79I=", 87328866)
                           : (
                              var12 + 20.0F < var11
                                 ? S.d(
                                    "SbIcdMq96s2oajlMVMF46mGyCqGd324872EnP7Q2zQXr7yFmoqzbP7EaOIdMpUi9f6NZ2cavLMb1f8uls3VVVQAc7BujeIchN9nuHb55YYJMVRpDlaM=",
                                    1978748393
                                 )
                                 : S.d("rx9jvhzrCzsz6ZnrRVNB+h5TbfKSQ36af8rojmV3vzrii3bdY/hcd4/eSwHfGsU4", -582392233)
                           )
                     );
                  Conditions.message(
                     this.fishing ? S.d("QH0q+RJDY5gOuETT3ndud7CB", 145447881) : S.d("+DNtwjGXINYc1CYQzQYJgw==", 1382582014),
                     String.format(
                        S.d(
                           "pEfkuYvbfGOie0cTIkz/oqnDLxLEBUUJBu3R8EfwutCG8GD9jaC3xemcE118REGvTXU4M2lp0FNqY7zxi7GBbabTHct4zvMFKM96xQVj7zeoIQScdHaTFglrluKq+mBXFw1/XYmHODnaVY8MjettKVqdKGDfeKiV3KciIqyOnlMRGFrgONwgUSw9/2f1CR6ytbmMTqv4Z0TD9aa4zlocm2fO72V06eiJTVEKg8YLautG9WbokCbaam5bF8lpEPsWvX1UIRj6tZ/VX2tyebvMew==",
                           -320640050
                        ),
                        var13,
                        var11,
                        var12,
                        var8,
                        this.checkKnockbackItem
                           ? S.d("vrin2Gfhf5xVrADLf0Z8I5XYQXLenzA2J6yaLEsGOCsV0q5R", -519431953)
                           : (
                              this.checkServerSprint
                                 ? S.d("O0VaYNlnw62DbmuAq8yyywG0Pjke9kVPimI=", 135355483)
                                 : S.d(
                                    "qGZh5WTn05b5QAyb0hCyb7vFC8q/R2EneoSIP6ojuZ5CdJJ5plPi8RPccoW4JA6jyTqzbAofxKyJSZ0Erppt71EBAMJk1UeJk3l6xYM8+c+S/hWWxvWJbTy8wHV/YGlBm244Ivugn48=",
                                    1853481836
                                 )
                           ),
                        this.measuredRtt < 0.0
                           ? S.d("+BgN8+dKb4nHWVRJ4IxjG3qSn8tTJGe9CvoRnCM7j48=", -1693431237)
                           : String.format(S.d("iTmhB1GTfZKN5rdOYb4GShKHzXY=", 2023452740), this.measuredRtt),
                        this.hurtTimeLimit(var1)
                     )
                  );
               }
            }
         }
      }
   }

   private boolean active() {
      return this.enabled.getBoolean() || Recovered_22.isEnabled();
   }

   private Float chooseYaw(ave var1, wn var2) {
      return this.chooseYaw(var1, var2, true);
   }

   private Float chooseYaw(ave var1, wn var2, boolean var3) {
      StringBuilder var4 = new StringBuilder();
      if (this.enabled.getBoolean() && var3) {
         boolean var5 = this.displaceLeft;
         String var6 = this.displaceAllowed(var1, var2);
         Float var7 = null;
         if (var6 == null) {
            var7 = this.pushYaw(var1, var2);
            if (var7 != null && !this.withinMaxTurn(var1, var7) && this.combos.remove(var2.F()) != null) {
               var7 = this.pushYaw(var1, var2);
            }

            if (var7 == null) {
               var6 = S.d("O7rv7ZGXXe/AO3MaxzqyhXfXIc3yO9L05iO0Ej2H6L4T/MySJI0uTN6XiaUqgIYUFo0=", 1822507459);
            } else if (!this.withinMaxTurn(var1, var7)) {
               var6 = String.format(
                  S.d("w9f8fDtVe5o0lYhTg3rKbt1XLRGs1yBrcRwl/249cBK/b0krkKbvYj4fJ921E4QmheFLA+eaNbo7haDv", -1584530949),
                  Math.abs(ns.g(var7 - RotationManager.get().getSentYaw())),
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

      if (Recovered_22.isEnabled()) {
         String var8 = fisherAllowed(var1, var2);
         if (var8 == null) {
            var8 = Recovered_22.whyNot(var1, var2);
         }

         if (var8 == null) {
            this.fishing = true;
            if (Recovered_22.voidOn()) {
               Float var9 = this.voidYawNear(var1, var2, 6);
               if (var9 != null) {
                  return var9;
               }
            }

            return Recovered_22.pullYaw(var1, var2);
         }

         var4.append(var4.length() == 0 ? "" : S.d("qu7l9Q==", -645025069)).append(S.d("m343UxwBL+A62Yx5gh5LbkiimZ/pTA==", 1755504528)).append(var8);
      }

      this.lastWhyNot = var4.toString();
      return null;
   }

   private String displaceAllowed(ave var1, wn var2) {
      if (Bots.isBot(var1, var2)) {
         return S.d("rey+4gEk", -1337154759);
      } else if (this.ignoreTeammates.getBoolean() && Teams.isTeammate(var1, var2)) {
         return S.d("k2Qs66H6k5Q3rQy6+F+51A==", -1891322792);
      } else {
         return this.hasKnockback.getBoolean() && !holdsKnockback(var1.h) ? S.d("GQwBmEsaudSewf1qDdWAp/wwlB55WFLZSIO6wFkl57CAUw==", 2132305776) : null;
      }
   }

   private static String fisherAllowed(ave var0, wn var1) {
      if (Bots.isBot(var0, var1)) {
         return S.d("aWOnRcXM", 1485273543);
      } else if (Recovered_22.ignoresTeammates() && Teams.isTeammate(var0, var1)) {
         return S.d("esuCOMFnHfzwqDZTeJXmKw==", 751497189);
      } else {
         return Recovered_22.needsKnockbackItem() && !holdsKnockback(var0.h) ? S.d("xRTY2AQY9dDI8l7NOg3N+JgyrZpPL7BcodV+sJSmldmFuw==", -845284833) : null;
      }
   }

   private boolean attackHeld(pk var1) {
      ave var2 = ave.A();
      if (!this.reissuing && this.active() && var2.h != null && var2.f != null && !Claims.blocked(this, Claims.Resource.LOOK) && var1 instanceof wn) {
         wn var3 = (wn)var1;
         if (this.state != 0) {
            return var3.F() == this.targetId;
         }

         if (this.blatant()) {
            boolean var4 = this.displaceLeft;
            boolean var5 = this.blatantSkip(var2, var3) == null && this.chooseYaw(var2, var3) != null && !this.fishing;
            this.displaceLeft = var4;
            this.preferredId = var3.F();
            this.preferredTick = this.tickCounter;
            if (var5) {
               this.swallowedTick = this.tickCounter;
               return true;
            }

            if (!Recovered_22.isEnabled()) {
               return false;
            }
         }

         boolean var9 = this.blatant();
         this.skipModule = this.enabled.getBoolean() && !var9 ? S.d("9neGAaE6Qb0XU53F+Ymimg==", 1666844961) : S.d("ldb+D1hOc8ImZ88L//L+SoXA", -193796524);
         if (!underCrosshair(var2, var3)) {
            this.noteSkip(var3, S.d("lshpOBZg3uPRfMCfi0tIRJvTgw5nKCPwCKNH/vPGCYgdHH6QzmsifnVIUGATowep", 533419905));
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
                  this.waitTargetId = var3.F();
                  this.waitSince = this.tickCounter;
                  this.targetId = var3.F();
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
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.h && this.state == 1) {
         if (Claims.blocked(this, Claims.Resource.LOOK)) {
            this.state = 0;
            this.payOwedSwing(var2);
         } else if (var2.m != null && !Recovered_3n.walking()) {
            this.state = 0;
            this.swingOwed = false;
         } else if (this.autoSprint.getBoolean() && !this.sprintResetDone && ServerSprint.spent() && GameAccess.serverSprinting(var2.h)) {
            ServerSprint.requestStop();
            this.sprintResetDone = true;
         } else {
            this.sprintResetDone = false;
            float var3 = RotationManager.get().getSentYaw();
            float var4 = var3 + ns.g(this.displaceYaw - var3);
            float var5 = RotationManager.get().getSentPitch();
            float[] var6 = this.jittered(var4, var3, var5);
            float var7 = var2.t.a;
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
      ave var2 = ave.A();
      if (var1.phase != TickEvent.Phase.START) {
         this.releaseSwing();
         this.forceForward = false;
         this.sprintWanted = false;
         this.armWire = false;
         this.tickCounter++;
         this.updateHitWait(var2);
         if (this.sentCheckAt != 0L && this.tickCounter - this.sentCheckTick >= 2) {
            if (s.lastAttackOnWire() < this.sentCheckAt) {
               this.checkTargetId = -1;
               Conditions.message(
                  this.fishing ? S.d("+22J73uOrcAgUnswAzykULIf", -1345709764) : S.d("8V2IPd3JNJjXG7uqEOeYgA==", 54274130),
                  S.d(
                     "9S24gaS3v3kl6ZjFPItcs2kgrnV02Lvj/nioNjo5VDxEhKKwkmJsjg8TOgrys46GGvUEbtKOkK+mcndOpG2BmAmF60oEz2wZe8HrsdOrc6Dhscd0XFcksYjyKPkXaZ+aZz9Y5bzYWDaDsc5d9h5whXY4WkDRX1LG9vU=",
                     -1633331218
                  )
               );
            }

            this.sentCheckAt = 0L;
         }

         this.followUpHit(var2);
         this.updateProbe(var2);
         this.blatantTick(var2);
         if (this.active()) {
            s.ensurePlaced();
         }

         if (this.spamSwingOwed) {
            this.spamSwingOwed = false;
            if (this.state != 0) {
               this.swingOwed = true;
            } else if (var2.h != null && !var2.h.bS()) {
               var2.h.bw();
               this.releaseSwing();
            }
         }

         this.updateArrow(var2);
      } else {
         if (this.state == 2 && !RotationManager.get().sentBy(this)) {
            this.state = ++this.retries <= 3 && var2.h != null && this.active() ? 1 : 0;
            if (this.state == 0) {
               this.payOwedSwing(var2);
            }

            if (this.state == 0 && this.debug.getBoolean()) {
               Conditions.message(
                  this.fishing ? S.d("hGCxMktqUnFfO1L/d3WVtai3", 879564467) : S.d("yYcN3G01MhHL2cEG0TO/mQ==", -1745360015),
                  S.d(
                     "F3XgSUO4HVSrBogYlWJHWVVEOnD3vPwT4a+R1mwDABQYNCOeXMNi3585bKis5Kf83EKOJlbViG46jqgt3yybIAOjFuxQpp7TWaaG0WEDqZiWc8NSjk1Gwn1Tso7ss5LJ9wyR2FNrKhbrPztxwkuH1/Es",
                     1159752968
                  )
               );
            }
         } else if (this.state == 2) {
            this.state = 0;
            this.attack(var2);
         } else if (this.state == 1 && (var2.h == null || !this.active())) {
            this.state = 0;
            this.payOwedSwing(var2);
         }
      }
   }

   private void updateHitWait(ave var1) {
      if (this.waitTargetId >= 0) {
         pk var2 = var1.f != null ? var1.f.a(this.waitTargetId) : null;
         boolean var3 = var2 instanceof wn && ((wn)var2).au > this.hurtTimeLimit(var1);
         if (var3 || var2 == null || this.tickCounter - this.waitSince >= 12) {
            this.waitTargetId = -1;
         }
      }
   }

   public static void onQueued(ff<?> var0) {
      f var1 = instance;
      if (var1 != null && var1.armWire && var0 instanceof ip) {
         var1.armWire = false;
         if (!RotationManager.get().isOwner(var1)) {
            return;
         }

         bew var2 = ave.A().h;
         s.forceNextMovementLook(
            var1.turnYaw, var1.turnPitchForced ? var1.turnPitch : Float.NaN, var2 != null ? var2.y : var1.turnYaw, var2 != null ? var2.z : 0.0F
         );
      }
   }

   private void attack(ave var1) {
      bew var2 = var1.h;
      if (var2 != null && var1.f != null && var1.c != null) {
         pk var3 = var1.f.a(this.targetId);
         if (var2.bS()) {
            this.swingOwed = false;
         } else {
            boolean var4 = !(var3 instanceof wn) || var3.I;
            boolean var5 = !var4 && (this.heldHit ? reachTo(var2, var3) > 3.0 || !inSight(var1, var2, var3) : reachTo(var2, var3) > 3.3);
            if (!var4 && !var5) {
               if (this.debug.getBoolean()) {
                  this.sentCheckAt = System.nanoTime();
                  this.sentCheckTick = this.tickCounter;
                  float var6 = ns.g(this.turnYaw - var2.y);
                  Float var7 = s.lastForcedYaw();
                  Conditions.message(
                     this.fishing ? S.d("L9gwacDnKA84lmHyQu9QbZBZ", -612051804) : S.d("a+67i8MGXUaelAU8dFU+LQ==", 122419768),
                     String.format(
                        S.d(
                           "Fifeu4JCabJEhuTMdbDkOLYLeUTjKEvtqLq7CSDbkCAQ11bODosLD1KcpsltralPlE80W8B2lA2aL1it3h+vWYrAxzNqKqbukJWfEUQL32c/2NxubvIDGtl6vvnebs7eIqxb5uL4sTiHyFrSA0g=",
                           9796882
                        ),
                        var6,
                        this.turnYaw,
                        var7 == null ? S.d("HAgZbyYziEqlgDBfeCKJYkwS", 275106425) : String.format(S.d("nqBjPl70bU1kKG2o", 1291970630), var7),
                        var3.e_()
                     )
                  );
               }

               this.checkServerSprint = ServerSprint.sprinting(var2);
               this.checkKnockbackItem = holdsKnockback(var2);
               this.swingOwed = false;
               var2.bw();
               this.reissuing = true;

               try {
                  var1.c.a(var2, var3);
               } finally {
                  this.reissuing = false;
               }

               double var12 = var3.s - var2.s;
               double var8 = var3.u - var2.u;
               this.checkAwayYaw = (float)Math.toDegrees(Math.atan2(-var12, var8));
               this.checkTurnYaw = this.turnYaw;
               this.checkSentTick = this.tickCounter;
               this.checkHurtSeen = false;
               this.checkPrevHurt = ((wn)var3).au;
               this.checkTargetId = var3.F();
               this.compensateNext = this.forceForwardWasUsed && !this.fishing;
               this.forceForwardWasUsed = false;
            } else {
               this.payOwedSwing(var1);
               if (this.debug.getBoolean()) {
                  Conditions.message(
                     this.fishing ? S.d("CMt8Yrjq1LJeOpWgBALMVHoJ", -738439857) : S.d("YSrNjBuw2ZQT7+EaS7JaYA==", -240034591),
                     var4
                        ? S.d("NA0ZcQDp/WZbe8eUi3A3uUR7Ik3wGAiLQXxasRKjuUa80WgHgAvbKWQQpYTUtp4/SfjGL5oMHlHoO2kI7+9iKXAt0pBQ4EgV", 789507171)
                        : S.d(
                           "x5d7AHK/SdVbMbOfJ4a2jtMYAA71zMbdj5aXVBTUpbwwXG7TlCqR47V7sJ6yXZ1iOE11rmXb0EL4sbEmKL56TcPJl8TT0QdJxUJxPZcPFVBKXN0pkBdT5r81TXGPGzGJ0495F5H6TALzo41ttDev6Zo3jP4X/gx52VHTYtWMe12c1EkSy09S76Kgn8E=",
                           -1105721879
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
      f var0 = instance;
      return var0 != null && var0.sprintWanted && RotationManager.get().isOwner(var0);
   }

   public static void adjustInput(beu var0) {
      float[] var1 = adjust(var0.b, var0.a, var0.d);
      var0.b = var1[0];
      var0.a = var1[1];
   }

   public static void adjustMovement(bew var0) {
      float[] var1 = adjust(var0.ba, var0.aZ, var0.av() || var0.bS());
      var0.ba = var1[0];
      var0.aZ = var1[1];
   }

   private static float[] adjust(float var0, float var1, boolean var2) {
      f var3 = instance;
      if (var3 != null && var2) {
         var3.compensateNext = false;
         return new float[]{var0, var1};
      }

      if (var3 != null) {
         boolean var4 = RotationManager.get().isOwner(var3);
         if (var4 && var3.sprintWanted) {
            bew var5 = ave.A().h;
            if (var5 != null && !var5.aw() && canStartSprint(var5)) {
               var5.d(true);
            }
         }

         var3.compensateNext = false;
      }

      return new float[]{var0, var1};
   }

   private void blatantTick(ave var1) {
      bew var2 = var1.h;
      if (this.blatant() && this.state == 0 && var2 != null && var1.f != null && var1.m == null) {
         boolean var3 = var1.t.ai.d() || this.tickCounter - this.lastClickTick <= 1;
         if (var3 && !var2.bS() && !InputLock.locked() && !Claims.blocked(this, Claims.Resource.LOOK)) {
            if (var1.s == null || var1.s.a != auh.a.b) {
               long var4 = System.currentTimeMillis();
               this.blatantRounds.values().removeIf(var1x -> this.tickCounter - var1x > 100);
               ArrayList var6 = new ArrayList();

               for (wn var8 : var1.f.j) {
                  if (var8 != var2 && this.blatantSkip(var1, var8) == null) {
                     var6.add(var8);
                  }
               }

               var6.sort((var1x, var2x) -> Double.compare(reachTo(var2, var1x), reachTo(var2, var2x)));
               if (this.preferredId >= 0 && this.tickCounter - this.preferredTick <= 10) {
                  for (int var14 = 0; var14 < var6.size(); var14++) {
                     if (((wn)var6.get(var14)).F() == this.preferredId) {
                        wn var16 = (wn)var6.get(var14);
                        var6.clear();
                        var6.add(var16);
                        break;
                     }
                  }
               }

               for (wn var17 : var6) {
                  Integer var9 = this.blatantRounds.get(var17.F());
                  boolean var10 = var9 == null || this.tickCounter - var9 >= 10;
                  int var11 = (int)Math.ceil(this.blatantDelay.getInt(0) / 50.0);
                  if (var10 || var11 <= 0 || this.tickCounter - var9 >= var11) {
                     boolean var12 = this.displaceLeft;
                     Float var13 = this.chooseYaw(var1, var17);
                     if (var13 != null && !this.fishing) {
                        if (var10) {
                           this.blatantRounds.put(var17.F(), this.tickCounter);
                        }

                        this.lastDisplaceAt = var4;
                        this.targetId = var17.F();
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

   private String blatantSkip(ave var1, wn var2) {
      if (!var2.I && var2.ax == 0 && !var2.v()) {
         if (reachTo(var1.h, var2) > 3.0) {
            return S.d("Km7tP2jLtnFs/EMGnAiC4qcP67OrqtYP", -883633122);
         } else {
            String var3 = this.displaceAllowed(var1, var2);
            if (var3 != null) {
               return var3;
            } else {
               boolean var4 = holdsKnockback(var1.h);
               if (var4 || var1.h.aw() || this.autoSprint.getBoolean() && canStartSprint(var1.h)) {
                  return !var4 && !this.autoSprint.getBoolean() && ServerSprint.spent()
                     ? S.d("+5kDhPSkXkAnNSAZyglCdc6cnmoMPhMouW5eBF4yjNGtdMEXMw7uuB3f/SRV0t1g934SK6v8y1+iwQ1YoVU=", -1530989013)
                     : null;
               } else {
                  return S.d("ypXj+NyjPeJ3AO3BiMtKn2sS5HyV0nw2Yt046QtbfTRTZuHxnmldXqRz9LvPaRcrujDna+GqxGRMSu2Tf+qUjQ==", 1480508614);
               }
            }
         }
      } else {
         return S.d("xPZCwpmINp4=", 2115162796);
      }
   }

   private String skipReason(ave var1, wn var2) {
      if (Claims.blocked(this, Claims.Resource.LOOK)) {
         return S.d("ofl86gTOkXsDWcX3z591dcKP2jo+Vcgfj0Y93kx3olTkg1HdSsyLbwMimur6Rxn+UNYJe4WX", 1933812013);
      }

      if (!var2.I && var2.ax == 0) {
         if (reachTo(var1.h, var2) > 3.0) {
            return S.d("r//j1+LAUrP4JvWGNTwWKYmmkcZcxRdgJIcoShpSkERekWXOJCI=", -135820669);
         } else {
            int var3 = this.hurtTimeLimit(var1);
            if (var2.au > var3) {
               return S.d("HyIUrJgZBGLYJsXm0QuxsgQpmNhkaxjhCmQf0tX5+R0=", 1480491317)
                  + var2.au
                  + S.d("4alPznLc", 666526808)
                  + var3
                  + S.d("Dcg1CLpdhJhyUz5OSt+vjCOso5fYwD6tepSokuq0yo7s4asfwsA=", 1346072560);
            } else if (var2.F() == this.waitTargetId) {
               return S.d("xoZdd9eVtLIuommBm9MIcFNBUvtVH0Am8ln4z6/1253NXZmtXpXn5qTuI7DWynBOJnBKd+B4Aprpp4Rrg2VvGw4MHIsiqID3", 822810812);
            } else if (System.currentTimeMillis() - this.lastDisplaceAt < this.delay.getInt(0)) {
               return S.d("e+ITxeMLm4r2ayEOB7M3/EWL", -1919042397);
            } else {
               boolean var4 = holdsKnockback(var1.h);
               if (var4 || var1.h.aw() || this.autoSprint.getBoolean() && canStartSprint(var1.h)) {
                  return !var4 && !this.autoSprint.getBoolean() && ServerSprint.spent()
                     ? S.d("lGbURP0jop2ZnO93xYr/0JOzEvRcEbUajnwVZMVrIpIANlrerralA6BQ7eepcYbYMz1I+I4OMmGrKbEReqM=", 314620180)
                     : null;
               } else {
                  return S.d("4YhIeX8t7m1/dtyuuETDuLOOA+DPcKItt/e7tyMfFBH3oQju5kvtp93gYtNN1c5g+PeAwCB2ArngHWq//P6b9Q==", 2046084820);
               }
            }
         }
      } else {
         return S.d("xyAW/vV8z/+DswISfHqzffQkjL/EwQ==", 676603633);
      }
   }

   private void noteSkip(wn var1, String var2) {
      if (this.debug.getBoolean()) {
         long var3 = System.currentTimeMillis();
         if (!var2.equals(this.lastSkip) || var3 - this.lastSkipAt >= 500L) {
            this.lastSkip = var2;
            this.lastSkipAt = var3;
            Conditions.message(this.skipModule, S.d("fzKPFyK0lIfGe2A/3+nhisybbv5fu92n6+OBcg==", -944468783) + var1.e_() + S.d("TbrGfJ+7", -472782135) + var2);
         }
      }
   }

   private static boolean canStartSprint(bew var0) {
      return (var0.cl().a() > 6 || var0.bA.c) && !var0.bS() && !var0.a(pe.q) && !var0.av() && !var0.D;
   }

   private static boolean holdsKnockback(bew var0) {
      return ack.a(var0) > 0;
   }

   private static boolean movementKeyDown(ave var0) {
      return var0.t.Y.d() || var0.t.aa.d() || var0.t.Z.d() || var0.t.ab.d();
   }

   private wn crosshairPlayer(ave var1) {
      auh var2 = var1.s;
      if (var2 != null && var2.a == auh.a.c && var2.d instanceof wn) {
         wn var3 = (wn)var2.d;
         return !var3.I && var3.ax == 0 && !(reachTo(var1.h, var3) > 3.0) ? var3 : null;
      } else {
         return null;
      }
   }

   private Float pushYaw(ave var1, wn var2) {
      String var3 = this.direction.getString();
      if (!S.d("iVdMGdMAuiU=", -1321653762).equals(var3) && !S.d("vS9VuWb0ew0gvQ==", 1896283065).equals(var3)) {
         long var13 = System.currentTimeMillis();
         f.Combo var6 = this.combos.get(var2.F());
         if (var6 != null && var13 - var6.at <= 1000L) {
            double var14 = var2.s - var1.h.s;
            double var9 = var2.u - var1.h.u;
            double var11 = Math.toRadians(var6.yaw);
            this.displaceLeft = var14 * Math.cos(var11) + var9 * Math.sin(var11) < 0.0;
            return var6.yaw;
         }

         Float var7 = this.dynamicYaw(var1, var2);
         if (var7 != null) {
            if (this.combos.size() > 32) {
               Iterator var8 = this.combos.values().iterator();

               while (var8.hasNext()) {
                  if (var13 - ((f.Combo)var8.next()).at > 1000L) {
                     var8.remove();
                  }
               }
            }

            this.combos.put(var2.F(), new f.Combo(var7, var13));
         }

         return var7;
      } else {
         this.displaceLeft = S.d("twzlHYXt130=", 691857857).equals(var3);
         float var4 = var1.h.y;
         float var5 = this.yawOffset.getInt(90);
         return this.displaceLeft ? var4 - var5 : var4 + var5;
      }
   }

   private Float dynamicYaw(ave var1, wn var2) {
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

      double var20 = var2.s - var1.h.s;
      double var13 = var2.u - var1.h.u;
      double var15 = var2.s + var5 - var1.h.s;
      double var17 = var2.u + var7 - var1.h.u;
      this.displaceLeft = var20 * var17 - var13 * var15 < 0.0;
      return (float)(Math.toDegrees(Math.atan2(var7, var5)) - 90.0);
   }

   private double scorePath(ave var1, wn var2, double var3, double var5) {
      double var7 = -var5;
      double var9 = var3;
      double var11 = 0.0;
      double var13 = 0.0;
      int var15 = 0;
      aug var16 = var2.aR().d(0.03, 0.0, 0.03);

      for (int var17 = 1; var17 <= 24; var17++) {
         double var18 = var17 * 0.5;
         if (!pathClear(var1, var2, var16, var3, var5, var13, var18)) {
            break;
         }

         var13 = var18;
         boolean var20 = false;

         for (int var21 = -1; var21 <= 1; var21++) {
            double var22 = var2.s + var3 * var18 + var7 * var21 * 0.45;
            double var24 = var2.u + var5 * var18 + var9 * var21 * 0.45;
            if (isVoidColumn(var1, var22, var2.t, var24)) {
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

   private static boolean pathClear(ave var0, wn var1, aug var2, double var3, double var5, double var7, double var9) {
      for (double var11 = var7 + 0.25; var11 <= var9 + 1.0E-4; var11 += 0.25) {
         if (!var0.f.a(var1, var2.c(var3 * var11, 0.0, var5 * var11)).isEmpty()) {
            return false;
         }
      }

      return true;
   }

   private static boolean isVoidColumn(ave var0, double var1, double var3, double var5) {
      int var7 = ns.c(var1);
      int var8 = ns.c(var5);
      int var9 = ns.c(var3) - 1;
      int var10 = Math.max(0, var9 - 10);

      for (int var11 = var9; var11 >= var10; var11--) {
         if (!var0.f.d(new cj(var7, var11, var8))) {
            return false;
         }
      }

      return true;
   }

   private Float voidYawNear(ave var1, wn var2, int var3) {
      int var4 = ns.c(var2.s);
      int var5 = ns.c(var2.u);
      double var6 = Double.MAX_VALUE;
      int var8 = 0;
      int var9 = 0;

      for (int var10 = -var3; var10 <= var3; var10++) {
         for (int var11 = -var3; var11 <= var3; var11++) {
            double var12 = var10 * var10 + var11 * var11;
            if (!(var12 < 1.0) && !(var12 > (double)var3 * var3) && var12 < var6 && isVoidColumn(var1, var4 + var10 + 0.5, var2.t, var5 + var11 + 0.5)) {
               var6 = var12;
               var8 = var10;
               var9 = var11;
            }
         }
      }

      return var6 == Double.MAX_VALUE ? null : (float)(Math.toDegrees(Math.atan2(var9, var8)) - 90.0);
   }

   private double kbTravel(ave var1) {
      int var2 = 1;
      if (var1.h != null) {
         var2 += ack.a(var1.h);
      }

      return 2.0 + var2 * 2.5;
   }

   private double landingOpenness(ave var1, wn var2, double var3, double var5, double var7) {
      int var9 = ns.c(var2.s + var3 * var7);
      int var10 = ns.c(var2.u + var5 * var7);
      int var11 = ns.c(var2.t);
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

   private static boolean landColumn(ave var0, int var1, int var2, int var3) {
      for (int var4 = var2 + 1; var4 >= var2 - 3; var4--) {
         cj var5 = new cj(var1, var4, var3);
         if (!var0.f.d(var5) && var0.f.p(var5).c().t().c()) {
            return true;
         }
      }

      return false;
   }

   private void updateArrow(ave var1) {
      if (this.active() && this.showDirection.getBoolean() && var1.h != null && var1.f != null) {
         wn var2 = this.crosshairPlayer(var1);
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
      ave var2 = ave.A();
      wn var3 = this.arrowTarget;
      Float var4 = this.arrowYaw;
      if (var3 != null && var4 != null && !var3.I && this.showDirection.getBoolean() && this.active()) {
         long var5 = System.currentTimeMillis() - this.arrowSeenAt;
         float var7 = var5 <= 60L ? 1.0F : 1.0F - (float)(var5 - 60L) / 250.0F;
         if (var7 <= 0.0F) {
            this.arrowTarget = null;
         } else {
            float var8 = var1.partialTicks;
            double var9 = var3.P + (var3.s - var3.P) * var8 - var2.af().h;
            double var11 = var3.Q + (var3.t - var3.Q) * var8 + var3.K * 0.5 - var2.af().i;
            double var13 = var3.R + (var3.u - var3.R) * var8 - var2.af().j;
            double var15 = Math.toRadians(var4.floatValue());
            double var17 = -Math.sin(var15);
            double var19 = Math.cos(var15);
            double var21 = var3.J * 0.5 + 0.24;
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
