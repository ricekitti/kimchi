package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.gui.render.Fbo;
import com.snowy.gui.render.GlProgram;
import com.snowy.gui.render.RenderSupport;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_06196994;
import net.minecraft.unmapped.C_32232284;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_40996800;
import org.lwjgl.opengl.GL11;

public final class Recovered_3z {
   private static final String MVP_VSH = S.d(
      "ET3vcRER1SEnmuupxz3bHcgutY8ag7d/NNRlRbJdcUWbCMTxPr4riL7nqKCI7hJKkw7mr3jxK01uwIjrdPRt8yveY+fetjr0HSGQTZzEF/pNXZ0FOhj400bJgp5WtU8bk8InZP3GjJY12AOpDnLpvRpXpeGe0kc+gZUkYMpXs9byQFsrTv7PCrYFXpdGKsXeeh2IwHcR4Af7s0tSudULIDL47SMQkJYePWUhyFbVR456cK8YOKwbv6W8ayCyOppQWUcHfmfjRcPPfHnoxGGQfcwnRt/Mp5zjTZDgqPWr2YIQT35seRii86i0Wh63gabLMbsSaHKraPr6k9EULQD8HG6I13v1zxHj1Y8t8lAeX1fvbxZINQQ=",
      -755383421
   );
   private static final String FLAT_FSH = S.d(
      "IZaECdAr9H8RM5zWmYA7/tINiVwkp7ghSgS0XvTHTs4E3gliDg98xKwfmKgct9NtDaTFIF2obM4lEyBkkWlOhDjmSUi2EPw3RKLnzM2FmUs5Ik6wiLpe2qixWH6o1qV1TEqpJr6wIlT2p0h/YSSZh2tHLSGbE7c1UzjhFpXv/ZY4Ak1St6ApRr5L67HxqCidEedGhEXxqGR5KoL0krrOXTXaFvCvdzXg0f4UmOgDLgI+Whi2vNSsWem7eeM4GcGKFTWcIhTJS2+onAViTfUiWGr1sXCF2mRGMgwSL/+x8UR3GBq1JyVpIvI4jm6j2wIflFYi4KR52vjZQPIUVjv4SD5NSZ3cNQfF5JYL5/9OLLd6d3wWWuOUd/znbGr7pV4lZYKEXc6rjGgrExdcwboGUkfr+ajB/rFRKwCQUigDvmkF9WFjNbyyGaVk/8NgysAiHuEYKQTwV1YaVDofa9MuxHN7+xva+JSnPeU8clAolNldhNJy0jPyu3gLFXL+9otk7128Ut4Sa7E9pEU+",
      1915689942
   );
   private static final String OUTLINE_FSH = S.d(
      "BsglCqe2b3WwCX9iDUpC/E2d1bTKVTec2aYw2qgNfZvcW7/eksG6kHd1kdlXpgdb0QTG1uuKKXuaiS3Li2u3VeMtWg5P9KfEwUE0hzM7LZTb8E7y97dg68LDPPInOD9lfMWKNLW8A74ERDAisrz+1W9O2Q2A/Z0kEu0qv14HbXN9qwRxoXiy+9ftPNR0ij6JUTA+GSi0Vs1In228j5XSV8Ww79VFIQyBX4Xl62J1ngdfh//N3GfSUKeE1dlIoe4UfrQx6G7el7OP9jI+CPkYeo/Esk9PETWxJSziOcaANH8PFOkCYRlZdZDQxk+tkk9rNlAevdhZtUAqG95ipfg5OsdxBZcv0X2Se3b+Lnd9KRNd35mRVJQCfSjjIfMYzAM92DNxmFotDsXsZiA8GePmWV7A9cviUkDchotRYCWBw2FFNz8YT0MoJ8lVguUPZOcJ7dV1cuf5G77ewZ8wP8mDRqDvG7NYnRA7vExWQr9pZdDnTvNdvj+j9p/YIQZ0jJ9fY1iw7OAS0EdN09HvF5+K59OvJYmMIs8IGORWttJ70PFlj8eSVdYIHBRzi0Rp5M2WYAHrPEE+rrtmQrUh1SJKs7XVTaTybLuxyLpOAFlU97faQ+5z0bTDEvJy6s/xtneHiJQ6AhcC0MEuzcZlzmyd2q+5bUPNxmAp6p31Lr6oCJD24VDMCm/65tmPWIx9xaIPc+BIGiNJWzdpxuPQ7FBj22eWCBet249UAtLxXIIYgqTgoJhsfeWiN5OLH3IMujgUlnH/BHF3c4UK/FQXySzlT5xHSo8sLWrv3or/aflsqVoi5WaGo19H/BEqjtZa7bGS95L++FTzj8L506eUAhZmbywjj/gIFiqojqgl4jVy/YHaoUcs1aI1Z0L0T9vIWI/mJgufjbMunwP/jNNRmWAyljIvulH33bkL6NV/L4Cn+dYJO5gFRbR70J72fl8KyAQVfx7nRcqQRCYPV3JAdPolCg4bF/IaAG2lzCntMPP5+QEYOw8vHyvFY0ZqHtOMyl0AMY4jBGYz+YhAfHbjRaFcP+8zU64rFTfVKQdXbrVOVv0BURSfx4aVFuQLYEnZ7+v0Xg8REfV2vcMLMMzZl1QPecgdrAZUiYaxfMcuEdycYBkmI8g6Cw2TGmJ8suStqKdRm+zmmco61yrVQU6TRJExBBiHnaMG5iYK8fe/KMbLgYRxgAXYOsuGlrP5vCMTT751gSssBVqoO9fexO5tSzFNb408qHXfKEB6ZhJfafKDXz6UIlhU64uSq4/xsXQuKO1xvJeXhpTiIVxAsk2YwbVO3Xrfu6zML/C/BTrxCUdbNymiCXf0iQ67FxmNFwctwIFEyt/MaqVlKlsx/Nu1SsB6jRcxU5WxeaXDi9BeC0yfdMXQPZGlyomazXftf4uqA0uLMDLDCIF/uAFDcOuiTRVCjas5o5JyunPly/tYtaMJ2gP34URXGTuq1+8T1FVOX+7AGo3wld0tslzsRwYWkvED4322j7p7ryx8y65kT/Jb+JiCFH0CUWqP3bldUkRYgQ==",
      -567935851
   );
   private static final Fbo fbo = new Fbo();
   private static GlProgram flat;
   private static GlProgram outline;
   private static boolean tried;
   private static boolean ready;
   private static boolean drawing;

