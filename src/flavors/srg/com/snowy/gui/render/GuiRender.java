package com.snowy.gui.render;

import com.snowy.auth.S;
import com.snowy.gui.Draw;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;

public final class GuiRender {
   private static final String MVP_VSH = S.d(
      "VwqeurT/T85E9MOaA1NQACSMNsvFlVnxX8N/B0fnlHVWmiM/apAgvYHjr6GcCf+qHmilxq4gf7vJfWJX34Iuu3kNfFoqFsCDFamrM74m+QExz5AknJeLwbaEXy8T+lYA9mxI/nqoCFRWAk3TQzXR+Z+3OkuTchTS/L4dpCq0zxyecAu/PyJNWNczStM2njS717ilrd+yE2NXh+DwtINwoo3XzHc7Vu0QLI/b3s0fshQKYmLA7clADnU6aNNAkDZeDSxU2C2j54lQnubYjGVbqZ1JCUdT0PdGOnrH4kWlxj/KeofO67HIn3G5H2aZKDWACoViKEf+MJQgx7TlS9D5MMXdpvFxPlEvB8Jaf44nGQtcTkI3+wE=",
      -1824535921
   );
   private static final String NDC_VSH = S.d(
      "byNewy6XgekuBVWXxRHGiFp3y+1/ufYibH//gNZebpdeAovITRhCzp73D5IadK50o8ti/49Ip/GJl3uyxge3OUCn3CC0E7PWKoj5c0S/EmR9TNqE2ajGbUGdxqQJy4/u+KdkJJDwZsBEHSNYfsxhEMCMm8bogO11zMJoTeuFLNgywNfrSgidMmqgKxMHPognET6nbBM8Ul2SvEohxo2A/ZI7D67qjrzleQ+Dxag6SrZ4zSr+CYkrJkYy8i5I72s6WTFClMWYHMWjzjuXOjfc0TxEQtRq7l9YjG6Yuw2NaCeBFEeneaH3aRshm4MFNOTNEhtX3UsxGd78W67AFDI=",
      441372672
   );
   private static final String SDF = S.d(
      "+L2w0bi9u24kZXWuE45/58iNplpbxaoUJiUhiMPJ3gA9kU4Fv800B0vra+cTalB251WajrwyC7znvYmG+hX1bU2XV0gE1WAOdBFzMFfxiq+fNTIfCp7XjnOWL27P9n/TajPWdBI3uJZXp60PChNbxXNGCWiKydEoPj+6bBkm1lCm4Ik0HuiO6+vLPqVVXz1MtspU6M7iQko9SzXlox4OPb1GwNH8dM3LGfdHwByI4kaBYrr07qskGfbdSDNao4ycpp6PwBqLZGc4uWwTOENFzwN62Gg2IjAXRMQSEGpuphU+g2G7C8+nQH/kpvnO+V+jmdji+rRN8b2LjqW8uZSyAmVzgos22zBdyR6MtDsVu7/hl8HYT+foPfEhFiPAGKjkrkRAqg==",
      -1389649771
   );
   private static final String ROUNDED_FSH = S.d(
      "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",
      -1533885414
   );
   private static final String BLUR_FSH = S.d(
      "eBEpX1fMEq7nOyuZNHO4LdFQZeW1fooxPNXwIH/VEgsWIBqT6dH7FDm9voNoCnj/4u1CrEC5YH6d56rEz2JkclNvj+xW/W2fsD3bf+VZSRulqK9/KCQBW9wWFQgSDSjVyhHFUp7bgToQrga2NVQE5Gwvd+eI4eb++R7X3QcS1LJbcIXMxbxVNuexx4ByDvoy8oXHPS+9iIFF1/+tYNC70wYe+H5h+KEVSMNowv2eqvm4QE65fOq9wURa/BV/HIdElR6b3KQxQPbkpgNMo6mv0h1jcatGO/O/ts1UlUvfHS29fceXxS7EZPR5aZyQRS6ZiAdyF87I+XUDP4ELc1yLMsCgvcG4fPLYy/zQbTc+9fjqs3V6PO2MJyDBJWK5V5wiBDKpKcuplsuyfOOY/KbH+DLG6bUiLz6tOpqLhjqDlvhL+pL04gAgb6k63gJhNql5rcXfuaaTsFS9AYikshzJbCkVZSjXbUpKcO7AkN4ZuCULB/2cIH2xkczhEZoy9lY7LB5fXXzQEYOqpBy5vYGeqvxeAuLmcjtarZzj0c6k1af0G0PJ+4MTyNavGAdhx51xFnjhWqy8ZsZqoVodfgVC8TCD5nMI5DXUHt97BCNzGR78GUq1kw/sWq181fcT7qpe2mTRVRfwJpoxt67DFMKJwwVxoZ7l59L62ApWANCiyu17/zEPVLrMV+0hDc35q40jEb79HHALTIqItl6gQC0hcT4ZHTXtGvdFgHCx7yK7EHQI+qGII7Uq99bp2I6LMq7R34zkUVFe9errg6iOzMAI19cfjpSaTbJHDhZwI1nQAug+XBpB0PdshmL3RvTA+XsNzZ5oIMAdXjoBt8SEAqmmZqB/38aFyABxCW/9fHHghCi8R5t9iwiSn8v8ryif0PfgTXAQYvj70b0fQ8Rm/L62WEbWQ9vKn2xnUhVYXUSOPLcNDmSTkygx8MusdbajZCKfb3wi8Lb+/A7GAjSp0jrQR+JMSiceshC4yXxIHuGB+fdgNSYAXJqY2MBWAJ8SKaSgvsTGNfXsk8GbbN5X4LDoZRCj3CtNhgh4sqnjtXH8fjv4vJF0YKTsquKCrlGzmV7KHaXSKT+aiWnXD89bO9+O95LN2fNWFO+Tpi5dDvobA/zXR5D8gjC7pBx+LBg2zhiTsm1G4w==",
      1732159486
   );
   private static final String FROST_FSH = S.d(
      "Vk5tSSze2xvkeEU2P3LplPhHXhGwIe/3tiN/fPrqUURF0ky4XebTT1w6kdSE59MqqkbbWMG+Iv55yrsNbtWjLeqYVF6PfHpthk2TSbzafLnnbqO+Ir8LNjW94W5GQ/t2SBk364H+Zl7HOGnSSf4Iv9xU/Qv5TupQ+20CZOxq31u0gg25Atx+irJZxtJRi1gvwZsCM+qoGd4e47+SCzCY1CrBox5XiKNexahBcP3bdVMKyDv8GXl4cXUxe5Kp7/3bObZdPGAIdXBiSCUZeUU2emalE2xcw/u1sWs6Rwg1d6mFVJo8IwZO7pF4d5P77lZ/pTn0LQWdyKDF4dEOBhf4xJMd5v8cgA+irvPAfW0pEE1mggM659lDGP37Jg1rd/GVJX3HbJIi7XDxn+/80p545TOZBj5X97F1R10SiatekOY23S/O7rIKRaNHIfpSq9AV4LlXTXXL2VeYvc9hY0LWNpkJdZyRYuHN4SSS7ndR28dbyqe2r/ERp3D8pK431avhr9a9IDGkqh1cR1K835TpbKsHX97vQ/PWI1s3vVXHiC1rLw3OK5DEcMX2cMVHucEjYp5Z95YNGqXAR1UjrBUBxqZ02f1nseuej3zduigZVp6uE9xta6D0Jz5tP9/dkQJ0wieW8KZ6NFUok0n4BE7YpgD3ZSgfZWruWrUXSJ0/ykuyIMNPhQaN4AFJRsvmv4fWFWK+Ii3RLOOsEHc61/IFBHK6h8i4bLjMZMFcxUAv30xPYd7FmTo+R/U9VXLPxHOVkYqeJG4cbICuv9+mJ0TlgYSzZWqSyg4kgCwrhTPEjJv2tUWzaYUmBEDTbFYjcxEPuYyF6bA4Gh797yj2P0OulROgFGEBlfQoT9k2+mj7GeMhk5ygW4WJZA2lsIu5L7C32kRZ541fIn7x4B+Z3eHsnTOo8CU5NnGUIfmTugJMaRSOGeDQqX+6axUp1dLVS6bLBl/j8Tof7UjO/E5XGl+z8fUtjK2Lz8irURYv0k5K0llRs6ykXTcc529f2iPUWwhE4CQ00UtZzQ0QcwUSnLkGY9dVLEkTGV21CJwtInh5yFs3yoJdewwfqriIQEDkcWv0BakuO+6TENlRcx/unhRSuOxs4B26o/hLKxwU4kjLkgXrT5wuqDBTxDgvC24yNg2j5NKYAlOIYp9vnzXOKnkZJMypzr9CfOVw4gOuw9jE/9juVPtYFO1d2MZ1jT9tHVH500mBNo1wOWGU2vtCaqQSVgAWFWjrzkeZjJ/tjrEncml4UYzQAdpgo11KyHGIfsimGgFC2J3u5j5OIIQi+0PY4ZYDzqKLyxSsoyyNGZH1FedA6DKNeDglabsgK3njrO3ptUw2SEsvMTs5QoIQbnLOcx5UT8zDGag8ayYOcKB/GVh9ZYcF/0iJ+NM81M3USoOT0gw2MuJIi5s114uOqJr4rSvorIGbk9ktc+2NvgDAQxLGSgiX7vMzbEy/1OnWxFKhLcs4LSdkU2C+vRaTSew8fcEcWLmFFwPxfpk+leA6bUOGhS8Y93aml5SaZ6oQPZym991LmIZiSDi0lSGhTPxSV71uP6RBRiEB/btW+ey9CmQLCjdGOxjftCyhsb++oeN7Sg7DOnVjTzZx2lonLZNu7ZroeiQ9JbhpDsrkSLWczMJy7ixq9duegHb7SKLlEHaqx2UeEa9DUBkftMdgfinl497Z7vzNEfhyyokJoKiFunTUHftYLLAht/DryAFdzQkEGrGj5YvSkRVB+1PcJHnhqH5QKH480Pv0hbadjo/XYtEaMUhGA0CT6sfQjFSj1lHLP/yUt9HwvRL74N4rjixKdB9Bz1+5fyUNYICdXgrgFvEsEdfMVQ8DhojP626zBE6hUDojp+pGYtw6Fw==",
      -1379889768
   );
   private static GlProgram rounded;
   private static GlProgram blur;
   private static GlProgram frost;
   private static boolean triedRounded;
   private static boolean triedBlur;
   private static boolean triedFrost;
   private static final Fbo fboHalf = new Fbo();
   private static final Fbo fboA = new Fbo();
   private static final Fbo fboB = new Fbo();
   private static final int DOWNSCALE = 4;
   private static final int BLUR_PASSES = 4;
   private static boolean blurReady;
   private static int blurTex;
   private static float blurW;
   private static float blurH;

