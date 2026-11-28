package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Bots;
import com.snowy.util.Teams;
import com.snowy.util.Weapons;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.lwjgl.input.Mouse;

public final class Recovered_20 {
   public static final String CAT = S.d("fcmFZSuwRqY4WPwnIOjM2E55", -592635893);
   public static final String REGULAR = S.d("50D7Ueg8ZONL5zoVV/I=", -1429187565);
   public static final String SILENT = S.d("XaOvbWHyNDTRfmTY", -806449797);
   public static final String LOCK_ON = S.d("gm/orvI0a0L8L4P9", -2128323029);
   public static final String DELAY = S.d("4+mti95EcLmLqA==", 2100058556);
   public static final String HURT_TIME = S.d("t38aUxUlYCZFf3v1GMYGXBef", -1265028133);
   public static final String DISTANCE = S.d("/gHbSOgwEyieMEo5pj2wlQ==", 952722608);
   public static final String HEALTH = S.d("dSIcRi4lz8Chvqpv", -2049484606);
   public static final String ANGLE = S.d("xJHsK9ZS", -791267722);
   public static final String WALL_ON = S.d("Xspa/w==", -2126780573);
   public static final String WALL_OFF = S.d("LqaHqiO6", 2021925343);
   public static final String WALL_VISIBLE = S.d("Qgi95/cLZOElDfTzKf3cvcH9fspONwz6fvs6PQ==", -1234418195);
   private static final double MELEE_REACH = 3.0;
   private static Recovered_20 instance;
   private final Property enabled;
   private final Property mode;
   private final Property prediction;
   private final Property range;
   private final Property fov;
   private final Property speed;
   private final Property randomization;
   private final Property sort;
   private final Property switchMode;
   private final Property switchDelay;
   private final Property multipointH;
   private final Property multipointV;
   private final Property holdingWeapon;
   private final Property requireLeftClick;
   private final Property ignoreTeammates;
   private final Property behindWall;
   private final Property lockOnVertical;
   private final Property requireMouseMoved;
   private final Property disableOnBlockBreak;
   private final Property silverfish;
   private final Property ironGolem;
   private final Random rng = new Random();
   private final Recovered_20.Smooth pitchDamping = new Recovered_20.Smooth(40.0F, 120.0F, 5.0);
   private final Recovered_20.Smooth pitchNoise = new Recovered_20.Smooth(-1.0F, 1.0F, 1.0);
   private final Recovered_20.Smooth yawFactor = new Recovered_20.Smooth(0.9F, 1.1F, 1.0);
   private final Recovered_20.Smooth pitchFactor = new Recovered_20.Smooth(0.9F, 1.1F, 1.0);
   private final Recovered_20.Smooth globalFactor = new Recovered_20.Smooth(0.95F, 1.05F, 60.0);
   private final Recovered_20.Smooth noiseX = new Recovered_20.Smooth(-1.0F, 1.0F, 1.2);
   private final Recovered_20.Smooth noiseY = new Recovered_20.Smooth(-1.0F, 1.0F, 1.4);
   private final Recovered_20.Smooth noiseZ = new Recovered_20.Smooth(-1.0F, 1.0F, 1.1);
   private int graceTicks;
   private float viewYawAfter;
   private float viewPitchAfter;
   private boolean viewKnown;
   private int turnedTick = Integer.MIN_VALUE;
   private pr target;
   private long lockedAt;
   private int tickCount;
   private int updatedTick = -1;
   private float ownYaw;
   private float ownPitch;
   private int ownTick = -100;
   private static final float MAX_TICK_TURN = 170.0F;
   private static final int DEFAULT_SPEED = 5;
   private static boolean silentApplied;
   private static float savedYaw;
   private static float savedPitch;
   private static float savedPrevYaw;
   private static float savedPrevPitch;
   private int aimPointTick = -1;
   private pr aimPointTarget;
   private aui aimPointCached;

   public Recovered_20(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("xp/ziRAEXaDG4GFstNCktxqz", 833488205),
         S.d("VPAt8oG3wecKifXMgBg=", -936524442),
         false,
         S.d("asyNgnfL616MJuUGc+PAMttVttYNsRVzBjA9NSMBMKzLU5L8yEHcksivMNrjbaJtSBo+wT1AvlAtSs7P3CCl9wkf66pS1E2H", 290799965)
      );
      this.mode = var1.get(
         S.d("tZn5O0bOS3CzKSNKXcXMmnNB", 1982709762),
         S.d("aFqBWGCiB/M=", -1062678235),
         S.d("6zkCJ37Z2AIyRnoW7Xk=", 1048477803),
         S.d(
            "9rIeFZwWiySNBXshxE9Hp3oaJk3KX5hrbK61a7ge5irlHDMNATadVF/qzktLQVwxedMZcuLF22LD+yRYlqaJ9YRnHNoDekaGAKjjuhE7uuYtT8ULRux/doqUbZHr1vSS+88SiSfebzEHRUbk1Ydhldp6A/lSVHx2wusXXY6IwpEfuvS0g3ywBNuZyl22ZF5gEF7YHaZQC69X+RPcVGY/7pEzAgVj5mq25HOolF0DNiemtaSbliUnhJg6K8n/luPMt3LfFxaDds0fN4iRnodXMSHgC5Pqqs9j9wsJi1c9yVQyErZPW+No/BAUThNZHF1Cgiwf6PNk9sfdGfx9UWNtYCdv8F01MRlxQfU=",
            -2111348896
         ),
         new String[]{S.d("21kAjQBl4jObU4ftjsw=", 575384797), S.d("7RwdqWpnXpUQAoP/", -1215029350), S.d("ZFqNCdoZ8yHB5/DQ", 1592257710)}
      );
      if (S.d("q5x3mN0ZSkyU5G3N", 1629503162).equals(this.mode.getString())) {
         this.mode.set(S.d("dPjfM33jpbGI1l2LKmo=", 1340864618));
      }

