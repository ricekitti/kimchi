package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.util.Conditions;
import com.snowy.util.InboundPackets;

public final class Recovered_2z {
   public static final String CAT = S.d("FpBug90a", 1709623573);
   private static final String NAME = S.d("MU0lIkLj", -566657036);
   public static final String INSTANT = S.d("dn8fUTyCHjgAxhvfdx4=", -1355568868);
   public static final String VEHICLE = S.d("eb9Yjn4TeX88Qgnt808=", -1603132693);
   public static final String BOAT = S.d("GLuMS7YfS1wQcDzWqvkbVezB", -400547903);
   public static final String BLOCK_UNDER = S.d("a8NIP9E2QhyVW5Dl7XPGw+LMF4YETg==", 94837421);
   public static final String KNOCKBACK = S.d("hZXJN6/1NKSI2VV3o9IYA5tb", 323056485);
   public static final String EXPLOSION = S.d("EWAay75/Z02nGrtivTER13rx", 1271508470);
   public static final String HURT = S.d("plD3383UBgI=", -1582123379);
   public static final String TELEPORT = S.d("DKweIaiGiLIB64WeRDT1XA==", -1452281638);
   public static final String POTION_END = S.d("V0suE64RuKPJNWmjw0EXOQIQhJk=", 928948883);
   private static final String[] MODES = new String[]{
      S.d("VF9w0h+Vmz/x8BCCF9Y=", 941609989),
      S.d("tvxZKnlyj6t0u3kR+Jo=", 1406195915),
      S.d("F82m2k7IZSP5QiXwWGJU80Ff", 1152245486),
      S.d("W55yey6mYGgk0CrdGrpPKRApqTEUaw==", 2134814547),
      S.d("gKsNZC4uemyyGCz6F2/XWBsL", 1489967234),
      S.d("AWgMmEAn08WYJVTEfMo1meSA", 78518010),
      S.d("eyl6GvOD/a4=", -696444317),
      S.d("d4D1ENVrslkMaOEySXax+w==", -271819111),
      S.d("ssJdLpqw2CYCiYUysOXSYx4ULTQ=", 1516467409)
   };
   private static Recovered_2z instance;
   private final Property enabled;
   private final Property mode;
   private final Property speed;
   private final Property verticalSpeed;
   private final Property holdKeepAlives;
   private final Property maxHold;
   private final Property stopOnSetback;
   private final Property stealth;
   private boolean wasEnabled;
   private boolean armed;
   private volatile boolean active;
   private volatile boolean triggered;
   private volatile boolean setbackSeen;
   private volatile InboundPackets.Hold hold;
   private int heldTicks;
   private int[] armBlock;
   private double flyX;
   private double flyY;
   private double flyZ;
   private double startX;
   private double startY;
   private double startZ;

