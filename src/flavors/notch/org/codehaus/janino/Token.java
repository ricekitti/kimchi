package org.codehaus.janino;

import org.codehaus.commons.compiler.Location;
import org.codehaus.commons.nullanalysis.Nullable;

public final class Token {
   @Nullable
   private final String fileName;
   private final int lineNumber;
   private final int columnNumber;
   @Nullable
   private Location location;
   public final TokenType type;
   public final String value;

   public Token(@Nullable String var1, int var2, int var3, TokenType var4, String var5) {
      this.fileName = var1;
      this.lineNumber = var2;
      this.columnNumber = var3;
      this.type = var4;
      this.value = var5;
   }

   public Token(Location var1, TokenType var2, String var3) {
      this.fileName = var1.getFileName();
      this.lineNumber = var1.getLineNumber();
      this.columnNumber = var1.getColumnNumber();
      this.location = var1;
      this.type = var2;
      this.value = var3;
   }

   public Location getLocation() {
      return this.location != null ? this.location : (this.location = new Location(this.fileName, this.lineNumber, this.columnNumber));
   }

   @Override
   public String toString() {
      return this.value;
   }
}
