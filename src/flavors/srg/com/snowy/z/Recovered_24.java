package com.snowy.z;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.core.event.WorldEvent;
import com.snowy.gui.HudStyle;
import com.snowy.module.Mod;
import com.snowy.util.BedWarsGame;
import com.snowy.util.Bots;
import com.snowy.util.Teams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemArmor.ArmorMaterial;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;

public final class Recovered_24 extends Mod {
   private static final long COOLDOWN_MS = 10000L;
   private static final String PING_NONE = S.d("Cz8mPMGcBck=", -1618030532);
   private static final String PING_IMPORTANT = S.d("Dm/m0VZUM6dl7UagpKBU9ieN", -1745473550);
   private static final String PING_ALL = S.d("Mbdo97QB", -1345838886);
   private final Property ping;
   private final Property popup;
   private final Property chainmail;
   private final Property iron;
   private final Property diamond;
   private final List<Recovered_24.Rule> rules = new ArrayList<>();
   private final Map<String, String> lastHeld = new HashMap<>();
   private final Map<String, Long> toldAt = new HashMap<>();
   private final Map<String, Integer> armour = new HashMap<>();

   public Recovered_24(Configuration var1) {
      super(
         var1,
         S.d("dy65CrGh/QM7fBKaD3I3pN14UR7jjQ==", 1029278579),
         S.d("jgbFPKWmty+rXYPMZZU=", -1768878518),
         S.d("+mwvqKaGQ+PzB9Sso0yM9R2CKsewRpKCxZQy3HwGQ7IYsw6VgEZvE25oOCGnUcNDrGF4gnsPoqgPhdwTTflQOC2N", 233685464)
      );
      this.partOf(Recovered_1i.master(var1));
      this.ping = this.mode(
         S.d("4rlR3Siwg21DOA==", -2102002845),
         S.d("gGPb2CHdaIo=", -564242210),
         S.d("lDGFt2Gz", -1844544427),
         new String[]{S.d("w7bhi+b9t+Q=", 570716196), S.d("6udpMnVmBad0VNKlLv9pOL1X", 1372885159), S.d("3y//YIDD", -873996901)},
         S.d(
            "Jt8C/I+hrIRl/cOYrQ+TXnMY5/ILAGDOC4WcKdtmtvmkHhFdlLDJS9Fmuw62ch1UV7q11Nn4x5380YgXyd9Rj7QCefUMlk195pMkcMBu9q8AtgF1o1680+a7BohaFB3G3Gm0HUeBKRIuGBIUd/fnnAJOgRwwJP3kAXz0Es0e7iFZgd/SrolYyHG0i12swbaHPvLJA3yO80bSG/5cDYQOCVa5/6L6TSiNW9jG+yHKH0ijhm+XJi3nvnhiTqeeyZ4Ecx8cOqVYHXVq7d9XkYlsDkCZuEY=",
            -1053736858
         )
      );
      this.popup = this.bool(
         S.d("NCExaFejAlfeqA==", -1027082690),
         S.d("eEhmGvp1JX2mH7wDs+s0BSAcca0=", -1331246042),
         false,
         S.d("OOqP37mF540FBwFM85r5huwlKzuiAI8CJn+Etlu1mACmNDRtu3fqJa0h51G4fISvaCzcG/uv25WUSkGb5HxXNzCkCg1jl9XgnmdB8Gsgut4=", -187095120)
      );
      Property var2 = this.bool(
         S.d("NJ80H0fy1Shrvw==", -958768874),
         S.d("wMmbGRvoH2IALYnl6qvrYmX+xcY=", -1279992208),
         true,
         S.d("114kkk2tOM43jldCutfq24Q3OYXwJRRPgFZqylptUugOjLapxJdhn7HZ21+9gbP5", 834698590)
      );
      Property var3 = this.bool(
         S.d("1HAJNQ3KrK6B+Q==", 1707691463),
         S.d("Wt+CZz2Cz4labVsoIAOISs0Ibghhvv19KKc=", -1250275038),
         true,
         S.d("su/WZ/Tu8M12WrTFELv0K5b3e8lcfY0EWuT4t443fJJM7J9ZIg5gxW6YSU9a5LAgDJI6aw==", -1930589787)
      );
      Property var4 = this.bool(
         S.d("/KjJvTyiMcJ7zg==", -1591246128),
         S.d("C13PoQ/U7N6gCxJZDr3Jnw==", 602853373),
         true,
         S.d("9I8ruUVz8oNbr9dA5b2FjyoyQMo48JRJfx/qesSgV4/7Sigb9Zqs6HSb", -642256459)
      );
      Property var5 = this.bool(
         S.d("JIiVK9HUWGAolQ==", 386739811),
         S.d("WSNVVwP+DwuVYO3W7F4nuf1A61cP42AUA1OewxPf", 1328123876),
         true,
         S.d("v6tXZ3ODSUZn60E7PnC+/k7lQPFi3dOWNOvTTNHaoEymLRHddRTK/U2/8rLBYjfgQzu/gjy7QXM=", 1075819001)
      );
      Property var6 = this.bool(
         S.d("kGIBnjWuUNB4og==", 1264145645),
         S.d("9FfeFVyS", -289975561),
         true,
         S.d("PD+iJIDjK998Ur6JIe+BS5wYZdWtMf8d2jM8jEJ14QBrb/e0zaMeroIcpgu0AU1LYl1LxZzFJnZxxzOkELUpY6I2TWbyPcc12MRDPlj70UU=", 1546513673)
      );
      Property var7 = this.bool(
         S.d("mqL4QT8hUCmRvg==", -353328575), S.d("5DVa3wa+", -1790108521), true, S.d("WgOPPIAQa9Erw4hK7GNUfKdMc/hXjERb2RW2Pw==", -865585423)
      );
      Property var8 = this.bool(
         S.d("wMbJyx0MBCH+Zw==", 1512085024),
         S.d("JOP1k3qf2vaZnuBYW9FuIw==", 684638920),
         true,
         S.d("q9LMakPCdOZzXUjtVzDLAFbVyVuSTZ4fDQFeiLBCfNEQ+RHfFNc=", -817245891)
      );
      Property var9 = this.bool(
         S.d("elYpP65UyBO3xw==", -1403133998),
         S.d("nYY2qw8u+FYtIP3KyIb7U8sqP90aag==", 2047236890),
         true,
         S.d("AaARAxWNUM5qUekySr+Cl7sRvEQBWfeCGJT4IH12WZYctH5ZrH4SSznyuj117sD9lKs=", -1634408758)
      );
      Property var10 = this.bool(
         S.d("O1m9DixEBGFeJA==", -1504334493),
         S.d("ZLaoZ9SNUG+aSR3gBwyuIe60c+o=", -877085437),
         true,
         S.d("w4r/yTkK+UHxxTluRo5iWHnmx2M+y+/fBC6wWpYkp1jzBF1OHX4xXkGhKDI5WA==", 1663035103)
      );
      Property var11 = this.bool(
         S.d("y+z2ZY2AcWHSGw==", -1244243492),
         S.d("lSN283pvmytDDmCNgGw=", -571909876),
         true,
         S.d(
            "5GknALNspiYXbnoTyW3dtazI3PMgEhCmJKvg0RedZq/UKI9GGxHarL/ybLpiHZs9gVRzsyo0Q8aVQUC1sr2B5fKbzVYelr5CzJuJRcB1ifiBhTJZHYiGHVYCRZFBdugE1+ATFJ1ebg86efhKXb/BL2hH",
            778966793
         )
      );
      Property var12 = this.bool(
         S.d("rFQw3SxF0bYuJA==", -1493446543),
         S.d("JmwdbminBoU8kvIFlZWsmo15/YgT5Pgx", 1227260990),
         true,
         S.d("894y4+c+UPCchA1qXFyroJscZRnntsjhtm6fxeV/8dnBYOvJCxSctCpYCc0VJ6+AjG4=", 1568954755)
      );
      Property var13 = this.bool(
         S.d("hHU1aX7TmzY6Ag==", -996819465),
         S.d("+dFVFsJF6OplS1HH2YtZgAFAt3BA1nuZ", -650765743),
         true,
         S.d("7myNTw/LnGjpm8xgNMC8+TAfaB02JofOvP/yBIJRsOcPEdS5ETth/3qiIFqBhrfHomo=", -179961741)
      );
      Property var14 = this.bool(
         S.d("Fi1dRbQLKTYJyA==", 2125609303),
         S.d("I1XzN3+yXaKCVgFCY/gFXf8miglQaUjj", -1606440157),
         true,
         S.d("Tjz4JRUp96hc7RCqEhVDxfm6JygOo5pdPsJb8yqlib5ZhYLNj3J8LVJnMatUQvPbd9E=", -1801075679)
      );
      Property var15 = this.bool(
         S.d("AmX4iCEVqj8ygQ==", -1181551085),
         S.d("kY4UFB2q7rn9eiIUnwtUEMct1kouSAoBOSMhzIGf", -504648538),
         true,
         S.d("eaUAQgszYpkI/zXuGepsXUGB9Er7dCG5Qa7V1YVDyRO2gY8qHt2t5NDCBOEku2rVl6SEu1Znldw=", 1184205340)
      );
      Property var16 = this.bool(
         S.d("KGuf3CdICmipZQ==", 10441354),
         S.d("f1buZfghIjhW87Irx5LJ+Ao1n1z7pYBGnDQryA==", 2040778207),
         true,
         S.d("eM+vRA7QHoe71O+e1s1xzMJoF+KCmk+OHY/46w+9qXgBRpXNd0+YhaJjd5tja8Zb5bfGYQkD", -173066850)
      );
      Property var17 = this.bool(
         S.d("NZQQ8sdnabDS2g==", 2060934363),
         S.d("HM/dlPHSqDsGLhjv", -1308790433),
         true,
         S.d("iZQYDKO2lLOcmQiIHZfpYgv2t0GNOz9SIXeHVJPmLEX/Wjgz6Xw=", 1087410966)
      );
      Property var18 = this.bool(
         S.d("5Ei/hvQRxT8g9w==", -1226764991),
         S.d("PyhMbaiYu7cEbu1fMUrN8ZctwEnX/s4c", -553537737),
         true,
         S.d("tOzpMRC8CUJXsTd7JhBjw0MKdZdm8qUDNGH8wYgxDYm/6LWCxdTVInLWGMF93jd67Cg=", 1796150274)
      );
      Property var19 = this.bool(
         S.d("l1d0VA5fZZxcLg==", 2145424902),
         S.d("VCG0AgxuAe3WEj3EyQk3FPc6hYEF5ey6/1nkvw==", 742020199),
         true,
         S.d(
            "qzChJmk4gHm+fnhpJdibQvwtu7XPlgMi/Bt7SIW18BJDtxUjfuJNUlH0C77bdBRiw2ynPoVI/5Izvq2itIXTWcVbabBSnruVDJQ0lsviiQFIX1lLt3LN+lLrOCVD4vn69UjzMCSp",
            266276254
         )
      );
      this.chainmail = this.bool(
         S.d("TN6qGBTThDUDXQ==", 1167898630),
         S.d("8bUXEiBBHxP/Zi9qSnqYepMITc/10F7aIOJTlEs4", 1381442533),
         true,
         S.d("HoEiCajONj8KV03DBn2Y8OuZUml0Cjyx5DjHFfH0NN/Ib93S9H+RlvcUfwOBs0zYWwxsClSosDvKgc0sBBiVfAALB0fgXSvW5hk2lmffelU0pldk", 613142793)
      );
      this.iron = this.bool(
         S.d("2jjEJcx7qJMURw==", 271430402),
         S.d("cCYazrJDoTYYKmgsmtNOn0U2La4=", 556576277),
         true,
         S.d("c/nSkMeQMOGwrkKTUblOayxS1igbfNyee1jp70iNjCNsXqeknH9L8yV52rNY+CZf8keaX/aKTYyBNGigySl00B+2SAmqWQP3Myo=", -1254922271)
      );
      this.diamond = this.bool(
         S.d("9YT5gEVEU7ibmg==", -1055343684),
         S.d("PPObcyO9iBgLYrU4H5NEDg2VOIEI65ZkBSU=", -1281514992),
         true,
         S.d("STj/BPf9LUuftR5+TAw+zRwXoADl81e+v5n+cR8np17Cb/d32/X2DCwocMZjXAFUAPixp9DBIE+sZvL5I4CuDvbC9cgJiLQZXw0wHGHG+gc=", -808940268)
      );
      this.named(
         S.d("e8xujIEV6j30dJWqypKKPwd8st/Euj2B", 1503971701),
         S.d("seD7CXWCU2qIdJO7K/Eize6Edm5GZQvA9B7gOQ==", 110256506),
         true,
         var18,
         S.d("iJsNwOKmKjbUxpnw9EtkapaXQhiYiN/F", -2047173209)
      );
      this.named(
         S.d("P42Bp3LEu4B7SSsFP8e4swC094aq/ZGVVN9Sbg==", -620481660),
         S.d("bDHhLDArgC1vUa92CCRwJ1ebDj9Q+bq/buoaRnOcd/8=", -730440707),
         true,
         var16,
         S.d("9gcnZL/qXFeV4OaYUnA3ewjuRYRVuyajt0bCbg==", -930767448)
      );
      this.named(
         S.d("/Qa54pMpEhSrjeBQfwL1NPNVQs6u7+ddnCFc4suo", 1478014087),
         S.d("j8DRMhwFthypFZnMQjFpLqFarbXCeNTtyuUMFvjE3X6NKw==", -332858581),
         false,
         var19,
         S.d("ZFTqgBjEOVQTUwl8LZRpXflK5dj4fDrDiPsBNKE9", -1677118580)
      );
      this.named(
         S.d("thJRt9UgETLbCvpzuRut5awSP5q2NKXd80A5dJsEB7bzXzaEfBc=", -1063817133),
         S.d("V8GqNKSBurluHF5lzlPtUm45goH5QI75otRbl+RFROoLvLEgStwoWRsk", 307319881),
         false,
         var19,
         S.d("MZ1fV+CvcNGAguI0vgo=", -613547277)
      );
      this.named(
         S.d("oMFa2AP7YmfINS9KfYXCx77x//E=", -337726723),
         S.d("k7h33qrJXVgXYuPQjmV/YgCR+4ju11QA", 83768509),
         false,
         var19,
         S.d("GR7SiXpUiuiCwWE62f665N/Bt+E=", -959834226)
      );
      this.named(
         S.d("/k3kSkkUEpFPeWls2wStKZJVNXV5ih3Hm1Q=", 1162916625),
         S.d("YnTSEnI5QudW4rj8R9lxCFOeUHBnSpUZIUUW4iUQ", -349100217),
         false,
         var19,
         S.d("CKatRsSrRppnpHbtMcf6B3XeMcZSld5AZcs=", -1669776360)
      );
      this.named(
         S.d("H3KUTseQC6JD0pC+V6e0UnaaQEq2dYG+0EfEnA==", -878853253),
         S.d("bVnZ7pardUe+lTwlb8xRjtRmr7b+2JRpufpM4x5kEkU=", -1062281367),
         false,
         var19,
         S.d("Cu83i/4UOaZkbwCgYgyO2rMXaZo=", -1658174442)
      );
      this.named(
         S.d("cXQra9izlH7ISP9HoTKQwrhnKnuyN66sKIKrWcaqhYlk3lyuIiJbUw==", -371142511),
         S.d("Fpquv7uvbT98wAUD2HlzfSXc5BKpMAzTsjmV/SWHUMZ7ua0P7NIO3d3yWlw=", 697509988),
         false,
         var19,
         S.d("JvsvASuAYLP9iljf1qo=", -1904858064)
      );
      this.named(
         S.d("Kyg5ec6tG5MuYtxUz1wSGh+ULaWvzSuGzyM=", 1110201750),
         S.d("gbCxEGhmTTKYYkoBMT89Q/NmaGYsV0vwg1dSuA21", -1568349041),
         false,
         var19,
         S.d("X7L2GhWjdUMPmzLdhX7mcawOg6GeFXIDct0=", 513071558)
      );
      this.named(
         S.d("ea793Tg36qkHxWva1OkMLA==", -489514797), S.d("30RPrzr8p+tq0b5FCmV/mKHqnTs=", 329005969), false, var19, S.d("ckjnqs9wku4uwxKfZMXzQQ==", 154202684)
      );
      this.named(
         S.d("LyMYmZitN4ibvq0sjpV8ov3o7576aORI3gCMqg==", 1054339451),
         S.d("+qVEFYJmp7ZElUNWnL0d1vFY6tvq6yrYM/kkLfKrN/o=", -503294697),
         false,
         var19,
         S.d("fHNB88MGvswv6ZMncRljvuQsQxBjGUdxFU0UpQ==", 602374587)
      );
      this.named(
         S.d("dspp3/SxHKvLmfjj/tc56SLUNp3FDyGUoBWxULpcWfJtpIKANyvmx6tI9c2/2my3eEszHrKU7VScgg==", 269471555),
         S.d("/BQmv3uGYi+DuasefYerJXFfv490KjQDaF6SjjE4wX5bQTXCie0FVs2nPmlu5Br1B5yZYmzd0wTELi7RNEg=", -1009823192),
         false,
         var19,
         S.d("M6AxKMxE3bpwl6ER91wPtAmHpcB5L/DgLV3Gnt/yNWKQSWxFw50HSpK8r9bRViF9vIQJQscl3mpadw==", -1501346688)
      );
      this.named(S.d("m6mM67AdESyG4OQMYW0=", -1134352052), S.d("X8ZsMaSshmaddXYXHDT5dP9B", -1508738853), false, var19, S.d("LxsstLajOWbalk7YnZc=", 1743527161));
      this.named(
         S.d("wYrDU9BZDsn41reeOuvCPg==", 1439224823),
         S.d("kYgkIPP946H+QskWFbAzz2HvuHHgoTgz+qdVzxPsHYs=", -1219168305),
         false,
         var19,
         S.d("l0jsqDm7+RRdCqHcpZRIgg==", -316072955)
      );
      this.named(
         S.d("zA5qcZgmBG1kA+/Keagq8Q6ESjdXyw==", 1359171216),
         S.d("VEq1OnZKK4uI9WjcLs78VlHP5s+O+cv0+rU=", -2124479066),
         false,
         var19,
         S.d("HuvOGPyq4O6KsUejcXhlgzxh+g+/bw==", 121790266)
      );
      this.rules
         .add(
            new Recovered_24.Rule(
               S.d("4nq3ITq2SEViJtX+XkVJBtHksqkISZssVcaZJXomQXgqPg==", 97377809),
               S.d("epQqSctz8sbzcEjucIJDABxdJow6FoKUo4RbsbRunN6M3dggdY0=", -1136937158),
               true,
               var11,
               null,
               S.d("p9nwnu6tTKA=", 271963942),
               true
            )
         );
      this.rules
         .add(
            new Recovered_24.Rule(
               S.d("u+IuxBWnS3y6grA4Sc0qIGfI8ZnfgQo2", 717050685),
               S.d("Gz4/2c2qhAPoLxEdKoUMc8J8FhMiNmheCZL/9w==", -430626459),
               true,
               var11,
               null,
               S.d("HR/eRXvB8lttDg==", -1931034013),
               true
            )
         );
      this.rules
         .add(
            new Recovered_24.Rule(
               S.d("lX/kHKQOR3qCQ3PMV33ekSK6LZKimkkllDj7Y2BywXWDV43hvEU=", 1259234780),
               S.d("99WtwORlluvAgwLtbuud8PfotwIiSlaAxGSXKNutgoX7ndsGTfbxC4mh", -1768382498),
               true,
               var11,
               null,
               S.d("nt6E+YUtXRGX9DTQYGyjR/g1g0CE1sEB", -1049656703),
               true
            )
         );
      this.item(S.d("3cp4gyEGselYGd32I/5BNoDRDeE=", 1859764556), S.d("yEB/Mqjx9SJOyuAE14tFBzNk2eQlozyp", -1416792673), false, var2, Items.field_151040_l);
      this.item(
         S.d("tpgUBhdZ5sj+LYVtJ1IV8ryESndHUjmjrEM=", -588081851), S.d("XsDWYgFixSa4gnWD9ikgjg4CtKjmSiWZ4QnPIiEc", 2072324413), true, var3, Items.field_151048_u
      );
      this.item(S.d("DORn7wN6WQeDtd/Ws7KdbA==", -1006326534), S.d("sUQotU93kBFewPNWtCcwOcB6QvQ=", -593674850), false, var4, Items.field_151059_bz);
      this.item(
         S.d("NaOhuiomX+hDtt0viGwZFzpdt+RTbnJpQumDBP/I", 1327373524),
         S.d("PimQgcZ/+cz9Cvd7gezZzic/kzHu6WUq1m0Ve5o20wIGWQ==", -900461995),
         false,
         var5,
         Items.field_151055_y
      );
      this.item(S.d("S+A2pBye", 526291825), S.d("vzdZULzmiBF65A==", 1059364737), false, var6, Items.field_151031_f);
      this.item(S.d("LnioeeR2", 677350266), S.d("gI89D4ZQY4ThwHJbgAMLdPSr", -910375641), false, var7, Item.func_150898_a(Blocks.field_150335_W));
      this.item(
         S.d("LsP69Y4pe9SImlQScHsLLnJnAsKS5tWP", 470754338), S.d("I2vro/iTnpYbSIwWS2u6cj/xV++aNq3YghBDJA==", -304599859), false, var12, Items.field_151153_ao
      );
      this.item(
         S.d("FaFIlOxolqBzFgK61huY/vvd8JYuVA54", -1460419255), S.d("i8eFztCmvcPAm//HActO+KIcWNS8hT5qbHG/zg==", 204720570), false, var13, Items.field_151131_as
      );
      this.item(
         S.d("Qv96gm7NZJm7YpISzDiLo4CoH+u1+dKW", 574623649), S.d("Zxm+WmNDB9Umeyr4FbEh05pH26JRGZChiE2t2g==", -129261940), false, var14, Items.field_151005_D
      );
      this.item(
         S.d("/yf0TPIzCWyeuRHdrjg5Qc7hFtqSk7lz67rlPb1c", 1898808901),
         S.d("4/kkgkFW+sXsnX/bKeaeObuMCB5UaaXX3pD86FGJdPbuEw==", -1323838718),
         false,
         var15,
         Items.field_151046_w
      );
      this.item(S.d("JVENG+iw5RY4tkPm", 1249390234), S.d("ivuLvVEUjV568c+9MKq15w==", -1766808788), false, var17, Items.field_151126_ay);
      this.item(S.d("P5o8qb7hlK8=", 2094916734), S.d("LArnMPFfCfH8E9WA", -1753267871), false, var11, Items.field_151117_aB);
      this.item(S.d("mFhcLlipPmO2YPpuW/G5WMXK7UMt8g==", 1745724421), S.d("VGHTPTMtb+jmjwUJn0hpM4gztEspMR+KryQ=", -954587481), true, var9, Items.field_151079_bi);
      this.item(S.d("2OabX/E50q9Wh3v16cxxVoI5akU=", 1157259104), S.d("QSn+WPhMWUkxen/SEEAbA4Mf2yQviOaw", -584967823), true, var10, Items.field_151110_aK);
      this.item(
         S.d("cbTDvg2U3xMxCTX5xhaGJg==", 576417432), S.d("BJsMh1wRB1d0+3PTvk25qnheSns=", -655787804), true, var8, Item.func_150898_a(Blocks.field_150343_Z)
      );
   }