   private GuiRender() {
   }

   private static GlProgram rounded() {
      if (!triedRounded) {
         triedRounded = true;
         if (RenderSupport.shaders()) {
            GlProgram var0 = new GlProgram(
               S.d("CIeQgbqTSvKWXJ1cmwE=", 1194884522),
               S.d(
                  "gDEQ0cC9M/rpHJcZziP+j17jt1q9S7grUxOeqDXJB81ZahNj5NpjZlnUqDwLmNNGr1CFlvmAJLlqK7/wsGm9S0JBPSH5EdRg02FhyR4TYNvltXPfPDlk2fmGp65VD3fwlHoMP5WjYoMxj0KWpRIfJV61XtVled2q13f+MjN1+s5N+g3zRHE06A1/1r5u+XOOS0XsLg4Rn7+zCz7S42W2wzLGenYjNqo02qLpFkz9Z5r6IYphWYJr40lHaPVkAuwvlpKNx4xYVZLSch5hB1JlH53CJRZVIPXbSDsljxekInpfgFnLzzSj3AtVakpVGsw8bkzcrVrDQetNFJuzZENVYe9QUZPQsjV7HVSGeg3eXRZRV29Vs1k=",
                  -1049443279
               ),
               S.d(
                  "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",
                  -716783489
               )
            );
            if (var0.ok()) {
               rounded = var0;
            } else {
               var0.delete();
            }
         }
      }

      return rounded;
   }

