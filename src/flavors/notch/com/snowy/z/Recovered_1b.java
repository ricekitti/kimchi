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
import org.lwjgl.opengl.GL11;

public final class Recovered_1b {
   public static final String CAT = S.d("mTMQqcgzHa4l5ma+z1nZ/vnh", 1075524154);
   public static final String HALO = S.d("w2CmB2feD1k=", -2003290446);
   public static final String WINGS = S.d("sxwwqBGCUfa3HN0FMgVr1faqxbR4lw==", 596542252);
   public static final String EARS = S.d("xRrxOjM+8GvDCAMU+Mh2zA==", -445618250);
   public static final String PET = S.d("ofZsW1/5", 1469771053);
   public static final String CAPE = S.d("WLL5KNH3VNE=", 1561756344);
   private static final String[] DEFAULT_CAPES = new String[]{
      S.d(
         "TABSOvihr7512b7dqqeuXGkUJ4PY6TXZ2+gxW1C48lsGD5NW86iHlZLVD+Y8HSfTjTAqBARm52ejvyvXR98HMCkUqaUYHTTXmQ8XoN6Ql+ITUuQMWjF49e5ql8Btb9PY3vQ1gngfEVgoy8Wf5BojsVn8fGqzWxicEEMlz0n6Cen+knKQeCuXYPRS6OWOJMjXv6gGKN7uAtofntalCv36W+kfxBIMOGBAq9qPukz94lsvIhyzQLfg/LCNAoMPCuv6cqvglCj/9aMakozSjuRmDRNx7NPCeGE1lPgem68KyUmiF6MD1o847A==",
         2081151136
      ),
      S.d(
         "o5JLatEgbaTFU/4TxVxeICGdpyVdp8Wl7aDRpbrIEoLY8bxgH0tZCtMuOy50fnLAXS2j19jq+W1QnI0WpIyPySZQa5MtA+B+G6/Jlq3tbmbMSy+mfcpkMLZUUgyTR7caQVEYcYAktyTOOO/DMyFX5cP3YaqLVhQxNRpKj1TVvGgpF2YcU7fPEQRuxhxk4Scx0ngICGJhpmw9ydVp/9Q8O2UksM8jTD6irAt9cwRK1jjE8wfCowpo1HG5GQ93fCq+69rvZKQYf5Ijc2sfULR+Jp/OJl0plOSRuvhbVFVi+mnvp8LbsntI9A==",
         -2028691255
      ),
      S.d(
         "gM5GGVnRCxTm9as9t1ZqzoUSNZp8yq8sdLZG8tgQfhpDuVjLyj9UjsB3EoAIrutPgr6ms4SBYJ1qAfj6ioA+cQUt0dFfRH2pyupWzkyX0Jzi2xQIhtfU8PimP84XEa31pIJA4iRBZlzQLaXBtwqnHKr6cmrfW1zW7rEnxjd0jbUmB1CzMNoyKsOfgucv4LDU061rV+Ipb8+y/WmU/nPHjc+jy+tHkxwjtt1hpaopqtcRGsGTwuqjOUkeKkJJrKoKh+AQMAXvviTeUU/kyaO8wPKUKq/OTQ0+BFvDzTmLIja9UhQC3Daihw==",
         -426605353
      ),
      S.d(
         "oMVy/FtfTEkVrq+Q49A9ioRZ2GpdQGP+qj1weVM/SSC+9ZJoV2A5vtfJio9mg/L4smcgjNtjac9KqeciVAC4iMPh4JtAoij59qZabXwFwZTYoxROSfX8ahvngdRMF5np9Zy2YGMfou3uy0rfFi2EtEnnScAoDw6VOXMmIByZdg/BghMsqkRIqKY3EPrfndx8mQFOXd09pGOQJ7RRMsdCbJpokt/QhLQbYKIb1vkStrcPyVUhwpWeTQFtuznIBhVa7yc5cs2/4skawq+zizLRQsfxVDQikJyFTNO8nVtESqXzvOJrylpyBw==",
         205634243
      ),
      S.d(
         "g2Wy5PQ9pCH9lCSbmS2o0/uGrWDr3JvW8muDNDoB8aRE/p54YW+R2zf3Ry+ZA6NkNXpxWQTIGjKhNNs+l1BikTSdMf3sZoj1QALTas4SVDszqF6sRhqQ3dsdj6v6+JUpMOFhkthb6V7BnhWha041t+wBRn09LCxxN4ruawQ6FBBSDxkX3oAFN/MzlaEGKWJeqcGE9q9Io4GvlwdLACsFYLAnLL0Rk/WTts+GCVy+Tn2g9h3xP6l0QwbitfLzsWgHofkqJ79/E8MZPrxE9mBkpF4M2nOKYt7BgTlOKQtre4Bj4RFK53Suyg==",
         961387882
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
   private bct optifineCape;
   private final Recovered_2e.Part haloModel = Recovered_19.halo();
   private final Recovered_2e.Part leftWing = Recovered_19.wing(true);
   private final Recovered_2e.Part rightWing = Recovered_19.wing(false);
   private final Recovered_2e.Part earsModel = Recovered_19.catEars();
   private final Recovered_2e.Part catModel = Recovered_19.cat();
   private final Recovered_2e.Part bunnyModel = Recovered_19.bunny(false);
   private final Recovered_2e.Part lopBunnyModel = Recovered_19.bunny(true);
   private static final Map<Recovered_2e.Part, float[]> MODEL_Y = new IdentityHashMap<>();
   private final Property followDistance;
   static final String LEFT_SHOULDER = S.d("1KuTWjtrNbmI4egnqf8WasACdW8KApb/XME=", 1582446794);
   static final String RIGHT_SHOULDER = S.d("2GH9LE6EZkW5OFdcN8/PM7R5n1zhgPCKOkkpjw==", -1287845683);
   static final String HEAD = S.d("mIRObQ9hajE=", 303799311);
   public static final String FOLLOW = S.d("InkiaIsrMmzWe2OT", -289176439);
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
   private final Recovered_2e.Part zzzModel = Recovered_19.zzz();
   private static final float GROUND_SCALE = 1.5F;
   private final Recovered_2e.Part walkingCatModel = Recovered_19.walkingCat();
   private boolean placed;
   private adm placedIn;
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
         S.d("M8PpwW8I/7fN1zsYLBbp6kaT", 1314194984),
         S.d("5NLJiZBA8RA=", 1455983425),
         false,
         S.d("uoPNL3MJO37MSjMwh+ZwWSJ8jFWbaPkB7tS3d8lLJNSpy9apZo8WmafD7tE5OQ==", -241794304)
      );
      this.haloColour = var1.get(
         S.d("Hha3Qn3AMoJIYeID/aA/OH/f", 1755184374),
         S.d("u4o1LYRt+fJv3ve0G9ln8kzDveFHdg==", -2104739013),
         S.d("6Cf3YB4FamA=", -1287648729),
         S.d("JgdppO1fS6nfCEmYaqRIfAxLsnYpNKao3pLZEIPZWYhvP3ne3YWyh+sfSoisphU+", -159958711),
         Recovered_19.HALO_COLOURS
      );
      this.wings = var1.get(
         S.d("SVjKTao5mMZXXF5CtC/BuFB5", 1083773751),
         S.d("MU4tY0theN3HyHaWlE68A1iUZzbp3w==", 1219111265),
         false,
         S.d("WwPzqNzU0ESWK1sFPgfzE99HV8FGnDAvCMGPCmqrjR5tJl1Pa2c=", -937381535)
      );
      this.wingColour = var1.get(
         S.d("yBRiJuOfGLDSPXyPcRk4jO00", 1143354386),
         S.d("nzfTs6ocs9pweWgzUoTf49jMuE+DYQ==", -709446101),
         S.d("w/6KORI+nsBeEQ==", -2112455200),
         S.d("HXWyR7gxADlX9fZwwA5c4/SjN4/pFuQqoBkD+jmWGsvS+4kjwBwboUG4RNQQwBCZF8efm+XoMjRqSacQ2JQ=", 1843168691),
         Recovered_19.WING_COLOURS
      );
      this.flap = var1.get(
         S.d("Vm1OKJWzdzjpNy2TDlnsb+r3", 24097179),
         S.d("QWY0d/zSA88=", -1592916909),
         true,
         S.d("x+va5/gBaosfmPzUAq8ZTbr/6gGDEK3TQYp4vIuVPmWNfMpWn000Et7Bsu8EwEhECQzavGRnl+67d4+n", 1830999872)
      );
      this.ears = var1.get(
         S.d("gcq3K+UKl6b/yHyEQ1UWzplf", 363829105),
         S.d("6iZnNSerkMRVol/DYQOt5w==", 186159014),
         false,
         S.d("jQ0ku/n3EGhE89tM4a16x4jLt5VPXLD4P8DQgQRK0APByrG1dDxizabPHno=", -1178570126)
      );
      this.earColour = var1.get(
         S.d("lB/taEWxhwXyMHBdKxbHhrQZ", 900541777),
         S.d("NRptwXsw6DgCEj+Oigzq9DVTgAM=", -1544952783),
         S.d("08ZQuCBYnr/HQA==", 1879776533),
         S.d("JWF5SptXqMECHBWQ0NAkYDsUJSK+KgEuubxzpls8HshFXoLHx+eiP6joQqHrraNQHei0YNHzoIE=", 1939367521),
         Recovered_19.EAR_COLOURS
      );
      this.pet = var1.get(
         S.d("5+JpJvWWofD4UeWwqHsFEOqz", -1858980494),
         S.d("Sc9FOFN0", -796319806),
         false,
         S.d("zZlKbpGyZz3ejsz7n0U5PEeu2uAPn2NNB6lfXngbpUAXIMO8aQkfis08oGczRQ==", -1773346350)
      );
      this.cape = var1.get(
         S.d("ZfwURlWjEvdV+wWdaxQ+U8o9", -344577249),
         S.d("aRec3EYZE/A=", -957659377),
         false,
         S.d("Z/Hfek43HSS6HYxWlspBLDZiu7wUTI5jtNDMgvf/z4kPKEqZJ1ActXAv7RugqYaUaYh4S88ILDre2RW8JZENvxbpw6UwzikgYWY=", -1728997283)
      );
      this.capeSource = var1.get(
         S.d("ECc895qCZtwSwju+D+o2XC/0", 1001292014),
         S.d("wSpuXpZM8Tp5MlFf5kR7mRqRTLYYLcv5", 143626796),
         "",
         S.d(
            "sTvOtfkfSfE71cTZsnEa93a6xy1BTJuPhmKnBjDCohNoN0sxEn87ypWov2WpP2YooQ81scTdMjckkkROKSfWesD6HTeWSBE5ypgFGTCKOcMaf9UJEQo4WecFgUeaAN10XOYbmfNkQChbR3tm1hT2oW3do/+c2FqO4KQ=",
            -196639637
         )
      );
      this.capePresets = var1.get(
         S.d("xulE17PS2280XAp/JRvegxtl", -824923622),
         S.d("Y9JoYgsgl4d3LCht37D4BmcXmGNISH/8", 1620384012),
         DEFAULT_CAPES,
         S.d(
            "4YUgijEU8nA16ftvLYgNzqvKwaux0u94DdUzAZeYb3OhM53MHvj2RxteTHwLJRmxHx4hLNLXD4mgco8E2DGYW4sa7F/xLfKn8oHCC8ZCHJyNAoVuZz9BWR16HGd44ktwyZlRkLrNfHdQD7vOsAYhqWv3gfzZeyxsY9U6XoeP+D4cygXfsJ+zOANP4vDv34WP",
            -185084394
         )
      );
      this.capePick = var1.get(
         S.d("X2miv4Dv5vGrXX12OakL5XBM", -1396159585),
         S.d("mnzUhV3sejXX0VxC+6CpQXf9VP6AIg==", -565807707),
         "",
         S.d("ZuJ5qVykAnnLHUtoMvulAQs/nBb39Lc8cUCrGGCFjPzwrlsxva0OdqMTmqDawoT98OeZBIUP81Nqww==", -1488009472),
         new String[0]
      );
      this.refreshCapePicks();
      this.petType = var1.get(
         S.d("VsZegX2JDyEIaZQvfBqnfqbt", 1227526739),
         S.d("iJN59dTcYtJS5oNzPG9Qbg==", -1371196447),
         S.d("GHLZc6vi", 384552497),
         S.d(
            "3aPmQ5KOSwvK3GzeEmeg5ykm9iwen2x85jNIcjX47Wi/SeHkqBqSvt81vsWmP2Bq0cQtYmjUgZHZAyu1EKuuPfujl72D9ivgUhTES6y0N/zGjOcl6ctESDVd/qpuxGZAu88p/g==",
            -1252381006
         ),
         new String[]{S.d("iINxzziv", -1498553263), S.d("JL8IcWd3qhBnWg==", 941366025)}
      );
      this.catBreed = var1.get(
         S.d("aDrdc5EMWZMXnDOMJPtD18jC", -448490837),
         S.d("Eo9TlMfpq+79sOkjCoqt/X2H", -1205653944),
         S.d("YRN2N+XRTAWrofur", 579668427),
         S.d("mXxTMVDqb26GONzE/C2mjagEkI5Jr23I60tw+UPwUUI=", 1494615889),
         Recovered_19.CAT_BREEDS
      );
      this.bunnyBreed = var1.get(
         S.d("x5+UA0wRFp+w00NG66LawLB3", -1197087181),
         S.d("1HVHnJSEk5O316mSV6NwayNw74RdAA==", -1036705916),
         S.d("WdPpFQRRH6HffQ4rE/Bqnn4MotH2eg==", 447615070),
         S.d("jhcyJGroiVN335YhxrxnWZ1D5SODt05ttexWHeehn6Qfyumv998=", -183377572),
         Recovered_19.BUNNY_BREEDS
      );
      this.bunnyEars = var1.get(
         S.d("+TcF4zl/BmXNddazQOeYVIRF", -1011156025),
         S.d("JG1w3en/FLehLEp6T6bDSDszfzg=", 1527073641),
         S.d("gtGGRrkx", 639265372),
         S.d(
            "CK78l4+xmLFwzekuEgzohUBYlyZlSjv1xS7IlVZ7j1SjkYhQfnQTTmTjzWxTIc0nmuJKSHqdM9XyEnjW9307seUwAHeI6p8v2JZAaaz+0bHCaiKjDQY2HrZEM8JmpwsyZ4BFo5ZV",
            1427262073
         ),
         new String[]{S.d("mjIexQmj", 1067084097), S.d("/D35emJoHvOjwJoAS74=", 1216246820)}
      );
      Property var2 = var1.getCategory(S.d("VyZk/920bi3j8DA8ghDIISoQ", 427523294)).remove(S.d("UthUVEN/C5lKgaGrE8AfAg==", 1247548200));
      this.shoulder = var1.get(
         S.d("ciFulEuugMZmLUZH+AcG/W+4", 2011772291),
         S.d("zdjS3LSiJO4hDKkSRfaObuURqGf824pS", 1755355434),
         var2 != null && S.d("DEk5j6M3atDePg==", 1133083423).equals(var2.getString())
            ? S.d("EUenpA0b+lwu2A8I/KT6FLSS4Wb2JHjiQAU8jg==", -1943595556)
            : S.d("eV7VzifPfXGoQTCJdIKXRcp1sxc5SjutOY4=", 946083311),
         S.d(
            "f6RVnSxfXIZMiXvY2JAxqYA/QJWhD1CcWU/bqA61Oih+LHkGiQijCWxbdFIHDOFSvaeRexW3PsAkVsUg3GAaHqZL1HQ+sISe33heVJMn6WwuE3ExsASUckWUz4G8TXc/1COWCnlruu/fxLkiU46fvcEaqg65TN0+70HeNWlLiMFkMZ/Js5xGME0OPbYx29Fg++tVZEIVh37y1L+wtxaLAW3QWo9SX2TT9QTQiqIWpNNP4mDfhlG+DfRRN8Q5vJSAzgtoo0CroG+VWzTmnezhZuDsLPqTB+6QLp7lL0X+63bUQgzMWQV2pfmZX/eioKi2AsWcbTPcgldnC0dpstQkvJ+2kH4xzGyMi+NxZsse2sF4IEI7UV1HRw==",
            -518628963
         ),
         new String[]{
            S.d("CGNqhaSSY3cu1TYqLL6bHTYKydlzkVAI4lI=", 1379672840),
            S.d("lUQ2NN4a55ZHG5WmKWZDeMDIJ1ZxAQ1j/DyG7Q==", 1195080194),
            S.d("quaYIS19fkM=", 2092601117),
            S.d("/rkubgmGm/alVUI2", 483629299)
         }
      );
      this.followDistance = var1.get(
         S.d("CCm6UGOuaqTTErw6aNUQM4ej", -697159930),
         S.d("xg+DSimodk+i2W3Xzl/2DrF8GCYJAnGJjWKOwtZm", 1676780354),
         3.0,
         S.d("4+pOC1QNZdvShJAuyYcaituyCVSoklm2H+xagpvTgXgKjbnZ0/07QYp7bEGF1UUwco1syvTEafHi03mQJT+KclxSASilM8zdEbgHrc6UvFWvBa4Q", -1171329849),
         1.5,
         10.0
      );
      instance = this;
   }

