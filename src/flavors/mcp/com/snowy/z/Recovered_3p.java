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

public final class Recovered_3p {
   private static final List<Recovered_3p.TagHitbox> TAG_HITBOXES = new ArrayList<>();
   private static volatile long eventTooltipAt;
   private static final String S = String.valueOf('§');
   private static final String[][] SAMPLE_KEYS = new String[][]{
      {
            com.snowy.auth.S.d("02VsIoM0dL4=", -1769848090),
            S + com.snowy.auth.S.d("cgTO0g==", 492442431),
            S + com.snowy.auth.S.d("7M6GVg==", 1144545468),
            S + com.snowy.auth.S.d("JakmvA==", 482952566)
      },
      {
            com.snowy.auth.S.d("GJICftUa1fqeKwC6", 1740803288),
            S + com.snowy.auth.S.d("pE3O9fPbXFJFBg==", -1944388783) + S + com.snowy.auth.S.d("wisZylyA+U709ExpD96Ehg==", -1374392060),
            S + com.snowy.auth.S.d("jQNMpkz5qIyP0w==", 1045227274) + S + com.snowy.auth.S.d("/V9zdfAcLN4j5DCis5Y=", -862931418),
            S + com.snowy.auth.S.d("8IcVtksaBuaPGA==", -1977104623) + S + com.snowy.auth.S.d("WNi6CimBDPWn4j1ZtMM=", -1165269455)
      },
      {
            com.snowy.auth.S.d("MpmqjcLLGHU=", -144439024),
            S + com.snowy.auth.S.d("cFAsOtEBaoyyUg==", 25374716) + S + com.snowy.auth.S.d("ZEeQccie", -1433747393),
            S + com.snowy.auth.S.d("Lsv8tyhjxhcb/5YR4io4CA==", -2096043359),
            S + com.snowy.auth.S.d("nXOFwi1IBmY3Tw2u", -1716129295)
      },
      {
            com.snowy.auth.S.d("HSL+FSzdUTo=", 1475478813),
            S + com.snowy.auth.S.d("oHKTJizdKesK3Q==", 1202289025),
            S + com.snowy.auth.S.d("VxxfmDVk6XxYSg==", 641241148),
            S + com.snowy.auth.S.d("Z6Sy+M0lmVPoVw==", 126602505)
      },
      {
            com.snowy.auth.S.d("/vHVpomJ", -825322470),
            S + com.snowy.auth.S.d("4CF/c3dmLxScaQ==", 676974218),
            S + com.snowy.auth.S.d("40q4Ztk7IWrzUw==", 1224161221),
            S + com.snowy.auth.S.d("BXQa/6/8fj/8wg==", -1729158807)
      },
      {
            com.snowy.auth.S.d("LZgmZz8CmqVpqyvZ4NRwF6DkbjA=", 1946171584),
            S + com.snowy.auth.S.d("Q7k+Uw==", 58999416),
            S + com.snowy.auth.S.d("L8C/nX6b", -1077733005),
            S + com.snowy.auth.S.d("zRZ15Q==", 645034200)
      },
      {
            com.snowy.auth.S.d("eBeeguaP9HYZgqiDcOo=", 1247647954),
            S + com.snowy.auth.S.d("DfBikspo", 874733693),
            S + com.snowy.auth.S.d("xpsjF3WOny0=", -229424448),
            S + com.snowy.auth.S.d("ri4JMQ==", 1681277723)
      },
      {
            com.snowy.auth.S.d("Zz0ERdsTDrw=", -308181001),
            S + com.snowy.auth.S.d("AcZKtg==", 1246102209),
            S + com.snowy.auth.S.d("pMravg==", -1216832129),
            S + com.snowy.auth.S.d("AC4gaQ==", 1478304118)
      },
      {
            com.snowy.auth.S.d("QMrosZpHtapJW9TPTxk=", -264915211),
            S + com.snowy.auth.S.d("H8SUzVZe", -1347116153),
            S + com.snowy.auth.S.d("fhgvusBw8GM=", -73935820),
            S + com.snowy.auth.S.d("gikHbXi/", 340084338)
      },
      {
            com.snowy.auth.S.d("tIzIQObDdJw=", -1784896993),
            S + com.snowy.auth.S.d("soM6bV1h", -1640489842),
            S + com.snowy.auth.S.d("UkiCje6waHE=", 1424795551),
            S + com.snowy.auth.S.d("0/XGJ+nr", -1828256289)
      },
      {
            com.snowy.auth.S.d("iZb/HAeG", 1793553164),
            S + com.snowy.auth.S.d("5yT9xQ==", 478312633),
            S + com.snowy.auth.S.d("zzS6bmo6", 1513392538),
            S + com.snowy.auth.S.d("Qyb3gA==", 2015572252)
      },
      {
            com.snowy.auth.S.d("jZGzkRBj2Hidnuwc", -1673803383),
            S + com.snowy.auth.S.d("CkLWOG+4jLzKbOXu", 1939913713),
            S + com.snowy.auth.S.d("IViQhjpmW1mcbvif", -605581020),
            S + com.snowy.auth.S.d("Gc5Gzmnn4UqrnQBhebQffg==", -205718635)
      }
   };

