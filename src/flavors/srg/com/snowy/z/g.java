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
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Mouse;

public final class g {
   private static final List<g.TagHitbox> TAG_HITBOXES = new ArrayList<>();
   private static volatile long eventTooltipAt;
   private static final String S = String.valueOf('§');
   private static final String[][] SAMPLE_KEYS = new String[][]{
      {
            com.snowy.auth.S.d("NL4dOy757WY=", 1618048344),
            S + com.snowy.auth.S.d("Fgzh4g==", 1766526927),
            S + com.snowy.auth.S.d("9jt7pw==", 1373952192),
            S + com.snowy.auth.S.d("O7Qy2g==", 643964274)
      },
      {
            com.snowy.auth.S.d("f6hmBTKQEC6Vpepu", -3876113),
            S + com.snowy.auth.S.d("8Tdq3Fdov1xixg==", -2094910209) + S + com.snowy.auth.S.d("o6woQdzkQptxHLr+ri8R7A==", -1086521439),
            S + com.snowy.auth.S.d("ulxzkn38dbdoHg==", 86462413) + S + com.snowy.auth.S.d("B4coTPqS91eNNL9crVc=", 1115432993),
            S + com.snowy.auth.S.d("wSCprcXynsZOJg==", 979879789) + S + com.snowy.auth.S.d("rxGEjTYWex4eZz3BL1Y=", -70806832)
      },
      {
            com.snowy.auth.S.d("skJYWHSVpuU=", -462606481),
            S + com.snowy.auth.S.d("VIhAVqigEc+a6g==", -893577916) + S + com.snowy.auth.S.d("76+/36ZG", -470588185),
            S + com.snowy.auth.S.d("wHBS7QHcsk1hFUJEayJ0DA==", -643955240),
            S + com.snowy.auth.S.d("xSsHvfCTKajX+eAL", 393022068)
      },
      {
            com.snowy.auth.S.d("BNVAEB/s96U=", 1717884901),
            S + com.snowy.auth.S.d("Zse7JM9nnupp7Q==", 96385237),
            S + com.snowy.auth.S.d("0/Xmdl6vAeepFQ==", 1566066176),
            S + com.snowy.auth.S.d("tuPipoIw66sGcQ==", 1196932949)
      },
      {
            com.snowy.auth.S.d("pEtpQ7dB", 1594497001),
            S + com.snowy.auth.S.d("spkipmOAGHdiSg==", 1596535949),
            S + com.snowy.auth.S.d("f5sE7ABGgbqZEw==", -538071531),
            S + com.snowy.auth.S.d("c6ZFMTFw8aYkpg==", -1412456615)
      },
      {
            com.snowy.auth.S.d("Z5hfILwB/428m//qghIK4s9ALEY=", 1648792309),
            S + com.snowy.auth.S.d("eOm8oQ==", 1364097254),
            S + com.snowy.auth.S.d("4IMRkhW6", -892669332),
            S + com.snowy.auth.S.d("zNmdtw==", -570850230)
      },
      {
            com.snowy.auth.S.d("m9NST7DXjaQbIeJqsRA=", -747826673),
            S + com.snowy.auth.S.d("f20hnvRy", -815708917),
            S + com.snowy.auth.S.d("9wjBeakPGJM=", -1534310106),
            S + com.snowy.auth.S.d("cvigfw==", -1700983444)
      },
      {
            com.snowy.auth.S.d("z5kw9XKVDMA=", 855020933),
            S + com.snowy.auth.S.d("WMVmiQ==", -1413087599),
            S + com.snowy.auth.S.d("gUFm4Q==", -2047126859),
            S + com.snowy.auth.S.d("wUJhQg==", -2099824726)
      },
      {
            com.snowy.auth.S.d("z4Kj9742GBIMvMHpEAI=", 121363213),
            S + com.snowy.auth.S.d("A3f8E4Hu", 1053107914),
            S + com.snowy.auth.S.d("ZXZ5wXicpOs=", 1793361567),
            S + com.snowy.auth.S.d("0oQWLumH", -2090744558)
      },
      {
            com.snowy.auth.S.d("I5r3srKm0zU=", -205610451),
            S + com.snowy.auth.S.d("1E9qz/Ri", -396406437),
            S + com.snowy.auth.S.d("1ohdEZDesHY=", -1857017727),
            S + com.snowy.auth.S.d("SVq1cYYF", -475715709)
      },
      {
            com.snowy.auth.S.d("TvsqTdLe", -1298640164),
            S + com.snowy.auth.S.d("C3Tphg==", -2058260469),
            S + com.snowy.auth.S.d("5M839q0I", -404289193),
            S + com.snowy.auth.S.d("pPNNlA==", -286137691)
      },
      {
            com.snowy.auth.S.d("CjJfwl2fXaeprIjr", -1797658007),
            S + com.snowy.auth.S.d("js+j1xWKcnbdBTRr", 1626441694),
            S + com.snowy.auth.S.d("rBqGvOzNWjNKrJlQ", -1710515974),
            S + com.snowy.auth.S.d("spnnDvdqxvgoACDBCFyOpA==", -1097230056)
      }
   };

