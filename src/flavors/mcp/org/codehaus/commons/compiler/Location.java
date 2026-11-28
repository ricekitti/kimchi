package org.codehaus.commons.compiler;

import java.io.Serializable;
import org.codehaus.commons.nullanalysis.Nullable;

public class Location implements Serializable {
   public static final Location NOWHERE = new Location("<internally generated location>", -1, -1);
   @Nullable
   private final String fileName;
   private final int lineNumber;
   private final int columnNumber;

   public Location(@Nullable String var1, int var2, int var3) {
      this.fileName = var1;
      this.lineNumber = var2;
      this.columnNumber = var3;
   }

   @Nullable
   public String getFileName() {
      return this.fileName;
   }

   public int getLineNumber() {
      return this.lineNumber;
   }

   public int getColumnNumber() {
      return this.columnNumber;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      if (this.fileName != null) {
         var1.append("File '").append(this.fileName).append("', ");
      }

      var1.append("Line ").append(this.lineNumber).append(", ");
      var1.append("Column ").append(this.columnNumber);
      return var1.toString();
   }
}