   public static void markEventTooltip() {
      eventTooltipAt = System.currentTimeMillis();
   }

   public static List<Recovered_3p.TagHitbox> getTagHitboxes() {
      return TAG_HITBOXES;
   }

   private Recovered_3p() {
   }

   public static void render(Recovered_3b var0) {
      TAG_HITBOXES.clear();
      if (var0.isOverlayVisible()) {
         String var1 = Recovered_36.getScreenName();
         if ((var1.isEmpty() || Recovered_36.isChatScreen()) && var0.getOverlayTicks() >= 5 && !var0.getColumns().isEmpty()) {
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
            FontRenderer var15 = Minecraft.getMinecraft().fontRendererObj;

            for (Recovered_37 var17 : var0.getColumns()) {
               if (var17.enabled) {
                  float var18 = var17.position;
                  if (!var17.key.equals(com.snowy.auth.S.d("sIWnV+stAZyM2slg", -1485339415))) {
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
                     boolean var22 = Boolean.TRUE.equals(var21.get(com.snowy.auth.S.d("7SBu88mmM/FgS/y7", -528172069)));
                     boolean var23 = Boolean.TRUE.equals(var21.get(com.snowy.auth.S.d("H8Wh0Mta9LY5jg==", 564302924)));
                     Object var24 = var21.get(com.snowy.auth.S.d("NfMTx57Ihpi3mReWuGTN3A==", 882357044));
                     if (var24 instanceof String && Recovered_3b.isSafelisted((String)var24)) {
                        var21.put(com.snowy.auth.S.d("h43LLsnzVe7AkWvDCbVvOg==", 263945940), com.snowy.auth.S.d("1/W/pTHA/8g=", -1613634889));
                     } else {
                        var21.remove(com.snowy.auth.S.d("bjONHyJo/wdTXLwLhl0rdA==", -2055587889));
                     }

                     label261:
                     for (Recovered_37 var26 : var0.getColumns()) {
                        if (var26.enabled) {
                           String var27 = var26.key;
                           float var28 = var26.maxWidth;
                           Object var29 = var21.get(var27);
                           String var30 = String.valueOf(var29);
                           float var31 = var26.position;
                           if (var22) {
                              if (var27.equals(com.snowy.auth.S.d("lYY5LeuQQNiwU75QQX4HT8fHTYU=", 1355913580))) {
                                 var29 = com.snowy.auth.S.d(
                                    "+n5bsLq4CXK0/L9OD8KJaOB03PI4+Lic28ZE43IE8vsLJ3HTIzI3lSLb0o6hq1D1wyLXQgsLT1a8L1fmCa41+aJXQ1/AezRCgwGMmCTngSGeweZ/f/tTLcZfn/Vl3KoLYSeCRzz3p+tsAS4T2klCGVlqBdAbIp2ojPCdMvbpC2X7QOTHrnTGN/zxRwIhZM0Ajtfk3PrMpYsOamGSNWyMkS+g",
                                    170080532
                                 );
                              } else if (!var27.equals(com.snowy.auth.S.d("KB+3z/VCjsn3jiyR", 588675557))
                                 && !var27.equals(com.snowy.auth.S.d("tE9GPb/p+Uk=", -1232663890))) {
                                 var29 = com.snowy.auth.S.d("unJiTi+j", -283090099);
                              } else if (!var0.getTeams().containsKey(var20) && var27.equals(com.snowy.auth.S.d("asdQ39ElDxm1TPt5", 1697227192))) {
                                 var29 = 268 + var30.replaceAll(com.snowy.auth.S.d("zeBNZQ==", -1001167213), "");
                              }
                           } else if (var23 && (var29 == null || var30.isEmpty())) {
                              var29 = com.snowy.auth.S.d("zwYVo7sl", 940098217);
                           }

                           switch (var27) {
                              case com.snowy.auth.S.d("ohGewNa4uCJZjB5z", 445076086):
                                 if (var22 && !var0.getTeams().containsKey(var20)) {
                                    var29 = 268 + var30.replaceAll(com.snowy.auth.S.d("goSBzA==", 1427624267), "");
                                 } else {
                                    if (!var23 || var29 != null && !var30.isEmpty() && !var30.equals(com.snowy.auth.S.d("+0l+EuRy", -264661085))) {
                                       if (var29 == null || var30.isEmpty()) {
                                          var46.remove(var20);
                                          continue;
                                       }

                                       if (var0.isShowTeamColors() && var0.getStatus() == 3) {
                                          Object var52 = var0.isShowTeamPrefix()
                                             ? var21.get(com.snowy.auth.S.d("ehpzYOowgY4Ns85rKqw496oBfw3PEdrW5Fs=", -2132211188))
                                             : var21.get(com.snowy.auth.S.d("cRbba0XARUJJFA56S6p0aTN5AQYgAy4FnivQhOZI", 868782365));
                                          if (var52 != null) {
                                             var29 = var52;
                                          }
                                       } else if (var0.isShowRank()) {
                                          Object var50 = var21.get(com.snowy.auth.S.d("qcfssVrZvbXA/fjORdXfb7kA2+loBiNANHwb7iQrfLM=", 142741442));
                                          if (var50 != null) {
                                             var29 = var50;
                                          }
                                       } else {
                                          Object var51 = var21.get(com.snowy.auth.S.d("l0tKeYbd2eQijuvKDSKH1L4b6RndW4CoL6Lp+89wgO0njatbX32XsaXp", -1719572948));
                                          if (var51 != null) {
                                             var29 = var51;
                                          }
                                       }

                                       var29 = Recovered_3b.withRealName(String.valueOf(var29), var21);
                                       break;
                                    }

                                    var29 = com.snowy.auth.S.d("w0dVh9CU", -1589433821);
                                 }
                                 break;
                              case com.snowy.auth.S.d("AekBjhjRqcE=", 43868323):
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
                                          var55 += var15.getStringWidth(var58) * var7;
                                       }

                                       float var57 = var31 + (var28 - var55) / 2.0F;
                                       int var59 = 0;

                                       while (true) {
                                          if (var59 >= var53.size()) {
                                             continue label261;
                                          }

                                          String var39 = (String)var53.get(var59);
                                          float var40 = var15.getStringWidth(var39) * var7;
                                          text2d(var15, var39, var57, var45, var7, -1, true);
                                          Object var41 = var21.get(Recovered_3l.key((String)var49.get(var59)));
                                          if (var41 != null) {
                                             TAG_HITBOXES.add(new Recovered_3p.TagHitbox(var57, var45, var40, var15.FONT_HEIGHT * var7, var41.toString()));
                                          }

                                          var57 += var40;
                                          var59++;
                                       }
                                    }

                                    var29 = var22 ? com.snowy.auth.S.d("067JllY9KGyBp9Hc", -2060888612) : null;
                                 }
                                 break;
                              case com.snowy.auth.S.d("dhdRc/EXxwo=", -818133702):
                                 if (var29 == null || var30.isEmpty()) {
                                    var29 = com.snowy.auth.S.d("bJTx79Tr", 1981671048);
                                 }
                                 break;
                              case com.snowy.auth.S.d("8uMFShXRh5oaFNidXe60za0u+Fc=", 1624285820):
                                 String var34 = var29 != null ? var29.toString() : null;
                                 ResourceLocation var35 = var34 != null ? Recovered_3o.get(var34) : null;
                                 if (var35 == null) {
                                    var35 = Recovered_3o.getDefaultHead();
                                 }

                                 if (var35 != null) {
                                    float var36 = var0.getHeadsSize();
                                    image(var35, var31 + (var28 - var36) / 2.0F, var45, var36, var36);
                                 }
                                 continue;
                           }

                           String var47 = var29 != null ? var29.toString() : "";
                           float var48 = var15.getStringWidth(var47) * var7;
                           if (!var27.equals(com.snowy.auth.S.d("BN4knZrGgI6qamzn", 748971996))) {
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
      Minecraft var0 = Minecraft.getMinecraft();
      if (var0.currentScreen != null && !TAG_HITBOXES.isEmpty()) {
         if (System.currentTimeMillis() - eventTooltipAt >= 500L) {
            ScaledResolution var1 = new ScaledResolution(var0);
            int var2 = Mouse.getX() * var1.getScaledWidth() / Math.max(1, var0.displayWidth);
            int var3 = var1.getScaledHeight() - Mouse.getY() * var1.getScaledHeight() / Math.max(1, var0.displayHeight) - 1;

            for (Recovered_3p.TagHitbox var5 : TAG_HITBOXES) {
               if (var2 >= var5.x && var2 < var5.x + var5.width && var3 >= var5.y && var3 < var5.y + var5.height) {
                  ArrayList var6 = new ArrayList<>(Arrays.asList(var5.info.split(com.snowy.auth.S.d("VYI=", 1440830411))));
                  Tooltips.draw(var6, var2, var3, var1.getScaledWidth(), var1.getScaledHeight(), 260, var0.fontRendererObj);
                  GlStateManager.disableLighting();
                  GlStateManager.enableTexture2D();
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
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
      var0.pos(var1, var2, 0.0).color((var3 >> 16 & 0xFF) / 255.0F, (var3 >> 8 & 0xFF) / 255.0F, (var3 & 0xFF) / 255.0F, (var3 >>> 24) / 255.0F).endVertex();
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
         GlStateManager.shadeModel(7425);
         Tessellator var17 = Tessellator.getInstance();
         WorldRenderer var11 = var17.getWorldRenderer();
         var11.begin(6, DefaultVertexFormats.POSITION_COLOR);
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
         var17.draw();
         GlStateManager.shadeModel(7424);
         endFlat(var16);
      }
   }

   private static void gradientOutline(float var0, float var1, float var2, float var3, float var4, float var5, int[] var6) {
      float var7 = Math.max(0.0F, Math.min(var4, Math.min((var2 - var0) / 2.0F, (var3 - var1) / 2.0F)));
      float var8 = Math.min(var5, Math.min((var2 - var0) / 2.0F, (var3 - var1) / 2.0F));
      List var9 = roundedPoints(var0, var1, var2, var3, var7);
      List var10 = roundedPoints(var0 + var8, var1 + var8, var2 - var8, var3 - var8, Math.max(0.0F, var7 - var8));
      boolean var11 = beginFlat(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.shadeModel(7425);
      Tessellator var12 = Tessellator.getInstance();
      WorldRenderer var13 = var12.getWorldRenderer();
      var13.begin(5, DefaultVertexFormats.POSITION_COLOR);

      for (int var14 = 0; var14 <= var9.size(); var14++) {
         float[] var15 = (float[])var9.get(var14 % var9.size());
         float[] var16 = (float[])var10.get(var14 % var10.size());
         colourVertex(var13, var15[0], var15[1], gradientAt(var6, var0, var1, var2, var3, var15[0], var15[1], 255));
         colourVertex(var13, var16[0], var16[1], gradientAt(var6, var0, var1, var2, var3, var16[0], var16[1], 255));
      }

      var12.draw();
      GlStateManager.shadeModel(7424);
      endFlat(var11);
   }

   public static float[] renderPreview(Recovered_35 var0) {
      FontRenderer var1 = Minecraft.getMinecraft().fontRendererObj;
      float var2 = var0.getFontSize() / var1.FONT_HEIGHT;
      float var3 = 3.0F * var2;
      float var4 = var1.FONT_HEIGHT * var2 + var3;
      float var5 = (var1.FONT_HEIGHT - var2) * var2;
      float var6 = var0.getOverlayX();
      float var7 = var0.getOverlayY();
      byte var8 = 3;
      ArrayList var9 = new ArrayList();
      ArrayList var10 = new ArrayList();
      ArrayList var11 = new ArrayList();
      float var12 = var6 + 5.0F * var2;

      for (Recovered_3c.ColumnDef var14 : Recovered_3c.COLUMNS) {
         if (var0.isColumnEnabled(var14.display)) {
            float var15 = var1.getStringWidth(var14.header) * var2;
            if (var14.key.equals(com.snowy.auth.S.d("vUOnSfGIbyqWWQ1jgJfBo6x9fos=", 132366789))) {
               var15 = Math.max(var15, var5 * var2);
            }

            String[] var16 = sample(var14.key);

            for (int var17 = 0; var16 != null && var17 < var8; var17++) {
               var15 = Math.max(var15, var1.getStringWidth(var16[var17]) * var2);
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
         Recovered_3c.ColumnDef var18 = (Recovered_3c.ColumnDef)var9.get(var29);
         float var19 = (Float)var10.get(var29);
         if (!var18.key.equals(com.snowy.auth.S.d("/A2OkJXmhoHxrkOH", 1875970076))) {
            var19 += (var11.get(var29) - var1.getStringWidth(var18.header) * var2) / 2.0F;
         }

         text2d(var1, var18.header, var19, var7 + var3, var2, var28 == null ? var27 : along(var28, var6, var25, var19), true);
      }

      float var30 = var7 + var4 + 5.0F * var2;
      ResourceLocation var31 = Recovered_3o.getDefaultHead();

      for (int var32 = 0; var32 < var8; var32++) {
         for (int var20 = 0; var20 < var9.size(); var20++) {
            Recovered_3c.ColumnDef var21 = (Recovered_3c.ColumnDef)var9.get(var20);
            float var22 = (Float)var10.get(var20);
            if (var21.key.equals(com.snowy.auth.S.d("9IxUnrDkWzxq8WYkx2mNapxiJYM=", 2049251441))) {
               if (var31 != null) {
                  image(var31, var22 + ((Float)var11.get(var20) - var5) / 2.0F, var30, var5, var5);
               }
            } else {
               String[] var23 = sample(var21.key);
               String var24 = var23 != null ? var23[var32] : "";
               if (!var21.key.equals(com.snowy.auth.S.d("roGC5jMA+bgJYLng", 1588162643))) {
                  var22 += (var11.get(var20) - var1.getStringWidth(var24) * var2) / 2.0F;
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
      GlStateManager.pushMatrix();
      GlStateManager.translate(var2, var3, 0.0F);
      GlStateManager.scale(var4, var4, 1.0F);
      if (var6) {
         var0.drawStringWithShadow(var1, 0.0F, 0.0F, var5);
      } else {
         var0.drawString(var1, 0, 0, var5);
      }

      GlStateManager.popMatrix();
   }

   private static void image(ResourceLocation var0, float var1, float var2, float var3, float var4) {
      Minecraft.getMinecraft().getTextureManager().bindTexture(var0);
      GlStateManager.enableBlend();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      Tessellator var5 = Tessellator.getInstance();
      WorldRenderer var6 = var5.getWorldRenderer();
      var6.begin(7, DefaultVertexFormats.POSITION_TEX);
      var6.pos(var1, var2 + var4, 0.0).tex(0.0, 1.0).endVertex();
      var6.pos(var1 + var3, var2 + var4, 0.0).tex(1.0, 1.0).endVertex();
      var6.pos(var1 + var3, var2, 0.0).tex(1.0, 0.0).endVertex();
      var6.pos(var1, var2, 0.0).tex(0.0, 0.0).endVertex();
      var5.draw();
      GlStateManager.disableBlend();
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
      Tessellator var16 = Tessellator.getInstance();
      WorldRenderer var17 = var16.getWorldRenderer();
      var17.begin(5, DefaultVertexFormats.POSITION);

      for (int var18 = 0; var18 <= var9.size(); var18++) {
         float[] var19 = (float[])var9.get(var18 % var9.size());
         float[] var20 = (float[])var10.get(var18 % var10.size());
         var17.pos(var19[0], var19[1], 0.0).endVertex();
         var17.pos(var20[0], var20[1], 0.0).endVertex();
      }

      var16.draw();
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
      GlStateManager.disableCull();
      GlStateManager.enableBlend();
      GlStateManager.disableTexture2D();
      GlStateManager.disableAlpha();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.color(var0, var1, var2, var3);
      return var4;
   }

   private static void endFlat(boolean var0) {
      GlStateManager.enableAlpha();
      GlStateManager.enableTexture2D();
      GlStateManager.disableBlend();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (var0) {
         GlStateManager.enableCull();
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
         Tessellator var16 = Tessellator.getInstance();
         WorldRenderer var10 = var16.getWorldRenderer();
         var10.begin(6, DefaultVertexFormats.POSITION);
         var10.pos(var6, var7, 0.0).endVertex();

         for (float[] var12 : var0) {
            var10.pos(var12[0], var12[1], 0.0).endVertex();
         }

         var10.pos(((float[])var0.get(0))[0], ((float[])var0.get(0))[1], 0.0).endVertex();
         var16.draw();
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
