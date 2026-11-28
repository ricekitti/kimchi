package com.snowy.z;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.gui.Draw;
import com.snowy.util.GlCache;
import com.snowy.util.Gradient;
import com.snowy.util.Tooltips;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.lwjgl.input.Mouse;

public final class j {
   private static final List<j.TagHitbox> TAG_HITBOXES = new ArrayList<>();
   private static volatile long eventTooltipAt;
   private static final String S = String.valueOf('§');
   private static final String[][] SAMPLE_KEYS = new String[][]{
      {
            com.snowy.auth.S.d("YeWDheZrU8w=", 1455559160),
            S + com.snowy.auth.S.d("ZJbNOA==", -157074887),
            S + com.snowy.auth.S.d("qabcfg==", -746041965),
            S + com.snowy.auth.S.d("YsnH/g==", 1357567847)
      },
      {
            com.snowy.auth.S.d("74PuOXLEzf86xEb8", 1677677377),
            S + com.snowy.auth.S.d("u3Ehni1EbTKBEw==", 910733430) + S + com.snowy.auth.S.d("FXAsmBy4kG/6cAT1RF9WnA==", -1688667999),
            S + com.snowy.auth.S.d("O/p5SeO6YcwK0Q==", 417429087) + S + com.snowy.auth.S.d("48Bw/ZyxN+z2ylhM2w8=", -2087417515),
            S + com.snowy.auth.S.d("C1oUYFXOJVJCPg==", -797369402) + S + com.snowy.auth.S.d("tfoa7T7boAORsi7mAmU=", -569354316)
      },
      {
            com.snowy.auth.S.d("xaxYGw0g9D0=", -802827492),
            S + com.snowy.auth.S.d("qyr4+jWmpYxayA==", 1491134113) + S + com.snowy.auth.S.d("ZeP8CnQV", -755807091),
            S + com.snowy.auth.S.d("C7qqXNxgs5EJV9jOOynwHQ==", -946875761),
            S + com.snowy.auth.S.d("Qvh24PpirR+l6pOG", 175032228)
      },
      {
            com.snowy.auth.S.d("/ql8ZK8xKsk=", 205460912),
            S + com.snowy.auth.S.d("cZ9ghPnG0JGfUg==", 265708943),
            S + com.snowy.auth.S.d("nOfSjdtMCVKvZw==", 837174238),
            S + com.snowy.auth.S.d("C6s+E0vzLTphGA==", -274414496)
      },
      {
            com.snowy.auth.S.d("wNCzDwpi", 1631777997),
            S + com.snowy.auth.S.d("bodtZ5XSfWzSww==", 1068505286),
            S + com.snowy.auth.S.d("sL/7MbtDTj5hdg==", -613001353),
            S + com.snowy.auth.S.d("xG4QUPe0juqSgA==", -1583805681)
      },
      {
            com.snowy.auth.S.d("6ZhfU472eJJLTdisEdBohFOj3lY=", -1784354836),
            S + com.snowy.auth.S.d("i2rILQ==", -1921950347),
            S + com.snowy.auth.S.d("eEdV/JPX", 204343523),
            S + com.snowy.auth.S.d("qmROPQ==", -1979636482)
      },
      {
            com.snowy.auth.S.d("AeU/lO7h/BsveMj7NaY=", -1854544695),
            S + com.snowy.auth.S.d("OglpDOyg", 1219490685),
            S + com.snowy.auth.S.d("FuY6NiC2C4Q=", 1087964701),
            S + com.snowy.auth.S.d("rcfc+A==", 1442252917)
      },
      {
            com.snowy.auth.S.d("52DB+OfH8/Q=", 1027972433),
            S + com.snowy.auth.S.d("HFlWLA==", -1439938578),
            S + com.snowy.auth.S.d("fI+/RQ==", 871365273),
            S + com.snowy.auth.S.d("PNVkIQ==", -1823366796)
      },
      {
            com.snowy.auth.S.d("T7b+sL2kMWXOUVtCxaQ=", 697723969),
            S + com.snowy.auth.S.d("tsMvFbmP", -1510437152),
            S + com.snowy.auth.S.d("OFTEzAphUOI=", 551749255),
            S + com.snowy.auth.S.d("AxFaJv2O", 691057055)
      },
      {
            com.snowy.auth.S.d("Z2eMXxgd4s0=", -1701779443),
            S + com.snowy.auth.S.d("bg0BLAc8", 1595352708),
            S + com.snowy.auth.S.d("5sGIjpDyGrU=", -100800936),
            S + com.snowy.auth.S.d("fdTVrDZr", 726809462)
      },
      {
            com.snowy.auth.S.d("Q4eXKND5", 765673474),
            S + com.snowy.auth.S.d("J+eYXA==", -281831563),
            S + com.snowy.auth.S.d("thcmW9BJ", -840397183),
            S + com.snowy.auth.S.d("5jNEgQ==", 779545800)
      },
      {
            com.snowy.auth.S.d("UCeMCEQKfFJ1/7s8", -1160329298),
            S + com.snowy.auth.S.d("vZYggU5OeN31hOby", 1803208275),
            S + com.snowy.auth.S.d("/oO/hVIJO3KO00ec", 548355966),
            S + com.snowy.auth.S.d("xvP+LfveTTR6tg/ByP2UAw==", 1585331305)
      }
   };

