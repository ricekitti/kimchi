package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.gui.render.Fbo;
import com.snowy.gui.render.GlProgram;
import com.snowy.gui.render.RenderSupport;
import java.util.List;
import org.lwjgl.opengl.GL11;

public final class Recovered_40 {
   private static final String MVP_VSH = S.d(
      "JajFYJLB0OoP/6riumAgV/bvLzMV13//GFphVwqVMVOurB1/R3GCVo3JRD1lCnecjuagOvN8uSmi+wB3Af+LCokTbqVfFSdtfc7z3MHluI+T5nxfloUpdPJUd4KRU//ouKqYwnXYc1U/GYwvVpPWLvcmPyqjiNM17riwmhgypfe2Z7Ffh65UJVWTVz0prv5+ebUbf2sjCU/OHlRWsbRPGGJFrfLdI1hZOKfK2JzzhEFndJkjNVPObc4bw4WmpmxmhabtbFpTBcXfO2YLJFmTQk67tewLbaZl9D/6m+nanlDk0MjmtFmfM6Ouqh6SkNn9h0gPhpK+gwQ63oOY3qW6FlO1QD1sinXDM5UfSyoxw3RFAPLesxk=",
      4227718
   );
   private static final String FLAT_FSH = S.d(
      "ExA28xw0a9KxJkagpt1IMwpAMRHhJ/hqCwji4Cg7Edk3ZS40VAULFW5RFM1+AC7XLde4lW+tM5BiOu+7lvxanlXGbQRFg8cu6U1sZQB+xcfy/p41LqkK0U66LRSLi4FKXB3axWlzwlbae7EiO5nllWboP1CD1DJblaUiDDwxVtkfe/2RAI/9PuqMJONmfNhUgi08ZZJ8dblfbflB8GKpR8w9HfMinTsreAuiX6iZNkmT6SdiIHlmCqG5f/lVC8HROnMLGwgEGN5qEfSmteAHklKiLi30MASHacgxAOgYkbDh74XnKKfKjxdlG/jQOUdtEXmjph6VpjalFYrLu1qAIqr447LNX5Ly8yCsvNJxe218tggG67TX+QrPGHg0LKFGn4AFGQ3xlO2JuDDOxoDG01A287zlSJ00+kEZehZfN6L4tSOepGd9xOxzAPVTvdL76SrGycwcriX5FRCbxsQ5CnG3j5eDGIp1vN18sSaOadpgIHNykYAHEcl8c5ip4eb51ElYi+rjaCjqjmbM",
      -1703871134
   );
   private static final String OUTLINE_FSH = S.d(
      "qq/AYXw05on1+bmp12BexoVr7ISK/W+o2571b/eg4YuJgK9njETaQUrAfGy3kqQ6QaJO/PScVT/oW7OH5aZHhRdGRm212M5zvlFmIRFSWJ3UQoRr576cwUHsHDcfQdzOf0qY2HrFdw+4WjE7YCO9OTX9N3WVu6bxahaXHyyREcxRWExwiHUt+fKueNgfBi/eVeQtwdWpaslfxWJ0y1qMvsT8TM+Tctn8KC+AYjVBXqv2MQy3z6cNsPor2mqC/7uWjex7ShpgfBDAa10Ivo6yj5KC6r5VkmB7V3d6WclEK5QsA2zW+/ZmhBzaBk3zhI/78JjM5FZqEfg12tWHORLAw0Byah2cWZk9M0wU+V/bJ5TadoeeBBaQSOt2yzAk8CfCCwU9vDsFOagmHzYJeaaVb6Z0F6r55iSFYZKD1yD1deilyaNXfUs/15UGvZnFE0CX8YbAdOjgySEUDU/Uhd/4Y1TTpjXnglo+5bn+0MQx6b+wUlAn2j5DRk0WI4kBGDQbJnu6NDliF4X/AvH32IisebDLJUVTlN1K1VYcTGkskWAtz3zuX7HO5MF59+viU7qU9KpI+g+/T8TxbBYZzytVaPy5GsaCeYPR938oXwTSviilF5F/ZQSIZJnLO25qxFXp/QFnDxWTmztPEem6AZOLIxDV82jr0b6i9b1HJ6UQ0Fa5JmIVHzsn90D8T2SvHg9Q8G+O0Kz+WsJKlcByh0N7oT4X+WMAmGCwZ3oyDwmk7sc7Lm2KRHKhaG+/DW1iPzoIBA5dcBwoyphkAGJBHACPBOPUY3D8jDIfl1XVOTvAhFpl5uHnJHrEND04rsDNRVTUuW5S+gM/SG1NuDAygExvLj4mAWGHDgHT7//ULJDyvnAc7MEFAJ4cNM7P+6VFseImdDV8+QERLJJqNs9Hpe2ugJXQyrgy2PPm30HbAgIUz2+j6d9b1HB7/iivGRsYB3tBfbvgwl30VH4KjW/UURkpMGy5YTXZ2uejx4UT1MGpXqWhLpAcvH5S9++lTlt4NzgUF4kw7SeLr+eR2hDBjzXTLLtTJz3quXSA/cVBxGyE1UggA3gomg0mz3GYvAY6pSRWLZt2tp++fWhC5x0GMDqLB7R41Moa3EpL5kyStbrSoSv9TUpaaU13NfjVPRXxmmuVcA+TPzWI5C2VWgRd7/UJwNQKh/zIezKcKFopwS2W+WTdneZo0vHJ9182RV6XX3zaO//MLl++jFx9IxFaFvllAsSFU48mtD1+REKjMejmderkRxDGmzPGlMWK4JZnvpZ0DaU9GAxur/1nAuSKNF4DLcrbCdm5wkmEXJGPnTZajjTP5sD9trtON2AXmYRwBx0m5iucVxx4w2eh3NIdgSWM7RH+RF+PiEHwAXq48ewwfAOpUbNy9Keu4OVVdPiltqomWByX5oDwaBvt1K+/o9VaeUvkTyKH+FdAi85o90bBuC6yspddy2Qj3cRkywPSEQ1XgsBcYCt/xz8SiORvFo94Cvr1falPyzRW1ve8Zp+HgL/4PgszCghuJhLUr0Rwdw==",
      -1669443463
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
               S.d("gYytyReI7L2/PFaJpZM=", 1485493122),
               S.d(
                  "ZKHrusgx+t9fZIAQZX9BVgmJ6RaqXfC0FJBeR+0ov7vYWLiBZJ4WnMk8YcUX6pqY8WOm1LrUcYrrX+/LZ+QbMzC+2/l3F8wW5+Q9VXcJeE/fiaeOC3W2d1rF7/K7B1CMF2/KqafJocAML5UzFCDUgOLhv+FuTe+djucGEoOEIiDDY1jHbaaml8zG7HbZiyannXkMMf3UbOEAeM7v8126t/jI4wp4F/vEhqbi5uTYoh5h2j9k5X9Ut0mIAHwgbKpJjXdghGvldc5wxeygyPIUZxSBt8lMCrTMH/Y3fAsVGFAR/3WW0gYc4SyNSkbaGkygdMz6IHpsSUgjZuaLkwXEMwWBd3IG7EZI6aAABE1c7WLkgFBx6+0=",
                  -1918984364
               ),
               S.d(
                  "W7vUn8kyuKyf0FXsMHOOn7dcGtINI9e9Ms8wT3r0CQ4MTwkK4iPlt75rAiYoA3NC3UKf0utg+shIQG6m0/K5G/o1VQioku/sy+/RBUx5SKeb1HlT6WjIhNgEXpqacyz4vomUD7LUxC4R2CRmHUts4X+0r7iU1Pv9l0Rsrk8FxRMHk8Zh3W8tMtxaj6TeC7wad03OAIQgIngNOKrotzza4hgPRDc1cU7K33dW2fMhrul4ZNOs+/O85LKhk6oARskdW4QFN/mW675lFQ/BiJEz9XUg3OwlGa5QFZ4qCV7ZAXrTcGBa7vgPr8o3WMoPi032lpcHkY7KEpajJgVhuCpwDVEWiltwZM47oHwTJlhmJGkoz5/9FHSlZ6umNGOpOxYHaDTvlRiGE578axL5XsEI+P39PiVC0aw/DloEiKDCvbzZIcj82OhmmSX29NZJNCkrOqZBYVRq8N3+fkJXcO1HFqm+/sns8/p51H7QwKjEBWnJaKYxSrpd571HegcGIhtBmpmJqHcjUlJa78yy",
                  1064270859
               )
            );
            GlProgram var1 = new GlProgram(
               S.d("+veUBZZFCqqBAaKxuUNNsDDLmvM=", -1426670633),
               S.d(
                  "Z7ZWNg0KSqiDRBGPZvPa1XbIoJy7bm4Rw1UY3ey+NOZ4y08DW9iEyd5Gse99flZYEp4CsM6S0ZDv1cBA56YY8e3hcHxejANnapc6dzOKhzpnxfoeM4idlgAZ1pmNBYtZ0lGJdPOIHsyT9Bx9ol51xZjTZbPbgAvsRKLLNlxHj3UfPj1z3aVQzVmbd7fHQX9AoShKtkWpzD14RP/sSaFnTI1xfDQAE6ikjPhM99LgScLlEx3YWTZb7mkNvcWaG6OFe1kP8AzdGqfZaUDfeONvIJmJ57VajpfbErA0wUEaFTZzSnsZbaa2IST5dgBZjccUmoSEIYSq9SVR+L4Fqi2h9M2PfAYBPlJhienus1cgAtw2tPm1AV4=",
                  453229769
               ),
               S.d(
                  "r+ySXQrQrqCtLPNc5eAbBz/7ffzP46namGycKHw2NY9OETfscpfH6zcAFk2ltHZg6v34Qrwq3LFnRECPvQi/LiXk+ANUZxVelHtPRgzQeVjzheEigXhH//H0ghGJlAiPKDeGP2A0GVs5Ylu14LmyftoMT0C4H2+YVocTOfKE38SVz8o8BuiJPfEJeIbwJoAUIzR5JHoIz5HOHT6dSVv5zkUJphi6qidPYCdttlsDK0Q1txVvRUMc4d68uCELUPYJVnx9jU8evLUEdshXR9lDgZ36OYjjLelDvcCKY3YJj9D3cSUBgcKgfqDl8LH5aX1N4VGYDx+uPf5Kfb9Y8E7J0e8obIOskzQ5uVllJN/5d09d5llwomg7blLbXsWSD4KvHbtrKwLO1hNDaIQdxJ+R4TIMnzuYD3evybcV8I79XIAXgDwTtvhRO4FPVs0+1naolHiuTJphRxN0KJ9/kILVsMT7Lujwv/lQuuXvbEdfp6ymIgra84NMyB1l5atKgEoUtRAiqQLfBZmVVc1pNrwxoijhWAdUxAxnTYb/sIONmvDmc0TogHo0MRtcDnzeDfohdrEWsfSTRrHcWanIOTjGG7Kh6RX8iwUasx3/57IfQ3laJvQrAZdGem11Sc0VH4G6Iu6W42QWNp4B+IGcUT77Yax1fgrGdZ4k+dB4apV1wh2Upocnj5IqOQMO7xtib2UdIeFo55vfoHz9KkiFhALZ+qI8qq8gAgElqTyPFV+VkRQcdrUv0lMH0iy4djXkUMJJE3jLoRd1eyOO4wKnLtPX5GO0XmHfijMB3OkND/cFLCWYipC489sr0/nAnGtB0zcxbCYZziiqovbi6Tv+WJmdEf3XmJb0xu6Ln7D6SW6u9aHYD384nGnXnXvr4gm5lnAcWBFG7GG2HETFRtGqJY9BQf4O4ElAh2b9ZCjX97fxRrLhaJcMrw17AbfchIPfrx0kMlvJrSiCAz0E787DCjjxUhbQJroVi4B8a17jG3Y632hUFGgaW/eqYuHQ4Nmbgsb+lEMfamzbSPUoYWA8QeWghB6fNEfL7VLwq/9rUQoMXqY7Zcdj4o8CZxtC2BfID6L8YINhSfJTnyXIZLiA3SQhOxLBKKmmkrsqZ6MeKpjBngub1BTbb404sZAg3iaNnv9KbmAmRAscM16E5bbEyeIqZjiS0H/5uxe4qj89H29fYp7w8EWzYmVrCoLTGdr0VAdYhlh2wbF8rzm6C1offDFGtEh8WyI7+e+KuvrwNDzUlXT3QBNb6lrmb8pEm9WsNq0MQ3+v3eLA2VaAQuBZU56Ely8oocMxsAIVrrVS2HIEdSJYRw0dxdk+iauzhC/rN54KD94wX98UlOSSVw5wm+qtL7MKDTMWvj4L/PxbvJtHWoz3j/pn8mcNTsYf/FkJ4dMJy7qmAykC4hGUu6gQV30tgoLez2chCtAzvqJv/iutb5qhyjUnd5ZSXQXmsYwRajDWealeSRCSAoi0QKVpPYlfM8ku5sFsoqd7h8jU8FBWLOy/1/4TCmGIzpNL849qFw==",
                  1365306313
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

   public static void silhouette(ave var0, List<Object[]> var1, float var2) {
      ready = false;
      if (shaders() && !var1.isEmpty()) {
         bfw var3 = var0.b();
         if (var3 != null && var3.g != 0) {
            int[] var4 = Fbo.target();
            fbo.resize(var3.a, var3.b);
            fbo.bind(true);
            bfl.k();
            bfl.w();
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            flat.use();
            flat.setInt(S.d("uus4Aj2pW68=", 776665381), 0);
            biu var5 = var0.af();
            boolean var6 = var5.a();
            var5.a(false);
            drawing = true;

            try {
               for (Object[] var8 : var1) {
                  wn var9 = (wn)var8[0];
                  int var10 = (Integer)var8[1];
                  flat.set(S.d("OAznYwtzSiwsGCa/", -70471191), (var10 >> 16 & 0xFF) / 255.0F, (var10 >> 8 & 0xFF) / 255.0F, (var10 & 0xFF) / 255.0F, 1.0F);
                  var5.a(var9, var2, false);
               }
            } catch (Throwable var14) {
            } finally {
               drawing = false;
               var5.a(var6);
            }

            GlProgram.stop();
            Fbo.restore(var4);
            bfl.l();
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            bfl.i(0);
            ready = true;
         }
      }
   }

   public static void composite(float var0, float var1, boolean var2, float var3, float var4) {
      if (ready && shaders()) {
         bfl.l();
         bfl.a(770, 771, 1, 0);
         bfl.c();
         bfl.w();
         bfl.i(fbo.texture());
         if (var2) {
            bfl.c(1.0F, 1.0F, 1.0F, 0.22F);
            texQuad(0.0F, 0.0F, var0, var1);
         }

         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         outline.use();
         outline.setInt(S.d("1GA9d922PNU=", -1907426699), 0);
         outline.set(S.d("hz/tjZd7pBZcgrim", 1285506376), 1.0F / Math.max(1, fbo.width()), 1.0F / Math.max(1, fbo.height()));
         outline.set(S.d("KHYzpAHaYBFd9j7Y", -1683086787), var3);
         outline.set(S.d("/hTWJJ+vTK+VG80T", 801873956), var4);
         texQuad(0.0F, 0.0F, var0, var1);
         GlProgram.stop();
         bfl.i(0);
         bfl.d();
         bfl.k();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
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
