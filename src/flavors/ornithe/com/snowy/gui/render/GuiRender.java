package com.snowy.gui.render;

import com.snowy.auth.S;
import com.snowy.gui.Draw;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_06196994;
import net.minecraft.unmapped.C_37925375;
import org.lwjgl.opengl.GL11;

public final class GuiRender {
   private static final String MVP_VSH = S.d(
      "htxC0dcRceiDZpIPOcOaYopedC8NLvwOk16626GzEGL8q3NJfZiqWjT8xxTykQnWFAlXjOr5Vd+hNA8s1uv5j4u32h1IwbmMfm5olm6lTF4mtCeX350x9DSToHwYAv+ABSN2pIMiJhNz6GJK0d2CeK2i5tN+45sMLKUAX+LdGps5IJc9IX01oqw03d8V7hsgCRd6WmG23NmzuFLAjiBcTXd5t0BWCKSO440rpaKgqoipLsdDt652lVwKkaP/Bc7qRZpZTGU00dTZzza6CHIAyXNahxzxRg/JKHoMo1dBJs7O6pqjovVqsgMv0j7vUkIxsPsMiQ6CUOo4pq/zFMGdG0v4lXI+Po+fCcXn2ofISVLvsilfYiA=",
      572077083
   );
   private static final String NDC_VSH = S.d(
      "QrdtcbFqnfcmg1b233fQyetzvafSZTzm9VkFyeNdi3gg9BWDpJZ8nLDRXgSV8sM/rBqeCW8DW51gynG0ohfa0uWxpI5MMwyONJnebuFdZwXL/bXBUn26yUNjSrULgNWoLX/IayRbxjRPxuVTePkLp4RWFyKbm6IyJR7fYMS1hPiWmo4wTY2ywntGM69T5ESy7xkbEAaJQ4iBeDPQD03HrbXCiBiKXHTJwVOTwVqEC564DghHGr3/0ND2SDuHFYqmbgGr/2GfDc9IbSSD+aV2CyFDK50Dn0dgx2Z0a3vXDinhK1MyVVtxVi6VoUMdnU0JGq6w2QschB7EDvoMeFM=",
      494872139
   );
   private static final String SDF = S.d(
      "+Hm7x1zD0Fj6hcqKNL/iaGPgjUY1v6D7iuJ8P9/A2dXZRkMubhAmPHmtuJ7FiCcsLnA1NyYKQUWlTjyJb/v3YKF/D05/hc707YQlU4SPQDT5GNdNSQ5vuBnKNLWaUyq4FdVThblw2mlxenRWNWBPaU5+YwLVpJtpQw2lEkNMRfqH6AAfWkUkgPVYQUD2NHkhl30iJUxVgcAtG3p9b/izggKdqBDS6xbhv7MzrTClmETtwZi0suHLtFxHixISqqLVFeOHqGDL7fmM/HWPoMjK4MlV96iWhJHq/saF7vQbJ+yDKf2VYMCNBn/94FP5DTlnOOs9JKogFQPisjOpkTUKwKu4VVIJKE9fW2iVbVof+9DSrojDDvMwlfFGjGFRX+0EL2SYbA==",
      1497114659
   );
   private static final String ROUNDED_FSH = S.d(
      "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",
      426845935
   );
   private static final String BLUR_FSH = S.d(
      "QtJLooGHjPGO8kcFfkbQCpdv5VF0pqDq8E/SxfSFS6qQBAYtYXNZN2Sh78EI9CGvjmlDrbQAD4uZMZ4K9d6+9Sb6PVQq4AvwqacjVcDhzLkUTxsJFHGMQOrkIbFxkitjUoSAzQqh6x9kFurYTF2FF8xCJ11hQocjGrvYDj62NsDpmG6BKrl1w9w8T7jywaa2jtYKkV+8kZNu6E1+NP6IdaB9wqIYR6cBg4vcbAFgfU2qwCvDgGz+Rm6ivKLcJ3iuvi6H3CSotCpXLI2d++8xu3n+5nIz3CjaToNJr++ZrLh5INSAPBDjAP72+1skcpr1FS2FL0thoKSXf2nd086PNOi0He944sFnb2Y4lH29idwVqTyukEcnNbf9mebyASlauSarFCDeDsXFfejTOKO38t1M2JyXqasV9RP/RHrp+PbomEb2CQycxJFUei43lwhBAsMk7jj7/oTx405H25YCgdwwmL0AxCgA7i9l7AVLksH0ccH0zX8R9dCrAMCanAut92ge3Ng7SiL6LwMfShxmiQCjl5K7VpMKKhbc48wr3ueC4YMH31mXoiYFpWSaW47JkFIfXoZgNz/ajBj8jUM0JIvMM7ny60kmnd2yd55s0UEJI4erQWT+IqVKQ+dbcke+44ERbZlY2k7EBecw+au5fi8SwWKmMP991S/JMRyg+5UcQqgRKhMXped8JpgYZP2+CQgN5pENcuHfrU+9W1A7JZ0QiJqGX3uIqhJHUFH3rw8EPGjuzjJLqHwGpCJJAUtzLJdGVt//KM2DoWhJxkSigKAjp7YXm0/Acd5c9YU16qu8r+aIZHIWUtBTKRAZhtponDp4MjH9RSbm+Wpteup+Y0njeMoLOAjkxZyBiHPgo6K93j41JQkOn/9b7ts8qGtNzVmb+993S1eJ2XW72vPvokEWAXA+VeT/5qrM4fqaMkmslO+8uxGRZJZjY+rzHhbWAHKBCNlYRlBmkFi5l84Wg11LZ4mk+CMeS7qTM0G0XNtwBbk2SNtNzTeWom2GX9ldN1fNsFkv+F342UbA1ppIt5IkFQ9Hji+ZrEwvkxG/OzS3Sf2FeF0pmj643pn5lidF72rJms/XwWKBcCyyZ6r5MN56LRuxjOsvk3Pd1JTKptMt8rcxIU8Md7HNx9pdQ52iIyz0ug==",
      -1520767692
   );
   private static final String FROST_FSH = S.d(
      "S2QDuT0nmpv3lVNgg5xNsxJJfNBHeho9fucPwddM8r0K7UsToxhIW5hTAao7pbB546iB41Yol+PwC8OtRz6JpWRGK91yMZr3g+LwOVwZBAfFpKB/X45tIAXdexOLdpM8MlQt1G2Y2EPkMZqheoLFJnMt9a6OjKLUWYsSgyqJd/gRuVtB5iWv/Y0jJYqoS87F74U6NFMJUbINpOtFWXTKXYTOj854BzKVXJgEBPncldpIsRssUnUCX2AqCiHAx/isYWq6ftdJgsQiMMXOjBeI9weO5bAdMpRJbUg29R+H6AmzNT5oqN6JeM+q5hKWtQXnbcwqgy6S3Ml7/kuPpY6pjjjbJK/5elM73bgashYuBhlwZ3KE0gpno+xYpHA+OaXT3WQ1puPbmJfL+DZG59fhMtXY0UQEcgkL4srzyHlCrCSrBEvqGKbCGzR426YnYB6QAIzq+MCFYkRq4Q0MrXmfL2o2iy+uTfvYI+nFj4HWf/JAUwLSYCWiV4szTedTYEKWC50z9AeCE6a8b2n0WI6wbd6CHODLmLr1lVQkg9NMACrdrZNlWGJYTPwreVPYYlq7OGF2vRRQXzx499wboyTQYHy/vuPZI4fQGmW9rcZBgAxziRyoF2YWqP8jKWolrUHxinMJ9OwPETqlJ/pjR02MU/OYD0PFUuD6vgDfj51oEiFi0kMJwjeEhKuurTRlRgyk/Sg8IjzwoqiP+c6C81h5t2ijWFuybG7TipJy0B1AMFHZsR7av20vP8oHNq0ylF5aIOB64epth/tzMF3eZGRCbnWBZk+4IMV1QDrlc08/w0zjphyE9+rcsaV0qCVMdTwp0PHzpowLRPaEX1zIJxL6KNeEfoUex2MQzIl8E3upjOYWIVivNgZe1psVOHy48lYSACUGzYNx3ry/Pgo0u1yFSbLYpoplTPT7AkHxwI40TB/0zWySwWIPC96IOk1flww88OpCp8eQFTYK4TSjpfXyHAgaaKBbvUxduq8K7SyaFjMXtx9bVMTVDsOh8E9jr7hnlt5/taa1LmO9WngzmppHESNJ1CfVo1bVKW05NS2OMVUiwVxK4LrhiaJN49nRh2Qx9yVuWaflPjOZ4alO3Eu9C1OQeLwKQy/d5UtWL2Jw2dyxO9OI+twtx8SpXO1J7H/LfZnEo69U+AdJ6cMtYacrL4HNGpsKshB7UmlNXKomFITaey/O8TcaGZALRArAfMyHqRUhQUEonEox56tMU/eOAc9TR0jWZf85lNskinxeyoeAwjUnfe+hhyPAsz6gYIH3ainWBIQUdKmvxAGsTGCxfGBgF6kR4bzSHDz1z07zvU/V8pkjTGuwit3BcfpEG4rZdj+PoPhTqaDa70W2VLaUgoCRCyto+oP2StCQ9+Zlep/TrR2LSmKOE/Ii8ah0FqzaeZpKlW6H5C3A4uQInWDDDLr/Nwbn31cEyPLZhAK3B96burXnlRltYBaOIzKDLPdh8odQ7cUoJYoNf4zMaOzzInBzmjYPQDqRV7KT8fsZvFsb8IrZ8412gCj/fgim6ZsCbK7TjotOrwFOREYWx+hVBbw77wxZXwxhdv7OHbBCL1daFr7l8u04HLlH3opsK8fLu2XOu76N0zBTno41U9riyHNA3n3b7kyFstIdDveX/E7sS7h/JOE2dv4jZ/KgHGbOrSd42kPSuCUL3jeN9I2jhDWf4ZFyLobmG2ssp3F38Hrj5UNu0aWtJPQfPBwFDevqJppztyvp0GswimRR+wLoshXGj54YBUT8PmBEmo9z5YtDrXm4QTCmSYkFwubQiH7Sd6MtJj6yEywHc+36STVVwq48GG30Q7+SqnC6tntVGA5sAFUJrYQGfZZp6lw3Jf9/nMPpn3FoSZx3Ww==",
      -572762046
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
               S.d("aTLqVHo+i5+dNZiC8dQ=", 1894753592),
               S.d(
                  "v2cJIyxxdzQzA9Z/G9ylMCG+PTv9CQTkw0ZGAIknJ/npnW6pgXEIEryb3xWW1LOA7AmgaZzJIdybndzcAPcTP9/6Z258v3QcfZqfXBx4cr1ogAhrAjrfyDvDldYr9QJayxY6AHe2mg2RtW4ABAqUht4s3LVV3/LUcq4EXdHWZL/w+SgLUCgQxAYIlpD0cFv5LWTyY0zVLLs7tQbqerFEevJOU1aDTe4J3Lxha/X7LI3ZAJnxzygfy5kxKG3jnEDDokHnDVfxhuwfAieodg5K7zwEJJGqgvIyKlbvLbYvoVWibC4E5LpgPozNSzExmWD+vLGs3Sqj543MiAisaYeuVlXRODBgoFl6dPg+X6OGlNELxeX3IgE=",
                  -99067713
               ),
               S.d(
                  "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",
                  -103339672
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
               S.d("FbC6QOylrro=", -1448389960),
               S.d(
                  "sii+e0ggPTPQiC1hTLKMELEUQu0eh2Yr8XiXO8JAG4acY0/RQKyUCaQ5ixfiIwpb7ee6Czh9eihYrwcXxqLkYgH6wsMy10nbYVskj4cOY8UWmRu1yTe73I70q/9f56UCpkGn6yOuz+ZqYQ8LtX/ULBoVXrwHVhYd1GIT5kC9QqjH09WWtZLT9UJ+2TTXTEHh6aO9ezjsYjZA6/BwNTGUeyfGQ6wADwfGhXMzbcztYrp8tMu3cjyGXek4oJvCCsi5G2VEwtc6qn23S9w+QLp4pkY2mu238b4ZBiqdpe2dd2GL4WvGaAfMOFSJP/Y1Gz6Kc57MTtxI1NASZo5Dmas=",
                  -1937730561
               ),
               S.d(
                  "saKgqNLI7/0gN/C0kMMOKJXyYiujIrCXdL6Rk3x0y7qVGTGFcU7GaVaOQXGEdU8wV5d2CJS8/y8KnhP1P/fQ9dxu2sfgYK+XuCjpZhoaAVgt3FyaRyKOI+M+1w4w7aDT0yAAWlYVCa/G5DZKnJVzV/Y/YN5AZwbSIcgLmqBxyfVv+Ce1WQIhP9SShC9EoH9yz8hMWRHM2jPV54zIzqphShVHLesYPifDIUJFUeqrm8aSo20LpBTvxidTTK5uHxoUJLZRyyoFjSH2nPEh1Qp4TOLm3uMr/cmYyExI/fP1dH5Pv+NkyGqHOmFVMExNYwQh5819UeFq6+7PkiVSmCRKb+TA/Ju1koVPXS4+wbyQl2wps3GEoFjS+pAUE2ihTbKy05Z0crBuOQcLm5h/XvCqFPf4RqE5Q+k/8FHzYscyJMT40iGCP1FV87KpAVXuZaHX/jc26ZmkwwtSyS3yFhlQtt5vUxSEGcZRMoCIMmJazSJjJCGmRyfKntR8gpumKw4oswUZ4QBXrneiA4daAFGNc7FNW9Dxc9yYraMuLHzJZoui5ytsetjW+ohUE4WBkYOZ6x+hu/mHsB2Kh1t4vd3r9f84l+ajvn+P8rXxPWjahrpUA4rHws5KSsF/lO2xgUwAPAhCwRgbvwDNrrg4TCk3d9PHIxa1sCJUxUupzF4JyLvCUEpKwMWLYkbi6/3EWGihBDh86//YKWAzNexptqAhmR5YOPKnpaZIbidlRt1tP5TJeiqYqzm42lF6khcJRfQbalbNtI9t0PITM2/98wNh0xUsdiGLIqGqrDcDCkIe8fbWnMl9q6oK96ecSj1bp5+p9gUW/dkok4qz/4MYHfqy/d0bE/mjWV0PDPw1/GEqEBHfBakG+zNu9KEyhvI6AolR+MErcQIB6bdfdv0N8kOP6zz15KGWHrpGtB7sEuvgjdZDu17WTUkfe/rfgNwZMTVoEt8NIcUAJHac4GC47oCOHLnsttGPCu1KjrZtg3mPxSojezwfdRj0iYVfCTKcOjCzvMuIyRk1yo1iH9hND77dSmHQZAvdq/UujGF5UkECXRx6cyIJcJitJKtX7zfiHN0zarC2f6Slfl8g0E8NyR94enGr2owlFsP+64jTSBUAgTCWCWdd7etrwE5ijj6PyBsdRQdggQ==",
                  -193646772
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
               S.d("cCuqgvBu3hnkmA==", 2045417527),
               S.d(
                  "O7nqt9Hts9TcZDocMI/EdacQn3oCWGSSPwETkMJInhnattQTyNErpfBK5YcwZYNLSjUXIr4C64Nqu//H/hN70jb3pcxwr3bLEczYJTvuVMHv21ewV6OyzN0Nj3MmUNFhDNI4c6FU/tRDAKbYNfb7pZF5DoFRRbJ8l1mC0+NyQPWcia9sRBXo1XXViC288Jzr2PbgxpL5yP/b2WXQxmPdLFatc8OK9J5Yh1I/bk8BSsr06+xpHnnf0BY57xUCl3B/FZ7OTL3zOB65AL+z57eNU62/5B3wVRTfWQCsxCYSQ8reC987UxLcRFaKlr1bOmCQArzs02a6+TRgVJJ4f3CBUHkisTdajsN48xqcBmHG/riB/xNZA9M=",
                  1924032719
               ),
               S.d(
                  "ALar/HIiUymJPnPFMzIR8OtAmAgYYbcrQLF2SpgesDijTYnksft6TjNpvYkeIyip+q5E+po1HHGDIJV1sha8Kw6SIXTLrf+BtC806C7VwIsaPRPON7F8yBnE6xiDWf1yoAfS0fYuWtANQP0aRjWqGpKkPKef4nPH59leypmORvcY5ShQyArXqINCEnjLJuZJa9V4CRJYGjl5JMOtHbqone01HCh80lFG4oDxHHGZrmzVjLMn1hPtCiU9w4otBWYBOj5T6zC2bRVxGIIEGg8thQaPBRZUwbLnPHrD43tjQv0MMJPe+76KRA1v7azUogy5zT6tGuniKkCToJ/uMjWncf254y+vZMbjAoAilQEIbn4qZ282opzgHf+xc2Hzm+Y+iC9OdVgY8zUhnGWPkp4J6h8k4Y5I9he0SCGWCIDzwzj1wOse+yP+Q2Uycdvin3IOqHJkeojaMNIKftN/WW9VlE8q/hiX//cgJG2cRwJep1yIRI4SQ7WUpivwOWenotJKNut27Zq35VY5R2jGmhqvDv6xbAU1Zv9TchvwBQazGqt/ivKzkzHB7yFK1R6DhP1eQp5FEz/+Z23Wr1uZEj8hU9nDLkCmu7QF7Ck1I8Dd2cGXtJEOaH+teS0XXxzrvaSoumDgnjCoMbAew6/tCzwZL8bj2VQzLIUvFpoHFnlsMNvO72U5iwUGLGMXDgaM/tey03dtBKHlTzHPIjiAO4EDkP4nfoEtNEKV13NXuA3bd+RdKvj3/MiA/dL9ef6t5xdOfYSUmZAAUzCJtSkgzQEGlpl1B+EQSwQIxe1X0Eecs2jbb4zp6oYUl9kfhXO9nG9k+Hr6MvkGggSTTUiMEnaCkEvA/gEaDpepv8KX6dPBwHliQzVIKp3BiDTnIdhDhb3f8kREVMUSXl+aReuhY6cujq+8QI+YNbAcUszdpfPhevBB+1QUgg8iG/eQz3FyozxLHUFsFYVtIQ4nY/9Kq8b42gOVhvhCbOjzxCyJwDpPanPnKyF/OsltksC2bm1MZT5dHD7tnlv3BsylZ13SWO6XbeSAcVRtuKMp76/Iqhmb8MvOeZiUO4XHx7Pl/ICofN35N3BVejUBgNQMPS9JuOCcphb4Q1q03k2/D6b+xgTfpesId0Irh3TDcUK6ERDXbOj44PXDyKHysDUb5NmTdqU66U6i1zNaFnioYcoimIuW79bjekjxoutLjvSSRVNnM2u+5g1cWYWnLbg1P1okUTw1BXRwhWzHBuKWy4t/p6zK+cU0Yf+WMMtzOsSGZ17VQFdk5dAAZL5juFXi/QzvYqTIovC3AZAI+7MFzDxu7bryCA1GnYU+0rMjytQpo14tophCM9ALXCTSSyOn7G5Yk2GfKn2v4pFNC8TisYvI6CVZlF/DgTDMhDdV9tVU9Ac/cvCSsXcAdjh8Z5kh1zuYjwAQd4Tt911GUPRqf2j6tPqlt3DUfTlvQ0TcFuovYF+WH4/EC4op9pYqIyoyb4xNz4ot5O6jlCkYhgnQsLWlvVnrleei3ccHa/JJui6L6L6hlzGmauB2QKOISgnFlCVkYYx4vScFXaN9p/BmuPf7+La7HFvauEVY+KFnIfTM4nDUvkYhY2aZLkQp7khL4Qk1k3U9d3vhzSfcaGAQE9jiexTrt7Cb0BehPSnCMbeJfwoHBLaChI3Yew11Ew6LbCZzRRzKMrxJay3tT5r/dHimv3NZDszjfZ4XmJeZsv39OAg+fBXEL1OKwosWprdJ+bUTdo4ApDwocT742+dJ4sa+36DC+j+8Mw4ST+5d3QhLAC/knOqeVvk0sidg937Pqvt2zxCFm/wVRWokySehxG00WDu4Nq1XuunPCKwIe3q/2CIryD86sGSe2G1yhzCkew==",
                  1469703959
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
      C_37925375.m_94088189();
      C_37925375.m_55656894(770, 771, 1, 0);
      C_37925375.m_34926523();
      var0.use();
      var0.set(S.d("Ef15IuZiuITPdQ==", -815092853), var3, var4);
      var0.set(S.d("fURk8E9+6d2Q0EQCk/8=", -1466702097), var5);
      var0.set(S.d("mcOWXBXnWshJ9brAoFw=", 1029447822), var6);
      var0.setColour(S.d("3XH3IO1jS3gXog==", 2012908240), var8);
      var0.setColour(S.d("7eDJFHARyttVZJJB", -431656356), var9);
      var0.setColour(S.d("I7fAfMQL9HZ4Ynbv0ChFSqsrY0A=", -1319196736), var10);
      var0.setInt(S.d("yvfIgF6o2uPNcw==", 1933073393), var7);
      quad(var1, var2, var3, var4);
      GlProgram.stop();
      C_37925375.m_65692258();
      C_37925375.m_72824863();
      C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static void blurBackground() {
      blurReady = false;
      GlProgram var0 = blur();
      if (var0 != null) {
         Minecraft var1 = Minecraft.m_20213497();
         C_06196994 var2 = var1.m_17688331();
         if (var2 != null && var2.f_20238287 != 0) {
            int var3 = var2.f_30707394;
            int var4 = var2.f_78498832;
            int var5 = Math.max(1, var3 / 2);
            int var6 = Math.max(1, var4 / 2);
            int var7 = Math.max(1, var3 / 4);
            int var8 = Math.max(1, var4 / 4);
            int[] var9 = Fbo.target();
            fboHalf.resize(var5, var6);
            fboA.resize(var7, var8);
            fboB.resize(var7, var8);
            C_37925375.m_72824863();
            C_37925375.m_34926523();
            C_37925375.m_96682108();
            C_37925375.m_33736929();
            C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
            var0.use();
            var0.setInt(S.d("lmFtEr8iIYA=", 3457407), 0);
            var0.set(S.d("9AXGPZOuW9c=", 83925487), 0.0F, 0.0F);
            fboHalf.bind(true);
            C_37925375.m_20466433(var2.f_20238287);
            GL11.glTexParameteri(3553, 10241, 9729);
            GL11.glTexParameteri(3553, 10240, 9729);
            fullQuad();
            GL11.glTexParameteri(3553, 10241, var2.f_48245771);
            GL11.glTexParameteri(3553, 10240, var2.f_48245771);
            fboA.bind(true);
            C_37925375.m_20466433(fboHalf.texture());
            fullQuad();

            for (int var10 = 0; var10 < 4; var10++) {
               fboB.bind(true);
               C_37925375.m_20466433(fboA.texture());
               var0.set(S.d("ZvjU2JI7/x4=", -495395052), 1.0F / var7, 0.0F);
               fullQuad();
               fboA.bind(true);
               C_37925375.m_20466433(fboB.texture());
               var0.set(S.d("qTLkuJgm48Q=", -1132949769), 0.0F, 1.0F / var8);
               fullQuad();
            }

            GlProgram.stop();
            Fbo.restore(var9);
            C_37925375.m_94088189();
            C_37925375.m_65692258();
            C_37925375.m_20466433(0);
            C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
            blurTex = fboA.texture();
            blurW = var2.f_18064323;
            blurH = var2.f_76989541;
            blurReady = true;
         }
      }
   }

   public static void frostedPanel(float var0, float var1, float var2, float var3, float var4, int var5) {
      GlProgram var6 = frost();
      if (blurReady && var6 != null) {
         C_37925375.m_94088189();
         C_37925375.m_55656894(770, 771, 1, 0);
         C_37925375.m_34926523();
         C_37925375.m_33736929();
         C_37925375.m_20466433(blurTex);
         var6.use();
         var6.setInt(S.d("MbN4Gx1P99mL0w==", 743053184), 0);
         var6.set(S.d("AsTgM3XbAVIVNueqUSg=", 1066936182), blurW, blurH);
         var6.set(S.d("jBDY7BYqdriKwA==", 1907507516), var2, var3);
         var6.set(S.d("R36vicoSDuYOTUVUZBs=", 1027757683), var4);
         var6.setColour(S.d("odMkT+d/5Ud6XQ==", -1807477891), var5);
         quad(var0, var1, var2, var3);
         GlProgram.stop();
         C_37925375.m_20466433(0);
         C_37925375.m_65692258();
         C_37925375.m_72824863();
         C_37925375.m_64365553(1.0F, 1.0F, 1.0F, 1.0F);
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