   public static void markEventTooltip() {
      eventTooltipAt = System.currentTimeMillis();
   }

   public static List<j.TagHitbox> getTagHitboxes() {
      return TAG_HITBOXES;
   }

   private j() {
   }

   public static void render(Recovered_3y var0) {
      TAG_HITBOXES.clear();
      if (var0.isOverlayVisible()) {
         String var1 = Recovered_2s.getScreenName();
         if ((var1.isEmpty() || Recovered_2s.isChatScreen()) && var0.getOverlayTicks() >= 5 && !var0.getColumns().isEmpty()) {
            float var2 = var0.getOverlayX();
            float var3 = var0.getOverlayY();
            float var4 = var0.getCornerRadius();
            float var5 = var0.getLineHeight();
            float var6 = var0.getOffsetY();
            float var7 = var0.getTextScale();
            int var8 = var0.getBackground();
            int var9 = var0.getColumnTitleColor();
            float var10 = var0.getEndX();
            float var11 = var0.getEndY();
            List var12 = var0.getCurrentPlayersLock();
            boolean var13;
            synchronized (var12) {
               var13 = !var12.isEmpty();
            }

            panel(var2, var3, var10, var11, var3 + var5 + var6 / 2.0F, var4, var8, var13, var0.getBorderColor(), var0.getBorderWidth(), var0.getBorderStops());
            int[] var14 = var0.getHeaderStops();
            avn var15 = ave.A().k;

            for (Recovered_32 var17 : var0.getColumns()) {
               if (var17.enabled) {
                  float var18 = var17.position;
                  if (!var17.key.equals(com.snowy.auth.S.d("2k47GXgKG2tJQbry", -492152692))) {
                     var18 += (var17.maxWidth - var17.width * var7) / 2.0F;
                  }

                  text2d(var15, var17.header, var18, var3 + var6, var7, var14 == null ? var9 : along(var14, var2, var10, var18), true);
               }
            }

            float var45 = var3 + var5 + 5.0F * var7;
            Map var46 = var0.getOverlayPlayers();
            synchronized (var12) {
               for (String var20 : var12) {
                  Map var21 = (Map)var46.get(var20);
                  if (var21 == null) {
                     var46.remove(var20);
                  } else {
                     boolean var22 = Boolean.TRUE.equals(var21.get(com.snowy.auth.S.d("1VbfZ/aGbk1AsNvv", 953297893)));
                     boolean var23 = Boolean.TRUE.equals(var21.get(com.snowy.auth.S.d("o4Ekej1r3jJFrg==", 753822276)));
                     Object var24 = var21.get(com.snowy.auth.S.d("J7m+uaxtgiyp7XW08nNwQQ==", 18395894));
                     if (var24 instanceof String && Recovered_3y.isSafelisted((String)var24)) {
                        var21.put(com.snowy.auth.S.d("wgrnMSRr6ax4falQcy5MoQ==", -920687443), com.snowy.auth.S.d("50C/8BeI7es=", 65511156));
                     } else {
                        var21.remove(com.snowy.auth.S.d("aIsRxcABFmwKhSjj5Lj9HA==", 986261919));
                     }

                     label261:
                     for (Recovered_32 var26 : var0.getColumns()) {
                        if (var26.enabled) {
                           String var27 = var26.key;
                           float var28 = var26.maxWidth;
                           Object var29 = var21.get(var27);
                           String var30 = String.valueOf(var29);
                           float var31 = var26.position;
                           if (var22) {
                              if (var27.equals(com.snowy.auth.S.d("IUQGrSh/cdMyNmMqv9rbe/PPB+U=", 269323330))) {
                                 var29 = com.snowy.auth.S.d(
                                    "VdShg1YIkcqPg6MMmgWGF8rpb0NCa6UCB6szPQKK3M/8eGfZ6voiBcSSCQvZZfHaD8Azmszxhm79jg73UKcSzC364jyzgs79SqSMEyXPkl09HHca2+MBr4yuGMOxoZD6iczYJ5GoCOnYz1Gx1KJdtjtZuEBFgaNybnwrtQPypIwFyW08d2h0tM3XyYSuToDIGvZ1RYt6+DiUT+9Ww5Li9TWf",
                                    -1891582022
                                 );
                              } else if (!var27.equals(com.snowy.auth.S.d("rYm66GQH343VX9sR", -1118389627))
                                 && !var27.equals(com.snowy.auth.S.d("2JmSpoKBKuQ=", -1713338299))) {
                                 var29 = com.snowy.auth.S.d("olO9M14l", 607868500);
                              } else if (!var0.getTeams().containsKey(var20) && var27.equals(com.snowy.auth.S.d("4xqyS3DmoJL2oPbk", 1680847872))) {
                                 var29 = 268 + var30.replaceAll(com.snowy.auth.S.d("jgxNmA==", 27838406), "");
                              }
                           } else if (var23 && (var29 == null || var30.isEmpty())) {
                              var29 = com.snowy.auth.S.d("PWCUx3he", 373183680);
                           }

                           switch (var27) {
                              case com.snowy.auth.S.d("eI7sgeVaxDaAzYJR", -739226027):
                                 if (var22 && !var0.getTeams().containsKey(var20)) {
                                    var29 = 268 + var30.replaceAll(com.snowy.auth.S.d("9Yqoog==", -130594256), "");
                                 } else {
                                    if (!var23 || var29 != null && !var30.isEmpty() && !var30.equals(com.snowy.auth.S.d("PaNnhU7b", 1517984321))) {
                                       if (var29 == null || var30.isEmpty()) {
                                          var46.remove(var20);
                                          continue;
                                       }

                                       if (var0.isShowTeamColors() && var0.getStatus() == 3) {
                                          Object var52 = var0.isShowTeamPrefix()
                                             ? var21.get(com.snowy.auth.S.d("ACexX7IgJKh5XV7tYe85ABvl809W2V/G2hU=", 1778276093))
                                             : var21.get(com.snowy.auth.S.d("7EoaMQw9QYpGszuWLe/wCztklqE8+jVC6h9Rqa4e", -1421345948));
                                          if (var52 != null) {
                                             var29 = var52;
                                          }
                                       } else if (var0.isShowRank()) {
                                          Object var50 = var21.get(com.snowy.auth.S.d("fFIDrEOc0L8tbbR7hUWxoY7nQBzCdwER+hUfa5vUvM8=", -115626502));
                                          if (var50 != null) {
                                             var29 = var50;
                                          }
                                       } else {
                                          Object var51 = var21.get(com.snowy.auth.S.d("fGg5Y8SSYS9Bw6hJsjZgH2v4ScsL5lDYL5ZZ/n4S0NBDcvnaxcD1NhjU", 1852919224));
                                          if (var51 != null) {
                                             var29 = var51;
                                          }
                                       }

                                       var29 = Recovered_3y.withRealName(String.valueOf(var29), var21);
                                       break;
                                    }

                                    var29 = com.snowy.auth.S.d("0iFxrkrQ", -571951099);
                                 }
                                 break;
                              case com.snowy.auth.S.d("FX/r5lv9Ldw=", 1864426895):
                                 if (!var30.isEmpty()) {
                                    ArrayList var49 = new ArrayList();
                                    ArrayList var53 = new ArrayList();

                                    for (String var37 : var0.getTags()) {
                                       Object var38 = var21.get(var37);
                                       if (var38 != null) {
                                          var49.add(var37);
                                          var53.add(var38.toString());
                                       }
                                    }

                                    if (!var53.isEmpty()) {
                                       float var55 = 0.0F;

                                       for (String var58 : var53) {
                                          var55 += var15.a(var58) * var7;
                                       }

                                       float var57 = var31 + (var28 - var55) / 2.0F;
                                       int var59 = 0;

                                       while (true) {
                                          if (var59 >= var53.size()) {
                                             continue label261;
                                          }

                                          String var39 = (String)var53.get(var59);
                                          float var40 = var15.a(var39) * var7;
                                          text2d(var15, var39, var57, var45, var7, -1, true);
                                          Object var41 = var21.get(Recovered_3i.key((String)var49.get(var59)));
                                          if (var41 != null) {
                                             TAG_HITBOXES.add(new j.TagHitbox(var57, var45, var40, var15.a * var7, var41.toString()));
                                          }

                                          var57 += var40;
                                          var59++;
                                       }
                                    }

                                    var29 = var22 ? com.snowy.auth.S.d("AcUfYDUPSSc9k92B", -939011431) : null;
                                 }
                                 break;
                              case com.snowy.auth.S.d("xyseYxLLENA=", 65534449):
                                 if (var29 == null || var30.isEmpty()) {
                                    var29 = com.snowy.auth.S.d("dK1RRqZd", -549975270);
                                 }
                                 break;
                              case com.snowy.auth.S.d("DlZkwNUchz9o4fguqdhdg6Oo630=", -1566000742):
                                 String var34 = var29 != null ? var29.toString() : null;
                                 jy var35 = var34 != null ? Recovered_3d.get(var34) : null;
                                 if (var35 == null) {
                                    var35 = Recovered_3d.getDefaultHead();
                                 }

                                 if (var35 != null) {
                                    float var36 = var0.getHeadsSize();
                                    image(var35, var31 + (var28 - var36) / 2.0F, var45, var36, var36);
                                 }
                                 continue;
                           }

                           String var47 = var29 != null ? var29.toString() : "";
                           float var48 = var15.a(var47) * var7;
                           if (!var27.equals(com.snowy.auth.S.d("33AkU0boQs7hMxsT", -915505360))) {
                              var31 += (var28 - var48) / 2.0F;
                           }

                           text2d(var15, var47, var31, var45, var7, -1, true);
                        }
                     }

                     var45 += var5;
                  }
               }
            }

            drawTagTooltip();
         }
      }
   }

