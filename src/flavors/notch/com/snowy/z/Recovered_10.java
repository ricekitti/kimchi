package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.core.event.WorldEvent;
import com.snowy.gui.ProgressBar;
import com.snowy.gui.Theme;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.Gradient;
import com.snowy.util.InboundPackets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.lwjgl.opengl.GL11;

public final class Recovered_10 {
   public static final String CAT = S.d("YIlWq4m8Xl0+5Tdf48Nx7A==", 1959749366);
   private static final String NAME = S.d("PjuUsp9Z+wLgGPHJTJyH7IKK", -2089693379);
   public static final String NONE = S.d("S7GGBQ3rGcY=", -1361974742);
   public static final String CANCEL = S.d("zgQYW0VG3AymugC5", 1509568636);
   public static final String DELAY = S.d("0NCClY6qWOuVAw==", 1174776341);
   public static final String SILENT = S.d("F47iw3NjlogO2xiR", 320373953);
   public static final String LEGIT = S.d("dO600j3sbi+QPQ==", 2131480636);
   public static final String SWAP = S.d("THDCo+nNB8g=", 320340403);
   public static final String BLUETOOTH = S.d("G16f1eq8EwprWVhs0fXNj+zq", 321993047);
   private static Recovered_10 instance;
   private final Property enabled;
   private final Property range;
   private final Property speed;
   private final Property ignoreVelocity;
   private final Property surroundings;
   private final Property toolCheck;
   private final Property whitelist;
   private final Property blockZapper;
   private final Property moveFix;
   private final Property showTarget;
   private final Property showProgress;
   private final Property mode;
   private final Property bluetoothNuke;
   private cj swapPos;
   private cq swapFace;
   private float swapProgress;
   private Recovered_10.Operation operation;
   private Recovered_10.MiningState lastState = Recovered_10.MiningState.IDLE;
   private String lastReason = "";
   private final List<cj> bedWhitelist = Collections.synchronizedList(new ArrayList<>());
   private volatile cj targetBed;
   private boolean isBed;
   private int savedSlot = -1;
   private int ourSlot = -1;
   private cj failedPos;
   private long failedAt;
   private static final long FAILED_COOLDOWN_MS = 3000L;
   private int aimedTick = Integer.MIN_VALUE;
   private boolean engaged;
   private boolean heldAttack;
   private boolean heldUse;
   private volatile boolean waitingForStart;
   private volatile int whitelistIn;
   private long lastBedBrokenAt;
   private volatile InboundPackets.Hold delayHold;

