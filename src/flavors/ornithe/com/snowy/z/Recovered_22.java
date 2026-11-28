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
import net.minecraft.unmapped.C_15290080;
import net.minecraft.unmapped.C_30578826;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_74425583;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_88708284;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_97147141;
import net.minecraft.unmapped.C_24654288.C_25850426;
import org.lwjgl.input.Mouse;

public final class Recovered_22 {
   public static final String CAT = S.d("yl4WRp58bQgO0NBS3hCQ8omO", -766504165);
   public static final String REGULAR = S.d("CYq8DTvV6IqpZNEDenY=", 1933887443);
   public static final String SILENT = S.d("LXezzrod129nX9fE", -314774572);
   public static final String LOCK_ON = S.d("pRkF5/cvYbSZO6kH", -1551445730);
   public static final String DELAY = S.d("grBufTBAhmqZ0A==", 1896804734);
   public static final String HURT_TIME = S.d("/3QJU1QK490snJYPyI0nHup6", -1099928168);
   public static final String DISTANCE = S.d("7cS9ELaZPgKqxYgrKCXt/w==", -1485424042);
   public static final String HEALTH = S.d("ksMauqkam2NklLIh", -1726211766);
   public static final String ANGLE = S.d("chYEkRNX", 1294138482);
   public static final String WALL_ON = S.d("znytbg==", 1298267648);
   public static final String WALL_OFF = S.d("Vu8HqkuW", 1341679897);
   public static final String WALL_VISIBLE = S.d("UIbXJq7/sWwla52dCxbir8LGmZqvaQ5BU1cf2Q==", -1555980736);
   private static final double MELEE_REACH = 3.0;
   private static Recovered_22 instance;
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
   private final Recovered_22.Smooth pitchDamping = new Recovered_22.Smooth(40.0F, 120.0F, 5.0);
   private final Recovered_22.Smooth pitchNoise = new Recovered_22.Smooth(-1.0F, 1.0F, 1.0);
   private final Recovered_22.Smooth yawFactor = new Recovered_22.Smooth(0.9F, 1.1F, 1.0);
   private final Recovered_22.Smooth pitchFactor = new Recovered_22.Smooth(0.9F, 1.1F, 1.0);
   private final Recovered_22.Smooth globalFactor = new Recovered_22.Smooth(0.95F, 1.05F, 60.0);
   private final Recovered_22.Smooth noiseX = new Recovered_22.Smooth(-1.0F, 1.0F, 1.2);
   private final Recovered_22.Smooth noiseY = new Recovered_22.Smooth(-1.0F, 1.0F, 1.4);
   private final Recovered_22.Smooth noiseZ = new Recovered_22.Smooth(-1.0F, 1.0F, 1.1);
   private int graceTicks;
   private float viewYawAfter;
   private float viewPitchAfter;
   private boolean viewKnown;
   private int turnedTick = Integer.MIN_VALUE;
   private C_74425583 target;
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
   private C_74425583 aimPointTarget;
   private C_94584382 aimPointCached;

   public Recovered_22(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("F9N/SId4rV0s6AX6BvBH7mNx", 1771862356),
         S.d("SoHoKlLsuRGmPZTCE3g=", -1971674069),
         false,
         S.d("WjWXYvw63e2zubl4GgmVurV9C8vXjeFNYGOT5AeQXS9MsfRw5Im/o2A5jV3t7OIhRchaNGQXJpnx376NMAic2BER8w3wC5vH", -1822994007)
      );
      this.mode = var1.get(
         S.d("LRpJgx3MSk6t61szRIhG20px", 1483926746),
         S.d("6Z5daaP2uBs=", -389166114),
         S.d("12Ruzjl+ApNdd0Q5Sfw=", 1513037402),
         S.d(
            "7V5i7AL8XJhgcRluAcipFfV7aw6ez7rfWR9fXXPcTp+C1VhjuLzhVgj7OiUhHafTfWtBb0UohrAMjcbBJZ9Fja8J0jiUH47vAQDqy8FeAseweEpQeGs6P8qf/d+1tNoR8yv11xUcbBLItkZ5fO8LO0cwrjNuIySaVSiv64l/K6ramQRoIqUqeAtE4tQEDli6MKea2FRE01c8eyAr0SX4DchOkN1OFL4i+QgySo0L9xKoZhguuvhuquIUZmNWg4/IaniRnh2LkKV9noK5mABj5lgO8G1ZlN92oSl+q5L+AyrcupQ/Af78BZ8An07XKMGiUMKn1Iuj9wJhnAW8fyd59RgOiAwM2eAUzck=",
            -1915168054
         ),
         new String[]{S.d("gN9YwXlWoFwwsiuV8I8=", -2014301058), S.d("0OjUx55U+LXerEoO", -2086897126), S.d("0MAlYt0FNGGL5S0g", 403234650)}
      );
      if (S.d("8snzO+p2nKQRLk+A", 848628220).equals(this.mode.getString())) {
         this.mode.set(S.d("CWQ9KD2DwgP0mOaNQwI=", 966055627));
      }