   private static void drawTagTooltip() {
      ave var0 = ave.A();
      if (var0.m != null && !TAG_HITBOXES.isEmpty()) {
         if (System.currentTimeMillis() - eventTooltipAt >= 500L) {
            avr var1 = new avr(var0);
            int var2 = Mouse.getX() * var1.a() / Math.max(1, var0.d);
            int var3 = var1.b() - Mouse.getY() * var1.b() / Math.max(1, var0.e) - 1;

            for (j.TagHitbox var5 : TAG_HITBOXES) {
               if (var2 >= var5.x && var2 < var5.x + var5.width && var3 >= var5.y && var3 < var5.y + var5.height) {
                  ArrayList var6 = new ArrayList<>(Arrays.asList(var5.info.split(com.snowy.auth.S.d("T/A=", -1435027541))));
                  Tooltips.draw(var6, var2, var3, var1.a(), var1.b(), 260, var0.k);
                  bfl.f();
                  bfl.w();
                  bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
                  return;
               }
            }
         }
      }
   }

   private static void panel(float var0, float var1, float var2, float var3, float var4, float var5, int var6, boolean var7, int var8, float var9, int[] var10) {
      float var11 = (var6 >>> 24) / 255.0F;
      boolean var12 = var9 > 0.0F;
      if (Snowy.instance.getGuiConfig().glow()) {
         float var13 = var2 - var0;
         float var14 = var3 - var1;
         if (var11 > 0.0F) {
            Draw.glow(var0, var1, var13, var14, var5, 12.0F, Math.round(112.0F * var11) << 24, null);
         }
      }

      roundedRect(var0, var1, var2, var3, var5, var6);
      roundedRect(var0, var1, var2, var4, var5, var6);
      if (var7) {
         rect(var0, var1 + var5, var2, var4, var6);
      }

      int var15 = Math.round(34.0F * var11);
      if (var10 != null && var12 && var15 > 0) {
         gradientFill(
            roundedPoints(var0, var1, var2, var3, Math.min(var5, Math.min((var2 - var0) / 2.0F, (var3 - var1) / 2.0F))), var10, var0, var1, var2, var3, var15
         );
      }

      int var16 = Math.round(22.0F * var11);
      if (Snowy.instance.getGuiConfig().glow() && var16 > 0) {
         Draw.roundVertical(var0, var1, var2 - var0, (var3 - var1) * 0.5F, var5, var16 << 24 | 16777215, 16777215);
      }

      if (var12) {
         if (var10 != null) {
            gradientOutline(var0, var1, var2, var3, var5, var9, var10);
         } else {
            roundedOutline(var0, var1, var2, var3, var5, var9, var8);
         }
      }
   }