   public Recovered_10(Configuration var1) {
      instance = this;
      Claims.register(this, 1000, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 != Claims.Resource.CLICKS && Recovered_10.this.enabled.getBoolean() && Recovered_10.this.targetBed != null;
         }
      });
      this.enabled = var1.get(
         S.d("Nzc4a2++bpiI0IXxlXsG+Q==", 1651104181),
         S.d("cbtyJKdjjqMEx0J9hgU=", -1617088293),
         false,
         S.d("zDTwASjXbgY8Fi09D2iE9SCaSOpC1jRejL/SEfAhUA4TbgpSGvwatsA+hCPIKSuEkMLU2KPlPBBnnCw/07wIl/P3WEQCYWh2yp+sVGOh5Fyg3aKxGhA=", -851382543)
      );
      var1.getCategory(S.d("T1laiqX5H4z2U7FOopljzw==", -1955732135)).remove(S.d("36rduzQ5nA1MXZubzvMGBim8nYiqcYbe", 623077439));
      this.range = var1.get(
         S.d("JX3kWS/dQlBtDS17ysagbA==", -1818900640),
         S.d("dRNXOnFYpSQA3g==", -1205183385),
         4.5,
         S.d("0CWWvXFdjgVTjfBXmmtlrB1SDjyD5uLz7LChgKOCRIJ855rZe1uwx4ZgSBEaMLUnRBLb+A==", -1459934426),
         3.0,
         6.0
      );
      Property var2 = var1.getCategory(S.d("dZPrsPSrewYGEfiI6LRIaQ==", -1191057798)).get(S.d("Os/8plxgNqc2jg==", 933228114));
      double var3 = 1.0;
      if (var2 != null && var2.getType() == Property.Type.INTEGER) {
         var3 = 1.0 / (1.0 - 0.3 * var2.getInt(0) / 100.0);
         var1.getCategory(S.d("dyg7fQ5NECeaq+GMe6j3MQ==", 257370986)).remove(S.d("qUOYWgUpQnUK/w==", -21287682));
      }

      this.speed = var1.get(
         S.d("uQjKUq24DYR9WDmhuKsRxg==", -1475560671),
         S.d("UI7a1lNrgiperw==", -939352258),
         1.0,
         S.d("CjoB3G70xK2z3zKKDf6BLWqIbrjZtFojfRrXpTAlh9d5bIW8RCKT5FRwvkiitQ==", 1321021494),
         1.0,
         3.0
      );
      if (var2 != null && var2.getType() == Property.Type.INTEGER) {
         this.speed.set(Math.round(var3 * 100.0) / 100.0);
      }

      this.ignoreVelocity = var1.get(
         S.d("dXQ1dJYQg7yGYE2HEgZn4w==", 1005930297),
         S.d("2+yjOkJVBgwJDV7vjwr3AKLNEwLiH2IdrWOR179v", -1759000149),
         S.d("X7TUMwvHwT8=", 28683021),
         S.d(
            "5it7y7gnyQMxzNDhvwY+Hsbov/n4a1xGzjxvbS7NHQaWkpgTvoWLb5JDtsHOWo5YsDH4f+BCQPYUEzqoX8sXnSysrQtzUKtX+iUkcSPKoCLjkpz09C+3zYleSjylQsFgxjS2hthEqoNsDZu1XZI7wsAT00US4KweNd+7K6mQma08/LjSAOgDjvWddwIdirEu5BEIRZLiPRHn1gVbmExzV+R3qR16aO7dFzUmE3bU13swUjeAsm/J6hhWFP110vzpRIJlHnyglVTRTIWSDW3FOWjc4+yvQt2R9hDvrYAbCGEu2sH+K7nFbNH6swTfEGLa",
            -2001146784
         ),
         new String[]{S.d("Ku4+nc7ViKw=", -1407534307), S.d("BsKSDUxCUR9zMzbi", 1425118741), S.d("CtongocOL8JKZQ==", -70710153)}
      );
      this.surroundings = var1.get(
         S.d("/zuAeCU5ZIsmJ9RkgqUNQA==", 1712316988),
         S.d("WQMuVD8Flc8SBve+tkCrvKpmxbT/6tiu", -421525391),
         true,
         S.d("ZCwn9wJIk0UDP6mnRqYbDgxdGoKkrZBo1Uc97sBkQ7YlqYIyhWV6vZc4fbl0keNTjpsUD9ibpEG7HYvq0YK3SPXFCrTFvgqvztsk7JtSfN96fw==", -2022088476)
      );
      this.toolCheck = var1.get(
         S.d("uwLgf/Xm4xAq2k5w7rXIyQ==", 113929653),
         S.d("5ON0R+lb3fensUfk5b3NZkgymPk=", -734381438),
         true,
         S.d(
            "TzboTCtiP2f1ACWah69G9Dtcg1mKIyLfaT9Un3c1DOhibjN9HhSf7cO/7Rcvof5akpbNcPQ+rWgUSzcLhX8+PqDM+SMQFMt50JGMjEABMSwUqGz3ea5KsVZzOGlofv1uI9PU7hkcsEk=",
            463064143
         )
      );
      this.whitelist = var1.get(
         S.d("zlzj6HRwHvgA0fGB6biX6w==", 1986821994),
         S.d("jD93W9YZE9U43cE8Jy7vt1KI", -703539846),
         true,
         S.d("sKufNaSImzr+iVgDEvZrsQgr38ftbJlWa8Sm3H/R9zHSg+WnpQ1QPTGhBPKHxHTFWleCuA==", -1594974161)
      );
      var1.getCategory(S.d("K46+2oo9EGwhwl7aV2NZTw==", 1636317502)).remove(S.d("t2vzD/fMJzrkdg==", 327840839));
      this.blockZapper = var1.get(
         S.d("u40IPg+TjzaOLAiwRbiQ4w==", 2028056355),
         S.d("9RIMo4tLYqmcmZIl5u1+BsQzFrB3Vqsu", 2083878568),
         false,
         S.d("wzrY+lbjYNXBJUnqlPmV3LUIAf+Sz1amRztvOdwOHyvQrRG9PWBc5qjgwZzDFi3mHORjvQ/3CH3TN+2T4de41ynBUrqg6Ba4wXKlvdsfEybisw==", -36078465)
      );
      this.moveFix = var1.get(
         S.d("RVAltYDN/S//EvjumoWRng==", 841190450),
         S.d("4MzeYnRKpWgC5e79HcPuBw==", 954311212),
         S.d("GtZAzkjzBt+FaAi6", 1190579749),
         S.d(
            "elLiRzDLqLkd2qHq0vDGMOENrqt0M1FEpdgxWIeY+PnPrRnEq2nXXWhVYuCG1xcsYZpK4LmZnJvCEZAXD8gbadvG3IKlXoC6UI4lnOm0ylnOFKsBcfHRquhF3WuKlmfnu7+f5cOUuBi82sz55GZEE+pJOYXd4KP85DKTdO1yTWXKwMwS5/MqpaODNUXm7tp7/ypjKMRwPpnElLwKyXEHkP9c/3GY0V9sF8gVvJc7IDOPsi4KEaD/ZG1Z",
            1675404455
         ),
         new String[]{S.d("40pgJ2tIj5g=", 1079902969), S.d("fR4mYUXnv6WpDWUn", 863431910)}
      );
      Property var5 = var1.getCategory(S.d("ChI5ZvBJyvq5CfXtB6SOPQ==", 1967700556)).get(S.d("dlP8X5j5e1g7+IYtgEqtkoSSGX5YOg==", -1989943955));
      Property var6 = var1.getCategory(S.d("iPSmCvqXP/GwQNzg9rWFfg==", 1983509702)).get(S.d("JA0jZkPXYTDlWRDXMwm/HVx0dBwrVKK/azo=", 1273640550));
      boolean var7 = var5 == null || var5.getType() != Property.Type.STRING || !S.d("DP/N3BLligw=", -939921636).equals(var5.getString());
      boolean var8 = var6 == null || var6.getType() != Property.Type.STRING || !S.d("M6CkWjAwLeM=", -907143995).equals(var6.getString());
      if (var5 != null && var5.getType() == Property.Type.STRING) {
         var1.getCategory(S.d("GgnfBhkIs7lzF1Bq9529jw==", 2131533731)).remove(S.d("2J1Iqi+q2FSYgw0dwulgsvX5BDbB6w==", -278000704));
      }

      if (var6 != null && var6.getType() == Property.Type.STRING) {
         var1.getCategory(S.d("CMhM1NBh6qraG/CosIz54A==", 36620300)).remove(S.d("o4tJZxqx6cWyhDE/VaYYSgNAg+njXphyMQg=", 471686445));
      }

      this.showTarget = var1.get(
         S.d("AccsoJXC2tm/mZouSNgOZg==", 380614975),
         S.d("CP3ge5sHKhzqu4aknfK+dta1XpO9Ww==", -1845199755),
         var7,
         S.d("JZL7Ul64NSPSIRkSXLRtjXJyS4HagExj4j7Z/w1/sN8uobrirMiC79jeaS7vH/hSvCO5OGTyZp3m3mdFBNqU4A==", 883236211)
      );
      this.showProgress = var1.get(
         S.d("FfaY/9z1LN5DWS8fCxe2AQ==", 2139136325),
         S.d("k9Ip6Fq4L66oQK5P79/gobPKNUcYSBOllv4=", -467018510),
         var8,
         S.d("e0sWPIbqnt3n+UdEys+3ClzpnvrqgJkx0pLHufhUCTbPLda7RJ/W0LKlIwh7kx8j8fvXaxQHoPCno719X4g3zvYbUhd0xQ==", -21132759)
      );
      Property var9 = var1.getCategory(S.d("0o65UZgVmYO7w76/xoP48A==", 311790634)).get(S.d("9wBSorsnkJJ/avdhgfwvFJf87ro5o9mWJHgjTQ==", -905151323));
      boolean var10 = var9 != null && var9.getType() == Property.Type.BOOLEAN && var9.getBoolean();
      if (var9 != null && var9.getType() == Property.Type.BOOLEAN) {
         var1.getCategory(S.d("1CQNfGASNK3UPLQLcRKhdg==", 1147229694)).remove(S.d("Fxs6gH7w2rhNDYUF0AeHrjZDcVfVCN5pP8acCQ==", -1237295207));
      }

      Property var11 = var1.getCategory(S.d("Reof1zh92vp3F/K0V02D9w==", -1167125649)).get(S.d("BEtpfh4YQrU=", -167227926));
      if (var11 != null
         && var11.getType() == Property.Type.STRING
         && !S.d("BJQoCXhySs7kpg==", 2025507351).equals(var11.getString())
         && !S.d("ZveqJZ2DU54=", -12811573).equals(var11.getString())) {
         if (S.d("rMCjI8fgywqJsG1zJ8KlZDUL", -921424628).equals(var11.getString())) {
            var10 = true;
         }

         var11.set(S.d("JoBgDxs6uX0gPA==", -1343105518));
      }

      this.mode = var1.get(
         S.d("1+xRVTKrHda1fklocVPF6g==", 1268353060),
         S.d("begkHfzcDQI=", -864061818),
         S.d("gflFhV2jruEqjg==", 789496759),
         S.d(
            "tcgQJOVz/6tUTpLYOW6Jgz8NCJiH4eIqEOseSFYxwHEeciayopYHBWiwxESO4kattsk8VXoP9xU/kBko62FMmfIpIdoST6ygqLZyCfFpkoLLE19R+Ysce3Z59cKYvHQi4R0UHAfyCuE4XMQoY9s3bkoIistC4MUm/Ai/yYzhupUizHA1DBmKPRF81CeCPjiE1lmz0Mmejk1WB543xDNDOs34RlkBwVLVaRcNtwJpD+I+fxcLBV+z5nUsn+IYyyzMkeMv8rGq6Fhs6d4U/ZBxut7J4xGHql21",
            -1456801527
         ),
         new String[]{S.d("qeB/3y70LeyqEg==", 1070563143), S.d("vJ/8eCtz6jU=", -1220641020)}
      );
      this.bluetoothNuke = var1.get(
         S.d("C4urNdEtnMnoLsxlVxdIjQ==", 1990372284),
         S.d("ekxJkAbRSZZctbKvIe/gbXz//+AqycXyVL/HPw==", 1969910659),
         var10,
         S.d(
            "PtK3XPq8iBvM19kuZlxWivh+VZAU74la0ILjGGuGYBJdOX3vJYINDz4SgM+htw3gDXD9eXHRLt+t2Ed+bPRAV61SrwAJ5t7e7VUdYL4ifpvzhVFsBjyIzheliOoSRIRd+v0A+ejA/6eoh2MVsKM8EmWcr/RB1FRQa2vXjX9fnocFsgBTHq6k7eTMVkhGhA==",
            -1805180390
         )
      );
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(ff<?> var1) {
            if (var1 instanceof fi && Recovered_10.this.waitingForStart) {
               Recovered_10.this.waitingForStart = false;
               Recovered_10.this.whitelistIn = 20;
            }
         }
      });
      InboundPackets.filter(
         new InboundPackets.Filter() {
            @Override
            public boolean drop(ff<?> var1) {
               ave var2x = ave.A();
               return Recovered_10.this.enabled.getBoolean()
                  && Recovered_10.this.targetBed != null
                  && S.d("dmhU93q33+BWazK4", -700423082).equals(Recovered_10.this.ignoreVelocity.getString())
                  && var1 instanceof hm
                  && var2x.h != null
                  && ((hm)var1).a() == var2x.h.F()
                  && ((hm)var1).c() > 0;
            }
         }
      );
      InboundPackets.watch(
         new InboundPackets.Watcher() {
            @Override
            public void seen(ff<?> var1) {
               ave var2 = ave.A();
               if (Recovered_10.this.enabled.getBoolean()
                  && Recovered_10.this.targetBed != null
                  && S.d("ml5AR3p8f5b2nA==", 9079292).equals(Recovered_10.this.ignoreVelocity.getString())
                  && Recovered_10.this.delayHold == null
                  && var2.h != null) {
                  boolean var3 = var1 instanceof hm && ((hm)var1).a() == var2.h.F() && ((hm)var1).c() > 0
                     || var1 instanceof gk && (((gk)var1).a() != 0.0F || ((gk)var1).b() != 0.0F || ((gk)var1).c() != 0.0F);
                  if (var3) {
                     Recovered_10.this.delayHold = InboundPackets.hold(S.d("y3lCXTAXtqxeSkU4h28qSl4e", -2118887202), new InboundPackets.Rule() {
                        @Override
                        public boolean matches(ff<?> var1) {
                           if (var1 instanceof gn) {
                              return false;
                           }

                           if (!(var1 instanceof gi)) {
                              return true;
                           }

                           ave var2x = ave.A();
                           gi var3x = (gi)var1;
                           return var2x.f != null && var3x.a(var2x.f) == var2x.h && var3x.a() == 2;
                        }
                     });
                  }
               }
            }
         }
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property rangeProp() {
      return this.range;
   }

   public Property speedProp() {
      return this.speed;
   }

   public Property ignoreVelocityProp() {
      return this.ignoreVelocity;
   }

   public Property surroundingsProp() {
      return this.surroundings;
   }

   public Property toolCheckProp() {
      return this.toolCheck;
   }

   public Property whitelistProp() {
      return this.whitelist;
   }

   public Property blockZapperProp() {
      return this.blockZapper;
   }

   public Property moveFixProp() {
      return this.moveFix;
   }

   public Property showTargetProp() {
      return this.showTarget;
   }

   public Property showProgressProp() {
      return this.showProgress;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property bluetoothNukeProp() {
      return this.bluetoothNuke;
   }

   public boolean isBluetooth() {
      return this.bluetoothNuke.getBoolean();
   }

   private boolean isSwap() {
      return !this.isBluetooth() && S.d("UdkBsCnu5RQ=", 2028699109).equals(this.mode.getString());
   }

   public static String bluetoothState() {
      Recovered_10 var0 = instance;
      if (var0 == null) {
         return S.d("emHaZDYY754=", 1039958489);
      }

      Recovered_10.Operation var1 = var0.operation;
      return (
            var1 == null
               ? S.d("dd1nhbyrUog=", -551446004)
               : var1.state
                  + S.d("ctY=", 470923836)
                  + var1.pos
                  + S.d("hw0=", 971446631)
                  + Math.round(var1.withTool() * 100.0F)
                  + S.d("L+TodHOyjek=", 70587496)
                  + var1.elapsed
         )
         + S.d("+GvU8+41SubrdEjjbHVkpw==", 1737913693)
         + var0.lastState
         + S.d("5Go=", 858320907)
         + var0.lastReason
         + S.d("ivA=", -791567660);
   }

   private void startOperation(ave var1, cj var2, cq var3) {
      bew var4 = var1.h;
      alz var5 = var1.f.p(var2);
      int var6 = toolSlot(var4, var5.c());
      zx var7 = var4.bi.a(var6);
      boolean var8 = S.d("DKecA9Zf1Y8=", -658523453).equals(this.mode.getString());
      int var9 = var4.bi.c;
      if (var8 && var6 >= 0 && var6 <= 8 && var9 != var6) {
         var4.bi.c = var6;
      }

      syncHeldItem(var1);
      var1.u().a(new ir(ir.a.a, var2, var3));
      var4.bw();
      var1.u().a(new ir(ir.a.c, var2, var3));
      if (var8 && var4.bi.c != var9) {
         var4.bi.c = var9;
         syncHeldItem(var1);
      }

      Recovered_10.Operation var10 = new Recovered_10.Operation(var2, var1.f, var4.am, var5.c(), var7 == null ? null : var7.b(), var6, var5.c() instanceof afg);
      var10.toolRate = breakDelta(var1, var5, var2, var6, var4.C);
      var10.reached = !var8 && var4.bi.c != var6 ? 0.0F : var10.toolRate;
      this.operation = var10;
      this.lastState = Recovered_10.MiningState.MINING;
      this.lastReason = S.d("43cAOp3Bq4TAlh8kPVc=", 1670565872);
      this.engaged = false;
      this.targetBed = null;
      if (var8) {
         this.savedSlot = -1;
         this.ourSlot = -1;
      }
   }

   private boolean tickOperation(ave var1) {
      Recovered_10.Operation var2 = this.operation;
      if (var2 == null) {
         return false;
      }

      bew var3 = var1.h;
      boolean var4 = var3.v() || var3.bA.c && !var3.bA.d;
      if (!this.enabled.getBoolean() || !this.isBluetooth() || !var3.ai() || var4) {
         this.endOperation(
            var1,
            Recovered_10.MiningState.INVALIDATED,
            var3.ai() && !var4 ? S.d("cCqTypL2lQU/TLW1UZ+3pnQ269zSQWeQ", 416975538) : S.d("7z74aw8yabI=", -2074120133)
         );
         return false;
      }

      if (var1.f != var2.world || var3.am != var2.dimension) {
         this.endOperation(var1, Recovered_10.MiningState.INVALIDATED, S.d("ofu274qUEg763WHsx8Gn7cOJiaZpyNX6LU8=", 1968979683));
         return false;
      }

      if (!var1.f.e(var2.pos)) {
         this.endOperation(var1, Recovered_10.MiningState.INVALIDATED, S.d("pk3m/swaSDWgeGpQtOk/ELD/99rX1zMwLly3gVWhIU8Vly+jAkL865ouHYuutQ==", -92403499));
         return false;
      }

      afh var5 = var1.f.p(var2.pos).c();
      if (var5.t() == arm.a) {
         boolean var11 = var2.reached >= 0.7F;
         this.endOperation(
            var1,
            var11 ? Recovered_10.MiningState.COMPLETED : Recovered_10.MiningState.INVALIDATED,
            var11 ? S.d("kDTJ/CVrSf+Wb2cV", -201216923) : S.d("QgcSjMD8ND4=", -827548318)
         );
         if (var2.bed) {
            this.lastBedBrokenAt = System.currentTimeMillis();
         }

         return false;
      } else {
         if (var5 != var2.block) {
            this.endOperation(var1, Recovered_10.MiningState.INVALIDATED, S.d("2dnXtxmnA+ZuAaYbUFc=", 554384714));
            return false;
         }

         var2.elapsed++;
         if (S.d("3LsnwdO4RDY=", 1958789062).equals(this.mode.getString())) {
            var2.state = Recovered_10.MiningState.MINING;
            float var6 = var2.toolRate * (var2.elapsed + 1);
            var2.reached = Math.max(var2.reached, var6);
            if (var6 >= 1.0F && ++var2.overdue > 20) {
               this.failedPos = var2.pos;
               this.failedAt = System.currentTimeMillis();
               this.endOperation(
                  var1, Recovered_10.MiningState.INVALIDATED, S.d("E5ss2GSzFKvJavfsj7JRRw6rKb6RmfIlBc65yO0/4o9aj6dAREkNId/TyLirJ1ygs229Bh/Kuog=", -1163850005)
               );
               return false;
            }
         } else {
            zx var10 = var3.bA();
            boolean var7 = (var10 == null ? null : var10.b()) == var2.tool;
            float var8 = var5.a(var3, var1.f, var2.pos);
            if (var7) {
               var2.toolRate = var8;
            }

            var2.state = var7 ? Recovered_10.MiningState.MINING : Recovered_10.MiningState.PAUSED;
            float var9 = var8 * (var2.elapsed + 1);
            var2.reached = Math.max(var2.reached, var9);
            if (var7 && var9 >= 1.0F && ++var2.overdue > 20) {
               this.failedPos = var2.pos;
               this.failedAt = System.currentTimeMillis();
               this.endOperation(
                  var1, Recovered_10.MiningState.INVALIDATED, S.d("FOX046hPWjzQa9vBDKpJOrx38DS25TqBU8hU/roYOAa0Os1GcQHqsc9o9+yAPkhZABZ3jNUoiCU=", 5728250)
               );
               return false;
            }
         }

         var1.f.c(var3.F(), var2.pos, (int)(var2.withTool() * 10.0F) - 1);
         return true;
      }
   }

   private void endOperation(ave var1, Recovered_10.MiningState var2, String var3) {
      Recovered_10.Operation var4 = this.operation;
      this.operation = null;
      this.lastState = var2;
      this.lastReason = var3;
      if (var4 != null) {
         if (var1.f != null && var1.h != null) {
            var1.f.c(var1.h.F(), var4.pos, -1);
            if (var1.h.bi.c != var4.toolSlot) {
               this.savedSlot = -1;
            }
         }
      }
   }

   @SubscribeEvent
   public void onWorldLoad(WorldEvent.Load var1) {
      if (this.operation != null) {
         this.operation = null;
         this.lastState = Recovered_10.MiningState.INVALIDATED;
         this.lastReason = S.d("bGOzjl1B/ZCWN1V+2DaVlWce4ugJ/lQ+ojA=", -384950493);
      }

      this.swapPos = null;
   }

   private void tickSwap(ave var1, cj var2, cq var3) {
      bew var4 = var1.h;
      alz var5 = var1.f.p(var2);
      int var6 = toolSlot(var4, var5.c());
      this.ourSlot = var6;
      if (!var2.equals(this.swapPos)) {
         this.swapPos = var2;
         this.swapFace = var3;
         this.swapProgress = 0.0F;
         this.swapWithTool(var1, var6, new ir(ir.a.a, var2, var3));
      }

      this.swapProgress = this.swapProgress + breakDelta(var1, var5, var2, var6, var4.C) * times(var4);
      var1.j.a(var2, var3);
      if (this.swapProgress >= 1.0F) {
         this.swapWithTool(var1, var6, new ir(ir.a.c, var2, var3));
         afh var7 = var5.c();
         if (var7.t() != arm.a) {
            var1.f.b(2001, var2, afh.f(var5));
            var1.f.g(var2);
         }

         if (var7 instanceof afg) {
            this.lastBedBrokenAt = System.currentTimeMillis();
         }

         this.swapPos = null;
         this.targetBed = null;
      }
   }

   private void swapWithTool(ave var1, int var2, ff<?> var3) {
      bew var4 = var1.h;
      int var5 = var4.bi.c;
      if (var2 >= 0 && var2 <= 8 && var5 != var2) {
         var4.bi.c = var2;
         syncHeldItem(var1);
      }

      var4.bw();
      var1.u().a(var3);
      if (var4.bi.c != var5) {
         var4.bi.c = var5;
         syncHeldItem(var1);
      }
   }

   private boolean ownsRotation() {
      if (!this.enabled.getBoolean()) {
         return false;
      }

      ave var1 = ave.A();
      return this.engaged || var1.h != null && this.aimedTick == var1.h.W;
   }

   public static boolean blocksLeftClick() {
      Recovered_10 var0 = instance;
      return var0 != null && var0.ownsRotation();
   }

   public static boolean blocksRightClick() {
      Recovered_10 var0 = instance;
      return var0 != null && var0.ownsRotation() && !var0.heldUse;
   }

   public static boolean isDigging() {
      Recovered_10 var0 = instance;
      return var0 != null && var0.engaged && !var0.heldUse;
   }

   public static float times(bew var0) {
      Recovered_10 var1 = instance;
      return var1 != null && !Recovered_14.decidesSpeed(var0) ? (float)var1.speed.getDouble(1.0) : Recovered_14.fatigueSpeed(var0);
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         ave var2 = ave.A();
         if (var2.h != null && var2.f != null) {
            if (this.whitelistIn > 0 && --this.whitelistIn == 0) {
               this.noteOwnBeds(var2);
            }

            if (!this.tickOperation(var2)) {
               bew var3 = var2.h;
               if (this.enabled.getBoolean() && !var3.I && var3.bA.e && !var3.bA.d && var2.m == null) {
                  if (this.targetBed != null && (var2.f.d(this.targetBed) || !this.withinReach(this.targetBed, var3))) {
                     if (this.isBed && var2.f.d(this.targetBed)) {
                        this.lastBedBrokenAt = System.currentTimeMillis();
                     }

                     this.targetBed = null;
                  }

                  if (this.targetBed != null && !this.isBed) {
                     cj var4 = this.findTarget(var2);
                     if (var4 != null && var2.f.p(var4).c() instanceof afg) {
                        this.targetBed = null;
                     }
                  }

                  if (this.targetBed == null && System.currentTimeMillis() - this.lastBedBrokenAt >= 500L) {
                     this.targetBed = this.findTarget(var2);
                     this.isBed = this.targetBed != null && var2.f.p(this.targetBed).c() instanceof afg;
                  }

                  if (this.targetBed == null) {
                     this.stop(var2);
                     this.releaseDelay();
                  } else {
                     int var7 = this.blockZapper.getBoolean() ? zapperSlot(var3) : -1;
                     int var5 = var7 >= 0 ? var7 : toolSlot(var3, var2.f.p(this.targetBed).c());
                     this.ourSlot = var5;
                     if (!S.d("NSgdlN2bg3U=", 1286516345).equals(this.mode.getString()) || var7 >= 0) {
                        boolean var6 = this.savedSlot == -1;
                        if (var6) {
                           this.savedSlot = var3.bi.c;
                        }

                        if (!this.isBluetooth() || var6) {
                           var3.bi.c = var5;
                        }
                     }
                  }
               } else {
                  this.stop(var2);
                  this.releaseDelay();
               }
            }
         }
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      ave var2 = ave.A();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.h && this.enabled.getBoolean() && this.targetBed != null) {
         bew var3 = var2.h;
         if (this.isSwap() && this.swapPos != null && this.swapPos.equals(this.targetBed)) {
            alz var4 = var2.f.p(this.targetBed);
            float var5 = breakDelta(var2, var4, this.targetBed, toolSlot(var3, var4.c()), var3.C) * times(var3);
            if (var5 <= 0.0F || 1.0F - this.swapProgress > var5 * 4.0F) {
               return;
            }
         }

         aui var15 = var3.e(1.0F);
         aui var16 = nearestPoint(targetBox(var2, this.targetBed), var15);
         double var6 = var16.a - var15.a;
         double var8 = var16.b - var15.b;
         double var10 = var16.c - var15.c;
         float var12 = RotationManager.get().getSentYaw();
         float var13 = var12 + ns.g((float)Math.toDegrees(Math.atan2(var10, var6)) - 90.0F - var12);
         float var14 = ns.a((float)(-Math.toDegrees(Math.atan2(var8, Math.sqrt(var6 * var6 + var10 * var10)))), -90.0F, 90.0F);
         if (RotationManager.get().aim(this, 1000, var13, var14, S.d("FclUlts35CkkqcO0", -1339685796).equals(this.moveFix.getString()))) {
            this.aimedTick = var3.W;
         }
      }
   }

   public static void afterMouseOver(ave var0) {
      Recovered_10 var1 = instance;
      if (var1 != null) {
         var1.engaged = false;
         bew var2 = var0.h;
         cj var3 = var1.targetBed;
         auh var4 = null;
         if (var1.enabled.getBoolean() && var3 != null && var2 != null && var0.f != null && var0.m == null && RotationManager.get().sentBy(var1)) {
            aui var5 = var2.e(1.0F);
            aui var6 = var5.e(look(RotationManager.get().getSentYaw(), RotationManager.get().getSentPitch(), var1.range.getDouble(4.5)));
            auh var7 = targetBox(var0, var3).a(var5, var6);
            if (var7 != null) {
               var4 = new auh(var7.c, var7.b, var3);
            }
         }

         boolean var8 = var2 != null && var1.blockZapper.getBoolean() && isZapper(var2.bA());
         if (var1.isSwap()
            && !var8
            && var1.enabled.getBoolean()
            && var2 != null
            && var0.f != null
            && var0.m == null
            && var3 != null
            && var3.equals(var1.swapPos)) {
            var1.letGoKeys(var0);
            var1.tickSwap(var0, var3, var1.swapFace);
         } else if (var4 == null) {
            var1.letGoKeys(var0);
         } else if (var1.isBluetooth() && !var8) {
            var1.letGoKeys(var0);
            if (var1.operation == null) {
               var1.startOperation(var0, var3, var4.b);
            }
         } else if (var1.isSwap() && !var8) {
            var1.letGoKeys(var0);
            var1.tickSwap(var0, var3, var4.b);
         } else {
            var1.engaged = true;
            var0.s = var4;
            var0.i = null;
            boolean var9 = var1.blockZapper.getBoolean() && isZapper(var2.bA());
            avb.a(var0.t.ai.i(), !var9);
            avb.a(var0.t.ag.i(), var9);
            var1.heldAttack = !var9;
            var1.heldUse = var9;
         }
      }
   }

   private void letGoKeys(ave var1) {
      if (this.heldAttack) {
         avb.a(var1.t.ai.i(), avh.a(var1.t.ai));
      }

      if (this.heldUse) {
         avb.a(var1.t.ag.i(), avh.a(var1.t.ag));
      }

      this.heldAttack = false;
      this.heldUse = false;
   }

   private void stop(ave var1) {
      this.engaged = false;
      this.letGoKeys(var1);
      if (this.targetBed != null && var1.f != null && var1.h != null) {
         var1.f.c(var1.h.F(), this.targetBed, -1);
      }

      this.targetBed = null;
      this.isBed = false;
      this.swapPos = null;
      this.restoreSlot(var1);
   }

   private static aui look(float var0, float var1, double var2) {
      float var4 = ns.b(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = ns.a(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = -ns.b(-var1 * (float) (Math.PI / 180.0));
      float var7 = ns.a(-var1 * (float) (Math.PI / 180.0));
      return new aui(var5 * var6 * var2, var7 * var2, var4 * var6 * var2);
   }

   private static aug targetBox(ave var0, cj var1) {
      alz var2 = var0.f.p(var1);
      var2.c().a(var0.f, var1);
      aug var3 = var2.c().b(var0.f, var1);
      return var3 != null ? var3 : new aug(var1, var1.a(1, 1, 1));
   }

   private static aui nearestPoint(aug var0, aui var1) {
      return new aui(Math.max(var0.a, Math.min(var1.a, var0.d)), Math.max(var0.b, Math.min(var1.b, var0.e)), Math.max(var0.c, Math.min(var1.c, var0.f)));
   }

   private static boolean isZapper(zx var0) {
      return var0 != null && var0.b() == zy.cC && var0.s() && S.d("BURksbqqrKIbWMuGtq464xiSYvCR1rvG", -496526572).equals(a.a(var0.q()).trim());
   }

   private static int zapperSlot(bew var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         if (isZapper(var0.bi.a(var1))) {
            return var1;
         }
      }

      return -1;
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      String var2 = var1.message.d();
      if (var2.contains(
            S.d("MiaM9I3XmP79mQ8waLBEqt/vbRhYuhmi4BR4dih4bQ/Q7IVbHezPJjb1fKNmK7M9m9k3ishSmMFNESlZbzabWXjEhHGGEvYuS1Ep05w+9WBaJO/lzgV7mx8uPkg=", 568988326)
         )
         || var2.contains(
            S.d(
               "7r87BwBnkmQNaTMFwdCkJ8q1MwhvOxAWGx5m1FA3fVgJdKRlhFqGiPVjjVPMdzecC6m+npTLdMASDkfN8twleGbhMs0tXkt6siMtvO7KmexeTvjiW8V0KOTB1vTipL6xbWw=",
               2082751285
            )
         )) {
         this.waitingForStart = true;
      }
   }

   private void noteOwnBeds(ave var1) {
      this.bedWhitelist.clear();
      int var2 = ns.c(var1.h.s);
      int var3 = ns.c(var1.h.t + var1.h.aS());
      int var4 = ns.c(var1.h.u);

      for (int var5 = var2 - 25; var5 <= var2 + 25; var5++) {
         for (int var6 = var3 - 25; var6 <= var3 + 25; var6++) {
            for (int var7 = var4 - 25; var7 <= var4 + 25; var7++) {
               cj var8 = new cj(var5, var6, var7);
               if (var1.f.p(var8).c() instanceof afg) {
                  this.bedWhitelist.add(var8);
               }
            }
         }
      }
   }

   private cj findTarget(ave var1) {
      bew var2 = var1.h;
      final double var3 = var2.s;
      final double var5 = var2.t + var2.aS();
      final double var7 = var2.u;
      ArrayList var9 = new ArrayList();
      int var10 = ns.c(var3);
      int var11 = ns.c(var5);
      int var12 = ns.c(var7);

      for (int var13 = var10 - 6; var13 <= var10 + 6; var13++) {
         for (int var14 = var11 - 6; var14 <= var11 + 6; var14++) {
            for (int var15 = var12 - 6; var15 <= var12 + 6; var15++) {
               cj var16 = new cj(var13, var14, var15);
               if ((!this.whitelist.getBoolean() || !this.bedWhitelist.contains(var16))
                  && (!var16.equals(this.failedPos) || System.currentTimeMillis() - this.failedAt >= 3000L)
                  && var1.f.p(var16).c() instanceof afg
                  && var16.d(var3, var5, var7) < this.range.getDouble(4.5) * this.range.getDouble(4.5)) {
                  var9.add(var16);
               }
            }
         }
      }

      if (var9.isEmpty()) {
         return null;
      }

      Collections.sort(var9, new Comparator<cj>() {
         public int compare(cj var1, cj var2x) {
            return Double.compare(var1.d(var3, var5, var7), var2x.d(var3, var5, var7));
         }
      });

      for (cj var18 : var9) {
         if (this.surroundings.getBoolean()) {
            cj var19 = this.guardingBlock(var1, var18);
            if (var19 != null) {
               if (this.toolCheck.getBoolean() && !hasProperTool(var2, var1.f.p(var19).c())) {
                  continue;
               }

               return var19;
            }
         }

         return var18;
      }

      return null;
   }

   private cj guardingBlock(final ave var1, cj var2) {
      alz var3 = var1.f.p(var2);
      if (!(var3.c() instanceof afg)) {
         return null;
      }

      ArrayList var4 = new ArrayList();
      afg.a var5 = (afg.a)var3.b(afg.a);
      cq var6 = (cq)var3.b(afg.O);

      for (cj var8 : Arrays.asList(var2, var2.a(var5 == afg.a.a ? var6.d() : var6))) {
         for (cq var10 : Arrays.asList(cq.b, cq.c, cq.f, cq.d, cq.e)) {
            afh var11 = var1.f.p(var8.a(var10)).c();
            if (replaceable(var11)) {
               return null;
            }

            if (!(var11 instanceof afg)) {
               var4.add(var8.a(var10));
            }
         }
      }

      if (var4.isEmpty()) {
         return null;
      }

      bew var14 = var1.h;
      final double var15 = var14.s;
      final double var16 = var14.t + var14.aS();
      final double var12 = var14.u;
      Collections.sort(var4, new Comparator<cj>() {
         public int compare(cj var1x, cj var2x) {
            int var3x = Float.compare(Recovered_10.this.strength(var1, var2x), Recovered_10.this.strength(var1, var1x));
            return var3x != 0 ? var3x : Double.compare(var1x.d(var15, var16, var12), var2x.d(var15, var16, var12));
         }
      });
      return (cj)var4.get(0);
   }

   private static boolean replaceable(afh var0) {
      return !var0.t().j() ? false : !(var0 instanceof ajp) || var0.E() <= 0.125;
   }

   private static boolean hasProperTool(bew var0, afh var1) {
      arm var2 = var1.t();
      if (var2 != arm.f && var2 != arm.g && var2 != arm.e) {
         return true;
      }

      for (int var3 = 0; var3 < 9; var3++) {
         zx var4 = var0.bi.a(var3);
         if (var4 != null && var4.b() instanceof aag) {
            return true;
         }
      }

      return false;
   }

   private float strength(ave var1, cj var2) {
      alz var3 = var1.f.p(var2);
      return breakDelta(var1, var3, var2, toolSlot(var1.h, var3.c()), var1.h.C);
   }

   private static float breakDelta(ave var0, alz var1, cj var2, int var3, boolean var4) {
      afh var5 = var1.c();
      float var6 = var5.g(var0.f, var2);
      return var6 < 0.0F ? 0.0F : digSpeed(var0, var1, var3, var4) / var6 / (canHarvest(var0, var5, var3) ? 30.0F : 100.0F);
   }

   private static boolean canHarvest(ave var0, afh var1, int var2) {
      if (var1.t().l()) {
         return true;
      }

      zx var3 = var0.h.bi.a(var2);
      return var3 != null && var3.b(var1);
   }

   private static float digSpeed(ave var0, alz var1, int var2, boolean var3) {
      bew var4 = var0.h;
      zx var5 = var4.bi.a(var2);
      float var6 = var5 == null ? 1.0F : var5.b().getDigSpeed(var5, var1);
      if (var6 > 1.0F) {
         int var7 = ack.a(aci.r.B, var5);
         if (var7 > 0) {
            var6 += var7 * var7 + 1;
         }
      }

      if (var4.a(pe.e)) {
         var6 *= 1.0F + (var4.b(pe.e).c() + 1) * 0.2F;
      }

      if (var4.a(pe.f)) {
         switch (var4.b(pe.f).c()) {
            case 0:
               var6 *= 0.3F;
               break;
            case 1:
               var6 *= 0.09F;
               break;
            case 2:
               var6 *= 0.0027F;
               break;
            default:
               var6 *= 8.1E-4F;
         }

         var6 *= Recovered_14.fatigueSpeed(var4);
      }

      if (var4.a(arm.h) && !ack.j(var4)) {
         var6 /= 5.0F;
      }

      if (!var3) {
         var6 /= 5.0F;
      }

      return var6;
   }

   private static int toolSlot(bew var0, afh var1) {
      int var2 = var0.bi.c;
      float var3 = toolEfficiency(var0.bi.a(var2), var1);

      for (int var4 = 0; var4 < 9; var4++) {
         zx var5 = var0.bi.a(var4);
         if (var5 != null) {
            float var6 = toolEfficiency(var5, var1);
            if (var6 > var3) {
               var2 = var4;
               var3 = var6;
            }
         }
      }

      return var2;
   }

   private static float toolEfficiency(zx var0, afh var1) {
      if (var0 == null) {
         return 1.0F;
      }

      float var2 = !var0.b(var1) && var0.b() instanceof aag ? 1.0F : var0.a(var1);
      if (var0.b() instanceof za && var2 > 1.0F) {
         int var3 = ack.a(aci.r.B, var0);
         if (var3 > 0) {
            var2 += var3 * var3 + 1;
         }
      }

      return var2;
   }

   private float progress(ave var1) {
      cj var2 = this.targetBed;
      if (var2 != null && var1.c != null) {
         return GameAccess.hittingBlock(var1.c) && var2.equals(GameAccess.currentBlock(var1.c)) ? Math.min(1.0F, GameAccess.blockDamage(var1.c)) : 0.0F;
      } else {
         return 0.0F;
      }
   }

   private boolean withinReach(cj var1, bew var2) {
      double var3 = this.range.getDouble(4.5);
      return var1.d(var2.s, var2.t + var2.aS(), var2.u) < var3 * var3;
   }

   private void restoreSlot(ave var1) {
      if (this.savedSlot != -1) {
         if (var1.h != null && var1.h.bi.c == this.ourSlot) {
            var1.h.bi.c = this.savedSlot;
            syncHeldItem(var1);
         }

         this.savedSlot = -1;
         this.ourSlot = -1;
      }
   }

   private static void syncHeldItem(ave var0) {
      if (var0.h.bi.c != GameAccess.currentPlayerItem(var0.c)) {
         var0.h.bU();
      }

      GameAccess.syncHeldItem(var0.c);
   }

   private void releaseDelay() {
      InboundPackets.Hold var1 = this.delayHold;
      this.delayHold = null;
      if (var1 != null) {
         var1.release();
      }
   }

   private static int themeColour(float var0) {
      Theme.refresh();
      int[] var1 = Theme.stops();
      return 0xFF000000 | Gradient.at(var1, Math.max(0.0F, Math.min(1.0F, var0))) & 16777215;
   }

   @SubscribeEvent
   public void onRenderOverlay(RenderGameOverlayEvent.Post var1) {
      ave var2 = ave.A();
      Recovered_10.Operation var3 = this.operation;
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && var2.h != null
         && (this.targetBed != null || var3 != null)
         && this.showProgress.getBoolean()
         && !var2.t.aC) {
         if (var3 != null) {
            float var6 = Math.min(1.0F, var3.reached);
            ProgressBar.draw(
               var1.resolution,
               S.d("4HC/SnJtlQw538N8vBJPJmYwm4w=", -489406420)
                  + (int)(var6 * 100.0F)
                  + S.d("wWQ=", -1149452844)
                  + (var3.state == Recovered_10.MiningState.PAUSED ? S.d("WZOBO+ONfzi1TQ/1vIk=", 1073194433) : ""),
               var6
            );
         } else if (this.swapPos != null) {
            float var5 = Math.min(1.0F, this.swapProgress);
            ProgressBar.draw(var1.resolution, S.d("UZYFb2ykNSE55CA46ed6jZPakiM=", 2110443688) + (int)(var5 * 100.0F) + S.d("RmY=", -399070105), var5);
         } else {
            float var4 = this.progress(var2);
            ProgressBar.draw(var1.resolution, S.d("h1tTT+Kyqh/+6iO7WD0qHb2XDdw=", 2116286819) + (int)(var4 * 100.0F) + S.d("2kI=", 1400825588), var4);
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      ave var2 = ave.A();
      Recovered_10.Operation var3 = this.operation;
      cj var4 = var3 != null ? var3.pos : this.targetBed;
      if (this.enabled.getBoolean() && var4 != null && var2.f != null && !var2.f.d(var4)) {
         if (this.showTarget.getBoolean()) {
            boolean var5 = var3 != null ? var3.bed : this.isBed;
            boolean var6 = var3 != null || this.engaged || this.swapPos != null;
            int var7 = var6 ? -53200 : themeColour(var3 != null ? var3.withTool() : this.progress(var2));
            float var8 = (var7 >> 16 & 0xFF) / 255.0F;
            float var9 = (var7 >> 8 & 0xFF) / 255.0F;
            float var10 = (var7 & 0xFF) / 255.0F;
            double var11 = var5 ? 0.5625 : 1.0;
            double var13 = var2.af().h;
            double var15 = var2.af().i;
            double var17 = var2.af().j;
            aug var19 = new aug(var4.n() - var13, var4.o() - var15, var4.p() - var17, var4.n() + 1 - var13, var4.o() + var11 - var15, var4.p() + 1 - var17);
            bfl.E();
            bfl.x();
            bfl.f();
            bfl.l();
            bfl.a(770, 771, 1, 0);
            bfl.i();
            bfl.a(false);
            bfl.p();
            bfl.c(var8, var9, var10, 0.25F);
            bfx var20 = bfx.a();
            bfd var21 = var20.c();
            var21.a(7, bms.e);
            double[][] var22 = new double[][]{
               {var19.a, var19.b, var19.c, var19.d, var19.b, var19.c, var19.d, var19.b, var19.f, var19.a, var19.b, var19.f},
               {var19.a, var19.e, var19.c, var19.a, var19.e, var19.f, var19.d, var19.e, var19.f, var19.d, var19.e, var19.c},
               {var19.a, var19.b, var19.c, var19.a, var19.e, var19.c, var19.d, var19.e, var19.c, var19.d, var19.b, var19.c},
               {var19.a, var19.b, var19.f, var19.d, var19.b, var19.f, var19.d, var19.e, var19.f, var19.a, var19.e, var19.f},
               {var19.a, var19.b, var19.c, var19.a, var19.b, var19.f, var19.a, var19.e, var19.f, var19.a, var19.e, var19.c},
               {var19.d, var19.b, var19.c, var19.d, var19.e, var19.c, var19.d, var19.e, var19.f, var19.d, var19.b, var19.f}
            };

            for (double[] var26 : var22) {
               for (byte var27 = 0; var27 < 12; var27 += 3) {
                  var21.b(var26[var27], var26[var27 + 1], var26[var27 + 2]).d();
               }
            }

            var20.b();
            bfl.c(var8, var9, var10, 0.9F);
            GL11.glLineWidth(1.5F);
            bfr.a(var19);
            GL11.glLineWidth(1.0F);
            bfl.o();
            bfl.a(true);
            bfl.j();
            bfl.k();
            bfl.w();
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            bfl.F();
         }
      }
   }

   public enum MiningState {
      IDLE,
      MINING,
      PAUSED,
      COMPLETED,
      INVALIDATED;
   }

   private static final class Operation {
      final cj pos;
      final adm world;
      final int dimension;
      final afh block;
      final zw tool;
      final int toolSlot;
      final boolean bed;
      int elapsed;
      float toolRate;
      float reached;
      int overdue;
      Recovered_10.MiningState state = Recovered_10.MiningState.MINING;

      Operation(cj var1, adm var2, int var3, afh var4, zw var5, int var6, boolean var7) {
         this.pos = var1;
         this.world = var2;
         this.dimension = var3;
         this.block = var4;
         this.tool = var5;
         this.toolSlot = var6;
         this.bed = var7;
      }

      float withTool() {
         return Math.min(1.0F, this.toolRate * (this.elapsed + 1));
      }
   }
}
