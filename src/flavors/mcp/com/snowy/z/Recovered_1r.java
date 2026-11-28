package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.gui.render.Fbo;
import com.snowy.gui.render.GlProgram;
import com.snowy.gui.render.RenderSupport;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.opengl.GL11;

public final class Recovered_1r {
   private static final String MVP_VSH = S.d(
      "Iy9Wihafy2c6I3/nscGBCg1IRFJNbzhbOxygXa3lTEL+28cOucxsOu/3QO+Yvgpon4TuBrK199rAO2N/oGBhDIIu0zB5frUcYFj4h2S+D8Zc1F3LxoKO+XNhxlCxjXXwj/v2B+P4zkmXDhGC6cvIrtgLlYGNS3rgSOQUPhRTA+tKn7Ltixkv3PhAJT+YZNOUOuShaBRLL2I9ctbdkwvh2rWBGhJGIjUOHme79qo/zx/FwitskytyzdhuB+XZni7NY/b837L9Agls1kxs5zzFZFMxMFiMYBCUo3AuKpaKbSn7UJww4NGYrnyRDoYutJaGchAu3kWT4uVyjbTkg5BvuAQL6gCHH6Pzj5nAw4VAd530P8GYLtE=",
      -1969248297
   );
   private static final String FLAT_FSH = S.d(
      "g6eySD3V9oX32LEKOQKtzm2UKe8lYvBoVU0ijSaj6DwT4hn055nGCUMnt41dToTtLi1tJreR1nq5uGzqQBmnJYVTJcrjf3tVlos/6L8HqTR0/BONchAMAc0uMpNj1qQAFe8k3XwNGqVmMISVJkEBp3kLVoGB1dzREwH0xhd0vkeQVLGN6Wfuk7Qf9fxMXF76yGg6TkJx/1qUJ25eHtoXI7FCJSag2wZW8EkxoyFFj2j3zxOd0nkW7KIBehZw5Mxuclrit3aDt4zL7qo1ZpEOiwcMZFvsprQJW7sPOu9Y327PnjfLyUB95D2LdqEaYUCt4HKvzvEOjuYmz7va8KIJns4MpGfujx1MOP8rgIKGVobiEiFUOGuVXz7v1d9cNBsOuL0GGVVZ7bEyKGZzFCP9dDHFYGXGYkTWPAFTknhLKYVDdKFi0xiZPXgEe23fWFx8yc1/PYBiIt66FNC0w9PMcGYKgNDJrhwAj5ALM2dd9RR2fTVn2FSybeUMtTK59qIU30sNNxqPBBbwjlVr",
      1123617714
   );
   private static final String OUTLINE_FSH = S.d(
      "2Be1M65ZsiVxgCHjBzl/a2Cp0OCOhcE2Be2eDdHVFlhOlmuzO0zaBuvsaiWz+E4/P1lzLfLM01p5DIJeHWsKWOVYOh65/bBiGJA+jrFrhu+1ZDVMwSjqHBuLUEFgTozIfsw9lv4rn4xpAvtYEzeNDLDGDUUInahXEWtK2OFgU07JVTsWC4YBRUqL4cjxhfdyYm1l17nzjM+x4eNeFtwKTr9k+3KjiMvhkOXz0cDPSn7E9fhqdvJSnS+tliWIxWLzrn47aVtAE5dCiLrPhY8GCIaxBIX2tgJKUkW4OWIvtC3MSyz1MubHCL9qDIRnnED97XG8FvkvybGfkm5Tjb47UQ9IEBi2B+ERXMpto+8b/zIh6CvgfogcZam3snL4NGGUAQrrNmx77rpvMDz03yKcNAkolAqFrNbmye7Ke0s1ZvVOIAeODu25Fl4Bx9h4eBR6S2jIxNGgNWAS9Z3TxDYKU1ENyHqBKshJCY7Jv7TpO5VEqbcGSaRWBi+dfx1wtWXVjWH92vyEqpSgQOLk2n+m+BXyIfcJ9sxwheo+vloHd7kjQEOIsYnTBjXhztwnT0x3Jci+8KjAJAmK1ZaV4ec/bOf8SOUJh2hDG7dd8lI75sHYp7K1b7MQ0p5zg6HZKVFYhR+FOYrXJpuruCXq7aDGAT9tq1ific93uCBjUDK/cXexSfqpdpDpHOCpJKYNdR8f/uRWeWOmsEVaMKqIm6XjtT6lajgi2ERmOq/44YNmPh8Zy3xgPbjsXKDroz6CJWJKuhX81OeGbhzczToZkGoXSSHj6SdUGnISMSgcZPbVcmkXloOGnApk0tfdaWt2tVcLWCL+SlZFdcNhr4AGXnOOc2t5RvguR+qplBtySF7G2Cxpu1useThWH1DUQMtRp6dZn2pCS0HlEv2RdVfQWXM2qSBU0ON2ssg10MifCfbs7JuXKQnrN36qJmd1zBha0M40yKUQ0YvBCElcF1HCW/fA1yafCz1GslxOe/KtqHJa0eVYj3A8vtKIVMqMfPR5B2+yYMLsLcKWS04DR6eUVBOs8OW8lkwjVfgakvIHCUngNo6y/vdB46qknwcFuXa4p2cK7PLjDH1D4T9cDqtWBOUTDRZ4IlBlsckeUsCqLA1a0cccTwpthTJBr/sOexGNOeA598tZj2WoNCqxkAgED5WJCVYYhuyRihgSJrgx6u9rSulCMzDfeDr8Gk3JEFyjdhxiX5CkCETmXCRDy4Jud9zyz8u7CNcwq76zNlWlxcrLfCGItjpIHRXAJqpfe71XdlG5sXS9tOQuSZE5PWzKFGZbgFqB1M87B9cy3zyhz8lERvFqtXQ2pO8C2fuv8erTsKLb8a7JkBqgDgpH6B0Ia2kLd9NA7P++edOqhiHGHnkqDm3ILaokcSKFTbOMBuhPO2IuTIxQ3o88TTOCIK66ss/0oSkfg/Gnbgl/pew1qBR97rWzWKpRWlGxChlb5HUWRFfUbDj7U97QI4lu1VhSvpfup/1lDVf3k1fDHbv9XZGTXBKZWXuaH4Owb/omDpkWiA==",
      582841942
   );
   private static final Fbo fbo = new Fbo();
   private static GlProgram flat;
   private static GlProgram outline;
   private static boolean tried;
   private static boolean ready;
   private static boolean drawing;

