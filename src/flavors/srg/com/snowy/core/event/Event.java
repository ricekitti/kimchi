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
         throw new IllegalStateException(this.getClass().getSimpleName() + S.d("wDUDtb2rT6PtTBRhawbIAAvF5Q04puLsgBJgIYzlKpuE7tUqJ+EkMw==", -1583319361));
      }

      this.canceled = var1;
   }
}
