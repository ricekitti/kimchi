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

public final class Recovered_1c {
   public static final String CAT = S.d("RdhIyr+1bAL7x3VxxDJp3PXT", 955547282);
   public static final String HALO = S.d("oc30AUZG0as=", 1038525397);
   public static final String WINGS = S.d("5MOz5OXB7Sv2WD3P/+h6ostkcsDAZQ==", -746371848);
   public static final String EARS = S.d("klqCeIQ4L3YHAFW9NH2McQ==", -1945083088);
   public static final String PET = S.d("CeKz2VHu", 782643854);
   public static final String CAPE = S.d("yZzoHAEmyfw=", 478007650);
   private static final String[] DEFAULT_CAPES = new String[]{
      S.d(
         "gxRqMKmQBq2XX0xfzloH+xCLBJwafjRK7/xbQTJIC2yRelihghVdq+VpJey6tPmGKZKLyXvbvzr9R4lQoAoarzUhODjKYn+QA/e1f2D1ghjEsA6K5HsZEeYawYADZYp7R4LQVoOSbxDoHMg/+RCQK4bf7UN9tRRMYAnD6LAlDfkEvzdrCxzPoNStTKhPmXjFdXxMkB4fXB53VHz1S5vLass/WnuCVFNAphAuWAtyfXNL6H0sJpMvd55pP5HvZWOTmo/WZcPbPAsKk2SQaF1cwpLC6fZ6pdBlyr4eRgg2L8bAFVfyrxCIiw==",
         -1084099405
      ),
      S.d(
         "TPespEQACLLRl9XUa9GKd/q8HfFx7N1cgkeGMkzkeuyapkk9J+b9WT/1wY+UT6JeSsTkN1r49IS/PWsl9ww7JT3LEzoO+CEc/YxSdrZNVQq5GcPT7zzmYWuGJMCrWQogmtauHpipG1WSZ+8qQn7dBmnYPhmeFjkXZdTzE1jJp+VwcGtdfdM6iQLPC89sKhj3FjFOKrdj0340UxT7at+yaQBT9iTFEiB4psG40wU68G4JQfETum7ppaiOd9t924TMnDquLjNlnoAMHGTZXrzjZglxJC01a+/MrXb9dpiRAsreOwLSSAW4Pg==",
         722675488
      ),
      S.d(
         "kFNOZbjYzKj3r61a+4BtGp5JiReaW8CQsSQjQQid4vEVRsLl0oNIX+kBvOhsC5V5k6+UODnAcfiIUbUI0eTCPjhfI70hnRX5fE36ZOVLPg3KCpdU4bXpC9mZCjALZlIDOgu9Az6sbLfSxc71FuzyWxMpOxGe8SHVhYW2arB5OAcoXliCWeW21JvKsVSLjT/MNZ/6iwg3DDgsA+7SPoo7XfhFbqJVrhFkV3rkouOgt4XWADlAgn1qx8KMAc960/aLxOjYyCH75jvI2Cwr22mRSCtV+DwS/2qlTdFlzZHH8Y7dFc+RnlfZ6A==",
         -1988627751
      ),
      S.d(
         "FVYrLZvwMZY+FRgGXh4Pb2syFzS6Zf4gRsWSGdoNiLcBmqgepU6PpmI9UCDhvYGsD1sCAofLtUMaUixsI9w3BY4EUmgXfuSGWKel4H8JDWWmkOFCFCce4CbcVayJrw+bKvArbjPp6/5q3zVvyEFeQXqv5Jn4a5myFYl2Q3d1KOd0MGzFAmfRn8vJFBUmAPmUurI9ikaXmiILPUQ7LCTTK+lrfSfREfso06z6YHI2T52ZnUobpD03NI8JuKQaJbFJvqkR6q6rlE8ecRIDmtR0U1Bf2e123+CpkmKNhsJqt0EYSyT1FDm7RA==",
         -267183513
      ),
      S.d(
         "nw6HMBO046Mi247TH+xINbq+ixp5+QXUWr0J7CDGx8mqpwqFj4lU6c7T3qathlX96fS7w5afFrTEqsQO3yKG3jy/576P/fCsF4P2wWzwjEHwHIALr9TiC7yfeujygUNh5HQ4RqJEd6E+aTENZJuDobTlgUtcManaNuC/pamhRZDeH/EQ3+14cPAv3pvMIGfNCAvdNihdYceu3aNIC/UIu7Ixr6PFBaspmfI9fYxHW1N4y0mjQTGFvLkoUMP/FkNDOJu/hBJypC6qHybsgq4yyByBo/Q5dT6crABEyVa3spguKN9tBNdRYQ==",
         1088161572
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
   private static Recovered_1c instance;
   private final Map<String, Recovered_1c.CapeTex> capeTextures = new ConcurrentHashMap<>();
   private ModelRenderer optifineCape;
   private final Recovered_2e.Part haloModel = Recovered_1a.halo();
   private final Recovered_2e.Part leftWing = Recovered_1a.wing(true);
   private final Recovered_2e.Part rightWing = Recovered_1a.wing(false);
   private final Recovered_2e.Part earsModel = Recovered_1a.catEars();
   private final Recovered_2e.Part catModel = Recovered_1a.cat();
   private final Recovered_2e.Part bunnyModel = Recovered_1a.bunny(false);
   private final Recovered_2e.Part lopBunnyModel = Recovered_1a.bunny(true);
   private static final Map<Recovered_2e.Part, float[]> MODEL_Y = new IdentityHashMap<>();
   private final Property followDistance;
   static final String LEFT_SHOULDER = S.d("KdxnQqto0n2RuytI/QvgEmu5iyFeExQJSbE=", 567187397);
   static final String RIGHT_SHOULDER = S.d("YvKwTDIQdyhrfF6+SXiEL0bmbzL4u9YuDUucsg==", 31747382);
   static final String HEAD = S.d("MQKYfj4fpTo=", 708139083);
   public static final String FOLLOW = S.d("9nt90fLEIKcQUdp8", 202035599);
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

   public Recovered_1c(Configuration var1) {
      this.halo = var1.get(
         S.d("nIkyZMFrNaJLq2IiPN2fYy6y", -1461170544),
         S.d("r0vVvWZF/ZA=", 1655482281),
         false,
         S.d("lN5+hgYEmnvjlE/outzZVaP0zf5HVwEjR5WTLzgv2Syi6S6dkoY429hJBy2TGA==", -78841390)
      );
      this.haloColour = var1.get(
         S.d("Zm4YS1XYlPCJYeyB3vlVs3tK", 1309047612),
         S.d("oXgIz/qgZbG8MBpQWNpg+0xJ5reo/w==", 1139092003),
         S.d("ZrIlaynOCYA=", 1616735888),
         S.d("vQKuclnXHtf24I7FSJh7SLrwE6uRihNfMnupY0yxj2IqfsqVP2AQyF+oRTKs+wH8", -932635641),
         Recovered_1a.HALO_COLOURS
      );
      this.wings = var1.get(
         S.d("pXVJS/m6CpJZseICYsX0JxGg", 101892834),
         S.d("DfKLWZKWC+pUWG6kTIWNZtbZ2fx+6Q==", -2059946039),
         false,
         S.d("Hi5HU7GO+KmKs4Nbbd99+AQXTJ9sLKRtnhm9sUk3kU9+zQRvN1w=", 1145890706)
      );
      this.wingColour = var1.get(
         S.d("9G6thP0C48yHJ5KYWCYSLJk9", 1661180743),
         S.d("UXeb0doMoUmj7N1nJPzzp8ZpclENxA==", -2067602329),
         S.d("GL+Mi55aqQioIQ==", 1053435785),
         S.d("eCFOw7IO1qNvdOdp7fV0kjZMsjNQlW8nWHiIZsbU5TMYAFQIcikdvCQFnWI1mDcYny54CGn3IuC0F8TTCLo=", 901641850),
         Recovered_1a.WING_COLOURS
      );
      this.flap = var1.get(
         S.d("kFNXrwkcLY0W2EzBLOC5EQ5R", -710150707),
         S.d("4588rT2z92g=", 1311751725),
         true,
         S.d("BMQT/Dsx69HsREzrrapPF9NjWBrmQVs2+KeMLtqKX2iFVSJAm34dH26sVnq+YtTD6w/h/Yur2L7WtVIB", 883106784)
      );
      this.ears = var1.get(
         S.d("fT/1X0geIWrjYxYSeYO7SZ2l", -87878635),
         S.d("vlyCqr/Liqjm5srD8+ojvw==", 1040215557),
         false,
         S.d("yT8Yw6Q3KK434mlYFHoTc9/I+EtX/MG/tHwrzX97OwQw3/KNYVeU8Q4uDOQ=", 2116043717)
      );
      this.earColour = var1.get(
         S.d("yAlhZu8VruWS7B6/YUBM5knF", -1512465216),
         S.d("iVsU+dN2i17womHONnWzi//+5h0=", -266250530),
         S.d("nYOz9NWmm6Od2A==", 1880782638),
         S.d("and1HQPuq24qWBI86YU9bDQIzbGr2oFswFRLxTsn7NLx90rvPelfY5AJbcBY9TIupCNelto5MjE=", 637474758),
         Recovered_1a.EAR_COLOURS
      );
      this.pet = var1.get(
         S.d("utsJEIZdwE+FTc1ne9+H9GAm", -1647591717),
         S.d("VKyNo61G", -359738629),
         false,
         S.d("se7Kt56liIqMBGH2bENQrQ7EmzUe9zBQuu38tRSfm/85synV2uuyFoQX6yoOcg==", -180172742)
      );
      this.cape = var1.get(
         S.d("TkoLwVaksCrX25Wnn+WsqOoO", -1431343392),
         S.d("ww20D3aLorI=", -633890016),
         false,
         S.d("kjaiguE7l+45HlYwdHHmyiX7/EgI077UTdoUBPtbQSSVU6KbfCyyyTEwXAiLqJs4+W5w6zt9Z6lPhXYMiyXZ/Fc9Niri2e7Pkbc=", 996312428)
      );
      this.capeSource = var1.get(
         S.d("Bdm2s0FC9jjNGskBmJTR4kWO", 68761848),
         S.d("csBsG9R16iSKZlL1XUhpd/a7PyFyVA00", 1399099440),
         "",
         S.d(
            "nBSWrxzXMCJdCYunUj/2MWOBV575/IYkAr7bDRYL7fYykaXrCgYZReghhv5QRPi9MULD1uhnesLlO3ZzC19htG8j6f4cYfssGjdY6klK/oSs0ozazr+NJSXI+k/X347imQWCNUEVHiTempURjXXzjXEsjxYRpX/61MI=",
            1605911173
         )
      );
      this.capePresets = var1.get(
         S.d("KnuyIZ/LjnQjHbeaJnhXKLTM", -512016767),
         S.d("D2xVTFn4g75V1KN89ffo6xyYU/G5vVtq", -2072326796),
         DEFAULT_CAPES,
         S.d(
            "rBmKFDYhjB+xLRmTjb39OeHTjpqF93IjROomj9A0pJ6p9UwLaf4+HeY/FOpQ0oc9zfHFcTgM0lbnZkSYE0siuMhppx2vmBdmpugqilpzBDWssTB6EbIjlz77QqwCPMLCKAdxi1vCCt2omXcB0Fj246Ig8o0HqM4QxGQywT7mT1ujBtxW2olICM9r+GorG1hO",
            -654276907
         )
      );
      this.capePick = var1.get(
         S.d("1jwH9v7/pW8k1TWz0k5vj2O6", -1525523961),
         S.d("cfL07GF4kwXdvAzs5NeMo+A0BDKprw==", -1316601971),
         "",
         S.d("DsQSduJcz2bAlEhZMlY+7AZpVRBi8htBuApF9uzNMvp8aCa3y0/weYqpqW1tXCuipZzuz3IDgjE+QQ==", 556962717),
         new String[0]
      );
      this.refreshCapePicks();
      this.petType = var1.get(
         S.d("In4qBJWFRhUamBYBIEh/eSx1", 1622399170),
         S.d("nft0i4zT75B7HTuv7uxPXw==", 719809262),
         S.d("2yj9LZkT", -31096872),
         S.d(
            "xw5X71sWVxDlmHRtsQdv3kWBlyDjWqqbsYHNxUVcxxO9pDvLKb4GkH9LzI7CSkprej7TTI4CRoieX5fWne+AaI0Qg5GXBpXBC56n/nyyBEhlpk+yfNatc5SbpnqiLkSPUeaL9w==",
            1797797672
         ),
         new String[]{S.d("Rwr+cgpe", 1575048917), S.d("jByc3mxjlANTeA==", -2129169579)}
      );
      this.catBreed = var1.get(
         S.d("1CfJLm3Fma0RW/Ml45NTqGwi", 1006685401),
         S.d("g6Cux/7oaH2wpYI9eVlXLHbk", -544641100),
         S.d("7CYFJ4IC9XlzlIwR", 736516649),
         S.d("B4APxAx+pj2v8o9iIyJOLbOv4jAudb2Wqu1CvpJQAkg=", 160201449),
         Recovered_1a.CAT_BREEDS
      );
      this.bunnyBreed = var1.get(
         S.d("QET3bt/fxovfHbyKldjTzmL0", -154388060),
         S.d("reCDj8gGC7Wr4+XMtXczQMaNpv9Y8A==", 1520020783),
         S.d("SNQ+gbslJyvm2huJvlqhBur3jdsd5g==", 697893543),
         S.d("ppmtYYO7ne3x7MqHvHyg9G/dwFRbF9RBPjIDA/m/01YBSrjIr8I=", 564408305),
         Recovered_1a.BUNNY_BREEDS
      );
      this.bunnyEars = var1.get(
         S.d("ubuAiSqDx73Qx5WVnq+RdkZw", -1912499807),
         S.d("vUohzjp1MuYQfJsAGeHHEWg3S8E=", -442128777),
         S.d("i/ljf6xQ", -212645149),
         S.d(
            "53brPY5F02cAaTbesRr+kHS+pWqI0eyHJGKGE/16BKI7WsCNtyYvuHIU3LjqV5j93GIA0SD5yxCIXhR901iqg1ks1N+CQ3RJCvTf5Gsgt2ACsFspRQR6fYSk3ndyw/Sw7a0jttDG",
            -332935027
         ),
         new String[]{S.d("q2pv0Z+y", -240008578), S.d("pYHNqLXuSalY+5QDTGY=", -2041663932)}
      );
      Property var2 = var1.getCategory(S.d("DcNhPWIg2+HE7OUlqulWVw9K", 1316685093)).remove(S.d("ZpQYGqaOAXLab5R7IceBaQ==", 1845683266));
      this.shoulder = var1.get(
         S.d("4N+pIsxDDKUIUYzViFkn951H", -2068942490),
         S.d("VKCoAWDdhHYjNc9VUczkAu20GgaoMn2B", -1975782844),
         var2 != null && S.d("uvYTEcUiJ5LFGw==", 266606020).equals(var2.getString())
            ? S.d("OScAgFkOBGTIkf6aK3JcKlbFjp4xThezMahW7w==", -2081584715)
            : S.d("mfueIRlYjn/r8G11hrFMLhy6wwpZpxO/Ocw=", 1620782962),
         S.d(
            "HL06ah0NEVRMamxuVcx5wo5uAkIePC7ERwNT0b6Ihgey8MlZeHtc7xB3emESNbBJyN3YCGMeZA3X4Q8/iTJZ+1P5elw/BbnKzUve03RcUk79EzaYhC0mxOnahpTHEpvcY2avXr6wVVWlLv/2jbErmNwE6ppu2QwD3jNCF4zGux2a/EhCx0MFGsr5yfoqXjdzUQcJQ+Fhiowvypdf7ASzq0NahA9W5e6JDHpsLJjUnHygNX0tToEWQAfKu9eCWWvba8JMZwm1JeIspQgNAPqF5fW4kQzCFfkATnHrhhBSmlmVAzLBXeqRzWKcctwmsapY8pG4zTsPNIVbhku8cGfNX3tpwpJ5h9mPesZ3ab180dpa5+6jKs1V6g==",
            -360839033
         ),
         new String[]{
            S.d("4VMRlxJNgrhh+SVJBgtX9NXH7KD7gEyXKgU=", -294945094),
            S.d("IVFWyu/c7q2uCLxn59X4+u626nOhZXGAqlVkLQ==", -548971338),
            S.d("P90508miAnk=", 762904927),
            S.d("ylDE6PP4/Sog4X1Z", -1613533411)
         }
      );
      this.followDistance = var1.get(
         S.d("f8z79zsdNgs8Eet2u6MnpLGU", -771813259),
         S.d("08UoktTbBxJp3f6I8q94Nasi8uFTuNcKK+y28q51", 1890334848),
         3.0,
         S.d("lYapTDuUvNcuaZcYQK53mqMWHtkaavgz3wgQJTNPuuDK5vslfmb7fxIM81hj72o+PQk4wbPEcvlix1CVCTd6OxB8O+dqSVN9Cx+qzgNQpWgv8GRs", 943074945),
         1.5,
         10.0
      );
      instance = this;
   }

   private Recovered_1c.Loadout selfLoadout() {
      Recovered_1c.Loadout var1 = new Recovered_1c.Loadout();
      var1.halo = on(this.halo, S.d("iZIcjbQC7bI=", -758980099));
      var1.haloColour = this.haloColour.getString();
      var1.wings = on(this.wings, S.d("fKb8mouZ3K/7ukAcbm8I401bSc7Bvg==", -567356437));
      var1.wingColour = this.wingColour.getString();
      var1.flap = this.flap.getBoolean();
      var1.ears = on(this.ears, S.d("npnItf9u+NjNlerPVEVxHQ==", -1348707778));
      var1.earColour = this.earColour.getString();
      var1.pet = on(this.pet, S.d("d55yLsSQ", 1308068600));
      var1.petType = this.petType.getString();
      var1.catBreed = this.catBreed.getString();
      var1.bunnyBreed = this.bunnyBreed.getString();
      var1.bunnyEars = this.bunnyEars.getString();
      var1.shoulder = this.shoulder.getString();
      var1.cape = on(this.cape, S.d("ojE7BTG71kU=", -1838503129));
      var1.capeSource = this.capeSource.getString();
      return var1;
   }

   private String wireLoadout() {
      Recovered_1c.Loadout var1 = new Recovered_1c.Loadout();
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
      Recovered_1c.CapeTex var2 = this.capeTexture(var1);
      return var2 == null ? null : var2.loc;
   }

   public static int swatchColour(String var0, String var1) {
      if (S.d("BE4YmlbvLzA=", -1549630992).equals(var0)) {
         return Recovered_1a.wingSwatch(var1);
      } else {
         return S.d("PTKiOBJq", 203794385).equals(var0) ? Recovered_1a.earSwatch(var1) : Recovered_1a.haloSwatch(var1);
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
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(var4, var5, 60.0F);
      GlStateManager.func_179152_a(var11, var11, var11);
      GlStateManager.func_179114_b(var8, 1.0F, 0.0F, 0.0F);
      GlStateManager.func_179114_b(var7, 0.0F, 1.0F, 0.0F);
      GlStateManager.func_179109_b(0.0F, -var12, 0.0F);
      GlStateManager.func_179090_x();
      GlStateManager.func_179140_f();
      GlStateManager.func_179129_p();
      GlStateManager.func_179126_j();
      GL11.glEnable(2929);
      GlStateManager.func_179132_a(true);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      Recovered_2e.render(var9, var1 ? Recovered_1a.bunnyPainter(var2) : Recovered_1a.catPainter(var2));
      GlStateManager.func_179121_F();
      GlStateManager.func_179086_m(256);
      GlStateManager.func_179097_i();
      GlStateManager.func_179132_a(true);
      GlStateManager.func_179089_o();
      GlStateManager.func_179098_w();
      GlStateManager.func_179140_f();
      GlStateManager.func_179147_l();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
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
         Minecraft var2 = Minecraft.func_71410_x();
         Map var3 = var2.func_175598_ae() == null ? null : GameAccess.skinMap(var2.func_175598_ae());
         if (!this.layerAdded && var3 != null) {
            for (RenderPlayer var5 : var3.values()) {
               List var6 = GameAccess.layers(var5);
               if (var6 != null) {
                  var6.add(new Recovered_1c.Layer(var5));
               }
            }

            this.layerAdded = true;
         }

         if (++this.syncTicks >= 20) {
            this.syncTicks = 0;
            EntityPlayerSP var10 = var2.field_71439_g;
            if (var10 != null && var2.field_71441_e != null) {
               ArrayList var11 = new ArrayList();
               String var12 = var10.func_110124_au().toString();

               for (Object var8 : var2.field_71441_e.field_73010_i) {
                  if (var8 instanceof EntityPlayer && var8 != var10) {
                     EntityPlayer var9 = (EntityPlayer)var8;
                     if (var9.func_70068_e(var10) <= 9216.0) {
                        var11.add(var9.func_110124_au().toString());
                        if (var11.size() >= 100) {
                           break;
                        }
                     }
                  }
               }

               Recovered_3s.get().update(var12, SnowyName.key(var2.field_71412_D), this.wireLoadout(), var11.toArray(new String[0]));
            }
         }
      }
   }

   private static boolean on(Property var0, String var1) {
      return var0.getBoolean() || var1.equals(previewing);
   }

   private Recovered_1c.CapeTex capeTexture(String var1) {
      String var2 = var1 == null ? "" : var1.trim();
      if (var2.isEmpty()) {
         return null;
      }

      Recovered_1c.CapeTex var3 = this.capeTextures.get(var2);
      if (var3 != null) {
         return var3;
      }

      final Recovered_1c.CapeTex var4 = new Recovered_1c.CapeTex();
      String var5 = var2.matches(S.d("PmhN9Zx3T8r2lubjFo0uC+KBOGlr3ES/4EIRx+SEJxfKLdJM", 1802481952))
         ? S.d("xNGJJsmz9NkFYczGIFC2nAPEQ/uZyxc59CKpodI7aPrzOETT5u2DX1N139UG0ioMImUcdUZcLo8=", 1764905229) + var2 + S.d("EpAHBlUsfpM=", -1902208053)
         : var2;
      var4.loc = new ResourceLocation(S.d("E8oh5XUs80JY9FUk/Wn/S2ruDvFHow==", -1844175152) + Integer.toHexString(var2.hashCode()));

      try {
         Minecraft.func_71410_x().func_110434_K().func_110579_a(var4.loc, new ThreadDownloadImageData(null, var5, null, new IImageBuffer() {
            public BufferedImage func_78432_a(BufferedImage var1) {
               var4.w = var1.getWidth();
               var4.h = var1.getHeight();
               return var1;
            }

            public void func_152634_a() {
            }
         }));
         this.capeTextures.put(var2, var4);
         return var4;
      } catch (Throwable var7) {
         return null;
      }
   }

   private void renderCape(AbstractClientPlayer var1, ModelPlayer var2, Recovered_1c.CapeTex var3, float var4) {
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      Minecraft.func_71410_x().func_110434_K().func_110577_a(var3.loc);
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(0.0F, 0.0F, 0.125F);
      double var5 = lerp(var1.field_71091_bM, var1.field_71094_bP, var4) - lerp(var1.field_70169_q, var1.field_70165_t, var4);
      double var7 = lerp(var1.field_71096_bN, var1.field_71095_bQ, var4) - lerp(var1.field_70167_r, var1.field_70163_u, var4);
      double var9 = lerp(var1.field_71097_bO, var1.field_71085_bR, var4) - lerp(var1.field_70166_s, var1.field_70161_v, var4);
      float var11 = var1.field_70760_ar + (var1.field_70761_aq - var1.field_70760_ar) * var4;
      double var12 = MathHelper.func_76126_a(var11 * (float) (Math.PI / 180.0));
      double var14 = -MathHelper.func_76134_b(var11 * (float) (Math.PI / 180.0));
      float var16 = MathHelper.func_76131_a((float)var7 * 10.0F, -6.0F, 32.0F);
      float var17 = MathHelper.func_76131_a((float)(var5 * var12 + var9 * var14) * 100.0F, 0.0F, 150.0F);
      float var18 = MathHelper.func_76131_a((float)(var5 * var14 - var9 * var12) * 100.0F, -20.0F, 20.0F);
      float var19 = var1.field_71107_bF + (var1.field_71109_bG - var1.field_71107_bF) * var4;
      float var20 = var1.field_70141_P + (var1.field_70140_Q - var1.field_70141_P) * var4;
      var16 += MathHelper.func_76126_a(var20 * 6.0F) * 32.0F * var19;
      if (var1.func_70093_af()) {
         var16 += 25.0F;
      }

      GlStateManager.func_179114_b(6.0F + var17 / 2.0F + var16, 1.0F, 0.0F, 0.0F);
      GlStateManager.func_179114_b(var18 / 2.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.func_179114_b(-var18 / 2.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.func_179114_b(180.0F, 0.0F, 1.0F, 0.0F);
      if (var3.h > 0 && (double)var3.w / var3.h > 2.04) {
         if (this.optifineCape == null) {
            this.optifineCape = new ModelRenderer(var2, 0, 0);
            this.optifineCape.func_78787_b(46, 22);
            this.optifineCape.func_78790_a(-5.0F, 0.0F, -1.0F, 10, 16, 1, 0.0F);
         }

         this.optifineCape.func_78785_a(0.0625F);
      } else {
         var2.func_178728_c(0.0625F);
      }

      GlStateManager.func_179121_F();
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
         EntityPlayerSP var5 = Minecraft.func_71410_x().field_71439_g;
         if (var5 != null) {
            double var6 = var5.field_70165_t - var5.field_70142_S;
            double var8 = var5.field_70161_v - var5.field_70136_U;
            double var10 = var5.field_70163_u - var5.field_70137_T;
            this.updateMood(var4, var6 * var6 + var8 * var8 > 1.0E-5 || Math.abs(var10) > 0.01);
            if (on(this.wings, S.d("RXyjdzgdOe8PVvrmtD+9InCG2T992A==", -1947476403))) {
               boolean var12 = var6 * var6 + var8 * var8 > 0.0025;
               boolean var13 = !var5.field_70122_E && var10 < -0.2;
               boolean var14 = var5.func_70093_af();
               float var15 = Math.min(1.0F, var4 * 6.0F);
               this.foldWeight = this.foldWeight + ((var14 ? 1.0F : 0.0F) - this.foldWeight) * var15;
               this.glideWeight = this.glideWeight + ((var13 && !var14 ? 1.0F : 0.0F) - this.glideWeight) * var15;
               this.flapWeight = this.flapWeight + (((var12 || !var5.field_70122_E) && !var13 && !var14 ? 1.0F : 0.0F) - this.flapWeight) * var15;
               this.flapPhase = (this.flapPhase + var4 / (var5.func_70051_ag() ? 0.55F : 0.85F)) % 1.0F;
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
      } else if (on(this.pet, S.d("oxi+EzUM", -1585559761)) && this.sleep == 0.0F && this.random.nextFloat() < var1 / 30.0F) {
         this.happyLeft = 2.0F;
      }
   }

   private void drawPet(Recovered_1c.Loadout var1, float var2, float var3, float var4) {
      boolean var5 = S.d("oOoNIV+VfD4WdA==", -1486227194).equals(var1.petType);
      boolean var6 = S.d("mNqJWQJk", -1458851888).equals(var1.bunnyEars);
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
      return on(this.pet, S.d("44I+33pN", -905615688)) && S.d("ckT7Ry6hnILabQlg", 475759876).equals(this.shoulder.getString());
   }

   @SubscribeEvent
   public void onPetTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         Minecraft var2 = Minecraft.func_71410_x();
         if (var2.field_71439_g != null && var2.field_71441_e != null && this.following()) {
            EntityPlayerSP var3 = var2.field_71439_g;
            this.prevPetX = this.petX;
            this.prevPetY = this.petY;
            this.prevPetZ = this.petZ;
            this.prevPetYaw = this.petYaw;
            this.prevWalkPhase = this.walkPhase;
            double var4 = var3.field_70165_t - this.petX;
            double var6 = var3.field_70161_v - this.petZ;
            double var8 = Math.sqrt(var4 * var4 + var6 * var6);
            double var10 = this.followDistance.getDouble(3.0);
            double var12 = var10 * 0.55;
            boolean var14 = var3.field_71075_bZ.field_75100_b;
            if (this.placed && this.placedIn == var2.field_71441_e && !(var8 > var10 + 12.0) && !(Math.abs(var3.field_70163_u - this.petY) > 8.0)) {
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
                  double var27 = Double.isNaN(var26) ? var3.field_70163_u : Math.max(var26, var3.field_70163_u);
                  this.petY = this.petY + (var27 - this.petY) * 0.25;
                  this.petFloor = var26;
                  this.petYaw = this.petYaw + MathHelper.func_76142_g(var23 - this.petYaw) * (this.walking ? 0.35F : 0.12F);
               } else {
                  if (var3.field_70122_E) {
                     double[] var15 = this.trail.peekLast();
                     if (var15 == null || sq(var3.field_70165_t - var15[0], var3.field_70161_v - var15[2]) > 0.25) {
                        this.trail.addLast(new double[]{var3.field_70165_t, var3.field_70163_u, var3.field_70161_v});
                        if (this.trail.size() > 400) {
                           this.trail.removeFirst();
                        }
                     }
                  }

                  if (var8 > var10) {
                     if (!this.walking) {
                        while (
                           this.trail.size() > 1
                              && sq(var3.field_70165_t - this.trail.peekFirst()[0], var3.field_70161_v - this.trail.peekFirst()[2]) > var8 * var8 + 0.25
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
                     if (var3.field_70122_E) {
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

                  this.petYaw = this.petYaw + MathHelper.func_76142_g(var22 - this.petYaw) * (this.walking ? 0.35F : 0.12F);
               }
            } else if (!var14 && !var3.field_70122_E) {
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
      double var6 = Math.toRadians(var2.field_70177_z);
      this.petX = var2.field_70165_t;
      this.petZ = var2.field_70161_v;
      this.petY = var2.field_70163_u;
      if (!var5) {
         double var8 = floor(var1, var2.field_70165_t, var2.field_70161_v, var2.field_70163_u + 0.5);
         this.petY = Double.isNaN(var8) ? var2.field_70163_u : var8;
      }

      for (double var11 : new double[]{0.0, Math.PI / 2, -Math.PI / 2, Math.PI}) {
         double var13 = var2.field_70165_t + Math.sin(var6 + var11) * var3;
         double var15 = var2.field_70161_v - Math.cos(var6 + var11) * var3;
         double var17 = floor(var1, var13, var15, var2.field_70163_u + 0.5);
         if (var5 || !Double.isNaN(var17) && var2.field_70163_u - var17 < 2.5) {
            this.petX = var13;
            this.petZ = var15;
            this.petY = var5 ? var2.field_70163_u : var17;
            break;
         }
      }

      this.prevPetX = this.petX;
      this.prevPetY = this.petY;
      this.prevPetZ = this.petZ;
      this.petYaw = this.prevPetYaw = var2.field_70177_z;
      this.petFloor = floor(var1, this.petX, this.petZ, this.petY + 0.5);
      this.walking = false;
      this.fallSpeed = 0.0;
      this.placed = true;
      this.placedIn = var1.field_71441_e;
      this.trail.clear();
   }

   private static double floor(Minecraft var0, double var1, double var3, double var5) {
      double var7 = Double.NaN;

      for (int var9 = 0; var9 < 4; var9++) {
         double var10 = var1 + ((var9 & 1) == 0 ? -0.3 : 0.3);
         double var12 = var3 + ((var9 & 2) == 0 ? -0.3 : 0.3);

         for (int var14 = (int)Math.floor(var5); var14 >= 0 && var14 > var5 - 64.0; var14--) {
            BlockPos var15 = new BlockPos(Math.floor(var10), var14, Math.floor(var12));
            IBlockState var16 = var0.field_71441_e.func_180495_p(var15);
            AxisAlignedBB var17 = var16.func_177230_c().func_180640_a(var0.field_71441_e, var15, var16);
            if (var17 != null && var17.field_72337_e <= var5) {
               if (Double.isNaN(var7) || var17.field_72337_e > var7) {
                  var7 = var17.field_72337_e;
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
         double var24 = var4.field_70165_t - this.petX;
         double var25 = var4.field_70161_v - this.petZ;
         double var9 = Math.sqrt(var24 * var24 + var25 * var25);
         double var11 = Math.min(var9, var2);
         if (var11 <= 0.001) {
            return 0.0;
         }

         this.petX += var24 / var9 * var11;
         this.petZ += var25 / var9 * var11;
         this.moveYaw = (float)(Math.atan2(var25, var24) * 180.0 / Math.PI) - 90.0F;
         double var13 = var9 - var11;

         while (!this.trail.isEmpty() && sq(var4.field_70165_t - this.trail.peekFirst()[0], var4.field_70161_v - this.trail.peekFirst()[2]) > var13 * var13) {
            this.trail.removeFirst();
         }

         return var11;
      } else {
         double var5 = 0.0;

         while (var2 - var5 > 0.001) {
            double[] var7 = this.trail.peekFirst();
            double var8 = var7 != null ? var7[0] : var4.field_70165_t;
            double var10 = var7 != null ? var7[2] : var4.field_70161_v;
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
      double var3 = var2.field_70165_t - this.petX;
      double var5 = var2.field_70161_v - this.petZ;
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
         IBlockState var10 = var0.field_71441_e.func_180495_p(var9);
         if (var10.func_177230_c().func_180640_a(var0.field_71441_e, var9, var10) != null) {
            return true;
         }
      }

      return false;
   }

   private static double ground(Minecraft var0, double var1, double var3, double var5) {
      int var7 = (int)Math.floor(var5 + 0.5);

      for (int var8 = var7; var8 > var7 - 6; var8--) {
         BlockPos var9 = new BlockPos(Math.floor(var1), var8, Math.floor(var3));
         IBlockState var10 = var0.field_71441_e.func_180495_p(var9);
         AxisAlignedBB var11 = var10.func_177230_c().func_180640_a(var0.field_71441_e, var9, var10);
         if (var11 != null && var11.field_72337_e <= var5 + 0.6) {
            return var11.field_72337_e;
         }
      }

      return var5;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (this.placed && this.following() && var2.field_71439_g != null && var2.field_71441_e != null) {
         float var3 = var1.partialTicks;
         double var4 = this.prevPetX + (this.petX - this.prevPetX) * var3;
         double var6 = this.prevPetY + (this.petY - this.prevPetY) * var3;
         double var8 = this.prevPetZ + (this.petZ - this.prevPetZ) * var3;
         if (!SnowyHooks.worldDepthIntact()) {
            Object var10 = var2.func_175606_aa() != null ? var2.func_175606_aa() : var2.field_71439_g;
            if (var10 != null && var2.field_71441_e.func_147447_a(var10.func_174824_e(var3), new Vec3(var4, var6 + 0.3, var8), false, true, false) != null) {
               return;
            }
         }

         float var25 = this.prevPetYaw + MathHelper.func_76142_g(this.petYaw - this.prevPetYaw) * var3;
         float var11 = (this.prevWalkPhase + (this.walkPhase - this.prevWalkPhase) * var3) / (float) (Math.PI * 2);
         boolean var12 = S.d("d+MHdTi3zLWfJw==", -182591867).equals(this.petType.getString());
         Recovered_2e.Part var13 = S.d("CxCCrNGM", -1169290780).equals(this.bunnyEars.getString()) ? this.lopBunnyModel : this.bunnyModel;
         double var14 = 0.0;
         if (var12) {
            Recovered_17.reset(var13);
            if (this.walking) {
               var14 = Recovered_17.bunnyHop(var13, var11) * 0.35;
            }
         }

         RenderManager var16 = var2.func_175598_ae();
         GlStateManager.func_179094_E();

         try {
            GlStateManager.func_179137_b(var4 - var16.field_78730_l, var6 + var14 - var16.field_78731_m, var8 - var16.field_78728_n);
            GlStateManager.func_179114_b(180.0F - var25, 0.0F, 1.0F, 0.0F);
            GlStateManager.func_179152_a(-1.0F, -1.0F, 1.0F);
            float var17 = 0.09375F;
            GlStateManager.func_179152_a(var17, var17, var17);
            var2.field_71460_t.func_180436_i();
            int var18 = var2.field_71441_e.func_175626_b(new BlockPos(var4, var6 + 0.3, var8), 0);
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, var18 % 65536, var18 / 65536);
            GlStateManager.func_179090_x();
            GlStateManager.func_179140_f();
            GlStateManager.func_179129_p();
            GlStateManager.func_179126_j();
            GL11.glEnable(2929);
            GL11.glDepthFunc(515);
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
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
            GlStateManager.func_179089_o();
            GlStateManager.func_179098_w();
            var2.field_71460_t.func_175072_h();
            GlStateManager.func_179121_F();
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
         if (!Uninject.off() && !var1.func_82150_aj()) {
            boolean var9 = var1 == Minecraft.func_71410_x().field_71439_g;
            Recovered_1c.Loadout var10 = var9 ? Recovered_1c.this.selfLoadout() : Recovered_3s.get().forPlayer(var1.func_110124_au());
            if (var10 != null && var10.any()) {
               ModelPlayer var11 = this.renderer.func_177087_b();
               if (var10.cape && !var10.capeSource.isEmpty()) {
                  Recovered_1c.CapeTex var12 = Recovered_1c.this.capeTexture(var10.capeSource);
                  if (var12 != null) {
                     Recovered_1c.this.renderCape(var1, var11, var12, var4);
                  }
               }

               GlStateManager.func_179094_E();
               if (var1.func_70093_af()) {
                  GlStateManager.func_179109_b(0.0F, 0.2F, 0.0F);
               }

               GlStateManager.func_179090_x();
               GlStateManager.func_179140_f();
               GlStateManager.func_179129_p();
               GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
               String var16 = var10.shoulder;
               boolean var13 = var10.pet && S.d("b4fBIATeMNA=", 1439366735).equals(var16);
               boolean var14 = var10.pet && !S.d("DRl2D5e/fOg=", -1944096304).equals(var16) && !S.d("2crhcBE+h4CJ9Y0h", -1485919685).equals(var16);
               if (var10.halo || var10.ears || var13) {
                  GlStateManager.func_179094_E();
                  var11.field_78116_c.func_78794_c(var8);
                  GlStateManager.func_179152_a(var8, var8, var8);
                  if (var10.halo) {
                     Recovered_1c.this.haloModel.py = (var13 ? -21.0F : -11.5F) + (float)Math.sin(var5 * 0.08F) * 0.4F;
                     Recovered_1c.this.haloModel.ry = var5 * 1.5F;
                     Recovered_2e.render(Recovered_1c.this.haloModel, Recovered_1a.haloPainter(var10.haloColour));
                  }

                  if (var10.ears) {
                     Recovered_2e.render(Recovered_1c.this.earsModel, Recovered_1a.earPainter(var10.earColour));
                  }

                  if (var13) {
                     Recovered_1c.this.drawPet(var10, var5, 0.0F, -8.0F);
                  }

                  GlStateManager.func_179121_F();
               }

               if (var10.wings || var14) {
                  GlStateManager.func_179094_E();
                  var11.field_78115_e.func_78794_c(var8);
                  GlStateManager.func_179152_a(var8, var8, var8);
                  if (var10.wings) {
                     if (var10.flap) {
                        Recovered_17.applyWings(
                           Recovered_1c.this.rightWing, Recovered_1c.this.leftWing, Recovered_1c.this.wingSpread, Recovered_1c.this.wingLift
                        );
                     } else {
                        Recovered_17.applyWings(Recovered_1c.this.rightWing, Recovered_1c.this.leftWing, 30.0F, 0.0F);
                     }

                     Recovered_2e.Painter var15 = Recovered_1a.wingPainter(var10.wingColour);
                     Recovered_2e.render(Recovered_1c.this.rightWing, var15);
                     Recovered_2e.render(Recovered_1c.this.leftWing, var15);
                  }

                  if (var14) {
                     Recovered_1c.this.drawPet(var10, var5, S.d("03F+6Jp2v0VRP8DjYx3Jl7HmcT8v4R8oB76MyA==", -1285093467).equals(var16) ? -6.0F : 6.0F, 0.0F);
                  }

                  GlStateManager.func_179121_F();
               }

               if (var9 && S.d("cdvDt+sN", -295719589).equals(Recovered_1c.previewing) && S.d("ih9njYDZUsXdgvpM", 1985038002).equals(var16)) {
                  GlStateManager.func_179094_E();
                  GlStateManager.func_179152_a(var8, var8, var8);
                  GlStateManager.func_179109_b(15.0F, 24.0F, 3.0F);
                  GlStateManager.func_179152_a(1.5F, 1.5F, 1.5F);
                  Recovered_1c.this.drawPet(var10, var5, 0.0F, 0.0F);
                  GlStateManager.func_179121_F();
               }

               GlStateManager.func_179089_o();
               GlStateManager.func_179145_e();
               GlStateManager.func_179098_w();
               GlStateManager.func_179121_F();
            }
         }
      }

      public boolean func_177142_b() {
         return false;
      }
   }

   public static final class Loadout {
      boolean halo;
      String haloColour = S.d("VsSTQ61qQi8=", 1047735485);
      boolean wings;
      String wingColour = S.d("bNGZHMwp23TpIA==", -716620375);
      boolean flap = true;
      boolean ears;
      String earColour = S.d("1FD9ju0Hf5AZww==", -1333464556);
      boolean pet;
      String petType = S.d("y8QlhZGg", 2061969571);
      String catBreed = S.d("sseZU302Z7w3nvzM", 696869391);
      String bunnyBreed = S.d("aVNrKHnG1PaPFhVzk0ZkJ9I6n3ALCQ==", -1909930727);
      String bunnyEars = S.d("6QKN9csY", 64236842);
      String shoulder = S.d("Kyr7OL0oI7ZUAj8rf0mDS9kQpvLBfReVjV8=", 1191232127);
      boolean cape;
      String capeSource = "";

      boolean any() {
         return this.halo || this.wings || this.ears || this.pet || this.cape && !this.capeSource.isEmpty();
      }

      String toWire() {
         JsonObject var1 = new JsonObject();
         if (this.halo) {
            var1.addProperty(S.d("c2Rdpg==", -397049694), 1);
            var1.addProperty(S.d("dtQfpw==", -305869196), this.haloColour);
         }

         if (this.wings) {
            var1.addProperty(S.d("gx61qg==", -1390035859), 1);
            var1.addProperty(S.d("y2P7/w==", -1087502094), this.wingColour);
            if (this.flap) {
               var1.addProperty(S.d("aJDS/A==", 1800061449), 1);
            }
         }

         if (this.ears) {
            var1.addProperty(S.d("/J6wZg==", 691962594), 1);
            var1.addProperty(S.d("e6xu/g==", 1618308687), this.earColour);
         }

         if (this.pet) {
            var1.addProperty(S.d("dZXX5A==", 1516237340), 1);
            var1.addProperty(S.d("z7B4xQ==", -6897491), this.petType);
            var1.addProperty(S.d("SS43tw==", 1928302879), this.catBreed);
            var1.addProperty(S.d("RqJEqQ==", -2146354061), this.bunnyBreed);
            var1.addProperty(S.d("aScUzg==", 1093008898), this.bunnyEars);
            var1.addProperty(S.d("ItBl+g==", 799196437), this.shoulder);
         }

         if (this.cape && !this.capeSource.isEmpty()) {
            var1.addProperty(S.d("UZxAFA==", -275567762), 1);
            var1.addProperty(S.d("kgAHYA==", 136750228), this.capeSource);
         }

         return var1.toString();
      }

      static Recovered_1c.Loadout fromWire(String var0) {
         Recovered_1c.Loadout var1 = new Recovered_1c.Loadout();

         try {
            JsonObject var2 = new JsonParser().parse(var0).getAsJsonObject();
            var1.halo = var2.has(S.d("kAWemg==", 1089071010));
            var1.haloColour = str(var2, S.d("ivVycg==", -1962531992), var1.haloColour);
            var1.wings = var2.has(S.d("F43kkg==", 1177317581));
            var1.wingColour = str(var2, S.d("R0vI3Q==", -363713628), var1.wingColour);
            var1.flap = var2.has(S.d("8IqtLA==", -720579770));
            var1.ears = var2.has(S.d("3Piwzg==", 1292004655));
            var1.earColour = str(var2, S.d("uTUZfg==", -263342743), var1.earColour);
            var1.pet = var2.has(S.d("9wTArw==", -1442746568));
            var1.petType = str(var2, S.d("ocBNmg==", -1736929763), var1.petType);
            var1.catBreed = str(var2, S.d("YcAoWw==", 720010078), var1.catBreed);
            var1.bunnyBreed = str(var2, S.d("ydmULQ==", 1655135828), var1.bunnyBreed);
            var1.bunnyEars = str(var2, S.d("OP69UQ==", -1667602142), var1.bunnyEars);
            var1.shoulder = str(var2, S.d("zCBCIA==", 1884074759), var1.shoulder);
            var1.cape = var2.has(S.d("1BEztg==", -631139180));
            var1.capeSource = str(var2, S.d("A5mqSQ==", 821838964), var1.capeSource);
         } catch (Throwable var3) {
         }

         return var1;
      }

      private static String str(JsonObject var0, String var1, String var2) {
         return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsString() : var2;
      }
   }
}
