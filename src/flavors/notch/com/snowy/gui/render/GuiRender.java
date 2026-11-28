package com.snowy.gui.render;

import com.snowy.auth.S;
import com.snowy.gui.Draw;
import org.lwjgl.opengl.GL11;

public final class GuiRender {
   private static final String MVP_VSH = S.d(
      "hVG8qnRDQZCpejzVSFgHnTiKGB+Obqouq984xXCi0kdjTh318LfEVCyb8lKLw8f+LyThpJif9BJpJ0bhHFKSB6g7Dihx+Xu5e6na5Go0Xbu1+/vV2F1f8EsBkxod6lFWElHJCkQAPdHvjnpVC02xugzYbWqW7k5Wb3qrq6lL/4Rt31ymfpB71qTiTuzTsSNbXwFR6AHGSo81QvLJD/RQNidZzvCC+IPhW9pl5yguG5UnsIhTLz3BhoXv800mvUYViVi15eYbNZBsmjCj4FtNpuczZ4XgDXoxgxTZnceOZwLuoMxnF+L0cqJpSJ10JXiPAvHuxb6US0RX4e5iCC7kglPCIbAN6Hy8meD5iWWP+orU4XSfZ2A=",
      -2065123497
   );
   private static final String NDC_VSH = S.d(
      "kjJWlYNvbi3s9/HfoTODsFORVUnsjVj0nnvvC2L7V3YzAb2VuhCcyXptgcjdozsNP0G7TsvAzlliNsSHZuGUq1eufeKQeHoTwPcGtO1KH9Vi9N7/sTDkG0I4afLGDYyApfA38u/SY9F/xlQL7Za4vm3tczUR4YD7scdtdh83tSZMcxdRQje88rzFql9Tevii9E8JWSFA72LiLdOHWDW7GQL/46IWs/mlFnh+aWggcQV0vjOqtt9PG+46jt2z3YQ73sRdlFzeddzspmEDZyLsJX0Uuv4bN80OaBHwAXS3iLyiV8sb6adCpKGgyn8pEgIp0VKK+I4IVmvEyfqM0xw=",
      1400013282
   );
   private static final String SDF = S.d(
      "NvvZyWoKZdvuG2nGW4B5jh3z1uXDuYeBp8KA65sqxFvdbyZni00bQmdkLqb3x1/RXjFeGVC0AgBdgE6X6rNieV4aXak+xhK0Zs0UZpQ8SyC0a+HVJYd3qGl1ItgsfTJb1sGWw/gG1EhwFWacxW0ZkD1ODdxKAMp5u0SxxhIR6tp8AHCB3+sc+Ezc4mpNeBWl9bK84ug6qpbWFX9SPkHrmlJoI3rU9FUEyuYRVSDXjX86FShJegdEz04Kyu+bpzZfhQQ+vxFVlkKVie4ut0fFWtvgCsVxUgJigg122vPtXDSdP4RScBSAW0yPmNlTt1QVL1I45mk7Rv4ptUFQVCfjcm5fHP1+9sPFXihPYa3bUtwUnYn5NMcvpQf3bCurZ3FBo82MOw==",
      1986723122
   );
   private static final String ROUNDED_FSH = S.d(
      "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",
      -344523185
   );
   private static final String BLUR_FSH = S.d(
      "VI0eE2I2RNKG2J+v2AY6+R0fL9QBCzbzM9Wfm5L4E/ekwutRCiJkrWWn23keWIzOeHWYVk10Y8ZrBu78cLZopGhB8bxBkjPU+1sdjwsdWmBC8GYkCxqMAe/ZCCrmpSuHoT4TSP4wQqzhAOxyRannJxznI8Zw5VDSp4StDr9n/V1IM+0IlPqt4dUav8bXFNGwMAJiCRR3KOu01f3UxcP7+8i7nVsvQtAJU0JZAf/o54zDMfiFcEcCMOlOXcwPPQ0La2qdHj7GYnq/5lsqXyWO/VNXuSjYe9wa/AuF4RiFCLFFy2Sz4rZWGBAoN9Z6XQOSdqww0+ZCpwul7XShtp4qBMh/ePu2Y3UminZvcJ57ndouPSTwoLm+6N3Ipa17JraEz2HiMZbqiCd5a+krmpac2e0PLk8nggmicnCkTijA68fN1peYBNlaogZkRETwRXFmrigkh+2i1g7p9UD93FMjp8vA5OJcwhFkmrYVi/Q/KcItclcaedNaT1ltkxzcPomtsv89a/Zs1sr6w7Gs1uEXP41KFYNxhATD5FJjy7/+0olO/xwgnzK0xwpL0peNL3Ew+HgydiJ7XXGrQrpXRmNhoFA1wir6EMrtnJmfxfnT8qv0cQElsBmnxvEY97LyDqaPMJcFAPN85M07qY10lw3n9yJ5OlhtZVTIcCM41Fxm6yfZ12R/GOGivs+uazQQ+a0yS9xyrcaEGiOulsH9MkDf/mQ9B/5OY12P5T7euYopjr+ahAJQ7rPR96W5OZ4OODr1JZQAMNLLMUeKJZxeoNeqqJnvubohSjZX2NOMKw345B/qAKRR3poWgH/mhsAWqjA3AMsAExDu+Tj50wErBfZyGQeDh783CnBEwEFnwO0X8a9i59DdTQCTx+QkHSFyfT9puHh8rkUHtvycoQMb1Ia3LO95pcg61A7/6bp03PhD6tojh+fwIEQsWFZRLNN7UqGFJO0iPHynfd/vcGuAjhQLHbqmhKnePLWDxLx1if114cA/HOmZo+VorGlbMZPEUpTopIIuX2phvfsoVPX5dkfmq0XKj/Qu0U2SHa7HusTONH995PAHeyKFYvs4FLrkvHmZk0AeLPgELGXV2OYzYYwSJJFCz0gfqv8TIdt18DLiNMRdLcazTAUFcHHS28Cfmuj94M9byw==",
      262512231
   );
   private static final String FROST_FSH = S.d(
      "Z8oxEirTjy2i6BYABBIgZ72JcOPCPFAyvJFImpVniEuVgtZ+P10mQNUF1pH0dQtrwQUi4g+1ftXGbOfNLzNxylWURf9fiwDChu7b/JEGQJ9ZzXu5e7IkRZvDHb9U2FrETdQU8q6FmGJj1ADrVE7rc2eFVB32239hvxozJU6bXYfwOyr2KD5eox0/L5HKNWhqGTNXuqNRNEQTZcUxzDLEYu5AMmCf8F4FYGSvivpMLv1ck4Qyw6dURfPRCIhrSzFxRS82fV1IMyIXd2kv2e5iB4xEemxammn8glpG8/t06EQVhpp1L4i+hzy8ZaEBb8yY7MYUi/LY022UprLb9GLNgDMxJ6oQTPxDIEtSLO4Xdbahh3X73bfQd+qDqCX3EtT8tgu6MQ5YObe+p6Tcf10fp6pjP/EYzm9h9YIlMjqE3td2U1a27G0oEkHl2LI0H2E9xc+zCzrT8FtBrHF82yr02WQ4weTSrKiDPIfP9CPetWS7VrY9bVkKevASdBq56GM3190qC5z9ZAIIJgzyMsqID6tVs3AAwz7oGnhRJwbVVffRM4Rehsmf2ra0fW1ji5Bd3ObsgZL2KudY2HAaI/AjJSQRVCxitgxvJFfXsG3cR5lDopowgk8ZMrBPEgNlrDhvEf85toYW+JeSs5GNcPMG4uqIolyJFIKu13f3zq2N/32vYMe7fG/voBzhKMD7AGoFNxXKpZ/DNsIMiMZt/edoYU+9nxZrTTPixy/f4FYswpX3A/wZ7Jv/TA7vBgKzv0lb00aJq/TeKCzPzAhF/jIqIOICFe6pXMV8lhxLDTk5TApa/kkmEuxTxagzwfWbltVSnWbSyY5wRManZoGfNyEVVqUtd3sP3p6ZWTJaTW6lYwRx3loAu5m5EFdfPggPJN9WKa8eX+mfOx+0unUWLqUg1WiNfhAhv5Gp8QtLYjRTF6rZVEs3WLDal6HWDGutJARwko3pb0CjMAFuJWkcm+JnIUD1z2IsjUQkbAbTU1/xDeFBZ8jMnhK1TNfyIbSq2N9w9Aqbeiek3d7bEefPybwpSKfQdTdqvQ7/OJiZ5byFuldjD9F9OEuPh+Cn5CwV+dF7z/mJoYNqlWPf4MgYZ61peUqS9nxPfCr4qOybUUrfwKYw8eKT2XMjLHy74Kd3hL1D7wY00XmyexuiI+P5OpEW5cWfHJbiJvWtX7vI6hQ7CGsRgriqU+idYS3svh8dBnCz0szgtWs6rDk+pwwcFomILfZMvfaWnbUSG9pZznTkga0/b5AQbMlXmH8MqbHf8Oevf+G+Ikw1cziINaaxlYr6xorATX2BS0RLXqZ6ZfKVRANMY5pEu8/CDtgYFJpUONVZ+EmS3RFrvczlMp1r3sEc3e38njZArxB3DWeiRnk+xmDuxczKjEI5gyWqEubyCqBND/vbX4pfkpsTndYwzHcgKI8t+nTPFEDgQhvtJxlMkwVyaH67jjF3z/8q/hN+gIYzOgiX75rzF8o5PdDN/4wtwGJ8eaeE9+/Qf1MVyl+Pmx/RcCdaLCEWwrV+UGX5wAaApGKU35hnfGtWFd30icrzUBH95/3VY2LQLsFozDhMA8FuFySuN6j/xKmXoyYDLp8IOd1EP/MTqIsPs2v8pk7CjCAhV6P29ZK1fCXRvsHmBcjnMsSvXjQWA6GAnVADswSUcQb45nWOYh5nsTuNgGemzMVFO+jG+tTiwEdIhqvhS1HbuwZ1DpkqyR6xOgrXoWC8ZG+O3rmV8tGaBrZKyhHx6oaGSoKBA9VopJX9h5TLqJ1LV3ZdoO0vvLTE9+Dz3Sekz1RfDO2GxPyStMvuFDQBSwgwSmkfNekxZlyldV9PcVSe9CFRSE5PUWmsHNXmy5wh8XR3geqxhITGLQ==",
      -743398833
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
               S.d("L/dY30eKy0PqM+GlEw8=", 112950469),
               S.d(
                  "etgywvzgNPF/NnSwsi7TbcbdIDaUN3/E7+VGdwdYiYWS3gJ5HWrFDBeaqPohjrdT1NUg1b0d/Y0Wb79qHe5t2Zu+oWgx90Hlhkw6EQjX79ECCPrGXVRr/p05yNO9Ubzvq0EFSpwd+PqBjqsI6Q0kPXNcNGhPGdR8eetdK96MnfHYCC2k5w/+8L7cKw6PHNh6QHUtLKBK06wTnPYSgLdlpOOQxIqiBnmZ1DskEFyO7qrmI0BOC62Lfk6IbULTAt1qWgE7RToukeg10Y5nONbXpcz0IdrJlUvKPfwALDx39WGNUOojOCkXyxuucQPvs8+UvwVrT6S+tPQQ/FBFkYjDodJghgIPnlq8+iWUzeqZM2uYCk1GkMU=",
                  56634424
               ),
               S.d(
                  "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",
                  1857252753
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
               S.d("W4yT9XeR15A=", 1776529853),
               S.d(
                  "pgOkuDZP5oFzW1A8Z27cfdge4V1dQ3TkEJtp/EMd6xfgkm2jyXmb1zbO4JsM9gdmFn6gkGxNQpF/vzaIfYQc/9PtF1HDU1utaTirpGot4M55J0w/vLYAFTcnWbVBS1FXWuVBA6M4zQYF7VN0GVgOH4vM1tiNU847OCrGHuXhSwI+d5fZJweeuqFWsyxx/kkYEa++ybFEikf4BcORl+sv5D8UcrdN0BAVH21ZtmUuhYTkGx3afcAju5zfY3tzywGb7X4pk1u2qfBrB9NWUeAuJWtThcb1E+DIluWmSOzfDCdcjkIjbJv6dFvrwTFgRcJp3FBKISIUXJuOV8NQKDM=",
                  -684408186
               ),
               S.d(
                  "4ZnBblwXxdwrK9oWBiB18q3ELywTxxskyfPr3XMEj123XxbAhejr3ZyoPQwCjVIbdbuRa/SXc4N5njx1UySE/tLKt9bVcbDDlqz7D0VRc6EQuN5Gf+a9JWvfrqTp1TJ/RWJFJXHevMLfzj+yJVWm/Kpxom9szUsKOPWkNFSyWsmosWSi1kvm3rWep6H0igs/6Q2F6YTfwSI69Fhb6+saLU8Fg4MpyeqdJZs+DaGm+98jvAG+E4HJKl7zkosGvP7MtLgYgSjm4tZEqzQ0IYp7J21QOo/7XY5xS4FlNPWiZf2HqYFt3QF40curNLT3QIBNKzlJloGnrnhzgh1cM7IFBnF9Ui0YpF3HToWtpXAYsyGhAPrNBXGRDSic1Nni7HLz0UDYTJz3o5g1uLjN+i9TjoDT1+t6FmU/lqR+aagOa0t8mrPpePZw5iJ1PSyMeXHwd63Mi5kCbEXydCAzM57R+yMDbu6UZI3GlEkhQITWBnqIueYCCn/4bRHisoRAlSy5DHXk/Ayh0YfqbabOvX1t+a94+xbaWbZkcNUwEqyHCrcZ+JND8BRMz/PqQVkjtxagCQiph2KMOVUqVgiANmIeDYbGq5Q3go5Ai7u65QojnRvHHgKkODPTIeoYYOAtNGuWHMYpjck+gy0m2bs4U0qyodFjn96MslAtuEukMBpHu8AOLJZNG7RiSGMBx7Vfi3z6hiC3pc9nGZoe6WpZft6PZra64mTvK3Wt/+6mB5rHfCgjxBND3rNbqvwnsUp1uSYI+IlzqwswpU3YUYZU2VNnKn0BYI2RWLnOlezhpcHq9E+/IjkxnCIwzzX5O5ufTrzeJafZOrWE4pZBghL/USag9gSrMFVeBcTHmTS4q5gGOsOrwhZuFlplTOKTbQqeoWaU7wHyC5COQ8K625EiPHriZ/B5y1OCbea1N8pd5pj7eERZyiDl1sDnuMehl9Dij1bO9lkqJync3zj9bBQJSCfx+FbG54YzVAMC4YSGB2ZuY/QpZy8FPVjaPRc2kFcig0X6MjOudfYZczZoggMb3Si0ZujsCTUuU8p6eaiJ/qRO+EhqCmHXgGDuA0B/IiCWg/PgyzuE186W1zkoRu18ED3aNLrBg0vd4NPWoW1bHDJx+PAAeiTcjNrkD6ntQ5USpzJyPvNuOg==",
                  1306875364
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
               S.d("ujAM96cZ5JGMvQ==", 1413178182),
               S.d(
                  "N1xafwo4hpC2liXxJ7hXSoV98NOtHgfEpQn2/A99bXPvY/Q60HHz4t1sTbYdmqtAXA4G/mBeTrpeZm4Ovy/LeXjwlsSailUk1nXPCmAHFMTdmTvypcX67VZHbH/idFkc+CxC9yOUNoMHOCpEOkwLcZRKqK81Cw6s8G3zoIlXjH0dJ73evBzcqZXJ/7vdnv0c55nEMXN5Iwjr2B4VZ2AxqR4YXI8t2Jz7O3BU3MQXRrlP4rD5bi3GcnKwjf7rA+0pTDmVGyF6/cQ993aoOSNf30E8NL/AnSJzsDUUCAnyB6q5SOOG853NSXWyl48wJKnYvoRPsBkPEokRhExFD/Gc13dCD9fOx7HLbrZ1IA912JwQZMEcT2s=",
                  -1903905157
               ),
               S.d(
                  "CDI/xIvF3/QFsw7z77sQ4KUNE9LJqwCWGtXyVRTg5/LlHe7qhJnR27GH/yOjSZcJpBXMymjt1nxf8VKBkDx8+ZH6Cmw/DIpHXUpHO7i5svn2ItiNMRMDUVeKPQfFdsiaibe6ngBeh8D0xucp8ed4g6IwO6IT2+zIWLFBAbD1WzTmumWuUCaPlFOCOBQyhipEBSg1jf6yI4u3Gtjb61ZQXmKKcyO05eB7svyNda5bdzx+h/Sf3V+1t/9u74RKdCj9X4n8WpBJk54sxhPlCM9rSs37MHhrdGDEA+SGHmT1TngejL0UqIi3fBRwZfynjRkp50CFKOeQJclgZiCN1zWKnnNROZTn5A1jzoVNOvrRYprax8G1BdzFRAO5CpEL+acOai+3bBYHzBWBZBbKmljQVHkqPe7UrnMh8xs5LlacTl4CR/lEHQGJT5pluzaUxT6Srt3YDonnGdYBHlDvsuTqKqbD+QgAd7KLCJE6tCTVL+kikDUoqy+SRxUZI8zKzWNzLSiQtkJKCtitAbRRU0a7BSmlZB66R+xyI2EJRigUq/enVIuuDkRXV0E+zO1yJMlSEQtAgzbaL/kvBCMZh37L9QBnR7kTq+ZNSiS1e3EDRRkR8OPwp9vYf5c3oryFjG5NlefsWtN2QpKQOmcryLfir7gthZ2UI9gZ6Cn9hA8DQHm6LC/lx0+0BNG0EMOY98bHYzLGA+tWxg85kaQnR+uZL97iekqHDUNXlRtM03Z3bHwAxWmbvnqP5rEkTr7g/MblGyTKkj/syi+JI3s6c1kNn50O2o6aE16QTzgUjyBgeOCTXjFRdEMg92lLI21+wGbqn5rZ/M55FUml4dAPUQTVVJJ7W8S6y1PL2egWUSMXB17WgCgMfDKp9Et/uqxYH+Xj1+B+0zN7+6WYR5t7hMpiTI4h7s5Zy2XQdDi3CrJwfksqXYwMYiBD/YBxX9CAOQzaM3Avmd5hL10VWNpeNFbQYN/sUMuf+7LLtzDoOgPp8h9pSSZGRXx6E7QEwGkGEv94bE3fXJiGPTHCHHeBBS2qa45l9k9tUlRaHwznsN/9Bi8C7U3h1ejGFJLVjpDt0bBm7FrR8VnjX/xxL5PirDG+c7rX5A7IfQ1wGhzHdrR+dQOzsCAXb27Piz+rDDvfyRA1AMz+Y5RmPK075P6jBuHgvdIO30L9Pdu4GSze/LePqjv7q4Z35Nqg8FL5MDjprlh2xrA6fRd8K2cED+kB6IRXrVB8g4IdfC2VIUlNfhif0/iI1w9SGY7GDJ2VeVkZNAAGyJ/OwYz2eexYbRJFl30V15vDhz4qbEhGvDnJ2YSPWVZzqUTX4G0OzvHCBrpHPVAuH7GjTiF3txpb2x/FI1D5vNV3Y0GAdlm2PV+pXKw0X4WQF/IBfulJZXCGaLIr//3adw/PoNj78Y/hA0jlO4v1Znk4r2wfvh/IADTqBkE/JhEFSNTLOO3PS04jeaPoFgjegWgUG3CkucAYX5vafKqq0aSiitH5qDmhGSkQBmTQl42w5lRisXn+beuai3HDT2g83cLBk1VFLdGbfh9FY3nkPXIXISxos+qDVQ6hcWIek3djfTXRCS5ISl6aA5voQQKqytPw9XgqO8CoLmcuaHJBHJ5+2QRkMf19VjEutSOBoRz7CPXT6/CoswlZolurwT3noRmapsFQo+s+O1nfDCgUjuyC3Pl/xbI/MOaZNM/Ql8SnnGL7bQ0cGvx2s3+TkNLjlgypedZ/YT6vPLP8t+l1JXCVx6AirVoaNhqBh7vYzXTTNwk4ZmgGIJWGmm3Vrr7gA0AZV+mztGfon0+y3M3h3AhDX4abDCJZnitpXw5PB15XcRl/DQw1eX83f8gXyZNg821jmyo17rpWIQ==",
                  161910325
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
      bfl.l();
      bfl.a(770, 771, 1, 0);
      bfl.c();
      var0.use();
      var0.set(S.d("XJIWRzDlR/NHkQ==", 1282004156), var3, var4);
      var0.set(S.d("NdvKZJVAqjNITTJEabs=", 1320759463), var5);
      var0.set(S.d("jgGUcMq58gQTP0hWj88=", 1366498936), var6);
      var0.setColour(S.d("YIF9avpndpNkIg==", 1724635607), var8);
      var0.setColour(S.d("QfxVwbA7plIT00wl", -1897990952), var9);
      var0.setColour(S.d("2eLSIu83cdZrZO6wflCR1W4DO5A=", -1161624499), var10);
      var0.setInt(S.d("fT8Wo+nT647f+A==", -2099017920), var7);
      quad(var1, var2, var3, var4);
      GlProgram.stop();
      bfl.d();
      bfl.k();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static void blurBackground() {
      blurReady = false;
      GlProgram var0 = blur();
      if (var0 != null) {
         ave var1 = ave.A();
         bfw var2 = var1.b();
         if (var2 != null && var2.g != 0) {
            int var3 = var2.a;
            int var4 = var2.b;
            int var5 = Math.max(1, var3 / 2);
            int var6 = Math.max(1, var4 / 2);
            int var7 = Math.max(1, var3 / 4);
            int var8 = Math.max(1, var4 / 4);
            int[] var9 = Fbo.target();
            fboHalf.resize(var5, var6);
            fboA.resize(var7, var8);
            fboB.resize(var7, var8);
            bfl.k();
            bfl.c();
            bfl.p();
            bfl.w();
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            var0.use();
            var0.setInt(S.d("c9f00VI8uus=", 1825389986), 0);
            var0.set(S.d("3eXq5dw7we0=", -927969265), 0.0F, 0.0F);
            fboHalf.bind(true);
            bfl.i(var2.g);
            GL11.glTexParameteri(3553, 10241, 9729);
            GL11.glTexParameteri(3553, 10240, 9729);
            fullQuad();
            GL11.glTexParameteri(3553, 10241, var2.j);
            GL11.glTexParameteri(3553, 10240, var2.j);
            fboA.bind(true);
            bfl.i(fboHalf.texture());
            fullQuad();

            for (int var10 = 0; var10 < 4; var10++) {
               fboB.bind(true);
               bfl.i(fboA.texture());
               var0.set(S.d("Hq38MuyM/EQ=", -1213531458), 1.0F / var7, 0.0F);
               fullQuad();
               fboA.bind(true);
               bfl.i(fboB.texture());
               var0.set(S.d("2wpkDcNVy7U=", -403314095), 0.0F, 1.0F / var8);
               fullQuad();
            }

            GlProgram.stop();
            Fbo.restore(var9);
            bfl.l();
            bfl.d();
            bfl.i(0);
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            blurTex = fboA.texture();
            blurW = var2.c;
            blurH = var2.d;
            blurReady = true;
         }
      }
   }

   public static void frostedPanel(float var0, float var1, float var2, float var3, float var4, int var5) {
      GlProgram var6 = frost();
      if (blurReady && var6 != null) {
         bfl.l();
         bfl.a(770, 771, 1, 0);
         bfl.c();
         bfl.w();
         bfl.i(blurTex);
         var6.use();
         var6.setInt(S.d("lp/hoHTBHqJROw==", -1903479033), 0);
         var6.set(S.d("2Ces1JOey78sOePv9Iw=", 1860281001), blurW, blurH);
         var6.set(S.d("i5w4/sBKiIZZyQ==", 1966892822), var2, var3);
         var6.set(S.d("8ZEjpZT2E4PfZQcunxw=", -1832852754), var4);
         var6.setColour(S.d("9opouQ3SqYP28w==", 144137202), var5);
         quad(var0, var1, var2, var3);
         GlProgram.stop();
         bfl.i(0);
         bfl.d();
         bfl.k();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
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
