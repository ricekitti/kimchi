package com.snowy.z;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.snowy.auth.S;
import com.snowy.auth.SnowyName;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.inject.SnowyHooks;
import com.snowy.util.GameAccess;
import com.snowy.util.Uninject;
import java.awt.image.BufferedImage;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_06682593;
import net.minecraft.unmapped.C_15815210;
import net.minecraft.unmapped.C_16155876;
import net.minecraft.unmapped.C_19880201;
import net.minecraft.unmapped.C_22168528;
import net.minecraft.unmapped.C_23527099;
import net.minecraft.unmapped.C_32232284;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_34859172;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_45510667;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_63022874;
import net.minecraft.unmapped.C_64041439;
import net.minecraft.unmapped.C_82690114;
import net.minecraft.unmapped.C_90849090;
import net.minecraft.unmapped.C_94584382;
import net.minecraft.unmapped.C_94760802;
import org.lwjgl.opengl.GL11;

public final class Recovered_1b {
   public static final String CAT = S.d("1wA74PtUlB5xv+CG+XZZ9/92", 1793693519);
   public static final String HALO = S.d("WemEX4zj/L8=", 1880306245);
   public static final String WINGS = S.d("YRy+LkZMOCf0wguP9d17zvt+gvxc7Q==", -1136589909);
   public static final String EARS = S.d("HPPf9cP5dEMPRlnvzdPm1g==", 793061214);
   public static final String PET = S.d("lGeYZmDk", -1141962529);
   public static final String CAPE = S.d("gyR5bloqrSM=", 1545229897);
   private static final String[] DEFAULT_CAPES = new String[]{
      S.d(
         "+CsxcoWwGtGx5IGjHUPoXGb7dG18W7x9v7tu2whxP7Z2oliIRub2ckYGMYzeYj+zEsr+f5RKjTuk9A7nKnjbVkrpTAUo0OwJY7d4Rh6wCsBAwAgQCbOtClc+kc7MnsBcc1kYbjYsroSfB9bXA0OHnLeEpATr8i1lri+7IWxeisZ9eEQ7AQ3spBAcuPX0Fi/rhNjyy30hJLR8d9uy+/QyomtDTdi9GENTL8ywGx73L+fVwX9TAjuN3oteNMI1WBHhNCO6D7GPSI3ENK4x4U1thgBRgyjY7vlEWKdJ48wcUTr/83Jpu9ry3Q==",
         -714132409
      ),
      S.d(
         "SvtEexjMkSoheKlvxcg8RQth262bPMmlXUZ5t923Pfk+jWEtQ8PwwnQUO8fxMBysaU9BYqieFk/dA8lRKfjxHT5DtevZdakNCNa76FQhgTepFfs4Wh3EjmpDRTXD0sqETYed0v8WCwWpfgiMNDWPYUXxPlZzxMVNc3XkKIbjSJq5oKZxZA93q2cXfauCyIqL51rkpWgT+JiqsB8ImORiFa0x0kQHEpFk7JFmaaGA/TdeSoKxuFWgJa3fmjhMoQKfr3j0/gRd013JKp3qQmQtpr71RnCsS/OMdgLfUKPMvPP3dAAGfdOAIw==",
         -864810962
      ),
      S.d(
         "qZo13d+7qzC4tLI4a/eZFg+WONOnjSErIy0xJaKENzpshjq8IXVnZl0FSftFnBE6P2SP4ZgIxoPzSWQyNdOBrAk0eatu+kluyqjliucAFOdyjX5V0B88blrHFqxzkHxkY5NAzbqMNAbR9cQf+/ZAn3D5E6cXpGjCkgy1mSGNiuvHRMk3smnnCdeItm2D7gejJNLAfBj2Y2c0smXF9k94SP+SOD3WnGWCXdW5UIlCHl5JUgTvNtesmE3raxVXkT+XCEkOviNAypCnrlzDPP/xitlv0Nk8apYgNti3zrXl1p4pw8Ug1G0hiQ==",
         442878211
      ),
      S.d(
         "Xc/+ViHtMFMjXOASfjWcXTjkxH9F9Xn0OnErjgJjjJUwUgvxGLxyFWCz3aKaP+7LjKBVdvozxKDFwDQnKUlzWfYI9CPcz9rIP5C5nOKqjzMboY+KxISKJGU99uPiG7p9Q0TMwQI2AB1ewH9H4xAH0HbLzyiYadHwMJjX2YDrlvvxSlGU3/kgdR4eTDJfJKdLQA07Ep5pU9LBha3c0RKkJhrvshweBwgPzjBmq7Ju9Han64cY/9V09QCpozT9D3Re/K4Fi1iLU/MoNyUmYGiSFQPn7UWg7SUVmQXiwSaRruZCwy43D4wyuA==",
         422221024
      ),
      S.d(
         "8obygDS8TqB2HN6ZxP9RzCh4/6d21mKCZlkQAaL/I6ysEsTR6vcEtfxe9l+/lSY4tnJMcwv7jPbKwLLIQk/rLWUvU+kL36tAR5LGDUitQI1vfGHSdU0Jk0sdu1utYHj9BBj0/eeGXZyD5yexqcjnjhsb3N4b43PMzO7Y9QXMVPxKF6eQixQAkOkFVXx60AGP6VAUmcgRbbRqM/ta1mVkOd9PV0UTGiE/b4VEK9zPygXexcw/1Eqouc/bK5lyKXgqkabX5n1PfFDJxvNXnmzvoe7q4aUFPFlGSIPO7/LyX3OdUP021cmM/Q==",
         1493868964
      )
   };
   private final Property halo;
   private final Property haloColour;
   private final Property wings;
   private final Property wingColour;
   private final Property flap;
   private final Property ears;
   private final Property earColour;
   private final Property pet;
   private final Property petType;
   private final Property catBreed;
   private final Property bunnyBreed;
   private final Property bunnyEars;
   private final Property shoulder;
   private final Property cape;
   private final Property capeSource;
   private final Property capePresets;
   private final Property capePick;
   private boolean layerAdded;
   private static Recovered_1b instance;
   private final Map<String, Recovered_1b.CapeTex> capeTextures = new ConcurrentHashMap<>();
   private C_94760802 optifineCape;
   private final Recovered_2e.Part haloModel = Recovered_1a.halo();
   private final Recovered_2e.Part leftWing = Recovered_1a.wing(true);
   private final Recovered_2e.Part rightWing = Recovered_1a.wing(false);
   private final Recovered_2e.Part earsModel = Recovered_1a.catEars();
   private final Recovered_2e.Part catModel = Recovered_1a.cat();
   private final Recovered_2e.Part bunnyModel = Recovered_1a.bunny(false);
   private final Recovered_2e.Part lopBunnyModel = Recovered_1a.bunny(true);
   private static final Map<Recovered_2e.Part, float[]> MODEL_Y = new IdentityHashMap<>();
   private final Property followDistance;
   static final String LEFT_SHOULDER = S.d("cnxvA+kMVlbfnHqk1Ruazvq6YbbJsVg+YGc=", -1970351083);
   static final String RIGHT_SHOULDER = S.d("LyN0LEGFEi7f6CFob0zJGI4IiaBLs6jCDrFoQA==", -1883262686);
   static final String HEAD = S.d("TJGNh4yB0y0=", 219526934);
   public static final String FOLLOW = S.d("h3M1sAnbF3ftd7sP", -1628826582);
   private int syncTicks;
   public static String previewing;
   private float seconds;
   private long lastFrameNanos;
   private float flapPhase;
   private float flapWeight;
   private float glideWeight;
   private float foldWeight;
   private float wingSpread = 30.0F;
   private float wingLift;
   private static final float SLEEP_AFTER = 10.0F;
   private static final float HAPPY_EVERY = 30.0F;
   private static final float HAPPY_FOR = 2.0F;
   private float afk;
   private float sleep;
   private float happyLeft;
   private final Random random = new Random();
   private final Recovered_2e.Part zzzModel = Recovered_1a.zzz();
   private static final float GROUND_SCALE = 1.5F;
   private final Recovered_2e.Part walkingCatModel = Recovered_1a.walkingCat();
   private boolean placed;
   private C_64041439 placedIn;
   private double petX;
   private double petY;
   private double petZ;
   private double prevPetX;
   private double prevPetY;
   private double prevPetZ;
   private float petYaw;
   private float prevPetYaw;
   private boolean walking;
   private float walkPhase;
   private float prevWalkPhase;
   private boolean shadowOff;
   private double fallSpeed;
   private double petFloor = Double.NaN;
   private final ArrayDeque<double[]> trail = new ArrayDeque<>();
   private float moveYaw;

