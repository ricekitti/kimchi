package com.snowy.gui;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.util.font.Fonts;
import com.snowy.z.Recovered_3w;
import java.util.ArrayList;
import net.minecraft.unmapped.C_23014920;

public final class GuiConfig {
   public static final String CAT = S.d("Hl6pL5xOR6FSQkj0Z55Ntg==", 644715782);
   private final Property scale;
   private final Property theme;
   private final Property style;
   private final Property hue;
   private final Property customColours;
   private final Property snow;
   private final Property blur;
   private final Property glow;
   private final Property petals;
   private final Property guiFont;
   private final Property listFont;
   private final Property noticeFont;
   private final Property dropdownLayout;
   private static final String HUD_FONTS_MOVED = S.d("feo1ym6c/ayjImYDB8i1aFIgep+e2P1QSvoTLJX0", -1903709163);

   public GuiConfig(Configuration var1) {
      this.scale = var1.get(
         S.d("pcSxh00LDOKF1t0CkpLUSg==", -721553334),
         S.d("TLUsc9LAOP2UgQ==", 2126466665),
         80,
         S.d("JDX+iYLjTGZusHDrS1+fuZ+J+k4ZzZCPI2jvDKTb2P/6ovCwoObLMRjLo1bP7wtoJkHxx1MWbkvnDU5/zEh2BbjV1lrMZbB0zOSF+dq6PooYc9Bu", -2014444697),
         50,
         200
      );
      Property var2 = var1.getCategory(S.d("OH8EOttlCw8peB0QGy1BvA==", -482515203)).get(S.d("wwdT1llGdRRRwA==", 42890039));
      if (var2 != null && S.d("Qvf/iHqVUWsn+eObINY=", -805963994).equals(var2.getString())) {
         var2.set(S.d("V7UKRojsN0ZOIDyXExizHA==", -1528755786));
      }

      this.style = var1.get(
         S.d("2PymXM6og/XpsaBVcqLmLw==", -1666610931),
         S.d("mJGawpnGOZaYzg==", -829611530),
         S.d("NAcEzfzJgWwYPBsp", -804356107),
         S.d(
            "AmtKICY8L+BYIhmo6m6KcgTAc0sIcuiYrzsxDjvYr0Hys6EjoYEw8h2yuVkSuRcm2L2XkSPQMhuKT/7oyysx6aUEZBmjyXfg1JEVUAP+x1UdH/WggNuG1abK5T44b8RNwZ3UFCyWjAixq/6dwrkV+bUjsxCBMI1THG5NT+MP3d2qrwFiuMxNdk14iRDwFE8rjVtnS0Tg9GMjalTH6cWZoIPIYJ5psOzZmK6twL737Fqxw5pGZYa/kAg88epKDjhOL8LRCXWezOR37g==",
            745678948
         ),
         new String[]{S.d("58rFbE0ulkwZzBbR", -1679821477), S.d("PpToGLxUcMrZFz88ZrvALQ==", 579457341)}
      );
      this.scale.global = true;
      this.style.global = true;
      this.dropdownLayout = var1.get(
         S.d("fX9/dSUgywZRPjPKy7PA2g==", -410688640),
         S.d("XRgJp3Yln6utdiyG/6e3ovWucaNbMMh1Sa1y077x", 323807189),
         "",
         S.d(
            "J7iqmy02+QnOCCvrPaAdr2lbJOMQicVms0Gl5iO4/FD6iBHyIO+JnkKUMIVKeBa6ZNFKwcRLJudKufE07pYw7Rj8SeTxsLG8Pvm79EfKLcwQBP78elEGEnoNlLp7NUKI7R/qiu9su/sbhKUjvSEnSpAVvwKzF9Ep4PsITtvQZyW7ctL3GRiLGd37HvCB5+GMBUDsrmaC9Y8y2aQ2MgUdhuKhW3SLCzwz",
            525149940
         )
      );
      this.dropdownLayout.global = true;
      this.theme = var1.get(
         S.d("m3Y0tRqvt8NY9y3RuZdq/g==", -570362482),
         S.d("Gbx7YurwCvdtEQ==", -483979288),
         S.d("ZMH1kTAfZxE=", -195846728),
         S.d(
            "8nqhdYwGCQSxwqGaYtVQJCf9oM1lXhm9d6z0y45cgQifUtGf4ZKASNRPEDDSdUj+DUNWvuI0ijTjw4M/jNoxP+kv0s+Pzu9t2DMjwlZEtX2L72oBEqgCpodgX31NRCfgmirkT56BAZUcM1Tmy23KRygtyiT2/gljT/rrTph/QPmAtVKShlsMHIpdJWNUSinCeDyXGffEMHLus4BAI70BoC472zIZY7FLTACjG0OPbFIfp+S1qprZkWK0/IsjCdxkVHEeg9Ip1u55+tHW5vSiNBrvaNGo5ac2KOqtCB5y070+nn0FHzwWvIwPfb9P8pX60AS+PrSuJl3ZzRSgYfyvGfRYSV1/GBmmgEjZTxBsE+HGFEQrq2cuAbHQPxKEQgosaYKqFH2bWGQEDwXOOJOlIFb73qh/dVsUIbK97s+U91J261s25VsKdrtKwrTWLuO13CuzAUCwvfKsGHd4j7yx8oEU2RWX+mG43ATc2xpwW4L8F+Z0zfmHpM9hDcns0Eb8fheh+BLh/YZT5IWUWV1ka9XxExn2/NaVhY54j1ShDE3Vn1McSbxidquVtUvIOPZ7CSB59Bkv61lLmvsXqD+j35TWchVRHDXU4EB+F9QscWbWrhCiMUX1oIp24mcOPOBYQi9HgoToEuw201aV60esMMS5cd7vqykvgY2AE4bQiLSOjQLbdKbcCFL2BS7oipD16YKj6ACjxVZ/Qd+2wyuUred4cApyhUFiABCLQQeQqzGW5mgjuSXIlfP7FqTeK6TTxUIW7dD9gvYDZuNq",
            -815588021
         ),
         Theme.NAMES
      );
      this.hue = var1.get(
         S.d("YH1x0O4nowlxnSaDY1Pfow==", -1874463814),
         S.d("DGlgNCfB", -341352709),
         210,
         S.d("S5JGluoRHpb4MIFHns49WyrfQMIJKs4D2p2AHxogVTlGBK7UqDAg018/yrJ7E5tcDjb89qf+e13EqLGOgKKsfg==", 2047628068),
         0,
         360
      );
      this.customColours = var1.get(
         S.d("33phlYxhQwx7yNIbBHElXg==", -638865003),
         S.d("CFIGCSnhv4lSnVr/gBVb7T8rkEIZqCAW1muRWA==", -1800737370),
         new String[]{S.d("6Cxn+hMWSWaHtqxTGqk=", 20700582), S.d("5Wmcle5FfF8UUEEyF6Q=", 309553405), S.d("xnnWxuI4Y2Zx390qplc=", 110783827)},
         S.d(
            "tgg9cdCYjcDj6a1gVOiROP+2UReLLl47hy8XYyvfHhTMwBTI29Saj+32qkRLIz5KC2QCE+IoEsKYr0YlJMUj02hZ+AHGjh0Me2eOTIBSwHTyU2CmslGxfHxsHlVg6P7VdKIRAZZSALv87VnFRvqvIw==",
            64100177
         )
      );
      this.snow = var1.get(
         S.d("r1MHXcbjhsB6IsBBgG1Hxg==", -1521576280),
         S.d("0K7DGrWyV3A=", -936796516),
         true,
         S.d("3Gc/ZD4L2LsE+3eqe7gqb63/ZRQLgbLtjhiiJxNTcU650nc/bj6N3R4DdOFWAPfxOPuv/zjksvHe9SaTHWChwZoc", -523454928)
      );
      this.blur = var1.get(
         S.d("PAscwR6En68pMKWWankAWA==", 1632688149),
         S.d("AIoGpd0LkpU=", -75082616),
         true,
         S.d("1Ht5Zs1A7lsWX/WnwjzA62wVyXENS9438vQBeuGKeVTy8OlFD/2trJAbQFQ2a8SfpCz300iN+RynuO7kkDQVP806MG0I2sTF", 589913774)
      );
      this.petals = var1.get(
         S.d("kIhEAGwmd188jkNxeTgznA==", -503291124),
         S.d("LsOuWrKPaqVGh9IV", 9255980),
         false,
         S.d("2pvmKJIqGm6GXO5/40M6YOnVrlKHbBa4SuOqzYXr1b72jjgtm9Vt1HspZSrkujquQo27yrf2PFxd8pEkxs3fE7bLiIYJDE99", -843280695)
      );
      this.glow = var1.get(
         S.d("2b3gtYSBMVBMB4MJvYj9BQ==", -1886816676),
         S.d("WDkwbduIULQ=", 813043288),
         true,
         S.d(
            "S+teTAqqmSgC+TBwTCuoSyR1NRbPjPsM08BIghhsH0arn36xMDZE8FgsO+1xKYtQDqfu8m2C7dCSsFE5CDjmgmWlC7J2JCfMxQC9r9yiox+X9UOT5Qz3lz++/IP5jbEb7KReVpZiwtOnHMvogahcSq5d",
            -1019053451
         )
      );
      String var3 = S.d(
         "18v/G1yWm2Z3YOpkUIL2KWoKgG2/iKlCI95h+MX24Y52BiaPHSObmh4Myt2um7U5HJ/uBIks6ieh1OweM9wOwOFj/WDBBUgSHwQxh6eGYrCdCWRkGcsEB2YkXCEpU6nG6VvXIrjIMcxH6z30RaJgDYbYPmbQDlvB0fiGC+yuLzfZ7g==",
         55080539
      );
      this.guiFont = var1.get(
         S.d("JAnVjMNoOlZxRehSvHcDAw==", -1466852692),
         S.d("60uriDLOfHjzWB5Ai/r0fA==", -1225410140),
         S.d("CVnD+cDMWoDyHZ5mbcg=", 128029304),
         S.d("ccvowYRW+OWsSY27oXnd/BKE1PSz77e6U3UJJevHusrqpi5/c46TOQ==", 1988744531) + var3,
         Fonts.NAMES
      );
      boolean var4 = var1.hasKey(S.d("kqjppz3qJjua3hd75VdQZw==", 1002922022), S.d("MPlw+ipiaIsWG8Q3peXwptufc0KRx+FYSdjzWBsv", -1694394763));
      this.listFont = var1.get(
         S.d("bV8T+pEopHUFRYZzT9EyHg==", -1748023641),
         S.d("Da2F7aFCxCs0ieiNnLULZHCAM1QYMrngfUGhOg==", -887769634),
         S.d("dBQe8BEV1+Z2LBxIxIOoS2Z1", 417368250),
         S.d("Z0hhZuX8rdBTWQolmgQ/EPct+gg0n2ut3A//UhyjzXOdimEEmuSWB7fK", -13891493) + var3,
         Fonts.NAMES
      );
      this.noticeFont = var1.get(
         S.d("GpxGm+jTgQHZhO0c6kU2og==", -254740762),
         S.d("HD4TkA5+mQ090fHPVHCnboVC1Je/RGhDNki7vU9tg1sGPA==", 1452409971),
         S.d("3mIYNxvgPNJH3ZOlI8yM4PYf", 720489441),
         S.d("Htpr5wIyLdtW9gqZvx318/vz2mj1TzhsaPoupN8PDiPfZ038JACGSv0whtr9Nl7IiRmM7iN/JKMMSOVxrkQFfnmG406PvvaA0IPO7KWK", 2097361987) + var3,
         Fonts.NAMES
      );
      if (!var4) {
         for (Property var8 : new Property[]{this.listFont, this.noticeFont}) {
            if (S.d("7z0S7b6LgsHLR+T04t4=", -938598579).equals(var8.getString())) {
               var8.set(S.d("mBGnIhKyWweZlksd3IpxQjrf", 627876167));
            }
         }

         var1.get(
            S.d("mwhSHrjiRXSIWWzlGBfWDQ==", -1560314623),
            S.d("/54uXaTWpi0HZ6XBc/hBiWshQotvW93+obOp5nfU", 1448456457),
            true,
            S.d("pcfTzbAQJqsPPI2q2zBAe1kscbKmWyKe/Q5Dpy1MXyh/q/HzAtuwaG0nCYUoo3VswW3zpTzwwNRK6IfXaJ/f212aW3IfWA0UCrOE4i7HQ21liJUI0a618htkXhu5ug==", -593199316)
         );
      }
   }

