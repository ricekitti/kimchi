package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.module.Mod;
import com.snowy.util.Bots;
import com.snowy.util.CombatTrace;
import com.snowy.util.Conditions;
import com.snowy.util.GameAccess;
import com.snowy.util.Knockback;
import com.snowy.util.ServerSprint;
import com.snowy.util.Teams;
import com.snowy.util.Weapons;
import java.util.ArrayList;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import net.minecraft.world.World;

public final class Recovered_1m extends Mod {
   public static final String PAUSE = S.d("jwvOnPcEgH7PMQ==", 878471132);
   public static final String ADAPTIVE = S.d("Uklcq2AjSENQxr65NZ/0tw==", -961707048);
   public static final String MID_TRADE = S.d("yfwX9osRoQr2k30FbFLj+vzn", -745053597);
   public static final String CRITICALS = S.d("D5rasydque4P9zSjmx7RtjRP", -431310259);
   private static final double TARGET_RANGE = 6.0;
   private static final int LONG_AGO = 1001;
   private static final int SWING_HALF = 3;
   private final Property mode;
   private final Property pauseDuration;
   private final Property waitForDamage;
   private final Property tradesDelay;
   private final Property useServerTime;
   private final Property fakeSwing;
   private final Property critsAllowReduce;
   private final Property requireDamage;
   private final Property cancelRate;
   private final Property cancelRateAir;
   private final Property requireSprint;
   private final Property requireWeapon;
   private final Property critsThrough;
   private final Property damaged;
   private final Property shadowTrace;
   private final Property maxSelectDelay;
   private final Property maxHoldDuration;
   private final Property tradeWindow;
   private final Recovered_12 rhythm = new Recovered_12();
   private final Recovered_1h midTrade = new Recovered_1h();
   private Recovered_12.Decision lastRhythm;
   private Recovered_1h.Decision lastMid;
   private boolean sprintBefore;
   private int lastDecisionTick = -1;
   private int clientTick;
   private World rhythmWorld;
   private boolean knockedBack;
   private int knockbackTicksLeft;
   private static final int KNOCKBACK_TICKS = 5;
   private int seenPushes = Knockback.hitPushes();
   private final Random random = new Random();
   private boolean decided;
   private boolean cancelThisTick;
   private int unhurtTicks;
   private int sinceHit = 1001;
   private int targetId = Integer.MIN_VALUE;
   private int openingClicks;
   private boolean newHurt;
   private boolean attacked;
   private boolean traceFailed;
   private final int[] clickTicks = new int[21];
   private int clickCount;
   private boolean clickedThisTick;

