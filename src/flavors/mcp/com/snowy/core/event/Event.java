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
         throw new IllegalStateException(this.getClass().getSimpleName() + S.d("+NoXuq8dqmplZ3NoXeEvyqpBrKmuL/mXtgKW6m+BoLPVa4/iO/F+fw==", -1662327945));
      }

      this.canceled = var1;
   }
}
