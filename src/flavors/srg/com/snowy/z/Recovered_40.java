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

public final class Recovered_40 {
   private static final String MVP_VSH = S.d(
      "/YDUudGdkO4BnVN7u5ZFuRPq64cLxAIofulsl3S1wMJNzUFcerf6OurOcL086pspYEsmYyaVVxYL8aC7I+A+oB7rQKFCwmu7l8nS3W+OIHwHHUadcDRiM9/OzMIYsvGR2ni5BYwzdbYyC+azpnbsZRMPg6A7mPi325y1/QRNxOeNjLIwc7lHjDvZm5pwDeNMmBSJ2gI5FFB2c+jY7DkXX5KhI3+F8f5iriCXU2aWh6dqKYfPH+4qwN7E1EubB+rL83rbwey510f1WKPoEpEWZ0S5SEA6AY9oHl4HL5FRqXMR8DoFbMoi4RYzEqVFsckVz2Ik8g8nI8jC+qFoZR874WabAwE82O6kkJp+hagXQceesTe2uhU=",
      377150144
   );
   private static final String FLAT_FSH = S.d(
      "3gm/NXLRJ1IspYzbKb/BblERbimWh2sOBZd6CaG9DBV34EV12AithObmx4tmgOUYzyAqH7xY4pPJSe8FP6EWu/YaD67akvrxIcAWI4beC1Pk3mJWBTHqx3FM+G+SJVzSLIRjDjX+JoFfvDldTZjGLUSAqt0ihr2Cw38sJ8lORi82Frroh25Qz58xZ+Gl4GxLps8frfEuaGcgCoFhzXgNbf2QcILgeDCptZr3TtkEmiA0fbT/fzapuhAMVEckKI4MjQl8dHeTuXr624NpucHRrXoWkPRVmm1qqIYbGHrKqVHbO6uwxLeEfkpPazfppYhrjRQIviz1G0zG2z0Q6H8aGDiaxxSrQtMToGIHwZQetPR8enefWwuX3W5pPszF9IaNm+VGl+gWfhyxW0VcRCWUL9g8qjVJb+5Q1d0iINqRWn0Qjq+SuElAJ7R4I84/u7+sgKq8kWSU3x/+dnM4DL1M0aStzu0ft2CIvtwCNGBD1/tG7v7y4LUS5sderomO91wQV8iVzJhauXB/U4oi",
      -724496325
   );
   private static final String OUTLINE_FSH = S.d(
      "xQu5FsoDBpSNSRyxgIZWQn3LxjzBJ10mKX+iNpunPDKoUxoaTYfmquzD5uAauGFZB+ljOD8QHDre6Nn4iZQh5Qy32qwQqUZ7J8RXKri7BnRsNtqe746MyiBnZTADLt/mLbmL+sw7yrrkOAc8caZ2iZ27lQPNb3NjzWnq+c9R/h1Ku7XeiynNRsFyY7y5xwu4KzMPz9EFi+TzRFWVEGpI06uepiJC1d8gVhqLfXdd3pqGVkvDO14C6VPHa3+74elqbaN+6jSU2si68G6QcQG3PcjOr9KN5s31W57rXQPvtCp5Ii/s98vakhRR+uCaQUKLox8c3QwrDqP9yegU1KpV296nj6QMR6u4XrMEiQuPXZ1BAws0Ry4MZzTNeBuGNgBLzNggabW+P3uIyarep9oqIdydYw3rxX6BSTHd13NHsFeClV0tF2J7M0YN4uhYVp9lo9QVYtDiFgoMZoxigd0ipbhne0DlnGq/VZ7YrkoLG1SDW3/u94lVwds5G9whVfgub7jsx4UYSZI54TVEXYn1NBtnYIF46aCotbACKIQOqyeuZf1hvv/aMxaV9oEOkkV1guUyZQndea2hf77NT5qTEPuN/Sp/ghAHrGOIX4THI57wV7eQ3SBbrR/2F3t7nSNa/d4hfs5C/xbLHPsxGqqaWGbKcLzky6YmgZhHXXw12HBPr7n021ckIrwofxKs4dvgqUvDcU3UNun34hx0H5kScEb3ZIfB4wiblHqPBFii8NPcGp8CnbsjkPIVDtI+jMRrWiju1YdzwZ+rgilIH+7p2dKVEa0zMJ1TyL7g5YwcMoDH62I9xNkqv1hAErAVi9L8ENbDA+6C6q/rKjpkAH3eG9GXrJCAhFC29cqG0blTQrpqI7OrJkPeHmj4IGNduil9W9u18J/GDF1Si04k/rPxloo1yOHhYsXEFIyyCSvblB1LAgIT0KbmDMZZBV78EK4EjjFP8vsyOfjODnbrcBM1KmAuIcgxSEyPRzTZ2GjRoF8fSTS9OUIqUs5PkgQqz7dGwqqzd5LIOBVmTwfaI+Kym1Ecc/bl40KN0DJbudzVxJFZyDcmEa867xf5d65OBJgP3h59LIS9Cm1kpWIohdUAZ9fBfPONowPx+aD9obY5pKJLqWv28OUnR7uhjRoBaRBzojsslft/o2xFVPuEFE8DRMg3srUQEP+Z/jdCP9/DRqDD9wY0jn/a+E7o9cV6OLXDVBTgO8/63fgkGUYrf0SFfzGkEvc9nI48fbAqTgFlMUcfo6b3iCVAtpmkDOBh7MSDTaBBw8ajCWHT6ApBu7wK2mzfmtJmmnSXuQa5GOK3aNO4pOE9KUeV0dIehiSXwEYCnkSQEJmlaxh8XRlnfpipuZcWaAqW9VytTU4VN7M3H1CJEvdKiPgY+293QbS80GIWQm3RxCb3D8aVB2liatl5IhziTXkej5eigVkrw2vDK597zUq5tUVowESZsh+tbGqkp2uZfYlnf0zg+Eiy7DBxtDZ6bkSEUO0PHPAnpoMp3EMnCu31kCuqGxiR8CQCzA==",
      -1613383999
   );
   private static final Fbo fbo = new Fbo();
   private static GlProgram flat;
   private static GlProgram outline;
   private static boolean tried;
   private static boolean ready;
   private static boolean drawing;