      this.prediction = var1.get(
         S.d("G7iSAHhkHpK6K8utTHPDuAgL", -802487406),
         S.d("IyLWKzbtkk0qxu5g6lbz6Gr1F2w=", -1346299254),
         50,
         S.d(
            "b5qwQDHrRJsjpesiMDkkwibJUeYxm7qt13YEVdPgo+H+pkRw/BX4IbFUVqJZFAsNa/gEKzRnZ8WLj6KoY/1/HUWaingfaYSa0b6TeLyPufG1glpECQwidduCOE2tz8KjC0uWvz1S7DsTXg==",
            51454907
         ),
         0,
         100
      );
      this.range = var1.get(
         S.d("5sVCwajOY+zGOh3t8VxmRFZj", 109270497),
         S.d("5QrTUdQ2ZgueaA==", 1017319707),
         4.0,
         S.d("R+mzd1PBB3OEmb1ay/nAvshp35FIS8I6wiU6gdk+qTMun3Uoik8h6+79GCwwpeBWP2aHMfXYs94NWw==", 1278165498),
         3.0,
         6.0
      );
      this.fov = var1.get(
         S.d("GPc8Tz7GdnrpgwwnFGuVxgCj", -1406280013),
         S.d("yOyBMkys", 165223153),
         90,
         S.d("qbV6PG5VfXbtlkQc4Cudy9cwLQjNTiSMvbvUocACLGxXyS5VKjhbGUZGEihL8wQ6eceqVuAls4yXh1wd8w1HgamgYuHVTckYxY97cNqxHOBbQB9h8xtGBQ==", 1307402161),
         0,
         360
      );
      this.speed = var1.get(
         S.d("2/mzyj8ZnyxVXb7B95B2/E5Z", 613208467),
         S.d("s03zGiArKpkERg==", -196255271),
         5,
         S.d(
            "EUdh55haxGMCKDvLMdux5gwA5eLdGBO1x1iL23JBTll/DldTZxwVE431LPpvtmRai60Migv7hN/uTocNMCewlfd6A09hlz2DNZZHdfEhE+uG22+F1yhONYQSANMvjYPX0WhPlhd2L61uu/afoTEA8cGqsZcWWAbJ",
            1986128336
         ),
         1,
         30
      );
      this.lockOnVertical = var1.get(
         S.d("3FUSKHrWHv8ngg9glukUwen4", -1651577664),
         S.d("h1FFHGm15Z8bwcDV/dQMYA1x1/bYqJFWuex+VhzhY9E=", -2118256459),
         false,
         S.d("o6BEVUQHf5gdKOrDcm5MV9A789X6QLNcpGVlMTDznYR91piulgIfGQclPUN9iPtur4futlp+wcPwq4Yw", 637751663)
      );
      this.requireMouseMoved = var1.get(
         S.d("ojDwKNkX6Dt3+Fof5MaVzYO2", 1339189394),
         S.d("IxNeFKZwTRBvf/cl51rzBdXH7W/IMvVXrTteRJXnjYKZmGL7MqA=", 1816011367),
         false,
         S.d(
            "B+QcxZPeBlVRPGoTyqq16m3Kmfmv81iCWXlp76Unn/iVVfftgrLZhDVoI22BJBsB77Cimd8pfT7xednGpSQwSONVhuHNpSSbUVgEdrxNatxfLC5Y3JpiredSs26NANANeaxL/gXnhar0rFyKB5wOO1vWhkx80qvRLvk=",
            168239357
         )
      );
      this.disableOnBlockBreak = var1.get(
         S.d("ijrtyy3iQGFR/ftBS7hFht3f", -1912606174),
         S.d("SblE8vvSfBhRu7uI888o93LrruREA1Wi6DYC/5qz1axVyaMNsj4jIoDRrl4=", -111830594),
         true,
         S.d("4F5q1Mfovx2hQOAA35p8e8NlVCGfjtEXY3cRm140LbuzpASBEY7F/6g1c+c8WgvvlFmFBzRUy46/TnBl6zs=", -1525971330)
      );
      if (this.speed.getInt(5) > 30) {
         this.speed.set(5);
      }

