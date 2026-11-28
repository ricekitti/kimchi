package org.codehaus.janino;

import java.io.IOException;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.compiler.Location;
import org.codehaus.commons.compiler.WarningHandler;
import org.codehaus.commons.nullanalysis.Nullable;

public class TokenStreamImpl implements TokenStream {
   private final Scanner scanner;
   @Nullable
   private String docComment;
   @Nullable
   private Token previousToken;
   @Nullable
   private Token nextToken;
   @Nullable
   private Token nextButOneToken;
   @Nullable
   private WarningHandler warningHandler;

   public TokenStreamImpl(Scanner var1) {
      (this.scanner = var1).setIgnoreWhiteSpace(true);
   }

   private Token produceToken() throws CompileException, IOException {
      while (true) {
         Token var1 = this.scanner.produce();
         switch (var1.type) {
            case WHITE_SPACE:
            case C_PLUS_PLUS_STYLE_COMMENT:
               break;
            case C_STYLE_COMMENT:
               if (var1.value.startsWith("/**") && this.docComment != null) {
                  this.warning("MDC", "Misplaced doc comment", this.scanner.location());
                  this.docComment = null;
               }
               break;
            default:
               return var1;
         }
      }
   }

   @Nullable
   public String doc() {
      String var1 = this.docComment;
      this.docComment = null;
      return var1;
   }

   @Override
   public Token peek() throws CompileException, IOException {
      if (this.nextToken == null) {
         this.nextToken = this.produceToken();
      }

      assert this.nextToken != null;
      return this.nextToken;
   }

   @Override
   public Token peekNextButOne() throws CompileException, IOException {
      if (this.nextToken == null) {
         this.nextToken = this.produceToken();
      }

      if (this.nextButOneToken == null) {
         this.nextButOneToken = this.produceToken();
      }

      assert this.nextButOneToken != null;
      return this.nextButOneToken;
   }

   @Override
   public boolean peek(String var1) throws CompileException, IOException {
      return this.peek().value.equals(var1);
   }

   @Override
   public int peek(String... var1) throws CompileException, IOException {
      return indexOf(var1, this.peek().value);
   }

   @Override
   public boolean peek(TokenType var1) throws CompileException, IOException {
      return this.peek().type == var1;
   }

   @Override
   public int peek(TokenType... var1) throws CompileException, IOException {
      return indexOf(var1, this.peek().type);
   }

   @Override
   public boolean peekNextButOne(String var1) throws CompileException, IOException {
      return this.peekNextButOne().value.equals(var1);
   }

   @Override
   public Token read() throws CompileException, IOException {
      if (this.nextToken == null) {
         return this.previousToken = this.produceToken();
      }

      Token var1 = this.nextToken;
      assert var1 != null;
      this.previousToken = var1;
      this.nextToken = this.nextButOneToken;
      this.nextButOneToken = null;
      return var1;
   }

   @Override
   public void read(String var1) throws CompileException, IOException {
      String var2 = this.read().value;
      if (!var2.equals(var1)) {
         throw this.compileException("'" + var1 + "' expected instead of '" + var2 + "'");
      }
   }

   @Override
   public int read(String... var1) throws CompileException, IOException {
      Token var2 = this.read();
      String var3 = var2.value;
      int var4 = indexOf(var1, var3);
      if (var4 != -1) {
         return var4;
      }

      if (var3.startsWith(">")) {
         int var5 = indexOf(var1, ">");
         if (var5 != -1) {
            Location var6 = var2.getLocation();
            this.nextToken = new Token(var6.getFileName(), var6.getLineNumber(), var6.getColumnNumber() + 1, TokenType.OPERATOR, var3.substring(1));
            return var5;
         }
      }

      throw this.compileException("One of '" + join(var1, " ") + "' expected instead of '" + var3 + "'");
   }

   @Override
   public String read(TokenType var1) throws CompileException, IOException {
      Token var2 = this.read();
      if (var2.type != var1) {
         throw new CompileException(var1 + " expected instead of '" + var2.value + "'", var2.getLocation());
      } else {
         return var2.value;
      }
   }