   private Recovered_40() {
   }

   private static boolean shaders() {
      if (!tried) {
         tried = true;
         if (RenderSupport.available()) {
            GlProgram var0 = new GlProgram(
               S.d("a2FjrXhorMmr28CROb0=", -1416543150),
               S.d(
                  "9p4DGPw2HYA2bqgGqE/O6c4xj3YV19VLhOg9bdF081nsUJNB+1dqBjHNm9FYlzRzia6vQU0amLxpmtb2hzGbM3QoeEBCe2pKvo18PmyPUdscIodFsCB9xNd/knAgrX+O8HswvBQgQIe+C6gLCRf4XtCdP29jGdCCkZF3a7DHOjS7hY5vT6AGutRsbXQAm9YGyUW1lZfsnNd38lUYuRX/h6lH5Rw/GxlL4MJXw75TGsjwtKN8SqmBx49gXX32krY8zJOBCQsMBFXRQ0phPN/S1zbjKqYf9vv3jOMZNelJluXPnxvCAap7IWmILphgDkpqqwgFUXKcz/7lNaHreybKXc3Z0N3eguLSw/cUrJ42lUwXQV0P6ls=",
                  2052269951
               ),
               S.d(
                  "mqkzBiSs2fx+oDLodleVvZQeXRSIRur/6ra8ZKoSx9oCC/5sWWgjDe2IEHCs8jU5S04d2KCAvvbR16eppKrG+mNQfKn18RISmwajblo4fMNr2EKQkXbv68TY3U8+6d0rZBwcorH4Okg04XYFHgLRBjuV7s7fZUNFJJcnaNR9LC3LbFb8YAQ5ZLluzJT8oAC0JoZuCS0/IEa8mlU6BboWrta2gmWsdmTEzvCXnAuh3AcrDAUSo25PUv0U4Dx7nbh7i7Xg67zRQY5IbnU0QX/QRzplA7P39Tc00D7MW5H/BWkv5/eg71T9M3D3hCNTA+fIfjtfQsP1WJ64H4h+lX282q6BM1ip6WeW561sd5wACoa0Sk4WPBcQ8O23Kg0CI1+lSdjs4jWVwI00htJrOUms6yflmas6p/1hsA8T6wNh0LnTfaAS3R/TcBnsvVgWsUTQ0vbGiRHtjUlXGBfDRie/2Pe1MTwTjszw3VFbD9dmrpWT2Che+PXILFuVxKK5R378GMjrGkJXTaDc7feb",
                  1093682454
               )
            );
            GlProgram var1 = new GlProgram(
               S.d("TpBg65NigRXhDbWTSeOEwa73fBA=", -1491834607),
               S.d(
                  "ja322ZIAlIEbWd7Tk9OCUiPCAQcxuomp/dNgxgAYRdT5Hn6Y/wAmJaYqSSW1tfSxxosjEwOxAHtJEIBJf/vvODd7sPpkJSm6eOhJBuwBeAiu2Foe+CoT/XZVxO+/7tZLBulBRv4yXb+Vde3mbnZGypuDDYsmhfp27Cjy9q7ykdQfz6Gyn1cyJUqQQZngfqOSlRxGHqdxEEevC/7LZMFhHC1reMU9Iw4rgOVidId4hRRjggq7s/fWevSYcbCfbDkSK8x8IoXz7vlfrwJ90582rTcCP+9UrahPQ4XtsxhsUcuwivhLyW8W7oLcw8N+fsqAl+MffXlUI9pk9S/YWnG1wZiOWO1ud6z+uzaPxypWmFdLjodJAnI=",
                  1003176619
               ),
               S.d(
                  "WITZrpXOqGlrDQU9Ah4eP4PRpcdfTKouJsqUPO2Dugc+Lul88gLZRoIQamxOD4ZbLctExjeJ6KYyf3VXA8s8vmJwV4lUfJ4jLc8Fq+P/fUrb0ChD6WrvrFOAIUxx/ta+Ga7WA1lT9Mf16i2bjhE9F3e8BPDKxCv6Bt+GkJzQiBDMNnl7lQoqXe7/CF3WBllNbPXYiMceyROmi8KFQvzKRgZBmxBSOMc82CCRhsqi+WwFYUBOlXjelGcBwKeMNN+2RvObiHOR6YcwP/kv+gEciJmSJGV7f7nAgzTmlp2CX2+C9YVTUhWPPJA2Hi7Xca2PhcYtIAg0v5lpMbYv+b0yCM8EcmpQixqmovAzaWKrws7wi5vxejI7DaO/zVAnSC5PSh8SFv7g1KkdqZtBAXhxnabN6utepPvZtQArGXCDAA5t0Jm8nxbMCBHM7blFf9kdUUsTbKhcU6Luj2lgfYUnFwrcWAf9vfw2C6YV9QUM6USvGY4linwcu2ZbJf3M5nEhmlSn3DyLd7PLsk3wwDiKI3VrYt0CNqITOK7WfVrSijL2xVDD8Eseg4Apei+TTGwFJOB4p3uwQTXda3LyMwJaOOUz+/8ZzHHnoLAS1+099VRJQLv9SlG+OZbkSJtl67JWPmY3nIUqMsLCxwHroXC/iqhPw1KYOhS9iwdgOl3o3bo5AktlfLT29P2hCpKCju3CRNNv6mfB9USxlEihh5wD+J+Y+xuEF1Vy8Tasq6nv82KUPF0SnnleDSyRvsQyVc5TClvlI8btANEw7l7juV4eeha7QPVzU6KwbOH9hq8Cv+85dZFKanSZK2ognxIWSppX2NMV9EDBKvR9maWNFqqIDfXSWYXDUUFPhreP0x/s5pCOVjRU5R1apiYQaXIvBLGcxweOTA6oLoY+ksJXqAw6wWhhi1eQIkrirXNQHQ68n/4NV6SlcyHn13FJ/KRUqKQBN6DNWyluhmIveDZ6Zq5EjMF8O5JM4xzN4PjKM7ACpy/0lgNvA2OMS9QG/nqspFRUEUi5qy8obiF7AfKdHdc4FlFp2AAMbTI7iT5GBI+LidRJgK64UOCtmLyFfK7wX8k0sAXId5rXF01o+bloO+6eArXyVZXElHwdklzD7VsG64AwPHJfZR1ZQrBbYvPgE73hPD1Kn8upeeZemvPHzxTNR1x789qHnIWSye4sPOqajoA2PIWwv90qe4jKaRX+tHEr9R3WJwk6gtvmdBSBuitYEyj3G2gUawqTzhjjSW25kRSMZ4GNTWkT8XjSb6qCEi729W9EbBEX0W48NnmZlkyENDSss7IPvkrtVzJI28IfNrVuajlYlE48zDb0oYTYhIiVBvBQq6p+xg5hb0ukfbFl1pAdc8o/6rhy+Zx1MMEfzck7DwSxX5Ko/jttOffziQ1S0inADxCls9b6PLBSkYZKc/nP54Frj/tFw43/EMHdHBH4kViAXnAA9UHxbOeM2f4zXun/2DjmrW/w30Qlg8mKuCv43ewUpOaWJ47coQ87WeY6rQ/94leVUSmGVKux3w==",
                  -358136661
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
         Framebuffer var3 = var0.func_147110_a();
         if (var3 != null && var3.field_147617_g != 0) {
            int[] var4 = Fbo.target();
            fbo.resize(var3.field_147622_a, var3.field_147620_b);
            fbo.bind(true);
            GlStateManager.func_179084_k();
            GlStateManager.func_179098_w();
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
            flat.use();
            flat.setInt(S.d("cfDfJumlX/M=", 1326664594), 0);
            RenderManager var5 = var0.func_175598_ae();
            boolean var6 = var5.func_178627_a();
            var5.func_178633_a(false);
            drawing = true;

            try {
               for (Object[] var8 : var1) {
                  EntityPlayer var9 = (EntityPlayer)var8[0];
                  int var10 = (Integer)var8[1];
                  flat.set(S.d("fHCtUlgd/QsSQuIN", 6001841), (var10 >> 16 & 0xFF) / 255.0F, (var10 >> 8 & 0xFF) / 255.0F, (var10 & 0xFF) / 255.0F, 1.0F);
                  var5.func_147936_a(var9, var2, false);
               }
            } catch (Throwable var14) {
            } finally {
               drawing = false;
               var5.func_178633_a(var6);
            }

            GlProgram.stop();
            Fbo.restore(var4);
            GlStateManager.func_179147_l();
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.func_179144_i(0);
            ready = true;
         }
      }
   }

   public static void composite(float var0, float var1, boolean var2, float var3, float var4) {
      if (ready && shaders()) {
         GlStateManager.func_179147_l();
         GlStateManager.func_179120_a(770, 771, 1, 0);
         GlStateManager.func_179118_c();
         GlStateManager.func_179098_w();
         GlStateManager.func_179144_i(fbo.texture());
         if (var2) {
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.22F);
            texQuad(0.0F, 0.0F, var0, var1);
         }

         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
         outline.use();
         outline.setInt(S.d("Vd/TCeW4ed8=", -2051386461), 0);
         outline.set(S.d("r+yNmGPWWTe+mWR5", 191695450), 1.0F / Math.max(1, fbo.width()), 1.0F / Math.max(1, fbo.height()));
         outline.set(S.d("R0PugVRJXgZFsGEJ", -890290753), var3);
         outline.set(S.d("wR2714XLNqnZ4BMX", 1742876908), var4);
         texQuad(0.0F, 0.0F, var0, var1);
         GlProgram.stop();
         GlStateManager.func_179144_i(0);
         GlStateManager.func_179141_d();
         GlStateManager.func_179084_k();
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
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