   public Recovered_1b(Configuration var1) {
      this.halo = var1.get(
         S.d("/irBGw63apz7Jvre/KV59UCI", 1356773755),
         S.d("y6C6xX5hpNc=", -2058885188),
         false,
         S.d("oJ3RD619u4CKh7JpEkYotc5Qjcz094wxvbz9AlQJfCp9vxi/wQh8d36Jo1BcHA==", -1707405674)
      );
      this.haloColour = var1.get(
         S.d("q3ROqAsxsf4oO/ZvJYLaNHoS", -1272456165),
         S.d("rwxhMDDHoRsTyyp5pavr2nmr/YyybQ==", 1823997682),
         S.d("AQ+93wuMidE=", -430077919),
         S.d("ND+/9pEYPHPbfiKYp8jZzMKwFvJnYzGwj7IGtHUBk21PW5XS51rU28jKcjfO5Hwf", -1750593245),
         Recovered_1a.HALO_COLOURS
      );
      this.wings = var1.get(
         S.d("ERu3KBZ1h5nPIXdbP31fU1t+", 519788251),
         S.d("tgV44BhtSo4wrCT4c2iHhfOCac1wRw==", -610079126),
         false,
         S.d("V/G4xPUtJcmGH+EnKa5WMzbdzw/u1JzxD11gMW2F8j+QHnlr9RI=", 2046083241)
      );
      this.wingColour = var1.get(
         S.d("ea/4cfbNSMIUJv09jfW/y8na", -478295186),
         S.d("KuuupaH02xNP9NXaQA5/6aZW0IkmMQ==", -1245563739),
         S.d("HFl2ebKd8nCW5Q==", 5333847),
         S.d("TaXTft2Su/anoa26rSzeyBNgkJ+B93m3wLjvcoHOfjveVxIxKIu0es9l99LmOy/a9FjubyIiEbg5wUizTgs=", 2111195267),
         Recovered_1a.WING_COLOURS
      );
      this.flap = var1.get(
         S.d("yKUuvIMfsUm1qHdpJIkt9Fo6", -89570392),
         S.d("0NsuKe+HP6o=", 856220542),
         true,
         S.d("0b0tJJZuQN51hNtg65FuqxPLaFujsok8T0kZhO7Uj+iPzc4Ve2YWyNMXR/uDh/11MVLeP46f+aOwIKQc", -1230224304)
      );
      this.ears = var1.get(
         S.d("SOX3+3J0hv00ruMwhavgHgkh", 336923961),
         S.d("C8z+Ur9oY0hOB0HdOiIlVA==", -1760393530),
         false,
         S.d("IdDfDTYErn9lR6mJYhyxAcD2JbviwRjjS63XmIjB7E2KweWtlJxaQ7ccJag=", 428062662)
      );
      this.earColour = var1.get(
         S.d("ABysKrsdPGB922BPC1Z8KkyQ", 1334708265),
         S.d("6ooDxr3efBgWk4hza8KHiBPdSos=", 192468022),
         S.d("4+lu9tQT3SRr0Q==", 802162108),
         S.d("4h2/UPyfUN5qC96ikZiESbF+mwJNKOwpXRia8E5EpjMvfIOfqScw6GIaHaVqyrsD8qhAVljPcso=", 1939493717),
         Recovered_1a.EAR_COLOURS
      );
      this.pet = var1.get(
         S.d("RFW/x7v/THKRw8jpFPcEGuIa", -1426589633),
         S.d("RzZBkOBP", -550309753),
         false,
         S.d("e+VJ2Vm2RZJAMypEstDsVdVvkyDwZo6pNzkNQlZyZJCMMTrfz0FKE1a4GOREsw==", -1122627094)
      );
      this.cape = var1.get(
         S.d("OI5c7WNUYyuM3Cb3epXvbjXV", -1121985824),
         S.d("KAKJdGUs2tk=", 732480533),
         false,
         S.d("f54sDfiKI13zLTo9TY5OLSfBQmh3+bd0EgzeIPkfiMggsvmGXoZvu1xcckMo6hFptopttZ9PNz1VIA4cPn52KfmrjWeLe9fOdpU=", 453120229)
      );
      this.capeSource = var1.get(
         S.d("sk48BSLypRXJrI0R5VGAIkw3", -365089578),
         S.d("Ma7T6zqS9FUGhjPE3n2quD1WEMQgW0tP", 1838063009),
         "",
         S.d(
            "q9rR2sk8pAk/2jP1r9S7gY7ptIlqdux9tGBwlfQ3pqKf8lvTE+act0+TMSyTEDEmdeH4ftZcKjnuQckVv6WtBfvze9aHIePx1Ut0SrFURmXbC1FI3agU0zvFxBYbk5equdiZ2bsWEVZCAPHSgmNwVzNVFT3oA6T4Di0=",
            -296732129
         )
      );
      this.capePresets = var1.get(
         S.d("VYEN0VEgniaCTv4llsffTPq7", -1883870734),
         S.d("MbzjOJnF+P4zQnuxNF0iNWSIa28lTGmU", 514924316),
         DEFAULT_CAPES,
         S.d(
            "vzhYL9b0eNiVIYApiKaK8IMKzurl+p+DIB1iOKIMGCAUvBN/3zLJrcqSn78VpT0LdSBBNjmrRe59YNUIjkcRdCPnGLaWF2jiUvstexaDbNA7d4jw4w+RixdVAXFkDZOz11z0DpttdOh4aS13Mpqu43gQ4OMoOnCqIPF1hH757lPiLbicgNqBe+Ol7EkA3We+",
            1432621879
         )
      );
      this.capePick = var1.get(
         S.d("R2JrMJq/kA6EjD3lztFBOJlq", -167429666),
         S.d("2zir6ANhOvHY9lkWnXQ60RVJ04HXzw==", -1151876925),
         "",
         S.d("H2EWwo4nnMKD9YINIFYA/UGAEStz60s+e93npJi0nTJe4KqEXAc233to/D/7OEQJFaXfdPUyWkav6w==", 759564962),
         new String[0]
      );
      this.refreshCapePicks();
      this.petType = var1.get(
         S.d("IIFqgZHCBilynxFUV0PbJXj8", -1817947190),
         S.d("XQCpppuHOa5Kjk+SJa89ZA==", -866110676),
         S.d("4WAXqWYh", -62711394),
         S.d(
            "wlVeKYuj2keH98r+2cN/O1mPwkPp/OVAs7xqnHtZS/x8N/f/vsnWs3tILIP4ZlRJvVXKCaciQUR2cr+NclqngRYVoAAMXmDyvxkpaeV4qq8fAWAimHT1yDAoo+Kwqqe7Z5UKlg==",
            -678433777
         ),
         new String[]{S.d("Kp6JWZHW", 257584754), S.d("9zbri/sU2JFSOA==", -420624680)}
      );
      this.catBreed = var1.get(
         S.d("eyKWuxCeICgFw5PfSi7tdWDr", 531500804),
         S.d("xkKSwt16USg2FH8pYt7yhs75", 732708733),
         S.d("yopBPfsDraYINZdc", 2120040921),
         S.d("gsbQykyeFkoL2BbS09BOFsq76dUrhjAXtCgTsO7CnuA=", 1389517941),
         Recovered_1a.CAT_BREEDS
      );
      this.bunnyBreed = var1.get(
         S.d("FCj4VIQruJrg3ZlSWfny3A76", 1717179633),
         S.d("UUFmrGE6T13O3QVP463DU88BWscvIw==", -1917535124),
         S.d("vbYF+9Z04SEpv7Z+0VbHkOH9l1e2KA==", 1559673630),
         S.d("8F8NRrTr/9EjBHyReLmjC430YyZSew5zTU66MjWMqqlSZOlWO4U=", 464568687),
         Recovered_1a.BUNNY_BREEDS
      );
      this.bunnyEars = var1.get(
         S.d("mIAJ846F2C5/rTTM5i/hiqPq", -2044580767),
         S.d("2p9Mujxd3qS8Jf3wRkQhY4Wqov4=", -1509073670),
         S.d("XVuoOZgb", 998612732),
         S.d(
            "yGjOWUl9Iph7cDzopje6d90ib/LIUkHPQTPiCEx1AiO26igPBVUIeqILdUCdcdBspDu+RLmDaIq+1fMEgf3Ud5O+hNN2tXMK5m2drYV5bALJ8Adzl0mqme0RnatNRHgNqoVbjefX",
            1500718430
         ),
         new String[]{S.d("e2yUvYKT", -1867396330), S.d("NTkY58wJzn8uwFTB3W8=", -1842404272)}
      );
      Property var2 = var1.getCategory(S.d("6sCmqCE8shflS8j/vyOhKwQZ", 1041252651)).remove(S.d("imRKFFAtVxkpPA5igHL2BA==", 448202654));
      this.shoulder = var1.get(
         S.d("iU4b+riZ/yIt39gagIH0z7vP", 391904152),
         S.d("gFL0sSazVmbl3eUjoEon+QYF9LhxrR3x", 1773426783),
         var2 != null && S.d("U+vTD2d3fQ6FhA==", 138464773).equals(var2.getString())
            ? S.d("aYJ4GBi2uuddz/6yr2Rruwq54/O6uNAVEvvU9Q==", -1533941217)
            : S.d("LdQQHiX5tYSMEDw3I+CxO56G7XVgDA9a7x4=", -1107953283),
         S.d(
            "PtYCFBJZPIuwoxJeWaKyknuVkT7YCJlsORHPBCdx4HgtRc3tdahcG8A5jqFbzk/I8Mk1BeedfN9OugqarxNX6WMIycTMhnpePfhGXSTNDGtYWV2VYH4WEBKq7JB9A57mmR1HVBcfJp4iwwqX7yNSb639rvAdMQz0SOKWPMZt6OA8rD6+6Qznh6TCKrjl0Z8Qk47NEa0Y3axVLWTiXJaqHybXFRszDS8EAaIM42DRUpwtZNYKdqJPK19OSxw8Z+2TJ8/4IWq2W+o20YboWVBRzloawzbZsLwW2EKPTAyk8rMgtB8WCcFwdSGF2aj5A3h5rg9tyM+zMKtJSdxrkPK1E/vmuy9MaGGYDt1jiJtygJSv7rsNMwj0YQ==",
            880943820
         ),
         new String[]{
            S.d("pmPdUkb11W0Deex1rSn477H3mlwuOVQ4kvg=", -324400531),
            S.d("NjUjMSSh5XnOwRyLx2jfyGaPaCsKHg+BNenqlQ==", -177349255),
            S.d("/Z1+Ks770WM=", -1828139542),
            S.d("VLSR2pcD5jyxH9Pe", -868823768)
         }
      );
      this.followDistance = var1.get(
         S.d("MH/XW951gop3FqXAalXuQ5un", -1967280660),
         S.d("J9WyuyDos5EmfNtoPHCMu6pydJ3h0R3u8f9BmXKt", -1390790078),
         3.0,
         S.d("/FOc8SHE8fwH7y6lVd7mxiHzxaJi18a3clmKq3mkwZ9QnCkfwEZir3f/OzCiU/EHrTm+j6V6kOuUJiXCYeW0z7XJX9N39NOggGbwsZQoyBbYRNcV", -1763594151),
         1.5,
         10.0
      );
      instance = this;
   }

