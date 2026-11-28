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
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_22168528;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_43718703;
import net.minecraft.unmapped.C_90362304;
import net.minecraft.unmapped.C_93396801;
import net.minecraft.unmapped.C_96603444;
import org.lwjgl.input.Mouse;

public final class h {
   private static final List<h.TagHitbox> TAG_HITBOXES = new ArrayList<>();
   private static volatile long eventTooltipAt;
   private static final String S = String.valueOf('§');
   private static final String[][] SAMPLE_KEYS = new String[][]{
      {
            com.snowy.auth.S.d("DRZB/63CxLs=", -93046122),
            S + com.snowy.auth.S.d("p9D15g==", -1879652460),
            S + com.snowy.auth.S.d("+GCS9Q==", 614140533),
            S + com.snowy.auth.S.d("KqyzkQ==", 437710218)
      },
      {
            com.snowy.auth.S.d("KzY5PFghS7wRHnEX", -1378654111),
            S + com.snowy.auth.S.d("g4kujMGzJN26TQ==", -1950694000) + S + com.snowy.auth.S.d("WjL6RiJ93Ea0Urgel9fSOw==", -1481426564),
            S + com.snowy.auth.S.d("BGGX0XwUzHh32w==", 991752127) + S + com.snowy.auth.S.d("imCBAtmwQaz4HcEn/J4=", -1639959833),
            S + com.snowy.auth.S.d("9ohr+6ByxN643A==", 1369754769) + S + com.snowy.auth.S.d("Ba8mdrikm22qlVIOKjg=", 1801571891)
      },
      {
            com.snowy.auth.S.d("oJ4fp8rnEXw=", -749741498),
            S + com.snowy.auth.S.d("Zcpr3U5/cBvhtg==", 275192702) + S + com.snowy.auth.S.d("RXGevUV2", 68883932),
            S + com.snowy.auth.S.d("wI0iCn1NkZd/8BuTuLUaSg==", 616219788),
            S + com.snowy.auth.S.d("WW7Y0IAru35OpAKK", -730770731)
      },
      {
            com.snowy.auth.S.d("arYuZ8mX5wc=", -103577958),
            S + com.snowy.auth.S.d("wjG6SikuArX8tw==", -1272503709),
            S + com.snowy.auth.S.d("0dnkg0BiiVhAow==", 1744061634),
            S + com.snowy.auth.S.d("/6jeQWXPiBGoMA==", 603990447)
      },
      {
            com.snowy.auth.S.d("CTJ3FNVr", -1050170582),
            S + com.snowy.auth.S.d("tObolInlwgdf4g==", 2110423128),
            S + com.snowy.auth.S.d("7WlmEqTYAX2BVw==", 1584511828),
            S + com.snowy.auth.S.d("YUdPvZK1LaROuQ==", -1321915557)
      },
      {
            com.snowy.auth.S.d("yNPPenn4bD7WbkM6A7+jwkvIq+M=", 710513729),
            S + com.snowy.auth.S.d("mpncTQ==", -1604200958),
            S + com.snowy.auth.S.d("g4HMV39q", -132518576),
            S + com.snowy.auth.S.d("AglU0g==", 1938741654)
      },
      {
            com.snowy.auth.S.d("ERc6CE+6nUSmfQJmLGE=", 1456216313),
            S + com.snowy.auth.S.d("o95+f9Ro", 1185760724),
            S + com.snowy.auth.S.d("o8ToS6hnLyo=", 994282708),
            S + com.snowy.auth.S.d("xttPGw==", 1638612873)
      },
      {
            com.snowy.auth.S.d("+w/VFtv/NeU=", 1327820435),
            S + com.snowy.auth.S.d("qiPp1g==", 1811054523),
            S + com.snowy.auth.S.d("urIUjA==", 1094193617),
            S + com.snowy.auth.S.d("lKDdog==", 1349408062)
      },
      {
            com.snowy.auth.S.d("L3lncmM9c8gDXdtmREw=", -911263517),
            S + com.snowy.auth.S.d("286aDyKf", -1105325129),
            S + com.snowy.auth.S.d("D7C3ptLYHZc=", -419112174),
            S + com.snowy.auth.S.d("QPZ1ZSFU", 124167760)
      },
      {
            com.snowy.auth.S.d("PJv7GkG3WKs=", 221002986),
            S + com.snowy.auth.S.d("C2q7LyCn", -49358419),
            S + com.snowy.auth.S.d("KxUfhc4mF44=", -1353786500),
            S + com.snowy.auth.S.d("yneK7zV4", 1212755938)
      },
      {
            com.snowy.auth.S.d("uKcKIfpy", -1628825148),
            S + com.snowy.auth.S.d("HIhDFQ==", -1366326662),
            S + com.snowy.auth.S.d("IbItL0cp", -1302505577),
            S + com.snowy.auth.S.d("OvmhDw==", -679958062)
      },
      {
            com.snowy.auth.S.d("+jJoq2XSOE6L1SXT", 68332484),
            S + com.snowy.auth.S.d("xkk8RN2cLhBzavgh", -365975989),
            S + com.snowy.auth.S.d("EAb13R5jVoww9obj", 2043967308),
            S + com.snowy.auth.S.d("3trxPU0/bcv8IInxiiNDaw==", 35368749)
      }
   };