      this.prediction = var1.get(
         S.d("i5JmuBZmsLvG1oeSt38uTBzl", 1845675628),
         S.d("sZk48SIEEnrkUulkbZYj5Q8Hrks=", 672752679),
         50,
         S.d(
            "F0FoNycfsfajGp6+7BdxTriG3nzQDvB0VF/JBdu2LchlqMVMCAL4yH6KSlxG/K8TWTT6RZW2ga9w+WjihvBADtndg1/b1/+2dln/AsgBU/61hEwiXZeMPl6GMM9LEmfIUvucDZ5p7EFWtg==",
            -647853509
         ),
         0,
         100
      );
      this.range = var1.get(
         S.d("2inAacFeA9bQeUvyajqx6mV2", 617255696),
         S.d("ykkey36T3+TdEw==", 649080386),
         4.0,
         S.d("5cQ9CaD3YQRexK6GnKwd7hLajXB+7FEetSRD/QtGsF4vb8xvTmpGU9Xy6nKztnAE1uo9EvJa6uU1OQ==", 1673573830),
         3.0,
         6.0
      );
      this.fov = var1.get(
         S.d("hGZkfPjNBGRjWRSF6pQcCXvT", -2100064410),
         S.d("fVQBCTpJ", -102582671),
         90,
         S.d("9kb20Hw51p5VH/KlPZHaUea299JjZTfihSbrM7/KgYAz85FnNqvy2D4taSjX0+6bfYbIhAE8ioHJq++vspTZ6GbU3TRS6DDUbMNRAmxi1KvgQkOnCkJsqQ==", 510667349),
         0,
         360
      );
      this.speed = var1.get(
         S.d("WUqanBGqo3hv+bZf6DFb2B/+", -405119440),
         S.d("NcTy8yypAVIgPg==", 1851611682),
         5,
         S.d(
            "r/5ERGAYy5H5OgPn2fGi6+Zmui+yw3xT/pOk61SWFi4YOlw01kUvSjmma6pHst1WeGrtdbjlAN97tDalrNSuN31+OZLajyqhIncTjgvyGe0vKmi5H1kTAfEG4zhHM/U4uIVid1CZ9mIoQixsKOD/Y5fa3u77+uQR",
            530062330
         ),
         1,
         30
      );
      this.lockOnVertical = var1.get(
         S.d("Z/mFHIJ8KBtkbLGOLL9jZdxA", -1626984658),
         S.d("Lw5flahwFkRQLa3MP+vap3ZajEIeGsGNT5SvFMmLtIo=", -91211637),
         false,
         S.d("dzqxE5POYlqqdgEVi+3TpHaS+y2QbY6USEII5M8zxuIQDyNs+Q94WHkGKwp0Yd0AGAKDzZSaX7WrQOhh", 1679398398)
      );
      this.requireMouseMoved = var1.get(
         S.d("+somk+aLoCOiVzWIPyPan2G5", -701982217),
         S.d("eWUiaXFq80Fn9qz8ccj+WBQn92wmAK1/fhVWFQmLTvVTW9M3rKg=", 917156332),
         false,
         S.d(
            "PMTZq4gBOBChVnpbW9hFz/R/sY0r0yCVPJ2b9qT1IQShWm4jqMXSQLm+aEv57mH/hnhxbDD4ILZh6p7hFz+q8fKHDPwvSnJx9c1lC84CHf64wL01worwObyWSHeXRpPM+03cXjwIADWyTz9wPOUY0Ag5Y7fwqT5uaZ4=",
            2123206811
         )
      );
      this.disableOnBlockBreak = var1.get(
         S.d("ZOxvFXA4e7RleyE39yMUcgK7", 1186788824),
         S.d("RDJWARNmUF2fn2eL+pZtosR0UuMOdp1nJ53ufS2t7Yms9YmhCZvEOd7v+wE=", -771264382),
         true,
         S.d("FJsluMncnEUNRZGB0Erl8qP27x3TH95bptHX6ot1t/cdQO9BewOzlfaXeJPwphtTy6qTiI9+dA/Ma8R7JKw=", 768423235)
      );
      if (this.speed.getInt(5) > 30) {
         this.speed.set(5);
      }

