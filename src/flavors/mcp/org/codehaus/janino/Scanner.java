package org.codehaus.janino;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.compiler.Location;
import org.codehaus.commons.compiler.io.Readers;
import org.codehaus.commons.nullanalysis.Nullable;

public class Scanner {
   public static final String SYSTEM_PROPERTY_SOURCE_DEBUGGING_ENABLE = "org.codehaus.janino.source_debugging.enable";
   public static final String SYSTEM_PROPERTY_SOURCE_DEBUGGING_DIR = "org.codehaus.janino.source_debugging.dir";
   public static final String SYSTEM_PROPERTY_SOURCE_DEBUGGING_KEEP = "org.codehaus.janino.source_debugging.keep";
   private final StringBuilder sb = new StringBuilder();
   @Nullable
   private final String fileName;
   private final Reader in;
   private boolean ignoreWhiteSpace;
   private int nextChar = -1;
   private int nextButOneChar = -1;
   private boolean crLfPending;
   private int nextCharLineNumber;
   private int nextCharColumnNumber;
   private int tokenLineNumber;
   private int tokenColumnNumber;
   private static final Set<String> JAVA_KEYWORDS = new HashSet<>(
      Arrays.asList(
         "abstract",
         "assert",
         "boolean",
         "break",
         "byte",
         "case",
         "catch",
         "char",
         "class",
         "const",
         "continue",
         "default",
         "do",
         "double",
         "else",
         "enum",
         "extends",
         "final",
         "finally",
         "float",
         "for",
         "goto",
         "if",
         "implements",
         "import",
         "instanceof",
         "int",
         "interface",
         "long",
         "native",
         "new",
         "package",
         "private",
         "protected",
         "public",
         "return",
         "short",
         "static",
         "strictfp",
         "super",
         "switch",
         "synchronized",
         "this",
         "throw",
         "throws",
         "transient",
         "try",
         "void",
         "volatile",
         "while"
      )
   );
   private static final Set<String> JAVA_OPERATORS = new HashSet<>(
      Arrays.asList(
         "(",
         ")",
         "{",
         "}",
         "[",
         "]",
         ";",
         ",",
         ".",
         "@",
         "::",
         "=",
         ">",
         "<",
         "!",
         "~",
         "?",
         ":",
         "->",
         "==",
         "<=",
         ">=",
         "!=",
         "&&",
         "||",
         "++",
         "--",
         "+",
         "-",
         "*",
         "/",
         "&",
         "|",
         "^",
         "%",
         "<<",
         ">>",
         ">>>",
         "+=",
         "-=",
         "*=",
         "/=",
         "&=",
         "|=",
         "^=",
         "%=",
         "<<=",
         ">>=",
         ">>>="
      )
   );

   @Deprecated
   public Scanner(String var1) throws IOException {
      this(var1, new FileInputStream(var1));
   }

   @Deprecated
   public Scanner(String var1, String var2) throws IOException {
      this(var1, new FileInputStream(var1), var2);
   }

   @Deprecated
   public Scanner(File var1) throws IOException {
      this(var1.getAbsolutePath(), new FileInputStream(var1), null);
   }

   @Deprecated
   public Scanner(File var1, @Nullable String var2) throws IOException {
      this(var1.getAbsolutePath(), new FileInputStream(var1), var2);
   }

   public Scanner(@Nullable String var1, InputStream var2) throws IOException {
      this(var1, new InputStreamReader(var2), 1, 0);
   }

   public Scanner(@Nullable String var1, InputStream var2, @Nullable String var3) throws IOException {
      this(var1, var3 == null ? new InputStreamReader(var2) : new InputStreamReader(var2, var3), 1, 0);
   }

   public Scanner(@Nullable String var1, Reader var2) throws IOException {
      this(var1, var2, 1, 0);
   }

   public Scanner(@Nullable String var1, Reader var2, int var3, int var4) throws IOException {
      if (var1 == null && Boolean.getBoolean("org.codehaus.janino.source_debugging.enable")) {
         String var5 = System.getProperty("org.codehaus.janino.source_debugging.dir");
         boolean var6 = Boolean.getBoolean("org.codehaus.janino.source_debugging.keep");
         File var7 = var5 == null ? null : new File(var5);
         File var8 = File.createTempFile("janino", ".java", var7);
         if (!var6) {
            var8.deleteOnExit();
         }

         var2 = Readers.teeReader(var2, new FileWriter(var8), true);
         var1 = var8.getAbsolutePath();
      }

      this.fileName = var1;
      this.in = new UnicodeUnescapeReader(var2);
      this.nextCharLineNumber = var3;
      this.nextCharColumnNumber = var4;
   }

   public void setIgnoreWhiteSpace(boolean var1) {
      this.ignoreWhiteSpace = var1;
   }