   public Recovered_2z(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("rJTl2GOa", 60126540),
         S.d("wqv8kPYlI/1NmgmRYbA=", 1201674977),
         false,
         S.d(
            "T3wwyLelmse9rdeEX9J6bfa7smLr5nfrJbaLTuXQZvfDE8OAke7OpFflDWPzGW2rzniqOQsa91ejefJP2q5jyPNJMWC7QwbHgddDXpOqUwzcjniILKMYD4swETYg6hUQ5De1WaPKAINxhofeD6ZoDLb6/ibJ91SZM5vqBt68uxPneJJRUHMHB6znTlmG9PTIYEJJ+3YzbTfZWkrzVnFi7pLY5In+eJWahXSk2QPoDUWtF7gO/fxyYQWEQShGB7g8loxaV0T0JWQJjY1ZgryaertKs+iT9Y06u4Ch8xNAidUcclYy+t3vx/mB",
            -1974349615
         )
      );
      this.mode = var1.get(
         S.d("WrWKY+e3", 684985682),
         S.d("DZ4GItBv9FrhCkMePro=", -61501345),
         S.d("UWy0unV4oEx7Zma1zoo=", -1729860974),
         S.d(
            "aCBILivlxyIfQUkHiWytx511Hv9o1JPkluA4eCqrEuCt+CU984snUCP5IDir0U7OKbaskNn4P/4dWeM8EzWQTFSC4LL6suImbQGwyrbWfUFTCxejuUrSUqMmDyFFdszqYF6C2I8SUkIJzE2c+7ajdDxPxAw7aOUlmrExXZPY3arG+fUx0nKxy/i/F4M86clnXkk9V5C4lEYBp7ykclgp+86El0I/ZYsZrR2fMHl1FMUVzgB9EUWDptmBwISLo1UMVRL+akPnQNh8i65GGT4w4XjV2Q79l6Sz9ZCrkM40GzWJ0rJ8xcvK5ZEZZqgSCvyqIuHzKPOAWfk=",
            567483962
         ),
         MODES
      );
      this.speed = var1.get(
         S.d("yU9I6HB+", 1923122698),
         S.d("NUeptAwlrmsbXA==", -205559108),
         1.0,
         S.d("ZoVeBkMAVBidOFlbGWrlbZ54jgrp7uY3lAEQnap5Blevhf5YoUAgz2qmsmUFqaHbxKDMToRm0mDd2HFgC7Y=", 1314823499),
         0.25,
         5.0
      );
      this.verticalSpeed = var1.get(
         S.d("+MABvA8k", -130237216),
         S.d("cAD8QVO7ocWbjXw3BS6QOEaPVajeE7gwWtYGGQ==", 935463031),
         0.6,
         S.d("cFA97xPKNegM3FOMxSDam8qAxVIabRaQYC2Tunj6IzQI+0EPSnQjuflONX9ei+efEex5MDhVgZ+YywladeST3xvoSeuYh2L4HU1X37NPj9lyNL2q", 295417085),
         0.1,
         3.0
      );
      this.holdKeepAlives = var1.get(
         S.d("ipDptA63", 1711617493),
         S.d("k+ELRaV30DdLlEWe7x24sDJ7U924E0U+hAf8+hJY9D4=", -1613978126),
         false,
         S.d(
            "53rMC7EPmSKi7oLte9s4emgPocVU1p6TLQFjvImeWKVjDxKq47TuSMCt8kdtgjIK/uUkPhInKdmHK+eYwxJqEan/eIrC2nvqfS6+H75bQX4zu0G9O9s4zoGePUgAkeJcApcryZ+G/mQmvKuUY1oqbr13PWD3lL2CaPVxcdmfDSfNtGDKbep4AK6SDLu5EeGEdAPW1rZOfMI3ihZCFHnuoUI207XKCHMxUccb3HG0vQEgTr84uOEw+A==",
            631345972
         )
      );
      this.maxHold = var1.get(
         S.d("M8Sh6oRz", -2061175214),
         S.d("mivQCUZDE/CeK9aGm2XXtg==", -819450874),
         100,
         S.d(
            "ueuFCsARt/7JAXO2dFfjSUKHqZc8FEa79vj6YsfNb4TPVaUhQaR+APRrB8B+T7c9W2c0+8XfitrqbBScNdbLbhOFVc3yl3jrETihgmz05ORtlp7NlGtNdU/1u/R6i9O6CUeyqeksB9LZDoXZDNmLHwF3IJAjxgnpOs/iluNs",
            -1815369130
         ),
         20,
         200
      );
      this.stopOnSetback = var1.get(
         S.d("hRqWiTfX", -410803870),
         S.d("f5JLk9P6MnuGaiHAAygHKDv8geTvwofLVA8NOk9K", 1026381974),
         true,
         S.d(
            "tL/ZfS60y+IrjY8RgAb7pJH57KSV6XYZ6GZS0fvnRgaxKKlaVraoG4NdwjXnyicv3+bZstZcamO7KQNzQJy6R9Bxk+30ER2GDdPIbQ78arMmNJZIU4zFRm+LtKeZHKChZRyBNgx/WrvcJdXh3mzqAvNwhLAxTWuyF4glC3xshrw44z3g6C7VYLH0GbM=",
            1112721732
         )
      );
      this.stealth = var1.get(
         S.d("77EBJ17g", -779686179),
         S.d("zYKjNgPdcIS7GuIZipPpx86S7mP3aXJRoSu5Ug==", 105432267),
         false,
         S.d(
            "S/AvRNBUAz7Uya3Z1+wS95oTKCcd6sDZAKE12hTCeXfvGl5aMkM1jr75mclZYQKUmgy8FJyO6NXzF8yWPdfJ9OeeB+Klf6TApL76S2f2/DyC25U3GwvMO06Aoi15PgsDTHJeLgZU/AEXJU61+mT5gY6lsyRs7/Oo6lLNlelVCzUV9SXhgeNOeIZTUuu7/QeIeifR1wOaP1x2hfvxIkT3IUDO1r0VFo7M8RyUoRahR1YQ93ONOuo3tPBv1vCsOGQF8ig+c7QraNsy0i4trjST6QSNHqmVcgAJocBmUKPixKfV6bvqFDpXu90SOJtXZOrBkLRE65waAyzQFpgiJd8Aex6cXDri9LXpPSXNjBPrUvsO+4QbcEgA3cCS9EMn/lPCPhrPxXz3ZM88X3qX3QFncOEokM60WHz/uY+N74wnmPDM7cruFpj5sZHt0boIOflJmjNXgaIys4lPM+CFrFWmooq280rMU5E1ranpjK0OkG26uVN5m3CyTLVPfSY=",
            -1999855203
         )
      );
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(ff<?> var1) {
            Recovered_2z.this.onPacketReceive(var1);
         }
      });
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property speedProp() {
      return this.speed;
   }

   public Property verticalSpeedProp() {
      return this.verticalSpeed;
   }

   public Property holdKeepAlivesProp() {
      return this.holdKeepAlives;
   }

   public Property maxHoldProp() {
      return this.maxHold;
   }

   public Property stopOnSetbackProp() {
      return this.stopOnSetback;
   }

   public Property stealthProp() {
      return this.stealth;
   }

   private static boolean inWorld(ave var0) {
      return var0.h != null && var0.f != null;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         ave var2 = ave.A();
         boolean var3 = this.enabled.getBoolean();
         if (var3 != this.wasEnabled) {
            this.wasEnabled = var3;
            if (var3) {
               this.onEnable(var2);
            } else {
               this.onDisable(var2);
            }
         }

         if (this.active) {
            if (!inWorld(var2) || var2.h.I) {
               this.stop(var2, S.d("g1R6li9VdGvXJY2YN+PETXlTtTW0MWVV/ix89Q==", -1429190329));
               return;
            }

            if (this.setbackSeen) {
               Conditions.message(
                  S.d("bsycsthS", 451442617),
                  S.d(
                        "AQNdcOmp87uhC9k0fvh+0L0kRmjZC++BDwe1uLcqAcZ7TOM5nNJj99fqVZNUlUbP2ngEnwa6ipY/MTM8UDNGIDbSl8FlheDyyQ4XQLf/UPt6dCIfKhTRcNxxeUA=",
                        2006662729
                     )
                     + this.mode.getString()
                     + S.d("fds=", 954461647)
               );
               if (this.stopOnSetback.getBoolean()) {
                  this.stop(var2, S.d("Ce31O8NNq9SEITn6t50=", 500384546));
                  return;
               }

               this.setbackSeen = false;
            }

            if (++this.heldTicks >= this.maxHold.getInt(100)) {
               this.stop(var2, S.d("myDmQtx8TNIQYwSHvTsOvw==", -498567381));
               return;
            }
         } else if (this.armed && inWorld(var2) && (this.triggered || this.armTriggerMet(var2))) {
            this.startFlight(var2);
         }
      }
   }

   private void onEnable(ave var1) {
      this.armed = false;
      this.triggered = false;
      this.setbackSeen = false;
      if (inWorld(var1)) {
         if (S.d("Lqy1zNIWKo4fGcCZaCY=", -1196214168).equals(this.mode.getString())) {
            this.startFlight(var1);
         } else {
            this.armed = true;
            if (S.d("CEAZ0TCbHRJlv1e4JBMmq/LD2YRkSw==", -1719009287).equals(this.mode.getString())) {
               bew var2 = var1.h;
               this.armBlock = new int[]{ns.c(var2.s), ns.c(var2.t - 0.5), ns.c(var2.u)};
            }

            Conditions.message(
               S.d("Gcw10NLA", -860086653),
               S.d("//Myp+FyXaOatrGRg2kybCTjW4M=", -763866240) + this.mode.getString() + S.d("vI14NTa6oqk=", -1219393462) + this.hint(this.mode.getString())
            );
         }
      }
   }

   private void onDisable(ave var1) {
      if (this.active) {
         this.stop(var1, S.d("wQ7ec7NQMrKkyjaylm6l0Q==", 2018261602));
      }

      this.armed = false;
   }

   private String hint(String var1) {
      if (S.d("KSj+oQkwhCFP8UdP3j4=", 83564857).equals(var1)) {
         return S.d("A4h9iWvRmd+ljigY8qe0GSyqHH014+eMaccveVmw1sVnB9FFQf4rsb9Cp8t/DownAdM+00KzOLNEHrfL7ImteTJY4URbXmq5y88=", 1621334077);
      } else if (S.d("RRiMgfQm2VgwC6HcdJKVS10c", 2066421963).equals(var1)) {
         return S.d(
            "7gCH8GHz0zpKzRKT977G1dNRpzsq1BhiiuNmHFmTL7sunP4cPZwRzzmV0dhlSe56yF6INL8Fu08zN3Q72Et27A5BvYG7pY8Dhnevc6A0tdYt6+t2UtX3JGEt7rRtdVAUlGYahlk2aqBpC8Ny5y7h33MXw5cFafl7dYsIAiKd6n58dlI6QzVmSparEo/klxPGd1Yf+Tvb3XVllg==",
            -966945507
         );
      } else if (S.d("+TpNPMR5ApqQcRj8cbahD/6aBrJ/ew==", 1557045494).equals(var1)) {
         return S.d("/c7ZFy7OUvz9qFUOwspjyZLbui6cOPuP/m3DcAOzfLb0lQt0vUxz6rUZAzMwsIwD", -1766701415);
      } else if (S.d("CeOBsZ//7i9GTZffn5hpEaax", 1761436644).equals(var1)) {
         return S.d("b+JsqNWbpQ8mb52/BKs=", 764290461);
      } else if (S.d("QEl1qfIBHucaf4SCLknT7ZQL", -655948458).equals(var1)) {
         return S.d(
            "V0e/afBFMmrNWFtjM19Nvh8Mbu2+oi85BeqjPvO5aMlXhTjrfSNKL6TZxT4fTa6F6rBN9VI1qqoGZK703NUITJsOpBhRgIEjCDCyFg9KYVRXFE8Mt1w+0e0IhKDqrxozlDTvMO1e1h2/ZTkoWrzGWuLG5Tlmn4Xh3yOzVg==",
            -1080346325
         );
      } else if (S.d("obtfPYFRYYQ=", -1457086892).equals(var1)) {
         return S.d(
            "pxnjJXifKWmyl9h+XIA8wq8W4Pk8ioLiXNgQQnamfJrSkh63hqIdfiLlAPwGf26XFyRBYgL2sM3c0wmwLkVrsuEc5WReW5Tn2MyOlfbuO7SQACzGdOYowDUpb19enAH15F9DqC+ZnJ9mwaT6HKce/1IzZuht5xkxiYwyn9m8jE5acDFuImygF8lv6fOrpnESka3ZiTDsND4=",
            -377812082
         );
      } else if (S.d("78NAV2XwfaYY184pMYJy9w==", -1610299873).equals(var1)) {
         return S.d(
            "OijHXIvLThfRJeIQeA+HCOtl8qQr3SCOLXpYt1jAakTaZ4R9bceRY3E/hNOZJBnQwci1GrH+wWBmQrpxAEUDLlGiopsow0wcgpv+oFwgDMPtvxOnlcF2dA/k1Jd7TGRu", 986484451
         );
      } else {
         return S.d("HULkKofER2F24wPQgIiCSwycbsw=", 740456828).equals(var1)
            ? S.d("xOI4CxVEvOa+n2rQsIi39W8elWDk7dQdHE3JeoCHsarGBsRlozDqv3Jtlt2o/jYB5Wx2LdpG", 1024448226)
            : "";
      }
   }

   private boolean armTriggerMet(ave var1) {
      String var2 = this.mode.getString();
      if (S.d("LZ17JX0lrMnSzugNFSQ=", -1221131830).equals(var2)) {
         return var1.h.au();
      } else if (S.d("vfte7PrSaqjaXtVC4QaXGdHP", 331043134).equals(var2)) {
         return this.hardColliderNear(var1);
      } else if (S.d("F5vF0czbyzNGxBxNE2poFD9NYLPHdA==", -1846108278).equals(var2) && this.armBlock != null) {
         afh var3 = var1.f.p(new cj(this.armBlock[0], this.armBlock[1], this.armBlock[2])).c();
         return var3.t() == arm.a;
      } else {
         return false;
      }
   }

   private boolean hardColliderNear(ave var1) {
      aug var2 = var1.h.aR().b(1.0, 1.0, 1.0);

      for (Object var4 : var1.f.b(var1.h, var2)) {
         if (var4 instanceof ux || var4 instanceof va) {
            return true;
         }
      }

      return false;
   }

   private void startFlight(ave var1) {
      bew var2 = var1.h;
      this.flyX = this.startX = var2.s;
      this.flyY = this.startY = var2.t;
      this.flyZ = this.startZ = var2.u;
      this.active = true;
      this.armed = false;
      this.triggered = false;
      this.setbackSeen = false;
      this.heldTicks = 0;
      final boolean var3 = this.holdKeepAlives.getBoolean();
      this.hold = InboundPackets.hold(S.d("XS4swpxG", 477084457), new InboundPackets.Rule() {
         @Override
         public boolean matches(ff<?> var1) {
            return var1 instanceof ga || var3 && var1 instanceof gn;
         }
      });
      Conditions.message(
         S.d("TnyPevDY", 129222722),
         S.d("NWf4CTaUz90Qt0LoU/YC8QkTBHTkylEJ", 504023477)
            + this.mode.getString()
            + S.d("FzB35ZJywXyKiI4fXsfHhOlgwv3iun16dkj3z2lSAtvpnqYbpmMD3LmkGmmJRA==", -592949798)
      );
   }

   private void stop(ave var1, String var2) {
      InboundPackets.Hold var3 = this.hold;
      this.hold = null;
      this.active = false;
      this.armed = false;
      int var4 = var3 == null ? 0 : var3.size();
      if (var3 != null) {
         var3.release();
      }

      double var5 = inWorld(var1) ? Math.sqrt(sq(var1.h.s - this.startX) + sq(var1.h.t - this.startY) + sq(var1.h.u - this.startZ)) : 0.0;
      Conditions.message(
         S.d("5wC/jHt8", -571595739),
         S.d("mHywpZcKA8snkMP3n9S2UTGIqrwMjQ==", 1587303915)
            + var2
            + S.d("biHMjTakFbZYdmdkGVfpu7eiPXmKjqp7gsEGEQ==", 147798646)
            + var4
            + S.d("/NhvHi/xOsJe5I9A+GMUuT56r6+Kv27tb9UJ241mVqQ6Zwu2G3CJm2KpLhGVE5M1", -209276520)
            + round(var5)
            + S.d("S8csH2W2DM8IEjlHSScS47NU", -1893498979)
      );
   }

   private static double sq(double var0) {
      return var0 * var0;
   }

   private static double round(double var0) {
      return Math.round(var0 * 10.0) / 10.0;
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.h && this.active && inWorld(var2)) {
         bew var3 = var2.h;
         if (var2.m == null) {
            double var4 = (down(var2, var2.t.Y) ? 1 : 0) - (down(var2, var2.t.aa) ? 1 : 0);
            double var6 = (down(var2, var2.t.Z) ? 1 : 0) - (down(var2, var2.t.ab) ? 1 : 0);
            if (var4 != 0.0 || var6 != 0.0) {
               double var8 = Math.sqrt(var4 * var4 + var6 * var6);
               double var10 = this.speed.getDouble(1.0) / var8;
               double var12 = Math.sin(Math.toRadians(var3.y));
               double var14 = Math.cos(Math.toRadians(var3.y));
               this.flyX += (var6 * var14 - var4 * var12) * var10;
               this.flyZ += (var4 * var14 + var6 * var12) * var10;
            }

            double var16 = this.verticalSpeed.getDouble(0.6);
            if (this.stealth.getBoolean()) {
               var16 = Math.min(var16, 0.03);
            }

            if (down(var2, var2.t.ac)) {
               this.flyY += var16;
            } else if (down(var2, var2.t.ad)) {
               this.flyY -= var16;
            }
         }

         var3.b(this.flyX, this.flyY, this.flyZ);
         var3.v = 0.0;
         var3.w = 0.0;
         var3.x = 0.0;
         var3.O = 0.0F;
         var3.C = false;
      }
   }

   private static boolean down(ave var0, avb var1) {
      return var1.i() != 0 && var1.d();
   }

   public static void adjustInput(beu var0) {
      Recovered_2z var1 = instance;
      if (var1 != null && var1.active) {
         var0.b = 0.0F;
         var0.a = 0.0F;
         var0.c = false;
         var0.d = false;
      }
   }

   public static boolean onPacketSend(ff<?> var0) {
      Recovered_2z var1 = instance;
      ave var2 = ave.A();
      if (var1 != null && var1.active && inWorld(var2) && var0 instanceof ip) {
         if (var2.u() != null) {
            var2.u().a().a(new ip.b(var1.flyX, var1.flyY, var1.flyZ, var2.h.y, var2.h.z, false));
         }

         return true;
      } else {
         return false;
      }
   }

   private void onPacketReceive(ff<?> var1) {
      if (this.active) {
         if (var1 instanceof fi) {
            this.setbackSeen = true;
         }
      } else if (this.armed && !this.triggered) {
         ave var2 = ave.A();
         if (inWorld(var2)) {
            String var3 = this.mode.getString();
            if (S.d("2oZ/cGOYOlVxgvxkif7pt1vO", 1000045285).equals(var3) && var1 instanceof hm) {
               hm var6 = (hm)var1;
               if (var6.a() == var2.h.F() && (var6.b() != 0 || var6.c() != 0 || var6.d() != 0)) {
                  this.triggered = true;
               }
            } else if (S.d("R/VFZsazALlEKf7wK9O+y+Ck", -747180459).equals(var3) && var1 instanceof gk) {
               gk var5 = (gk)var1;
               if (var5.a() != 0.0F || var5.b() != 0.0F || var5.c() != 0.0F) {
                  this.triggered = true;
               }
            } else if (S.d("ApYIdW6JPew=", 464251561).equals(var3) && var1 instanceof gi) {
               gi var4 = (gi)var1;
               if (var4.a() == 2 && var4.a(var2.f) == var2.h) {
                  this.triggered = true;
               }
            } else if (S.d("ZuBIkXe8J+NXcn5h76A2WA==", -1901834127).equals(var3) && var1 instanceof fi) {
               this.triggered = true;
            } else if (S.d("CF4GxbFi+E6k449PQdyNMwg4xUc=", -1385385327).equals(var3) && var1 instanceof hc) {
               this.triggered = true;
            }
         }
      }
   }

   public static boolean isActive() {
      return instance != null && instance.active;
   }
}
