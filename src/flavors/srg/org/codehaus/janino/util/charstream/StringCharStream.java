package org.codehaus.janino.util.charstream;

import java.io.EOFException;

public class StringCharStream implements CharStream {
   private final String in;
   private int pos;

   public StringCharStream(String var1) {
      this.in = var1;
   }

   @Override
   public int peek() {
      return this.pos == this.in.length() ? -1 : this.in.charAt(this.pos);
   }

   @Override
   public boolean peek(char var1) {
      return this.pos < this.in.length() && this.in.charAt(this.pos) == var1;
   }

   @Override
   public int peek(String var1) {
      return this.pos == this.in.length() ? -1 : var1.indexOf(this.in.charAt(this.pos));
   }

   @Override
   public char read() throws EOFException {
      if (this.pos == this.in.length()) {
         throw new EOFException("Unexpected end-of-input");
      } else {
         return this.in.charAt(this.pos++);
      }
   }

   @Override
   public void read(char var1) throws EOFException, UnexpectedCharacterException {
      if (this.pos == this.in.length()) {
         throw new EOFException("Expected '" + var1 + "' instead of end-of-input");
      }

      if (this.in.charAt(this.pos) != var1) {
         throw new UnexpectedCharacterException("'" + var1 + "' expected instead of '" + this.in.substring(this.pos) + "'");
      }

      this.pos++;
   }

   @Override
   public int read(String var1) throws EOFException, UnexpectedCharacterException {
      if (this.pos == this.in.length()) {
         throw new EOFException("Expected one of '" + var1 + "' instead of end-of-input");
      }

      int var2 = var1.indexOf(this.in.charAt(this.pos));
      if (var2 == -1) {
         throw new UnexpectedCharacterException("One of '" + var1 + "' expected instead of '" + this.in.charAt(this.pos) + "'");
      }

      this.pos++;
      return var2;
   }

   @Override
   public boolean peekRead(char var1) {
      if (this.pos >= this.in.length()) {
         return false;
      } else if (this.in.charAt(this.pos) == var1) {
         this.pos++;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public int peekRead(String var1) {
      if (this.pos >= this.in.length()) {
         return -1;
      }

      int var2 = var1.indexOf(this.in.charAt(this.pos));
      if (var2 != -1) {
         this.pos++;
      }

      return var2;
   }

   @Override
   public void eoi() throws UnexpectedCharacterException {
      if (this.pos < this.in.length()) {
         throw new UnexpectedCharacterException("Unexpected trailing characters '" + this.in.substring(this.pos) + "'");
      }
   }

   @Override
   public boolean atEoi() {
      return this.pos >= this.in.length();
   }

   @Override
   public String toString() {
      return "'" + this.in + "' at offset " + this.pos;
   }
}