   public static void markEventTooltip() {
      eventTooltipAt = System.currentTimeMillis();
   }

   public static List<h.TagHitbox> getTagHitboxes() {
      return TAG_HITBOXES;
   }

   private h() {
   }

   public static void render(Recovered_41 var0) {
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
            C_23014920 var15 = Minecraft.m_20213497().f_21497584;

            for (Recovered_33 var17 : var0.getColumns()) {
               if (var17.enabled) {
                  float var18 = var17.position;
                  if (!var17.key.equals(com.snowy.auth.S.d("tN4Ob2rdTBTCzmn1", 729100511))) {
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
                     boolean var22 = Boolean.TRUE.equals(var21.get(com.snowy.auth.S.d("bo8Macpf4xLkooGh", -936968705)));
                     boolean var23 = Boolean.TRUE.equals(var21.get(com.snowy.auth.S.d("4jrSIKwxEuZAtg==", -187642708)));
                     Object var24 = var21.get(com.snowy.auth.S.d("ckfRdB5tLdOyRv5VAzuqrw==", -1434437342));
                     if (var24 instanceof String && Recovered_41.isSafelisted((String)var24)) {
                        var21.put(com.snowy.auth.S.d("nZ9M3yrMu5c14qfbfYhRGQ==", 29525182), com.snowy.auth.S.d("uEdbqvDzm+Y=", -1612928021));
                     } else {
                        var21.remove(com.snowy.auth.S.d("zFUPMUcAT6r4iTsj+mXHTA==", 304562588));
                     }

                     label261:
                     for (Recovered_33 var26 : var0.getColumns()) {
                        if (var26.enabled) {
                           String var27 = var26.key;
                           float var28 = var26.maxWidth;
                           Object var29 = var21.get(var27);
                           String var30 = String.valueOf(var29);
                           float var31 = var26.position;
                           if (var22) {
                              if (var27.equals(com.snowy.auth.S.d("US1LN6WVzNJjFycPL6E8Zy5/uYs=", -1898519023))) {
                                 var29 = com.snowy.auth.S.d(
                                    "UVJG5Eznkl1fuVKyUXp5u3nopLF1Hhrr2LKO7FZAhzU1z7BFgvITjnpUCW3pL4GtWT2ZKu5dBD78VP9mmstLfB3sSiFMFVSTff5O/E3Xz3n1qCP5hggzxeE8Hm22Wkru8NErTxteWiR/jCRykLW7maarhCMu/HioAJffy7S6819DIRoz2TTOazXf9jBpAiUq6ATWvQmn8aEKRM1EAWPQzAuL",
                                    344298462
                                 );
                              } else if (!var27.equals(com.snowy.auth.S.d("dwYFe6hOqdcPWp4x", -433571393))
                                 && !var27.equals(com.snowy.auth.S.d("fNR4z+BtUUg=", 1708402648))) {
                                 var29 = com.snowy.auth.S.d("2bMPXZ1C", -1492406941);
                              } else if (!var0.getTeams().containsKey(var20) && var27.equals(com.snowy.auth.S.d("9buoBhczXVsZhGdS", -952112319))) {
                                 var29 = 268 + var30.replaceAll(com.snowy.auth.S.d("kh4yGw==", -1494127991), "");
                              }
                           } else if (var23 && (var29 == null || var30.isEmpty())) {
                              var29 = com.snowy.auth.S.d("tU79HEu0", -937038857);
                           }

                           switch (var27) {
                              case com.snowy.auth.S.d("bXsOy1XZIFGfvLuE", 200779201):
                                 if (var22 && !var0.getTeams().containsKey(var20)) {
                                    var29 = 268 + var30.replaceAll(com.snowy.auth.S.d("Toa4mg==", 1140186595), "");
                                 } else {
                                    if (!var23 || var29 != null && !var30.isEmpty() && !var30.equals(com.snowy.auth.S.d("hblgt5/7", 1866172801))) {
                                       if (var29 == null || var30.isEmpty()) {
                                          var46.remove(var20);
                                          continue;
                                       }

                                       if (var0.isShowTeamColors() && var0.getStatus() == 3) {
                                          Object var52 = var0.isShowTeamPrefix()
                                             ? var21.get(com.snowy.auth.S.d("3ubyVNl9nJaSQTLV1VG0q+JWnVx96rk5Ryo=", -1991562633))
                                             : var21.get(com.snowy.auth.S.d("yflbmgHQ5styxYv5l659TmlUp8NV1m5VhikNVNtq", -518600670));
                                          if (var52 != null) {
                                             var29 = var52;
                                          }
                                       } else if (var0.isShowRank()) {
                                          Object var50 = var21.get(com.snowy.auth.S.d("bDlIb4fnAlZSamfMlYVMiwcpTLVlC+M2D6kzR8YtIHw=", -1374622061));
                                          if (var50 != null) {
                                             var29 = var50;
                                          }
                                       } else {
                                          Object var51 = var21.get(com.snowy.auth.S.d("0dZGjdwmbwjQJ2yMkYpsszMpqxFcogclxWr38HVNzbeO3myky5iTrCkH", 1250583927));
                                          if (var51 != null) {
                                             var29 = var51;
                                          }
                                       }

                                       var29 = Recovered_41.withRealName(String.valueOf(var29), var21);
                                       break;
                                    }

                                    var29 = com.snowy.auth.S.d("+eFxrLNL", -217728742);
                                 }
                                 break;
                              case com.snowy.auth.S.d("xeroUOiY1Uw=", 2128572235):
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
                                          var55 += var15.m_09235706(var58) * var7;
                                       }

                                       float var57 = var31 + (var28 - var55) / 2.0F;
                                       int var59 = 0;

                                       while (true) {
                                          if (var59 >= var53.size()) {
                                             continue label261;
                                          }

                                          String var39 = (String)var53.get(var59);
                                          float var40 = var15.m_09235706(var39) * var7;
                                          text2d(var15, var39, var57, var45, var7, -1, true);
                                          Object var41 = var21.get(Recovered_3h.key((String)var49.get(var59)));
                                          if (var41 != null) {
                                             TAG_HITBOXES.add(new h.TagHitbox(var57, var45, var40, var15.f_30706543 * var7, var41.toString()));
                                          }

                                          var57 += var40;
                                          var59++;
                                       }
                                    }

                                    var29 = var22 ? com.snowy.auth.S.d("HTXmX/mJQ8BsnpC0", 64496313) : null;
                                 }
                                 break;
                              case com.snowy.auth.S.d("kAPIn0cgRuI=", 603762389):
                                 if (var29 == null || var30.isEmpty()) {
                                    var29 = com.snowy.auth.S.d("STB51aC7", 1625705291);
                                 }
                                 break;
                              case com.snowy.auth.S.d("MS/PU0UvafjVSm59jw8CGWDqrdg=", 1398576007):
                                 String var34 = var29 != null ? var29.toString() : null;
                                 C_22168528 var35 = var34 != null ? Recovered_3d.get(var34) : null;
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
                           float var48 = var15.m_09235706(var47) * var7;
                           if (!var27.equals(com.snowy.auth.S.d("fZSvx6yzEhxF6qmR", -924499812))) {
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
      Minecraft var0 = Minecraft.m_20213497();
      if (var0.f_70816363 != null && !TAG_HITBOXES.isEmpty()) {
         if (System.currentTimeMillis() - eventTooltipAt >= 500L) {
            C_43718703 var1 = new C_43718703(var0);
            int var2 = Mouse.getX() * var1.m_39119333() / Math.max(1, var0.f_31800787);
            int var3 = var1.m_16103615() - Mouse.getY() * var1.m_16103615() / Math.max(1, var0.f_74192110) - 1;

            for (h.TagHitbox var5 : TAG_HITBOXES) {
               if (var2 >= var5.x && var2 < var5.x + var5.width && var3 >= var5.y && var3 < var5.y + var5.height) {
                  ArrayList var6 = new ArrayList<>(Arrays.asList(var5.info.split(com.snowy.auth.S.d("Md8=", -433067873))));
                  Tooltips.draw(var6, var2, var3, var1.m_39119333(), var1.m_16103615(), 260, var0.f_21497584);
                  C_37925375.m_04437956();
                  C_37925375.m_33736929();
                  C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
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

   private static void colourVertex(C_93396801 var0, float var1, float var2, int var3) {
      var0.m_07150154(var1, var2, 0.0)
         .m_01677209((var3 >> 16 & 0xFF) / 255.0F, (var3 >> 8 & 0xFF) / 255.0F, (var3 & 0xFF) / 255.0F, (var3 >>> 24) / 255.0F)
         .m_27858740();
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
         C_37925375.m_10475227(7425);
         C_96603444 var17 = C_96603444.m_23865043();
         C_93396801 var11 = var17.m_74061400();
         var11.m_90389466(6, C_90362304.f_58409821);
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
         var17.m_70070273();
         C_37925375.m_10475227(7424);
         endFlat(var16);
      }
   }

   private static void gradientOutline(float var0, float var1, float var2, float var3, float var4, float var5, int[] var6) {
      float var7 = Math.max(0.0F, Math.min(var4, Math.min((var2 - var0) / 2.0F, (var3 - var1) / 2.0F)));
      float var8 = Math.min(var5, Math.min((var2 - var0) / 2.0F, (var3 - var1) / 2.0F));
      List var9 = roundedPoints(var0, var1, var2, var3, var7);
      List var10 = roundedPoints(var0 + var8, var1 + var8, var2 - var8, var3 - var8, Math.max(0.0F, var7 - var8));
      boolean var11 = beginFlat(1.0F, 1.0F, 1.0F, 1.0F);
      C_37925375.m_10475227(7425);
      C_96603444 var12 = C_96603444.m_23865043();
      C_93396801 var13 = var12.m_74061400();
      var13.m_90389466(5, C_90362304.f_58409821);

      for (int var14 = 0; var14 <= var9.size(); var14++) {
         float[] var15 = (float[])var9.get(var14 % var9.size());
         float[] var16 = (float[])var10.get(var14 % var10.size());
         colourVertex(var13, var15[0], var15[1], gradientAt(var6, var0, var1, var2, var3, var15[0], var15[1], 255));
         colourVertex(var13, var16[0], var16[1], gradientAt(var6, var0, var1, var2, var3, var16[0], var16[1], 255));
      }

      var12.m_70070273();
      C_37925375.m_10475227(7424);
      endFlat(var11);
   }

   public static float[] renderPreview(Recovered_1w var0) {
      C_23014920 var1 = Minecraft.m_20213497().f_21497584;
      float var2 = var0.getFontSize() / var1.f_30706543;
      float var3 = 3.0F * var2;
      float var4 = var1.f_30706543 * var2 + var3;
      float var5 = (var1.f_30706543 - var2) * var2;
      float var6 = var0.getOverlayX();
      float var7 = var0.getOverlayY();
      byte var8 = 3;
      ArrayList var9 = new ArrayList();
      ArrayList var10 = new ArrayList();
      ArrayList var11 = new ArrayList();
      float var12 = var6 + 5.0F * var2;

      for (r.ColumnDef var14 : r.COLUMNS) {
         if (var0.isColumnEnabled(var14.display)) {
            float var15 = var1.m_09235706(var14.header) * var2;
            if (var14.key.equals(com.snowy.auth.S.d("E+57PJDxybDKrbcN6qo8MGcu7Cc=", 2100398627))) {
               var15 = Math.max(var15, var5 * var2);
            }

            String[] var16 = sample(var14.key);

            for (int var17 = 0; var16 != null && var17 < var8; var17++) {
               var15 = Math.max(var15, var1.m_09235706(var16[var17]) * var2);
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
         if (!var18.key.equals(com.snowy.auth.S.d("yW3bDsp7zoo6o6Dy", -113144651))) {
            var19 += (var11.get(var29) - var1.m_09235706(var18.header) * var2) / 2.0F;
         }

         text2d(var1, var18.header, var19, var7 + var3, var2, var28 == null ? var27 : along(var28, var6, var25, var19), true);
      }

      float var30 = var7 + var4 + 5.0F * var2;
      C_22168528 var31 = Recovered_3d.getDefaultHead();

      for (int var32 = 0; var32 < var8; var32++) {
         for (int var20 = 0; var20 < var9.size(); var20++) {
            r.ColumnDef var21 = (r.ColumnDef)var9.get(var20);
            float var22 = (Float)var10.get(var20);
            if (var21.key.equals(com.snowy.auth.S.d("VeTXMeIctxn9Jsvq83lsWq8dOxg=", -1307831897))) {
               if (var31 != null) {
                  image(var31, var22 + ((Float)var11.get(var20) - var5) / 2.0F, var30, var5, var5);
               }
            } else {
               String[] var23 = sample(var21.key);
               String var24 = var23 != null ? var23[var32] : "";
               if (!var21.key.equals(com.snowy.auth.S.d("hw3AsvxGpD9Uupp9", 1003977232))) {
                  var22 += (var11.get(var20) - var1.m_09235706(var24) * var2) / 2.0F;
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

   private static void text2d(C_23014920 var0, String var1, float var2, float var3, float var4, int var5, boolean var6) {
      C_37925375.m_55305366();
      C_37925375.m_36201038(var2, var3, 0.0F);
      C_37925375.m_77345436(var4, var4, 1.0F);
      if (var6) {
         var0.m_27673420(var1, 0.0F, 0.0F, var5);
      } else {
         var0.m_72964882(var1, 0, 0, var5);
      }

      C_37925375.m_23590488();
   }

   private static void image(C_22168528 var0, float var1, float var2, float var3, float var4) {
      Minecraft.m_20213497().m_65924382().m_69671809(var0);
      C_37925375.m_94088189();
      C_37925375.m_55656894(770, 771, 1, 0);
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      C_96603444 var5 = C_96603444.m_23865043();
      C_93396801 var6 = var5.m_74061400();
      var6.m_90389466(7, C_90362304.f_42968381);
      var6.m_07150154(var1, var2 + var4, 0.0).m_37170459(0.0, 1.0).m_27858740();
      var6.m_07150154(var1 + var3, var2 + var4, 0.0).m_37170459(1.0, 1.0).m_27858740();
      var6.m_07150154(var1 + var3, var2, 0.0).m_37170459(1.0, 0.0).m_27858740();
      var6.m_07150154(var1, var2, 0.0).m_37170459(0.0, 0.0).m_27858740();
      var5.m_70070273();
      C_37925375.m_72824863();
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
      C_96603444 var16 = C_96603444.m_23865043();
      C_93396801 var17 = var16.m_74061400();
      var17.m_90389466(5, C_90362304.f_63729920);

      for (int var18 = 0; var18 <= var9.size(); var18++) {
         float[] var19 = (float[])var9.get(var18 % var9.size());
         float[] var20 = (float[])var10.get(var18 % var10.size());
         var17.m_07150154(var19[0], var19[1], 0.0).m_27858740();
         var17.m_07150154(var20[0], var20[1], 0.0).m_27858740();
      }

      var16.m_70070273();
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
      C_37925375.m_96682108();
      C_37925375.m_94088189();
      C_37925375.m_52015173();
      C_37925375.m_34926523();
      C_37925375.m_55656894(770, 771, 1, 0);
      C_37925375.m_64365553(var0, var1, var2, var3);
      return var4;
   }

   private static void endFlat(boolean var0) {
      C_37925375.m_65692258();
      C_37925375.m_33736929();
      C_37925375.m_72824863();
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
      if (var0) {
         C_37925375.m_15324905();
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
         C_96603444 var16 = C_96603444.m_23865043();
         C_93396801 var10 = var16.m_74061400();
         var10.m_90389466(6, C_90362304.f_63729920);
         var10.m_07150154(var6, var7, 0.0).m_27858740();

         for (float[] var12 : var0) {
            var10.m_07150154(var12[0], var12[1], 0.0).m_27858740();
         }

         var10.m_07150154(((float[])var0.get(0))[0], ((float[])var0.get(0))[1], 0.0).m_27858740();
         var16.m_70070273();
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