   @Override
   public int read(TokenType... var1) throws CompileException, IOException {
      Token var2 = this.read();
      TokenType var3 = var2.type;
      int var4 = indexOf(var1, var3);
      if (var4 != -1) {
         return var4;
      } else {
         throw this.compileException("One of '" + join(var1, " ") + "' expected instead of '" + var3 + "'");
      }
   }

   @Override
   public boolean peekRead(String var1) throws CompileException, IOException {
      if (this.nextToken != null) {
         if (!this.nextToken.value.equals(var1)) {
            return false;
         }

         this.previousToken = this.nextToken;
         this.nextToken = this.nextButOneToken;
         this.nextButOneToken = null;
         return true;
      } else {
         Token var2 = this.produceToken();
         if (var2.value.equals(var1)) {
            this.previousToken = var2;
            return true;
         } else {
            this.nextToken = var2;
            return false;
         }
      }
   }

   @Override
   public int peekRead(String... var1) throws CompileException, IOException {
      if (this.nextToken != null) {
         int var4 = indexOf(var1, this.nextToken.value);
         if (var4 == -1) {
            return -1;
         }

         this.previousToken = this.nextToken;
         this.nextToken = this.nextButOneToken;
         this.nextButOneToken = null;
         return var4;
      } else {
         Token var2 = this.produceToken();
         int var3 = indexOf(var1, var2.value);
         if (var3 != -1) {
            this.previousToken = var2;
            return var3;
         } else {
            this.nextToken = var2;
            return -1;
         }
      }
   }

   @Nullable
   @Override
   public String peekRead(TokenType var1) throws CompileException, IOException {
      Token var2 = this.nextToken;
      if (var2 != null) {
         if (var2.type != var1) {
            return null;
         }

         this.previousToken = this.nextToken;
         this.nextToken = this.nextButOneToken;
         this.nextButOneToken = null;
         return var2.value;
      } else {
         var2 = this.produceToken();
         if (var2.type == var1) {
            this.previousToken = var2;
            return var2.value;
         } else {
            this.nextToken = var2;
            return null;
         }
      }
   }

   @Override
   public int peekRead(TokenType... var1) throws CompileException, IOException {
      if (this.nextToken != null) {
         int var4 = indexOf(var1, this.nextToken.type);
         if (var4 != -1) {
            this.previousToken = this.nextToken;
            this.nextToken = this.nextButOneToken;
            this.nextButOneToken = null;
         }

         return var4;
      } else {
         Token var2 = this.produceToken();
         int var3 = indexOf(var1, var2.type);
         if (var3 != -1) {
            this.previousToken = var2;
            return var3;
         } else {
            this.nextToken = var2;
            return -1;
         }
      }
   }

   @Override
   public Location location() {
      return this.previousToken != null ? this.previousToken.getLocation() : this.scanner.location();
   }

   private static int indexOf(String[] var0, String var1) {
      for (int var2 = 0; var2 < var0.length; var2++) {
         if (var0[var2].equals(var1)) {
            return var2;
         }
      }

      return -1;
   }

   private static int indexOf(TokenType[] var0, TokenType var1) {
      for (int var2 = 0; var2 < var0.length; var2++) {
         if (var0[var2].equals(var1)) {
            return var2;
         }
      }

      return -1;
   }

   @Override
   public void setWarningHandler(@Nullable WarningHandler var1) {
      this.warningHandler = var1;
   }

   @Override
   public String toString() {
      return this.nextToken + "/" + this.nextButOneToken + "/" + this.scanner.location();
   }

   private void warning(String var1, String var2, @Nullable Location var3) throws CompileException {
      if (this.warningHandler != null) {
         this.warningHandler.handleWarning(var1, var2, var3);
      }
   }

   protected final CompileException compileException(String var1) {
      return new CompileException(var1, this.scanner.location());
   }

   private static String join(@Nullable Object[] var0, String var1) {
      if (var0 == null) {
         return "(null)";
      }

      if (var0.length == 0) {
         return "(zero length array)";
      }

      StringBuilder var2 = new StringBuilder().append(var0[0]);

      for (int var3 = 1; var3 < var0.length; var3++) {
         var2.append(var1).append(var0[var3]);
      }

      return var2.toString();
   }
}