   private static GlProgram blur() {
      if (!triedBlur) {
         triedBlur = true;
         if (RenderSupport.available()) {
            GlProgram var0 = new GlProgram(
               S.d("5dCeUU2ErFM=", 1268883838),
               S.d(
                  "ou/Ik8qHreCkxn6oNV8CQw2SeDgMKMUuNXel4hy7QK/h0+JPF6Q7xQnc44mtGSMpR6PB4tN7dpIFV31YKiYEtHJ47Z3MNwDbQ2Z/6Aq2GgbTQ9/dt+xflQsVgHCotNMK+/ms4Mi4dttc2yrS25Pw++9oTXifviMx/LhBo+SDuh+CvIxf390TKmkWa9I6L4MnceVp8kPG2nsQXpYDhZ+o4/bfonBzeGV0EctIeKxeZRz/i8VkOVoznT0YX0xytCQ2pWpF9gLJrdzKYuX9z1HsQNGmTJJ5E4UxDqNLAOIlEGlg/KyGyYB9iUPKB+mpRHFxPfwyjZls7iBoHvSmI38=",
                  843113510
               ),
               S.d(
                  "8Zes52OIMSKwjasgAuvKOf4PHuVIZO0ETHUlbAau7ewZQB74yI+u5Tt1ynThJiyn4f6ywxtGCDTaIGGH4KhRAnpJiRlotFZPBZrs2oEIXSSaPsAig+ThVzmTl12ZTB0XkRSyTAH3VIxO6rSVpNPgk74ZuAEBIe7bJbLw+LPdDTQnHt5GYsGV4QOjP1TFQNWzf1CcnLl+NvrGmF6KVl/6B9NIKavil/zheAbRgAYyeMIt9bjtMBqiqqjGYRq4XG/5JwtJR+NZgowKb+UQh6D1HW4MIITIGNsiu8a9IvGB74nBqG1kF5vK5meOeIkCcfGnfmpJ4tkme80SfyJ7bSLWXSUVE3hovObNUEGoZVAa83dqEvTQdqmpBQ0cpDvu5MGl12eC88jgJz5/BMAnwMvogJavedGJIqwUdVKhA4WK+4Oe6jcVWoK/lQ7DoE/VoazFXAn3cq0wkMp6w4/glGOKq8Pq1WTddyJ8dpp46LiIF2atKCETuSYwlsEEQec/Y7f2+wb4ES00WhN8FRBJGat1tzcocCP+q09Um6rg5BHDJFPHBn1tnMhMN8AMJfpoOHU05BD1X+PXNAnbd5baXYffRpOXSgzSSOPf9pX8nzp6jM60ZQpz5hX7PYR8o1k3ndmO+WswQV14M2jLcmRDwsrc1cbi+2QlVl0ahZTvqT5TvSc99f01YSTXWVH9ICq3cbrL8asN2YU7tvrB2ijNG/YDMvsRCKYrz7fnbEA3XIVWIE6HC5qIWkzhu0O74F7+ofeG+3/CNUXOBdkv+2vmFZrjepKRcosJHo2WHYNgiHNLj7PK5FPu6TB1YDgySwxhdx3/DZj8D3Wk2bhN2oU8/7smM1S6gM0d1seodrmdEzvmBhE7jnqI9VmLyMzaijjzTtNQqsFLBkHJDNJSr3SK+OI1ijRUNKAMsZfM9JGXBXvCtWkG+NKBlk79Kn2whSpfagko4lGaQgW3McDNzSuKYRXXwGBVqtsmACoojQDS4a5H//Dg5Ses1ghSrGQxc/YcKEcqQiT9JKdTKfRmvJDZlxJvVsCGLEzFny4YXwBrM1rycQWo/69CZGIjb/ZouZWa6DxD9tDiO19iNjw35GrD0rX67GXgGOEYeGTcAzqBpddb5nWCGZZwItaAih3OT4ig8j0qNZQjVw==",
                  1870438959
               )
            );
            if (var0.ok()) {
               blur = var0;
            } else {
               var0.delete();
            }
         }
      }

      return blur;
   }