   public Recovered_1m(Configuration var1) {
      super(
         var1,
         S.d("ZrVeaiODgS11yBbFqYKK9jLLGQg=", 234380620),
         S.d("cSkHu9XRpH+Es9XO", -116011181),
         S.d(
            "YweuIhOm2bOEAQYYXPYaPWObYxtay9zSTLNni2OQQtUif2VFl6rPtdQLDKd+fpoQAkLOmMmvWfi0ylO+fi8dD3c9QGK50Fo+z9V+SuV1OZG6EyH3fKyq8wrIDD2I0IboZAwPDzWmYqDGq+QN3/4=",
            -1081603938
         )
      );

      for (String var5 : new String[]{
         S.d("1zlRU/gWlEZbFw==", -1139845662),
         S.d("9ldAnUSfpICQyWMd/a4Kvn9E6ywc4Zt1J06hvZjaOFr4jj2i", 1451918666),
         S.d("X3WXw6YpDzhwWT1Mq5uAuaSiNINA1GTZ", 1986661461),
         S.d("BWZqNI0ZDh5qZPuOpHZAqCHEeV3RZw86", 783171865)
      }) {
         var1.getCategory(this.cat).remove(var5);
      }

      double var8 = tickValue(var1, this.cat, S.d("Y/16lMYYxbyDa/k4Qe4/GEar9SnfFGgMteX2Ww==", 593393531), 10.0);
      double var9 = tickValue(var1, this.cat, S.d("ijEVlsnpwPJEz1OqSzcBilzxTlFNsDkn", 577962131), 5.0);
      Property var6 = var1.getCategory(this.cat).get(S.d("AooFdiJ9IqM=", 1639137145));
      if (var6 != null && S.d("PhiXk8CmkQ5SAeXm", 1214913831).equals(var6.getString())) {
         var6.set(S.d("Wm218BvmO3tadw==", 1192267080));
      }

      this.mode = this.mode(
         S.d("ow+fygXtAhQ=", -1457937274),
         S.d("SLlaOs3j07A=", -2033967965),
         S.d("mfFRfs5Gjl5rAw==", -1881576517),
         new String[]{
            S.d("iyEbHf1uwRirUw==", 682353649),
            S.d("Yd1+GN5n6srpUefRa7wn7Q==", -1843704559),
            S.d("sOBiT/rqx15GWsZuzBM3HETr", 78652148),
            S.d("BQ7bRTeW9LaBeWfRtfaO8DJk", -1313659444)
         },
         S.d(
            "LMhe+JNs/QUi4UIK2hniroXJRyyQqBkG2FrTA0uT+kynsMr5H9sisxFh05O2P3xdkpViRBZsEQw0e4Xb2iY+4wgzsi40WQi6ut83pCT/Wi1qR7ZhNuTO1tPLOOisiwS6DYfDBzXRTvNGyBjRiDPcBwb5LwY1fZZvZaZPUrNXW5XED7Oq7sW7zrxL/AP1c+aHE6dhq0kRM5ML4V/pY5om80IdJO00HM11Zj8KGo4fbKp70FK64ZyENkDeJukCs1110wMVaprxAj+8IwjJuCMs3N37R/BovoAve/adw06BgyxL+9yuMPgfS/9cHf0wSOCwWNkQNL1o+vxtNTvclJ5rWuUh/+gtuR6ECT/OV9nq11y/444kqI1ztcmj8LPQKMqoLQ40f0bldjvsf6sILfXgXqBsVrbPYqyxLEbQqj+SpB+LC+KSnPEgZpO/ArgHJdwSDiurlk+V3typjw3GUS63tp03Ltd2WFNXwbOugBEAOVt7OQNgjp8/F4uQFAEqDfdTAgq9S7EGjcvHmoyWYpGgy5X1RyeUODoAR9TVYkCBG/m+2o8LBbU9XHBuWu/lbC2S2sZ0pAcNFJiTpo5qIYl9xHKujsx/H6Be5mMcUTLbp4Eaw067OJ3ooC//em1gwJdf/WaYE5Tn7h7H3EktY7TeKkJ40bkDxALrrRApzSq0RL7sFL2bGQmRkQDD/FZyr/FWjkngyGqP3uOEtVHGdKe21jyC1My091CHT0I7zODf7QjLyM/8N/hYs4QniyrvzKRerTBu+8FmURm4LRahbSmhuMe+0CMBRG8k5521y/MmojH86blWUbKcRpC8Ru4bhyiKmQCNPIli3K49JkqLCXhgSBnVKGJTCV9jmixoLQa+vJpwbsMa0U3s1F9p56QX9lZrPOUFB1NAju+OybZ6fGhKed3MGaCSzskPSlofiGDWXG7/SjVlT3+dyyeS/wXlYNpx/y3XrvryoDv+dZZ54C0irWfNpunjkWoSJotYtQMWLrOsGjhRcKjLdg==",
            -2064496057
         )
      );
      this.pauseDuration = this.num(
         S.d("0yYC+QPo5gs=", -1209839310),
         S.d("PVFtf6Ap7VC3yOm669VNJ0qGFc4HtHeanzfsrA==", -377433869),
         400,
         0,
         500,
         S.d("W+fpsM+A", -716873601),
         S.d("ygIwMLbqrIg9VuZQvtpGvRKe8KhDpy/CZwaewTJax8CpzCz2D8Gfeep4yiqEPzYobMiNQ9h5eIrqfi3+HqszaYt+Q3pJ07OV3m58F1p/oxxez29DdHUfgi/vLaqijlal60o=", -390233447)
      );
      this.waitForDamage = this.dec(
         S.d("C9Wlz9dorI4=", 1758018490),
         S.d("ygaMEgFvSumezpgkVr8EBj1esfjW0edieibQ5NBa", -326277111),
         0.0,
         0.0,
         5.0,
         S.d("z6l+WmD0z/AVce11WMM=", -1805795964),
         S.d(
            "HLKka25QBX8E5IC3NAO/lS7QGmrQ/jRK168aSjCwOr55Migiy/EG7CRsk1/+W37twYcEIt/295tE/9UnYIY2EqNspvSdXwYWhbtuff0jGW1cvkYKp9S0pOaLLUqE+P6jF2eMGw==",
            1746990405
         )
      );
      this.tradesDelay = this.num(
         S.d("3vXox0nV+xw=", -1622487981),
         S.d("u56pfCRuzrnReutegmQHDs67RZeQQjwA", -473500878),
         50,
         0,
         250,
         S.d("i4fHB2S2", -2137129537),
         S.d(
            "yF7VCefl/chF978LrRXnJVL3g9rVLnpIMubJGR3qbg6sVxRRs/V8ODOVWlB7PEJ9x06e4SakT1tfATmXXupj6gPFUqprC4EP5M+VOQzcZmXL25V/tUT13StLqfqozZja7Op9LvKls64=",
            -967083887
         )
      );
      if (var8 >= 0.0) {
         this.pauseDuration.set((int)Math.round(var8 * 50.0));
      }

      if (var9 >= 0.0) {
         this.tradesDelay.set((int)Math.round(var9 * 50.0));
      }

      this.useServerTime = this.bool(
         S.d("/PtbRrXOesE=", 1291224261),
         S.d("MLlmRPLLadysYiOZMvP7I7vljT9tq6o7CJztgqoO", -1758362383),
         false,
         S.d("y0SEDeJCRiQcmgEEIf9pgrbcQrHXWCGZwNxJWHcPdycPnrkUOiMri8nanXoNcISwj3+4Wv6zq1tKsa9cyWbROALPBg+yxzJEcg0EIrMDrCeeheWoC+HwOzo1", -793470421)
      );
      this.fakeSwing = this.bool(
         S.d("gSc6iDOWyvo=", -1166196293),
         S.d("zCU38bVFgFuL3mq4EaMVCLyHelY=", 1109083764),
         true,
         S.d("0264oPa2SFn3k9a87n1b4fvvZjppdWNXZ2ceaZ12twV4jtiLcbPXzRqUwF6UjoQj7B9egaDXWvuDLbx0kzh+zYpv", -606150524)
      );
      this.critsAllowReduce = this.bool(
         S.d("J70LTTB3nvA=", 621512443),
         S.d("niyI/qD2Y7RQnQ5QjrAzvw6YbGQt8wlyGprOjV4/pXshEMdk2R5JkenleT8=", -833399986),
         false,
         S.d("GOLRu6uZZKOQVDvx4O2d12txZJpe5cQiav2idgX5jNul0yUlsjj18Q5HFb7kwQ==", 714458156)
      );
      this.requireDamage = this.bool(
         S.d("USxY/FraqS8=", -1538391463),
         S.d("VSUIP5gDfCQqQOrJVU+mpiM3YQHIst8avF3tng==", -1208122111),
         false,
         S.d("HTYLprBb+Ve7V/4VyD6G5TULm+LFciVkq4HO6eqqiAPxytboi7ZonSylILl0FnL4EnUf6khbsceC9S6RoW6n7x3Oh3OoKrzYm7LsAloZeOIKDQ==", -1939145546)
      );
      this.cancelRate = this.num(
         S.d("5+2uMBFBCxixSanMydWY23dRQAyGVQ==", 1046268961),
         S.d("3y2wLFyHD6Of8Pzo/mLspQ8KGAdjBg==", -363447360),
         100,
         0,
         100,
         S.d("qq0=", -742087341),
         S.d("3kBjieJvs8JDUB8IRaEjCpStlTDbStEZyBu4uZYZc0G1usCMULrWnuqjrDWzJ5ZZzlbH1YapSiREzE6aO3A=", -1810546922)
      );
      this.cancelRateAir = this.num(
         S.d("/ghknb1u0Q03QBvvjLZdqvMdvZzehQ==", -1627804112),
         S.d("AfJ48Ac9vh82If1Elne6dfsxSNhktzdPP8yBJ/2Y", -436480543),
         0,
         0,
         100,
         S.d("mjs=", 106619691),
         S.d("qX9ljpIMv2At8NgyEtaoDXch2XBbOagP28GaAU7gkTXWTBR9BfUAd9rkQ9hWrOK+h0vi6c50yXD8qHt1XliV7clsC0il4HWO", 276507481)
      );
      this.requireSprint = this.bool(
         S.d("Y33x+oJpoh69yyuil+apJKgv0p8=", 1781154411),
         S.d("S0dFBFa3TrC/iLAfrwrHeqe+SdzbKVxjiGWTAw==", 133656559),
         false,
         S.d("aAOm5lBEgT7m4/0aewamo1y3h3HkGv/P0t/ab3iTotKkiDkd5JsUwD09/Ak=", 1538258959)
      );
      this.requireWeapon = this.bool(
         S.d("+UseSvPq87qpnTGYbUESWZIhpxY=", -1487827577),
         S.d("IsioAhmjeWwo+K2MN0OUlSIeXiYuZTYJWSs21w==", -1849797676),
         false,
         S.d("yCTknDDAoWgflLPYKAn3lO1+c+lpo8iDIbboyHhKVdBJT4V08w9XASiim2vOFaFRnAdIAc3qFePe3Llhr5nfLqjPZh0oBGlxlhHh6Q==", 899189917)
      );
      this.damaged = this.bool(
         S.d("Fm/ZOnap+jQ70yoyNnDQLd3IrVs=", 1730530865),
         S.d("J0Z9HOXkp00Q3TlnVf8=", 2110486873),
         false,
         S.d("IHnoeI3NvWhlWeRK3rqs3sk/c5Iq4+vBKNCfuNIq7wo4lS3CmRo3LjXFypbY/Bp4k3FN2A==", -778407065)
      );
      var1.getCategory(this.cat).remove(S.d("oTnZU9zIHNbbVl3YIecFSSc0", 289342161));
      var1.getCategory(this.cat).remove(S.d("MPC6H53IvUfacNF5NproB31E4wc=", 947336472));
      var1.getCategory(this.cat).remove(S.d("oM2Q+RVHNODmgQ==", -2075096050));
      this.critsThrough = this.bool(
         S.d("LyeEL3gLRR0=", 853964637),
         S.d("qL1akcmI4BxwgAL0p/2fSmqb+tY+FWp2Avs=", -433175145),
         true,
         S.d(
            "ryFtr1OMpf8x0vpDj1LligcmT/dcpUVWE5zCVchOeNGoExYF8K0KJQpw0OCEb7Fni7gT+zTVx7lZnAz3nqUigRQlW9IRMpkDuJfitacGGbb3gQRsmyOwnb0d01hfLFXlPY486N4fXSAbZE/gsEB2rSoAx+8jIRPVEHIOwq8/+0GQP3nzqs31j4xCnHcOiFSi9T9Ku23Wl/jU4UlHGJ8EHekCfvwEG2swsotPo5mbFPtRNfdwzY7XQv1so94=",
            -2076001154
         )
      );
      this.maxSelectDelay = this.num(
         S.d("GBXz5QJKtsQ=", -59443329),
         S.d("tCa0UIRg/WO3IsNP3X4Vo+OcGNgsWcv2Mf8xSxbw4j8=", 2131634863),
         100,
         0,
         100,
         S.d("CR0qNr0K", -2093435048),
         S.d(
            "jqvHXVyeMbUSdn8TCHNS5tZqB8vwSpGbxTHQ2QhtbpzFdLOaLTfnC0zGD9oLkCPcBtWHPd48MU0vobnH5wCVo648ZnjXvHo61cakpwmHY3XbFHsLSXvkeAFNVnIdW85xGDfiafflloznhK43HlfyMJzS9Ov1ThTB7fkfjNFM5t0OSAq04c0kEjNdRDXLc3vZ9FNCVmHJmIpeJJ8CyxgI1hPj/71myJet7jwuT7AuG9XMYE0/8PsP4rgHAwPqjcibMgiI2yP05hwIg0MPVuPEyHDwHX1MSJmmpMxtj4A9oXzzovqoJfq6+6PV",
            2007882108
         )
      );
      this.tradeWindow = this.num(
         S.d("ZV+QkjhEews=", -1644254607),
         S.d("LsdKWeU82Onk7Ke7bQOwrjZ/X0d9N6CY", -1432424232),
         2000,
         500,
         5000,
         S.d("j0eJxYD8", -856654774),
         S.d(
            "tzZE7DRjX+N89BH/HCZU48UsiRe9D7zknnj4+wnqVtgOvm9deL92WD9eEVEDVfKF59iWUtQj12eiftLNxWnaMyYWMsMIF6vSVv9xjOXJLh/+rm4Wehx3NZ239Pc0XKvrcYH4hhhMwACfHQ1lMnt7NNa0CVaSMjpOgc9G/Mu6xDY=",
            1865595364
         )
      );
      this.shownWhen(this.maxSelectDelay, this.whenMode(this.mode, S.d("fDNteNdPKiX/sWdWTs3E9Tmr", -257676758)));
      this.shownWhen(this.tradeWindow, this.whenMode(this.mode, S.d("cZLO9o1Gt2AjGTpwGFi4L0af", 1869963743)));
      this.shadowTrace = this.bool(
         S.d("qIXfQCpCQEC5Pg==", -1460764630),
         S.d("UHEnLM+rN+u7XK7YpnKH57gp9JeQDNQY", 1290627565),
         false,
         S.d(
            "BWXQGpkiaRjzW8BgdJm/ueulCv+1kG3iF0mpv+FPWb5RkPHCd8HAKAEos6Z7P7aFUTOUNgiUEwSPNj+9sNeR1pIIhNY8T+U6rx5B17WhY5yi/0SMhq2Fo/LAC8Z+hoOAqLoITrlTFv81Y0KBidqzarGJZHURHsKJ31FbKuHsY+UfV2ZAtc2c10heYfIsCmhmWBa+KAobK5dczU1t96r/yfOw/XG2S15GfRdWu8MY9A1MMqe7/EvNifJuZUpoAcnFJ8gv5OChIWezOSUxAAov9dOwtL30YnF73x1Fblvwx9aUxZjwYShB5dsde+rIRn9RIFNTxrZhT/3XHozuaW/tyYPtLK3OXY/lXSen61MtSbwZxMYSsFuAZISbWSiy0xhqxdwgQpiZ",
            1172762950
         )
      );
      this.shownWhen(this.pauseDuration, this.whenMode(this.mode, S.d("Q1F7Hh3OGdN9cw==", 593109652), S.d("NFMinoPoVrh6BPZSITkyYQdL", -1617452247)));
      this.shownWhen(this.waitForDamage, this.whenMode(this.mode, S.d("MTEb2uAzAhu4hQ==", -1998376939)));
      this.shownWhen(this.tradesDelay, this.whenMode(this.mode, S.d("2wZD6WmRXBAx2Q==", 842295242)));
      this.shownWhen(this.useServerTime, this.whenMode(this.mode, S.d("v0AiJuZHxhUo1g==", -195199719), S.d("8DwmGEJU0LmAsWZOME9qu6g5", -338476509)));
      this.shownWhen(this.cancelRate, this.whenMode(this.mode, S.d("0cZozcK9AxW8Cg==", -2012658877), S.d("Dr5IJsBEht6WWBc/XC60nTD8", -1013593991)));
      var1.getCategory(this.cat).remove(S.d("xsZQ3BggF1iyVvQTHYk8340RruE=", 2067103139));
      var1.getCategory(this.cat).remove(S.d("TMnjvlGmYAtShW7nalTFo6rijP7jeVKMwhfMmxumAd7yhQJM", -677016042));
      boolean var7 = var1.getCategory(this.cat).get(S.d("G0m+PmT8tcShDxlD7GgsQXDR2mXM20T28DYGPbKQT6Q8Ng==", -344047829)) == null;
      this.maxHoldDuration = this.num(
         S.d("fo7Gi40woSU=", -538409114),
         S.d("O8Rm4yW9YhYa1SOAvuzYiBwpEOWoxTNiGsflSGSULGi2FQ==", 1843042178),
         500,
         0,
         500,
         S.d("Ju/11UiO", 483616465),
         S.d(
            "raqMDYDri5g20RkI9fBxokOcMPcIIQLkDltXkn1WYKyhPs+h6uRhZk7oP/w0vs/HQ1Eonxu70sL/Gr8TbbA8IK37yGP/L4TnpacdopkKX+F0Q5UWNYJvJcfoQI/8YSrE9o+q6vZ983U0NJujyi8+p0G2Se8pq/BgOIcHxwSMeBc9604/RKXkdEqSDpNsBfm7pXhVmAXzR4k6zay74CvOTwSTEovd95ZhINzddrf/wWyceFYVplgt91n1A1a3GP9hkzEHqRpp",
            -1564738826
         )
      );
      if (var7) {
         this.maxHoldDuration.set(this.pauseDuration.getInt(500));
      }

      this.shownWhen(this.maxHoldDuration, this.whenMode(this.mode, S.d("23pLe2Wj/18r5BG5uMYI7g==", -501346870)));
      this.shownWhen(this.critsThrough, this.whenMode(this.mode, S.d("62DPWSd8CITKrPxB3cgtXw==", -707062178), S.d("+1kNZUKsBllY0jFzuytkt2z0", 1625074923)));
      this.shownWhen(this.critsAllowReduce, this.whenMode(this.mode, S.d("9awBE680qUbPQ2P49nmBdLPY", -1078090207)));
      this.shownWhen(this.requireDamage, this.whenMode(this.mode, S.d("yUoYMgkLY0JvOCDCOywU3YdJ", -2036670697)));
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START) {
         this.decided = false;
         this.unhurtTicks = var2.field_71439_g != null && var2.field_71439_g.field_70737_aN == 0 ? this.unhurtTicks + 1 : 0;
         if (var2.field_71439_g != null && var2.field_71441_e != null) {
            this.clientTick++;
            CombatTrace.setTick(this.clientTick);
            this.sprintBefore = ServerSprint.sprinting(var2.field_71439_g);
            if (this.rhythmWorld != var2.field_71441_e) {
               this.rhythmWorld = var2.field_71441_e;
               this.rhythm.reset();
               this.midTrade.reset();
            }

            if (this.clientTick % 100 == 0) {
               this.rhythm.prune(this.clientTick);
            }

            boolean var3 = this.traceTick(var2);
            this.clickedThisTick = false;
            boolean var4 = this.rhythmMode() || var3;
            if (var4) {
               this.midTrade.tick(this.clientTick, (int)Math.round(this.tradeWindow.getInt(2000) / 50.0));

               for (EntityPlayer var6 : var2.field_71441_e.field_73010_i) {
                  if (var6 != var2.field_71439_g) {
                     if (var6.field_70128_L || var6.func_110143_aJ() <= 0.0F) {
                        this.midTrade.forget(var6.func_145782_y());
                     } else if (var6.field_70738_aO > 0 && var6.field_70737_aN == var6.field_70738_aO) {
                        this.rhythm.flinched(var6.func_145782_y(), this.clientTick);
                        boolean var7 = someoneElseNear(var2, var6);
                        this.midTrade.flinch(var6.func_145782_y(), this.clientTick, var7);
                        int var8 = this.rhythm.sinceCounted(var6.func_145782_y(), this.clientTick);
                        if (var3 && var8 >= 0) {
                           this.trace(
                              S.d("py8oLVbJpfqI0O9QZTc=", -1231167550)
                                 + var6.func_70005_c_()
                                 + S.d("VkWAig==", -688570634)
                                 + var6.func_145782_y()
                                 + S.d("Se228g==", -1519366236)
                                 + var8
                                 + S.d("2MeUnnUVuY0LL7dqfQGLa+y8N5nJ5xKUelkvuAiGJn1rzLTNL5G7dl6iMSC+e4S2rfhEe/67q8JjNQ==", -1749386420)
                                 + (
                                    var7
                                       ? S.d(
                                          "PSWHkIo0kJemdB/d4t6//ivSla086vGOJ/b2qDGSG9fB6ZhpX34HO+rM5Ob/3CzPbO5BKlHNeRJEDORQrvdZ5GmrWCjseJLtQ8OhFRJ74IXlGDKsLqI1SPKzP23p8iIYv1s=",
                                          2085701854
                                       )
                                       : ""
                                 )
                           );
                        }
                     }
                  }
               }
            }

            int var13 = Knockback.hitPushes();
            boolean var14 = var13 != this.seenPushes;
            if (var14) {
               this.seenPushes = var13;
               this.knockedBack = true;
               this.knockbackTicksLeft = 4;
               if (var3) {
                  this.trace(
                     S.d("2KWBkPy/aTZCWLb8CgzhwQnGf7yit76xIzHZyA==", 410260981)
                        + CombatTrace.f2(Knockback.lastPushSideways())
                        + S.d("O7AFEP0yDQ0=", -712885417)
                        + CombatTrace.f2(Knockback.lastPushUp())
                        + S.d("682KBA6RyJFMsehZZPrPTw==", 1174311563)
                        + bit(var2.field_71439_g.func_70051_ag())
                  );
               }
            } else if (!var2.field_71439_g.field_70122_E && this.knockbackTicksLeft > 0) {
               this.knockbackTicksLeft--;
            } else {
               this.knockedBack = false;
               this.knockbackTicksLeft = 0;
            }

            boolean var15 = var2.field_71439_g.field_70738_aO > 0 && var2.field_71439_g.field_70737_aN == var2.field_71439_g.field_70738_aO;
            if (var3 && var15) {
               this.trace(
                  S.d("lcv5pK//Ghj+ca6WUY0kfADa41Ay/l0w", -724892536)
                     + CombatTrace.f2(var2.field_71439_g.func_110143_aJ())
                     + S.d("jlZ8V9SPn37Wig==", -1884080886)
                     + bit(Knockback.hurtByEnvironment(var2.field_71439_g))
               );
            }

            if (var4 && (var14 || var15 && hitByPlayer(var2.field_71439_g))) {
               this.noteIncoming(var2, var14, var3);
            }

            if (var3) {
               String var16 = this.midTrade.takeTransitions();
               if (var16 != null) {
                  for (String var12 : var16.split(S.d("yW4=", -1257789039))) {
                     this.trace(var12);
                  }
               }
            }

            EntityPlayer var17 = target(var2);
            if (this.useServerTime.getBoolean()) {
               if (var17 != null && var17.field_70737_aN == 10) {
                  this.sinceHit = 0;
                  this.newHurt = true;
               } else {
                  this.sinceHit++;
               }
            } else {
               int var18 = var17 == null ? Integer.MIN_VALUE : var17.func_145782_y();
               if (var18 == this.targetId) {
                  this.sinceHit++;
               } else {
                  this.targetId = var18;
                  this.sinceHit = 1001;
               }

               if (this.sinceHit >= 10 && this.attacked) {
                  this.sinceHit = 0;
               }
            }

            this.attacked = false;
         } else {
            this.attacked = false;
         }
      }
   }

   @Override
   protected boolean onSend(Packet<?> var1) {
      if (var1 instanceof C02PacketUseEntity && ((C02PacketUseEntity)var1).func_149565_c() == Action.ATTACK) {
         this.attacked = true;
         if (this.rhythmMode() || CombatTrace.on()) {
            this.noteAttack((C02PacketUseEntity)var1);
         }
      } else if (var1 instanceof C0BPacketEntityAction && CombatTrace.on()) {
         net.minecraft.network.play.client.C0BPacketEntityAction.Action var2 = ((C0BPacketEntityAction)var1).func_180764_b();
         if (var2 == net.minecraft.network.play.client.C0BPacketEntityAction.Action.START_SPRINTING
            || var2 == net.minecraft.network.play.client.C0BPacketEntityAction.Action.STOP_SPRINTING) {
            this.trace(S.d("DkTzIk4vmM4=", 818241000) + var2.name());
            EntityPlayerSP var3 = Minecraft.func_71410_x().field_71439_g;
            this.sprintBefore = var3 != null && ServerSprint.sprinting(var3);
         }
      }

      return false;
   }

   private void noteAttack(C02PacketUseEntity var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var2.field_71441_e != null && var2.field_71439_g != null) {
         Entity var3 = var1.func_149564_a(var2.field_71441_e);
         if (var3 != null) {
            double var4 = hitboxDistance(var2.field_71439_g, var3);
            boolean var6 = this.rhythm.attacked(var3.func_145782_y(), this.clientTick, critical(var2.field_71439_g));
            this.midTrade.attackSent(var3.func_145782_y(), this.clientTick, var6);
            if (CombatTrace.on()) {
               String var7 = var6 ? this.midTrade.takeSprintShadow(var3.func_145782_y(), this.clientTick) : null;
               this.trace(
                  S.d("IOdtBK8ts30=", -194351740)
                     + var3.func_70005_c_()
                     + S.d("+HYoakwk", -1982701453)
                     + CombatTrace.f2(var4)
                     + S.d("YPHTC6h/wFdxOJ7ikHQaUg==", 1303508242)
                     + bit(var2.field_71439_g.func_70051_ag())
                     + S.d("sN4vofZc8KFnVQ==", 1976316291)
                     + bit(this.sprintBefore)
                     + S.d("hTDkuJfBQZwUlVzp", -2107723516)
                     + bit(critical(var2.field_71439_g))
                     + (var6 ? S.d("lbJLC1qKYvMq3301suG6pBdKOYu6cklCN7OgoLWRSropM74/pw/F7MUxvsE8O6aZoGmZdxqXUfjnmQ==", -2072391753) : "")
                     + (
                        var7 == null
                           ? ""
                           : S.d("wPnWHECT", -1245697246)
                              + var7
                              + S.d("Umf+U7Fba/x8C/RyPmNarrLGk8dgBA==", -1803510824)
                              + (this.sprintBefore ? S.d("XeuMdgt9", -37315215) : S.d("kZr+NOFrwIeEjjGc", 1691963163))
                              + S.d("2gKiftFvEW4BV3WYdAxWTB7QTMhh/yLs4pQA4yrJEKYv5w==", 564036089)
                     )
               );
            }

            this.sprintBefore = ServerSprint.sprinting(var2.field_71439_g);
         }
      }
   }

   @Override
   protected boolean onAttackClick(Minecraft var1) {
      if (!this.decided) {
         boolean var2 = this.decideClick(var1);
         if (CombatTrace.on()) {
            this.traceClick(var1, var2);
         }

         return var2;
      } else {
         return this.cancelThisTick && this.hold(var1);
      }
   }

   private boolean decideClick(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      if (this.requireSprint.getBoolean() && !var2.func_70051_ag()) {
         return this.allow();
      }

      if (this.requireWeapon.getBoolean() && !holdingWeapon(var2)) {
         return this.allow();
      }

      if (this.damaged.getBoolean() && !hitByPlayer(var2)) {
         return this.allow();
      }

      MovingObjectPosition var3 = var1.field_71476_x;
      boolean var4 = true;
      if (var3 != null) {
         if (var3.field_72313_a == MovingObjectType.BLOCK) {
            return this.allow();
         }

         if (var3.field_72313_a == MovingObjectType.MISS && this.chance(this.cancelRateAir.getInt(0))) {
            return this.alwaysHold(var1);
         }

         if (var3.field_72313_a == MovingObjectType.ENTITY) {
            var4 = var3.field_72308_g == null;
         }
      }

      if (this.rhythmMode()) {
         return this.adaptive(var1, var3, S.d("aS1iKItNs3UGz3j8IKbM1uES", 259237461).equals(this.mode.getString()));
      }

      int var5 = this.roundedCount(this.pauseDuration.getInt(400) / 50.0);
      boolean var6 = var2.field_70122_E;
      boolean var7 = (!var6 || var2.field_70181_x > 0.0) && target(var1) != null;
      if (S.d("2ICBMUOi1Od9xQ==", -398976661).equals(this.mode.getString())) {
         if (var7) {
            return this.allow();
         }

         if (this.sinceHit < 15) {
            this.openingClicks = 0;
         } else if (!var4) {
            this.openingClicks++;
            if (this.openingClicks <= this.roundedCount(this.waitForDamage.getDouble(0.0))) {
               return this.alwaysHold(var1);
            }
         }

         if (this.unhurtTicks <= 9) {
            var5 += this.roundedCount(this.tradesDelay.getInt(50) / 50.0);
         }

         if (this.newHurt) {
            this.newHurt = false;
            return this.allow();
         }
      } else {
         boolean var8 = this.sinceHit < 2 || this.sinceHit > 8 || this.useServerTime.getBoolean();
         boolean var9 = false;
         if (!var6) {
            var9 = var2.field_70143_R > 0.0F;
            if (var9 && var8) {
               return this.allow();
            }
         }

         if (var7 && (!var8 || this.critsAllowReduce.getBoolean())) {
            return this.allow();
         }

         BlockPos var10 = new BlockPos(
            MathHelper.func_76128_c(var2.field_70165_t), MathHelper.func_76128_c(var2.field_70163_u), MathHelper.func_76128_c(var2.field_70161_v)
         );
         if (Block.func_149682_b(var1.field_71441_e.func_180495_p(var10).func_177230_c()) != 0) {
            return this.allow();
         }

         if (!var6 && !var9 && (!this.requireDamage.getBoolean() || var2.field_70737_aN != 0 && !Knockback.hurtByEnvironment(var2))) {
            return this.alwaysHold(var1);
         }
      }

      if (var5 <= this.sinceHit + 1) {
         return this.allow();
      }

      this.cancelThisTick = this.chance(this.cancelRate.getInt(100));
      this.decided = true;
      return this.cancelThisTick && this.hold(var1);
   }

   private boolean rhythmMode() {
      String var1 = this.mode.getString();
      return S.d("iopTJ4neTLLOG3RXV+lkqA==", 2012447835).equals(var1) || S.d("pcy7taKGEYk/vekogMyr909u", 295457121).equals(var1);
   }

   private boolean adaptive(Minecraft var1, MovingObjectPosition var2, boolean var3) {
      EntityPlayerSP var4 = var1.field_71439_g;
      if (var2 != null && var2.field_72313_a == MovingObjectType.ENTITY && var2.field_72308_g instanceof EntityPlayer) {
         EntityPlayer var5 = (EntityPlayer)var2.field_72308_g;
         double var6 = hitboxDistance(var4, var5);
         double var8 = var6 + radialSpeed(var4, var5) * 50.0;
         Recovered_12.Decision var10 = this.rhythm
            .decide(
               var5.func_145782_y(),
               this.clientTick,
               var6,
               var8,
               critical(var4),
               this.critsThrough.getBoolean(),
               this.knockedBack,
               var3 ? 10 : this.holdTicks(),
               var3 ? this.selectTicks() : 10,
               true,
               0
            );
         Recovered_1h.Decision var11 = null;
         if (var3 && !var10.hold && var10.ticksLeft <= 0) {
            var11 = this.midTrade
               .decide(var5.func_145782_y(), this.clientTick, var6, var8, this.knockedBack, this.selectTicks(), var1.field_71439_g.field_70122_E);
         }

         this.lastRhythm = var10;
         this.lastMid = var11;
         this.lastDecisionTick = this.clientTick;
         if (var10.hold || var11 != null && var11.hold) {
            this.cancelThisTick = true;
            this.decided = true;
            return this.hold(var1);
         } else {
            return this.allow();
         }
      } else {
         return this.allow();
      }
   }

   private void noteIncoming(Minecraft var1, boolean var2, boolean var3) {
      EntityPlayerSP var4 = var1.field_71439_g;
      double var5 = Knockback.lastPushX();
      double var7 = Knockback.lastPushZ();
      double var9 = Math.sqrt(var5 * var5 + var7 * var7);
      ArrayList var11 = new ArrayList();
      EntityPlayer var12 = null;
      double var13 = -2.0;
      double var15 = -2.0;

      for (EntityPlayer var18 : var1.field_71441_e.field_73010_i) {
         if (var18 != var4 && !var18.field_70128_L && !Bots.isBot(var1, var18) && !Teams.isTeammate(var1, var18) && !(var4.func_70068_e(var18) > 36.0)) {
            var11.add(var18.func_145782_y());
            double var19 = var4.field_70165_t - var18.field_70165_t;
            double var21 = var4.field_70161_v - var18.field_70161_v;
            double var23 = Math.sqrt(var19 * var19 + var21 * var21);
            double var25 = var2 && var9 > 0.001 && var23 > 0.001 ? (var5 * var19 + var7 * var21) / (var9 * var23) : -2.0;
            if (var25 > var13) {
               var15 = var13;
               var13 = var25;
               var12 = var18;
            } else if (var25 > var15) {
               var15 = var25;
            }
         }
      }

      int[] var27 = new int[var11.size()];

      for (int var28 = 0; var28 < var27.length; var28++) {
         var27[var28] = (Integer)var11.get(var28);
      }

      boolean var29 = var12 != null && var13 >= 0.7 && var15 < 0.7;
      this.midTrade.incoming(var29 ? var12.func_145782_y() : -1, this.clientTick, var27);
      if (var3) {
         this.trace(
            S.d("aXo9GxKlWaPXsCHf2m7QzXwL", -815264980)
               + (
                  var29
                     ? S.d("DybvLEumr9iJEA==", 781813518)
                        + var12.func_70005_c_()
                        + S.d("AaXE/A==", -519288170)
                        + var12.func_145782_y()
                        + S.d("ShrH9J4PbdR3yQmA", -629771879)
                        + CombatTrace.f2(var13)
                        + S.d("mbQ=", -911379350)
                     : S.d("R7fx4ScKTo+B5Zn23Ux8Vg==", 1998034807)
                        + (
                           var2
                              ? S.d("7+RQirJTmI9uHCOIOK4RzvsH", 487348617)
                                 + CombatTrace.f2(var13)
                                 + S.d("baAAS0QqdxzPxoNZ19w=", 1525556348)
                                 + CombatTrace.f2(var15)
                              : S.d("gzBfmXtiENKp7BUooNY=", 201857096)
                        )
                        + S.d("ozOrsw==", 1051087494)
                        + var27.length
                        + S.d("skhTf1VWPYCLIDdt6SI7CFT9exApw/y22Nq6ofmI4r0IWf9P", -1608799232)
               )
         );
      }
   }

   private static boolean someoneElseNear(Minecraft var0, EntityPlayer var1) {
      for (EntityPlayer var3 : var0.field_71441_e.field_73010_i) {
         if (var3 != var0.field_71439_g && var3 != var1 && !var3.field_70128_L && !Bots.isBot(var0, var3) && var1.func_70068_e(var3) < 20.25) {
            return true;
         }
      }

      return false;
   }

   private static boolean critical(EntityPlayerSP var0) {
      return var0.field_70143_R > 0.0F
         && !var0.field_70122_E
         && !var0.func_70617_f_()
         && !var0.func_70090_H()
         && !var0.func_70644_a(Potion.field_76440_q)
         && var0.field_70154_o == null;
   }

   private static double hitboxDistance(EntityPlayerSP var0, Entity var1) {
      Vec3 var2 = var0.func_174824_e(1.0F);
      double var3 = var1.func_70111_Y();
      AxisAlignedBB var5 = var1.func_174813_aQ().func_72314_b(var3, var3, var3);
      double var6 = Math.max(var5.field_72340_a, Math.min(var2.field_72450_a, var5.field_72336_d));
      double var8 = Math.max(var5.field_72338_b, Math.min(var2.field_72448_b, var5.field_72337_e));
      double var10 = Math.max(var5.field_72339_c, Math.min(var2.field_72449_c, var5.field_72334_f));
      return var2.func_72438_d(new Vec3(var6, var8, var10));
   }

   private boolean traceTick(Minecraft var1) {
      boolean var2 = this.shadowTrace.getBoolean();
      if (var2 && !CombatTrace.on() && !this.traceFailed) {
         String var3 = S.d(
               "PycpBz97kZXUOVDlWkJbWEMO+ycmsnvvBlPW/zDwM7/y4TClgTacsi6Eg7d530I73qW0kDYiiGuNxY2c4Z4eypWAnqVFdPqeAH/S9UvORi5h4tiXa+wmzu9Lc6A=", -645731102
            )
            + this.mode.getString()
            + S.d("ipkI2z1uaFFmYQdYV60=", 1686456001)
            + this.pauseDuration.getInt(400)
            + S.d("bFMUzsTks1z5MARLTwmJQNgZSEA=", 572806884)
            + this.tradesDelay.getInt(50)
            + S.d("+kKYTGN6WJBSiLCx+0slvIin0J0=", 550984072)
            + this.maxSelectDelay.getInt(100)
            + S.d("QD+PaTzzbsAA3URELKmapkxO8tY4D4/nU1TlvQTM", 904394822)
            + this.tradeWindow.getInt(2000)
            + S.d("qnjRyxy5hhqtwdTdbCVs9w==", -2003649436)
            + this.maxHoldDuration.getInt(500)
            + S.d("1jOxV6Xhn9gcZm0l5XYf89J6bFdvGT19bK2BC3sGPPU=", -1423731129)
            + bit(this.critsThrough.getBoolean())
            + S.d("AbyXEgg/YAA5YmDM14jMPmTs", -1449207959)
            + bit(this.damaged.getBoolean())
            + S.d("IAs/1wBVGXW4gKwR", 674496169)
            + ping(var1)
            + S.d(
               "I7tDb660ljzO9k6tlrlYGH2LEfMYUiHMlJgCsjA0rmsntl/LUrF/QGoAK1oem3TGhcCmLy6HacEyrmvUKuDmyWXV6vrhiYg0sqIWnKXinjTCBLpTeVg4gznzIUcr1FUPCzAuVgCU+0jCKIXIlkIx/aijj5lkWDHMeO45QSaEHo7TSUjZ5ZfL72ogc9cEfNvvm7MGhQF6D/IsO+vqCA5ay7o399scQq+fKkCKfb+JeadfKJbouvU0ov7QQsLmXQJoSNNLOb2Cy3IDW0gdX6QLDj6PlVoQhzpFNTaTltuBoYkQ08BYTnA3xKDPcNuuEXMOX/ty3N5tdhOK7tr4saePX7w8ACIv7uwz/Zn/m8vwJmt2Tfp7zkJOqYbbVwjAkEKKSmI3yRAx3kS73OtIv7N9EJQeyWqmzdqrLQHhNrzji04ZJNZBMHyDjDFR9oZLgMjZt7mxzaU7c6Ljh7seU/fALOVZYPyo1zoPkHTRwXKAeaoDnZ8klDOY/sGQH3AKravIHxlMg8sKHgaPZr1PGLMXX0wetX70FzlGk8DkjwHj+q/jg6r2aTfijujczchlXlpdDof97s6NA75N4DDc4TOVeQujZVUp8Bdkv3glIX5ktf8Th8eqvhl0PoxrW7Z7GmmOk6xrqFBVuthGhIuKsfC09Wps76eVMNhjel7yW96tcnVusawZ4axs6JWc7seQlM16AjEcMD7486Al0S7MPNNPHU6jvCW7d+KSTOOvDqh2lqFy5/kC6y44J8Gi",
               498585195
            );
         if (CombatTrace.start(var1.field_71412_D, var3)) {
            Conditions.message(
               S.d("pljqd25JEFM5jSPC3Qdbq9A9SCM=", 1590366708),
               S.d("T1uwvKiK/pZA4K0TOAaL4Ac0GOY52vetKVbPWodqmj7y7g==", -4205358) + CombatTrace.file().getAbsolutePath()
            );
         } else {
            this.traceFailed = true;
            Conditions.message(
               S.d("i/OOlSbiWXY0TKfMngQKLGzqU/g=", -1370178379),
               S.d("gCbCiSF1hzlV7FXS8LqqAJMjqd5aY+IigdPHOUmN7rPQ3YMfa2jI9vXjrRnSe/GLzbbZ8LUn1/uc91yYXffqxpaxRGNBzKbU/pPNKAZ/nvk1e+YFUgyWBITL", -458439669)
            );
         }
      } else if (!var2 && CombatTrace.on()) {
         this.traceSummary();
         CombatTrace.stop();
         Conditions.message(S.d("F2vBnQqcroX0aKQUyO3dPamP68s=", 1115249541), S.d("EhAVDzJBUwtgL76W8PXKXrUxvkGjRedW6aHNLqLv1jCkLQ==", -922278314));
      }

      if (!var2) {
         this.traceFailed = false;
      }

      if (!CombatTrace.on()) {
         return false;
      }

      if (this.clientTick % 20 == 0) {
         CombatTrace.flush();
      }

      if (this.clientTick % 200 == 0) {
         this.trace(S.d("84DqAn3s0KlpTQ==", -448959452) + ping(var1) + S.d("DXfv3Q==", -1501695731));
      }

      if (this.clientTick % 1200 == 0) {
         this.traceSummary();
      }

      return true;
   }

   private double expectedNextClick(int var1) {
      int var2 = Math.min(this.clickCount, this.clickTicks.length);
      if (var2 < 3) {
         return var1 + 1.0;
      }

      int[] var3 = new int[var2];

      for (int var4 = 0; var4 < var2; var4++) {
         var3[var4] = this.clickTicks[(this.clickCount - var2 + var4) % this.clickTicks.length];
      }

      double var12 = 0.0;
      int var6 = 0;

      for (int var7 = 1; var7 < var2; var7++) {
         int var8 = 0;
         boolean var9 = true;

         for (int var10 = var7; var10 < var2 && var8 < var1; var10++) {
            int var11 = var3[var10] - var3[var10 - 1];
            var9 &= var11 <= 20;
            var8 += var11;
         }

         if (var9 && var8 >= var1) {
            var12 += var8;
            var6++;
         }
      }

      return var6 == 0 ? var1 + 1.0 : var12 / var6;
   }

   private void traceSummary() {
      this.trace(S.d("XrNTcCckfQwsuky1zxS3N3e3c4G0cHONGYiwf4Witq5i7snMtW7n/QvguRQzt6p79grzzg==", 906485228) + this.midTrade.takeStats());
   }

   private void trace(String var1) {
      CombatTrace.event(var1);
   }

   private void traceClick(Minecraft var1, boolean var2) {
      MovingObjectPosition var3 = var1.field_71476_x;
      if (var3 != null && var3.field_72313_a == MovingObjectType.ENTITY && var3.field_72308_g instanceof EntityPlayer) {
         if (!this.clickedThisTick) {
            this.clickedThisTick = true;
            this.clickTicks[this.clickCount % this.clickTicks.length] = this.clientTick;
            this.clickCount++;
         }

         EntityPlayerSP var4 = var1.field_71439_g;
         EntityPlayer var5 = (EntityPlayer)var3.field_72308_g;
         int var6 = var5.func_145782_y();
         double var7 = hitboxDistance(var4, var5);
         double var9 = var7 + radialSpeed(var4, var5) * 50.0;
         boolean var11 = this.lastDecisionTick == this.clientTick && this.lastRhythm != null;
         String var12 = this.mode.getString();
         Recovered_12.Decision var13 = var11 && S.d("NC7MS0fOR+gXuaAh5h42Gw==", 900756631).equals(var12)
            ? this.lastRhythm
            : this.rhythm
               .decide(var6, this.clientTick, var7, var9, critical(var4), this.critsThrough.getBoolean(), this.knockedBack, this.holdTicks(), 10, true, 0);
         Recovered_12.Decision var14;
         Recovered_1h.Decision var15;
         if (var11 && S.d("05ypzYO/LJ9CLuYR5OZ9sMDw", -522592670).equals(var12)) {
            var14 = this.lastRhythm;
            var15 = this.lastMid;
         } else {
            var14 = this.rhythm
               .decide(var6, this.clientTick, var7, var9, critical(var4), this.critsThrough.getBoolean(), this.knockedBack, 10, this.selectTicks(), true, 0);
            var15 = !var14.hold && var14.ticksLeft <= 0
               ? this.midTrade.decide(var6, this.clientTick, var7, var9, this.knockedBack, this.selectTicks(), var1.field_71439_g.field_70122_E)
               : null;
         }

         String var16 = (var13.hold ? S.d("5S4JVRIyYMc=", 1479370141) : S.d("WTSKFaKFxG25xw==", 1393242807))
            + S.d("yrDBwg==", -300572096)
            + var13.reason
            + S.d("ElQ=", 172367217);
         String var17 = var15 == null
            ? ""
            : S.d("SPAYWd5oTAUpCzLc2fGo14bS", 1025460065)
               + this.midTrade
                  .shadowScore(
                     var6, this.clientTick, var7, var9, sprintRecovery(var1, var4), this.expectedNextClick(1), this.expectedNextClick(2), this.selectTicks()
                  )
                  .text;
         String var18 = (!var14.hold && (var15 == null || !var15.hold) ? S.d("9jmtWqsj31n/qg==", -468050632) : S.d("4B1ipFjLUj8=", 1668089749))
            + S.d("0OG58Q==", -1453017332)
            + (
               var15 != null
                  ? S.d("XAMquGN83qIN3En94h7EuO1m86p8rq5w1xY=", 13248461)
                     + var15.state
                     + S.d("crqtsA==", -1400874984)
                     + var15.reason
                     + (var15.candidates.isEmpty() ? "" : S.d("gsUBwg==", 794660627) + var15.candidates + S.d("jSQ=", 1944851983))
                  : var14.reason
            )
            + S.d("hkc=", -1109005387);
         String var19 = this.shadowPause(var4);
         this.trace(
            S.d("+hhnZbQTFfn4fZ7s", -159842372)
               + var5.func_70005_c_()
               + S.d("R1Jh3A==", -1140547380)
               + var6
               + S.d("SSxLCHeH", -626684395)
               + CombatTrace.f2(var7)
               + S.d("ozoBGT+L5V4=", 2045319203)
               + CombatTrace.f2(var9)
               + S.d("90RX5ksIlIwTgfdsQi0=", 1597761575)
               + this.rhythm.sinceCounted(var6, this.clientTick)
               + S.d("wYfmW7yfmSkaTnUz", -1247951439)
               + bit(this.rhythm.confirmed(var6))
               + S.d("PHj0+vgTIvv8+PqDPY4AoTIt", -870384286)
               + var4.field_70737_aN
               + S.d("B4ZvoAxI4Xs=", -1739745174)
               + bit(this.knockedBack)
               + S.d("eYCmu+IanLXoMDWzhJtGoA==", 722294706)
               + bit(var4.field_70122_E)
               + S.d("77AsDuobb0zaC65vuUnOpA==", -711769698)
               + bit(var4.func_70051_ag())
               + S.d("SEjJs1KnHxLOK7qD", 1555704067)
               + bit(critical(var4))
               + S.d("yF/ikkV1Ix2FxH6gD/AoHIDAK6wq+Q==", 1595101562)
               + var5.field_70737_aN
               + S.d("eZW0i9YXr/hYiHAxBD0=", 704062503)
               + this.midTrade.state(var6)
               + S.d("P9LKz7m6jzyxH9YJN6P+5UIlIMwJ2fVb", 637197933)
               + var16
               + S.d("D+U6BsrJo/XRaS/XmL2Cv0SU2wvorgEfgok=", 890451763)
               + var18
               + var17
               + S.d("Qq8bs9l7YkoAy7hbGOdMEwXh", -1769466250)
               + var19
               + S.d("RYMADo16Ly6ws0NlFayMpg==", 907595212)
               + this.mode.getString()
               + S.d("PF4=", 564593836)
               + (var2 ? S.d("IGQEfXssqu0=", 1936321537) : S.d("NC42sEMQ5J5esw==", 784454275))
         );
      }
   }

   private String shadowPause(EntityPlayerSP var1) {
      if (var1.field_70122_E && !(var1.field_70181_x > 0.0)) {
         int var2 = (int)Math.round(this.pauseDuration.getInt(400) / 50.0);
         if (this.unhurtTicks <= 9) {
            var2 += (int)Math.round(this.tradesDelay.getInt(50) / 50.0);
         }

         return var2 <= this.sinceHit + 1
            ? S.d("u/jp6JLeIoYhMHj1wYQdDBvoyGjIgzkWRlctT80uueI=", 409217937) + this.sinceHit + S.d("PaU=", 1498385454)
            : S.d("G9LTMiz2TIvDhNn9+mdQlc9bH8MPFwKFBpZXjNNe", 1320221667) + this.sinceHit + S.d("+869HltD", -1815713308) + (var2 - 1) + S.d("NpI=", 1300812842);
      } else {
         return S.d("2aPonaHp7Jp+vhgsKnKRQkqgPQcIPR0qbqYSPSSF8fXmHW9V", -777009504);
      }
   }

   private static String bit(boolean var0) {
      return var0 ? S.d("1gE=", 1452640859) : S.d("BRE=", 1082041409);
   }

   private static int ping(Minecraft var0) {
      try {
         NetworkPlayerInfo var1 = var0.func_147114_u() == null ? null : var0.func_147114_u().func_175102_a(var0.field_71439_g.func_110124_au());
         return var1 == null ? -1 : var1.func_178853_c();
      } catch (RuntimeException var2) {
         return -1;
      }
   }

   private static int sprintRecovery(Minecraft var0, EntityPlayerSP var1) {
      if (ServerSprint.sprinting(var1)) {
         return 0;
      }

      int var2 = Recovered_11.ticksUntilSprintBack();
      if (var2 >= 0) {
         return var2 + 1;
      }

      if (GameAccess.serverSprinting(var1)) {
         return -1;
      }

      boolean var3 = var1.func_70051_ag()
         || var0.field_71474_y.field_74351_w.func_151470_d() && var0.field_71474_y.field_151444_V.func_151470_d() && ServerSprint.canStart(var1);
      return var3 ? 1 : -1;
   }

   private int holdTicks() {
      return (int)Math.round(this.maxHoldDuration.getInt(500) / 50.0);
   }

   private int selectTicks() {
      return (int)Math.round(this.maxSelectDelay.getInt(100) / 50.0);
   }

   private static boolean hitByPlayer(EntityPlayerSP var0) {
      return var0.field_70737_aN > 0 && !Knockback.hurtByEnvironment(var0);
   }

   private static double radialSpeed(EntityPlayerSP var0, Entity var1) {
      double var2 = var1.field_70165_t - var0.field_70165_t;
      double var4 = var1.field_70161_v - var0.field_70161_v;
      double var6 = Math.sqrt(var2 * var2 + var4 * var4);
      if (var6 < 1.0E-4) {
         return 0.0;
      }

      double var8 = var1.field_70165_t - var1.field_70142_S - (var0.field_70165_t - var0.field_70142_S);
      double var10 = var1.field_70161_v - var1.field_70136_U - (var0.field_70161_v - var0.field_70136_U);
      return (var8 * var2 + var10 * var4) / var6 / 50.0;
   }

   private boolean allow() {
      this.cancelThisTick = false;
      this.decided = true;
      return false;
   }

   private boolean alwaysHold(Minecraft var1) {
      this.cancelThisTick = true;
      this.decided = true;
      return this.hold(var1);
   }

   private boolean hold(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      if (this.fakeSwing.getBoolean()
         && var2 != null
         && !var2.func_71039_bw()
         && (!var2.field_82175_bq || var2.field_110158_av >= 3 || var2.field_110158_av < 0)) {
         var2.field_110158_av = -1;
         var2.field_82175_bq = true;
      }

      return true;
   }

   private static double tickValue(Configuration var0, String var1, String var2, double var3) {
      ConfigCategory var5 = var0.getCategory(var1);
      Property var6 = var5.get(var2);
      if (var6 == null) {
         return -1.0;
      } else {
         double var7 = var6.getDouble(-1.0);
         if (!(var7 < 0.0) && !(var7 > var3)) {
            var5.remove(var2);
            return var7;
         } else {
            return -1.0;
         }
      }
   }

   private int roundedCount(double var1) {
      int var3 = (int)var1;
      return var3 + (this.random.nextDouble() < var1 - var3 ? 1 : 0);
   }

   private boolean chance(int var1) {
      return var1 > 0 && this.random.nextInt(100) < var1;
   }

   private static EntityPlayer target(Minecraft var0) {
      EntityPlayer var1 = null;
      double var2 = 36.0;

      for (EntityPlayer var5 : var0.field_71441_e.field_73010_i) {
         if (var5 != var0.field_71439_g && !var5.field_70128_L && !(var5.func_110143_aJ() <= 0.0F) && !Bots.isBot(var0, var5) && !Teams.isTeammate(var0, var5)) {
            double var6 = var0.field_71439_g.func_70068_e(var5);
            if (var6 <= var2) {
               var2 = var6;
               var1 = var5;
            }
         }
      }

      return var1;
   }

   private static boolean holdingWeapon(EntityPlayerSP var0) {
      ItemStack var1 = var0.func_70694_bm();
      return Weapons.isWeapon(var1);
   }

   @Override
   protected void onDisable() {
      if (CombatTrace.on()) {
         this.traceSummary();
      }

      CombatTrace.stop();
      this.rhythm.reset();
      this.midTrade.reset();
      this.knockedBack = false;
      this.knockbackTicksLeft = 0;
      this.seenPushes = Knockback.hitPushes();
      this.decided = false;
      this.sinceHit = 1001;
      this.targetId = Integer.MIN_VALUE;
      this.openingClicks = 0;
      this.newHurt = false;
   }
}