   @Nullable
   public String getFileName() {
      return this.fileName;
   }

   @Deprecated
   public void close() throws IOException {
      this.in.close();
   }

   public Location location() {
      return new Location(this.fileName, this.tokenLineNumber, this.tokenColumnNumber);
   }

   private Token token(TokenType var1, String var2) {
      return new Token(this.fileName, this.tokenLineNumber, this.tokenColumnNumber, var1, var2);
   }

   public Token produce() throws CompileException, IOException {
      if (this.peek() == -1) {
         return this.token(TokenType.END_OF_INPUT, "end-of-input");
      }

      if (this.ignoreWhiteSpace && Character.isWhitespace(this.peek())) {
         do {
            this.read();
            if (this.peek() == -1) {
               return this.token(TokenType.END_OF_INPUT, "end-of-input");
            }
         } while (Character.isWhitespace(this.peek()));
      }

      this.tokenLineNumber = this.nextCharLineNumber;
      this.tokenColumnNumber = this.nextCharColumnNumber;
      this.sb.setLength(0);
      TokenType var1 = this.scan();
      String var2 = this.sb.toString();
      if (var1 == TokenType.KEYWORD || var1 == TokenType.BOOLEAN_LITERAL || var1 == TokenType.NULL_LITERAL || var1 == TokenType.OPERATOR) {
         var2 = var2.intern();
      }

      return this.token(var1, var2);
   }

   private TokenType scan() throws CompileException, IOException {
      if (Character.isWhitespace(this.peek())) {
         do {
            this.read();
         } while (this.peek() != -1 && Character.isWhitespace(this.peek()));

         return TokenType.WHITE_SPACE;
      } else if (this.peekRead(47)) {
         if (this.peekRead(-1)) {
            return TokenType.OPERATOR;
         }

         if (this.peekRead(61)) {
            return TokenType.OPERATOR;
         }

         if (!this.peekRead(47)) {
            if (this.peekRead(42)) {
               boolean var3 = false;

               while (this.peek() != -1) {
                  char var2 = this.read();
                  if (var3) {
                     if (var2 == '/') {
                        return TokenType.C_STYLE_COMMENT;
                     }

                     if (var2 != '*') {
                        var3 = false;
                     }
                  } else if (var2 == '*') {
                     var3 = true;
                  }
               }

               throw new CompileException("Unexpected end-of-input in C-style comment", this.location());
            } else {
               return TokenType.OPERATOR;
            }
         } else {
            while (!this.peek("\r\n") && !this.peekRead(-1)) {
               this.read();
            }

            return TokenType.C_PLUS_PLUS_STYLE_COMMENT;
         }
      } else if (Character.isJavaIdentifierStart((char)this.peek())) {
         this.read();

         while (Character.isJavaIdentifierPart((char)this.peek())) {
            this.read();
         }

         String var1 = this.sb.toString();
         if ("true".equals(var1)) {
            return TokenType.BOOLEAN_LITERAL;
         } else if ("false".equals(var1)) {
            return TokenType.BOOLEAN_LITERAL;
         } else if ("null".equals(var1)) {
            return TokenType.NULL_LITERAL;
         } else {
            return JAVA_KEYWORDS.contains(var1) ? TokenType.KEYWORD : TokenType.IDENTIFIER;
         }
      } else if (!Character.isDigit((char)this.peek()) && (this.peek() != 46 || !Character.isDigit(this.peekButOne()))) {
         if (this.peekRead(34)) {
            if (this.peek() == 34 && this.peekButOne() == 34) {
               this.read();
               this.read();

               while (this.peekRead(" \t")) {
               }

               if (this.peekRead(13)) {
                  this.peekRead(10);
               } else if (!this.peekRead(10)) {
                  throw new CompileException("Line break expected after \"\"\"", this.location());
               }

               while (!this.peekRead(34) || !this.peekRead(34) || !this.peekRead(34)) {
                  this.read();
               }

               return TokenType.TEXT_BLOCK;
            } else {
               while (!this.peekRead(34)) {
                  this.scanLiteralCharacter();
               }

               return TokenType.STRING_LITERAL;
            }
         } else if (this.peekRead(39)) {
            if (this.peek() == 39) {
               throw new CompileException("Single quote must be backslash-escaped in character literal", this.location());
            } else {
               this.scanLiteralCharacter();
               if (!this.peekRead(39)) {
                  throw new CompileException("Closing single quote missing", this.location());
               } else {
                  return TokenType.CHARACTER_LITERAL;
               }
            }
         } else {
            if (!JAVA_OPERATORS.contains(String.valueOf((char)this.peek()))) {
               throw new CompileException("Invalid character input \"" + (char)this.peek() + "\" (character code " + this.peek() + ")", this.location());
            }

            do {
               this.read();
            } while (JAVA_OPERATORS.contains(this.sb.toString() + (char)this.peek()));

            return TokenType.OPERATOR;
         }
      } else {
         return this.scanNumericLiteral();
      }
   }