   public static void markEventTooltip() {
      eventTooltipAt = System.currentTimeMillis();
   }

   public static List<g.TagHitbox> getTagHitboxes() {
      return TAG_HITBOXES;
   }

   private g() {
   }

   public static void render(Recovered_3x var0) {
      TAG_HITBOXES.clear();
      if (var0.isOverlayVisible()) {
         String var1 = Recovered_2t.getScreenName();
         if ((var1.isEmpty() || Recovered_2t.isChatScreen()) && var0.getOverlayTicks() >= 5 && !var0.getColumns().isEmpty()) {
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
            FontRenderer var15 = Minecraft.func_71410_x().field_71466_p;

            for (Recovered_34 var17 : var0.getColumns()) {
               if (var17.enabled) {
                  float var18 = var17.position;
                  if (!var17.key.equals(com.snowy.auth.S.d("+QB64P7EyM10jdeS", 1799374118))) {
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
                     boolean var22 = Boolean.TRUE.equals(var21.get(com.snowy.auth.S.d("YV7pBPL1shjZ4StH", 1494774782)));
                     boolean var23 = Boolean.TRUE.equals(var21.get(com.snowy.auth.S.d("Pu5PvTmU+9+1bQ==", -1750231049)));
                     Object var24 = var21.get(com.snowy.auth.S.d("TGRUtxss0W6yAgKRgAuMNQ==", -71807316));
                     if (var24 instanceof String && Recovered_3x.isSafelisted((String)var24)) {
                        var21.put(com.snowy.auth.S.d("hx7P/YTfgsUdgEA3DR9WTA==", 602189185), com.snowy.auth.S.d("g59OSRTNFd0=", 1324217009));
                     } else {
                        var21.remove(com.snowy.auth.S.d("q1HZvwT0xKC34cmD4IEDaQ==", 699217332));
                     }

                     label261:
                     for (Recovered_34 var26 : var0.getColumns()) {
                        if (var26.enabled) {
                           String var27 = var26.key;
                           float var28 = var26.maxWidth;
                           Object var29 = var21.get(var27);
                           String var30 = String.valueOf(var29);
                           float var31 = var26.position;
                           if (var22) {
                              if (var27.equals(com.snowy.auth.S.d("/SdG3+73+OgsIhU/JtGtwxfs9QI=", 1768565112))) {
                                 var29 = com.snowy.auth.S.d(
                                    "huhTMrv/hK4s1oEGalbL3y/IgdRsDYulfwfQtKG3K57C7Znjbo2gKiZIiqELnP5TEeRV70FH+p6Nvf1nzuMEwb93HoIy2xo5hUxn7QHrqRA9DBNf2Yn03WOxwQjfSeFWkG2ol17wBCsWvXIxIN4Jb37PuO8cSEiZFms+xrfJ34uNyCQydn8O2SltEIl9Qqir8ymcYj71yN71H83To1a4jlWO",
                                    601138072
                                 );
                              } else if (!var27.equals(com.snowy.auth.S.d("md4YHw9HhVWY5aK5", 2132932525))
                                 && !var27.equals(com.snowy.auth.S.d("ZTjpHmC3pxc=", -766121567))) {
                                 var29 = com.snowy.auth.S.d("apGLuxb0", 1030398392);
                              } else if (!var0.getTeams().containsKey(var20) && var27.equals(com.snowy.auth.S.d("eUlBflCETcJChcQA", 1595729766))) {
                                 var29 = 268 + var30.replaceAll(com.snowy.auth.S.d("/gqRpg==", 630231036), "");
                              }
                           } else if (var23 && (var29 == null || var30.isEmpty())) {
                              var29 = com.snowy.auth.S.d("dQrZdnx+", 1928574321);
                           }

                           switch (var27) {
                              case com.snowy.auth.S.d("tofPxw2Uy0LRosmF", 1014040129):
                                 if (var22 && !var0.getTeams().containsKey(var20)) {
                                    var29 = 268 + var30.replaceAll(com.snowy.auth.S.d("ZcL6KA==", -1811218976), "");
                                 } else {
                                    if (!var23 || var29 != null && !var30.isEmpty() && !var30.equals(com.snowy.auth.S.d("eeQ4DlDg", -1997039330))) {
                                       if (var29 == null || var30.isEmpty()) {
                                          var46.remove(var20);
                                          continue;
                                       }

                                       if (var0.isShowTeamColors() && var0.getStatus() == 3) {
                                          Object var52 = var0.isShowTeamPrefix()
                                             ? var21.get(com.snowy.auth.S.d("lR7KKR8V9p8qGMTUi92sH2DjQ0VN1mkqBA8=", 1444542493))
                                             : var21.get(com.snowy.auth.S.d("6c30ERAyLkb31i4cAebczLPdnlmusm1S2ybvJLu7", -1371634254));
                                          if (var52 != null) {
                                             var29 = var52;
                                          }
                                       } else if (var0.isShowRank()) {
                                          Object var50 = var21.get(com.snowy.auth.S.d("Gf+neKfYGd8JTcCYiqOD3EtP7pwl7JLq1WYiBn25zAQ=", 839279834));
                                          if (var50 != null) {
                                             var29 = var50;
                                          }
                                       } else {
                                          Object var51 = var21.get(com.snowy.auth.S.d("vCgHL4umsrf5Z6suItsVPU5SDs0q65+jZ5ejxjYcjObtrYGWfo2Dqgrx", 127202747));
                                          if (var51 != null) {
                                             var29 = var51;
                                          }
                                       }

                                       var29 = Recovered_3x.withRealName(String.valueOf(var29), var21);
                                       break;
                                    }

                                    var29 = com.snowy.auth.S.d("9xfvyluK", -1485053283);
                                 }
                                 break;
                              case com.snowy.auth.S.d("i/m3F9PIVpU=", -1465339903):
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
                                          var55 += var15.func_78256_a(var58) * var7;
                                       }

                                       float var57 = var31 + (var28 - var55) / 2.0F;
                                       int var59 = 0;

                                       while (true) {
                                          if (var59 >= var53.size()) {
                                             continue label261;
                                          }

                                          String var39 = (String)var53.get(var59);
                                          float var40 = var15.func_78256_a(var39) * var7;
                                          text2d(var15, var39, var57, var45, var7, -1, true);
                                          Object var41 = var21.get(Recovered_3g.key((String)var49.get(var59)));
                                          if (var41 != null) {
                                             TAG_HITBOXES.add(new g.TagHitbox(var57, var45, var40, var15.field_78288_b * var7, var41.toString()));
                                          }

                                          var57 += var40;
                                          var59++;
                                       }
                                    }

                                    var29 = var22 ? com.snowy.auth.S.d("fVRfQdsvAvAwxonm", 1181357728) : null;
                                 }
                                 break;
                              case com.snowy.auth.S.d("gLulzR/K6Y0=", -815996622):
                                 if (var29 == null || var30.isEmpty()) {
                                    var29 = com.snowy.auth.S.d("7NQI5lPi", 521994418);
                                 }
                                 break;
                              case com.snowy.auth.S.d("Q6Yc35jkohIoePwOkRztbw81dn0=", -1907322897):
                                 String var34 = var29 != null ? var29.toString() : null;
                                 ResourceLocation var35 = var34 != null ? Recovered_3d.get(var34) : null;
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
                           float var48 = var15.func_78256_a(var47) * var7;
                           if (!var27.equals(com.snowy.auth.S.d("N5mPxMOnjLX/2MTi", 2069599671))) {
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
      Minecraft var0 = Minecraft.func_71410_x();
      if (var0.field_71462_r != null && !TAG_HITBOXES.isEmpty()) {
         if (System.currentTimeMillis() - eventTooltipAt >= 500L) {
            ScaledResolution var1 = new ScaledResolution(var0);
            int var2 = Mouse.getX() * var1.func_78326_a() / Math.max(1, var0.field_71443_c);
            int var3 = var1.func_78328_b() - Mouse.getY() * var1.func_78328_b() / Math.max(1, var0.field_71440_d) - 1;

            for (g.TagHitbox var5 : TAG_HITBOXES) {
               if (var2 >= var5.x && var2 < var5.x + var5.width && var3 >= var5.y && var3 < var5.y + var5.height) {
                  ArrayList var6 = new ArrayList<>(Arrays.asList(var5.info.split(com.snowy.auth.S.d("TdE=", -1888546324))));
                  Tooltips.draw(var6, var2, var3, var1.func_78326_a(), var1.func_78328_b(), 260, var0.field_71466_p);
                  GlStateManager.func_179140_f();
                  GlStateManager.func_179098_w();
                  GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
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

   private static void colourVertex(WorldRenderer var0, float var1, float var2, int var3) {
      var0.func_181662_b(var1, var2, 0.0)
         .func_181666_a((var3 >> 16 & 0xFF) / 255.0F, (var3 >> 8 & 0xFF) / 255.0F, (var3 & 0xFF) / 255.0F, (var3 >>> 24) / 255.0F)
         .func_181675_d();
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
         GlStateManager.func_179103_j(7425);
         Tessellator var17 = Tessellator.func_178181_a();
         WorldRenderer var11 = var17.func_178180_c();
         var11.func_181668_a(6, DefaultVertexFormats.field_181706_f);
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
         var17.func_78381_a();
         GlStateManager.func_179103_j(7424);
         endFlat(var16);
      }
   }

   private static void gradientOutline(float var0, float var1, float var2, float var3, float var4, float var5, int[] var6) {
      float var7 = Math.max(0.0F, Math.min(var4, Math.min((var2 - var0) / 2.0F, (var3 - var1) / 2.0F)));
      float var8 = Math.min(var5, Math.min((var2 - var0) / 2.0F, (var3 - var1) / 2.0F));
      List var9 = roundedPoints(var0, var1, var2, var3, var7);
      List var10 = roundedPoints(var0 + var8, var1 + var8, var2 - var8, var3 - var8, Math.max(0.0F, var7 - var8));
      boolean var11 = beginFlat(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.func_179103_j(7425);
      Tessellator var12 = Tessellator.func_178181_a();
      WorldRenderer var13 = var12.func_178180_c();
      var13.func_181668_a(5, DefaultVertexFormats.field_181706_f);

      for (int var14 = 0; var14 <= var9.size(); var14++) {
         float[] var15 = (float[])var9.get(var14 % var9.size());
         float[] var16 = (float[])var10.get(var14 % var10.size());
         colourVertex(var13, var15[0], var15[1], gradientAt(var6, var0, var1, var2, var3, var15[0], var15[1], 255));
         colourVertex(var13, var16[0], var16[1], gradientAt(var6, var0, var1, var2, var3, var16[0], var16[1], 255));
      }

      var12.func_78381_a();
      GlStateManager.func_179103_j(7424);
      endFlat(var11);
   }

   public static float[] renderPreview(Recovered_1w var0) {
      FontRenderer var1 = Minecraft.func_71410_x().field_71466_p;
      float var2 = var0.getFontSize() / var1.field_78288_b;
      float var3 = 3.0F * var2;
      float var4 = var1.field_78288_b * var2 + var3;
      float var5 = (var1.field_78288_b - var2) * var2;
      float var6 = var0.getOverlayX();
      float var7 = var0.getOverlayY();
      byte var8 = 3;
      ArrayList var9 = new ArrayList();
      ArrayList var10 = new ArrayList();
      ArrayList var11 = new ArrayList();
      float var12 = var6 + 5.0F * var2;

      for (r.ColumnDef var14 : r.COLUMNS) {
         if (var0.isColumnEnabled(var14.display)) {
            float var15 = var1.func_78256_a(var14.header) * var2;
            if (var14.key.equals(com.snowy.auth.S.d("s4cujwe9MsYK2vizzi3PRnxdRZ8=", -1770581670))) {
               var15 = Math.max(var15, var5 * var2);
            }

            String[] var16 = sample(var14.key);

            for (int var17 = 0; var16 != null && var17 < var8; var17++) {
               var15 = Math.max(var15, var1.func_78256_a(var16[var17]) * var2);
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
         if (!var18.key.equals(com.snowy.auth.S.d("Ux7w2XpJoGQbTTr8", 2009017491))) {
            var19 += (var11.get(var29) - var1.func_78256_a(var18.header) * var2) / 2.0F;
         }

         text2d(var1, var18.header, var19, var7 + var3, var2, var28 == null ? var27 : along(var28, var6, var25, var19), true);
      }

      float var30 = var7 + var4 + 5.0F * var2;
      ResourceLocation var31 = Recovered_3d.getDefaultHead();

      for (int var32 = 0; var32 < var8; var32++) {
         for (int var20 = 0; var20 < var9.size(); var20++) {
            r.ColumnDef var21 = (r.ColumnDef)var9.get(var20);
            float var22 = (Float)var10.get(var20);
            if (var21.key.equals(com.snowy.auth.S.d("EbJx/e/fhUl0Ozysw4v+/rwi0h0=", -1598741276))) {
               if (var31 != null) {
                  image(var31, var22 + ((Float)var11.get(var20) - var5) / 2.0F, var30, var5, var5);
               }
            } else {
               String[] var23 = sample(var21.key);
               String var24 = var23 != null ? var23[var32] : "";
               if (!var21.key.equals(com.snowy.auth.S.d("vPN0ab//NtBGk2pc", 1700296552))) {
                  var22 += (var11.get(var20) - var1.func_78256_a(var24) * var2) / 2.0F;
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

   private static void text2d(FontRenderer var0, String var1, float var2, float var3, float var4, int var5, boolean var6) {
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(var2, var3, 0.0F);
      GlStateManager.func_179152_a(var4, var4, 1.0F);
      if (var6) {
         var0.func_175063_a(var1, 0.0F, 0.0F, var5);
      } else {
         var0.func_78276_b(var1, 0, 0, var5);
      }

      GlStateManager.func_179121_F();
   }

   private static void image(ResourceLocation var0, float var1, float var2, float var3, float var4) {
      Minecraft.func_71410_x().func_110434_K().func_110577_a(var0);
      GlStateManager.func_179147_l();
      GlStateManager.func_179120_a(770, 771, 1, 0);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      Tessellator var5 = Tessellator.func_178181_a();
      WorldRenderer var6 = var5.func_178180_c();
      var6.func_181668_a(7, DefaultVertexFormats.field_181707_g);
      var6.func_181662_b(var1, var2 + var4, 0.0).func_181673_a(0.0, 1.0).func_181675_d();
      var6.func_181662_b(var1 + var3, var2 + var4, 0.0).func_181673_a(1.0, 1.0).func_181675_d();
      var6.func_181662_b(var1 + var3, var2, 0.0).func_181673_a(1.0, 0.0).func_181675_d();
      var6.func_181662_b(var1, var2, 0.0).func_181673_a(0.0, 0.0).func_181675_d();
      var5.func_78381_a();
      GlStateManager.func_179084_k();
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
      Tessellator var16 = Tessellator.func_178181_a();
      WorldRenderer var17 = var16.func_178180_c();
      var17.func_181668_a(5, DefaultVertexFormats.field_181705_e);

      for (int var18 = 0; var18 <= var9.size(); var18++) {
         float[] var19 = (float[])var9.get(var18 % var9.size());
         float[] var20 = (float[])var10.get(var18 % var10.size());
         var17.func_181662_b(var19[0], var19[1], 0.0).func_181675_d();
         var17.func_181662_b(var20[0], var20[1], 0.0).func_181675_d();
      }

      var16.func_78381_a();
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
      GlStateManager.func_179129_p();
      GlStateManager.func_179147_l();
      GlStateManager.func_179090_x();
      GlStateManager.func_179118_c();
      GlStateManager.func_179120_a(770, 771, 1, 0);
      GlStateManager.func_179131_c(var0, var1, var2, var3);
      return var4;
   }

   private static void endFlat(boolean var0) {
      GlStateManager.func_179141_d();
      GlStateManager.func_179098_w();
      GlStateManager.func_179084_k();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      if (var0) {
         GlStateManager.func_179089_o();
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
         Tessellator var16 = Tessellator.func_178181_a();
         WorldRenderer var10 = var16.func_178180_c();
         var10.func_181668_a(6, DefaultVertexFormats.field_181705_e);
         var10.func_181662_b(var6, var7, 0.0).func_181675_d();

         for (float[] var12 : var0) {
            var10.func_181662_b(var12[0], var12[1], 0.0).func_181675_d();
         }

         var10.func_181662_b(((float[])var0.get(0))[0], ((float[])var0.get(0))[1], 0.0).func_181675_d();
         var16.func_78381_a();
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
