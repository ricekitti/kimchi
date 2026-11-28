package org.codehaus.janino.tools;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.FieldPosition;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import org.codehaus.commons.nullanalysis.Nullable;

public final class HprofScrubber {
   private HprofScrubber() {
   }

   public static void main(String[] var0) throws Exception {
      String var1 = var0.length == 0 ? "java.hprof.txt" : var0[0];
      BufferedReader var2 = new BufferedReader(new FileReader(var1));

      try {
         HashMap var3 = new HashMap();
         ArrayList var4 = new ArrayList();
         ArrayList var5 = new ArrayList();
         String var6 = var2.readLine();

         while (var6 != null) {
            if (var6.startsWith("SITES BEGIN")) {
               var2.readLine();
               var2.readLine();

               while (true) {
                  var6 = var2.readLine();
                  if (var6.startsWith("SITES END")) {
                     break;
                  }

                  StringTokenizer var18 = new StringTokenizer(var6);
                  var18.nextToken();
                  var18.nextToken();
                  var18.nextToken();
                  var18.nextToken();
                  var18.nextToken();
                  var4.add(
                     new HprofScrubber.Site(
                        Integer.parseInt(var18.nextToken()), Integer.parseInt(var18.nextToken()), Integer.parseInt(var18.nextToken()), var18.nextToken()
                     )
                  );
               }
            } else if (var6.startsWith("TRACE ") && var6.endsWith(":")) {
               int var17 = Integer.parseInt(var6.substring(6, var6.length() - 1));
               ArrayList var19 = new ArrayList();

               while (true) {
                  var6 = var2.readLine();
                  if (!var6.startsWith("\t")) {
                     var3.put(new Integer(var17), var19.toArray(new String[var19.size()]));
                     break;
                  }

                  var19.add(var6.substring(1));
               }
            } else if (var6.startsWith("CPU SAMPLES BEGIN")) {
               var2.readLine();

               while (true) {
                  var6 = var2.readLine();
                  if (var6.startsWith("CPU SAMPLES END")) {
                     break;
                  }

                  StringTokenizer var7 = new StringTokenizer(var6);
                  var7.nextToken();
                  var7.nextToken();
                  var7.nextToken();
                  int var8 = Integer.parseInt(var7.nextToken());
                  if (var8 != 0) {
                     int var9 = Integer.parseInt(var7.nextToken());
                     var5.add(new HprofScrubber.Sample(var8, var9));
                  }
               }
            } else {
               var6 = var2.readLine();
            }
         }

         dumpSites(var4.toArray(new HprofScrubber.Site[var4.size()]), var3);
         dumpSamples(var5.toArray(new HprofScrubber.Sample[var5.size()]), var3);
      } finally {
         try {
            var2.close();
         } catch (IOException var15) {
         }
      }
   }

   private static void dumpSites(HprofScrubber.Site[] var0, Map<Integer, String[]> var1) {
      Arrays.sort(var0, new Comparator<Object>() {
         @Override
         public int compare(@Nullable Object var1, @Nullable Object var2) {
            assert var1 != null;
            assert var2 != null;
            return ((HprofScrubber.Site)var2).allocatedBytes - ((HprofScrubber.Site)var1).allocatedBytes;
         }
      });
      int var2 = 0;
      int var3 = 0;

      for (HprofScrubber.Site var7 : var0) {
         var2 += var7.allocatedBytes;
         var3 += var7.allocatedObjects;
      }

      System.out.println("          percent          alloc'ed");
      System.out.println("rank   self  accum      bytes  objects  class name");
      System.out.println("Total:              " + var2 + "  " + var3);
      double var16 = 0.0;
      MessageFormat var17 = new MessageFormat("{0,number,00000} {1,number,00.00}% {2,number,00.00}% {3,number,000000000} {4,number,000000000} {5}");

      for (int var18 = 0; var18 < var0.length; var18++) {
         HprofScrubber.Site var8 = var0[var18];
         double var9 = 100.0 * ((double)var8.allocatedBytes / var2);
         var16 += var9;
         System.out
            .println(
               var17.format(
                  new Object[]{
                     new Integer(var18 + 1),
                     new Double(var9),
                     new Double(var16),
                     new Integer(var8.allocatedBytes),
                     new Integer(var8.allocatedObjects),
                     var8.className
                  },
                  new StringBuffer(),
                  new FieldPosition(0)
               )
            );
         String[] var11 = (String[])var1.get(new Integer(var8.traceNumber));
         if (var11 != null) {
            for (String var15 : var11) {
               System.out.println("                           " + var15);
            }
         }
      }
   }

   private static void dumpSamples(HprofScrubber.Sample[] var0, Map<Integer, String[]> var1) {
      int var2 = 0;

      for (HprofScrubber.Sample var6 : var0) {
         var2 += var6.count;
      }

      System.out.println("          percent");
      System.out.println("rank   self  accum      count");
      System.out.println("Total:              " + var2);
      double var15 = 0.0;
      MessageFormat var16 = new MessageFormat("{0,number,00000} {1,number,00.00}% {2,number,00.00}% {3,number,000000000}");

      for (int var17 = 0; var17 < var0.length; var17++) {
         HprofScrubber.Sample var7 = var0[var17];
         double var8 = 100.0 * ((double)var7.count / var2);
         var15 += var8;
         System.out
            .println(
               var16.format(
                  new Object[]{new Integer(var17 + 1), new Double(var8), new Double(var15), new Integer(var7.count)}, new StringBuffer(), new FieldPosition(0)
               )
            );
         String[] var10 = (String[])var1.get(new Integer(var7.traceNumber));
         if (var10 != null) {
            for (String var14 : var10) {
               System.out.println("                           " + var14);
            }
         }
      }
   }

   private static class Sample {
      public final int count;
      public final int traceNumber;

      Sample(int var1, int var2) {
         this.count = var1;
         this.traceNumber = var2;
      }
   }

   private static class Site {
      public final int allocatedBytes;
      public final int allocatedObjects;
      public final int traceNumber;
      public final String className;

      Site(int var1, int var2, int var3, String var4) {
         this.allocatedBytes = var1;
         this.allocatedObjects = var2;
         this.traceNumber = var3;
         this.className = var4;
      }
   }
}