      this.randomization = var1.get(
         S.d("mKkdQAQIDDNxsqXYtDXPo9V5", -436189833),
         S.d("l4qmsJPoKxQiXAGE7SQvf/PCqgJIm6xCw30=", -1506758018),
         50,
         S.d("mMRiNEHek7HCJ4qUIdckNRk0waYe81kv6Pmc1tfwAnP3OQwC7oBX7w4t/syC9cZl0urLmlxnhx9QVBwrIfyhDNrc/aLjLF4eWSXdqBPJfj0=", -2043703972),
         0,
         100
      );
      this.sort = var1.get(
         S.d("VOHyxHLiH9V6nQL6KudhzGba", 1954259656),
         S.d("4cKFHYHWVPo=", 1685906303),
         S.d("0KMWYNZa47vv18xFdkcdmg==", 1911738263),
         S.d(
            "KQ4j7i2CqSDBbNYtXopqC0psPbX68yWT7ybLjzIMiXCxM5bY+fbGJO0DEww3Gawq2zH7fFTm8jojHLs6l+F0sbIFN/qIp0Sogi+NENJmf9/OcNW0MH5r2iVQswtDdYMz3OYd1vdzJ4UJYJ0jPK0//hwIGy78yzv0WVHgJjv+zEDgNhCxUL9+6eQceQ0rYZon2cCgz4j7oLOpkpXX3F06zbbAijw4/fwPaY/4pThY7viTkuPDJwE0cT04qZF2vhto64TLDmeY44X6Hf+1EBv8pfbvpoxldLeiL1J2z0hD+AsPU3rNiVjMGts4iOCWzF2+Y2LGY6A2diWykKtaKQi4K43n1QzPA/j6rnOZ6QgRdC56I8UevmBTKAFGseyO0or4zepysoHZxl5kvndV3mGlT41OeUeBmQ==",
            -818562816
         ),
         new String[]{
            S.d("IbEPn/bky5188C0dFQlVWQ==", -1274055573),
            S.d("qBDpGF4xjuBntIpD", -961156723),
            S.d("kXJ2lDZK", 1580944068),
            S.d("kfTO0I/nFFsJ++uCOgt4dat5", 430440693)
         }
      );
      this.switchMode = var1.get(
         S.d("5hUHwQ8vxqaf9/qVisFHjSVy", 1019572803),
         S.d("XzRDFN3foWYmMueV", -649745046),
         S.d("i6yddvkHvb0ckg==", 1042454785),
         S.d(
            "uvirEk9vLDt2L1eVPQy79bF4ux84rfsZCqGAl60bQ4jEegL0lJHCwpZbrKL6Ax0GLWXCSh8xbtB+S0AQEJFr+kYBKn3i7X4V1NmJxk110fQ12tsFW2554q4oCG0Q1+KBRoMca0wMc5Lk3PSHYVpR15+W7PujsJ+9a+g8iDzp+xc5bgCUOaAbfiFG9Abb+8nt7bjqW0uCS0RIwQrZvFoRVxpQ/mgZ+5/hLZb6thVitg7CaK1ZEtjqCRZrXQzMG2opBIHKALC1",
            -1454836893
         ),
         new String[]{S.d("XSuidGPDp9WM4g==", -705886063), S.d("ijbVmp4hT7uCJDlhrTczblGb", 1473090434)}
      );
      this.switchDelay = var1.get(
         S.d("Wli0MZpZ9smxLGHR7cm6e4FY", 1374164561),
         S.d("D4mxoMMVISu0SI+ulOIYnM6C0ek1sF+l", 1485471721),
         300,
         S.d("5iGO6/cUoFltsTo+B4Fw0SsbM/ObfPgDqITact6Vt8Du7EX+N7IVw8yM5u5uIUPXcdv7XD6KRSqqiXatYIg=", -962037250),
         0,
         2000
      );
      this.multipointH = var1.get(
         S.d("Sb9vDpYx5OaSkRVPKPqHscqB", -1566274085),
         S.d("klNlF7rrWPrnDgNtmMkbY03NhkQ=", 155011994),
         60,
         S.d(
            "jDMNFRP2OP2l2bNAKHimQDBUBHweRMbmWWH05e4LGduP/pVwcDwkKSRzIn1xplv+j0QCXQFlrmM0RIhqKylFdeyMnm+6JbjefUxj/WToyo4ufDct5D2K1GS/eGGMNx30D71A0X+SuC9b8Yx2u5zI5jPbxd4L2A==",
            429232557
         ),
         0,
         100
      );
      this.multipointV = var1.get(
         S.d("9TBKObhPErIgNFcDPIKFcxox", -49843673),
         S.d("UOlRZ+2GtmdlwU2VKqxFy6MnPB0ZIq5mwyn2vfud2AdA4Q==", -830859709),
         70,
         S.d("WFX2AbxMedoalHeWFHFTpUsWbzeCW0hepCDEscOyypYtz9wU3gjSkuOkzLELLQS2BZg/D5L/VRqJh0M5RhmkN6BZVv147LErq/DMiqR/2o0=", -664457523),
         0,
         100
      );
      this.holdingWeapon = var1.get(
         S.d("F5WdooI09DKDVXo36d/c4t1G", 560510644),
         S.d("Lnawvdy2pKuA7o+xmqF34R/CeZm7CVei2nJXuA==", 232373339),
         true,
         S.d("IvtvDQLH9UAvRTx7mPIGbPk0z6mbHq4U2BIfwbezltlYIF7vjC4sjSw1qyBhdI03/nCbLvrZLF6QzvIPAH+pNhqYGe8drIpkliebc+HZk8eqpiAJe24T1VtR58s=", 1441929161)
      );
      this.requireLeftClick = var1.get(
         S.d("7pr4uttfC7LbaWK4sjePdJ6m", -1169899191),
         S.d("RPl5XKFktBBoQ5wdyn2jGmYRxgRC8B4I", -211195790),
         true,
         S.d("I+KsctJ6RbFfb6BJ+Sq5KFUiW1Buncxy7kh9XSvWKEfNLuDvfmSPGSKmekRN7IUvHP0U6erDVR4b2s4iQqw=", -382721374)
      );
      this.ignoreTeammates = var1.get(
         S.d("17zg7OFtcNW5dCkKJm4r49wR", -862880915),
         S.d("iSQpJgJyI3v9KTsbfliqQYLuimi9TXNtnM8lxv4Gq/0=", -1284198271),
         true,
         S.d("tETm94gT5dLzfeFcLFloG3nnIlnQW/16WPZl9nGi6RQL9eFlZV3nRPXO", 1432930724)
      );
      this.behindWall = var1.get(
         S.d("yGiKaVFunBtbhAYC/DvYkoco", -631391999),
         S.d("sORIyKek+MyTMC4xxDupaGkCpjDbhQ==", 1671056410),
         S.d("ffKyTVJbfy9WLV6IqJZ0Td8xApvp7kaSvCMpdg==", -382083877),
         S.d(
            "OSxrSyIY9WEh3CmAC/9YgeEuOxSSCW1f/5RCE5XkQr3MZzxahxDGXLNkYJeNEaHg084VrhU51F3GXU95bIDNvCA3xTX7gs/MIxj4jxAsa+17XnS/7K+6kOyOOhjCzFFMaWRQ39qce9ETM95KKrxHhMkzY1E1OZXFRzCw3PUlUJDyoQ7uWcAf18cSr9Q08efrNGDjY3E8cS/s0QTHaFNBvzflOp1MWMHblEiwVljWxRU=",
            1926622558
         ),
         new String[]{S.d("GCYXyw==", -1901324035), S.d("MZ4DUmgd", 133277140), S.d("VLjPI4HkrVpK+Fzzmdz+33yCMZsmMo3q1K5Y3A==", -1924863269)}
      );
      this.silverfish = var1.get(
         S.d("OcYswpnN8DeHGb2tzr7ECuco", 1592064863),
         S.d("sD7QSEiIv+e3jvwlbhOa3L7TVZA=", 1659228),
         false,
         S.d(
            "U1fZtAz5Hdow7eYIAdVwiZd8JEQvXNfvXCEG4HZ+9AMpaZ+6mHRkNzvts4xlw4BzV1U5991WrBxH4QgqHDi7G/S01tG3wWF1veJmMmK9f67JbjfruwfHSiigg0/hYn0CH6AvF3vjYiakJAPdz4CGBPIFpQAHfm7yW0+jrMRpx5kpRoCkeoftHgARfDXNTkvYCuyZsg==",
            -82254803
         )
      );
      this.ironGolem = var1.get(
         S.d("k6dM9btQU/KVLCxJjMF8NLqj", 1249329792),
         S.d("SiDZ4cR0fkskP7cXFUTgHdGaDs7ohg==", -1978415700),
         false,
         S.d(
            "fq5JI0OlHCZJ7/tcs2fTbPkkgPnB4wUWNH7wXeF7+mVhnyyPl4kbeLGCOxUjzgSQp3rCS5xNKrByKsJo5kdagDs3pbnZLYWPr/pOtpVh3IeaTVKTjuB4l+G8NTjOsrbSfZCJStq0MQ0+8o+xwud1yZUIrgBGGE4YazQXFlQkBUc6RKOXzG3jdPqQEmX4r8boorQCpPtkAEUTtaN7tNjdSsbM4TowVg==",
            -643920334
         )
      );
      ConfigCategory var2 = var1.getCategory(S.d("k0RFMtXEkaTWDczztrcMa2dX", 1541850109));
      var2.remove(S.d("Uw2imaRPOQJRdjfFq4avhIgn8k035hvuqNld60oJwXl1cKCr", -101834514));
      var2.remove(S.d("NxYYRRCIYUh40/tz3RqEeKSe8zVUZ5gS3+XMKgVez18=", 1156162395));
      var2.remove(S.d("QDtt+vHptc9DBfndtJA=", 350928155));
   }

   public static boolean hasTarget() {
      return instance != null && instance.enabled.getBoolean() && instance.target != null;
   }

   public static C_40996800 target() {
      return hasTarget() && instance.target instanceof C_40996800 ? (C_40996800)instance.target : null;
   }

   public static C_74425583 targetEntity() {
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
      Minecraft var2 = Minecraft.m_20213497();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.f_28396371) {
         this.update(var2);
      }
   }

   private void update(Minecraft var1) {
      if (this.updatedTick != this.tickCount) {
         this.updatedTick = this.tickCount;
         if (this.enabled.getBoolean() && var1.f_26407825 != null && var1.f_28396371 != null && var1.f_70816363 == null) {
            C_57778754 var2 = var1.f_28396371;
            double var3 = this.range.getDouble(4.0);
            boolean var5 = Mouse.isButtonDown(0);
            if (this.requireLeftClick.getBoolean()) {
               if (!var5) {
                  this.graceTicks = 1 + this.rng.nextInt(2);
                  this.clear();
                  return;
               }

               String var6 = this.mode.getString();
               if (this.graceTicks > 0 && S.d("N/DOlBm4P9wdwvd4y5E=", 1698982993).equals(var6)) {
                  this.graceTicks--;
                  this.clear();
                  return;
               }
            }

            if (this.disableOnBlockBreak.getBoolean() && var5 && var1.f_81460813 != null && var1.f_81460813.f_92820457 == C_25850426.f_13890456) {
               this.clear();
            } else if (this.holdingWeapon.getBoolean() && !holdingWeapon(var2)) {
               this.clear();
            } else {
               this.target = this.selectTarget(var1, var2, var3);
               if (this.target != null && S.d("88rAqzuDiJtrm2hr", 142254156).equals(this.mode.getString())) {
                  RotationManager var20 = RotationManager.get();
                  if (var20.sentBy(this)) {
                     this.ownYaw = var20.getSentYaw();
                     this.ownPitch = var20.getSentPitch();
                     this.ownTick = this.tickCount;
                  }

                  boolean var7 = this.tickCount - this.ownTick <= 2 && e.sentLastTick();
                  float var8 = var7 ? this.ownYaw : var20.getSentYaw();
                  float var9 = var7 ? this.ownPitch : var20.getSentPitch();
                  C_94584382 var10 = var2.m_53162711(1.0F);
                  C_94584382 var11 = this.bestAimPoint(var1, var2, this.target);
                  float[] var12 = anglesTo(var10, var11);
                  var12[1] = holdPitch(var10, this.target, var11, var9, var12[1]);
                  float[] var13 = this.manualDelta(var2);
                  float var14 = var2.f_80130373 + C_45510667.m_83449261(var12[0] - var2.f_80130373);
                  float var15 = var8 + C_45510667.m_08389758(var14 - var8, -170.0F, 170.0F);
                  float[] var16 = this.stepRotation(var8, var9, var15, var12[1], var13[0], var13[1]);
                  float var17 = var1.f_58088711.f_92231362;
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
      Recovered_22 var1 = instance;
      if (var1 != null
         && var1.enabled.getBoolean()
         && var1.target != null
         && var0.f_28396371 != null
         && var0.f_26407825 != null
         && var0.f_70816363 == null
         && !S.d("+DPzYEU95LUYBMms", -916872017).equals(var1.mode.getString())) {
         C_57778754 var2 = var0.f_28396371;
         if (var2.f_41909716 != var1.turnedTick) {
            var1.turnedTick = var2.f_41909716;
            C_94584382 var3 = var2.m_53162711(1.0F);
            C_94584382 var4 = var1.bestAimPoint(var0, var2, var1.target);
            float[] var5 = anglesTo(var3, var4);
            var5[1] = holdPitch(var3, var1.target, var4, var2.f_03549461, var5[1]);
            float[] var6 = var1.manualDelta(var2);
            float[] var7 = var1.stepRotation(var2.f_80130373, var2.f_03549461, var5[0], var5[1], var6[0], var6[1]);
            float var8 = var0.f_58088711.f_92231362;
            var2.f_80130373 = quantize(var7[0], var2.f_80130373, var8, true);
            var2.f_03549461 = clampPitch(quantize(var7[1], var2.f_03549461, var8, false));
            var1.noteView(var2);
         }
      }
   }

   private static float holdPitch(C_94584382 var0, C_74425583 var1, C_94584382 var2, float var3, float var4) {
      double var5 = var2.f_96140729 - var0.f_96140729;
      double var7 = var2.f_88390642 - var0.f_88390642;
      double var9 = Math.sqrt(var5 * var5 + var7 * var7);
      if (var9 < 0.5) {
         return var4;
      }

      C_82690114 var11 = var1.m_41837471();
      float var12 = (float)(-Math.toDegrees(Math.atan2(var11.f_98553650 - 0.15 - var0.f_95060918, var9)));
      float var13 = (float)(-Math.toDegrees(Math.atan2(var11.f_80314167 + 0.15 - var0.f_95060918, var9)));
      return var3 >= var12 && var3 <= var13 ? var3 : var4;
   }

   private float[] manualDelta(C_57778754 var1) {
      return !this.viewKnown
         ? new float[]{0.0F, 0.0F}
         : new float[]{C_45510667.m_83449261(var1.f_80130373 - this.viewYawAfter), var1.f_03549461 - this.viewPitchAfter};
   }

   private void noteView(C_57778754 var1) {
      this.viewYawAfter = var1.f_80130373;
      this.viewPitchAfter = var1.f_03549461;
      this.viewKnown = true;
   }

   private void clear() {
      this.target = null;
      this.viewKnown = false;
   }

   private static boolean holdingWeapon(C_57778754 var0) {
      C_88708284 var1 = var0.m_68650840();
      return Weapons.isWeapon(var1);
   }

   public static boolean isSteering() {
      return silentApplied;
   }

   public static void beforeMouseOver(Minecraft var0) {
      if (!silentApplied) {
         Recovered_22 var1 = instance;
         if (var1 != null && var0.f_28396371 != null && var0.f_26407825 != null) {
            if (var1.target == null && Mouse.isButtonDown(0)) {
               var1.updatedTick = -1;
            }

            var1.update(var0);
            if (var1.target != null && var1.enabled.getBoolean() && S.d("O66v+Lx+ePIQreBI", -1905479228).equals(var1.mode.getString())) {
               C_57778754 var2 = var0.f_28396371;
               if (!(var2.m_22973163(var1.target) > var1.range.getDouble(4.0) + 0.5)) {
                  RotationManager var3 = RotationManager.get();
                  boolean var4 = var3.isOwner(var1);
                  float var5 = var4 ? var3.getYaw() : var3.getSentYaw();
                  float var6 = clampPitch(var4 ? var3.getPitch() : var3.getSentPitch());
                  savedYaw = var2.f_80130373;
                  savedPitch = var2.f_03549461;
                  savedPrevYaw = var2.f_74900774;
                  savedPrevPitch = var2.f_45219594;
                  var2.f_80130373 = var5;
                  var2.f_74900774 = var5;
                  var2.f_03549461 = var6;
                  var2.f_45219594 = var6;
                  silentApplied = true;
               }
            }
         }
      }
   }

   public static void afterMouseOver(Minecraft var0) {
      if (silentApplied && var0.f_28396371 != null) {
         var0.f_28396371.f_80130373 = savedYaw;
         var0.f_28396371.f_03549461 = savedPitch;
         var0.f_28396371.f_74900774 = savedPrevYaw;
         var0.f_28396371.f_45219594 = savedPrevPitch;
         silentApplied = false;
      }
   }

   public static boolean handleSilentClick(Minecraft var0) {
      return false;
   }

   private float[] stepRotation(float var1, float var2, float var3, float var4, float var5, float var6) {
      String var7 = this.mode.getString();
      boolean var8 = S.d("QwnLEL8CzVtBcm7U", -1258450269).equals(var7);
      float var9 = this.randomization.getInt(50) / 100.0F;
      float var10 = C_45510667.m_83449261(var3 - var1);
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
         if (S.d("PZH3GAL4nfG2c9fY", 364370415).equals(var7)) {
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
      float var4 = var3 ? var1 + C_45510667.m_83449261(var0 - var1) : var0;
      float var5 = var2 * 0.6F + 0.2F;
      double var6 = var5 * var5 * var5 * 1.2;
      return var6 <= 0.0 ? var4 : var1 + (float)(Math.round((var4 - var1) / var6) * var6);
   }

   private static float clampPitch(float var0) {
      return C_45510667.m_08389758(var0, -90.0F, 90.0F);
   }

   private C_74425583 selectTarget(Minecraft var1, C_57778754 var2, double var3) {
      ArrayList var5 = new ArrayList();
      Object var6 = null;
      double var7 = Double.MAX_VALUE;

      for (Object var10 : var1.f_26407825.f_51003174) {
         C_40996800 var11 = (C_40996800)var10;
         if (this.valid(var1, var2, var11, var3)) {
            double var12 = var2.m_22973163(var11);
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
         for (Object var16 : var1.f_26407825.f_97717459) {
            if (this.silverfish.getBoolean() && var16 instanceof C_15290080 || this.ironGolem.getBoolean() && var16 instanceof C_30578826) {
               C_74425583 var19 = (C_74425583)var16;
               if (this.valid(var1, var2, var19, var3)) {
                  double var22 = var2.m_22973163(var19);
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

         return (C_74425583)var6;
      } else {
         boolean var15 = this.target != null && var5.contains(this.target);
         if (S.d("mkFON98uzArikW7P5NxxUuGy", -1962183579).equals(this.switchMode.getString())) {
            if (var15 && this.hurtableNow(var1, this.target)) {
               return this.target;
            }

            ArrayList var18 = new ArrayList();

            for (C_74425583 var23 : var5) {
               if (this.hurtableNow(var1, var23)) {
                  var18.add(var23);
               }
            }

            if (!var18.isEmpty()) {
               C_74425583 var21 = this.sortBest(var1, var2, var18);
               if (var21 != this.target) {
                  this.lockedAt = System.currentTimeMillis();
               }

               return var21;
            } else {
               return var15 ? this.target : this.sortBest(var1, var2, var5);
            }
         } else {
            C_74425583 var17 = this.sortBest(var1, var2, var5);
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

   private static boolean inReach(C_57778754 var0, C_74425583 var1) {
      C_82690114 var2 = var1.m_41837471();
      C_94584382 var3 = var0.m_53162711(1.0F);
      double var4 = clamp(var3.f_96140729, var2.f_87518512, var2.f_89130367) - var3.f_96140729;
      double var6 = clamp(var3.f_95060918, var2.f_80314167, var2.f_98553650) - var3.f_95060918;
      double var8 = clamp(var3.f_88390642, var2.f_85940458, var2.f_24562106) - var3.f_88390642;
      return var4 * var4 + var6 * var6 + var8 * var8 <= 9.0;
   }

   private boolean hurtableNow(Minecraft var1, C_74425583 var2) {
      return var2.f_51635995 * 50.0 - pingMs(var1) - 50.0 <= 0.0;
   }

   private static double pingMs(Minecraft var0) {
      if (var0.m_55181026() != null && var0.f_28396371 != null) {
         C_97147141 var1 = var0.m_55181026().m_00890679(var0.f_28396371.m_90846921());
         return var1 != null && var1.m_77971615() >= 0 ? Math.min(1000.0, var1.m_77971615()) : 0.0;
      } else {
         return 0.0;
      }
   }

   private boolean valid(Minecraft var1, C_57778754 var2, C_74425583 var3, double var4) {
      if (var3 != null && var3 != var2 && !var3.f_42219270 && !(var3.m_09697920() <= 0.0F)) {
         if (var3 instanceof C_40996800) {
            if (Bots.isBot(var1, (C_40996800)var3)) {
               return false;
            }

            if (this.ignoreTeammates.getBoolean() && Teams.isTeammate(var1, (C_40996800)var3)) {
               return false;
            }
         } else if (!Teams.isEnemyMob(var1, var3)) {
            return false;
         }

         if (var2.m_22973163(var3) > var4) {
            return false;
         } else {
            float[] var6 = anglesTo(var2.m_53162711(1.0F), bodyPoint(var2, var3, var3.f_78826675, var3.f_31030949, var3.f_97691941));
            if (Math.abs(C_45510667.m_83449261(var6[0] - var2.f_80130373)) > this.fov.getInt(90) / 2.0F) {
               return false;
            } else {
               String var7 = this.behindWall.getString();
               if (S.d("Jjk2uw==", 1077710512).equals(var7)) {
                  return true;
               } else {
                  return S.d("ibHwUfD7", -1577963957).equals(var7)
                     ? clearLine(var1, var2.m_53162711(1.0F), this.multipoint(var2, var3, var3.f_78826675, var3.f_31030949, var3.f_97691941))
                     : nearestVisiblePoint(var1, var2, var3, var3.f_78826675, var3.f_31030949, var3.f_97691941) != null;
               }
            }
         }
      } else {
         return false;
      }
   }

   private C_74425583 sortBest(Minecraft var1, C_57778754 var2, List<C_74425583> var3) {
      String var4 = this.sort.getString();
      C_74425583 var5 = null;
      double var6 = Double.MAX_VALUE;
      double var8 = Double.MAX_VALUE;

      for (C_74425583 var11 : var3) {
         double var12 = var2.m_22973163(var11);
         double var14;
         if (S.d("W8JWkbIfHFvRwkxX", 1432258231).equals(var4)) {
            var14 = var11.m_09697920();
         } else if (S.d("r1KVkrXH", 1581283917).equals(var4)) {
            float[] var16 = anglesTo(var2.m_53162711(1.0F), bodyPoint(var2, var11, var11.f_78826675, var11.f_31030949, var11.f_97691941));
            var14 = Math.abs(C_45510667.m_83449261(var16[0] - var2.f_80130373));
         } else if (S.d("IkwIvNDe/hoS2gPiDtb7CPe1", -416516551).equals(var4)) {
            var14 = var11.f_02385719;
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

   private C_94584382 bestAimPoint(Minecraft var1, C_57778754 var2, C_74425583 var3) {
      int var4 = var2.f_41909716;
      if (var4 == this.aimPointTick && var3 == this.aimPointTarget && this.aimPointCached != null) {
         return this.aimPointCached;
      }

      C_94584382 var5 = this.computeAimPoint(var1, var2, var3);
      this.aimPointTick = var4;
      this.aimPointTarget = var3;
      this.aimPointCached = var5;
      return var5;
   }

   private C_94584382 computeAimPoint(Minecraft var1, C_57778754 var2, C_74425583 var3) {
      double var4 = this.prediction.getInt(50) / 100.0;
      double var6 = var3.f_78826675 + (var3.f_16319839 / 32.0 - var3.f_78826675) * var4;
      double var8 = var3.f_31030949 + (var3.f_59722398 / 32.0 - var3.f_31030949) * var4;
      double var10 = var3.f_97691941 + (var3.f_79826809 / 32.0 - var3.f_97691941) * var4;
      C_94584382 var12 = this.multipoint(var2, var3, var6, var8, var10);
      String var13 = this.behindWall.getString();
      if (S.d("SdoJgw==", 720072501).equals(var13) || S.d("rHS8ISmm", 461881785).equals(var13)) {
         return var12;
      }

      if (clearLine(var1, var2.m_53162711(1.0F), var12)) {
         return var12;
      }

      C_94584382 var14 = nearestVisiblePoint(var1, var2, var3, var6, var8, var10);
      return var14 != null ? var14 : var12;
   }

   private static C_94584382 nearestVisiblePoint(Minecraft var0, C_57778754 var1, C_74425583 var2, double var3, double var5, double var7) {
      C_94584382 var9 = var1.m_53162711(1.0F);
      double var10 = var2.f_89295741 * 0.5;
      double[] var12 = new double[]{var3 - var10, var3, var3 + var10};
      double[] var13 = new double[]{var5 + 0.1, var5 + var2.f_80245663 * 0.5, var5 + var2.f_80245663 - 0.1};
      double[] var14 = new double[]{var7 - var10, var7, var7 + var10};
      C_94584382 var15 = null;
      double var16 = Double.MAX_VALUE;

      for (double var21 : var12) {
         for (double var26 : var13) {
            for (double var31 : var14) {
               C_94584382 var33 = new C_94584382(var21, var26, var31);
               if (clearLine(var0, var9, var33)) {
                  double var34 = var9.m_07468360(var33);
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

   private static boolean clearLine(Minecraft var0, C_94584382 var1, C_94584382 var2) {
      return var0.f_26407825.m_39818017(var1, var2, false, true, false) == null;
   }

   private C_94584382 multipoint(C_57778754 var1, C_74425583 var2, double var3, double var5, double var7) {
      C_94584382 var9 = var1.m_53162711(1.0F);
      double var10 = var2.f_89295741 * 0.5;
      double var12 = clamp(var9.f_96140729, var3 - var10, var3 + var10);
      double var14 = clamp(var9.f_88390642, var7 - var10, var7 + var10);
      double var16 = clamp(var9.f_95060918, var5 + 0.1, var5 + var2.f_80245663 - 0.1);
      double var18 = this.multipointH.getInt(60) / 100.0;
      double var20 = this.multipointV.getInt(70) / 100.0;
      double var22 = var9.m_74339345(new C_94584382(var12, var16, var14));
      if (var22 < 3.5) {
         var18 *= var22 / 3.5;
      }

      double var24 = var5 + var2.m_75246573();
      double var26 = var3 + (var12 - var3) * var18;
      double var28 = var7 + (var14 - var7) * var18;
      double var30 = var24 + (var16 - var24) * var20;
      double var32 = this.randomization.getInt(50) / 100.0 * 0.25 * (var22 < 3.5 ? 0.1 + 0.9 * var22 / 3.5 : 1.0);
      return new C_94584382(var26 + this.noiseX.sample() * var32, var30 + this.noiseY.sample() * var32, var28 + this.noiseZ.sample() * var32);
   }

   private static C_94584382 bodyPoint(C_57778754 var0, C_74425583 var1, double var2, double var4, double var6) {
      double var8 = var0.f_31030949 + var0.m_75246573();
      double var10 = Math.max(var4 + 0.1, Math.min(var8, var4 + var1.f_80245663 - 0.1));
      return new C_94584382(var2, var10, var6);
   }

   private static double clamp(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : (var0 > var4 ? var4 : var0);
   }

   private static float[] anglesTo(C_94584382 var0, C_94584382 var1) {
      double var2 = var1.f_96140729 - var0.f_96140729;
      double var4 = var1.f_95060918 - var0.f_95060918;
      double var6 = var1.f_88390642 - var0.f_88390642;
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
