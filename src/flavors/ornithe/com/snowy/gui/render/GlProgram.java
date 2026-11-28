package com.snowy.gui.render;

import com.snowy.auth.S;
import java.util.HashMap;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL20;

public final class GlProgram {
   private static final Logger LOGGER = LogManager.getLogger(S.d("9M/PGnLJ3aHu3w==", 1293472034));
   private int program;
   private boolean ok;
   private final Map<String, Integer> uniforms = new HashMap<>();

   public GlProgram(String var1, String var2, String var3) {
      try {
         this.build(var1, var2, var3);
      } catch (Throwable var5) {
         LOGGER.warn(
            S.d(
               "Y1RRy00Ao35MSoHp/PGj2pI1V2hPMCA0mccob8O7t0jjjqouVs4iD6OvLTRyDpVfP/fTCFglT0XRL5EVfLRck8NgPnUq8k6xoJlQse+5SabBJlzS/UlPIym503VuKessCF9KAtNwZ2dSrV3P0dE=",
               -770335938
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
               S.d("kX/mJvhHoasial4kKqfPvZnaVqESOTze19T3mjRRIGMhPRJJBq487TSCqlzLCPTegqU12qMN37fjiMg/DfX6R0tc", -443003314),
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
            S.d("cR4nLli0C8/hWgTk1wYoxVFIHnNEYYiFR/MzyK3KXZkBVbailF0QWodkLLJfr1B/Qx/h3c7ma6FBNkW3zpXXKK7n0gDUrpW7ikG+cBYX", -400154898),
            new Object[]{
               var0, var1 == 35633 ? S.d("wvKHuj/uJ50ruvkE", -1203925197) : S.d("bxgwQfJLAwmQeat52znJ1Q==", 1342190361), GL20.glGetShaderInfoLog(var3, 2048)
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
