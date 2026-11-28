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
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.input.Mouse;

public final class Recovered_0 {
   public static final String CAT = S.d("UjF8YKJkNhoEXMuGS3XvenQ8", 1085006986);
   public static final String REGULAR = S.d("6JAjVP1mum/Fj8vAiUM=", 531453506);
   public static final String SILENT = S.d("tgOuPOEJIWK1jybf", 2022220049);
   public static final String LOCK_ON = S.d("BAx00ojzuJfopLyQ", 1819119859);
   public static final String DELAY = S.d("cLpCuF1bE4iWkg==", -1915439279);
   public static final String HURT_TIME = S.d("0l1Aqji2GxjKMHRyceEi7Esk", 742487929);
   public static final String DISTANCE = S.d("y5fQePuJzb7wVx30qBW+Tw==", 389962578);
   public static final String HEALTH = S.d("LtoDc82XfwP0ZrbT", -1931631792);
   public static final String ANGLE = S.d("4WMd6Xzi", -1886982579);
   public static final String WALL_ON = S.d("LCPwXw==", 1210042110);
   public static final String WALL_OFF = S.d("6qK46O+I", 708885911);
   public static final String WALL_VISIBLE = S.d("cp+Bnp8dwG/mpf1J6j7jrK0UkRs3N4eOka2fvg==", 1509216390);
   private static final double MELEE_REACH = 3.0;
   private static Recovered_0 instance;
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
   private final Recovered_0.Smooth pitchDamping = new Recovered_0.Smooth(40.0F, 120.0F, 5.0);
   private final Recovered_0.Smooth pitchNoise = new Recovered_0.Smooth(-1.0F, 1.0F, 1.0);
   private final Recovered_0.Smooth yawFactor = new Recovered_0.Smooth(0.9F, 1.1F, 1.0);
   private final Recovered_0.Smooth pitchFactor = new Recovered_0.Smooth(0.9F, 1.1F, 1.0);
   private final Recovered_0.Smooth globalFactor = new Recovered_0.Smooth(0.95F, 1.05F, 60.0);
   private final Recovered_0.Smooth noiseX = new Recovered_0.Smooth(-1.0F, 1.0F, 1.2);
   private final Recovered_0.Smooth noiseY = new Recovered_0.Smooth(-1.0F, 1.0F, 1.4);
   private final Recovered_0.Smooth noiseZ = new Recovered_0.Smooth(-1.0F, 1.0F, 1.1);
   private int graceTicks;
   private float viewYawAfter;
   private float viewPitchAfter;
   private boolean viewKnown;
   private int turnedTick = Integer.MIN_VALUE;
   private EntityLivingBase target;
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
   private EntityLivingBase aimPointTarget;
   private Vec3 aimPointCached;

   public Recovered_0(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("ysBDTuNwR9AzljTA9RwLKTSG", 133755809),
         S.d("lpDOeocvSn8zVPR2t2I=", 795101128),
         false,
         S.d("k91xyEbZ6BZpG+kt956uQMcGIaFYrQicJi7cDtP82/a35mSjwaElKBvVqBnM06a1vYhRqAFw37No5MmL8/fta7MrpUKrmQcA", 1243586539)
      );
      this.mode = var1.get(
         S.d("HGTgZ2o4/pUFTBK3V3gxqzPU", -358843669),
         S.d("dJxScsYbDYU=", 14900601),
         S.d("E7oP2007QONoBsq+UvM=", 26396148),
         S.d(
            "sayG6ikmzYESh8/pwRN7A6jIVHXAWVQe6b58S+dTKjQxj9Y47yJStmmni4HWlsTm9kzn1MTHyXKWaZZtKnGwP/v2u4NDunRTe+rksm1kUHbAbLxLxba/Lz2w3dmNPP+p7KQccVSbqvdDS4BEBzmsVS4CPEfZV+nctikQfC6J61jlLtDmm2mUgSWoEJnkI8TZ7JWpugfS6NE0mgjX7L+XA1ZaTprItMvNiUsq8+4+zSgA6oal1etZSnPFNN4c+ggHVbbvcUx08j4HhwIGGEyy6/fPDllIS7ZFKJ8qVdkzcuKJ7wX9V8l/OjQk9KQ9whKQF1IFg8LUeqo8wSv+/TlcneYKAYTrrtsd6xo=",
            -226759776
         ),
         new String[]{S.d("y1U5Frzl39IKv/RX1QM=", 1095321172), S.d("rNnjanppT5uOkocr", -1232796907), S.d("5Wo3in1zY75yqeR/", 2059310231)}
      );
      if (S.d("5uRg9Vc3ZEyKNFFI", 1136325814).equals(this.mode.getString())) {
         this.mode.set(S.d("b5/Yr2fR2hZ6tpZcCZI=", 835873867));
      }