   Property scaleProp() {
      return this.scale;
   }

   Property styleProp() {
      return this.style;
   }

   String style() {
      return this.style.getString();
   }

   Property dropdownLayoutProp() {
      return this.dropdownLayout;
   }

   Property themeProp() {
      return this.theme;
   }

   String theme() {
      return this.theme.getString();
   }

   Property hueProp() {
      return this.hue;
   }

   Property customColoursProp() {
      return this.customColours;
   }

   int[] customColours() {
      ArrayList var1 = new ArrayList();

      for (String var5 : this.customColours.getStringList()) {
         if (var5 != null && !var5.trim().isEmpty()) {
            Integer var6 = Recovered_3w.parseColour(var5.trim(), 255);
            if (var6 != null) {
               var1.add(var6 | 0xFF000000);
            }
         }
      }

      if (var1.isEmpty()) {
         return new int[]{-10701825, -7353345, -36975};
      }

      int[] var7 = new int[var1.size()];

      for (int var8 = 0; var8 < var7.length; var8++) {
         var7[var8] = (Integer)var1.get(var8);
      }

      return var7;
   }

   Property snowProp() {
      return this.snow;
   }

   Property guiFontProp() {
      return this.guiFont;
   }

   Property listFontProp() {
      return this.listFont;
   }

   Property noticeFontProp() {
      return this.noticeFont;
   }

   Property petalsProp() {
      return this.petals;
   }

   boolean petals() {
      return this.petals.getBoolean();
   }

   Property glowProp() {
      return this.glow;
   }

   public boolean glow() {
      return this.glow.getBoolean();
   }

   Property blurProp() {
      return this.blur;
   }

   boolean blur() {
      return this.blur.getBoolean();
   }

   C_23014920 headingFont() {
      return Fonts.heading(this.guiFont.getString());
   }

   C_23014920 guiFont() {
      return Fonts.get(this.guiFont.getString());
   }

   C_23014920 listFont() {
      return Fonts.get(this.listFont.getString());
   }

   public C_23014920 noticeFont() {
      return Fonts.get(this.noticeFont.getString());
   }

   int scalePercent() {
      return this.scale.getInt(80);
   }

   int hue() {
      return this.hue.getInt(210);
   }

   boolean snow() {
      return this.snow.getBoolean(true);
   }
}
