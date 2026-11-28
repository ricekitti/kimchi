package com.snowy.auth;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.NetworkInterface;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Hwid {
   private static volatile String cached;

   private Hwid() {
   }

   public static String get() {
      String h = cached;
      if (h == null) {
         cached = h = compute();
      }

      return h;
   }

   private static String compute() {
      String machine = osMachineId();
      String basis = machine != null && !machine.isEmpty() ? machine : macBasis();
      return Crypto.hex(Crypto.sha256(Crypto.utf8(basis.toLowerCase() + "|snowy"))).substring(0, 32);
   }

   private static String osMachineId() {
      String os = prop("os.name").toLowerCase();

      try {
         if (os.contains("win")) {
            String out = run("reg", "query", "HKLM\\SOFTWARE\\Microsoft\\Cryptography", "/v", "MachineGuid", "/reg:64");
            Matcher m = Pattern.compile("MachineGuid\\s+REG_SZ\\s+([0-9A-Fa-f-]{16,})").matcher(out);
            if (m.find()) {
               return m.group(1).trim();
            }
         } else if (os.contains("mac")) {
            String out = run("/usr/sbin/ioreg", "-rd1", "-c", "IOPlatformExpertDevice");
            Matcher m = Pattern.compile("IOPlatformUUID\"?\\s*=\\s*\"([0-9A-Fa-f-]+)\"").matcher(out);
            if (m.find()) {
               return m.group(1).trim();
            }
         } else {
            for (String path : new String[]{"/etc/machine-id", "/var/lib/dbus/machine-id"}) {
               File f = new File(path);
               if (f.isFile()) {
                  String id = new String(Files.readAllBytes(f.toPath()), Crypto.UTF8).trim();
                  if (!id.isEmpty()) {
                     return id;
                  }
               }
            }
         }
      } catch (Throwable var7) {
      }

      return null;
   }

   private static String macBasis() {
      List<String> macs = new ArrayList<>();

      try {
         Enumeration<NetworkInterface> ifaces = NetworkInterface.getNetworkInterfaces();

         while (ifaces != null && ifaces.hasMoreElements()) {
            NetworkInterface ni = ifaces.nextElement();

            try {
               byte[] mac = ni.getHardwareAddress();
               if (mac != null && mac.length == 6 && !allZero(mac) && (mac[0] & 2) == 0) {
                  macs.add(Crypto.hex(mac));
               }
            } catch (Throwable var4) {
            }
         }
      } catch (Throwable var5) {
      }

      Collections.sort(macs);
      StringBuilder sb = new StringBuilder();

      for (String mac : macs) {
         sb.append(mac).append('|');
      }

      return sb.append(prop("os.name")).append('|').append(prop("user.name")).toString();
   }

   private static String run(String... command) throws Exception {
      Process p = new ProcessBuilder(command).redirectErrorStream(true).start();
      StringBuilder sb = new StringBuilder();
      BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream(), Crypto.UTF8));

      String line;
      while ((line = r.readLine()) != null) {
         sb.append(line).append('\n');
      }

      p.waitFor();
      return sb.toString();
   }

   private static boolean allZero(byte[] mac) {
      for (byte b : mac) {
         if (b != 0) {
            return false;
         }
      }

      return true;
   }

   private static String prop(String key) {
      try {
         String v = System.getProperty(key);
         return v == null ? "" : v;
      } catch (Throwable t) {
         return "";
      }
   }
}