   private static GlProgram frost() {
      if (!triedFrost) {
         triedFrost = true;
         if (RenderSupport.available()) {
            GlProgram var0 = new GlProgram(
               S.d("llsEKUOLdZYTvg==", 1054379878),
               S.d(
                  "MfcFhg3bGB78oMHVMfuGutFDht47RPrxeXB+pRDMqNXWyeAOz3pi/XfoaYg4ZYfFUVlYWqVy3RB+SXfbQLMcIYWN44tKEtJ/t/w99tu3lMAdKjaFS3qUJOEL96+D84eM5wjW6eYrTCpNYvn5QJjQWkg2lYsMlMhgPEHhXrQuib4HcNOLshuHs7+uHvGy3gt7+faq+j7o+JN7yduV3EsiehuG/rbKjwkMXqC4LY2GCf0LOGF3nvMuBvjvLbRiUbmMOq+tOpC5cA8kHjlwqL6EW9PjaDO658FAmaVdvw88KxXRYR8eBaFCfnJs9q9CqWzJI0YNVgErdFIym+C6EeVG9axVjCQjJJM9FP3Xi8OGU10tvDsbv4M=",
                  260007941
               ),
               S.d(
                  "QiwhCNCQzFqH7XBUByqZnohrxGXA/VquJyWs5db+hkQcdq9kyutkWeVZBRnWVe1EnFo2gUGatwl5UkV4zfx8s3aeTf+yCQnfb3uDWlwprsrw3Zed/nVW4+3mf3TKjsGBWiqwUvhzLTbXhOcjOHF9CJlCHEccjilInWtUlEM5IzyjVCPvYeGGdTSUYKMiEXDz57bmEfzYnZmIzmhpnF25vliV7N7tgeVpzH2Aj80Ftag+ZaZbevxQZEiZQLxUoyEaStsZlv9aR5eltiYJKYEpWSm4lNPLYgifAf9cMifWvxHdwdfu7+EmolF6x5anNsi2VTegKI90N0MS7NAfnSwm3adOCg0oaT3FewjfV1meGNQjh1h4L93Kui78XTSVDX8Cxv2d+93bqmL0KI3HsdW2avElsC29pPOlGyB7emuV++JkdtIS6WQ2xaj+JKSbcWRQh1b+1vP8gI7P/gPqciyx97yD6WcY60kT6KVwQU7h+GNbEnSyDrKGqJ67KfUI89RWqnXavbq+3Zybt/X1V8N/YEHxynu9w3poC30S0QVIH79A3uAgE+ZNjuOmDMj3kJmJs9ci1s2M8+fnws/vBpCcgZUpQuTWT6OVvRGAHt85e1MNIlEFl87QXx1eqtfVPjSwYetj8kjBHlXDe5ZEaNoBUPKzI5wNCLX9z1TzhGlesrYch30hTYHIpPI2I90EqC5s60VMpeUwRq/dAcwpPiBmeb/G4zN9s5EfUf+l6OILYXAAfAev/pyVuhMAuIKfGuDLFGiVmeQ9eXAYC/I59Lad+QDP7FnJBVdq1I1khxKFDNNZXrmoARmqnILegYGZggu9yQnREPMn78yUccnWWKLyPtGNoelXGgPTLuL5hDLQxm3162sEXI6Z7Z4ClLHiDbNHKJSXfm2J2Iu4ZqCs+OdAgyvO0hFVUSByx9agvQVytKD1N9VvegUXS19LofNwokspPF9V/Fl8m+q2jNE/7oOAA3GsscHTcPEZh5Y5ZmI9fVRZ0a0vXcyjWr0OzRz6SPyI/k9IjKRC20GdLxZsHcXAp11weHVfMJ6TFPs9vQJnKdhNWYCxE4SmDg2Vq+SlgmwfNSexUi7rosTYhHeDDc2UOhh3p6o/WPDX9Mr+q49EwPn1IECXWX8sYuyYKOHidaN+w7BBb7qXs5HuAD3dBFvn7G1XDapaKdFj4Gn9z+IbZqo/B4VGmGOuYDIj0S1KhTOU91a8igX9uY/u6/AnIkaQjlhGjfRgKwfGeaiZ46XNMkvGuy/TUFh2RVZlvH+YtJWOjcNGEZqzWkEl5nqN4gVEIpGmk9tBTCe3CnIpzmELyv/c7vTcqlHOZLw0P3P3JZ1vvtdUXr6+34RVtaxMWX/yoOv1U4nNVNWoRK5vmmwXVFdkWGhCfU3t+kdFkZOHJkQqp5YTKv5hDHX07kLKoc5I215dGN744v9oulrDdoS4KRwQmwetxgZ7/JE7oKegEX3g93zOxg34wpWpKqjQWQLTYk614ca0Z0gKEhBpntyHaT9yBAUqtnfw2TY4+lp7zPDv4pM8gPSB90nDPRBq7qmKqwZzAZN4dOPHWe94nYDNkh3vLGpCBKE9ygmhrox4zGd1inJNBMXXJwaABhUNgH55PuSkCCZbDL3Pu4LDMlCVDT5ggVtn0ulA4fJGSC2cFOI1Eps6ZP+uk83jOUYhoFFWOikoIDJRbxpNhGnSMcoDVTomBRb1uvGH148J3sGYgMGZip/P+o9acc/AdKnesdMni0UTcf0chAbF35Ewmrj5VuFcwwyIKMMQrF+RnFW807IsV69tWTdNrvkIyHb74g89Q+z4OH+SUOOPiZt3ELZyzlg2hahcuGFHKM/Dw7zXltilIzJ4JkhoiJ/kgA==",
                  -901523581
               )
            );
            if (var0.ok()) {
               frost = var0;
            } else {
               var0.delete();
            }
         }
      }

      return frost;
   }

