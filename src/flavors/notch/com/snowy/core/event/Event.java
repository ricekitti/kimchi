package com.snowy.core.event;

import com.snowy.auth.S;

public abstract class Event {
   private boolean canceled;

   public boolean isCancelable() {
      return false;
   }

   public boolean isCanceled() {
      return this.canceled;
   }

   public void setCanceled(boolean var1) {
      if (!this.isCancelable()) {
         throw new IllegalStateException(this.getClass().getSimpleName() + S.d("Rmor0CL7IhT3wlwqmTKWSMx1Tmp+qIg14NV3R1pJMdTJSPSK1VfvLQ==", 1266807311));
      }

      this.canceled = var1;
   }
}