   private Recovered_1r() {
   }

   private static boolean shaders() {
      if (!tried) {
         tried = true;
         if (RenderSupport.available()) {
            GlProgram var0 = new GlProgram(
               S.d("syriLN6mYQHd3BL1cTg=", 1533128189),
               S.d(
                  "bpf818vUdgmKkBZP0lIJ8+OtmXPoEGuPVxtUqgdGPEOV3RcpGFMwwoIMnZ7f52mog7WMPBGhGEcsrxP9gj65iPwM1r+J75py5O6azai9LW3KeNOD+QqPcnFgSBdhVL5PCDe6/hVPySVDuROi13Fks7/X3XBjm6mpxRKmefgwDSeHppAuOTEq+cBONEjAoQC+Wpt35Kw81yRTESwGIRw3XSO7Q9yybqi3jvLGdAWxTvnnOUMt0VmOudMyMh/1tmdXTD4yrCe+D8IyjBWj1d2K/fmPGdvYXjT86QMosc0b2Y628vbSYdUoQZDuNfxd6jOO5sndUBTvOMHsYVrO/xpENIsI85s4siE159rHD5QfsEiMGtugM/0=",
                  1136756750
               ),
               S.d(
                  "UtWkMEBCLj+81TP9XeOzskuS8NG8woYoNc/k6JmLeZFQndCT+NhWc2OD3u5YCYqpDVXuKTaE9k8i0PdFA7w0qEuh1tMYBCXuBNVzsjYMXjWemsi56qcJtzJVXIIHzHhMTzEp/XmX1Fggl2xP2dRnv96TpENQc13agxLBoqMLTA7x9gNP2ZKKOnPkrk1oIt4M9ZtRdu0uHPUoypV7MHuGu+dEt3BF0ijiGRlHRnMfp6MARTx1ZvRfftXlUV5povwNEzv2iHjBWemIjCsoOThNNIxBfBlzeJEajd6yKk+vQUPN9/rpnuKuJs/gwVga/S4R7cxDAfZVxx8wfgW+90jOyNweCF56BKRXcmyDgrioc3TQxLfHKU3x7kvguvkR6QweqG7KdnMm58dlQMrE3vPwvKtVFA4ye3FwCGnzSGbetnmzCIs8ZYJCU8Xv4Cp1XkyqmXTi3N7/TO8hP1XJVAHy58Ex/4UdExRtnz2rYsoDy+xbEHX2q/BfeUXynSgNr0IneUTScag4fJIa3x6F",
                  -526590357
               )
            );
            GlProgram var1 = new GlProgram(
               S.d("WkUoxYcavzPpvxOd0pvecyVJVPo=", -1565295501),
               S.d(
                  "vDcP1bB6M+EYFVCHL5MoPdz8dsih2hmRHy7FcI7W2lf6tgaTptPidn4+u+wzs50X+PC8M6bubxbejQggxDctsJDFSf7uab+nlPDso4v5U4P7kGHGl2+JYorwq7LXKelYmaUO2Of3Q3hwsjrH0c+Yq4bNG2ZgfmgnAS+YeqLYCF6rOmJHTE1BjXMiZk0Kc0keQWF1H5ts+EfzPjQrHY+ffurE6SpDRK3OCChW4Yj4LiJdeEUH9wYTllsRDMjfsOCGHMj+UCImlu/J0HrtgyuZcShW6yrIlZix9+NQzb1C9qx4Y6ljHH/STzJGBcMNGSnqUwY1T2YlybmrXLoG4CBJiuKavToY9P3Gyx4J2Ave6WnLayZX82g=",
                  649918534
               ),
               S.d(
                  "NU2zEtUQYbu3RGUNIjoofSILV26L4Vb1huSiNLEGe9MiDfpyDVACYFQPc5BneMwtGCkUZM/EJaJ/UcmrbleKzsOqjydKcefq3KcTw9jb0/rBRNeI3dTXTqsmQVVpwBpegraWqOS06WGGt6uoKEuHWbsXLf6ag7Z1lCWeuruqzKujVLM/PZXeuzjFxCYvHoL+uCQf9GkrilnF9xojoD5Elh5e1njNbfDAcUlVnT917VWjiQFMnhxg9cznTjmRNwcyHSVmGKMLfad8gUAwHhgExjjqe+3f1O7oYn9cHgY3S5K+udIfg0QUdaZaWTlGlr4YD+o6w0UxYbyDOgMnjfSyICCycn5Y3gz6Zx2hKx/f8jC5ee7ZdXki7gXXOFAcDPCI6n88EhGAUv3K0Lu7zjuUe196OdYDNvxLT6Q4rxvro25x5qV7pvitBdDKHfhAGxSlrGJCCPw+F6sGgWQ2ZbhCtW7RIQlINaiPeQ6/g7pGquX4MUW4wkXfTCbfq6eWrgIis3jKmpfTybrLHh6arFLtBgkiIWjBNYkGKD9QFNxTEuC2IqkA7u6DyEP+sv3u/FH/NhyBuzg/XL+D2CyfgbORpe5Q+UFWYdLgPidksC2+fG20b8ZpU630tvXY3KJ/ADUS04KJmHvm3FJnEh4MEeoX2fVMSta8bOE/UXr6cFRRuo0v9nFO0BLVFel2CIhZ96I8sCewb3u3xmFi/5BvWH7LYIiEEie3RKcDYu04GS0qQ2j2KhsvYFfkR8B1OD+YC9zNGUEPe/AGpDKJAnAAf12tiRQhGuqOoeoY8O/6vcJ42Hhhs/chWScbsr8NhjWB/YUzZ5NgKXqDkKUx8KbclK7hf2sgfDrHGRsw72gbu52S6beKJ0CEny+khNC7SA1EOyWQ+rWPrMahJ7aG+dsN6lQ9WeO9MFe/HkMlOQAfw3osAFVFYOkxc1+pNdgkHbHt5CmzWtXyE4qQk6fiqhwlxGURLxJGfoWv9wXwXZiWzQVe1xGbRZDZPyItvFPn3jRB0LsFeWjuTcuXC06BD4AtPuyC4brzfbWUkoueXEzd6wpZeC+BYAegKw4u8uK+r5YT5iWGDppDYIB2jPS1zwIlXHMItspiWkOG2k3NScLApN8MIsjaIoIuwNjNzEwWuHDvjr8cXnJPqVz29/0NNhOHBXL/OkR4S1NHYShBCOA9DDozeR90SYVPqyW7bhubJOmZ5fe2uVk5JZx6Thqn+R8Uvb+jSuXe00vpQHhCLcNJT6NK0jyFmHr2+78kddFScQlhx566jHn9jwVc4WYVW3rKhTO86wZajnzFSG9JzPpI6MFhqXXY8aGFiibcMq5/P5YNZEjeGKsZtKtXz5EhEkWvXH7CsDdueBUOO/2jeo2AvDkrRcxg6ESPx5ic+3YMdPvEDYqp6iRURWFc03GOT4t7BnhH7YLdOFrHDZiyYiC/Y45QvNFxGtpMM2NP9sJKM0Oa6c2EZnjJBht8F4ThkYmrxj7ZI5LlNcDzvRl3GZ1L/ety7TtGN+zfCwaV6ejjikvJuA==",
                  -302376932
               )
            );
            if (var0.ok() && var1.ok()) {
               flat = var0;
               outline = var1;
            } else {
               var0.delete();
               var1.delete();
            }
         }
      }

      return flat != null && outline != null;
   }