   private TokenType scanNumericLiteral() throws CompileException, IOException {
      if (this.peekRead(48)) {
         if (isOctalDigit(this.peek()) || this.peek() == 95 && (this.peekButOne() == 95 || isOctalDigit(this.peekButOne()))) {
            this.read();

            while (isOctalDigit(this.peek()) || this.peek() == 95 && (this.peekButOne() == 95 || isOctalDigit(this.peekButOne()))) {
               this.read();
            }

            if (this.peek("89")) {
               throw new CompileException("Digit '" + (char)this.peek() + "' not allowed in octal literal", this.location());
            } else {
               return this.peekRead("lL") ? TokenType.INTEGER_LITERAL : TokenType.INTEGER_LITERAL;
            }
         } else {
            if (this.peekRead("lL")) {
               return TokenType.INTEGER_LITERAL;
            }

            if (this.peekRead("fFdD")) {
               return TokenType.FLOATING_POINT_LITERAL;
            }

            if (this.peek(".Ee")) {
               if (this.peekRead(46)) {
                  while (isDecimalDigit(this.peek()) || this.peek() == 95 && (this.peekButOne() == 95 || isDecimalDigit(this.peekButOne()))) {
                     this.read();
                  }
               }

               if (this.peekRead("eE")) {
                  this.peekRead("-+");
                  if (!isDecimalDigit(this.peek())) {
                     throw new CompileException("Exponent missing after \"E\"", this.location());
                  }

                  this.read();

                  while (isDecimalDigit(this.peek()) || this.peek() == 95 && (this.peekButOne() == 95 || isDecimalDigit(this.peekButOne()))) {
                     this.read();
                  }
               }

               this.peekRead("fFdD");
               return TokenType.FLOATING_POINT_LITERAL;
            } else if (this.peekRead("xX")) {
               while (isHexDigit(this.peek())) {
                  this.read();
               }

               while (isHexDigit(this.peek()) || this.peek() == 95 && (this.peekButOne() == 95 || isHexDigit(this.peekButOne()))) {
                  this.read();
               }

               if (!this.peek(".pP")) {
                  return this.peekRead("lL") ? TokenType.INTEGER_LITERAL : TokenType.INTEGER_LITERAL;
               }

               if (this.peekRead(46) && isHexDigit(this.peek())) {
                  this.read();

                  while (isHexDigit(this.peek()) || this.peek() == 95 && (this.peekButOne() == 95 || isHexDigit(this.peekButOne()))) {
                     this.read();
                  }
               }

               if (!this.peekRead("pP")) {
                  throw new CompileException("\"p\" missing in hexadecimal floating-point literal", this.location());
               }

               this.peekRead("-+");
               if (!isDecimalDigit(this.peek())) {
                  throw new CompileException("Unexpected character \"" + (char)this.peek() + "\" in hexadecimal floating point literal", this.location());
               }

               this.read();

               while (isDecimalDigit(this.peek()) || this.peek() == 95 && (isDecimalDigit(this.peekButOne()) || this.peekButOne() == 95)) {
                  this.read();
               }

               this.peekRead("fFdD");
               return TokenType.FLOATING_POINT_LITERAL;
            } else {
               if (!this.peekRead("bB")) {
                  return TokenType.INTEGER_LITERAL;
               }

               if (!isBinaryDigit(this.peek())) {
                  throw new CompileException("Binary digit expected after \"0b\"", this.location());
               }

               this.read();

               while (isBinaryDigit(this.peek()) || this.peek() == 95 && (this.peekButOne() == 95 || isBinaryDigit(this.peekButOne()))) {
                  this.read();
               }

               return this.peekRead("lL") ? TokenType.INTEGER_LITERAL : TokenType.INTEGER_LITERAL;
            }
         }
      } else {
         if (this.peek() != 46 || !isDecimalDigit(this.peekButOne())) {
            if (!isDecimalDigit(this.peek())) {
               throw new CompileException("Numeric literal begins with invalid character '" + (char)this.peek() + "'", this.location());
            }

            this.read();

            while (isDecimalDigit(this.peek()) || this.peek() == 95 && (this.peekButOne() == 95 || isDecimalDigit(this.peekButOne()))) {
               this.read();
            }

            if (this.peekRead("lL")) {
               return TokenType.INTEGER_LITERAL;
            }

            if (this.peekRead("fFdD")) {
               return TokenType.FLOATING_POINT_LITERAL;
            }

            if (!this.peek(".eE")) {
               return TokenType.INTEGER_LITERAL;
            }
         }

         if (this.peekRead(46) && isDecimalDigit(this.peek())) {
            this.read();

            while (isDecimalDigit(this.peek()) || this.peek() == 95 && (this.peekButOne() == 95 || isDecimalDigit(this.peekButOne()))) {
               this.read();
            }
         }

         if (this.peekRead("eE")) {
            this.peekRead("-+");
            if (!isDecimalDigit(this.peek())) {
               throw new CompileException("Exponent missing after \"E\"", this.location());
            }

            this.read();

            while (isDecimalDigit(this.peek()) || this.peek() == 95 && (this.peekButOne() == 95 || isDecimalDigit(this.peekButOne()))) {
               this.read();
            }
         }

         this.peekRead("fFdD");
         return TokenType.FLOATING_POINT_LITERAL;
      }
   }

