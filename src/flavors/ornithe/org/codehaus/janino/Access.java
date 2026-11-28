package org.codehaus.janino;

public enum Access {
   PRIVATE,
   PROTECTED,
   DEFAULT,
   PUBLIC;

   public static Access fromString(String var0) {
      if ("private".equals(var0)) {
         return PRIVATE;
      } else if ("protected".equals(var0)) {
         return PROTECTED;
      } else if ("public".equals(var0)) {
         return PUBLIC;
      } else {
         throw new IllegalArgumentException(var0);
      }
   }

   @Override
   public String toString() {
      return this.name().toLowerCase();
   }
}
