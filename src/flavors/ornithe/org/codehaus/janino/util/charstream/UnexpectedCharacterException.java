package org.codehaus.janino.util.charstream;

import java.io.IOException;

public class UnexpectedCharacterException extends IOException {
   private static final long serialVersionUID = 1L;

   public UnexpectedCharacterException() {
   }

   public UnexpectedCharacterException(String var1) {
      super(var1);
   }
}