   private Recovered_3z() {
   }

   private static boolean shaders() {
      if (!tried) {
         tried = true;
         if (RenderSupport.available()) {
            GlProgram var0 = new GlProgram(
               S.d("tEEAfbqugZu4EM8eaPg=", 1697762417),
               S.d(
                  "dpeGEqHKJk95zJ86eTdJqLJVTW5tpme4kLQPU3ZyrTHtlacnGEefX6s9ghqo2mMWA1qUdGCRonqu0FQRBw/eonOPuq7JLY+yvqW7esfL1LsKLQFssevj1oeKh7hQ1gxfCaYC2OYsTgCJV8QzNJT54R3zlymgpazg9C7yldoJQ2V2pePHwxs8PijtrH+ufiZUNNdne4S2Vy3+ONzgLc+5UJ0pd0PFwb/1/A0G1f+aQJu5kdlGOEPzi6RFiXSDnzVF8jkk4SAW05W0Pg2RjQ63ytDoWPWzbiS3b4x5B9sSTPuvEjS1dnZw+VghJT8DwUun2/yIb1ZmyNlp2a89/XcrScROJOLXeIdeOy6nfdpGciIwimCN63Y=",
                  -398966100
               ),
               S.d(
                  "2Rg7D5P9Q0cvL+ZeD71eH0J3N9IIvu7OJ7XVEJq8vQw0D8kteRj4nISEl+gLdy1IjA+y4RRN15nPUHkLOojeXnwYfGY9tlCbx6HfLxrd1hacXLGjw/g7+olnyURsaTTnY0h/MEPB0Gai8B9I8L5vMQePOV3KINaGWN9FbSlWWMxNc1XdTE6TLEd6Ou8mSbF1UIqw2erc/EnnYpixZ0b4yCTTlYrQz4l+fZifgkUOtO6n2vSKyRpAuYge2bfMMmZpM1+GHuF+s7blad0wZp0HR/ckCI9tb5prATH3rlvqqq6ejegyfESQMhMlsXxPLzCCaNDpYNjCHm66YfsimawCFUPIoC7rsSqD/AD/N70a8ypzqeUThOmekZQFiQpqYvP77FBc0BNcsUBzpO6fkDCZjmYuRgu4KJKPJdzeOTLfWXgkcglikR4D3VI8jDAGc4hbGoSxnGXV1eeVsN6GUj0TlF3HyINqh32Hx172F6rRLa74XA4Ch0hu+gnuP2AAoNPF6s6dPjVcOqUUlTfE",
                  -650199067
               )
            );
            GlProgram var1 = new GlProgram(
               S.d("kdZglh9b4JcgzNWgx5MzLHePtqE=", 671528928),
               S.d(
                  "MCER1igiQheYd9T8hpog/lCbHl2dBaSm8G+8FHjsPKUdH/fhhSFNtYvUxjToU2ZOUmLUhEIb2ZiQ1FFGuWTZ0gG1v0icRqaLLIhaqYeJlE5zZv6Hxz1bOfcI3IP/1SnbObh5N9u65v08cvSX1+OTiWK9bQfDRWHOJ9MyqlItfMee1Vjja5VcWMHy71ct6oqhpDvExay479+JT/58bQwkgF7afF9KZMaX2eH7dPgEs8Y9d+Ax53KL5bQvIWdC9VXdWDuootN8sZ3qR6HjV8VPKn9AuCQCRC/3lyh5iWHFpBgrzIVDEDhNqYi98CpbxTbj8wpSJit8UyZ/1LpZ2apzsJt4JGgA+ss67jmKjvAw/pZYnq9VoJA=",
                  1177306248
               ),
               S.d(
                  "me26FLjH0SQ9W0vdnbwQMxsem8Q966F/xaxoB45+YtXL7opJAId8pAucrDmuw97ntS0LqWz/thC1shvuQ4HShq7qR06+gcd2oSSGP4C5JruJKfpnu9pa/eAF3hqfcNDZwVYQHqfQmiX7uSpYaG6WZCgdihINTSIZcAoHqcKPKMzgq1B3JfiLS9km0Tt11abLL9D0zKP8zf2c7bdjwV78Pp+FKHeHIVKNDrMN8zluMNgtF+JTxXPnnWJuTxYcL1h3bdcq57ilBl77jo1l3W2yxMKbfiQtSkiOnNa2CKtKZoplZ1p/piyrRlEnyZaXK2PLQBhjQx+k+c+vt6ExWZ11omQuJuGfjzu2UaL2j6YBoy22PecflUC3++JllilY233oFJ4G6F9xMvAGAvV+EGs+nyDMmAx1MsmN0LTx2wS0Ur+iWQKmZ3/oH0I8FO9yAHrqlv74oh/nfiHE7sIJYETWcryewUXNwVpwZhp0dNVbOvbnGHln4rpujutWNlyTsXvjLGoZ8f8VS5EiWIqAJq8Yi4sg7ozDwHSfitp1Qv+2/57t8wk3Uip8Z2ynKtC8RbiAhoi0/IShYTIKuzUGZ17q8GFn7yJJLw0/qpGh2a9GOYyhhbnDpdzIGyDCimzIiEpMrzNibiFZpVgWkGDfdW0Iw1pU2TChcCg2qrGFF0IFf0DFjYS4krstyT1LE0AXq0zSuiIHajfPf6y6PYi76G43LlDd5zvneBB2WsBHpGA/676UnH2JqrYKm1f5HB0a5cznmhyx9C0Ac2Wvi2frkbasWBliLLNEC8796uhJnR1atwhvhxWO4/eA7f3P5jR4YAxVx8avVO5+K/rWX2Ey9SE+4cBJN2cBZ/y8i+PQ6TYQt4XrMD74YrJCZP5SM0c8+VFhLl4UmnEIrJ/nzMPyogacTR3gu35wXVYydNQHXv6imfH0zPvOOdBbvSG3HaSHRiB+YPDEo7sWMorST0hXnN4bnV3SqlotA6LAECaBFmtJ1EbDXAWDlULdEw12xqlBZJkXxy/7EFztkdjJooL4ZkObSJVnY1ByQ13OGcG+EfVVrTayf0PXkuHOnuvKrrWgLoaY2ITu3HPX6m7e81znzczIsuIssu4OaKPEd2kxq4m3ZaDHmE+j5vC1E9LpJhZe/3gLhJ+FJ3tfvmIsaX/gh3B+bCWsTDUpy9SoEkVF7jBRb7VsKeXzXRtsXWpVLRybNtekfTTQtCkXPwpyEas0K86NSJChhCUvD+p/pENtAocgVJKKAmwFbcJ3wDh2fJXvHYC8oCDSHVka87Lrc0g0i1ReD2p963TJrbwc7129zwVS11FsUshQVs+yP7lfnvRR3E3zvs8Q94RExrTcfOzAitmktI47fVZhohFS8QwPC+MxZYsqOPL8KGmlUgLU8JbOSbN3wKbxaUBgBXRTq90s6kOdFpOt6Og7RgqzWJxnnSSuPWFm5bcDjZDmLFGjuG6ITf+EWOceyUyqyt38XbhNrinZfGZ506NB55qCKdJZG1lbdh1EhGAOP8NrNeOeSoArrg==",
                  1462283455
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
         C_06196994 var3 = var0.m_17688331();
         if (var3 != null && var3.f_20238287 != 0) {
            int[] var4 = Fbo.target();
            fbo.resize(var3.f_30707394, var3.f_78498832);
            fbo.bind(true);
            C_37925375.m_72824863();
            C_37925375.m_33736929();
            C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
            flat.use();
            flat.setInt(S.d("g0XnBmh9DFs=", -1623694713), 0);
            C_32232284 var5 = var0.m_64046137();
            boolean var6 = var5.m_55332185();
            var5.m_89820716(false);
            drawing = true;

            try {
               for (Object[] var8 : var1) {
                  C_40996800 var9 = (C_40996800)var8[0];
                  int var10 = (Integer)var8[1];
                  flat.set(S.d("mFSGweQ80r8GBQvu", -466832925), (var10 >> 16 & 0xFF) / 255.0F, (var10 >> 8 & 0xFF) / 255.0F, (var10 & 0xFF) / 255.0F, 1.0F);
                  var5.m_71570940(var9, var2, false);
               }
            } catch (Throwable var14) {
            } finally {
               drawing = false;
               var5.m_89820716(var6);
            }

            GlProgram.stop();
            Fbo.restore(var4);
            C_37925375.m_94088189();
            C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
            C_37925375.m_20466433(0);
            ready = true;
         }
      }
   }

   public static void composite(float var0, float var1, boolean var2, float var3, float var4) {
      if (ready && shaders()) {
         C_37925375.m_94088189();
         C_37925375.m_55656894(770, 771, 1, 0);
         C_37925375.m_34926523();
         C_37925375.m_33736929();
         C_37925375.m_20466433(fbo.texture());
         if (var2) {
            C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 0.22F);
            texQuad(0.0F, 0.0F, var0, var1);
         }

         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
         outline.use();
         outline.setInt(S.d("0StC3OBKQLE=", 816848961), 0);
         outline.set(S.d("GfdgiJYo8beKeCXr", -1601357509), 1.0F / Math.max(1, fbo.width()), 1.0F / Math.max(1, fbo.height()));
         outline.set(S.d("QuZFJrzSawSl4rAw", -144813519), var3);
         outline.set(S.d("Tlj+JvUT5rRPdwds", -1271063618), var4);
         texQuad(0.0F, 0.0F, var0, var1);
         GlProgram.stop();
         C_37925375.m_20466433(0);
         C_37925375.m_65692258();
         C_37925375.m_72824863();
         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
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
