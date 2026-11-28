package org.codehaus.commons.compiler;

import org.codehaus.commons.nullanalysis.Nullable;

public class LocatedException extends Exception {
   @Nullable
   private final Location location;

   public LocatedException(String var1, @Nullable Location var2) {
      super(var1);
      this.location = var2;
   }

   public LocatedException(String var1, @Nullable Location var2, @Nullable Throwable var3) {
      super(var1, var3);
      this.location = var2;
   }

   @Override
   public String getMessage() {
      return this.location != null ? this.location.toString() + ": " + super.getMessage() : super.getMessage();
   }

   @Nullable
   public Location getLocation() {
      return this.location;
   }
}