   private static boolean isDecimalDigit(int var0) {
      return var0 >= 48 && var0 <= 57;
   }

   private static boolean isHexDigit(int var0) {
      return var0 >= 48 && var0 <= 57 || var0 >= 65 && var0 <= 70 || var0 >= 97 && var0 <= 102;
   }

   private static boolean isOctalDigit(int var0) {
      return var0 >= 48 && var0 <= 55;
   }

   private static boolean isBinaryDigit(int var0) {
      return var0 == 48 || var0 == 49;
   }

   private void scanLiteralCharacter() throws CompileException, IOException {
      if (this.peek() == -1) {
         throw new CompileException("EOF in literal", this.location());
      }

      if (this.peek() == 13 || this.peek() == 10) {
         throw new CompileException("Line break in literal not allowed", this.location());
      }

      if (!this.peekRead(92)) {
         this.read();
      } else {
         int var1 = "btnfr\"'\\".indexOf(this.peek());
         if (var1 != -1) {
            this.read();
         } else if (this.peek("01234567")) {
            char var2 = this.read();
            if (this.peekRead("01234567")) {
               if (this.peekRead("01234567")) {
                  if ("0123".indexOf(var2) == -1) {
                     throw new CompileException("Invalid octal escape", this.location());
                  }
               }
            }
         } else {
            throw new CompileException("Invalid escape sequence", this.location());
         }
      }
   }

   private int peek() throws CompileException, IOException {
      if (this.nextChar != -1) {
         return this.nextChar;
      }

      try {
         return this.nextChar = this.internalRead();
      } catch (UnicodeUnescapeException var2) {
         throw new CompileException(var2.getMessage(), this.location(), var2);
      }
   }

   private boolean peek(String var1) throws CompileException, IOException {
      return var1.indexOf((char)this.peek()) != -1;
   }

   private int peekButOne() throws CompileException, IOException {
      if (this.nextButOneChar != -1) {
         return this.nextButOneChar;
      }

      this.peek();

      try {
         return this.nextButOneChar = this.internalRead();
      } catch (UnicodeUnescapeException var2) {
         throw new CompileException(var2.getMessage(), this.location(), var2);
      }
   }

   private char read() throws CompileException, IOException {
      this.peek();
      if (this.nextChar == -1) {
         throw new CompileException("Unexpected end-of-input", this.location());
      }

      char var1 = (char)this.nextChar;
      this.sb.append(var1);
      this.nextChar = this.nextButOneChar;
      this.nextButOneChar = -1;
      return var1;
   }

   private boolean peekRead(int var1) throws CompileException, IOException {
      if (this.peek() == var1) {
         if (this.nextChar != -1) {
            this.sb.append((char)this.nextChar);
         }

         this.nextChar = this.nextButOneChar;
         this.nextButOneChar = -1;
         return true;
      } else {
         return false;
      }
   }

   private boolean peekRead(String var1) throws CompileException, IOException {
      if (this.peek() == -1) {
         return false;
      }

      if (var1.indexOf((char)this.nextChar) == -1) {
         return false;
      }

      this.sb.append((char)this.nextChar);
      this.nextChar = this.nextButOneChar;
      this.nextButOneChar = -1;
      return true;
   }

   private int internalRead() throws IOException, CompileException {
      int var1;
      try {
         var1 = this.in.read();
      } catch (UnicodeUnescapeException var3) {
         throw new CompileException(var3.getMessage(), this.location(), var3);
      }

      if (var1 == 13) {
         this.nextCharLineNumber++;
         this.nextCharColumnNumber = 0;
         this.crLfPending = true;
      } else if (var1 == 10) {
         if (this.crLfPending) {
            this.crLfPending = false;
         } else {
            this.nextCharLineNumber++;
            this.nextCharColumnNumber = 0;
         }
      } else if (var1 == 9) {
         this.nextCharColumnNumber = this.nextCharColumnNumber - this.nextCharColumnNumber % 8 + 8;
         this.crLfPending = false;
      } else {
         this.nextCharColumnNumber++;
         this.crLfPending = false;
      }

      return var1;
   }
}