   private void named(String var1, String var2, boolean var3, Property var4, String var5) {
      this.rules.add(new Recovered_24.Rule(var1, var2, var3, var4, null, var5, false));
   }

   private void item(String var1, String var2, boolean var3, Property var4, Item var5) {
      this.rules.add(new Recovered_24.Rule(var1, var2, var3, var4, var5, null, false));
   }

   @Override
   protected void onEnable() {
      this.forget();
   }

   @SubscribeEvent
   public void onWorldLoad(WorldEvent.Load var1) {
      this.forget();
   }

   private void forget() {
      this.lastHeld.clear();
      this.toldAt.clear();
      this.armour.clear();
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.END && this.on() && var2.field_71441_e != null && var2.field_71439_g != null) {
         if (!BedWarsGame.running()) {
            this.forget();
         } else {
            for (EntityPlayer var4 : var2.field_71441_e.field_73010_i) {
               if (var4 != var2.field_71439_g && !var4.field_70128_L && !Bots.isBot(var2, var4) && !Teams.isTeammate(var2, var4)) {
                  String var5 = var4.func_70005_c_();
                  ItemStack var6 = var4.func_70694_bm();
                  Recovered_24.Rule var7 = var6 == null ? null : this.ruleFor(var6);
                  String var8 = this.lastHeld.put(var5, var7 == null ? null : var7.name);
                  if (var7 != null && !var7.name.equals(var8) && var7.toggle.getBoolean()) {
                     Long var9 = this.toldAt.get(var5 + '\u0000' + var7.name);
                     long var10 = System.currentTimeMillis();
                     if (var9 == null || var10 - var9 >= 10000L) {
                        this.toldAt.put(var5 + '\u0000' + var7.name, var10);
                        this.tell(var2, var4, itemText(var7, var6), var7.important);
                     }
                  }

                  int var12 = armourTier(var4.func_82169_q(1));
                  Integer var13 = this.armour.get(var5);
                  if (var13 == null || var12 > var13) {
                     this.armour.put(var5, var12);
                     if (var12 > (var13 == null ? 0 : var13) && this.armourOn(var12)) {
                        this.tell(
                           var2,
                           var4,
                           var12 == 3
                              ? S.d("/g/G54kK7zVLn7UJYwAVUsCYb6CqrJDuwKl3CsaB", 1237585992)
                              : (
                                 var12 == 2
                                    ? S.d("p/MreRUn7c6k896+h1SLRFeK/1g/HjN5", 119450368)
                                    : S.d("rdil7npdqIe/lXFJX1JniFtJ3cYuX4op7CoEIDoN6nrpBA==", 1849302397)
                              ),
                           var12 == 3
                        );
                     }
                  }
               }
            }
         }
      }
   }

   private Recovered_24.Rule ruleFor(ItemStack var1) {
      String var2 = EnumChatFormatting.func_110646_a(var1.func_82833_r()).toLowerCase(Locale.ROOT);
      boolean var3 = var1.func_77973_b() instanceof ItemPotion;

      for (Recovered_24.Rule var5 : this.rules) {
         if (var5.nameHas != null && (var3 || !var5.potion) && var2.contains(var5.nameHas)) {
            return var5;
         }
      }

      for (Recovered_24.Rule var7 : this.rules) {
         if (var7.item != null && var7.item == var1.func_77973_b()) {
            return var7;
         }
      }

      return null;
   }

   private static String itemText(Recovered_24.Rule var0, ItemStack var1) {
      if (var1.func_77973_b() == Items.field_151031_f && var1.func_77948_v()) {
         int var2 = var1.func_77986_q() == null ? 0 : var1.func_77986_q().func_74745_c();
         if (var2 == 1) {
            return S.d("mhNgJmzBkNHfpfXLuEvjYoJoMWMIiA==", 1165817436);
         }

         if (var2 >= 2) {
            return S.d("uKFMnUX+ch8K0hy0XHl1CEanKk1KdQ==", -271003557);
         }
      }

      return var0.shown;
   }

   private static int armourTier(ItemStack var0) {
      if (var0 != null && var0.func_77973_b() instanceof ItemArmor) {
         ArmorMaterial var1 = ((ItemArmor)var0.func_77973_b()).func_82812_d();
         return var1 == ArmorMaterial.DIAMOND ? 3 : (var1 == ArmorMaterial.IRON ? 2 : (var1 == ArmorMaterial.CHAIN ? 1 : 0));
      } else {
         return 0;
      }
   }

   private boolean armourOn(int var1) {
      return var1 == 3 ? this.diamond.getBoolean() : (var1 == 2 ? this.iron.getBoolean() : var1 == 1 && this.chainmail.getBoolean());
   }

   private void tell(Minecraft var1, EntityPlayer var2, String var3, boolean var4) {
      int var5 = Math.round(var2.func_70032_d(var1.field_71439_g));
      String var6 = HudStyle.displayName(var2);
      var1.field_71439_g
         .func_145747_a(
            new ChatComponentText(
               S.d("IKLoGVnZJJ7P+Wcnv+UV6A==", 1102259291)
                  + var6
                  + S.d("EAHdZIU/1aQd+SEuFEc=", 620928069)
                  + var3
                  + S.d("c60wd6J6Ku9uZHqJ", 479074048)
                  + var5
                  + S.d("Ip9aPvHTZEY=", -1747949677)
            )
         );
      if (this.popup.getBoolean() && Snowy.instance.getModuleHud() != null) {
         Snowy.instance
            .getModuleHud()
            .pushCard(EnumChatFormatting.func_110646_a(var6), var3 + S.d("WifxYf4I4rA=", 1692833231) + var5 + S.d("/ea56w==", -1889711589), false);
      }

      String var7 = this.ping.getString();
      if (S.d("uzKF4fp0", -1457060006).equals(var7) || S.d("7yrGw+IkVMAoTJg9QpyBD2d/", -409659110).equals(var7) && var4) {
         var1.func_147118_V().func_147682_a(PositionedSoundRecord.func_147674_a(new ResourceLocation(S.d("O3IfOyFEUCw1cgHEF6Qdn74LucA=", -222287508)), 1.0F));
      }
   }

   private static final class Rule {
      final String name;
      final String shown;
      final boolean important;
      final Property toggle;
      final Item item;
      final String nameHas;
      final boolean potion;

      Rule(String var1, String var2, boolean var3, Property var4, Item var5, String var6, boolean var7) {
         this.name = var1;
         this.shown = var2;
         this.important = var3;
         this.toggle = var4;
         this.item = var5;
         this.nameHas = var6;
         this.potion = var7;
      }
   }
}