   public static boolean drawingSilhouette() {
      return drawing;
   }

   public static boolean ready() {
      return ready;
   }

   public static void dispose() {
      if (flat != null) {
         flat.delete();
         flat = null;
      }

      if (outline != null) {
         outline.delete();
         outline = null;
      }

      fbo.delete();
      tried = false;
      ready = false;
   }

   public static void silhouette(Minecraft var0, List<Object[]> var1, float var2) {
      ready = false;
      if (shaders() && !var1.isEmpty()) {
         Framebuffer var3 = var0.getFramebuffer();
         if (var3 != null && var3.framebufferTexture != 0) {
            int[] var4 = Fbo.target();
            fbo.resize(var3.framebufferTextureWidth, var3.framebufferTextureHeight);
            fbo.bind(true);
            GlStateManager.disableBlend();
            GlStateManager.enableTexture2D();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            flat.use();
            flat.setInt(S.d("dpiRThBQS9o=", -1731017011), 0);
            RenderManager var5 = var0.getRenderManager();
            boolean var6 = var5.isRenderShadow();
            var5.setRenderShadow(false);
            drawing = true;

            try {
               for (Object[] var8 : var1) {
                  EntityPlayer var9 = (EntityPlayer)var8[0];
                  int var10 = (Integer)var8[1];
                  flat.set(S.d("Sm/tzFl/PAa3nvEN", -2016776215), (var10 >> 16 & 0xFF) / 255.0F, (var10 >> 8 & 0xFF) / 255.0F, (var10 & 0xFF) / 255.0F, 1.0F);
                  var5.renderEntityStatic(var9, var2, false);
               }
            } catch (Throwable var14) {
            } finally {
               drawing = false;
               var5.setRenderShadow(var6);
            }

            GlProgram.stop();
            Fbo.restore(var4);
            GlStateManager.enableBlend();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.bindTexture(0);
            ready = true;
         }
      }
   }