      this.prediction = var1.get(
         S.d("nm0QAtfdFw994Hlbuyd+VWqx", -282623786),
         S.d("zLKYXCrOkQQsNOzhinwUFbIMdOk=", 1477016634),
         50,
         S.d(
            "jJLZr2ORVmdvfu70ZDCUKAZpXTX0Ftz/5XqZG2yJ8q/h1DwNxTKpqrboFSGOcQtkxtDbAE2/76X+WanVcEXYhtQzpqzoHcvIAYBGq2lVfRlrfuDxtB2l0KwWUgZzAxhSIrOCaeAO9ui7zg==",
            -605341506
         ),
         0,
         100
      );
      this.range = var1.get(
         S.d("Kig49Zjlk9NSzHUd1VY1cFJS", -2125720699),
         S.d("swBSXgiFwNasIQ==", -16680892),
         4.0,
         S.d("7P2w/9cbD0h6POF3O5WUfeqeAgZYTn6+pTTrmJ7dx863eIIqwDkRp+UcClsCEYN+jakvfhCIZcGcDw==", 604637016),
         3.0,
         6.0
      );
      this.fov = var1.get(
         S.d("xsv+zxgNBplX0gnoQ1ngHlUq", 1008581543),
         S.d("Ka0zvnzs", -1141291429),
         90,
         S.d("UoqGfgCyUle0SR1nB1ZB8vLTHmw3b4J9djGena7VmPmNrgaKDo9CF49cja3RblTguYYsndFBRdhAvfBSTrIPhy68Lq9QBLWJtdX7CXQ2k4IZk25PyWSTrA==", 401233422),
         0,
         360
      );
      this.speed = var1.get(
         S.d("bR1hLT8y3r4ux68ydsoxSMHH", -1376884211),
         S.d("iIkEke9KNF3HmQ==", -1872861343),
         5,
         S.d(
            "1sxQa6upOuLWph3A3QKvIWbNp1m8rvacWWgoPbmvEFc8Wqm4sa/Dgum/6qFo4gehhbQ5SqRt+Vw29X9l68pyGuARdoWFVPfJJdxkYY69y4P+wgUzbfIxMPCqB5jOK0FwzoFTC9Po07Y7Ing3xfUWCpa8RIJHQ8wa",
            -483785828
         ),
         1,
         30
      );
      this.lockOnVertical = var1.get(
         S.d("1JU1zrEXGQB9t1cCYGVIHiJH", 796259407),
         S.d("rMAG5tLDoNQI30b6i+CkDPYBtLiAYbRkqXi6BNO1EPY=", 1706668300),
         false,
         S.d("qx8tqrjhMDeziQ9Tq/A8rdPS142WRRMFIaCrELETXESdAmvt4P0el+LZkoX7GwGF6XfREscXygIK5cGd", -824163902)
      );
      this.requireMouseMoved = var1.get(
         S.d("KXr6/6RP0t+6FXgwQIqGVWL9", -777451362),
         S.d("wInE47Ztclu2Jp/mKZ7LN86IyVpJsPu0nSHPHrCzGCKhqTpsGWU=", 129080594),
         false,
         S.d(
            "SPE0UnIDwlzwYaB+x/KLl0H6IXr535EjU+tKtNLE1+lWKH3sgiy9hXt5WUfWWqQ5tev2YTCiTrsZfxljoRhF23R+F4J4BiuPUZfCTEouX92igxgz/YnabJcOSIjL486dDlbbwk1VIs5l/wsVEdQWV5r/uLVH/QSSb+4=",
            -1364169770
         )
      );
      this.disableOnBlockBreak = var1.get(
         S.d("liFzT/43zPQhwovqjWdk8yt1", 1897700525),
         S.d("9ff8gtEjLErZnx8b4o8UN4oDaXY1v5RtrEED6lGqZRdQO4ExqBFnLDlVJpI=", -1401706346),
         true,
         S.d("phLQeSnIiSte0rFDr4YVHhC1Fy5K8kaxVUNzoBSnB6xIb+7t56x6Ma0iFYxCau0jrv8uJ9QYhDuHrCX8V5w=", -1303367400)
      );
      if (this.speed.getInt(5) > 30) {
         this.speed.set(5);
      }