      this.randomization = var1.get(
         S.d("Lftc5yP4+AcbvLvvQHIPqiz7", 1984760573),
         S.d("ZJazSIMExoClyyaxpdk/0KlMzYjOdjN/UnE=", -820635210),
         50,
         S.d("5BI+jNKeI+c/RVS4NoyNm2a5kbPJ2ylfcWVQ4h13C7mlYdOB9s6rrv/7NEiRG9s0HCF/l/8SDXlujKuTbbcAach5DRQDUkKcx4qOpo47VWg=", 1635232286),
         0,
         100
      );
      this.sort = var1.get(
         S.d("cnmnHmGMpB6SEQFpr2N1mB8J", 481809882),
         S.d("COXq7fMtIJI=", 15565359),
         S.d("80KTCtsmqSAvxiTH4BYgNw==", 1125975522),
         S.d(
            "ktk9ToyjTGUYnHoShBiRIdg9z5uYHarwROpaRu/DnBWP6x6JVXt6frXO0usKrXSQV1NTAloTVHciCb1e3V2ClJjE0NVhTBqdJNBBxkLTqoXHuPJ408GSkvLRmWU0mYrnY/LuFZ1Gx1DKD1S/z0bJdKkk7ZSTaYaPBWmXVrv7CP6hlluAv9KWGp/90Dem3fsuM1ZtLHxrHIoVau3dsYfUguvUBuEhqdEukhXrWPZqjnqFxkfnWHlB3egjjLIWrZtUNq126xQWmxuGMN+bhyaI9tPtO19/HlqVJAs5iAk18ZiqkynRjH3e8f3dMhBlDCLrcdNzmYXngdljBjsOLDOnibO9g6vmkxsJyA9yHdV1nt2ywtmYura0qSHKjblkkmXMGMifN8weVNREYaNZ9FIEHHqrR/ICkg==",
            -74496041
         ),
         new String[]{
            S.d("KLiz5aa4hW/gNN+p7DGNSQ==", 104468431),
            S.d("1mIswdW7g5kcDzJm", -2032477146),
            S.d("XFMI05Uq", 601767288),
            S.d("53DNCEtWzS3DOaCjcAhGSLsi", -1434659144)
         }
      );
      this.switchMode = var1.get(
         S.d("x2ufNn2n4j7zIn0B/Mrt4Tcv", -996395531),
         S.d("skLlaKTP6AyYVfaX", -141314299),
         S.d("3LL4Amv79gVLeA==", -140648503),
         S.d(
            "AqZ4PVtKtJbTCgIgQ/6OF+1CcLLKSZtar1/+sO//Hd5E1JobNOvtT3CHIN9dprzdwgoEsN2cczLltInCS1/LE9Rp2I5wKl2i2vGDXbXGf4L+6dtQC2lMsOhpLE2sATVWMeOBbhxuchZ9SEwK6APT5c7HtRErOYtj2sL6qmnqTaBZaNBq5Iu4fpIvoC9ucUIY2yHWXtFB4KW9fVE0ShU7/PoG8iunvyz1ajds85/GEdxCSssm/oM/H3GnBNgnCnDwn4JZESSi",
            1446516182
         ),
         new String[]{S.d("xvluefKZJRDa/g==", -679623633), S.d("rsE20yVOhN7RDnqcWkFwiOEF", 1546890037)}
      );
      this.switchDelay = var1.get(
         S.d("53PSXxfFaO3/gqS5pjR7BKl4", 2093876806),
         S.d("5RQqIy11fWZd1Xt5Q3NMy5NZ68Bbzf3M", -1407579560),
         300,
         S.d("KWrFYt92LmxBqzBZrRpQj62zmGPP8M18/vsAHsfPiX0UpKeuM+Hpd67oD8kLh4Kvb1B1LcQ0S4MIqiuMrdY=", 1995908329),
         0,
         2000
      );
      this.multipointH = var1.get(
         S.d("lOydWc/BsHzr5plCOKhjyppu", -1200561070),
         S.d("thk6Ii/UEtumyrcTTYORXYjUJQw=", -429646742),
         60,
         S.d(
            "WDsAuAzVN0MfpMiJRniK5lQM0RdvpThQXckMecXRrBBPXCDQ2FqKOrFu83gscZL9hwaUFmCrBWZ+N4Q5pSRvnFf+D5GNB8QxH7tKzpcClgAdVusIGL0lnVxTFJdMrf6fSDaVZpWIselv08b2EDZ/XGIw86Fmzw==",
            978994062
         ),
         0,
         100
      );
      this.multipointV = var1.get(
         S.d("69G21lWuq0M0G9xMxkxmaVpb", -309746272),
         S.d("mCiD566TZb+uYbD47fZ3Z5v9wz2XsgfH/xCu7ThMNPLC/w==", -853158555),
         70,
         S.d("Fr5EM+Wt7AJCC0UaScce5AK1vjt0Cqv5A7C7GpvX5uJNOsGXXUyTatlTOR7kFfhXSV9K7xhFQBP8d3UuOpoy8EKDJXjU5o186Zapcf9k7Tc=", -1605283369),
         0,
         100
      );
      this.holdingWeapon = var1.get(
         S.d("7sXz9V2DhVV01BQtGT/+c6bL", -1089221560),
         S.d("c8JpiRmzi6Vq3DPo8hU0J3odu6ztKcb9NTGXsA==", -8671321),
         true,
         S.d("izQFkMQlkwaPnwGIwClUc1CeqQw2M27W2aQH+UUEHjXXgI2cTY7z4MF1dmRqtaNWiaUvc0S1C23Gee6OPtUDJd/AMsht5iNtJ6s+wySAp0UsBuMRgZUGilkjBxs=", 1111850072)
      );
      this.requireLeftClick = var1.get(
         S.d("dmWff8Ur4pZhXvdoDR+GzanN", 1745717951),
         S.d("58uVW4S18oIPni5QIvOCmzQYaJ+06SqN", -1013490331),
         true,
         S.d("g6lywb3MQJOg8lrqL7++IftAm51+glo4gAlWhGj3wSNhIm6EqP2GfezCCoTpxD6FiUg9EU7N6cobIyKZLHE=", -558282457)
      );
      this.ignoreTeammates = var1.get(
         S.d("FWB/ns0FUwwWnYJbzGlZJ08F", -1727272794),
         S.d("HfN98sfI3f0JLQ/radKOj/6SLVilUD7taUc14Wnqsbo=", 1245082245),
         true,
         S.d("gq0gND0AbTYVc/mr3Olhc9gd0FkLDnnkofE5v8sDDC9eSJThKI6Ldzsh", -350902870)
      );
      this.behindWall = var1.get(
         S.d("inzT9TYxbvYeUY+EzcNznKep", -1253236122),
         S.d("Rjvy53hsQnhRB2WQ6Ckdc6BFHzSx4Q==", 371456337),
         S.d("MdFvAaPMSUmepzKIMrRhUz3DO60V/UM57dlSzA==", -231041885),
         S.d(
            "mjTEepRBtUXWBbIDhXrVXAkAZNDLuZ707S10J+qx5nfpz0HMhQNPYij/jfXDJF1waXjIZpJkv4dkTRXH56yI30EYJAIp0Q1SjIDXqHsK9Iso+CeVQ38TNNhGYgyqFrWmXK+i2VLkJFAypV1CjJ4d+STDTa4ezrVA912AVCtGTiUa7OFTH1Z7oMyq1/I1XASyu9/PxHjQ0/IGFZXgWxMdLjyoSptlBmF+kiv1yW8Uixg=",
            1090894548
         ),
         new String[]{S.d("7Aqvbg==", -1492733108), S.d("qhZWcpY9", 1637254681), S.d("3WqJepi5vjoHPmZr3esGSUWsOeNcDanEbeNqUg==", -1239244851)}
      );
      this.silverfish = var1.get(
         S.d("IRRgMbbKtnPcYwOhFLCftXxo", 760809455),
         S.d("Hrmvog3RXsKbWesEe2Vx8GvuLmY=", 19279139),
         false,
         S.d(
            "BXkVH4KSgFydE96JmPSefuRnMHFXm9WQ5Pf05EU9AXWLBwKhZkY8WjcFBGnvRSBRdjYtrgpQry5rouScB6QSJ5cimbaMPVH7cDJYQN7nyCmYcIoRhJodr9RtxC0QN0iPccW1YLUjpGrwMJr6ZeJnAWsnZBDz6Iwzu8utg+XJhkCWe4pnbI98jvB7Okf8OCkENvtRjA==",
            652634090
         )
      );
      this.ironGolem = var1.get(
         S.d("Y9kZzh/uw1AOOdqWSj4hoJ2t", 1426667351),
         S.d("THInsLe1UgN/Lrz5fzCF12XKnbu3dw==", -204518168),
         false,
         S.d(
            "ADofhpWnF2i/CodQxvlopbV0Zvnm1EGrJWgOgpu23Xz3D27qQ9WXddeNXCgTp4/GPvxeFX1u/lnJGpSqXWIP2qawsKSmj+V5R/lNyHbTauzirDY8A39DgAm6hi7hr361IogWvTdv1VyAd7G/WAcnd60Hkxvts5o9bP/ewVG/qS+7Wo6w7C6et/Lqm/CA4VD0uoLuZuyyqeLaaZ3zdxjiWjF0psyQsw==",
            -584104802
         )
      );
      ConfigCategory var2 = var1.getCategory(S.d("9/fXfu2A0H1U4Ca7zFXuj+Fx", 2113934485));
      var2.remove(S.d("5pbZcmYznzCz62X6SZPBmsaUn9X1ZurQ5NAcJm9bGlWqN4TS", -1930168621));
      var2.remove(S.d("ohqyyZUJY6/CV/83jSFTwFw72dBMgJzfEAuRGXW9JJQ=", 231900001));
      var2.remove(S.d("jW172lXxfCABLYn1CtU=", -1097852900));
   }

   public static boolean hasTarget() {
      return instance != null && instance.enabled.getBoolean() && instance.target != null;
   }

   public static wn target() {
      return hasTarget() && instance.target instanceof wn ? (wn)instance.target : null;
   }

   public static pr targetEntity() {
      return hasTarget() ? instance.target : null;
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property predictionProp() {
      return this.prediction;
   }

   public Property rangeProp() {
      return this.range;
   }

   public Property fovProp() {
      return this.fov;
   }

   public Property speedProp() {
      return this.speed;
   }

   public Property randomizationProp() {
      return this.randomization;
   }

   public Property sortProp() {
      return this.sort;
   }

   public Property switchModeProp() {
      return this.switchMode;
   }

   public Property switchDelayProp() {
      return this.switchDelay;
   }

   public Property multipointHProp() {
      return this.multipointH;
   }

   public Property multipointVProp() {
      return this.multipointV;
   }

   public Property holdingWeaponProp() {
      return this.holdingWeapon;
   }

   public Property requireLeftClickProp() {
      return this.requireLeftClick;
   }

   public Property ignoreTeammatesProp() {
      return this.ignoreTeammates;
   }

   public Property behindWallProp() {
      return this.behindWall;
   }

   public Property silverfishProp() {
      return this.silverfish;
   }

   public Property ironGolemProp() {
      return this.ironGolem;
   }

   public Property lockOnVerticalProp() {
      return this.lockOnVertical;
   }

   public Property requireMouseMovedProp() {
      return this.requireMouseMoved;
   }

   public Property disableOnBlockBreakProp() {
      return this.disableOnBlockBreak;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         this.tickCount++;
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.h) {
         this.update(var2);
      }
   }

   private void update(ave var1) {
      if (this.updatedTick != this.tickCount) {
         this.updatedTick = this.tickCount;
         if (this.enabled.getBoolean() && var1.f != null && var1.h != null && var1.m == null) {
            bew var2 = var1.h;
            double var3 = this.range.getDouble(4.0);
            boolean var5 = Mouse.isButtonDown(0);
            if (this.requireLeftClick.getBoolean()) {
               if (!var5) {
                  this.graceTicks = 1 + this.rng.nextInt(2);
                  this.clear();
                  return;
               }

               String var6 = this.mode.getString();
               if (this.graceTicks > 0 && S.d("dB3rw1XKMyBG9l532dc=", 1020969411).equals(var6)) {
                  this.graceTicks--;
                  this.clear();
                  return;
               }
            }

            if (this.disableOnBlockBreak.getBoolean() && var5 && var1.s != null && var1.s.a == auh.a.b) {
               this.clear();
            } else if (this.holdingWeapon.getBoolean() && !holdingWeapon(var2)) {
               this.clear();
            } else {
               this.target = this.selectTarget(var1, var2, var3);
               if (this.target != null && S.d("rqMihgXvikOrRwhP", 1925614590).equals(this.mode.getString())) {
                  RotationManager var20 = RotationManager.get();
                  if (var20.sentBy(this)) {
                     this.ownYaw = var20.getSentYaw();
                     this.ownPitch = var20.getSentPitch();
                     this.ownTick = this.tickCount;
                  }

                  boolean var7 = this.tickCount - this.ownTick <= 2 && f.sentLastTick();
                  float var8 = var7 ? this.ownYaw : var20.getSentYaw();
                  float var9 = var7 ? this.ownPitch : var20.getSentPitch();
                  aui var10 = var2.e(1.0F);
                  aui var11 = this.bestAimPoint(var1, var2, this.target);
                  float[] var12 = anglesTo(var10, var11);
                  var12[1] = holdPitch(var10, this.target, var11, var9, var12[1]);
                  float[] var13 = this.manualDelta(var2);
                  float var14 = var2.y + ns.g(var12[0] - var2.y);
                  float var15 = var8 + ns.a(var14 - var8, -170.0F, 170.0F);
                  float[] var16 = this.stepRotation(var8, var9, var15, var12[1], var13[0], var13[1]);
                  float var17 = var1.t.a;
                  float var18 = quantize(var16[0], var8, var17, true);
                  float var19 = clampPitch(quantize(var16[1], var9, var17, false));
                  var20.aim(this, 50, var18, var19, true);
                  this.noteView(var2);
               }
            }
         } else {
            this.clear();
         }
      }
   }

   public static void onPreMovement(ave var0) {
      Recovered_20 var1 = instance;
      if (var1 != null
         && var1.enabled.getBoolean()
         && var1.target != null
         && var0.h != null
         && var0.f != null
         && var0.m == null
         && !S.d("ojnHhevxJNcP4+bx", -1670660924).equals(var1.mode.getString())) {
         bew var2 = var0.h;
         if (var2.W != var1.turnedTick) {
            var1.turnedTick = var2.W;
            aui var3 = var2.e(1.0F);
            aui var4 = var1.bestAimPoint(var0, var2, var1.target);
            float[] var5 = anglesTo(var3, var4);
            var5[1] = holdPitch(var3, var1.target, var4, var2.z, var5[1]);
            float[] var6 = var1.manualDelta(var2);
            float[] var7 = var1.stepRotation(var2.y, var2.z, var5[0], var5[1], var6[0], var6[1]);
            float var8 = var0.t.a;
            var2.y = quantize(var7[0], var2.y, var8, true);
            var2.z = clampPitch(quantize(var7[1], var2.z, var8, false));
            var1.noteView(var2);
         }
      }
   }

   private static float holdPitch(aui var0, pr var1, aui var2, float var3, float var4) {
      double var5 = var2.a - var0.a;
      double var7 = var2.c - var0.c;
      double var9 = Math.sqrt(var5 * var5 + var7 * var7);
      if (var9 < 0.5) {
         return var4;
      }

      aug var11 = var1.aR();
      float var12 = (float)(-Math.toDegrees(Math.atan2(var11.e - 0.15 - var0.b, var9)));
      float var13 = (float)(-Math.toDegrees(Math.atan2(var11.b + 0.15 - var0.b, var9)));
      return var3 >= var12 && var3 <= var13 ? var3 : var4;
   }

   private float[] manualDelta(bew var1) {
      return !this.viewKnown ? new float[]{0.0F, 0.0F} : new float[]{ns.g(var1.y - this.viewYawAfter), var1.z - this.viewPitchAfter};
   }

   private void noteView(bew var1) {
      this.viewYawAfter = var1.y;
      this.viewPitchAfter = var1.z;
      this.viewKnown = true;
   }

   private void clear() {
      this.target = null;
      this.viewKnown = false;
   }

   private static boolean holdingWeapon(bew var0) {
      zx var1 = var0.bA();
      return Weapons.isWeapon(var1);
   }

   public static boolean isSteering() {
      return silentApplied;
   }

   public static void beforeMouseOver(ave var0) {
      if (!silentApplied) {
         Recovered_20 var1 = instance;
         if (var1 != null && var0.h != null && var0.f != null) {
            if (var1.target == null && Mouse.isButtonDown(0)) {
               var1.updatedTick = -1;
            }

            var1.update(var0);
            if (var1.target != null && var1.enabled.getBoolean() && S.d("1hu74el4+ShKxWew", 702133805).equals(var1.mode.getString())) {
               bew var2 = var0.h;
               if (!(var2.g(var1.target) > var1.range.getDouble(4.0) + 0.5)) {
                  RotationManager var3 = RotationManager.get();
                  boolean var4 = var3.isOwner(var1);
                  float var5 = var4 ? var3.getYaw() : var3.getSentYaw();
                  float var6 = clampPitch(var4 ? var3.getPitch() : var3.getSentPitch());
                  savedYaw = var2.y;
                  savedPitch = var2.z;
                  savedPrevYaw = var2.A;
                  savedPrevPitch = var2.B;
                  var2.y = var5;
                  var2.A = var5;
                  var2.z = var6;
                  var2.B = var6;
                  silentApplied = true;
               }
            }
         }
      }
   }

   public static void afterMouseOver(ave var0) {
      if (silentApplied && var0.h != null) {
         var0.h.y = savedYaw;
         var0.h.z = savedPitch;
         var0.h.A = savedPrevYaw;
         var0.h.B = savedPrevPitch;
         silentApplied = false;
      }
   }

   public static boolean handleSilentClick(ave var0) {
      return false;
   }

   private float[] stepRotation(float var1, float var2, float var3, float var4, float var5, float var6) {
      String var7 = this.mode.getString();
      boolean var8 = S.d("wdEec2uAQtteTOIu", -1659616475).equals(var7);
      float var9 = this.randomization.getInt(50) / 100.0F;
      float var10 = ns.g(var3 - var1);
      float var11 = var4 - var2;
      if (!var8) {
         var11 *= Math.max(0.0F, 1.0F - Math.abs(var10) / vary(this.pitchDamping.sample(), 80.0F, var9));
      }

      if (var8) {
         if (!this.lockOnVertical.getBoolean()) {
            var11 = 0.0F;
         }
      } else {
         float var12 = this.speed.getInt(5);
         if (S.d("k1X74N3oL3ULYkiI", -281867557).equals(var7)) {
            var12 = Math.max(5.0F, var12);
         }

         float var13 = vary(this.globalFactor.sample(), 1.0F, var9);
         float var14 = vary(this.yawFactor.sample(), 1.0F, var9) * (var12 / 2.0F) * (var12 / 2.0F) * var13;
         float var15 = vary(this.pitchFactor.sample(), 1.0F, var9) * (var12 / 2.0F) * (var12 / 2.0F) * var13;
         float var16 = 0.05F;
         var10 *= 1.0F - (float)Math.exp(-var14 * var16);
         var11 *= 1.0F - (float)Math.exp(-var15 * var16);
         var11 += this.pitchNoise.sample() * 0.1F * Math.abs(var10) * var9;
      }

      if (this.requireMouseMoved.getBoolean()) {
         if (var10 != 0.0F && Math.abs(var5) < Math.abs(var10)) {
            var10 *= Math.abs(var5) / Math.abs(var10);
         }

         if (var11 != 0.0F && Math.abs(var6) < Math.abs(var11)) {
            var11 *= Math.abs(var6) / Math.abs(var11);
         }
      }

      return new float[]{var1 + var10, var2 + var11};
   }

   private static float vary(float var0, float var1, float var2) {
      return var1 + (var0 - var1) * var2;
   }

   private static float quantize(float var0, float var1, float var2, boolean var3) {
      float var4 = var3 ? var1 + ns.g(var0 - var1) : var0;
      float var5 = var2 * 0.6F + 0.2F;
      double var6 = var5 * var5 * var5 * 1.2;
      return var6 <= 0.0 ? var4 : var1 + (float)(Math.round((var4 - var1) / var6) * var6);
   }

   private static float clampPitch(float var0) {
      return ns.a(var0, -90.0F, 90.0F);
   }

   private pr selectTarget(ave var1, bew var2, double var3) {
      ArrayList var5 = new ArrayList();
      Object var6 = null;
      double var7 = Double.MAX_VALUE;

      for (Object var10 : var1.f.j) {
         wn var11 = (wn)var10;
         if (this.valid(var1, var2, var11, var3)) {
            double var12 = var2.g(var11);
            if (var12 < var7) {
               var7 = var12;
               var6 = var11;
            }

            if (inReach(var2, var11)) {
               var5.add(var11);
            }
         }
      }

      if (this.silverfish.getBoolean() || this.ironGolem.getBoolean()) {
         for (Object var16 : var1.f.f) {
            if (this.silverfish.getBoolean() && var16 instanceof vz || this.ironGolem.getBoolean() && var16 instanceof ty) {
               pr var19 = (pr)var16;
               if (this.valid(var1, var2, var19, var3)) {
                  double var22 = var2.g(var19);
                  if (var22 < var7) {
                     var7 = var22;
                     var6 = var19;
                  }

                  if (inReach(var2, var19)) {
                     var5.add(var19);
                  }
               }
            }
         }
      }

      if (var5.size() < 2) {
         if (var6 != this.target) {
            this.lockedAt = System.currentTimeMillis();
         }

         return (pr)var6;
      } else {
         boolean var15 = this.target != null && var5.contains(this.target);
         if (S.d("5rZDpp0u9AVg4sHTIlg3Q5z+", 1331645850).equals(this.switchMode.getString())) {
            if (var15 && this.hurtableNow(var1, this.target)) {
               return this.target;
            }

            ArrayList var18 = new ArrayList();

            for (pr var23 : var5) {
               if (this.hurtableNow(var1, var23)) {
                  var18.add(var23);
               }
            }

            if (!var18.isEmpty()) {
               pr var21 = this.sortBest(var1, var2, var18);
               if (var21 != this.target) {
                  this.lockedAt = System.currentTimeMillis();
               }

               return var21;
            } else {
               return var15 ? this.target : this.sortBest(var1, var2, var5);
            }
         } else {
            pr var17 = this.sortBest(var1, var2, var5);
            if (!var15 || var17 != this.target && System.currentTimeMillis() - this.lockedAt >= this.switchDelay.getInt(300)) {
               if (var17 != this.target) {
                  this.lockedAt = System.currentTimeMillis();
               }

               return var17;
            } else {
               return this.target;
            }
         }
      }
   }

   private static boolean inReach(bew var0, pr var1) {
      aug var2 = var1.aR();
      aui var3 = var0.e(1.0F);
      double var4 = clamp(var3.a, var2.a, var2.d) - var3.a;
      double var6 = clamp(var3.b, var2.b, var2.e) - var3.b;
      double var8 = clamp(var3.c, var2.c, var2.f) - var3.c;
      return var4 * var4 + var6 * var6 + var8 * var8 <= 9.0;
   }

   private boolean hurtableNow(ave var1, pr var2) {
      return var2.au * 50.0 - pingMs(var1) - 50.0 <= 0.0;
   }

   private static double pingMs(ave var0) {
      if (var0.u() != null && var0.h != null) {
         bdc var1 = var0.u().a(var0.h.aK());
         return var1 != null && var1.c() >= 0 ? Math.min(1000.0, var1.c()) : 0.0;
      } else {
         return 0.0;
      }
   }

   private boolean valid(ave var1, bew var2, pr var3, double var4) {
      if (var3 != null && var3 != var2 && !var3.I && !(var3.bn() <= 0.0F)) {
         if (var3 instanceof wn) {
            if (Bots.isBot(var1, (wn)var3)) {
               return false;
            }

            if (this.ignoreTeammates.getBoolean() && Teams.isTeammate(var1, (wn)var3)) {
               return false;
            }
         } else if (!Teams.isEnemyMob(var1, var3)) {
            return false;
         }

         if (var2.g(var3) > var4) {
            return false;
         } else {
            float[] var6 = anglesTo(var2.e(1.0F), bodyPoint(var2, var3, var3.s, var3.t, var3.u));
            if (Math.abs(ns.g(var6[0] - var2.y)) > this.fov.getInt(90) / 2.0F) {
               return false;
            } else {
               String var7 = this.behindWall.getString();
               if (S.d("aZa9WQ==", 605816916).equals(var7)) {
                  return true;
               } else {
                  return S.d("BqZTNvdy", 1873811440).equals(var7)
                     ? clearLine(var1, var2.e(1.0F), this.multipoint(var2, var3, var3.s, var3.t, var3.u))
                     : nearestVisiblePoint(var1, var2, var3, var3.s, var3.t, var3.u) != null;
               }
            }
         }
      } else {
         return false;
      }
   }

   private pr sortBest(ave var1, bew var2, List<pr> var3) {
      String var4 = this.sort.getString();
      pr var5 = null;
      double var6 = Double.MAX_VALUE;
      double var8 = Double.MAX_VALUE;

      for (pr var11 : var3) {
         double var12 = var2.g(var11);
         double var14;
         if (S.d("koMoAjsz0L/vVkJi", 1813569568).equals(var4)) {
            var14 = var11.bn();
         } else if (S.d("mRxujOe/", -1332749795).equals(var4)) {
            float[] var16 = anglesTo(var2.e(1.0F), bodyPoint(var2, var11, var11.s, var11.t, var11.u));
            var14 = Math.abs(ns.g(var16[0] - var2.y));
         } else if (S.d("8jHV8ixwmn9bivFjoQyQMrLU", 969877006).equals(var4)) {
            var14 = var11.Z;
         } else {
            var14 = var12;
         }

         if (var14 < var6 || var14 == var6 && var12 < var8) {
            var5 = var11;
            var6 = var14;
            var8 = var12;
         }
      }

      return var5;
   }

   private aui bestAimPoint(ave var1, bew var2, pr var3) {
      int var4 = var2.W;
      if (var4 == this.aimPointTick && var3 == this.aimPointTarget && this.aimPointCached != null) {
         return this.aimPointCached;
      }

      aui var5 = this.computeAimPoint(var1, var2, var3);
      this.aimPointTick = var4;
      this.aimPointTarget = var3;
      this.aimPointCached = var5;
      return var5;
   }

   private aui computeAimPoint(ave var1, bew var2, pr var3) {
      double var4 = this.prediction.getInt(50) / 100.0;
      double var6 = var3.s + (var3.bW / 32.0 - var3.s) * var4;
      double var8 = var3.t + (var3.bX / 32.0 - var3.t) * var4;
      double var10 = var3.u + (var3.bY / 32.0 - var3.u) * var4;
      aui var12 = this.multipoint(var2, var3, var6, var8, var10);
      String var13 = this.behindWall.getString();
      if (S.d("1rqIFw==", -1363846264).equals(var13) || S.d("MfjxDgj5", -1191836207).equals(var13)) {
         return var12;
      }

      if (clearLine(var1, var2.e(1.0F), var12)) {
         return var12;
      }

      aui var14 = nearestVisiblePoint(var1, var2, var3, var6, var8, var10);
      return var14 != null ? var14 : var12;
   }

   private static aui nearestVisiblePoint(ave var0, bew var1, pr var2, double var3, double var5, double var7) {
      aui var9 = var1.e(1.0F);
      double var10 = var2.J * 0.5;
      double[] var12 = new double[]{var3 - var10, var3, var3 + var10};
      double[] var13 = new double[]{var5 + 0.1, var5 + var2.K * 0.5, var5 + var2.K - 0.1};
      double[] var14 = new double[]{var7 - var10, var7, var7 + var10};
      aui var15 = null;
      double var16 = Double.MAX_VALUE;

      for (double var21 : var12) {
         for (double var26 : var13) {
            for (double var31 : var14) {
               aui var33 = new aui(var21, var26, var31);
               if (clearLine(var0, var9, var33)) {
                  double var34 = var9.g(var33);
                  if (var34 < var16) {
                     var16 = var34;
                     var15 = var33;
                  }
               }
            }
         }
      }

      return var15;
   }

   private static boolean clearLine(ave var0, aui var1, aui var2) {
      return var0.f.a(var1, var2, false, true, false) == null;
   }

   private aui multipoint(bew var1, pr var2, double var3, double var5, double var7) {
      aui var9 = var1.e(1.0F);
      double var10 = var2.J * 0.5;
      double var12 = clamp(var9.a, var3 - var10, var3 + var10);
      double var14 = clamp(var9.c, var7 - var10, var7 + var10);
      double var16 = clamp(var9.b, var5 + 0.1, var5 + var2.K - 0.1);
      double var18 = this.multipointH.getInt(60) / 100.0;
      double var20 = this.multipointV.getInt(70) / 100.0;
      double var22 = var9.f(new aui(var12, var16, var14));
      if (var22 < 3.5) {
         var18 *= var22 / 3.5;
      }

      double var24 = var5 + var2.aS();
      double var26 = var3 + (var12 - var3) * var18;
      double var28 = var7 + (var14 - var7) * var18;
      double var30 = var24 + (var16 - var24) * var20;
      double var32 = this.randomization.getInt(50) / 100.0 * 0.25 * (var22 < 3.5 ? 0.1 + 0.9 * var22 / 3.5 : 1.0);
      return new aui(var26 + this.noiseX.sample() * var32, var30 + this.noiseY.sample() * var32, var28 + this.noiseZ.sample() * var32);
   }

   private static aui bodyPoint(bew var0, pr var1, double var2, double var4, double var6) {
      double var8 = var0.t + var0.aS();
      double var10 = Math.max(var4 + 0.1, Math.min(var8, var4 + var1.K - 0.1));
      return new aui(var2, var10, var6);
   }

   private static double clamp(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : (var0 > var4 ? var4 : var0);
   }

   private static float[] anglesTo(aui var0, aui var1) {
      double var2 = var1.a - var0.a;
      double var4 = var1.b - var0.b;
      double var6 = var1.c - var0.c;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      float var10 = (float)Math.toDegrees(Math.atan2(var6, var2)) - 90.0F;
      float var11 = (float)(-Math.toDegrees(Math.atan2(var4, var8)));
      return new float[]{var10, var11};
   }

   private static final class Smooth {
      private final float low;
      private final float high;
      private final long durationMs;
      private final Random random = new Random();
      private float from;
      private float to;
      private long start = -1L;

      Smooth(float var1, float var2, double var3) {
         this.low = var1;
         this.high = var2;
         this.durationMs = Math.max(1L, (long)(var3 * 1000.0));
      }

      float sample() {
         long var1 = System.currentTimeMillis();
         if (this.start < 0L) {
            this.from = this.pick();
            this.to = this.pick();
            this.start = var1;
         }

         float var3 = (float)(var1 - this.start) / (float)this.durationMs;
         if (var3 >= 1.0F) {
            this.from = this.to;
            this.to = this.pick();
            this.start = var1;
            var3 = 0.0F;
         }

         float var4 = var3 * var3 * (3.0F - 2.0F * var3);
         return this.from + (this.to - this.from) * var4;
      }

      private float pick() {
         return this.low + this.random.nextFloat() * (this.high - this.low);
      }
   }
}