   private static int along(int[] var0, float var1, float var2, float var3) {
      return Gradient.at(var0, var2 > var1 ? (var3 - var1) / (var2 - var1) : 0.0F);
   }

   private static int gradientAt(int[] var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      int var8 = Gradient.at(var0, Gradient.along(var1, var2, var3, var4, var5, var6));
      return var8 & 16777215 | var7 << 24;
   }

   private static void colourVertex(bfd var0, float var1, float var2, int var3) {
      var0.b(var1, var2, 0.0).a((var3 >> 16 & 0xFF) / 255.0F, (var3 >> 8 & 0xFF) / 255.0F, (var3 & 0xFF) / 255.0F, (var3 >>> 24) / 255.0F).d();
   }

   private static void gradientFill(List<float[]> var0, int[] var1, float var2, float var3, float var4, float var5, int var6) {
      if (var0.size() >= 3) {
         float var7 = 0.0F;
         float var8 = 0.0F;

         for (float[] var10 : var0) {
            var7 += var10[0];
            var8 += var10[1];
         }

         var7 /= var0.size();
         var8 /= var0.size();
         boolean var16 = beginFlat(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.j(7425);
         bfx var17 = bfx.a();
         bfd var11 = var17.c();
         var11.a(6, bms.f);
         colourVertex(var11, var7, var8, gradientAt(var1, var2, var3, var4, var5, var7, var8, var6));

         for (float[] var13 : var0) {
            colourVertex(var11, var13[0], var13[1], gradientAt(var1, var2, var3, var4, var5, var13[0], var13[1], var6));
         }

         colourVertex(
            var11,
            ((float[])var0.get(0))[0],
            ((float[])var0.get(0))[1],
            gradientAt(var1, var2, var3, var4, var5, ((float[])var0.get(0))[0], ((float[])var0.get(0))[1], var6)
         );
         var17.b();
         bfl.j(7424);
         endFlat(var16);
      }
   }

   private static void gradientOutline(float var0, float var1, float var2, float var3, float var4, float var5, int[] var6) {
      float var7 = Math.max(0.0F, Math.min(var4, Math.min((var2 - var0) / 2.0F, (var3 - var1) / 2.0F)));
      float var8 = Math.min(var5, Math.min((var2 - var0) / 2.0F, (var3 - var1) / 2.0F));
      List var9 = roundedPoints(var0, var1, var2, var3, var7);
      List var10 = roundedPoints(var0 + var8, var1 + var8, var2 - var8, var3 - var8, Math.max(0.0F, var7 - var8));
      boolean var11 = beginFlat(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.j(7425);
      bfx var12 = bfx.a();
      bfd var13 = var12.c();
      var13.a(5, bms.f);

      for (int var14 = 0; var14 <= var9.size(); var14++) {
         float[] var15 = (float[])var9.get(var14 % var9.size());
         float[] var16 = (float[])var10.get(var14 % var10.size());
         colourVertex(var13, var15[0], var15[1], gradientAt(var6, var0, var1, var2, var3, var15[0], var15[1], 255));
         colourVertex(var13, var16[0], var16[1], gradientAt(var6, var0, var1, var2, var3, var16[0], var16[1], 255));
      }

      var12.b();
      bfl.j(7424);
      endFlat(var11);
   }

   public static float[] renderPreview(Recovered_1w var0) {
      avn var1 = ave.A().k;
      float var2 = var0.getFontSize() / var1.a;
      float var3 = 3.0F * var2;
      float var4 = var1.a * var2 + var3;
      float var5 = (var1.a - var2) * var2;
      float var6 = var0.getOverlayX();
      float var7 = var0.getOverlayY();
      byte var8 = 3;
      ArrayList var9 = new ArrayList();
      ArrayList var10 = new ArrayList();
      ArrayList var11 = new ArrayList();
      float var12 = var6 + 5.0F * var2;

      for (r.ColumnDef var14 : r.COLUMNS) {
         if (var0.isColumnEnabled(var14.display)) {
            float var15 = var1.a(var14.header) * var2;
            if (var14.key.equals(com.snowy.auth.S.d("nI51z+XwfBblPn35dQ7xj9Qb87g=", 1257767369))) {
               var15 = Math.max(var15, var5 * var2);
            }

            String[] var16 = sample(var14.key);

            for (int var17 = 0; var16 != null && var17 < var8; var17++) {
               var15 = Math.max(var15, var1.a(var16[var17]) * var2);
            }

            var9.add(var14);
            var10.add(var12);
            var11.add(var15);
            var12 += var15 + 5.0F * var2;
         }
      }

      float var25 = var12;
      float var26 = var7 + var4 + var8 * var4 + 5.0F * var2;
      panel(
         var6,
         var7,
         var25,
         var26,
         var7 + var4 + var3 / 2.0F,
         var0.getCornerRadius(),
         var0.getBackgroundColor(),
         true,
         var0.getBorderColor(),
         var0.getBorderWidth(),
         var0.getBorderStops()
      );
      int var27 = var0.getHeaderColor();
      int[] var28 = var0.getHeaderStops();

      for (int var29 = 0; var29 < var9.size(); var29++) {
         r.ColumnDef var18 = (r.ColumnDef)var9.get(var29);
         float var19 = (Float)var10.get(var29);
         if (!var18.key.equals(com.snowy.auth.S.d("kLUB73uRugLJ0S1x", 949576570))) {
            var19 += (var11.get(var29) - var1.a(var18.header) * var2) / 2.0F;
         }

         text2d(var1, var18.header, var19, var7 + var3, var2, var28 == null ? var27 : along(var28, var6, var25, var19), true);
      }

      float var30 = var7 + var4 + 5.0F * var2;
      jy var31 = Recovered_3d.getDefaultHead();

      for (int var32 = 0; var32 < var8; var32++) {
         for (int var20 = 0; var20 < var9.size(); var20++) {
            r.ColumnDef var21 = (r.ColumnDef)var9.get(var20);
            float var22 = (Float)var10.get(var20);
            if (var21.key.equals(com.snowy.auth.S.d("gTAdo3KuiEOiKY/fg30LnIqxhlY=", -1306550355))) {
               if (var31 != null) {
                  image(var31, var22 + ((Float)var11.get(var20) - var5) / 2.0F, var30, var5, var5);
               }
            } else {
               String[] var23 = sample(var21.key);
               String var24 = var23 != null ? var23[var32] : "";
               if (!var21.key.equals(com.snowy.auth.S.d("klsG+SQ4ljoym5MT", 107511519))) {
                  var22 += (var11.get(var20) - var1.a(var24) * var2) / 2.0F;
               }

               text2d(var1, var24, var22, var30, var2, -1, true);
            }
         }

         var30 += var4;
      }

      return new float[]{var6, var7, var25, var26};
   }

   private static String[] sample(String var0) {
      for (String[] var4 : SAMPLE_KEYS) {
         if (var4[0].equals(var0)) {
            return new String[]{var4[1], var4[2], var4[3]};
         }
      }

      return null;
   }

   private static void text2d(avn var0, String var1, float var2, float var3, float var4, int var5, boolean var6) {
      bfl.E();
      bfl.b(var2, var3, 0.0F);
      bfl.a(var4, var4, 1.0F);
      if (var6) {
         var0.a(var1, 0.0F, 0.0F, var5);
      } else {
         var0.a(var1, 0, 0, var5);
      }

      bfl.F();
   }

   private static void image(jy var0, float var1, float var2, float var3, float var4) {
      ave.A().P().a(var0);
      bfl.l();
      bfl.a(770, 771, 1, 0);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfx var5 = bfx.a();
      bfd var6 = var5.c();
      var6.a(7, bms.g);
      var6.b(var1, var2 + var4, 0.0).a(0.0, 1.0).d();
      var6.b(var1 + var3, var2 + var4, 0.0).a(1.0, 1.0).d();
      var6.b(var1 + var3, var2, 0.0).a(1.0, 0.0).d();
      var6.b(var1, var2, 0.0).a(0.0, 0.0).d();
      var5.b();
      bfl.k();
   }

   private static void rect(float var0, float var1, float var2, float var3, int var4) {
      drawFilledPolygon(rectPoints(var0, var1, var2, var3), var4);
   }

   private static void roundedRect(float var0, float var1, float var2, float var3, float var4, int var5) {
      float var6 = Math.min(var4, Math.min((var2 - var0) / 2.0F, (var3 - var1) / 2.0F));
      if (var6 <= 0.0F) {
         rect(var0, var1, var2, var3, var5);
      } else {
         drawFilledPolygon(roundedPoints(var0, var1, var2, var3, var6), var5);
      }
   }

   private static void roundedOutline(float var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = Math.max(0.0F, Math.min(var4, Math.min((var2 - var0) / 2.0F, (var3 - var1) / 2.0F)));
      float var8 = Math.min(var5, Math.min((var2 - var0) / 2.0F, (var3 - var1) / 2.0F));
      List var9 = roundedPoints(var0, var1, var2, var3, var7);
      List var10 = roundedPoints(var0 + var8, var1 + var8, var2 - var8, var3 - var8, Math.max(0.0F, var7 - var8));
      float var11 = (var6 >> 24 & 0xFF) / 255.0F;
      float var12 = (var6 >> 16 & 0xFF) / 255.0F;
      float var13 = (var6 >> 8 & 0xFF) / 255.0F;
      float var14 = (var6 & 0xFF) / 255.0F;
      boolean var15 = beginFlat(var12, var13, var14, var11);
      bfx var16 = bfx.a();
      bfd var17 = var16.c();
      var17.a(5, bms.e);

      for (int var18 = 0; var18 <= var9.size(); var18++) {
         float[] var19 = (float[])var9.get(var18 % var9.size());
         float[] var20 = (float[])var10.get(var18 % var10.size());
         var17.b(var19[0], var19[1], 0.0).d();
         var17.b(var20[0], var20[1], 0.0).d();
      }

      var16.b();
      endFlat(var15);
   }

   private static List<float[]> roundedPoints(float var0, float var1, float var2, float var3, float var4) {
      byte var5 = 8;
      ArrayList var6 = new ArrayList();
      addArc(var6, var0 + var4, var1 + var4, var4, 180.0F, 270.0F, var5);
      addArc(var6, var2 - var4, var1 + var4, var4, 270.0F, 360.0F, var5);
      addArc(var6, var2 - var4, var3 - var4, var4, 0.0F, 90.0F, var5);
      addArc(var6, var0 + var4, var3 - var4, var4, 90.0F, 180.0F, var5);
      return var6;
   }

   private static boolean beginFlat(float var0, float var1, float var2, float var3) {
      boolean var4 = GlCache.cull();
      bfl.p();
      bfl.l();
      bfl.x();
      bfl.c();
      bfl.a(770, 771, 1, 0);
      bfl.c(var0, var1, var2, var3);
      return var4;
   }

   private static void endFlat(boolean var0) {
      bfl.d();
      bfl.w();
      bfl.k();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      if (var0) {
         bfl.o();
      }
   }

   private static List<float[]> rectPoints(float var0, float var1, float var2, float var3) {
      ArrayList var4 = new ArrayList();
      var4.add(new float[]{var0, var1});
      var4.add(new float[]{var2, var1});
      var4.add(new float[]{var2, var3});
      var4.add(new float[]{var0, var3});
      return var4;
   }

   private static void addArc(List<float[]> var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      for (int var7 = 0; var7 <= var6; var7++) {
         float var8 = var4 + (var5 - var4) * var7 / var6;
         double var9 = Math.toRadians(var8);
         var0.add(new float[]{(float)(var1 + var3 * Math.cos(var9)), (float)(var2 + var3 * Math.sin(var9))});
      }
   }

   private static void drawFilledPolygon(List<float[]> var0, int var1) {
      if (var0.size() >= 3) {
         float var2 = (var1 >> 24 & 0xFF) / 255.0F;
         float var3 = (var1 >> 16 & 0xFF) / 255.0F;
         float var4 = (var1 >> 8 & 0xFF) / 255.0F;
         float var5 = (var1 & 0xFF) / 255.0F;
         float var6 = 0.0F;
         float var7 = 0.0F;

         for (float[] var9 : var0) {
            var6 += var9[0];
            var7 += var9[1];
         }

         var6 /= var0.size();
         var7 /= var0.size();
         boolean var15 = beginFlat(var3, var4, var5, var2);
         bfx var16 = bfx.a();
         bfd var10 = var16.c();
         var10.a(6, bms.e);
         var10.b(var6, var7, 0.0).d();

         for (float[] var12 : var0) {
            var10.b(var12[0], var12[1], 0.0).d();
         }

         var10.b(((float[])var0.get(0))[0], ((float[])var0.get(0))[1], 0.0).d();
         var16.b();
         endFlat(var15);
      }
   }

   public static final class TagHitbox {
      public final float x;
      public final float y;
      public final float width;
      public final float height;
      public final String info;

      TagHitbox(float var1, float var2, float var3, float var4, String var5) {
         this.x = var1;
         this.y = var2;
         this.width = var3;
         this.height = var4;
         this.info = var5;
      }
   }
}
