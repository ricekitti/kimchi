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
         throw new IllegalStateException(this.getClass().getSimpleName() + S.d("V02KL+7XyfM/tqMqABKmo1NZ4F56fj+ssGAyddXA+BcAAQntpDNy/A==", -2138651321));
      }

      this.canceled = var1;
   }
}
