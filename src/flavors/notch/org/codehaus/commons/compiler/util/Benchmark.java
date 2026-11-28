package org.codehaus.commons.compiler.util;

import java.util.Stack;
import org.codehaus.commons.nullanalysis.Nullable;

public class Benchmark {
   private final Stack<Long> beginTimes = new Stack<>();
   private final boolean reportingEnabled;
   private final Benchmark.Reporter reporter;
   private static final String PAD = "                       ";

   public void begin() {
      this.beginTimes.push(System.currentTimeMillis());
   }

   public long end() {
      return System.currentTimeMillis() - this.beginTimes.pop();
   }

   public Benchmark(boolean var1) {
      this.reportingEnabled = var1;
      this.reporter = new Benchmark.Reporter() {
         @Override
         public void report(String var1) {
            System.out.println(var1);
         }
      };
   }

   public Benchmark(boolean var1, Benchmark.Reporter var2) {
      this.reportingEnabled = var1;
      this.reporter = var2;
   }

   public void beginReporting() {
      if (this.reportingEnabled) {
         this.reportIndented("Beginning...");
         this.begin();
      }
   }

   public void beginReporting(String var1) {
      if (this.reportingEnabled) {
         this.reportIndented(var1 + "...");
         this.begin();
      }
   }

   public void endReporting() {
      if (this.reportingEnabled) {
         this.reportIndented("... took " + this.end() + " ms");
      }
   }

   public void endReporting(String var1) {
      if (this.reportingEnabled) {
         this.reportIndented("... took " + this.end() + " ms: " + var1);
      }
   }

   public void report(String var1) {
      if (this.reportingEnabled) {
         this.reportIndented(var1);
      }
   }

   public void report(@Nullable String var1, @Nullable Object var2) {
      if (this.reportingEnabled) {
         String var3 = var1 == null
            ? ""
            : var1 + ": " + (var1.length() < "                       ".length() ? "                       ".substring(var1.length()) : "");
         if (var2 == null) {
            this.reportIndented(var3 + "(undefined)");
         } else if (var2.getClass().isArray()) {
            Object[] var4 = (Object[])var2;
            if (var4.length == 0) {
               this.reportIndented(var3 + "(empty)");
            } else if (var4.length == 1) {
               this.reportIndented(var3 + var4[0].toString());
            } else {
               this.reportIndented(var1 == null ? "Array:" : var1 + ':');
               this.begin();

               try {
                  for (Object var8 : var4) {
                     this.report(null, var8);
                  }
               } finally {
                  this.end();
               }
            }
         } else {
            this.reportIndented(var3 + var2.toString());
         }
      }
   }

   private void reportIndented(String var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = this.beginTimes.size(); var3 > 0; var3--) {
         var2.append("  ");
      }

      var2.append(var1);
      this.reporter.report(var2.toString());
   }

   public interface Reporter {
      void report(String var1);
   }
}