   public static void composite(float var0, float var1, boolean var2, float var3, float var4) {
      if (ready && shaders()) {
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.disableAlpha();
         GlStateManager.enableTexture2D();
         GlStateManager.bindTexture(fbo.texture());
         if (var2) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 0.22F);
            texQuad(0.0F, 0.0F, var0, var1);
         }

         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         outline.use();
         outline.setInt(S.d("250R+4l/2vM=", 1355812830), 0);
         outline.set(S.d("ZAzptgDBOFTHBF+3", -451275354), 1.0F / Math.max(1, fbo.width()), 1.0F / Math.max(1, fbo.height()));
         outline.set(S.d("qarOyFLjhpQ6//hj", 1681988948), var3);
         outline.set(S.d("2xJw7D3NnqoLcCeY", 524182982), var4);
         texQuad(0.0F, 0.0F, var0, var1);
         GlProgram.stop();
         GlStateManager.bindTexture(0);
         GlStateManager.enableAlpha();
         GlStateManager.disableBlend();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private static void texQuad(float var0, float var1, float var2, float var3) {
      GL11.glBegin(7);
      GL11.glTexCoord2f(0.0F, 1.0F);
      GL11.glVertex2f(var0, var1);
      GL11.glTexCoord2f(0.0F, 0.0F);
      GL11.glVertex2f(var0, var1 + var3);
      GL11.glTexCoord2f(1.0F, 0.0F);
      GL11.glVertex2f(var0 + var2, var1 + var3);
      GL11.glTexCoord2f(1.0F, 1.0F);
      GL11.glVertex2f(var0 + var2, var1);
      GL11.glEnd();
   }
}
