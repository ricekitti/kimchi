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
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

public final class Recovered_2e {
   public static final String CAT = S.d("DFZuTYGW3X9x95XozoeatU0K", 545365753);
   public static final String HALO = S.d("1OTvAxlC9Cs=", -1740620965);
   public static final String WINGS = S.d("TOyabXirPjatTz8mMOKiS3tMz3qL7A==", 2076112908);
   public static final String EARS = S.d("jtT8ox2ZUCZ2yf9pUG3NAw==", 882164290);
   public static final String PET = S.d("TdX6n4eH", 1322901051);
   public static final String CAPE = S.d("Z1SMaSaX+bI=", -453775646);
   private static final String[] DEFAULT_CAPES = new String[]{
      S.d(
         "siNLLax0XErh1ZgUvRhPGI2oPXuPFHFS1VpXGJOeiFeFp6/cQNkVVQafdMTuW2YcghbTw3SqvvwAJM3Gm+ex8EahUhiCw+FCbTpflnELoYSXyQAH+rJP0XqSiaUHU9TZNmj7ZVCETX1y0qA+LHTTvqYMsZTq+y68njhqjwwfyZmjqexaewFRkPG4ZVJUPmyv+aAP94WJNb5x2eoo5kQ4U+r6zPypWKAi5AqlBN4c1j7uejlEOi2eXenoxtlCLG1GngKRXPk43Be7dxuRZWjaagEZB7zQh3CCPg1bqskKNSYpwy1fTVLBEA==",
         1283025634
      ),
      S.d(
         "hTlg3qOkns9NgBlq+zrWbbLFgXnxrql52wjbji+MplNmpBfOtcoCZrce01v1w235rka3GWJbWt+6lGeV3r1En9oIBneKl6yP5EQ1ofjRg0UqtjJ4f5iVjCQXUciILAtmiCh9cX99oO+UZGgW+uW4uMQgMIeVEHBXQQM7hqcX+XbKwC4rr8eUVSii3G0qI0xLlq67bNlrUWlmnS4wXOdHVl1ts0m8/bT1KnimgRSEysIK7Ehr4Zhu05rb08XkQn8E/KpWcNwsRH7KGZc1UM4Xbvk419ZFxKuZyI5pMZ3XnWtAsTiUSwWcIg==",
         -120354240
      ),
      S.d(
         "K5cfk3OTkLGaKAPPPb7obuLSsKkbh1fMwFLqad/XTMWjbsVN1R+Z1wVqyvHaRhrh0ARHbC2p8Z6uwojZfXU4ex7z7op7dF6y+Iwwya4WEFaQjhxLuqVrPhoD0Z3ScQgDTfSwYySxlL93/hBSsJG3hqVKYAQ4v7P9p4AxMBEE/eJTpS5KocM4PhCPQDsO69olbIGelpBDiQqFxL59pGRRv70zOKJfnoLx5j8pmZa8vE7ijjUSTq1Aob+raYjny3pOkQIH9JbldEqvR+Kuif4Ji5E8LhqY6iYLuFAm1Jx12ozoV8owwi5wUA==",
         2018086092
      ),
      S.d(
         "nj9/sd3jxxQLpZ461Rdta1Ha4xbozupNZ7MOPg5FyJwyakJh67lpDCGYKRBn0jG/gSdXSx3HQXrzE3s1RhHQ2Cx7lOaAZtY/ucJsh0uA25ccmQW4f9HjJzHxysfnDlbU4e0Tuptl5JahsULjmgdU+cw8YbU+ug0ZtMS+TbxnhyBlDjfibPm1vgZlShHpqYOd25hTp5BiK5rvTGi5qe7LTzm2CVMnnP4msG7IklQhiTu5OnQG9GBkRKyOtVm12G31Lq0t4xNCnW6BdA0KGdYUJf1aqYpBP3MVknhmMfWYz1BoDYrRZ6mpjA==",
         1569986597
      ),
      S.d(
         "NQn0qtAfUC90YcMYu8rMbOuW10j4TNIR8gyRG+rbRDQrv+Iop1XzD4XqleJf6G4woUO5mA9355y0g9bviQnHULDvDglBtT0oRmPkAB2SHt+yrm/U/5h718PTdjI7pBogF8GooAobQMR5syS5b+jHIh/e5MubLoo6XMkxs27Yfm4mB28qHNtH81cebX0t2ad2l9u6nhjGCnfzgDy0WHXCLmMf/aOjqGV8QeQmtIy7k3aAAGKHUDRdCtq3j3bMGL3z1tFD6zaP2/Iy/dfybtrNMt8DZG5ydPXmtVNk5H2e0V1AMFiokobP1g==",
         -108816219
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
   private static Recovered_2e instance;
   private final Map<String, Recovered_2e.CapeTex> capeTextures = new ConcurrentHashMap<>();
   private ModelRenderer optifineCape;
   private final Recovered_2i.Part haloModel = Recovered_2g.halo();
   private final Recovered_2i.Part leftWing = Recovered_2g.wing(true);
   private final Recovered_2i.Part rightWing = Recovered_2g.wing(false);
   private final Recovered_2i.Part earsModel = Recovered_2g.catEars();
   private final Recovered_2i.Part catModel = Recovered_2g.cat();
   private final Recovered_2i.Part bunnyModel = Recovered_2g.bunny(false);
   private final Recovered_2i.Part lopBunnyModel = Recovered_2g.bunny(true);
   private static final Map<Recovered_2i.Part, float[]> MODEL_Y = new IdentityHashMap<>();
   private final Property followDistance;
   static final String LEFT_SHOULDER = S.d("/+NGjIgVmXOOlwxttv5eU+j7XxgkOHISAtk=", -1784971145);
   static final String RIGHT_SHOULDER = S.d("jVrtJ9FkmZ6k+sd4lYiS87LZ3ytp8d2Png4PWQ==", -1588159776);
   static final String HEAD = S.d("HBcwD5PF7q0=", 1292497420);
   public static final String FOLLOW = S.d("zguo2aS8Fry17qRu", -1940247272);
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
   private final Recovered_2i.Part zzzModel = Recovered_2g.zzz();
   private static final float GROUND_SCALE = 1.5F;
   private final Recovered_2i.Part walkingCatModel = Recovered_2g.walkingCat();
   private boolean placed;
   private World placedIn;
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

   public Recovered_2e(Configuration var1) {
      this.halo = var1.get(
         S.d("6Vbi2B/cftNM82hhzTTuEYte", 394854735),
         S.d("tq+VO/BhsBo=", 1475653271),
         false,
         S.d("GD22C0xoafQDxFw+k0vIynOOL0owORtdIGLexR2mjUeisImn3V0Jx8FQasaIJA==", -1674190639)
      );
      this.haloColour = var1.get(
         S.d("uSaZDyca75Y7zLt1tGZBdQsL", -1700464359),
         S.d("9jQIThXOaFDc1Hj6YMCnEKsWkmBA6A==", -247215653),
         S.d("e0BPBDi2IBY=", 191245274),
         S.d("wy6A7qxecwbtAM95SACQrUsvx7cwCDDtrlZwIN2yD7hTiH21ISiRelhVLPh6MoE/", -1283540081),
         Recovered_2g.HALO_COLOURS
      );
      this.wings = var1.get(
         S.d("da4bGUAnSJQ3McAHHvdVyPD4", 1640511435),
         S.d("Kw8WXW3efjVbgLIZRUpPEfhdqANMcQ==", -348347347),
         false,
         S.d("K060ccC4G7Xw9w/GjlpruC3YcAYmhe3qvkv+86wAH2qEs4WTb2Y=", -1760656068)
      );
      this.wingColour = var1.get(
         S.d("Uup59H+OE5VLBFbXj4fIQr2P", 1708077421),
         S.d("ubUIyYiFwsWhjS2Hk8wjts+OyWaZCQ==", 674607046),
         S.d("TZz+RCPYxC+g+w==", -42875517),
         S.d("9cBKYcTL425+zfWTrzFzQaBSpuNtGV302+xj4Eion6nfDNaOxnp86XmteHR+QYG/B3GyQ+kZ/w+ryscbJ50=", -980372438),
         Recovered_2g.WING_COLOURS
      );
      this.flap = var1.get(
         S.d("n4X7o7/yTD56TC3Lw5Ra0LsD", 519114606),
         S.d("A83fvOYuuII=", -539529815),
         true,
         S.d("cVgBEOAednptBHdLUJEzBI9vPJYBhNUDMWjVFyKe4RgPztl9Sd85EUS0499Md79K8FWziVzQJJd/Bn8d", 322423178)
      );
      this.ears = var1.get(
         S.d("jMLD9fsNj+r7FV5MFPauPpjd", 682201000),
         S.d("gIKpxxpkEeTf27PmM6ccjg==", -21602440),
         false,
         S.d("y6SzCZA1SX7jojEUq0/VNf+69IayZ77w9cWG6AtH/OvxghEQ71ONNpbEWhU=", -1735177830)
      );
      this.earColour = var1.get(
         S.d("0DQbet9vNSU7nrJaXQKFDBQN", -50510629),
         S.d("mJfJDi3L8KijwqYqkw/NGE52e54=", 1221052036),
         S.d("n/R82zNiGSzboA==", 1734977660),
         S.d("RzlNVRNALYtPf6swmInDRNgKWO2Qtd56kNYSQiBLnZKluZEdNiwc+Qa9Ake9HMmL07vA3giPOTc=", 1491504797),
         Recovered_2g.EAR_COLOURS
      );
      this.pet = var1.get(
         S.d("urA5fohUxAWvRd/Gtxb2/okl", -1672053815),
         S.d("mZZB18Yy", 1626130639),
         false,
         S.d("sp6o/w1FT2xCyYMVnryiZElJpvSgTx64D+xw7Fo26nmykBWlfxxKTB7mRJzNCQ==", -583037735)
      );
      this.cape = var1.get(
         S.d("QQHJin/ahCUWIJgQ0cxoJQFj", 298074921),
         S.d("DT/ASXhL/Ik=", -1354284711),
         false,
         S.d("REwA8qJIuek50NPbkxjnZjSvw+guQe/D6qaBFA4I7nypmDKDyDhvOxu82tatiQXpv6v8aNGogsffQtqiZ1tQnWSjrXaC7PF72SM=", 1529762953)
      );
      this.capeSource = var1.get(
         S.d("NPhJXhQgiaw9Wl+VjiOgfMer", -1143379198),
         S.d("BFMmUdFgMGSKPCbhwT0nQw2DxTVaZdEX", -1833507080),
         "",
         S.d(
            "fYOo7q1v1pvbcsfMnWC9t3FiwW6hxsyrkJMmoYp9ost3s2YpXSBOxumscaMsMdXGr2XzE+ZyaKpb8y0zV8UvzMziCUMcRIpuaUwhVzhua2Z8iyf+zZ0EMyhufdITvqbOOEf/OXfu3h1i1hqDIzS3811U3a9n3qnIlkw=",
            -358792559
         )
      );
      this.capePresets = var1.get(
         S.d("VO/XhjyJji53CJZGP4+Ya4tr", -2089313893),
         S.d("zFYRSaKLJxC8o3mP6TMkEevi/rF+1Cua", -1782651811),
         DEFAULT_CAPES,
         S.d(
            "TLFFA0Ma5Hk7Rrd5UqcDDtD1194Af4HVIi2/aI0bDd3TepA/Tcb3X/xFIcBsGmk1HbW4nFvvhjAEU3rS8J7C/uleGeC2UzytKDNq0vX0CNWao7gkiJkQAkOYVJhAEs30COR3E8d5nB0Rv0872Pcsz7XwnbsPpIo0TrmE+s5/Qx/OsE50lpaIjjeJD4B7kvSW",
            1912584734
         )
      );
      this.capePick = var1.get(
         S.d("6ujcuxneyyikfkZA2f9Vwhg6", -947043851),
         S.d("Wzal2ICcB216kha4NFkeXMOavF2QnA==", -1398527735),
         "",
         S.d("/6EOJuF+R3KGVYpMiv/Ro5WD6v2JR8JOW0fba5bmJK9rGMcgdP+H9b+4eGVWWpsMjds7FBVfFWPcmA==", -810652050),
         new String[0]
      );
      this.refreshCapePicks();
      this.petType = var1.get(
         S.d("N6N8RphVkInyAjhjECChtXN/", -1787109027),
         S.d("nU+iLbLi4SAf1G6Np8327w==", 451544910),
         S.d("s5mRbxOc", -285334681),
         S.d(
            "2peo/6jZlKFUWmklC/mntHsbCHVpuF62DxDADuEUB7Od2jNFw5y60uEqdI4d1AgeFW8WHhgnEDzHUXxaQlQdbWK1YP8bwyk0Urp/j3UYEdbVRGtBQAYEBugqPbCoYeyVBkMgzA==",
            -2063379916
         ),
         new String[]{S.d("BAXGa9dn", 1035008951), S.d("15X5qQG+ijbQsg==", -730593363)}
      );
      this.catBreed = var1.get(
         S.d("XFmQS9exLFJGsoBzDH37cM4Y", 164387468),
         S.d("t+rrR4xbYiD670JQt8b8V4/7", -311312941),
         S.d("wAvCneMhA5KCPLcT", -906756797),
         S.d("Z8cbhJxsbWf1M8xzXqJfrBBgFitOOGVOqhYjKCP942I=", -13825617),
         Recovered_2g.CAT_BREEDS
      );
      this.bunnyBreed = var1.get(
         S.d("oHdiUadHkVSz/MC1BU/8e7nV", 322198149),
         S.d("OyzV9IS+3kvYus7oHoRRpqbnD3OxlA==", 759155826),
         S.d("4uU7OgaWsEGeDHikiQvSu5+Z0qAO6w==", -1678875836),
         S.d("aA3pBJeQZikG9xf7Wbe1As2g/UyF9bRsBbraNwKfX5l1jDYYabE=", -1467266559),
         Recovered_2g.BUNNY_BREEDS
      );
      this.bunnyEars = var1.get(
         S.d("/ZmO9/IIND6gd/hqqXinNKhG", -41972276),
         S.d("cFBiQt3NKfofckHDOXc6wP3BRJQ=", -1439913882),
         S.d("nDgCoCic", -1746332297),
         S.d(
            "At77C1PINSL0SSWtP0W2kpm+u2/6jgcFR2oqMh9HJ1GXw6yHpttj3JgLMhIUBQweScFIA8W+OGH0fJ3P6NaJCp9nA4rfIXy+w1k6z3nKPYccs4IgszMK85rAfjGVC1kOX3IHPfbm",
            -669260762
         ),
         new String[]{S.d("W6Amosvb", 2115104954), S.d("wh/3LFu/R1mzkfGYjBU=", 245705615)}
      );
      Property var2 = var1.getCategory(S.d("xmMfmFRetV2+pb3BeFDqThmZ", 1585285291)).remove(S.d("5vkg2EZjr100CAVz/kBTZQ==", 1675395959));
      this.shoulder = var1.get(
         S.d("K+Zxta2S4NdJLZqIEATPdOqw", -1269561287),
         S.d("njHdRkVxX8kah+GjYsSp/L5iezxuKdxa", 351773186),
         var2 != null && S.d("hiYuB3FzJteTyQ==", -105974121).equals(var2.getString())
            ? S.d("iNZ5dHVxSbr8Od9Z+A6cRNp+4ul5pTLGbceuUQ==", -1685020565)
            : S.d("cOr8OGe84DcIJmRwg91kVeypUCmWFYayc1E=", 616107965),
         S.d(
            "P8tsRW7Lf7lEqvOvCJ4CAVimOv/pc2CA/4s5m73c36JyETx/LkFW5ZZJIK7ChsiX1woNmCv8IYjCAn2CM7pJWYzPWd8nmHyyxlks0j7dvjl6wKFtPW+Ea3lT5fSrZ5wRg0y50enPVlZYLDf4LV535/sGcV9Quiiagjcddlw+GkA1l3tcnrXNlfrvqF/q/Y1HAukEUk707PfdHzDK21w3d54L1qq+4Tt9fPJ8X32l18BU6rYLuloSQ8GIXF8BnyJPs4YSm4pPeyrdj+oLdrB4cArtEIyiMOktPMJFyqd1GTxJAKeyTtOj4HsocbtJC7JkUGYKwhYRolH8aIM2wZoGr+mpsZTcD/dDo0j82trHU2IYO2lts715HQ==",
            -349269272
         ),
         new String[]{
            S.d("oHdqy/LKzt1DKyfhXmZg0c070V77W4HuNps=", -608256281),
            S.d("vp2R50KWGfElmTKi7D4AugNgPWJVqNoUSK0jfw==", 1859571224),
            S.d("hQruYb2yPdg=", 19239540),
            S.d("O9OYGgUAdvkWIGrb", -2007714907)
         }
      );
      this.followDistance = var1.get(
         S.d("JvPIBHt46sWyYxUWnYb2RsVy", -1765980777),
         S.d("mj0FZUEjEcpkT6MYts48epld9/LfgVfYTsOEhxPv", -1962484743),
         3.0,
         S.d("CTwT6UxIgQ79NRrr5Jej0D1njDGuU3GXC9A2cThakK1p/jpN6/wuG5BhqrPXJVT8oRbTyS+2HDTkyQ9OSXdjapaBpSQeksCPnti8/qQz6n98fwsM", -1953897541),
         1.5,
         10.0
      );
      instance = this;
   }

   private Recovered_2e.Loadout selfLoadout() {
      Recovered_2e.Loadout var1 = new Recovered_2e.Loadout();
      var1.halo = on(this.halo, S.d("+sEI8p4myak=", 325216572));
      var1.haloColour = this.haloColour.getString();
      var1.wings = on(this.wings, S.d("OWHa/QXtMsFhU9t6L0nrCuKG9a3inw==", 303686276));
      var1.wingColour = this.wingColour.getString();
      var1.flap = this.flap.getBoolean();
      var1.ears = on(this.ears, S.d("qlYCcrIoYOvRJOAk8b6BEQ==", -1356214287));
      var1.earColour = this.earColour.getString();
      var1.pet = on(this.pet, S.d("GbYIIV+B", -1798886700));
      var1.petType = this.petType.getString();
      var1.catBreed = this.catBreed.getString();
      var1.bunnyBreed = this.bunnyBreed.getString();
      var1.bunnyEars = this.bunnyEars.getString();
      var1.shoulder = this.shoulder.getString();
      var1.cape = on(this.cape, S.d("nMg8R1585Z0=", -1791525903));
      var1.capeSource = this.capeSource.getString();
      return var1;
   }

   private String wireLoadout() {
      Recovered_2e.Loadout var1 = new Recovered_2e.Loadout();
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

   public ResourceLocation capeCardTexture(String var1) {
      Recovered_2e.CapeTex var2 = this.capeTexture(var1);
      return var2 == null ? null : var2.loc;
   }

   public static int swatchColour(String var0, String var1) {
      if (S.d("jFmxBunnhtU=", 2089399872).equals(var0)) {
         return Recovered_2g.wingSwatch(var1);
      } else {
         return S.d("frs+0fiL", 434699408).equals(var0) ? Recovered_2g.earSwatch(var1) : Recovered_2g.haloSwatch(var1);
      }
   }

   public void drawPetThumb(boolean var1, String var2, boolean var3, float var4, float var5, float var6, float var7, float var8) {
      Recovered_2i.Part var9 = var1 ? (var3 ? this.lopBunnyModel : this.bunnyModel) : this.catModel;
      Recovered_2h.reset(var9);
      Recovered_2h.sitting(var9, 0.0F, var1);
      var9.px = 0.0F;
      var9.py = 0.0F;
      var9.pz = 0.0F;
      float[] var10 = modelBounds(var9);
      float var11 = var6 / Math.max(1.0F, var10[1] - var10[0]);
      float var12 = (var10[0] + var10[1]) * 0.5F;
      Recovered_2g.eyes = 0;
      GlStateManager.pushMatrix();
      GlStateManager.translate(var4, var5, 60.0F);
      GlStateManager.scale(var11, var11, var11);
      GlStateManager.rotate(var8, 1.0F, 0.0F, 0.0F);
      GlStateManager.rotate(var7, 0.0F, 1.0F, 0.0F);
      GlStateManager.translate(0.0F, -var12, 0.0F);
      GlStateManager.disableTexture2D();
      GlStateManager.disableLighting();
      GlStateManager.disableCull();
      GlStateManager.enableDepth();
      GL11.glEnable(2929);
      GlStateManager.depthMask(true);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      Recovered_2i.render(var9, var1 ? Recovered_2g.bunnyPainter(var2) : Recovered_2g.catPainter(var2));
      GlStateManager.popMatrix();
      GlStateManager.clear(256);
      GlStateManager.disableDepth();
      GlStateManager.depthMask(true);
      GlStateManager.enableCull();
      GlStateManager.enableTexture2D();
      GlStateManager.disableLighting();
      GlStateManager.enableBlend();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private static float[] modelBounds(Recovered_2i.Part var0) {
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

   private static void yExtent(Recovered_2i.Part var0, float var1, float var2, float[] var3) {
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

      for (Recovered_2i.Part var11 : var0.children) {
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
         Minecraft var2 = Minecraft.getMinecraft();
         Map var3 = var2.getRenderManager() == null ? null : GameAccess.skinMap(var2.getRenderManager());
         if (!this.layerAdded && var3 != null) {
            for (RenderPlayer var5 : var3.values()) {
               List var6 = GameAccess.layers(var5);
               if (var6 != null) {
                  var6.add(new Recovered_2e.Layer(var5));
               }
            }

            this.layerAdded = true;
         }

         if (++this.syncTicks >= 20) {
            this.syncTicks = 0;
            EntityPlayerSP var10 = var2.thePlayer;
            if (var10 != null && var2.theWorld != null) {
               ArrayList var11 = new ArrayList();
               String var12 = var10.getUniqueID().toString();

               for (Object var8 : var2.theWorld.playerEntities) {
                  if (var8 instanceof EntityPlayer && var8 != var10) {
                     EntityPlayer var9 = (EntityPlayer)var8;
                     if (var9.getDistanceSqToEntity(var10) <= 9216.0) {
                        var11.add(var9.getUniqueID().toString());
                        if (var11.size() >= 100) {
                           break;
                        }
                     }
                  }
               }

               Recovered_2f.get().update(var12, SnowyName.key(var2.mcDataDir), this.wireLoadout(), var11.toArray(new String[0]));
            }
         }
      }
   }

   private static boolean on(Property var0, String var1) {
      return var0.getBoolean() || var1.equals(previewing);
   }

   private Recovered_2e.CapeTex capeTexture(String var1) {
      String var2 = var1 == null ? "" : var1.trim();
      if (var2.isEmpty()) {
         return null;
      }

      Recovered_2e.CapeTex var3 = this.capeTextures.get(var2);
      if (var3 != null) {
         return var3;
      }

      final Recovered_2e.CapeTex var4 = new Recovered_2e.CapeTex();
      String var5 = var2.matches(S.d("30Unwku/gKJaQWiLOTh/irgn8JR65SiQXLA9JSYeRE+5CS4k", -1741883946))
         ? S.d("xCYxonGl6k8NTFJZDaUFCUY1qt+xzKxQg9hkj60mUZ8n6NxlaBmVEvbW+BzJqWtM1xgs25rDf4g=", -1878400721) + var2 + S.d("2E95HrSGe9Q=", 633763877)
         : var2;
      var4.loc = new ResourceLocation(S.d("dJxgxD1kzXCAwYOKLa7/WEMiFwAPKg==", -10373228) + Integer.toHexString(var2.hashCode()));

      try {
         Minecraft.getMinecraft().getTextureManager().loadTexture(var4.loc, new ThreadDownloadImageData(null, var5, null, new IImageBuffer() {
            public BufferedImage parseUserSkin(BufferedImage var1) {
               var4.w = var1.getWidth();
               var4.h = var1.getHeight();
               return var1;
            }

            public void skinAvailable() {
            }
         }));
         this.capeTextures.put(var2, var4);
         return var4;
      } catch (Throwable var7) {
         return null;
      }
   }

   private void renderCape(AbstractClientPlayer var1, ModelPlayer var2, Recovered_2e.CapeTex var3, float var4) {
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      Minecraft.getMinecraft().getTextureManager().bindTexture(var3.loc);
      GlStateManager.pushMatrix();
      GlStateManager.translate(0.0F, 0.0F, 0.125F);
      double var5 = lerp(var1.prevChasingPosX, var1.chasingPosX, var4) - lerp(var1.prevPosX, var1.posX, var4);
      double var7 = lerp(var1.prevChasingPosY, var1.chasingPosY, var4) - lerp(var1.prevPosY, var1.posY, var4);
      double var9 = lerp(var1.prevChasingPosZ, var1.chasingPosZ, var4) - lerp(var1.prevPosZ, var1.posZ, var4);
      float var11 = var1.prevRenderYawOffset + (var1.renderYawOffset - var1.prevRenderYawOffset) * var4;
      double var12 = MathHelper.sin(var11 * (float) (Math.PI / 180.0));
      double var14 = -MathHelper.cos(var11 * (float) (Math.PI / 180.0));
      float var16 = MathHelper.clamp_float((float)var7 * 10.0F, -6.0F, 32.0F);
      float var17 = MathHelper.clamp_float((float)(var5 * var12 + var9 * var14) * 100.0F, 0.0F, 150.0F);
      float var18 = MathHelper.clamp_float((float)(var5 * var14 - var9 * var12) * 100.0F, -20.0F, 20.0F);
      float var19 = var1.prevCameraYaw + (var1.cameraYaw - var1.prevCameraYaw) * var4;
      float var20 = var1.prevDistanceWalkedModified + (var1.distanceWalkedModified - var1.prevDistanceWalkedModified) * var4;
      var16 += MathHelper.sin(var20 * 6.0F) * 32.0F * var19;
      if (var1.isSneaking()) {
         var16 += 25.0F;
      }

      GlStateManager.rotate(6.0F + var17 / 2.0F + var16, 1.0F, 0.0F, 0.0F);
      GlStateManager.rotate(var18 / 2.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.rotate(-var18 / 2.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(180.0F, 0.0F, 1.0F, 0.0F);
      if (var3.h > 0 && (double)var3.w / var3.h > 2.04) {
         if (this.optifineCape == null) {
            this.optifineCape = new ModelRenderer(var2, 0, 0);
            this.optifineCape.setTextureSize(46, 22);
            this.optifineCape.addBox(-5.0F, 0.0F, -1.0F, 10, 16, 1, 0.0F);
         }

         this.optifineCape.render(0.0625F);
      } else {
         var2.renderCape(0.0625F);
      }

      GlStateManager.popMatrix();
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
         EntityPlayerSP var5 = Minecraft.getMinecraft().thePlayer;
         if (var5 != null) {
            double var6 = var5.posX - var5.lastTickPosX;
            double var8 = var5.posZ - var5.lastTickPosZ;
            double var10 = var5.posY - var5.lastTickPosY;
            this.updateMood(var4, var6 * var6 + var8 * var8 > 1.0E-5 || Math.abs(var10) > 0.01);
            if (on(this.wings, S.d("Sf95AS0+rUNWonu1BStUrP4msznbYg==", -699889692))) {
               boolean var12 = var6 * var6 + var8 * var8 > 0.0025;
               boolean var13 = !var5.onGround && var10 < -0.2;
               boolean var14 = var5.isSneaking();
               float var15 = Math.min(1.0F, var4 * 6.0F);
               this.foldWeight = this.foldWeight + ((var14 ? 1.0F : 0.0F) - this.foldWeight) * var15;
               this.glideWeight = this.glideWeight + ((var13 && !var14 ? 1.0F : 0.0F) - this.glideWeight) * var15;
               this.flapWeight = this.flapWeight + (((var12 || !var5.onGround) && !var13 && !var14 ? 1.0F : 0.0F) - this.flapWeight) * var15;
               this.flapPhase = (this.flapPhase + var4 / (var5.isSprinting() ? 0.55F : 0.85F)) % 1.0F;
               float[] var16 = Recovered_2h.idleWings(this.seconds);
               float[] var17 = Recovered_2h.flap(this.flapPhase);
               float[] var18 = Recovered_2h.glideWings(this.seconds);
               float[] var19 = Recovered_2h.foldedWings();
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
      } else if (on(this.pet, S.d("sfF4mrFx", -639844436)) && this.sleep == 0.0F && this.random.nextFloat() < var1 / 30.0F) {
         this.happyLeft = 2.0F;
      }
   }

   private void drawPet(Recovered_2e.Loadout var1, float var2, float var3, float var4) {
      boolean var5 = S.d("/L5MVfh0ZUrSzg==", 2049151404).equals(var1.petType);
      boolean var6 = S.d("XOGY0wh0", -1482722127).equals(var1.bunnyEars);
      Recovered_2i.Part var7 = var5 ? (var6 ? this.lopBunnyModel : this.bunnyModel) : this.catModel;
      boolean var8 = !var5 && this.sleep > 0.5F;
      Recovered_2i.Part var9 = var8 ? this.walkingCatModel : var7;
      float var10 = 0.0F;
      if (var8) {
         var10 = Recovered_2h.catLying(var9, (this.sleep - 0.5F) * 2.0F, this.seconds);
      } else {
         Recovered_2h.sitting(var9, this.seconds, var5);
         if (this.sleep > 0.0F) {
            if (var5) {
               Recovered_2h.bunnySleep(var9, this.sleep, this.seconds, var6);
            } else {
               Recovered_2h.drowsy(var9, this.sleep * 2.0F);
            }
         } else if (this.happyLeft > 0.0F) {
            var10 = -Recovered_2h.happy(var9, 1.0F - this.happyLeft / 2.0F, var5, this.seconds);
         }
      }

      var9.px = var3;
      var9.py = var4 + var10;
      var9.pz = 0.0F;
      float var11 = Math.max(0.0F, -var10);
      if (!this.shadowOff) {
         Recovered_2i.shadow(var3, var4 - 0.15F, var8 ? -1.0F : 0.5F, (var8 ? 4.5F : 3.6F) * (1.0F - var11 * 0.12F), 0.38F * (1.0F - var11 * 0.2F));
      }

      Recovered_2g.eyes = this.sleep > 0.3F ? 3 : (this.happyLeft > 0.0F ? 2 : (Recovered_2h.blink(this.seconds) ? 1 : 0));
      Recovered_2i.render(var9, var5 ? Recovered_2g.bunnyPainter(var1.bunnyBreed) : Recovered_2g.catPainter(var1.catBreed));
      Recovered_2g.eyes = 0;
      if (this.sleep > 0.6F) {
         this.zzzModel.px = var3 + 1.0F;
         this.zzzModel.py = var4 + var10 + (var5 ? -10.0F : -9.0F);
         this.zzzModel.pz = var5 ? -1.0F : -4.0F;
         Recovered_2h.zzz(this.zzzModel, this.seconds, (this.sleep - 0.6F) / 0.4F);
         Recovered_2i.render(this.zzzModel, Recovered_2g.Z_PAINTER);
      }
   }

   private boolean following() {
      return on(this.pet, S.d("ceR/hS+i", -1482795359)) && S.d("d5HT1doZcpJeKs4V", -1155460662).equals(this.shoulder.getString());
   }

   @SubscribeEvent
   public void onPetTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Minecraft var2 = Minecraft.getMinecraft();
         if (var2.thePlayer != null && var2.theWorld != null && this.following()) {
            EntityPlayerSP var3 = var2.thePlayer;
            this.prevPetX = this.petX;
            this.prevPetY = this.petY;
            this.prevPetZ = this.petZ;
            this.prevPetYaw = this.petYaw;
            this.prevWalkPhase = this.walkPhase;
            double var4 = var3.posX - this.petX;
            double var6 = var3.posZ - this.petZ;
            double var8 = Math.sqrt(var4 * var4 + var6 * var6);
            double var10 = this.followDistance.getDouble(3.0);
            double var12 = var10 * 0.55;
            boolean var14 = var3.capabilities.isFlying;
            if (this.placed && this.placedIn == var2.theWorld && !(var8 > var10 + 12.0) && !(Math.abs(var3.posY - this.petY) > 8.0)) {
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
                  double var27 = Double.isNaN(var26) ? var3.posY : Math.max(var26, var3.posY);
                  this.petY = this.petY + (var27 - this.petY) * 0.25;
                  this.petFloor = var26;
                  this.petYaw = this.petYaw + MathHelper.wrapAngleTo180_float(var23 - this.petYaw) * (this.walking ? 0.35F : 0.12F);
               } else {
                  if (var3.onGround) {
                     double[] var15 = this.trail.peekLast();
                     if (var15 == null || sq(var3.posX - var15[0], var3.posZ - var15[2]) > 0.25) {
                        this.trail.addLast(new double[]{var3.posX, var3.posY, var3.posZ});
                        if (this.trail.size() > 400) {
                           this.trail.removeFirst();
                        }
                     }
                  }

                  if (var8 > var10) {
                     if (!this.walking) {
                        while (this.trail.size() > 1 && sq(var3.posX - this.trail.peekFirst()[0], var3.posZ - this.trail.peekFirst()[2]) > var8 * var8 + 0.25) {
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
                     if (var3.onGround) {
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

                  this.petYaw = this.petYaw + MathHelper.wrapAngleTo180_float(var22 - this.petYaw) * (this.walking ? 0.35F : 0.12F);
               }
            } else if (!var14 && !var3.onGround) {
               this.walking = false;
            } else {
               this.place(var2, var3, var12, var14);
            }
         } else {
            this.placed = false;
         }
      }
   }

   private void place(Minecraft var1, EntityPlayer var2, double var3, boolean var5) {
      double var6 = Math.toRadians(var2.rotationYaw);
      this.petX = var2.posX;
      this.petZ = var2.posZ;
      this.petY = var2.posY;
      if (!var5) {
         double var8 = floor(var1, var2.posX, var2.posZ, var2.posY + 0.5);
         this.petY = Double.isNaN(var8) ? var2.posY : var8;
      }

      for (double var11 : new double[]{0.0, Math.PI / 2, -Math.PI / 2, Math.PI}) {
         double var13 = var2.posX + Math.sin(var6 + var11) * var3;
         double var15 = var2.posZ - Math.cos(var6 + var11) * var3;
         double var17 = floor(var1, var13, var15, var2.posY + 0.5);
         if (var5 || !Double.isNaN(var17) && var2.posY - var17 < 2.5) {
            this.petX = var13;
            this.petZ = var15;
            this.petY = var5 ? var2.posY : var17;
            break;
         }
      }

      this.prevPetX = this.petX;
      this.prevPetY = this.petY;
      this.prevPetZ = this.petZ;
      this.petYaw = this.prevPetYaw = var2.rotationYaw;
      this.petFloor = floor(var1, this.petX, this.petZ, this.petY + 0.5);
      this.walking = false;
      this.fallSpeed = 0.0;
      this.placed = true;
      this.placedIn = var1.theWorld;
      this.trail.clear();
   }

   private static double floor(Minecraft var0, double var1, double var3, double var5) {
      double var7 = Double.NaN;

      for (int var9 = 0; var9 < 4; var9++) {
         double var10 = var1 + ((var9 & 1) == 0 ? -0.3 : 0.3);
         double var12 = var3 + ((var9 & 2) == 0 ? -0.3 : 0.3);

         for (int var14 = (int)Math.floor(var5); var14 >= 0 && var14 > var5 - 64.0; var14--) {
            BlockPos var15 = new BlockPos(Math.floor(var10), var14, Math.floor(var12));
            IBlockState var16 = var0.theWorld.getBlockState(var15);
            AxisAlignedBB var17 = var16.getBlock().getCollisionBoundingBox(var0.theWorld, var15, var16);
            if (var17 != null && var17.maxY <= var5) {
               if (Double.isNaN(var7) || var17.maxY > var7) {
                  var7 = var17.maxY;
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

   private double walkTrail(Minecraft var1, double var2, EntityPlayer var4) {
      if (this.straightClear(var1, var4)) {
         double var24 = var4.posX - this.petX;
         double var25 = var4.posZ - this.petZ;
         double var9 = Math.sqrt(var24 * var24 + var25 * var25);
         double var11 = Math.min(var9, var2);
         if (var11 <= 0.001) {
            return 0.0;
         }

         this.petX += var24 / var9 * var11;
         this.petZ += var25 / var9 * var11;
         this.moveYaw = (float)(Math.atan2(var25, var24) * 180.0 / Math.PI) - 90.0F;
         double var13 = var9 - var11;

         while (!this.trail.isEmpty() && sq(var4.posX - this.trail.peekFirst()[0], var4.posZ - this.trail.peekFirst()[2]) > var13 * var13) {
            this.trail.removeFirst();
         }

         return var11;
      } else {
         double var5 = 0.0;

         while (var2 - var5 > 0.001) {
            double[] var7 = this.trail.peekFirst();
            double var8 = var7 != null ? var7[0] : var4.posX;
            double var10 = var7 != null ? var7[2] : var4.posZ;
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

   private boolean straightClear(Minecraft var1, EntityPlayer var2) {
      double var3 = var2.posX - this.petX;
      double var5 = var2.posZ - this.petZ;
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
         BlockPos var9 = new BlockPos(Math.floor(var1), var8, Math.floor(var3));
         IBlockState var10 = var0.theWorld.getBlockState(var9);
         if (var10.getBlock().getCollisionBoundingBox(var0.theWorld, var9, var10) != null) {
            return true;
         }
      }

      return false;
   }

   private static double ground(Minecraft var0, double var1, double var3, double var5) {
      int var7 = (int)Math.floor(var5 + 0.5);

      for (int var8 = var7; var8 > var7 - 6; var8--) {
         BlockPos var9 = new BlockPos(Math.floor(var1), var8, Math.floor(var3));
         IBlockState var10 = var0.theWorld.getBlockState(var9);
         AxisAlignedBB var11 = var10.getBlock().getCollisionBoundingBox(var0.theWorld, var9, var10);
         if (var11 != null && var11.maxY <= var5 + 0.6) {
            return var11.maxY;
         }
      }

      return var5;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (this.placed && this.following() && var2.thePlayer != null && var2.theWorld != null) {
         float var3 = var1.partialTicks;
         double var4 = this.prevPetX + (this.petX - this.prevPetX) * var3;
         double var6 = this.prevPetY + (this.petY - this.prevPetY) * var3;
         double var8 = this.prevPetZ + (this.petZ - this.prevPetZ) * var3;
         if (!SnowyHooks.worldDepthIntact()) {
            Object var10 = var2.getRenderViewEntity() != null ? var2.getRenderViewEntity() : var2.thePlayer;
            if (var10 != null && var2.theWorld.rayTraceBlocks(var10.getPositionEyes(var3), new Vec3(var4, var6 + 0.3, var8), false, true, false) != null) {
               return;
            }
         }

         float var25 = this.prevPetYaw + MathHelper.wrapAngleTo180_float(this.petYaw - this.prevPetYaw) * var3;
         float var11 = (this.prevWalkPhase + (this.walkPhase - this.prevWalkPhase) * var3) / (float) (Math.PI * 2);
         boolean var12 = S.d("6f/kgkwIcMLTfQ==", -888595713).equals(this.petType.getString());
         Recovered_2i.Part var13 = S.d("ZA6fp3tQ", 2052475028).equals(this.bunnyEars.getString()) ? this.lopBunnyModel : this.bunnyModel;
         double var14 = 0.0;
         if (var12) {
            Recovered_2h.reset(var13);
            if (this.walking) {
               var14 = Recovered_2h.bunnyHop(var13, var11) * 0.35;
            }
         }

         RenderManager var16 = var2.getRenderManager();
         GlStateManager.pushMatrix();

         try {
            GlStateManager.translate(var4 - var16.viewerPosX, var6 + var14 - var16.viewerPosY, var8 - var16.viewerPosZ);
            GlStateManager.rotate(180.0F - var25, 0.0F, 1.0F, 0.0F);
            GlStateManager.scale(-1.0F, -1.0F, 1.0F);
            float var17 = 0.09375F;
            GlStateManager.scale(var17, var17, var17);
            var2.entityRenderer.enableLightmap();
            int var18 = var2.theWorld.getCombinedLight(new BlockPos(var4, var6 + 0.3, var8), 0);
            OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, var18 % 65536, var18 / 65536);
            GlStateManager.disableTexture2D();
            GlStateManager.disableLighting();
            GlStateManager.disableCull();
            GlStateManager.enableDepth();
            GL11.glEnable(2929);
            GL11.glDepthFunc(515);
            GlStateManager.depthMask(true);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            double var19 = Double.isNaN(this.petFloor) ? 99.0 : var6 - this.petFloor;
            this.shadowOff = var19 > 0.05;
            if (this.shadowOff) {
               if (var19 < 6.0) {
                  float var21 = (float)(1.0 - var19 / 6.0);
                  Recovered_2i.shadow(
                     0.0F, (float)((var19 + var14) / var17) - 0.15F, var12 ? 0.5F : 0.0F, (var12 ? 3.6F : 4.5F) * (0.5F + var21 * 0.5F), 0.38F * var21
                  );
               }
            } else if (this.walking) {
               float var26 = (float)(var14 / var17);
               Recovered_2i.shadow(
                  0.0F, var26 - 0.15F, var12 ? 0.5F : 0.0F, (var12 ? 3.6F : 4.5F) * (1.0F - (float)var14 * 1.4F), 0.38F * (1.0F - (float)var14 * 2.0F)
               );
            }

            if (this.walking && !var12) {
               this.walkingCatModel.px = this.walkingCatModel.pz = 0.0F;
               Recovered_2h.catWalk(this.walkingCatModel, var11, this.seconds);
               Recovered_2g.eyes = Recovered_2h.blink(this.seconds) ? 1 : 0;
               Recovered_2i.render(this.walkingCatModel, Recovered_2g.catPainter(this.catBreed.getString()));
               Recovered_2g.eyes = 0;
            } else if (this.walking) {
               var13.px = var13.py = var13.pz = 0.0F;
               Recovered_2i.render(var13, Recovered_2g.bunnyPainter(this.bunnyBreed.getString()));
            } else {
               this.drawPet(this.selfLoadout(), 0.0F, 0.0F, 0.0F);
            }

            if (var12) {
               Recovered_2h.reset(var13);
            }
         } finally {
            this.shadowOff = false;
            GlStateManager.enableCull();
            GlStateManager.enableTexture2D();
            var2.entityRenderer.disableLightmap();
            GlStateManager.popMatrix();
         }
      }
   }

   private static final class CapeTex {
      ResourceLocation loc;
      volatile int w;
      volatile int h;

      private CapeTex() {
      }
   }

   private final class Layer implements LayerRenderer<AbstractClientPlayer> {
      private final RenderPlayer renderer;

      Layer(RenderPlayer var2) {
         this.renderer = var2;
      }

      public void doRenderLayer(AbstractClientPlayer var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
         if (!Uninject.off() && !var1.isInvisible()) {
            boolean var9 = var1 == Minecraft.getMinecraft().thePlayer;
            Recovered_2e.Loadout var10 = var9 ? Recovered_2e.this.selfLoadout() : Recovered_2f.get().forPlayer(var1.getUniqueID());
            if (var10 != null && var10.any()) {
               ModelPlayer var11 = this.renderer.getMainModel();
               if (var10.cape && !var10.capeSource.isEmpty()) {
                  Recovered_2e.CapeTex var12 = Recovered_2e.this.capeTexture(var10.capeSource);
                  if (var12 != null) {
                     Recovered_2e.this.renderCape(var1, var11, var12, var4);
                  }
               }

               GlStateManager.pushMatrix();
               if (var1.isSneaking()) {
                  GlStateManager.translate(0.0F, 0.2F, 0.0F);
               }

               GlStateManager.disableTexture2D();
               GlStateManager.disableLighting();
               GlStateManager.disableCull();
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               String var16 = var10.shoulder;
               boolean var13 = var10.pet && S.d("uTy5sRG7Fhg=", 1886131267).equals(var16);
               boolean var14 = var10.pet && !S.d("vrijw4155Fg=", -1569937378).equals(var16) && !S.d("zpBQq4s6oDei3qWo", 874467782).equals(var16);
               if (var10.halo || var10.ears || var13) {
                  GlStateManager.pushMatrix();
                  var11.bipedHead.postRender(var8);
                  GlStateManager.scale(var8, var8, var8);
                  if (var10.halo) {
                     Recovered_2e.this.haloModel.py = (var13 ? -21.0F : -11.5F) + (float)Math.sin(var5 * 0.08F) * 0.4F;
                     Recovered_2e.this.haloModel.ry = var5 * 1.5F;
                     Recovered_2i.render(Recovered_2e.this.haloModel, Recovered_2g.haloPainter(var10.haloColour));
                  }

                  if (var10.ears) {
                     Recovered_2i.render(Recovered_2e.this.earsModel, Recovered_2g.earPainter(var10.earColour));
                  }

                  if (var13) {
                     Recovered_2e.this.drawPet(var10, var5, 0.0F, -8.0F);
                  }

                  GlStateManager.popMatrix();
               }

               if (var10.wings || var14) {
                  GlStateManager.pushMatrix();
                  var11.bipedBody.postRender(var8);
                  GlStateManager.scale(var8, var8, var8);
                  if (var10.wings) {
                     if (var10.flap) {
                        Recovered_2h.applyWings(
                           Recovered_2e.this.rightWing, Recovered_2e.this.leftWing, Recovered_2e.this.wingSpread, Recovered_2e.this.wingLift
                        );
                     } else {
                        Recovered_2h.applyWings(Recovered_2e.this.rightWing, Recovered_2e.this.leftWing, 30.0F, 0.0F);
                     }

                     Recovered_2i.Painter var15 = Recovered_2g.wingPainter(var10.wingColour);
                     Recovered_2i.render(Recovered_2e.this.rightWing, var15);
                     Recovered_2i.render(Recovered_2e.this.leftWing, var15);
                  }

                  if (var14) {
                     Recovered_2e.this.drawPet(var10, var5, S.d("KloYe+OcdmLr6bHeF5lnUFkpILI/fkvrSXZCDQ==", 869656099).equals(var16) ? -6.0F : 6.0F, 0.0F);
                  }

                  GlStateManager.popMatrix();
               }

               if (var9 && S.d("Y0HsRDNP", 563375693).equals(Recovered_2e.previewing) && S.d("azxS7XmVvkamFxAE", 1270889631).equals(var16)) {
                  GlStateManager.pushMatrix();
                  GlStateManager.scale(var8, var8, var8);
                  GlStateManager.translate(15.0F, 24.0F, 3.0F);
                  GlStateManager.scale(1.5F, 1.5F, 1.5F);
                  Recovered_2e.this.drawPet(var10, var5, 0.0F, 0.0F);
                  GlStateManager.popMatrix();
               }

               GlStateManager.enableCull();
               GlStateManager.enableLighting();
               GlStateManager.enableTexture2D();
               GlStateManager.popMatrix();
            }
         }
      }

      public boolean shouldCombineTextures() {
         return false;
      }
   }

   public static final class Loadout {
      boolean halo;
      String haloColour = S.d("LQdf9H749gQ=", 65704053);
      boolean wings;
      String wingColour = S.d("UJlMU1C87WdsHA==", -2086721151);
      boolean flap = true;
      boolean ears;
      String earColour = S.d("FN4s5d4YuARnAw==", 1780616927);
      boolean pet;
      String petType = S.d("EBaczeSt", -274195208);
      String catBreed = S.d("YeNvfySpEmTeW0rg", 97840137);
      String bunnyBreed = S.d("FiyiKJyqA1mtl/5gfBmj8sY/LxPKHg==", 37090092);
      String bunnyEars = S.d("Akfd0k0N", 700713140);
      String shoulder = S.d("6JvWH5XjVxPD+WtIsEEAPtl68Wj8MrImIEI=", 571819952);
      boolean cape;
      String capeSource = "";

      boolean any() {
         return this.halo || this.wings || this.ears || this.pet || this.cape && !this.capeSource.isEmpty();
      }

      String toWire() {
         JsonObject var1 = new JsonObject();
         if (this.halo) {
            var1.addProperty(S.d("j8hPdw==", -1254753967), 1);
            var1.addProperty(S.d("6Emfog==", -972695429), this.haloColour);
         }

         if (this.wings) {
            var1.addProperty(S.d("HfNQnQ==", 1893628539), 1);
            var1.addProperty(S.d("pZMXgg==", -288627856), this.wingColour);
            if (this.flap) {
               var1.addProperty(S.d("iInQHA==", 1719007005), 1);
            }
         }

         if (this.ears) {
            var1.addProperty(S.d("fBpEAw==", 1675812574), 1);
            var1.addProperty(S.d("fn0VwA==", 1587078886), this.earColour);
         }

         if (this.pet) {
            var1.addProperty(S.d("5cgi6Q==", 1909199481), 1);
            var1.addProperty(S.d("vG5e6A==", -219017232), this.petType);
            var1.addProperty(S.d("XCw30w==", -84859491), this.catBreed);
            var1.addProperty(S.d("XNszMw==", -1453574958), this.bunnyBreed);
            var1.addProperty(S.d("wRkbIA==", -1398081321), this.bunnyEars);
            var1.addProperty(S.d("lOlEUQ==", 1058734199), this.shoulder);
         }

         if (this.cape && !this.capeSource.isEmpty()) {
            var1.addProperty(S.d("yRgzbA==", -755211253), 1);
            var1.addProperty(S.d("IoFyTQ==", 359015267), this.capeSource);
         }

         return var1.toString();
      }

      static Recovered_2e.Loadout fromWire(String var0) {
         Recovered_2e.Loadout var1 = new Recovered_2e.Loadout();

         try {
            JsonObject var2 = new JsonParser().parse(var0).getAsJsonObject();
            var1.halo = var2.has(S.d("J/+Yiw==", -958167118));
            var1.haloColour = str(var2, S.d("9fuylw==", 2096702038), var1.haloColour);
            var1.wings = var2.has(S.d("FlQdDw==", 890017532));
            var1.wingColour = str(var2, S.d("xlKi1A==", -1092789139), var1.wingColour);
            var1.flap = var2.has(S.d("w+n/Bw==", 1293429219));
            var1.ears = var2.has(S.d("82aLxQ==", -1935679702));
            var1.earColour = str(var2, S.d("jUPtwA==", -1248620173), var1.earColour);
            var1.pet = var2.has(S.d("fqnyHg==", 489277717));
            var1.petType = str(var2, S.d("rYAyRQ==", 954869194), var1.petType);
            var1.catBreed = str(var2, S.d("iJtQYw==", -600387637), var1.catBreed);
            var1.bunnyBreed = str(var2, S.d("Z64g1w==", -1793694561), var1.bunnyBreed);
            var1.bunnyEars = str(var2, S.d("EURGmQ==", -882176841), var1.bunnyEars);
            var1.shoulder = str(var2, S.d("knHzUQ==", -1073428386), var1.shoulder);
            var1.cape = var2.has(S.d("N/hLHA==", -1495331887));
            var1.capeSource = str(var2, S.d("K/cIbA==", 1391514376), var1.capeSource);
         } catch (Throwable var3) {
         }

         return var1;
      }

      private static String str(JsonObject var0, String var1, String var2) {
         return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsString() : var2;
      }
   }
}