   private Recovered_1b.Loadout selfLoadout() {
      Recovered_1b.Loadout var1 = new Recovered_1b.Loadout();
      var1.halo = on(this.halo, S.d("3afbuka6tDQ=", 182929881));
      var1.haloColour = this.haloColour.getString();
      var1.wings = on(this.wings, S.d("h5IdTqiiD4XvYe0B1lxts+3mhFDZ+A==", 1102942499));
      var1.wingColour = this.wingColour.getString();
      var1.flap = this.flap.getBoolean();
      var1.ears = on(this.ears, S.d("MCU4fs87tDYg3Qi/Ij0khw==", -508866300));
      var1.earColour = this.earColour.getString();
      var1.pet = on(this.pet, S.d("e1kHITOo", 707347720));
      var1.petType = this.petType.getString();
      var1.catBreed = this.catBreed.getString();
      var1.bunnyBreed = this.bunnyBreed.getString();
      var1.bunnyEars = this.bunnyEars.getString();
      var1.shoulder = this.shoulder.getString();
      var1.cape = on(this.cape, S.d("KVSjjchMu7w=", -1801388));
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

   public jy capeCardTexture(String var1) {
      Recovered_1b.CapeTex var2 = this.capeTexture(var1);
      return var2 == null ? null : var2.loc;
   }

   public static int swatchColour(String var0, String var1) {
      if (S.d("Q0qUCk9dZtg=", -28325036).equals(var0)) {
         return Recovered_19.wingSwatch(var1);
      } else {
         return S.d("25o4z4c2", -1556041163).equals(var0) ? Recovered_19.earSwatch(var1) : Recovered_19.haloSwatch(var1);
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
      Recovered_19.eyes = 0;
      bfl.E();
      bfl.b(var4, var5, 60.0F);
      bfl.a(var11, var11, var11);
      bfl.b(var8, 1.0F, 0.0F, 0.0F);
      bfl.b(var7, 0.0F, 1.0F, 0.0F);
      bfl.b(0.0F, -var12, 0.0F);
      bfl.x();
      bfl.f();
      bfl.p();
      bfl.j();
      GL11.glEnable(2929);
      bfl.a(true);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      Recovered_2e.render(var9, var1 ? Recovered_19.bunnyPainter(var2) : Recovered_19.catPainter(var2));
      bfl.F();
      bfl.m(256);
      bfl.i();
      bfl.a(true);
      bfl.o();
      bfl.w();
      bfl.f();
      bfl.l();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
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
         ave var2 = ave.A();
         Map var3 = var2.af() == null ? null : GameAccess.skinMap(var2.af());
         if (!this.layerAdded && var3 != null) {
            for (bln var5 : var3.values()) {
               List var6 = GameAccess.layers(var5);
               if (var6 != null) {
                  var6.add(new Recovered_1b.Layer(var5));
               }
            }

            this.layerAdded = true;
         }

         if (++this.syncTicks >= 20) {
            this.syncTicks = 0;
            bew var10 = var2.h;
            if (var10 != null && var2.f != null) {
               ArrayList var11 = new ArrayList();
               String var12 = var10.aK().toString();

               for (Object var8 : var2.f.j) {
                  if (var8 instanceof wn && var8 != var10) {
                     wn var9 = (wn)var8;
                     if (var9.h(var10) <= 9216.0) {
                        var11.add(var9.aK().toString());
                        if (var11.size() >= 100) {
                           break;
                        }
                     }
                  }
               }

               Recovered_3r.get().update(var12, SnowyName.key(var2.v), this.wireLoadout(), var11.toArray(new String[0]));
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
      String var5 = var2.matches(S.d("5G1EPpdm/jdXp5fT8NpA1Mv/6n+FKFTpP0lheMCBW1UImwei", 85654213))
         ? S.d("d6p4B5zo6vamdCo0HRsvHd486W3WkanW2+BYZ0r6QkEA3ZtEHlhZ+vTUwn6q4LTSGhKdbBnPtJg=", 182797354) + var2 + S.d("sXe2LejvgRQ=", -186451697)
         : var2;
      var4.loc = new jy(S.d("MY/LITLghRcO77J2LwKvXM0LwIXepg==", -29068982) + Integer.toHexString(var2.hashCode()));

      try {
         ave.A().P().a(var4.loc, new bma(null, var5, null, new bfm() {
            public BufferedImage a(BufferedImage var1) {
               var4.w = var1.getWidth();
               var4.h = var1.getHeight();
               return var1;
            }

            public void a() {
            }
         }));
         this.capeTextures.put(var2, var4);
         return var4;
      } catch (Throwable var7) {
         return null;
      }
   }

   private void renderCape(bet var1, bbr var2, Recovered_1b.CapeTex var3, float var4) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      ave.A().P().a(var3.loc);
      bfl.E();
      bfl.b(0.0F, 0.0F, 0.125F);
      double var5 = lerp(var1.bq, var1.bt, var4) - lerp(var1.p, var1.s, var4);
      double var7 = lerp(var1.br, var1.bu, var4) - lerp(var1.q, var1.t, var4);
      double var9 = lerp(var1.bs, var1.bv, var4) - lerp(var1.r, var1.u, var4);
      float var11 = var1.aJ + (var1.aI - var1.aJ) * var4;
      double var12 = ns.a(var11 * (float) (Math.PI / 180.0));
      double var14 = -ns.b(var11 * (float) (Math.PI / 180.0));
      float var16 = ns.a((float)var7 * 10.0F, -6.0F, 32.0F);
      float var17 = ns.a((float)(var5 * var12 + var9 * var14) * 100.0F, 0.0F, 150.0F);
      float var18 = ns.a((float)(var5 * var14 - var9 * var12) * 100.0F, -20.0F, 20.0F);
      float var19 = var1.bn + (var1.bo - var1.bn) * var4;
      float var20 = var1.L + (var1.M - var1.L) * var4;
      var16 += ns.a(var20 * 6.0F) * 32.0F * var19;
      if (var1.av()) {
         var16 += 25.0F;
      }

      bfl.b(6.0F + var17 / 2.0F + var16, 1.0F, 0.0F, 0.0F);
      bfl.b(var18 / 2.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(-var18 / 2.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
      if (var3.h > 0 && (double)var3.w / var3.h > 2.04) {
         if (this.optifineCape == null) {
            this.optifineCape = new bct(var2, 0, 0);
            this.optifineCape.b(46, 22);
            this.optifineCape.a(-5.0F, 0.0F, -1.0F, 10, 16, 1, 0.0F);
         }

         this.optifineCape.a(0.0625F);
      } else {
         var2.c(0.0625F);
      }

      bfl.F();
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
         bew var5 = ave.A().h;
         if (var5 != null) {
            double var6 = var5.s - var5.P;
            double var8 = var5.u - var5.R;
            double var10 = var5.t - var5.Q;
            this.updateMood(var4, var6 * var6 + var8 * var8 > 1.0E-5 || Math.abs(var10) > 0.01);
            if (on(this.wings, S.d("9/9IvjzVFSR6s2pr1KixuoZsDz1LqA==", 821261163))) {
               boolean var12 = var6 * var6 + var8 * var8 > 0.0025;
               boolean var13 = !var5.C && var10 < -0.2;
               boolean var14 = var5.av();
               float var15 = Math.min(1.0F, var4 * 6.0F);
               this.foldWeight = this.foldWeight + ((var14 ? 1.0F : 0.0F) - this.foldWeight) * var15;
               this.glideWeight = this.glideWeight + ((var13 && !var14 ? 1.0F : 0.0F) - this.glideWeight) * var15;
               this.flapWeight = this.flapWeight + (((var12 || !var5.C) && !var13 && !var14 ? 1.0F : 0.0F) - this.flapWeight) * var15;
               this.flapPhase = (this.flapPhase + var4 / (var5.aw() ? 0.55F : 0.85F)) % 1.0F;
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
      } else if (on(this.pet, S.d("xmmWgmky", -1301575553)) && this.sleep == 0.0F && this.random.nextFloat() < var1 / 30.0F) {
         this.happyLeft = 2.0F;
      }
   }

   private void drawPet(Recovered_1b.Loadout var1, float var2, float var3, float var4) {
      boolean var5 = S.d("UrLYj+61o/Jyog==", 1563516449).equals(var1.petType);
      boolean var6 = S.d("7fgyvszy", 1806564484).equals(var1.bunnyEars);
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

      Recovered_19.eyes = this.sleep > 0.3F ? 3 : (this.happyLeft > 0.0F ? 2 : (Recovered_17.blink(this.seconds) ? 1 : 0));
      Recovered_2e.render(var9, var5 ? Recovered_19.bunnyPainter(var1.bunnyBreed) : Recovered_19.catPainter(var1.catBreed));
      Recovered_19.eyes = 0;
      if (this.sleep > 0.6F) {
         this.zzzModel.px = var3 + 1.0F;
         this.zzzModel.py = var4 + var10 + (var5 ? -10.0F : -9.0F);
         this.zzzModel.pz = var5 ? -1.0F : -4.0F;
         Recovered_17.zzz(this.zzzModel, this.seconds, (this.sleep - 0.6F) / 0.4F);
         Recovered_2e.render(this.zzzModel, Recovered_19.Z_PAINTER);
      }
   }

   private boolean following() {
      return on(this.pet, S.d("hRQvZUZP", 222163930)) && S.d("VlaM7rQcebcAJGkP", -91515454).equals(this.shoulder.getString());
   }

   @SubscribeEvent
   public void onPetTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.END) {
         ave var2 = ave.A();
         if (var2.h != null && var2.f != null && this.following()) {
            bew var3 = var2.h;
            this.prevPetX = this.petX;
            this.prevPetY = this.petY;
            this.prevPetZ = this.petZ;
            this.prevPetYaw = this.petYaw;
            this.prevWalkPhase = this.walkPhase;
            double var4 = var3.s - this.petX;
            double var6 = var3.u - this.petZ;
            double var8 = Math.sqrt(var4 * var4 + var6 * var6);
            double var10 = this.followDistance.getDouble(3.0);
            double var12 = var10 * 0.55;
            boolean var14 = var3.bA.b;
            if (this.placed && this.placedIn == var2.f && !(var8 > var10 + 12.0) && !(Math.abs(var3.t - this.petY) > 8.0)) {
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
                  double var27 = Double.isNaN(var26) ? var3.t : Math.max(var26, var3.t);
                  this.petY = this.petY + (var27 - this.petY) * 0.25;
                  this.petFloor = var26;
                  this.petYaw = this.petYaw + ns.g(var23 - this.petYaw) * (this.walking ? 0.35F : 0.12F);
               } else {
                  if (var3.C) {
                     double[] var15 = this.trail.peekLast();
                     if (var15 == null || sq(var3.s - var15[0], var3.u - var15[2]) > 0.25) {
                        this.trail.addLast(new double[]{var3.s, var3.t, var3.u});
                        if (this.trail.size() > 400) {
                           this.trail.removeFirst();
                        }
                     }
                  }

                  if (var8 > var10) {
                     if (!this.walking) {
                        while (this.trail.size() > 1 && sq(var3.s - this.trail.peekFirst()[0], var3.u - this.trail.peekFirst()[2]) > var8 * var8 + 0.25) {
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
                     if (var3.C) {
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

                  this.petYaw = this.petYaw + ns.g(var22 - this.petYaw) * (this.walking ? 0.35F : 0.12F);
               }
            } else if (!var14 && !var3.C) {
               this.walking = false;
            } else {
               this.place(var2, var3, var12, var14);
            }
         } else {
            this.placed = false;
         }
      }
   }

   private void place(ave var1, wn var2, double var3, boolean var5) {
      double var6 = Math.toRadians(var2.y);
      this.petX = var2.s;
      this.petZ = var2.u;
      this.petY = var2.t;
      if (!var5) {
         double var8 = floor(var1, var2.s, var2.u, var2.t + 0.5);
         this.petY = Double.isNaN(var8) ? var2.t : var8;
      }

      for (double var11 : new double[]{0.0, Math.PI / 2, -Math.PI / 2, Math.PI}) {
         double var13 = var2.s + Math.sin(var6 + var11) * var3;
         double var15 = var2.u - Math.cos(var6 + var11) * var3;
         double var17 = floor(var1, var13, var15, var2.t + 0.5);
         if (var5 || !Double.isNaN(var17) && var2.t - var17 < 2.5) {
            this.petX = var13;
            this.petZ = var15;
            this.petY = var5 ? var2.t : var17;
            break;
         }
      }

      this.prevPetX = this.petX;
      this.prevPetY = this.petY;
      this.prevPetZ = this.petZ;
      this.petYaw = this.prevPetYaw = var2.y;
      this.petFloor = floor(var1, this.petX, this.petZ, this.petY + 0.5);
      this.walking = false;
      this.fallSpeed = 0.0;
      this.placed = true;
      this.placedIn = var1.f;
      this.trail.clear();
   }

   private static double floor(ave var0, double var1, double var3, double var5) {
      double var7 = Double.NaN;

      for (int var9 = 0; var9 < 4; var9++) {
         double var10 = var1 + ((var9 & 1) == 0 ? -0.3 : 0.3);
         double var12 = var3 + ((var9 & 2) == 0 ? -0.3 : 0.3);

         for (int var14 = (int)Math.floor(var5); var14 >= 0 && var14 > var5 - 64.0; var14--) {
            cj var15 = new cj(Math.floor(var10), var14, Math.floor(var12));
            alz var16 = var0.f.p(var15);
            aug var17 = var16.c().a(var0.f, var15, var16);
            if (var17 != null && var17.e <= var5) {
               if (Double.isNaN(var7) || var17.e > var7) {
                  var7 = var17.e;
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

   private double walkTrail(ave var1, double var2, wn var4) {
      if (this.straightClear(var1, var4)) {
         double var24 = var4.s - this.petX;
         double var25 = var4.u - this.petZ;
         double var9 = Math.sqrt(var24 * var24 + var25 * var25);
         double var11 = Math.min(var9, var2);
         if (var11 <= 0.001) {
            return 0.0;
         }

         this.petX += var24 / var9 * var11;
         this.petZ += var25 / var9 * var11;
         this.moveYaw = (float)(Math.atan2(var25, var24) * 180.0 / Math.PI) - 90.0F;
         double var13 = var9 - var11;

         while (!this.trail.isEmpty() && sq(var4.s - this.trail.peekFirst()[0], var4.u - this.trail.peekFirst()[2]) > var13 * var13) {
            this.trail.removeFirst();
         }

         return var11;
      } else {
         double var5 = 0.0;

         while (var2 - var5 > 0.001) {
            double[] var7 = this.trail.peekFirst();
            double var8 = var7 != null ? var7[0] : var4.s;
            double var10 = var7 != null ? var7[2] : var4.u;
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

   private boolean straightClear(ave var1, wn var2) {
      double var3 = var2.s - this.petX;
      double var5 = var2.u - this.petZ;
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

   private static boolean hasGround(ave var0, double var1, double var3, double var5) {
      int var7 = (int)Math.floor(var5 + 0.5);

      for (int var8 = var7; var8 > var7 - 3; var8--) {
         cj var9 = new cj(Math.floor(var1), var8, Math.floor(var3));
         alz var10 = var0.f.p(var9);
         if (var10.c().a(var0.f, var9, var10) != null) {
            return true;
         }
      }

      return false;
   }

   private static double ground(ave var0, double var1, double var3, double var5) {
      int var7 = (int)Math.floor(var5 + 0.5);

      for (int var8 = var7; var8 > var7 - 6; var8--) {
         cj var9 = new cj(Math.floor(var1), var8, Math.floor(var3));
         alz var10 = var0.f.p(var9);
         aug var11 = var10.c().a(var0.f, var9, var10);
         if (var11 != null && var11.e <= var5 + 0.6) {
            return var11.e;
         }
      }

      return var5;
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      ave var2 = ave.A();
      if (this.placed && this.following() && var2.h != null && var2.f != null) {
         float var3 = var1.partialTicks;
         double var4 = this.prevPetX + (this.petX - this.prevPetX) * var3;
         double var6 = this.prevPetY + (this.petY - this.prevPetY) * var3;
         double var8 = this.prevPetZ + (this.petZ - this.prevPetZ) * var3;
         if (!SnowyHooks.worldDepthIntact()) {
            Object var10 = var2.ac() != null ? var2.ac() : var2.h;
            if (var10 != null && var2.f.a(var10.e(var3), new aui(var4, var6 + 0.3, var8), false, true, false) != null) {
               return;
            }
         }

         float var25 = this.prevPetYaw + ns.g(this.petYaw - this.prevPetYaw) * var3;
         float var11 = (this.prevWalkPhase + (this.walkPhase - this.prevWalkPhase) * var3) / (float) (Math.PI * 2);
         boolean var12 = S.d("WV/Gu7rEk2u7gA==", 206999229).equals(this.petType.getString());
         Recovered_2e.Part var13 = S.d("CRlVvSoP", 2074709621).equals(this.bunnyEars.getString()) ? this.lopBunnyModel : this.bunnyModel;
         double var14 = 0.0;
         if (var12) {
            Recovered_17.reset(var13);
            if (this.walking) {
               var14 = Recovered_17.bunnyHop(var13, var11) * 0.35;
            }
         }

         biu var16 = var2.af();
         bfl.E();

         try {
            bfl.b(var4 - var16.h, var6 + var14 - var16.i, var8 - var16.j);
            bfl.b(180.0F - var25, 0.0F, 1.0F, 0.0F);
            bfl.a(-1.0F, -1.0F, 1.0F);
            float var17 = 0.09375F;
            bfl.a(var17, var17, var17);
            var2.o.i();
            int var18 = var2.f.b(new cj(var4, var6 + 0.3, var8), 0);
            bqs.a(bqs.r, var18 % 65536, var18 / 65536);
            bfl.x();
            bfl.f();
            bfl.p();
            bfl.j();
            GL11.glEnable(2929);
            GL11.glDepthFunc(515);
            bfl.a(true);
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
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
               Recovered_19.eyes = Recovered_17.blink(this.seconds) ? 1 : 0;
               Recovered_2e.render(this.walkingCatModel, Recovered_19.catPainter(this.catBreed.getString()));
               Recovered_19.eyes = 0;
            } else if (this.walking) {
               var13.px = var13.py = var13.pz = 0.0F;
               Recovered_2e.render(var13, Recovered_19.bunnyPainter(this.bunnyBreed.getString()));
            } else {
               this.drawPet(this.selfLoadout(), 0.0F, 0.0F, 0.0F);
            }

            if (var12) {
               Recovered_17.reset(var13);
            }
         } finally {
            this.shadowOff = false;
            bfl.o();
            bfl.w();
            var2.o.h();
            bfl.F();
         }
      }
   }

   private static final class CapeTex {
      jy loc;
      volatile int w;
      volatile int h;

      private CapeTex() {
      }
   }

   private final class Layer implements blb<bet> {
      private final bln renderer;

      Layer(bln var2) {
         this.renderer = var2;
      }

      public void doRenderLayer(bet var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
         if (!Uninject.off() && !var1.ax()) {
            boolean var9 = var1 == ave.A().h;
            Recovered_1b.Loadout var10 = var9 ? Recovered_1b.this.selfLoadout() : Recovered_3r.get().forPlayer(var1.aK());
            if (var10 != null && var10.any()) {
               bbr var11 = this.renderer.g();
               if (var10.cape && !var10.capeSource.isEmpty()) {
                  Recovered_1b.CapeTex var12 = Recovered_1b.this.capeTexture(var10.capeSource);
                  if (var12 != null) {
                     Recovered_1b.this.renderCape(var1, var11, var12, var4);
                  }
               }

               bfl.E();
               if (var1.av()) {
                  bfl.b(0.0F, 0.2F, 0.0F);
               }

               bfl.x();
               bfl.f();
               bfl.p();
               bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
               String var16 = var10.shoulder;
               boolean var13 = var10.pet && S.d("UrCmaGMqlWQ=", -1942864662).equals(var16);
               boolean var14 = var10.pet && !S.d("bBU4yxPuUw0=", 1772284248).equals(var16) && !S.d("XMK8fZbw0pJxy1bW", 504409998).equals(var16);
               if (var10.halo || var10.ears || var13) {
                  bfl.E();
                  var11.e.c(var8);
                  bfl.a(var8, var8, var8);
                  if (var10.halo) {
                     Recovered_1b.this.haloModel.py = (var13 ? -21.0F : -11.5F) + (float)Math.sin(var5 * 0.08F) * 0.4F;
                     Recovered_1b.this.haloModel.ry = var5 * 1.5F;
                     Recovered_2e.render(Recovered_1b.this.haloModel, Recovered_19.haloPainter(var10.haloColour));
                  }

                  if (var10.ears) {
                     Recovered_2e.render(Recovered_1b.this.earsModel, Recovered_19.earPainter(var10.earColour));
                  }

                  if (var13) {
                     Recovered_1b.this.drawPet(var10, var5, 0.0F, -8.0F);
                  }

                  bfl.F();
               }

               if (var10.wings || var14) {
                  bfl.E();
                  var11.g.c(var8);
                  bfl.a(var8, var8, var8);
                  if (var10.wings) {
                     if (var10.flap) {
                        Recovered_17.applyWings(
                           Recovered_1b.this.rightWing, Recovered_1b.this.leftWing, Recovered_1b.this.wingSpread, Recovered_1b.this.wingLift
                        );
                     } else {
                        Recovered_17.applyWings(Recovered_1b.this.rightWing, Recovered_1b.this.leftWing, 30.0F, 0.0F);
                     }

                     Recovered_2e.Painter var15 = Recovered_19.wingPainter(var10.wingColour);
                     Recovered_2e.render(Recovered_1b.this.rightWing, var15);
                     Recovered_2e.render(Recovered_1b.this.leftWing, var15);
                  }

                  if (var14) {
                     Recovered_1b.this.drawPet(var10, var5, S.d("PktkT+w5Nd6k7XqSleDpjmAezZ5asnAxROJsJg==", 619194325).equals(var16) ? -6.0F : 6.0F, 0.0F);
                  }

                  bfl.F();
               }

               if (var9 && S.d("G1bryQP6", 761278036).equals(Recovered_1b.previewing) && S.d("Eq9k9jwuiHyr+fg/", 678541381).equals(var16)) {
                  bfl.E();
                  bfl.a(var8, var8, var8);
                  bfl.b(15.0F, 24.0F, 3.0F);
                  bfl.a(1.5F, 1.5F, 1.5F);
                  Recovered_1b.this.drawPet(var10, var5, 0.0F, 0.0F);
                  bfl.F();
               }

               bfl.o();
               bfl.e();
               bfl.w();
               bfl.F();
            }
         }
      }

      public boolean b() {
         return false;
      }
   }

   public static final class Loadout {
      boolean halo;
      String haloColour = S.d("hlysiddzH8Q=", 645449557);
      boolean wings;
      String wingColour = S.d("4kzot46J7OejdA==", -2082436649);
      boolean flap = true;
      boolean ears;
      String earColour = S.d("gvp2ygpQAmvR+w==", -1876457017);
      boolean pet;
      String petType = S.d("Eta33Sma", 1556709938);
      String catBreed = S.d("2VJS5TbL1j3hNzCD", 800556179);
      String bunnyBreed = S.d("TjPOOf6LTNGY+SBThIgoXN3Kxx7Mzg==", -1405602962);
      String bunnyEars = S.d("U2AdLP8i", 880969148);
      String shoulder = S.d("R40ksIi4wu5codskWAi+0vMgBJFBjPhAi1c=", 14048491);
      boolean cape;
      String capeSource = "";

      boolean any() {
         return this.halo || this.wings || this.ears || this.pet || this.cape && !this.capeSource.isEmpty();
      }

      String toWire() {
         JsonObject var1 = new JsonObject();
         if (this.halo) {
            var1.addProperty(S.d("QC1C4Q==", 851111057), 1);
            var1.addProperty(S.d("VTolOw==", 238560596), this.haloColour);
         }

         if (this.wings) {
            var1.addProperty(S.d("QxIUng==", 1220218711), 1);
            var1.addProperty(S.d("OFwhVg==", -2089776726), this.wingColour);
            if (this.flap) {
               var1.addProperty(S.d("1yTKCg==", -1382373344), 1);
            }
         }

         if (this.ears) {
            var1.addProperty(S.d("dSgvFA==", 1113933942), 1);
            var1.addProperty(S.d("cQk9Cw==", 2124739867), this.earColour);
         }

         if (this.pet) {
            var1.addProperty(S.d("LhPjCQ==", 602297293), 1);
            var1.addProperty(S.d("bjrMNA==", -1378155038), this.petType);
            var1.addProperty(S.d("yz4qAA==", -1650738932), this.catBreed);
            var1.addProperty(S.d("8DN57Q==", -1156161917), this.bunnyBreed);
            var1.addProperty(S.d("2FQV/g==", -1562178696), this.bunnyEars);
            var1.addProperty(S.d("+Z2qXg==", 2049473125), this.shoulder);
         }

         if (this.cape && !this.capeSource.isEmpty()) {
            var1.addProperty(S.d("XSQqKQ==", 1432766241), 1);
            var1.addProperty(S.d("SP43nA==", 508566579), this.capeSource);
         }

         return var1.toString();
      }

      static Recovered_1b.Loadout fromWire(String var0) {
         Recovered_1b.Loadout var1 = new Recovered_1b.Loadout();

         try {
            JsonObject var2 = new JsonParser().parse(var0).getAsJsonObject();
            var1.halo = var2.has(S.d("vGaK6w==", -1764236356));
            var1.haloColour = str(var2, S.d("i3q41w==", -1144877709), var1.haloColour);
            var1.wings = var2.has(S.d("4sQ1tg==", -718341294));
            var1.wingColour = str(var2, S.d("7bs2Mw==", 1033783153), var1.wingColour);
            var1.flap = var2.has(S.d("Cmu8Qw==", -611184907));
            var1.ears = var2.has(S.d("1nfqvA==", -1021851481));
            var1.earColour = str(var2, S.d("AWzUjA==", 1433183189), var1.earColour);
            var1.pet = var2.has(S.d("ATgJEA==", -434182958));
            var1.petType = str(var2, S.d("yBgHZA==", 216776051), var1.petType);
            var1.catBreed = str(var2, S.d("2WOmmA==", -1055294653), var1.catBreed);
            var1.bunnyBreed = str(var2, S.d("EbEdfg==", -441602627), var1.bunnyBreed);
            var1.bunnyEars = str(var2, S.d("3Ve03Q==", 1698922040), var1.bunnyEars);
            var1.shoulder = str(var2, S.d("o8Ynuw==", 1530651227), var1.shoulder);
            var1.cape = var2.has(S.d("YYUQtQ==", -538482879));
            var1.capeSource = str(var2, S.d("KDWtqA==", 295751291), var1.capeSource);
         } catch (Throwable var3) {
         }

         return var1;
      }

      private static String str(JsonObject var0, String var1, String var2) {
         return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsString() : var2;
      }
   }
}