   public static boolean shaderPath() {
      return rounded() != null;
   }

   public static boolean blurReady() {
      return blurReady;
   }

   public static void dispose() {
      if (rounded != null) {
         rounded.delete();
         rounded = null;
      }

      if (blur != null) {
         blur.delete();
         blur = null;
      }

      if (frost != null) {
         frost.delete();
         frost = null;
      }

      fboHalf.delete();
      fboA.delete();
      fboB.delete();
      triedFrost = false;
      triedBlur = false;
      triedRounded = false;
      blurReady = false;
   }

   public static void fill(float var0, float var1, float var2, float var3, float var4, int var5) {
      if (!tryFill(var0, var1, var2, var3, var4, var5)) {
         Draw.round(var0, var1, var2, var3, var4, var5);
      }
   }

   public static void gradient(float var0, float var1, float var2, float var3, float var4, int var5, int var6, boolean var7) {
      if (!tryGradient(var0, var1, var2, var3, var4, var5, var6, var7)) {
         if (var7) {
            Draw.roundHorizontal(var0, var1, var2, var3, var4, var5, var6);
         } else {
            Draw.roundVertical(var0, var1, var2, var3, var4, var5, var6);
         }
      }
   }

   public static void border(float var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      if (!tryBorder(var0, var1, var2, var3, var4, var5, var6)) {
         Draw.roundOutline(var0, var1, var2, var3, var4, var5, var6, null);
      }
   }

