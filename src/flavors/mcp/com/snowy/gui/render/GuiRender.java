package com.snowy.gui.render;

import com.snowy.auth.S;
import com.snowy.gui.Draw;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;

public final class GuiRender {
   private static final String MVP_VSH = S.d(
      "pzr+l7zqEDhaMuRT5IMKctU0Hs52B0cYxojm/8a5hEa5fp//kiqLPmgasty+cjtLjBJCyb3onoGg5wd4cQa5YoymrO8/5NB2V9dHNVmExykIqdMxoFksoLzdTZWrfktTVO9RhRLGNdvAf2S4SSc9Yjd/CdkVVtHV8XENN772qRqlCv64S4lgdGpcMzf3aaSOOK64dyv5MvH4szG2M9jZ+aQBhOx5AER5lmQSMWwJPUo91DIT1fKl0RjVH2q50+Ajg/9AkcsehpBV99yWVVDMxkg2NhKTdtFAa6W6EQbnTfFvw50WHv5Fi70c5r9eEhhEl8JHuCVuB0TO3WgrykyUjvpbgmKJy8J1jhHB8L8rlZzI4onpI+M=",
      877026736
   );
   private static final String NDC_VSH = S.d(
      "J4DADBZM0CojJvu1GDuSfyekagSuQtvfimCH1fVdq/GtbeYVh4sppZMG7yJFud8wb1umIcw+l+INSeSL3h7B3ZZDGNdbxJvQOA5D2PPgbdrHOsAtyLy6/jH/HEctl5Jk404n/kEDgzOTPwZ4aDKXQqKo9ytNmNqLHhAKpFRiQGapVd0afeUWOinEclJTPhVMwDwXaXAOU8g6dAuheuQOs1W/bBCNJTE2u9QpDosM4fb+aSNXqPhaNN23roB8wb1g40f3F3lOpgqdMwZGNN2ZMk4VvDD3+mBCSCUQOuqkGzuL0/4HFKzbGkl23W0dyowA/AaBkhGBXWxB90xrUG0=",
      -1302632621
   );
   private static final String SDF = S.d(
      "YR16h/KZgHuEGPNTpUcHAIL/pw4lFfvTQ7I6p09/JFJaqFyX1CPKjn+aqCER7ZXN2Pwmpbk0NTTciSREH9SsKePH+PaqGwFOhsksTimHsBFiUU5zW1nkbtwiexBF2pV8ulWisVKfvmYzehifww/d0Xeqh1mNN01Hpvhl/keO/f1Jpfrb8a9fcy5XRRSlN2cde2m5Dzr0KEKJwn9SE1IKHV170t292xdWtpN1gq13HDdnzXFeVJjSs5acvu2puFQsC4e8Go4eIoAx7v7yQq+gT0XlwSKzSp4MzpSmKT0puxHykcEvOHtOe1aKBghH4XM/ZhoJc9CnqcsRScNTABnrb7sNCJjwYKVXjE6GZdjW3hcJCqpAugFFXJ0Jsc6id1Wt/DNBtQ==",
      -172288572
   );
   private static final String ROUNDED_FSH = S.d(
      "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",
      -582083564
   );
   private static final String BLUR_FSH = S.d(
      "l9ebLrzKbsJqgjgdRHcCJ5qVR2197m0/4adSIi+8xA5ASNrgyx8TTeWmPz6V66m6vqBQSiYfKVbmqH6qcROPqBmPqALUPmlj9qmorGD8UmQM968wxci/RcIDizRnIY39xz2yI8KVYKpmtJoY/42RqNb8QMvTN/gzOl/Z5egZ9WERgucxBEbUkqHBmK0iSl/f/XGst8h3pBh78iKgbtLvDLyGGVouH46QJymX99DNw1SpnoZLsb1XQKYlRmesNBgF/kGnwHx4hFKBEDhjMJ0KQPMCgNq7FZgoJ2ZBQAvAH5dfuEal/qKoShSpYmMvyAU4P2Pl8q+SYJKUWsldciNv0WA/9nkundd/K5EbVMFls9wqkw9vquRUh+ggah9Vyw+lR7b/6vKaUrlZku0rJMCg6vawXrkOnIVv7o0E+miPjuB+MfM2GrnGkoOtmfB1fUAUJ0ZwJ+rPdkyKh4s5XQTxNvTHHuMM1U+6AFaUqLe2e3dD4JWPBEUbCmZeqrHombXYavBJh4NutTFfbOfI0wLDBrmghgscdTqWYdeeScLZ8mELjEltzbUNixuKQ/tnQpA1ZmUQL+gimripdujJza1YIvUH1cE5Y2pUYi+/rvSnn1B2FDsdH2LYyNyuJovVtdLuhAvGS5E2JupBo1Dh3KnOHyVi1dVcA4S6F+PDGzL4E8uoeNnsckVr00/Nz8JywkOMePX9vpKOB1vNhpRchnlv+6NVvb8upu0F5FiNb6tOh6rBQHqVNBUoRbPot683Zvzr5XFdBq0XFT2lJ5185ksJisHEDqI4nc4/VGQ1sx/ID/PgK45vTMA8ow4Q22IFBHO6DZHyyZw6DQJI8HpFvDdwIU/e1fsQxlioq/eaKZgeUQhAHbthY+d3bdYoKls+3bF3TTBcSJX68j555krpy2RBUehJCs68jJnOxui1L/Xr1Bs0RtZMcWYKqtVxKWGQTww1SUP3dN8o6JCLOPtzXLc34SXoKojdQ7NNSGOnE+UPDST7oPTpkilU7tYCyz3Hg8NNAtylQOPWvz02qXooSWQIH4PZkLSvqYxmpHJvKIEk5qwPo1dL67NRfFAudJ31hNprjd0ZstcHYAEewRHTr6VbNuI692uAcHRp63k/5QK1595cCAkHuO76jGGYJPegxVnRTR2D5g==",
      -2111712609
   );
   private static final String FROST_FSH = S.d(
      "TkIlA9APGGjJZVyfsuacqe71sz5mq34iArzj3riqHxY6j7iHo1w1c4FeZ8kdMdTjaKkLHuWBJRpmQSkISros+uf1BBxLYkoRCh+GbdA5C4MKwjwOXoiz8ASJcGevUalyPBa3SpFVqKgO5KnIyWcdb+SChj01iwOtzNBCUsJ1VqzqNuxGWD85jfe81V9KG8f9dApoHNdLx+BFyLr22+k4cdRc3RwUSw96Zq+I8brFGyFws9rUPa6tc5gHQtHejdEYGgXqjWR2JrpzlSRe5xB/YoS4gwqrhc6EduWrj2Xnk04W39l9s5vF1AyHmeJrHrJi/ZABOK8KGhG3ALKsqjFcBDcRr9LdbNRE4iqe4ot57+aYwRdfgfAXZ03+rlqbEVtGw+Ak6E93buBqQRtUrM3eRJYSeEvqnsrt3XxrargWjmUYSj8X0wAGLOE3cL5MZPqdv6R5pJpFJfX1a+7fZPmaRYmup4jBrRVI5YoN7EUYSfzE2qVSL4yULywtDREhcSKBpbfwR6jWkhaO9dbWdudWF3QM+Jv3JbcRVF/0gTCFQcwT1CtVfXMDNXiCXM6JYvnGo/bh9Wh+50l7xSuGUJ4HbNhCJdnaRisby3bjX80JqgOWfutIQ2ppl9Ea10GlNp7kKtAWhyNC8hk3afTQyDeLNJaE0a9bRe3WMQyLTHFT5l2+gOL0i8nubazhFNEhYsRoq7PMxIkJyPNRluUnpfgda1CtNBIE9etRwOfUtLJxxFMqnSUOz0rQWZz71ipJ4/Jo01Q9tEQJB5kgdr8NeXvU6OlM4bVk/UrngueLxBUAp3YK2v+0PrvIBPGzzYXCabU0uuSpp/9nfcd6DeoHFJsoJkoK5k/XCFVceVEAaRHwAS/Ez+tPcNrFpyiLJYRmNmVMUnBjWTe4QM+Py8K6ymTOnWbwArYL0KYXVNsd32bEkxm1rqDa/A1hrRQcutvc0IRB7P/X/WFwLtnbTo+Kg7Zu0JyzA0CO5k9t5C2O0Hgj1SCktPx8KhDdmB0HCHxZ2oQ62p6mdJigNGbdXw6dgFHKl7vMlraX++RLyDhvn7YT4t8LfSSlt2/o3LK0fOzs0wE4huXMR2IUNItEsIwCpYqILjkI/8UYjpOA4WcX0GholmyMlZgJfiOV5Iz7TI8g+koK3ozh0Tx98Od5fR4bDb1BD1eUCXhX32/jKWjJH3iUUnDdC4z4MldjAa9KrHFlLYsQiSqoGHstJzi5CuwBtUAC8wUL62/4nzVtJJTG+DgVTwCDR+jqtrDXoCtbCi/D3l8+DmFnKxS8s9JZpNuBhOC43lt6BZI9uLTYeH7AbzMsX6ALOFmVvyRNncYG1ys2IyVjCcoQGKhFq085jmFhZeY8AZ5a+PR/Oe+ee3RLSEdh0LGR2MIGK23cG4ZPcNcg9NBQ15vNOF3QEI7C+y+pWg+YI4X23scKsa2t0cT7kAVlMO7nstXza4mRw1vpHhOUSpWvDyi4t02QeKl6s9h+cLFmeumu9Fw2qHbI4eTBGGnftBoqaPl7MD1hf54JcjBNlwsTda7ZqzQJlwhTpUb4wSeK/7SXmfbddQYnSBUakbfCE+isIruEfgfcwlEPqUwoH56VB/1b8HkaqWtkm6GIwpYHjnh4urLFSHx1GWr2vFxbcoaJupLAca1X6v/Ak5GTtdnKBEwyfDa/KfVKD9RDKGzhiasUrENONcZvJDrULPaBTv+sDFsNGsjXluX1aQ9VfONn7ZGz+zU9IsJr/ns3Umn3Rozrz7C0ymcYufFey1Ort20enWRkdvdqO8YWI+acGtdiYbLFXJ2QZTaj+RliMLYucQIAd00HdA6ofPscn+pmBPXQsnVa0d+I5duqnC0Q8ZnZ0ADSoWkZURRMVQ==",
      1112606695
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
               S.d("iopMDzCC5ezugPm3aPU=", 1740282169),
               S.d(
                  "sX2SMZwoamJEHIrEpsv6GwqVaMAodMHhGPA9pFLYH8l/4rmdVuVCo7Vyt1TVItxXGPeu0JdOpyfcc/Za2I3CSUScE+J5jiaYn+ShhVlNrmbUYsOYO7EkATJjQYJnryhDJ8dYpY+9Hb71FZQvMwmzdCohIXQBP4Q3gNbhrqCK4W8z1X304D4Elpd3xdI3AxJlJKjnfgQ5Fs4Fm+0KpW7/lhYp63AccFxtLQ5lMjkDO1ghwmRjDJqDfINaL09CFSxZHiUGq1ViSVwePb2UGTGWPaGbbIY+KwS1EdQEsS8oaDYzY88IKhmFbOOPuRTmUf6PhDMdxtNwOGZ5EFG33desA8jTTU3BIGVyGZKNOupu7D7QPhJrUDs=",
                  1692095612
               ),
               S.d(
                  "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",
                  -1633702835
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
               S.d("z5FwIVLQa1s=", -849340825),
               S.d(
                  "wWVULVOzlRlUDSLCeoqOhF4XPJEDPhNK7ZmEkoJAf6DDiwP8O17afcGAGu3TZtIj9Mylpw2LEmEj/BtrZG+q/YKNzusKTBvQQicF2Pj06PpZuv9Gap2xowy2DAxgRzZtl4cHbM22OhlAAxvjveYwQogw289jIqdJkkjTZLCeg1Ku4jJm8ICAJMKH/TkDaH7EQTtgzv+vurCEEL70Ec1pbhV10KolsnkKoqS9jkgmzrySj0IWzjgo9P8nDfNypNvxhS/5rBz1zICWL6v1rPGNZYxtUQd3u2EmLrsJJL+ExkjYenuFVIovymg/N4WHKVs2Uf4NMsJfdlL12XjCQNk=",
                  581781818
               ),
               S.d(
                  "ZufUtaLpx1NH/2fkPLURddcDVx4trp/fdAVO5LeJccnceazm/5PN462ytBwnaLmS3gxcuv6M3srEeSl6UFAlyg+XgNi4hcXqhKXuDjmEI1YM5qFw474+8Mro0Xi8gcML5wiOMKkddZciaoo/tOJGzsGSIE4dfdWSRFYS+l35aptocI7Cx+jFlCpErx9mIf+0B1MCwCtV51lLn5jSH/dU+wF5br/kIN04l02n/iDrHsKI69foc4SPmwhF1xrVYI/L8uKsn7rXCdK+CDr2NK2kl3sAEsR4/9UUdmPPxPCrzBnufbbof9ZZK90wNaJhxQb4xxLW3ylZl3U+nYlB3qhdcR9cyB3Ta4vvhhDhAVtj7XnRF5TTUWNB69XU3o2ccM06t6pbuWcY//D3D8OORBmnl/t/9pljyhnOjCtyjEveZCf0cDOTBWMU8c2iniFhNmbg8LVnMJZDWY1oa/BwIxZu7wOuKM/lpu+26scRSUr78RV4i+5HcLehdZzsYXby3/NprNg34oxtD+wbj4WWcb0O6rwRtoLsgiQOy2h9KvS8DFda7pagiTKliXaSofZoM/OiQbxHGUDuhTe/jjvOPVOUhfKZw3hyo40igpCU8zUfg5zQ2ovJFmurJhGozGg/+/n7v20NyWeSIJkyIiyKB5VtJTOu42NgRA7tLB8trWGs8uvI/oJHQlwJGXsOxKaLEw0X+dyqFyHjKEiwR07wq+03jpAOjsFmX+vsnNbEMcjk+Z1XdzNGhwLwWSpN3R/nPvGV46H4g64ffOe5l1RTsJiPspnGvyM1M6JPqVG4Ox74kHKvbjWxKn8mEWJLNWqOplVxIJXrRYg0dF6jX1BW4n4wtJ8tLRCwaR4bpiIAmrAy+7ffWZxhuOfOPzrSMBM0gYdBwtaQhj6kOe6AHsOEcV8ywoSXBGciMuj4Xe5BLQGSPQ74875rF6wZFXc9gaKcCgnupx9rLIGY/jvSUVy714luScM4wLr1nNmmmHSLDrP1QO5YxUWgMGo2H68GAVCIfwp/EE1iKS3PVaJMsTyDf0uU1l1MMM6AiRm6mSt+PgY6DOQwX7WdYzf+z3sUKp63k2mt2GrgwasjGCl3Rk1/p3hQoCCO82p8jJsCjca58yHjU+1p0xSXpuXESbTsayaQyizlJnPExQ==",
                  1275026619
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
               S.d("XkWZlJLzwT6d9A==", -1702927415),
               S.d(
                  "OlXbzdRBi6M5cOmvsvt7CzKDMDMQncWzl9NpgG+RZyH5FsDK/237KJunxufvk5AfSp4OHXWMhdilAtCjSBRpfxkMF4mu7GPRxgFRovsbDyvw+HYVCZTMdeEbPT1QTFt1NwOB9PhwOtzGz3O8cBB0a8A6VFLcoP/ubr41N4PjT6454YXBtOKPJMX7GFdhSEdoHJK4TtbUBu6wOFhwh6FwCqvGAW4npS3KRR8CUUafjwVD4YxozZogw4upkMcGt8Zdtr6Iv9tfCMt0FPvZ1J+ZFVWv+cMs6wdkttyILaDJeVsEmMfAIslejlKRzGTOuY28lzLw4kOfYJ+0efOEcOXMQfxtW7YdFyu+OEAMwNRC1ErzJaoDeKg=",
                  -1076178119
               ),
               S.d(
                  "3xbx80YGz2krp51YTHHuIhs6kdrYqBWx9jCCi01iZeIc4Fmt47mgHXoiKSGxqjOtmNUyLGjsKCMrzbSE7bWZh6UNNadwM4IF/zLae0LnGI0w51TfwDJ+jxZvGIPr2/BGfbD3buQcv3MbvQcj+lPZ70VC7bWTaFCgMJ3TdH6ahESYbeIAawnbsaiGLqngLXn/Fu2dFWPpfqBF7EQoxN/0EJE4RNNbKE6xLpu1lPpwyDk23Yod+e0x+zzFWfT8EyV7AywMMJgse4mOAmEohlpbBvQyfMOwgnMKd7V8PzyDA/woYQq69GYyR/LxXxFmaUi1MiykQKVcSIGiR8mpqsOZeQaRuCHBk9iQhkabyIIYBvma8GKBrUwQQAimHCiHqIsgMjw2VKffcw+TDMPPJRGSglZ1wpI/7L9cCbsU9MsCuN8Nkl1tBnA8PcwN9TKIQ7o2jaPwqzyFUC9/srrDXieVwvz1wJAjOX5bmzYa5uaWnihHtlVHQcQtHL68Iu968Ri2ViY7DpkutMiaQJRQXnEHJJY+UDveKdA7UJ6QDO92Wrs8r3uicuVHL9dbpHO5aAEr2cEpA5fZ34IrSVwTjFATjJaljcs42fUWQvyffBWuYtSGbQT3Sj7qp4W5BlPG6njeetNYSt/aPVgQ7XIRB8c5sBcU6JSX04R6hUccBdfBeTW++QMjSGu4vUkyPLVHWab+qNmkZopjoZeZ5yLsMpISNMxhBAHgFtr2AKemWE3oT2QQpuLazTulEKqQNTQtjbL/GlOJc4mGUpHfFoErF5lph1DMSjriZf5EGZ5Ar5eTD2BwZwsvFiLdki/z83wmM51D7ohQn0sm0hnE8isDR/5kVgi+P48gbc2ZSUlxIAHVCyYYio7kLlwQoni11hlEDA0Vzdj04aFZrfbngCd9oIfXq1s/91xLe+KrahX4TE1DqqMN0a6W0pvV1gDa5Ei9RE2EXkXeMA0xfOKHt4Gxfi/qVMuEmEj3VTYofoca6elXovN0bMmkC/a9fEbmoAtWoY4W8nbS1fnKgghrBVPcJAOwxJhHBlqoA6oQ7JS1591HvzmBe6JXsmbXfwugKImmWEjUnqNGmie2RYOmvEAfGPCTBOGLfDL9SMlCSdgAhsQrzXb6PhFUtsWA4c9wDnlD8OAiNnMLq3qAnWBfWc4y+jyb1tqHOU9myDikcO2V5RVsT5QbhL796+lPhJaYnZxdyaaNlw9Tc8Rk6N5GdYFW8TJwWymBM7CCDE31Y2Xn+J6mE7cBfxYjP4C7uLeHrBec7ohqpB+VigRnhVyH4vG8ljachJe5FV5FQO8GrUpH87nsJVdA7sddpJkWVZe+3yU2DVSECdT2JkWX2i1DOkWTPy1+4VlfHhaUqb3Z0r24jlYv4Wt3itibeVap84o5U09j78VQKBfpGuGxj6nN5gR8t3SpFoCKbQXRCMW/VRWRKdLt5Zw+QE1zGAyj1M18sKnezPKLZX6NdcNfafG1ih/z7gcd+8IC6Ym2a01CgtayXK8/IOSyu+ay0U8xPMQ//G+IIE/U/wVEJ7NRRCCGANz3MZ3lNKashueB/wQqgPn+e4/L40/rbM3Q8PXePc3kRWp8/lljE0ZBMhk8dVAPOt8nI+wLcyE1yRkGt0AKgaGtYnlY2sKQnMM4ZoXPY4stZJ1Ce/lVmpVc0lSP6KQgNv3B2cmLd91QCiW59HAkCcuKMGugleZvI+bKg6z/Z9zaJes3LZuPhAmu7jDIiYAz8wgINVLz9RdpvzCd9jGedhfPYpxttThUtlZTnzqqFFgig0HlnPMa383wC4jkx53GdB4F4FwokbnEGqzR7LdxQFdBIpKDGYLKeJaJzQWm1ci3IsCas7eGb8Jgnl52SyLLJA==",
                  1349740195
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
      GlStateManager.enableBlend();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.disableAlpha();
      var0.use();
      var0.set(S.d("p72l0lxhuok+Tw==", 675444828), var3, var4);
      var0.set(S.d("iqa5X4Cm0pKQU7hVb60=", -905119641), var5);
      var0.set(S.d("2y99RaDUvuJ28klCS6U=", 1855121472), var6);
      var0.setColour(S.d("bSxXsvqYBgaj/w==", 990463709), var8);
      var0.setColour(S.d("d7K4XJZD3oBG8Ldo", 1030436535), var9);
      var0.setColour(S.d("TgdWFxN87rIyQYww4v6yt1rHf1g=", -651879258), var10);
      var0.setInt(S.d("APcbEF2Hw3Jcaw==", 1069816616), var7);
      quad(var1, var2, var3, var4);
      GlProgram.stop();
      GlStateManager.enableAlpha();
      GlStateManager.disableBlend();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static void blurBackground() {
      blurReady = false;
      GlProgram var0 = blur();
      if (var0 != null) {
         Minecraft var1 = Minecraft.getMinecraft();
         Framebuffer var2 = var1.getFramebuffer();
         if (var2 != null && var2.framebufferTexture != 0) {
            int var3 = var2.framebufferTextureWidth;
            int var4 = var2.framebufferTextureHeight;
            int var5 = Math.max(1, var3 / 2);
            int var6 = Math.max(1, var4 / 2);
            int var7 = Math.max(1, var3 / 4);
            int var8 = Math.max(1, var4 / 4);
            int[] var9 = Fbo.target();
            fboHalf.resize(var5, var6);
            fboA.resize(var7, var8);
            fboB.resize(var7, var8);
            GlStateManager.disableBlend();
            GlStateManager.disableAlpha();
            GlStateManager.disableCull();
            GlStateManager.enableTexture2D();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            var0.use();
            var0.setInt(S.d("x/3S98+09ks=", -2063559960), 0);
            var0.set(S.d("GFOdXxvzXXE=", 1795413297), 0.0F, 0.0F);
            fboHalf.bind(true);
            GlStateManager.bindTexture(var2.framebufferTexture);
            GL11.glTexParameteri(3553, 10241, 9729);
            GL11.glTexParameteri(3553, 10240, 9729);
            fullQuad();
            GL11.glTexParameteri(3553, 10241, var2.framebufferFilter);
            GL11.glTexParameteri(3553, 10240, var2.framebufferFilter);
            fboA.bind(true);
            GlStateManager.bindTexture(fboHalf.texture());
            fullQuad();

            for (int var10 = 0; var10 < 4; var10++) {
               fboB.bind(true);
               GlStateManager.bindTexture(fboA.texture());
               var0.set(S.d("seZCFKezxR0=", -417357891), 1.0F / var7, 0.0F);
               fullQuad();
               fboA.bind(true);
               GlStateManager.bindTexture(fboB.texture());
               var0.set(S.d("pNT36Q9LAB8=", 55643937), 0.0F, 1.0F / var8);
               fullQuad();
            }

            GlProgram.stop();
            Fbo.restore(var9);
            GlStateManager.enableBlend();
            GlStateManager.enableAlpha();
            GlStateManager.bindTexture(0);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            blurTex = fboA.texture();
            blurW = var2.framebufferWidth;
            blurH = var2.framebufferHeight;
            blurReady = true;
         }
      }
   }

   public static void frostedPanel(float var0, float var1, float var2, float var3, float var4, int var5) {
      GlProgram var6 = frost();
      if (blurReady && var6 != null) {
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.disableAlpha();
         GlStateManager.enableTexture2D();
         GlStateManager.bindTexture(blurTex);
         var6.use();
         var6.setInt(S.d("cb7at72D5n9yWg==", -1690246290), 0);
         var6.set(S.d("xrqSSPC60eI+qIg40N8=", -502879295), blurW, blurH);
         var6.set(S.d("yoDMe231Ryj2BQ==", 1281898956), var2, var3);
         var6.set(S.d("euBMklnGe4L8fz5uNDs=", -1271337208), var4);
         var6.setColour(S.d("Ne4ZODRJ6o1/Pg==", -600995307), var5);
         quad(var0, var1, var2, var3);
         GlProgram.stop();
         GlStateManager.bindTexture(0);
         GlStateManager.enableAlpha();
         GlStateManager.disableBlend();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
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
