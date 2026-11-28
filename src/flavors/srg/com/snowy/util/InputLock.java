package com.snowy.util;

public final class InputLock {
   private InputLock() {
   }

   public static boolean locked() {
      return Claims.held(Claims.Resource.CLICKS);
   }
}