   private Recovered_1b.Loadout selfLoadout() {
      Recovered_1b.Loadout var1 = new Recovered_1b.Loadout();
      var1.halo = on(this.halo, S.d("7evfub7dh3s=", 1103301732));
      var1.haloColour = this.haloColour.getString();
      var1.wings = on(this.wings, S.d("k+Rxk2ySF8mdOWOFxGiRtX7B64jsgg==", -238306532));
      var1.wingColour = this.wingColour.getString();
      var1.flap = this.flap.getBoolean();
      var1.ears = on(this.ears, S.d("0H5vX8cLfmoxx8ny3TF4wA==", -1860297821));
      var1.earColour = this.earColour.getString();
      var1.pet = on(this.pet, S.d("bPA/EngK", -2059325540));
      var1.petType = this.petType.getString();
      var1.catBreed = this.catBreed.getString();
      var1.bunnyBreed = this.bunnyBreed.getString();
      var1.bunnyEars = this.bunnyEars.getString();
      var1.shoulder = this.shoulder.getString();
      var1.cape = on(this.cape, S.d("BNJy0hgVhcc=", 1669861251));
      var1.capeSource = this.capeSource.getString();
      return var1;
   }

   private String wireLoadout() {
      Recovered_1b.Loadout var1 = new Recovered_1b.Loadout();
      var1.halo = this.halo.getBoolean();
      var1.haloColour = this.haloColour.getString();
      var1.wings = this.wings.getBoolean();
      var1.wingColour = this.wingColour.getString();
      var1.flap = this.flap.getBoolean();
      var1.ears = this.ears.getBoolean();
      var1.earColour = this.earColour.getString();
      var1.pet = this.pet.getBoolean();
      var1.petType = this.petType.getString();
      var1.catBreed = this.catBreed.getString();
      var1.bunnyBreed = this.bunnyBreed.getString();
      var1.bunnyEars = this.bunnyEars.getString();
      var1.shoulder = this.shoulder.getString();
      var1.cape = this.cape.getBoolean();
      var1.capeSource = this.capeSource.getString();
      return var1.any() ? var1.toWire() : "";
   }

   public String capeUrl(String var1) {
      return this.presetUrl(var1);
   }

   public C_22168528 capeCardTexture(String var1) {
      Recovered_1b.CapeTex var2 = this.capeTexture(var1);
      return var2 == null ? null : var2.loc;
   }

   public static int swatchColour(String var0, String var1) {
      if (S.d("WyjtDky5Mbw=", 1660189257).equals(var0)) {
         return Recovered_1a.wingSwatch(var1);
      } else {
         return S.d("mnbxVe2M", -820023511).equals(var0) ? Recovered_1a.earSwatch(var1) : Recovered_1a.haloSwatch(var1);
      }
   }

