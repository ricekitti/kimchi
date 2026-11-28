package com.snowy.gui.render;

import com.snowy.auth.S;
import java.util.HashMap;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL20;

public final class GlProgram {
   private static final Logger LOGGER = LogManager.getLogger(S.d("CvSyftOuRn13gwdy", -446275273));
   private int program;
   private boolean ok;
   private final Map<String, Integer> uniforms = new HashMap<>();

   public GlProgram(String var1, String var2, String var3) {
      try {
         this.build(var1, var2, var3);
      } catch (Throwable var5) {
         LOGGER.warn(
            S.d(
               "1GmJrZNXSO4WCp8FxVNcR9lP/hYPradF9BHKZlK2Sip1pQ41whvXAk6TJSNmHGDsFMVBXSdplI8ei5DdZRrF59vkOpERcgya2lV7CPTDQlKXRIkd1B+AHdnbNC0JGh3zlNk8MJM6ffTDb0Xba0SgYw==",
               -1521072661
            ),
            new Object[]{var1, var5}
         );
         this.ok = false;
         this.program = 0;
      }
   }

   private void build(String var1, String var2, String var3) {
      int var4 = compile(var1, 35633, var2);
      int var5 = compile(var1, 35632, var3);
      if (var4 != 0 && var5 != 0) {
         this.program = GL20.glCreateProgram();
         GL20.glAttachShader(this.program, var4);
         GL20.glAttachShader(this.program, var5);
         GL20.glLinkProgram(this.program);
         boolean var6 = GL20.glGetProgrami(this.program, 35714) != 0;
         if (!var6) {
            LOGGER.warn(
               S.d("pA9j8yTPcKjQumcOp8h+eXzY99+hfOOpSoN8oh5sLvwcEcL86P9jnuAKY2CI7qteX1S8T2PuWPGxiewQX3uCPtdXh6w=", -36262585),
               new Object[]{var1, GL20.glGetProgramInfoLog(this.program, 2048)}
            );
            GL20.glDeleteProgram(this.program);
            this.program = 0;
         }

         GL20.glDeleteShader(var4);
         GL20.glDeleteShader(var5);
         this.ok = var6;
      } else {
         if (var4 != 0) {
            GL20.glDeleteShader(var4);
         }

         if (var5 != 0) {
            GL20.glDeleteShader(var5);
         }

         this.ok = false;
      }
   }

   private static int compile(String var0, int var1, String var2) {
      int var3 = GL20.glCreateShader(var1);
      GL20.glShaderSource(var3, var2);
      GL20.glCompileShader(var3);
      if (GL20.glGetShaderi(var3, 35713) == 0) {
         LOGGER.warn(
            S.d("f5jdqqS72jMX8i3W6nsZut0lVJVwkzyWt6XT7oz1zlp4z5mfQkhVgY+/H7CYfu47n47j2qh0YS37JfJVGB1uaEZUYcPVQgTefhHvvKoYu/I=", -1415133531),
            new Object[]{
               var0, var1 == 35633 ? S.d("vpKgzuff2AVUo3Gy", -909468821) : S.d("zgUgshoi3Ji5qsrR0blW/A==", -1261108471), GL20.glGetShaderInfoLog(var3, 2048)
            }
         );
         GL20.glDeleteShader(var3);
         return 0;
      } else {
         return var3;
      }
   }

   public boolean ok() {
      return this.ok;
   }

   public void use() {
      GL20.glUseProgram(this.program);
   }

   public static void stop() {
      GL20.glUseProgram(0);
   }

   private int uniform(String var1) {
      Integer var2 = this.uniforms.get(var1);
      if (var2 == null) {
         var2 = GL20.glGetUniformLocation(this.program, var1);
         this.uniforms.put(var1, var2);
      }

      return var2;
   }

   public void set(String var1, float var2) {
      GL20.glUniform1f(this.uniform(var1), var2);
   }

   public void set(String var1, float var2, float var3) {
      GL20.glUniform2f(this.uniform(var1), var2, var3);
   }

   public void set(String var1, float var2, float var3, float var4, float var5) {
      GL20.glUniform4f(this.uniform(var1), var2, var3, var4, var5);
   }

   public void setInt(String var1, int var2) {
      GL20.glUniform1i(this.uniform(var1), var2);
   }

   public void setColour(String var1, int var2) {
      this.set(var1, (var2 >> 16 & 0xFF) / 255.0F, (var2 >> 8 & 0xFF) / 255.0F, (var2 & 0xFF) / 255.0F, (var2 >>> 24) / 255.0F);
   }

   public void delete() {
      if (this.program != 0) {
         GL20.glDeleteProgram(this.program);
      }

      this.program = 0;
      this.ok = false;
      this.uniforms.clear();
   }
}