      this.randomization = var1.get(
         S.d("JqBR5v8K0G/yOhrQA/t2WwVb", 413746728),
         S.d("DafaDtsFcrFoGWicIVGJ2mC29AifIJb+ess=", 1408410737),
         50,
         S.d("Nd9y2CEJ4B3ILdCXRkN13C59eM6AdO9KUxR6TNMzpWf2QjgnLIqOoML6ubGWrxgP+TJ+Ip2uFP6EitX1GqDqsOFRkrH7/nVKX3F88wgaCD8=", -1505278679),
         0,
         100
      );
      this.sort = var1.get(
         S.d("iS2x5XlJkKmDbEsV/9EIvl8b", 1856730840),
         S.d("RAciXCt+Afw=", 1665746100),
         S.d("ecMVJywQ8Mxu0s5QyVPDdA==", 1153888366),
         S.d(
            "tPmjo3ScmnDl3Gx3MlmdoTf+lL2TOUCFluJRRPRQzPz5dodY+VwWkNAy3GGE8OCOtr3rhn835MWCRLLXhWaN6KbtyPRee0xvcrJnT94mKS2eMLZio/h9oHByhlxjdBfyiebPvq1N5KrMJGmJIUwQpgPOlTM+NCMsty25BlfX2vcjgON5otBgGBK84HeQNN+FoazwD1Ty89ukRmNBUzykSFA+fs8g+OE2sYP69NelDgnMV74xZRGC5xwXkV4POMFwWjvllrSRTX0wTOeKI8ZAoIKIChhG2rsd7r0CTlSQ7F0rbh3Sy4p2sQL/JqNgxjYlV8EIu3x63TDAsnNdcjVChMu4NbnsEbtIPqgv/mqij+Eiv1voPrYot3qGQwChOPyXUdxJY1V4+NvKOEHHh/+JHEwi2NyCxw==",
            20266050
         ),
         new String[]{
            S.d("5cle0YEyMWrJ+64AjVPFoQ==", 1423758790),
            S.d("bq4afVntRCFLzh3u", 712677652),
            S.d("rhWkc+b9", 796457469),
            S.d("TXwmuQttMcLQECyBnUtagu+L", 2066177830)
         }
      );
      this.switchMode = var1.get(
         S.d("bJiHChZZ1uD2u8nRwYWxzZWd", -1416625704),
         S.d("Z4BrNh/HdK5Kcvbp", 1290289403),
         S.d("5d41BS6WdSOlKA==", -1375822447),
         S.d(
            "WoEnS6eHJyq39TIBzKn1joZXAQtHNUtUpn1M0X/eAqk8PaU9sgBpozNCHmq9436STQY5BXQ4lMulcguApeDioIH05rNS3do0mmfEPVosow7OoO5eohYD2tXeV8eCddqW2xYclaWVfLN27T9wsB9zRSuozXxBexrwB4MrgtjQXWAn18jo27Dp6Ofv90lJ91Jcut5DCxbSG/5bVGop3LdKAKR7htjphZOshl0ljEnaZWXmf4tQuQX7UAEvMBGWiqPJ+t6eJeSu",
            1850492612
         ),
         new String[]{S.d("/RENQH8ue1duYw==", -1621730491), S.d("nozglYghmVcLWK4zxdGVflHk", 590865581)}
      );
      this.switchDelay = var1.get(
         S.d("RYvfErffVDDq1c9l6c0lGyRG", 886311449),
         S.d("cwCqi4pMxLe9dZ1gYNcBVKg3EMmFRvA4", -1241245359),
         300,
         S.d("/oP9WtIXKAk71vAMc0DyNlm+XYWUHMDcOhTB/NuXudMviD7M3bmgdMCyRmgiTV+BnlYpwDZvZcKX4VGhoFg=", -244709745),
         0,
         2000
      );
      this.multipointH = var1.get(
         S.d("iKTQG+pV+MQuEtTqn6CrX12h", -866211664),
         S.d("zg3qPi+43/3fyoZ49PZK9xtiIXw=", 829473449),
         60,
         S.d(
            "TkicJO0F1yxP2dOaW7nDy175YTrMfdkduq86SAQso7TDKYbgHUkrMHy+MkNtdxYce6Wf5mWL0ATFAmz8tMzWIR58UhFLbof2PiC8NBGV0B4Cq6WADyEp3wlYFFgWfsRJVoy6p94UhLLi/S3APRuB3QoDz5lE4Q==",
            -2124704492
         ),
         0,
         100
      );
      this.multipointV = var1.get(
         S.d("A8UsYE0/yud08Rooxu6Yh1KO", -180617020),
         S.d("qK60LNeBpNnAU1X7vu1NJwAUvdN4mz15CrDrjIUk5vSnHQ==", 1879369411),
         70,
         S.d("a8kKBk2r5TqmG1kLBrrfN29CK4oq0Gjb9WRqGBaXHxGKUNu2kyxQFvgBYJgrc7ARbNbnTD3LCLd5BHcxSHVkTbCPAqXjpyKteECEQp1t7vc=", -2582952),
         0,
         100
      );
      this.holdingWeapon = var1.get(
         S.d("4Ivw2tMqy2ac6HkRC4J0gF0H", 1588360318),
         S.d("X7NUu+mVrgT7ph8ebpljLzTqZ492LPNfa6wg3w==", 941143039),
         true,
         S.d("b7YtfPL5FhDvqdQBeCacgPHcthj5Y74kqgDhnrWMMWBh4M7PoGaRcRRJiamUuGOGIWyI4enMlVAFOVnS1HlIvVhvEdgcWeyKRpR9lr1Xk+pjodpNV2ajbmbPgRc=", -558366193)
      );
      this.requireLeftClick = var1.get(
         S.d("40gTQGVJGmMf96qyO0F2+Wg5", -1670794645),
         S.d("o2ZezM9zUymZUhfy4izlZgcxJPvi48LA", 98008957),
         true,
         S.d("wSQUfNz1raYKT9e/kqzyFYh9MkhSYIjYHB8qRcFjOd5zIBYhdKnTTE5FJ3U2WU2ijcmUPaef7TuqDuAMbdg=", -1729966027)
      );
      this.ignoreTeammates = var1.get(
         S.d("qylTG8fWGKUu5QTz9sQkbPfv", 1474874012),
         S.d("TNUFK3lijLhxr8Yy4n5P94hSCErBWH073PFnQ945ZZk=", -982043982),
         true,
         S.d("AHoP7xTjoWReUlhkfMTg0/37LlBjpYCM9ZTYxip/qE+oz3c39MLl75s1", 1493032465)
      );
      this.behindWall = var1.get(
         S.d("il85FedI7g3cDlJoLG7haqFe", -1885574099),
         S.d("RFCtttUWj+qGE0lOxfF9ptxutXhYrg==", 447226886),
         S.d("5/nSLiEdRhCQiPAoiuUlxFyuyqaNPeyWVab8uA==", -548285390),
         S.d(
            "KQ820pPOvsSIM92CRiWypq1RZrH3dy1WGzmmVvrXUCZCEd5GnonIuB8uvvny5BfKhNCVMqdADwoqHmc/3awddB0iKLou2YgDWn3IbWdWGu/UcBgaK6WVwO15vQly9zl202tluWu/xeAtdMZqT+MYMCdP2sTH3KU4hdlfFWfXJUZaI5Ueo4vTbtSBqgg+iyO5bfrpzeiXDfDs/iNeWveZ0ZGAeZ32sXorBdSchimcuDE=",
            870613022
         ),
         new String[]{S.d("+7Ljvg==", 1500689104), S.d("JjGMzLTT", 1459282799), S.d("c+xyTPIXsafxeFf/wcb23j1/LIOfLrtaA94pwQ==", 1129754116)}
      );
      this.silverfish = var1.get(
         S.d("19iwP4EEhlar0yS4OufqbNQC", 2038804100),
         S.d("QK4XbCrEG2rj/YzJxd3F6Je61XM=", -1635737438),
         false,
         S.d(
            "znpTfFDH5D55JmhZPVUmD0GRJYseRQAuIMc2HhkFJOXBQuqqgUAHFeG4CopKxJbJ6bmvQ/wNbHZWvgWDoVihC/dCeROY1ji62vBBy447aBp+HBa/6Ukw49aLNg3b9jdWDDH91AXnU58aSIpwN9RpDM2w/olSNVx9dTaHwKlF4qNp0Djg55JGaiMhKZ8g8BNontVRJQ==",
            -440854345
         )
      );
      this.ironGolem = var1.get(
         S.d("zsQ6Fj1P5NczyH6IP5P3PVjn", -1179249540),
         S.d("X+/frqVYjlNjBshBSsgyWdYKDCGe5A==", 989993324),
         false,
         S.d(
            "cl2tqnEMaVoltQx972cmnkdhROdSwK0FrSygoaw+80dJ7xycdF+xAL0tIgyszW0V0fKrO7BeC0OaZ+uTdDg8MVtMW0x6TTG4da7sGm4xUIJAHd6kOUj411H1HJdEqggxo77qEBaZRlN/AMyj0fOkn96+Ll3zK60rgeFS0jQgDYTsmy66dS8Hq4gjpIMBN3O6XxnENOD3DbOIiqAxLiZTPyzZT9d8ew==",
            -1497262704
         )
      );
      ConfigCategory var2 = var1.getCategory(S.d("0novR7K+GTVlY53S6VckWWRq", 461125354));
      var2.remove(S.d("h5bUaM0lMOcpnEvVJpxPzMMCG5tp9utGXI+QVym1LWBcg8X1", 606276236));
      var2.remove(S.d("s3yCqHp+OvAQGf3hYTN6yEos48AC2WoI+mDT13ssNq4=", 1147402212));
      var2.remove(S.d("onk8jbeJgm7M8Wnq6/Q=", 200589035));
   }

   public static boolean hasTarget() {
      return instance != null && instance.enabled.getBoolean() && instance.target != null;
   }

   public static EntityPlayer target() {
      return hasTarget() && instance.target instanceof EntityPlayer ? (EntityPlayer)instance.target : null;
   }

   public static EntityLivingBase targetEntity() {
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
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.thePlayer) {
         this.update(var2);
      }
   }

   private void update(Minecraft var1) {
      if (this.updatedTick != this.tickCount) {
         this.updatedTick = this.tickCount;
         if (this.enabled.getBoolean() && var1.theWorld != null && var1.thePlayer != null && var1.currentScreen == null) {
            EntityPlayerSP var2 = var1.thePlayer;
            double var3 = this.range.getDouble(4.0);
            boolean var5 = Mouse.isButtonDown(0);
            if (this.requireLeftClick.getBoolean()) {
               if (!var5) {
                  this.graceTicks = 1 + this.rng.nextInt(2);
                  this.clear();
                  return;
               }

               String var6 = this.mode.getString();
               if (this.graceTicks > 0 && S.d("TrNk6Ufd4TpXFajPD7c=", 191025146).equals(var6)) {
                  this.graceTicks--;
                  this.clear();
                  return;
               }
            }

            if (this.disableOnBlockBreak.getBoolean() && var5 && var1.objectMouseOver != null && var1.objectMouseOver.typeOfHit == MovingObjectType.BLOCK) {
               this.clear();
            } else if (this.holdingWeapon.getBoolean() && !holdingWeapon(var2)) {
               this.clear();
            } else {
               this.target = this.selectTarget(var1, var2, var3);
               if (this.target != null && S.d("40llLSIwyrSfa1KN", -406985366).equals(this.mode.getString())) {
                  RotationManager var20 = RotationManager.get();
                  if (var20.sentBy(this)) {
                     this.ownYaw = var20.getSentYaw();
                     this.ownPitch = var20.getSentPitch();
                     this.ownTick = this.tickCount;
                  }

                  boolean var7 = this.tickCount - this.ownTick <= 2 && h.sentLastTick();
                  float var8 = var7 ? this.ownYaw : var20.getSentYaw();
                  float var9 = var7 ? this.ownPitch : var20.getSentPitch();
                  Vec3 var10 = var2.getPositionEyes(1.0F);
                  Vec3 var11 = this.bestAimPoint(var1, var2, this.target);
                  float[] var12 = anglesTo(var10, var11);
                  var12[1] = holdPitch(var10, this.target, var11, var9, var12[1]);
                  float[] var13 = this.manualDelta(var2);
                  float var14 = var2.rotationYaw + MathHelper.wrapAngleTo180_float(var12[0] - var2.rotationYaw);
                  float var15 = var8 + MathHelper.clamp_float(var14 - var8, -170.0F, 170.0F);
                  float[] var16 = this.stepRotation(var8, var9, var15, var12[1], var13[0], var13[1]);
                  float var17 = var1.gameSettings.mouseSensitivity;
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

   public static void onPreMovement(Minecraft var0) {
      Recovered_0 var1 = instance;
      if (var1 != null
         && var1.enabled.getBoolean()
         && var1.target != null
         && var0.thePlayer != null
         && var0.theWorld != null
         && var0.currentScreen == null
         && !S.d("cta7IZZxa2FBsDea", 398199982).equals(var1.mode.getString())) {
         EntityPlayerSP var2 = var0.thePlayer;
         if (var2.ticksExisted != var1.turnedTick) {
            var1.turnedTick = var2.ticksExisted;
            Vec3 var3 = var2.getPositionEyes(1.0F);
            Vec3 var4 = var1.bestAimPoint(var0, var2, var1.target);
            float[] var5 = anglesTo(var3, var4);
            var5[1] = holdPitch(var3, var1.target, var4, var2.rotationPitch, var5[1]);
            float[] var6 = var1.manualDelta(var2);
            float[] var7 = var1.stepRotation(var2.rotationYaw, var2.rotationPitch, var5[0], var5[1], var6[0], var6[1]);
            float var8 = var0.gameSettings.mouseSensitivity;
            var2.rotationYaw = quantize(var7[0], var2.rotationYaw, var8, true);
            var2.rotationPitch = clampPitch(quantize(var7[1], var2.rotationPitch, var8, false));
            var1.noteView(var2);
         }
      }
   }

   private static float holdPitch(Vec3 var0, EntityLivingBase var1, Vec3 var2, float var3, float var4) {
      double var5 = var2.xCoord - var0.xCoord;
      double var7 = var2.zCoord - var0.zCoord;
      double var9 = Math.sqrt(var5 * var5 + var7 * var7);
      if (var9 < 0.5) {
         return var4;
      }

      AxisAlignedBB var11 = var1.getEntityBoundingBox();
      float var12 = (float)(-Math.toDegrees(Math.atan2(var11.maxY - 0.15 - var0.yCoord, var9)));
      float var13 = (float)(-Math.toDegrees(Math.atan2(var11.minY + 0.15 - var0.yCoord, var9)));
      return var3 >= var12 && var3 <= var13 ? var3 : var4;
   }

   private float[] manualDelta(EntityPlayerSP var1) {
      return !this.viewKnown
         ? new float[]{0.0F, 0.0F}
         : new float[]{MathHelper.wrapAngleTo180_float(var1.rotationYaw - this.viewYawAfter), var1.rotationPitch - this.viewPitchAfter};
   }

   private void noteView(EntityPlayerSP var1) {
      this.viewYawAfter = var1.rotationYaw;
      this.viewPitchAfter = var1.rotationPitch;
      this.viewKnown = true;
   }

   private void clear() {
      this.target = null;
      this.viewKnown = false;
   }

   private static boolean holdingWeapon(EntityPlayerSP var0) {
      ItemStack var1 = var0.getHeldItem();
      return Weapons.isWeapon(var1);
   }

   public static boolean isSteering() {
      return silentApplied;
   }

   public static void beforeMouseOver(Minecraft var0) {
      if (!silentApplied) {
         Recovered_0 var1 = instance;
         if (var1 != null && var0.thePlayer != null && var0.theWorld != null) {
            if (var1.target == null && Mouse.isButtonDown(0)) {
               var1.updatedTick = -1;
            }

            var1.update(var0);
            if (var1.target != null && var1.enabled.getBoolean() && S.d("KI95DAKvvkOibHr4", 46046644).equals(var1.mode.getString())) {
               EntityPlayerSP var2 = var0.thePlayer;
               if (!(var2.getDistanceToEntity(var1.target) > var1.range.getDouble(4.0) + 0.5)) {
                  RotationManager var3 = RotationManager.get();
                  boolean var4 = var3.isOwner(var1);
                  float var5 = var4 ? var3.getYaw() : var3.getSentYaw();
                  float var6 = clampPitch(var4 ? var3.getPitch() : var3.getSentPitch());
                  savedYaw = var2.rotationYaw;
                  savedPitch = var2.rotationPitch;
                  savedPrevYaw = var2.prevRotationYaw;
                  savedPrevPitch = var2.prevRotationPitch;
                  var2.rotationYaw = var5;
                  var2.prevRotationYaw = var5;
                  var2.rotationPitch = var6;
                  var2.prevRotationPitch = var6;
                  silentApplied = true;
               }
            }
         }
      }
   }

   public static void afterMouseOver(Minecraft var0) {
      if (silentApplied && var0.thePlayer != null) {
         var0.thePlayer.rotationYaw = savedYaw;
         var0.thePlayer.rotationPitch = savedPitch;
         var0.thePlayer.prevRotationYaw = savedPrevYaw;
         var0.thePlayer.prevRotationPitch = savedPrevPitch;
         silentApplied = false;
      }
   }

   public static boolean handleSilentClick(Minecraft var0) {
      return false;
   }

   private float[] stepRotation(float var1, float var2, float var3, float var4, float var5, float var6) {
      String var7 = this.mode.getString();
      boolean var8 = S.d("9dz1H6tDSdtUGO+1", -2019043411).equals(var7);
      float var9 = this.randomization.getInt(50) / 100.0F;
      float var10 = MathHelper.wrapAngleTo180_float(var3 - var1);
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
         if (S.d("gwaSXQo8+VRrQbC/", 1687357040).equals(var7)) {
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
      float var4 = var3 ? var1 + MathHelper.wrapAngleTo180_float(var0 - var1) : var0;
      float var5 = var2 * 0.6F + 0.2F;
      double var6 = var5 * var5 * var5 * 1.2;
      return var6 <= 0.0 ? var4 : var1 + (float)(Math.round((var4 - var1) / var6) * var6);
   }

   private static float clampPitch(float var0) {
      return MathHelper.clamp_float(var0, -90.0F, 90.0F);
   }

   private EntityLivingBase selectTarget(Minecraft var1, EntityPlayerSP var2, double var3) {
      ArrayList var5 = new ArrayList();
      Object var6 = null;
      double var7 = Double.MAX_VALUE;

      for (Object var10 : var1.theWorld.playerEntities) {
         EntityPlayer var11 = (EntityPlayer)var10;
         if (this.valid(var1, var2, var11, var3)) {
            double var12 = var2.getDistanceToEntity(var11);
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
         for (Object var16 : var1.theWorld.loadedEntityList) {
            if (this.silverfish.getBoolean() && var16 instanceof EntitySilverfish || this.ironGolem.getBoolean() && var16 instanceof EntityIronGolem) {
               EntityLivingBase var19 = (EntityLivingBase)var16;
               if (this.valid(var1, var2, var19, var3)) {
                  double var22 = var2.getDistanceToEntity(var19);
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

         return (EntityLivingBase)var6;
      } else {
         boolean var15 = this.target != null && var5.contains(this.target);
         if (S.d("j2pPWQtaXEUSI1Yz3uu1XPrH", -1085692843).equals(this.switchMode.getString())) {
            if (var15 && this.hurtableNow(var1, this.target)) {
               return this.target;
            }

            ArrayList var18 = new ArrayList();

            for (EntityLivingBase var23 : var5) {
               if (this.hurtableNow(var1, var23)) {
                  var18.add(var23);
               }
            }

            if (!var18.isEmpty()) {
               EntityLivingBase var21 = this.sortBest(var1, var2, var18);
               if (var21 != this.target) {
                  this.lockedAt = System.currentTimeMillis();
               }

               return var21;
            } else {
               return var15 ? this.target : this.sortBest(var1, var2, var5);
            }
         } else {
            EntityLivingBase var17 = this.sortBest(var1, var2, var5);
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

   private static boolean inReach(EntityPlayerSP var0, EntityLivingBase var1) {
      AxisAlignedBB var2 = var1.getEntityBoundingBox();
      Vec3 var3 = var0.getPositionEyes(1.0F);
      double var4 = clamp(var3.xCoord, var2.minX, var2.maxX) - var3.xCoord;
      double var6 = clamp(var3.yCoord, var2.minY, var2.maxY) - var3.yCoord;
      double var8 = clamp(var3.zCoord, var2.minZ, var2.maxZ) - var3.zCoord;
      return var4 * var4 + var6 * var6 + var8 * var8 <= 9.0;
   }

   private boolean hurtableNow(Minecraft var1, EntityLivingBase var2) {
      return var2.hurtTime * 50.0 - pingMs(var1) - 50.0 <= 0.0;
   }

   private static double pingMs(Minecraft var0) {
      if (var0.getNetHandler() != null && var0.thePlayer != null) {
         NetworkPlayerInfo var1 = var0.getNetHandler().getPlayerInfo(var0.thePlayer.getUniqueID());
         return var1 != null && var1.getResponseTime() >= 0 ? Math.min(1000.0, var1.getResponseTime()) : 0.0;
      } else {
         return 0.0;
      }
   }

   private boolean valid(Minecraft var1, EntityPlayerSP var2, EntityLivingBase var3, double var4) {
      if (var3 != null && var3 != var2 && !var3.isDead && !(var3.getHealth() <= 0.0F)) {
         if (var3 instanceof EntityPlayer) {
            if (Bots.isBot(var1, (EntityPlayer)var3)) {
               return false;
            }

            if (this.ignoreTeammates.getBoolean() && Teams.isTeammate(var1, (EntityPlayer)var3)) {
               return false;
            }
         } else if (!Teams.isEnemyMob(var1, var3)) {
            return false;
         }

         if (var2.getDistanceToEntity(var3) > var4) {
            return false;
         } else {
            float[] var6 = anglesTo(var2.getPositionEyes(1.0F), bodyPoint(var2, var3, var3.posX, var3.posY, var3.posZ));
            if (Math.abs(MathHelper.wrapAngleTo180_float(var6[0] - var2.rotationYaw)) > this.fov.getInt(90) / 2.0F) {
               return false;
            } else {
               String var7 = this.behindWall.getString();
               if (S.d("PXrTpQ==", 1449536794).equals(var7)) {
                  return true;
               } else {
                  return S.d("2NbM4Ay4", 997630424).equals(var7)
                     ? clearLine(var1, var2.getPositionEyes(1.0F), this.multipoint(var2, var3, var3.posX, var3.posY, var3.posZ))
                     : nearestVisiblePoint(var1, var2, var3, var3.posX, var3.posY, var3.posZ) != null;
               }
            }
         }
      } else {
         return false;
      }
   }

   private EntityLivingBase sortBest(Minecraft var1, EntityPlayerSP var2, List<EntityLivingBase> var3) {
      String var4 = this.sort.getString();
      EntityLivingBase var5 = null;
      double var6 = Double.MAX_VALUE;
      double var8 = Double.MAX_VALUE;

      for (EntityLivingBase var11 : var3) {
         double var12 = var2.getDistanceToEntity(var11);
         double var14;
         if (S.d("OmsOih6NKD1tl0zw", -617558204).equals(var4)) {
            var14 = var11.getHealth();
         } else if (S.d("Efwf1GR2", -1864638336).equals(var4)) {
            float[] var16 = anglesTo(var2.getPositionEyes(1.0F), bodyPoint(var2, var11, var11.posX, var11.posY, var11.posZ));
            var14 = Math.abs(MathHelper.wrapAngleTo180_float(var16[0] - var2.rotationYaw));
         } else if (S.d("pwQOJ017PqFhs7l3kkPCtNPN", 1281322304).equals(var4)) {
            var14 = var11.hurtResistantTime;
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

   private Vec3 bestAimPoint(Minecraft var1, EntityPlayerSP var2, EntityLivingBase var3) {
      int var4 = var2.ticksExisted;
      if (var4 == this.aimPointTick && var3 == this.aimPointTarget && this.aimPointCached != null) {
         return this.aimPointCached;
      }

      Vec3 var5 = this.computeAimPoint(var1, var2, var3);
      this.aimPointTick = var4;
      this.aimPointTarget = var3;
      this.aimPointCached = var5;
      return var5;
   }

   private Vec3 computeAimPoint(Minecraft var1, EntityPlayerSP var2, EntityLivingBase var3) {
      double var4 = this.prediction.getInt(50) / 100.0;
      double var6 = var3.posX + (var3.serverPosX / 32.0 - var3.posX) * var4;
      double var8 = var3.posY + (var3.serverPosY / 32.0 - var3.posY) * var4;
      double var10 = var3.posZ + (var3.serverPosZ / 32.0 - var3.posZ) * var4;
      Vec3 var12 = this.multipoint(var2, var3, var6, var8, var10);
      String var13 = this.behindWall.getString();
      if (S.d("U2JJ1Q==", -364638259).equals(var13) || S.d("UCz83MvV", 57029688).equals(var13)) {
         return var12;
      }

      if (clearLine(var1, var2.getPositionEyes(1.0F), var12)) {
         return var12;
      }

      Vec3 var14 = nearestVisiblePoint(var1, var2, var3, var6, var8, var10);
      return var14 != null ? var14 : var12;
   }

   private static Vec3 nearestVisiblePoint(Minecraft var0, EntityPlayerSP var1, EntityLivingBase var2, double var3, double var5, double var7) {
      Vec3 var9 = var1.getPositionEyes(1.0F);
      double var10 = var2.width * 0.5;
      double[] var12 = new double[]{var3 - var10, var3, var3 + var10};
      double[] var13 = new double[]{var5 + 0.1, var5 + var2.height * 0.5, var5 + var2.height - 0.1};
      double[] var14 = new double[]{var7 - var10, var7, var7 + var10};
      Vec3 var15 = null;
      double var16 = Double.MAX_VALUE;

      for (double var21 : var12) {
         for (double var26 : var13) {
            for (double var31 : var14) {
               Vec3 var33 = new Vec3(var21, var26, var31);
               if (clearLine(var0, var9, var33)) {
                  double var34 = var9.squareDistanceTo(var33);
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

   private static boolean clearLine(Minecraft var0, Vec3 var1, Vec3 var2) {
      return var0.theWorld.rayTraceBlocks(var1, var2, false, true, false) == null;
   }

   private Vec3 multipoint(EntityPlayerSP var1, EntityLivingBase var2, double var3, double var5, double var7) {
      Vec3 var9 = var1.getPositionEyes(1.0F);
      double var10 = var2.width * 0.5;
      double var12 = clamp(var9.xCoord, var3 - var10, var3 + var10);
      double var14 = clamp(var9.zCoord, var7 - var10, var7 + var10);
      double var16 = clamp(var9.yCoord, var5 + 0.1, var5 + var2.height - 0.1);
      double var18 = this.multipointH.getInt(60) / 100.0;
      double var20 = this.multipointV.getInt(70) / 100.0;
      double var22 = var9.distanceTo(new Vec3(var12, var16, var14));
      if (var22 < 3.5) {
         var18 *= var22 / 3.5;
      }

      double var24 = var5 + var2.getEyeHeight();
      double var26 = var3 + (var12 - var3) * var18;
      double var28 = var7 + (var14 - var7) * var18;
      double var30 = var24 + (var16 - var24) * var20;
      double var32 = this.randomization.getInt(50) / 100.0 * 0.25 * (var22 < 3.5 ? 0.1 + 0.9 * var22 / 3.5 : 1.0);
      return new Vec3(var26 + this.noiseX.sample() * var32, var30 + this.noiseY.sample() * var32, var28 + this.noiseZ.sample() * var32);
   }

   private static Vec3 bodyPoint(EntityPlayerSP var0, EntityLivingBase var1, double var2, double var4, double var6) {
      double var8 = var0.posY + var0.getEyeHeight();
      double var10 = Math.max(var4 + 0.1, Math.min(var8, var4 + var1.height - 0.1));
      return new Vec3(var2, var10, var6);
   }

   private static double clamp(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : (var0 > var4 ? var4 : var0);
   }

   private static float[] anglesTo(Vec3 var0, Vec3 var1) {
      double var2 = var1.xCoord - var0.xCoord;
      double var4 = var1.yCoord - var0.yCoord;
      double var6 = var1.zCoord - var0.zCoord;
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