   public void drawPetThumb(boolean var1, String var2, boolean var3, float var4, float var5, float var6, float var7, float var8) {
      Recovered_2e.Part var9 = var1 ? (var3 ? this.lopBunnyModel : this.bunnyModel) : this.catModel;
      Recovered_17.reset(var9);
      Recovered_17.sitting(var9, 0.0F, var1);
      var9.px = 0.0F;
      var9.py = 0.0F;
      var9.pz = 0.0F;
      float[] var10 = modelBounds(var9);
      float var11 = var6 / Math.max(1.0F, var10[1] - var10[0]);
      float var12 = (var10[0] + var10[1]) * 0.5F;
      Recovered_1a.eyes = 0;
      C_37925375.m_55305366();
      C_37925375.m_36201038(var4, var5, 60.0F);
      C_37925375.m_77345436(var11, var11, var11);
      C_37925375.m_51248307(var8, 1.0F, 0.0F, 0.0F);
      C_37925375.m_51248307(var7, 0.0F, 1.0F, 0.0F);
      C_37925375.m_36201038(0.0F, -var12, 0.0F);
      C_37925375.m_52015173();
      C_37925375.m_04437956();
      C_37925375.m_96682108();
      C_37925375.m_62426402();
      GL11.glEnable(2929);
      C_37925375.m_94091499(true);
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      Recovered_2e.render(var9, var1 ? Recovered_1a.bunnyPainter(var2) : Recovered_1a.catPainter(var2));
      C_37925375.m_23590488();
      C_37925375.m_10221654(256);
      C_37925375.m_21251773();
      C_37925375.m_94091499(true);
      C_37925375.m_15324905();
      C_37925375.m_33736929();
      C_37925375.m_04437956();
      C_37925375.m_94088189();
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private static float[] modelBounds(Recovered_2e.Part var0) {
      float[] var1 = MODEL_Y.get(var0);
      if (var1 == null) {
         var1 = new float[]{Float.MAX_VALUE, -Float.MAX_VALUE};
         yExtent(var0, 0.0F, 1.0F, var1);
         if (var1[1] <= var1[0]) {
            var1 = new float[]{0.0F, 16.0F};
         }

         MODEL_Y.put(var0, var1);
      }

      return var1;
   }

   private static void yExtent(Recovered_2e.Part var0, float var1, float var2, float[] var3) {
      float var4 = var1 + var2 * var0.py;
      float var5 = var2 * var0.scale * var0.sy;

      for (float[] var7 : var0.boxes) {
         float var8 = var4 + var5 * var7[1];
         float var9 = var4 + var5 * (var7[1] + var7[4]);
         if (var8 < var3[0]) {
            var3[0] = var8;
         }

         if (var9 < var3[0]) {
            var3[0] = var9;
         }

         if (var8 > var3[1]) {
            var3[1] = var8;
         }

         if (var9 > var3[1]) {
            var3[1] = var9;
         }
      }

      for (Recovered_2e.Part var11 : var0.children) {
         yExtent(var11, var4, var5, var3);
      }
   }

   public Property followDistanceProp() {
      return this.followDistance;
   }

   public Property haloProp() {
      return this.halo;
   }

   public Property haloColourProp() {
      return this.haloColour;
   }

   public Property wingsProp() {
      return this.wings;
   }

   public Property wingColourProp() {
      return this.wingColour;
   }

   public Property flapProp() {
      return this.flap;
   }

   public Property earsProp() {
      return this.ears;
   }

   public Property earColourProp() {
      return this.earColour;
   }

   public Property petProp() {
      return this.pet;
   }

   public Property petTypeProp() {
      return this.petType;
   }

   public Property catBreedProp() {
      return this.catBreed;
   }

   public Property bunnyBreedProp() {
      return this.bunnyBreed;
   }

   public Property bunnyEarsProp() {
      return this.bunnyEars;
   }

   public Property shoulderProp() {
      return this.shoulder;
   }

   public Property capeProp() {
      return this.cape;
   }

   public Property capeSourceProp() {
      return this.capeSource;
   }

   public Property capePickProp() {
      return this.capePick;
   }

   private void refreshCapePicks() {
      String[] var1 = this.capePresets.getStringList();
      String[] var2 = new String[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         int var4 = var1[var3].indexOf(124);
         var2[var3] = var4 < 0 ? var1[var3] : var1[var3].substring(0, var4);
      }

      this.capePick.setValidValues(var2);
   }

   private String presetUrl(String var1) {
      for (String var5 : this.capePresets.getStringList()) {
         int var6 = var5.indexOf(124);
         String var7 = var6 < 0 ? var5 : var5.substring(0, var6);
         if (var7.equals(var1)) {
            return var6 < 0 ? var5 : var5.substring(var6 + 1);
         }
      }

      return var1;
   }

   public void applyCapePreset() {
      this.refreshCapePicks();
      this.capeSource.set(this.presetUrl(this.capePick.getString()));
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Minecraft var2 = Minecraft.m_20213497();
         Map var3 = var2.m_64046137() == null ? null : GameAccess.skinMap(var2.m_64046137());
         if (!this.layerAdded && var3 != null) {
            for (C_34859172 var5 : var3.values()) {
               List var6 = GameAccess.layers(var5);
               if (var6 != null) {
                  var6.add(new Recovered_1b.Layer(var5));
               }
            }

            this.layerAdded = true;
         }

         if (++this.syncTicks >= 20) {
            this.syncTicks = 0;
            C_57778754 var10 = var2.f_28396371;
            if (var10 != null && var2.f_26407825 != null) {
               ArrayList var11 = new ArrayList();
               String var12 = var10.m_90846921().toString();

               for (Object var8 : var2.f_26407825.f_51003174) {
                  if (var8 instanceof C_40996800 && var8 != var10) {
                     C_40996800 var9 = (C_40996800)var8;
                     if (var9.m_10588239(var10) <= 9216.0) {
                        var11.add(var9.m_90846921().toString());
                        if (var11.size() >= 100) {
                           break;
                        }
                     }
                  }
               }

               Recovered_3r.get().update(var12, SnowyName.key(var2.f_25803373), this.wireLoadout(), var11.toArray(new String[0]));
            }
         }
      }
   }

   private static boolean on(Property var0, String var1) {
      return var0.getBoolean() || var1.equals(previewing);
   }

   private Recovered_1b.CapeTex capeTexture(String var1) {
      String var2 = var1 == null ? "" : var1.trim();
      if (var2.isEmpty()) {
         return null;
      }

      Recovered_1b.CapeTex var3 = this.capeTextures.get(var2);
      if (var3 != null) {
         return var3;
      }

      final Recovered_1b.CapeTex var4 = new Recovered_1b.CapeTex();
      String var5 = var2.matches(S.d("5ms77JfSsaaobZiIRZW8szFX4YnRxhUhLLc4dp1rBIuuDSqu", 585459489))
         ? S.d("PVazG92mdg9F5/Njk9Te29oDfMpaiiJlV5n3T4WdT/XWrGNWds9ZR6eBMS4n4V3iTsY7zGoxIiA=", -4504175) + var2 + S.d("flo5fs95wg4=", 1315764820)
         : var2;
      var4.loc = new C_22168528(S.d("ZflaHDz3WZgCXhw1gC5j+kiE36glXw==", -385176104) + Integer.toHexString(var2.hashCode()));

      try {
         Minecraft.m_20213497().m_65924382().m_33729172(var4.loc, new C_63022874(null, var5, null, new C_90849090() {
            public BufferedImage m_85174467(BufferedImage var1) {
               var4.w = var1.getWidth();
               var4.h = var1.getHeight();
               return var1;
            }

            public void m_13928072() {
            }
         }));
         this.capeTextures.put(var2, var4);
         return var4;
      } catch (Throwable var7) {
         return null;
      }
   }

   private void renderCape(C_23527099 var1, C_06682593 var2, Recovered_1b.CapeTex var3, float var4) {
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      Minecraft.m_20213497().m_65924382().m_69671809(var3.loc);
      C_37925375.m_55305366();
      C_37925375.m_36201038(0.0F, 0.0F, 0.125F);
      double var5 = lerp(var1.f_99890177, var1.f_22466577, var4) - lerp(var1.f_59999765, var1.f_78826675, var4);
      double var7 = lerp(var1.f_62909408, var1.f_60272612, var4) - lerp(var1.f_90348373, var1.f_31030949, var4);
      double var9 = lerp(var1.f_49011524, var1.f_22361063, var4) - lerp(var1.f_88346412, var1.f_97691941, var4);
      float var11 = var1.f_14416847 + (var1.f_21972499 - var1.f_14416847) * var4;
      double var12 = C_45510667.m_61414107(var11 * (float) (Math.PI / 180.0));
      double var14 = -C_45510667.m_64246150(var11 * (float) (Math.PI / 180.0));
      float var16 = C_45510667.m_08389758((float)var7 * 10.0F, -6.0F, 32.0F);
      float var17 = C_45510667.m_08389758((float)(var5 * var12 + var9 * var14) * 100.0F, 0.0F, 150.0F);
      float var18 = C_45510667.m_08389758((float)(var5 * var14 - var9 * var12) * 100.0F, -20.0F, 20.0F);
      float var19 = var1.f_50213638 + (var1.f_03780072 - var1.f_50213638) * var4;
      float var20 = var1.f_47980428 + (var1.f_37851489 - var1.f_47980428) * var4;
      var16 += C_45510667.m_61414107(var20 * 6.0F) * 32.0F * var19;
      if (var1.m_40164672()) {
         var16 += 25.0F;
      }

      C_37925375.m_51248307(6.0F + var17 / 2.0F + var16, 1.0F, 0.0F, 0.0F);
      C_37925375.m_51248307(var18 / 2.0F, 0.0F, 0.0F, 1.0F);
      C_37925375.m_51248307(-var18 / 2.0F, 0.0F, 1.0F, 0.0F);
      C_37925375.m_51248307(180.0F, 0.0F, 1.0F, 0.0F);
      if (var3.h > 0 && (double)var3.w / var3.h > 2.04) {
         if (this.optifineCape == null) {
            this.optifineCape = new C_94760802(var2, 0, 0);
            this.optifineCape.m_54451842(46, 22);
            this.optifineCape.m_04954956(-5.0F, 0.0F, -1.0F, 10, 16, 1, 0.0F);
         }

         this.optifineCape.m_71968273(0.0625F);
      } else {
         var2.m_43700146(0.0625F);
      }

      C_37925375.m_23590488();
   }