   public static boolean tryFill(float var0, float var1, float var2, float var3, float var4, int var5) {
      GlProgram var6 = rounded();
      if (var6 == null) {
         return false;
      }

      drawRounded(var6, var0, var1, var2, var3, var4, 0.0F, 0, var5, var5, 0);
      return true;
   }

   public static boolean tryGradient(float var0, float var1, float var2, float var3, float var4, int var5, int var6, boolean var7) {
      GlProgram var8 = rounded();
      if (var8 == null) {
         return false;
      }

      drawRounded(var8, var0, var1, var2, var3, var4, 0.0F, var7 ? 2 : 1, var5, var6, 0);
      return true;
   }

   public static boolean tryBorder(float var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      GlProgram var7 = rounded();
      if (var7 == null) {
         return false;
      }

      drawRounded(var7, var0, var1, var2, var3, var4, var5, 0, 0, 0, var6);
      return true;
   }

   private static void drawRounded(
      GlProgram var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9, int var10
   ) {
      GlStateManager.func_179147_l();
      GlStateManager.func_179120_a(770, 771, 1, 0);
      GlStateManager.func_179118_c();
      var0.use();
      var0.set(S.d("NMecPKPRGw0ZGQ==", -537193267), var3, var4);
      var0.set(S.d("i3umcVQWc5vVr2x5djw=", -734229917), var5);
      var0.set(S.d("/piQCwDOZj/G01rhWx8=", -120182239), var6);
      var0.setColour(S.d("MIcyLQ5y2NDsuA==", -633925569), var8);
      var0.setColour(S.d("izHhcbB1apvZ9vhd", -1603730300), var9);
      var0.setColour(S.d("/UgtiezUY1CHLMD2DUBSoTKsYTo=", 296865410), var10);
      var0.setInt(S.d("5BeDes+2mbdybg==", -1526243754), var7);
      quad(var1, var2, var3, var4);
      GlProgram.stop();
      GlStateManager.func_179141_d();
      GlStateManager.func_179084_k();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static void blurBackground() {
      blurReady = false;
      GlProgram var0 = blur();
      if (var0 != null) {
         Minecraft var1 = Minecraft.func_71410_x();
         Framebuffer var2 = var1.func_147110_a();
         if (var2 != null && var2.field_147617_g != 0) {
            int var3 = var2.field_147622_a;
            int var4 = var2.field_147620_b;
            int var5 = Math.max(1, var3 / 2);
            int var6 = Math.max(1, var4 / 2);
            int var7 = Math.max(1, var3 / 4);
            int var8 = Math.max(1, var4 / 4);
            int[] var9 = Fbo.target();
            fboHalf.resize(var5, var6);
            fboA.resize(var7, var8);
            fboB.resize(var7, var8);
            GlStateManager.func_179084_k();
            GlStateManager.func_179118_c();
            GlStateManager.func_179129_p();
            GlStateManager.func_179098_w();
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
            var0.use();
            var0.setInt(S.d("t9oH10hNnZM=", -1124240962), 0);
            var0.set(S.d("k1qrTUnFkrc=", 1420865143), 0.0F, 0.0F);
            fboHalf.bind(true);
            GlStateManager.func_179144_i(var2.field_147617_g);
            GL11.glTexParameteri(3553, 10241, 9729);
            GL11.glTexParameteri(3553, 10240, 9729);
            fullQuad();
            GL11.glTexParameteri(3553, 10241, var2.field_147623_j);
            GL11.glTexParameteri(3553, 10240, var2.field_147623_j);
            fboA.bind(true);
            GlStateManager.func_179144_i(fboHalf.texture());
            fullQuad();

            for (int var10 = 0; var10 < 4; var10++) {
               fboB.bind(true);
               GlStateManager.func_179144_i(fboA.texture());
               var0.set(S.d("FXvGAiwe59o=", 1375927021), 1.0F / var7, 0.0F);
               fullQuad();
               fboA.bind(true);
               GlStateManager.func_179144_i(fboB.texture());
               var0.set(S.d("zN/dXQTVBHg=", 958730120), 0.0F, 1.0F / var8);
               fullQuad();
            }

            GlProgram.stop();
            Fbo.restore(var9);
            GlStateManager.func_179147_l();
            GlStateManager.func_179141_d();
            GlStateManager.func_179144_i(0);
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
            blurTex = fboA.texture();
            blurW = var2.field_147621_c;
            blurH = var2.field_147618_d;
            blurReady = true;
         }
      }
   }

   public static void frostedPanel(float var0, float var1, float var2, float var3, float var4, int var5) {
      GlProgram var6 = frost();
      if (blurReady && var6 != null) {
         GlStateManager.func_179147_l();
         GlStateManager.func_179120_a(770, 771, 1, 0);
         GlStateManager.func_179118_c();
         GlStateManager.func_179098_w();
         GlStateManager.func_179144_i(blurTex);
         var6.use();
         var6.setInt(S.d("Ptoc6s5EVGYKlQ==", -1742771125), 0);
         var6.set(S.d("Dcp1Qc6Q0c/ZpqoH69Y=", 862779440), blurW, blurH);
         var6.set(S.d("k6jI7KMRkhG5ww==", -1451586415), var2, var3);
         var6.set(S.d("mNzdmC+o2CnibrBdK5U=", -645776943), var4);
         var6.setColour(S.d("AqlfBgwYDw0rxQ==", 1662581596), var5);
         quad(var0, var1, var2, var3);
         GlProgram.stop();
         GlStateManager.func_179144_i(0);
         GlStateManager.func_179141_d();
         GlStateManager.func_179084_k();
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      } else {
         fill(var0, var1, var2, var3, var4, var5);
      }
   }

   private static void quad(float var0, float var1, float var2, float var3) {
      GL11.glBegin(7);
      GL11.glTexCoord2f(0.0F, 0.0F);
      GL11.glVertex2f(var0, var1);
      GL11.glTexCoord2f(0.0F, 1.0F);
      GL11.glVertex2f(var0, var1 + var3);
      GL11.glTexCoord2f(1.0F, 1.0F);
      GL11.glVertex2f(var0 + var2, var1 + var3);
      GL11.glTexCoord2f(1.0F, 0.0F);
      GL11.glVertex2f(var0 + var2, var1);
      GL11.glEnd();
   }

   private static void fullQuad() {
      GL11.glBegin(7);
      GL11.glTexCoord2f(0.0F, 0.0F);
      GL11.glVertex2f(-1.0F, -1.0F);
      GL11.glTexCoord2f(0.0F, 1.0F);
      GL11.glVertex2f(-1.0F, 1.0F);
      GL11.glTexCoord2f(1.0F, 1.0F);
      GL11.glVertex2f(1.0F, 1.0F);
      GL11.glTexCoord2f(1.0F, 0.0F);
      GL11.glVertex2f(1.0F, -1.0F);
      GL11.glEnd();
   }
}
