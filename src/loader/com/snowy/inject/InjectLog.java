package com.snowy.inject;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

final class InjectLog {
   private static final File FILE = new File(System.getProperty("java.io.tmpdir", "."), "kimchi-inject.log");
   private static final SimpleDateFormat STAMP = new SimpleDateFormat("HH:mm:ss.SSS");
   private static volatile String session;
   private static int lastPercent = -1;

   private InjectLog() {
   }

   static String path() {
      return FILE.getAbsolutePath();
   }

   static File file() {
      return FILE;
   }

   static synchronized void session(String nonce) {
      session = nonce != null && !nonce.trim().isEmpty() ? nonce.trim() : null;
      lastPercent = -1;
   }

   static synchronized void progress(int percent, String what) {
      String s = session;
      if (s != null && percent > lastPercent) {
         lastPercent = percent;
         write("INFO", "[Snowy] progress " + s + " " + percent + " " + what);
      }
   }

   static synchronized void done(String what) {
      String s = session;
      if (s != null) {
         write("INFO", "[Snowy] done " + s + " " + what);
         session = null;
      }
   }

   static synchronized void failed(String why) {
      String s = session;
      if (s != null) {
         write("ERR", "[Snowy] failed " + s + " " + why.replace('\r', ' ').replace('\n', ' '));
         session = null;
      }
   }

   static void out(String message) {
      System.out.println(message);
      write("INFO", message);
   }

   static void err(String message) {
      System.err.println(message);
      write("ERR", message);
   }

   static void err(String message, Throwable t) {
      System.err.println(message);
      t.printStackTrace();
      StringWriter trace = new StringWriter();
      t.printStackTrace(new PrintWriter(trace));
      write("ERR", message + System.lineSeparator() + trace);
   }

   private static synchronized void write(String level, String message) {
      FileWriter writer = null;

      try {
         writer = new FileWriter(FILE, true);
         writer.write(STAMP.format(new Date()) + " [" + level + "] " + message + System.lineSeparator());
      } catch (Throwable var12) {
      } finally {
         if (writer != null) {
            try {
               writer.close();
            } catch (Throwable var11) {
            }
         }
      }
   }
}