   private static double lerp(double var0, double var2, float var4) {
      return var0 + (var2 - var0) * var4;
   }

   @SubscribeEvent
   public void onRenderTick(TickEvent.RenderTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         long var2 = System.nanoTime();
         float var4 = this.lastFrameNanos == 0L ? 0.0F : Math.min(0.1F, (float)(var2 - this.lastFrameNanos) / 1.0E9F);
         this.lastFrameNanos = var2;
         this.seconds += var4;
         C_57778754 var5 = Minecraft.m_20213497().f_28396371;
         if (var5 != null) {
            double var6 = var5.f_78826675 - var5.f_09368719;
            double var8 = var5.f_97691941 - var5.f_84066837;
            double var10 = var5.f_31030949 - var5.f_93723721;
            this.updateMood(var4, var6 * var6 + var8 * var8 > 1.0E-5 || Math.abs(var10) > 0.01);
            if (on(this.wings, S.d("FgP0r9fL7UKvS9vjFpgtdtHM41h1CQ==", 1898693750))) {
               boolean var12 = var6 * var6 + var8 * var8 > 0.0025;
               boolean var13 = !var5.f_47825615 && var10 < -0.2;
               boolean var14 = var5.m_40164672();
               float var15 = Math.min(1.0F, var4 * 6.0F);
               this.foldWeight = this.foldWeight + ((var14 ? 1.0F : 0.0F) - this.foldWeight) * var15;
               this.glideWeight = this.glideWeight + ((var13 && !var14 ? 1.0F : 0.0F) - this.glideWeight) * var15;
               this.flapWeight = this.flapWeight + (((var12 || !var5.f_47825615) && !var13 && !var14 ? 1.0F : 0.0F) - this.flapWeight) * var15;
               this.flapPhase = (this.flapPhase + var4 / (var5.m_27780286() ? 0.55F : 0.85F)) % 1.0F;
               float[] var16 = Recovered_17.idleWings(this.seconds);
               float[] var17 = Recovered_17.flap(this.flapPhase);
               float[] var18 = Recovered_17.glideWings(this.seconds);
               float[] var19 = Recovered_17.foldedWings();
               float var20 = Math.max(0.0F, 1.0F - this.flapWeight - this.glideWeight - this.foldWeight);
               float var21 = var20 + this.flapWeight + this.glideWeight + this.foldWeight;
               this.wingSpread = (var16[0] * var20 + var17[0] * this.flapWeight + var18[0] * this.glideWeight + var19[0] * this.foldWeight) / var21;
               this.wingLift = (var16[1] * var20 + var17[1] * this.flapWeight + var18[1] * this.glideWeight + var19[1] * this.foldWeight) / var21;
            }
         }
      }
   }

   private void updateMood(float var1, boolean var2) {
      this.afk = var2 ? 0.0F : this.afk + var1;
      this.sleep = this.afk >= 10.0F ? Math.min(1.0F, this.sleep + var1 / 2.5F) : Math.max(0.0F, this.sleep - var1 / 0.4F);
      if (this.happyLeft > 0.0F) {
         this.happyLeft = Math.max(0.0F, this.happyLeft - var1);
      } else if (on(this.pet, S.d("kRmAJnKt", -982774061)) && this.sleep == 0.0F && this.random.nextFloat() < var1 / 30.0F) {
         this.happyLeft = 2.0F;
      }
   }

   private void drawPet(Recovered_1b.Loadout var1, float var2, float var3, float var4) {
      boolean var5 = S.d("KlqpX9U1++eOnw==", -1274004518).equals(var1.petType);
      boolean var6 = S.d("KqMZmE6A", 1020564101).equals(var1.bunnyEars);
      Recovered_2e.Part var7 = var5 ? (var6 ? this.lopBunnyModel : this.bunnyModel) : this.catModel;
      boolean var8 = !var5 && this.sleep > 0.5F;
      Recovered_2e.Part var9 = var8 ? this.walkingCatModel : var7;
      float var10 = 0.0F;
      if (var8) {
         var10 = Recovered_17.catLying(var9, (this.sleep - 0.5F) * 2.0F, this.seconds);
      } else {
         Recovered_17.sitting(var9, this.seconds, var5);
         if (this.sleep > 0.0F) {
            if (var5) {
               Recovered_17.bunnySleep(var9, this.sleep, this.seconds, var6);
            } else {
               Recovered_17.drowsy(var9, this.sleep * 2.0F);
            }
         } else if (this.happyLeft > 0.0F) {
            var10 = -Recovered_17.happy(var9, 1.0F - this.happyLeft / 2.0F, var5, this.seconds);
         }
      }

      var9.px = var3;
      var9.py = var4 + var10;
      var9.pz = 0.0F;
      float var11 = Math.max(0.0F, -var10);
      if (!this.shadowOff) {
         Recovered_2e.shadow(var3, var4 - 0.15F, var8 ? -1.0F : 0.5F, (var8 ? 4.5F : 3.6F) * (1.0F - var11 * 0.12F), 0.38F * (1.0F - var11 * 0.2F));
      }

      Recovered_1a.eyes = this.sleep > 0.3F ? 3 : (this.happyLeft > 0.0F ? 2 : (Recovered_17.blink(this.seconds) ? 1 : 0));
      Recovered_2e.render(var9, var5 ? Recovered_1a.bunnyPainter(var1.bunnyBreed) : Recovered_1a.catPainter(var1.catBreed));
      Recovered_1a.eyes = 0;
      if (this.sleep > 0.6F) {
         this.zzzModel.px = var3 + 1.0F;
         this.zzzModel.py = var4 + var10 + (var5 ? -10.0F : -9.0F);
         this.zzzModel.pz = var5 ? -1.0F : -4.0F;
         Recovered_17.zzz(this.zzzModel, this.seconds, (this.sleep - 0.6F) / 0.4F);
         Recovered_2e.render(this.zzzModel, Recovered_1a.Z_PAINTER);
      }
   }

   private boolean following() {
      return on(this.pet, S.d("xrljkXsf", 1925914895)) && S.d("SRUPF3omJ8/okHO7", -208220865).equals(this.shoulder.getString());
   }

   @SubscribeEvent
   public void onPetTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Minecraft var2 = Minecraft.m_20213497();
         if (var2.f_28396371 != null && var2.f_26407825 != null && this.following()) {
            C_57778754 var3 = var2.f_28396371;
            this.prevPetX = this.petX;
            this.prevPetY = this.petY;
            this.prevPetZ = this.petZ;
            this.prevPetYaw = this.petYaw;
            this.prevWalkPhase = this.walkPhase;
            double var4 = var3.f_78826675 - this.petX;
            double var6 = var3.f_97691941 - this.petZ;
            double var8 = Math.sqrt(var4 * var4 + var6 * var6);
            double var10 = this.followDistance.getDouble(3.0);
            double var12 = var10 * 0.55;
            boolean var14 = var3.f_77844715.f_86452611;
            if (this.placed && this.placedIn == var2.f_26407825 && !(var8 > var10 + 12.0) && !(Math.abs(var3.f_31030949 - this.petY) > 8.0)) {
               if (var14) {
                  this.fallSpeed = 0.0;
                  this.trail.clear();
                  if (var8 > var10) {
                     this.walking = true;
                  } else if (var8 < var12) {
                     this.walking = false;
                  }

                  float var23 = (float)(Math.atan2(var6, var4) * 180.0 / Math.PI) - 90.0F;
                  if (this.walking) {
                     double var25 = Math.min(Math.min(0.7, 0.15 + (var8 - var12) * 0.08), Math.max(0.0, var8 - var12 * 0.9));
                     if (var8 > 0.001) {
                        this.petX += var4 / var8 * var25;
                        this.petZ += var6 / var8 * var25;
                     }

                     this.walkPhase += 0.3F + (float)var25 * 2.0F;
                  }

                  double var26 = floor(var2, this.petX, this.petZ, this.petY + 0.5);
                  double var27 = Double.isNaN(var26) ? var3.f_31030949 : Math.max(var26, var3.f_31030949);
                  this.petY = this.petY + (var27 - this.petY) * 0.25;
                  this.petFloor = var26;
                  this.petYaw = this.petYaw + C_45510667.m_83449261(var23 - this.petYaw) * (this.walking ? 0.35F : 0.12F);
               } else {
                  if (var3.f_47825615) {
                     double[] var15 = this.trail.peekLast();
                     if (var15 == null || sq(var3.f_78826675 - var15[0], var3.f_97691941 - var15[2]) > 0.25) {
                        this.trail.addLast(new double[]{var3.f_78826675, var3.f_31030949, var3.f_97691941});
                        if (this.trail.size() > 400) {
                           this.trail.removeFirst();
                        }
                     }
                  }

                  if (var8 > var10) {
                     if (!this.walking) {
                        while (
                           this.trail.size() > 1
                              && sq(var3.f_78826675 - this.trail.peekFirst()[0], var3.f_97691941 - this.trail.peekFirst()[2]) > var8 * var8 + 0.25
                        ) {
                           this.trail.removeFirst();
                        }
                     }

                     this.walking = true;
                  } else if (var8 < var12) {
                     this.walking = false;
                  }

                  float var22 = (float)(Math.atan2(var6, var4) * 180.0 / Math.PI) - 90.0F;
                  if (this.walking) {
                     double var16 = Math.min(0.55, 0.12 + (var8 - var12) * 0.07);
                     double var18 = Math.min(var16, Math.max(0.0, var8 - var12 * 0.9));
                     double var20 = this.walkTrail(var2, var18, var3);
                     if (var20 > 0.0) {
                        var22 = this.moveYaw;
                     }

                     this.walkPhase += 0.3F + (float)var20 * 2.0F;
                  }

                  double var24 = floor(var2, this.petX, this.petZ, this.petY + 1.1);
                  this.petFloor = var24;
                  if (Double.isNaN(var24)) {
                     if (var3.f_47825615) {
                        this.place(var2, var3, var12, false);
                     }

                     this.fallSpeed = 0.0;
                  } else if (var24 < this.petY - 0.01) {
                     this.fallSpeed = Math.min(1.5, this.fallSpeed + 0.08);
                     this.petY = Math.max(var24, this.petY - this.fallSpeed);
                  } else {
                     this.fallSpeed = 0.0;
                     this.petY = this.petY + (var24 - this.petY) * 0.5;
                  }

                  this.petYaw = this.petYaw + C_45510667.m_83449261(var22 - this.petYaw) * (this.walking ? 0.35F : 0.12F);
               }
            } else if (!var14 && !var3.f_47825615) {
               this.walking = false;
            } else {
               this.place(var2, var3, var12, var14);
            }
         } else {
            this.placed = false;
         }
      }
   }

   private void place(Minecraft var1, C_40996800 var2, double var3, boolean var5) {
      double var6 = Math.toRadians(var2.f_80130373);
      this.petX = var2.f_78826675;
      this.petZ = var2.f_97691941;
      this.petY = var2.f_31030949;
      if (!var5) {
         double var8 = floor(var1, var2.f_78826675, var2.f_97691941, var2.f_31030949 + 0.5);
         this.petY = Double.isNaN(var8) ? var2.f_31030949 : var8;
      }

      for (double var11 : new double[]{0.0, Math.PI / 2, -Math.PI / 2, Math.PI}) {
         double var13 = var2.f_78826675 + Math.sin(var6 + var11) * var3;
         double var15 = var2.f_97691941 - Math.cos(var6 + var11) * var3;
         double var17 = floor(var1, var13, var15, var2.f_31030949 + 0.5);
         if (var5 || !Double.isNaN(var17) && var2.f_31030949 - var17 < 2.5) {
            this.petX = var13;
            this.petZ = var15;
            this.petY = var5 ? var2.f_31030949 : var17;
            break;
         }
      }

      this.prevPetX = this.petX;
      this.prevPetY = this.petY;
      this.prevPetZ = this.petZ;
      this.petYaw = this.prevPetYaw = var2.f_80130373;
      this.petFloor = floor(var1, this.petX, this.petZ, this.petY + 0.5);
      this.walking = false;
      this.fallSpeed = 0.0;
      this.placed = true;
      this.placedIn = var1.f_26407825;
      this.trail.clear();
   }

   private static double floor(Minecraft var0, double var1, double var3, double var5) {
      double var7 = Double.NaN;

      for (int var9 = 0; var9 < 4; var9++) {
         double var10 = var1 + ((var9 & 1) == 0 ? -0.3 : 0.3);
         double var12 = var3 + ((var9 & 2) == 0 ? -0.3 : 0.3);

         for (int var14 = (int)Math.floor(var5); var14 >= 0 && var14 > var5 - 64.0; var14--) {
            C_32594356 var15 = new C_32594356(Math.floor(var10), var14, Math.floor(var12));
            C_15815210 var16 = var0.f_26407825.m_77852500(var15);
            C_82690114 var17 = var16.m_41958956().m_03092609(var0.f_26407825, var15, var16);
            if (var17 != null && var17.f_98553650 <= var5) {
               if (Double.isNaN(var7) || var17.f_98553650 > var7) {
                  var7 = var17.f_98553650;
               }
               break;
            }
         }
      }

      return var7;
   }

   private static double sq(double var0, double var2) {
      return var0 * var0 + var2 * var2;
   }

   private double walkTrail(Minecraft var1, double var2, C_40996800 var4) {
      if (this.straightClear(var1, var4)) {
         double var24 = var4.f_78826675 - this.petX;
         double var25 = var4.f_97691941 - this.petZ;
         double var9 = Math.sqrt(var24 * var24 + var25 * var25);
         double var11 = Math.min(var9, var2);
         if (var11 <= 0.001) {
            return 0.0;
         }

         this.petX += var24 / var9 * var11;
         this.petZ += var25 / var9 * var11;
         this.moveYaw = (float)(Math.atan2(var25, var24) * 180.0 / Math.PI) - 90.0F;
         double var13 = var9 - var11;

         while (!this.trail.isEmpty() && sq(var4.f_78826675 - this.trail.peekFirst()[0], var4.f_97691941 - this.trail.peekFirst()[2]) > var13 * var13) {
            this.trail.removeFirst();
         }

         return var11;
      } else {
         double var5 = 0.0;

         while (var2 - var5 > 0.001) {
            double[] var7 = this.trail.peekFirst();
            double var8 = var7 != null ? var7[0] : var4.f_78826675;
            double var10 = var7 != null ? var7[2] : var4.f_97691941;
            double var12 = var8 - this.petX;
            double var14 = var10 - this.petZ;
            double var16 = Math.sqrt(var12 * var12 + var14 * var14);
            if (var16 < 0.001) {
               if (var7 == null) {
                  break;
               }

               this.trail.removeFirst();
            } else {
               double var18 = Math.min(var16, var2 - var5);
               double var20 = this.petX + var12 / var16 * var18;
               double var22 = this.petZ + var14 / var16 * var18;
               if (var7 == null && !hasGround(var1, var20, var22, this.petY)) {
                  break;
               }

               this.petX = var20;
               this.petZ = var22;
               this.moveYaw = (float)(Math.atan2(var14, var12) * 180.0 / Math.PI) - 90.0F;
               var5 += var18;
               if (var18 >= var16 && var7 != null) {
                  this.trail.removeFirst();
               }
            }
         }

         return var5;
      }
   }

   private boolean straightClear(Minecraft var1, C_40996800 var2) {
      double var3 = var2.f_78826675 - this.petX;
      double var5 = var2.f_97691941 - this.petZ;
      double var7 = Math.sqrt(var3 * var3 + var5 * var5);
      int var9 = Math.max(1, (int)Math.ceil(var7 / 0.3));
      double var10 = this.petY;

      for (int var12 = 1; var12 <= var9; var12++) {
         double var13 = (double)var12 / var9;
         double var15 = this.petX + var3 * var13;
         double var17 = this.petZ + var5 * var13;
         if (!hasGround(var1, var15, var17, var10)) {
            return false;
         }

         double var19 = ground(var1, var15, var17, var10 + 1.0);
         if (Math.abs(var19 - var10) > 1.1) {
            return false;
         }

         var10 = var19;
      }

      return true;
   }

   private static boolean hasGround(Minecraft var0, double var1, double var3, double var5) {
      int var7 = (int)Math.floor(var5 + 0.5);

      for (int var8 = var7; var8 > var7 - 3; var8--) {
         C_32594356 var9 = new C_32594356(Math.floor(var1), var8, Math.floor(var3));
         C_15815210 var10 = var0.f_26407825.m_77852500(var9);
         if (var10.m_41958956().m_03092609(var0.f_26407825, var9, var10) != null) {
            return true;
         }
      }

      return false;
   }

   private static double ground(Minecraft var0, double var1, double var3, double var5) {
      int var7 = (int)Math.floor(var5 + 0.5);

      for (int var8 = var7; var8 > var7 - 6; var8--) {
         C_32594356 var9 = new C_32594356(Math.floor(var1), var8, Math.floor(var3));
         C_15815210 var10 = var0.f_26407825.m_77852500(var9);
         C_82690114 var11 = var10.m_41958956().m_03092609(var0.f_26407825, var9, var10);
         if (var11 != null && var11.f_98553650 <= var5 + 0.6) {
            return var11.f_98553650;
         }
      }

      return var5;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.m_20213497();
      if (this.placed && this.following() && var2.f_28396371 != null && var2.f_26407825 != null) {
         float var3 = var1.partialTicks;
         double var4 = this.prevPetX + (this.petX - this.prevPetX) * var3;
         double var6 = this.prevPetY + (this.petY - this.prevPetY) * var3;
         double var8 = this.prevPetZ + (this.petZ - this.prevPetZ) * var3;
         if (!SnowyHooks.worldDepthIntact()) {
            Object var10 = var2.m_67314413() != null ? var2.m_67314413() : var2.f_28396371;
            if (var10 != null && var2.f_26407825.m_39818017(var10.m_53162711(var3), new C_94584382(var4, var6 + 0.3, var8), false, true, false) != null) {
               return;
            }
         }

         float var25 = this.prevPetYaw + C_45510667.m_83449261(this.petYaw - this.prevPetYaw) * var3;
         float var11 = (this.prevWalkPhase + (this.walkPhase - this.prevWalkPhase) * var3) / (float) (Math.PI * 2);
         boolean var12 = S.d("i+sTZ1KXKIZnQg==", -1841993066).equals(this.petType.getString());
         Recovered_2e.Part var13 = S.d("+0fzGwBl", 1299210597).equals(this.bunnyEars.getString()) ? this.lopBunnyModel : this.bunnyModel;
         double var14 = 0.0;
         if (var12) {
            Recovered_17.reset(var13);
            if (this.walking) {
               var14 = Recovered_17.bunnyHop(var13, var11) * 0.35;
            }
         }

         C_32232284 var16 = var2.m_64046137();
         C_37925375.m_55305366();

         try {
            C_37925375.m_89474766(var4 - var16.f_38088493, var6 + var14 - var16.f_85335818, var8 - var16.f_51446732);
            C_37925375.m_51248307(180.0F - var25, 0.0F, 1.0F, 0.0F);
            C_37925375.m_77345436(-1.0F, -1.0F, 1.0F);
            float var17 = 0.09375F;
            C_37925375.m_77345436(var17, var17, var17);
            var2.f_19113424.m_72834990();
            int var18 = var2.f_26407825.m_72193523(new C_32594356(var4, var6 + 0.3, var8), 0);
            C_16155876.m_37892106(C_16155876.f_37399854, var18 % 65536, var18 / 65536);
            C_37925375.m_52015173();
            C_37925375.m_04437956();
            C_37925375.m_96682108();
            C_37925375.m_62426402();
            GL11.glEnable(2929);
            GL11.glDepthFunc(515);
            C_37925375.m_94091499(true);
            C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
            double var19 = Double.isNaN(this.petFloor) ? 99.0 : var6 - this.petFloor;
            this.shadowOff = var19 > 0.05;
            if (this.shadowOff) {
               if (var19 < 6.0) {
                  float var21 = (float)(1.0 - var19 / 6.0);
                  Recovered_2e.shadow(
                     0.0F, (float)((var19 + var14) / var17) - 0.15F, var12 ? 0.5F : 0.0F, (var12 ? 3.6F : 4.5F) * (0.5F + var21 * 0.5F), 0.38F * var21
                  );
               }
            } else if (this.walking) {
               float var26 = (float)(var14 / var17);
               Recovered_2e.shadow(
                  0.0F, var26 - 0.15F, var12 ? 0.5F : 0.0F, (var12 ? 3.6F : 4.5F) * (1.0F - (float)var14 * 1.4F), 0.38F * (1.0F - (float)var14 * 2.0F)
               );
            }

            if (this.walking && !var12) {
               this.walkingCatModel.px = this.walkingCatModel.pz = 0.0F;
               Recovered_17.catWalk(this.walkingCatModel, var11, this.seconds);
               Recovered_1a.eyes = Recovered_17.blink(this.seconds) ? 1 : 0;
               Recovered_2e.render(this.walkingCatModel, Recovered_1a.catPainter(this.catBreed.getString()));
               Recovered_1a.eyes = 0;
            } else if (this.walking) {
               var13.px = var13.py = var13.pz = 0.0F;
               Recovered_2e.render(var13, Recovered_1a.bunnyPainter(this.bunnyBreed.getString()));
            } else {
               this.drawPet(this.selfLoadout(), 0.0F, 0.0F, 0.0F);
            }

            if (var12) {
               Recovered_17.reset(var13);
            }
         } finally {
            this.shadowOff = false;
            C_37925375.m_15324905();
            C_37925375.m_33736929();
            var2.f_19113424.m_43380338();
            C_37925375.m_23590488();
         }
      }
   }

   private static final class CapeTex {
      C_22168528 loc;
      volatile int w;
      volatile int h;

      private CapeTex() {
      }
   }

   private final class Layer implements C_19880201<C_23527099> {
      private final C_34859172 renderer;

      Layer(C_34859172 var2) {
         this.renderer = var2;
      }

      public void doRenderLayer(C_23527099 var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
         if (!Uninject.off() && !var1.m_69151229()) {
            boolean var9 = var1 == Minecraft.m_20213497().f_28396371;
            Recovered_1b.Loadout var10 = var9 ? Recovered_1b.this.selfLoadout() : Recovered_3r.get().forPlayer(var1.m_90846921());
            if (var10 != null && var10.any()) {
               C_06682593 var11 = this.renderer.m_01101980();
               if (var10.cape && !var10.capeSource.isEmpty()) {
                  Recovered_1b.CapeTex var12 = Recovered_1b.this.capeTexture(var10.capeSource);
                  if (var12 != null) {
                     Recovered_1b.this.renderCape(var1, var11, var12, var4);
                  }
               }

               C_37925375.m_55305366();
               if (var1.m_40164672()) {
                  C_37925375.m_36201038(0.0F, 0.2F, 0.0F);
               }

               C_37925375.m_52015173();
               C_37925375.m_04437956();
               C_37925375.m_96682108();
               C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
               String var16 = var10.shoulder;
               boolean var13 = var10.pet && S.d("oJ3xMuqeHMA=", -567642920).equals(var16);
               boolean var14 = var10.pet && !S.d("FT+nm6/l2gY=", 1697306678).equals(var16) && !S.d("JtgjNLZdK7bLMN8K", -569562525).equals(var16);
               if (var10.halo || var10.ears || var13) {
                  C_37925375.m_55305366();
                  var11.f_82157217.m_33570678(var8);
                  C_37925375.m_77345436(var8, var8, var8);
                  if (var10.halo) {
                     Recovered_1b.this.haloModel.py = (var13 ? -21.0F : -11.5F) + (float)Math.sin(var5 * 0.08F) * 0.4F;
                     Recovered_1b.this.haloModel.ry = var5 * 1.5F;
                     Recovered_2e.render(Recovered_1b.this.haloModel, Recovered_1a.haloPainter(var10.haloColour));
                  }

                  if (var10.ears) {
                     Recovered_2e.render(Recovered_1b.this.earsModel, Recovered_1a.earPainter(var10.earColour));
                  }

                  if (var13) {
                     Recovered_1b.this.drawPet(var10, var5, 0.0F, -8.0F);
                  }

                  C_37925375.m_23590488();
               }

               if (var10.wings || var14) {
                  C_37925375.m_55305366();
                  var11.f_07735729.m_33570678(var8);
                  C_37925375.m_77345436(var8, var8, var8);
                  if (var10.wings) {
                     if (var10.flap) {
                        Recovered_17.applyWings(
                           Recovered_1b.this.rightWing, Recovered_1b.this.leftWing, Recovered_1b.this.wingSpread, Recovered_1b.this.wingLift
                        );
                     } else {
                        Recovered_17.applyWings(Recovered_1b.this.rightWing, Recovered_1b.this.leftWing, 30.0F, 0.0F);
                     }

                     Recovered_2e.Painter var15 = Recovered_1a.wingPainter(var10.wingColour);
                     Recovered_2e.render(Recovered_1b.this.rightWing, var15);
                     Recovered_2e.render(Recovered_1b.this.leftWing, var15);
                  }

                  if (var14) {
                     Recovered_1b.this.drawPet(var10, var5, S.d("3yLXKogsPCT3HSk9FcmBi8bqo016eMTAoTaqTA==", 1962030160).equals(var16) ? -6.0F : 6.0F, 0.0F);
                  }

                  C_37925375.m_23590488();
               }

               if (var9 && S.d("D0oIWv3x", 2104382171).equals(Recovered_1b.previewing) && S.d("kPG3ZRd529lgvzWc", -297305400).equals(var16)) {
                  C_37925375.m_55305366();
                  C_37925375.m_77345436(var8, var8, var8);
                  C_37925375.m_36201038(15.0F, 24.0F, 3.0F);
                  C_37925375.m_77345436(1.5F, 1.5F, 1.5F);
                  Recovered_1b.this.drawPet(var10, var5, 0.0F, 0.0F);
                  C_37925375.m_23590488();
               }

               C_37925375.m_15324905();
               C_37925375.m_58735801();
               C_37925375.m_33736929();
               C_37925375.m_23590488();
            }
         }
      }

      public boolean m_88635831() {
         return false;
      }
   }

   public static final class Loadout {
      boolean halo;
      String haloColour = S.d("6fziBIMapd4=", -506772056);
      boolean wings;
      String wingColour = S.d("RIg3KY/61QJ0cA==", -676098494);
      boolean flap = true;
      boolean ears;
      String earColour = S.d("wf9oIdy5qVWdAg==", 1064258859);
      boolean pet;
      String petType = S.d("avF3Uy0s", 5747617);
      String catBreed = S.d("r4+uegdkMPkP8K0U", -1213115247);
      String bunnyBreed = S.d("MXVMSb2qe8kAZZyFro2mvoonjWsFYw==", 34161571);
      String bunnyEars = S.d("L0l6ioDQ", 1820888675);
      String shoulder = S.d("xcK/+eLzfyNxbQrXUSxE5tJbebgAz/r2t+o=", -336165479);
      boolean cape;
      String capeSource = "";

      boolean any() {
         return this.halo || this.wings || this.ears || this.pet || this.cape && !this.capeSource.isEmpty();
      }

      String toWire() {
         JsonObject var1 = new JsonObject();
         if (this.halo) {
            var1.addProperty(S.d("SqD4EQ==", 1628497457), 1);
            var1.addProperty(S.d("/lLq/A==", -540008418), this.haloColour);
         }

         if (this.wings) {
            var1.addProperty(S.d("zZTJjA==", 44178233), 1);
            var1.addProperty(S.d("4shDJg==", 139208104), this.wingColour);
            if (this.flap) {
               var1.addProperty(S.d("dQO5/Q==", -344982286), 1);
            }
         }

         if (this.ears) {
            var1.addProperty(S.d("4CB7yw==", -1806702773), 1);
            var1.addProperty(S.d("5wup0g==", 622635555), this.earColour);
         }

         if (this.pet) {
            var1.addProperty(S.d("rXi7tg==", -1239472834), 1);
            var1.addProperty(S.d("mYt7nw==", 1141344124), this.petType);
            var1.addProperty(S.d("80Gc4Q==", -1991765020), this.catBreed);
            var1.addProperty(S.d("IalocA==", -1467076405), this.bunnyBreed);
            var1.addProperty(S.d("H12kCA==", 841989474), this.bunnyEars);
            var1.addProperty(S.d("soVh7Q==", -189300679), this.shoulder);
         }

         if (this.cape && !this.capeSource.isEmpty()) {
            var1.addProperty(S.d("dJ9bHQ==", -1126049020), 1);
            var1.addProperty(S.d("97pn0Q==", -1113720518), this.capeSource);
         }

         return var1.toString();
      }

      static Recovered_1b.Loadout fromWire(String var0) {
         Recovered_1b.Loadout var1 = new Recovered_1b.Loadout();

         try {
            JsonObject var2 = new JsonParser().parse(var0).getAsJsonObject();
            var1.halo = var2.has(S.d("wKr3sw==", -988076278));
            var1.haloColour = str(var2, S.d("FTexAQ==", 245301525), var1.haloColour);
            var1.wings = var2.has(S.d("d+rF6g==", 1994567312));
            var1.wingColour = str(var2, S.d("3SyaUA==", 1403675954), var1.wingColour);
            var1.flap = var2.has(S.d("S/ju7A==", -1985239892));
            var1.ears = var2.has(S.d("nG4DLg==", -1355067515));
            var1.earColour = str(var2, S.d("SAdQKw==", 1734341365), var1.earColour);
            var1.pet = var2.has(S.d("xWkF2g==", 981271514));
            var1.petType = str(var2, S.d("ZTQTCw==", -1121513196), var1.petType);
            var1.catBreed = str(var2, S.d("wIgYgw==", 1235035339), var1.catBreed);
            var1.bunnyBreed = str(var2, S.d("dbTUVA==", 1208736787), var1.bunnyBreed);
            var1.bunnyEars = str(var2, S.d("sugsjA==", 662166944), var1.bunnyEars);
            var1.shoulder = str(var2, S.d("iImcLw==", 1408698232), var1.shoulder);
            var1.cape = var2.has(S.d("gOH9aA==", 1349760631));
            var1.capeSource = str(var2, S.d("9MI6xA==", 2118034808), var1.capeSource);
         } catch (Throwable var3) {
         }

         return var1;
      }

      private static String str(JsonObject var0, String var1, String var2) {
         return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsString() : var2;
      }
   }
}
