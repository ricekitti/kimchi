package com.snowy.z;

import com.snowy.auth.S;
import io.netty.channel.Channel;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.PublicKey;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.SecretKey;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_55766165;
import net.minecraft.unmapped.C_87604186;

final class Recovered_2v {
   private static final String AUTH_HOST = S.d("YdOMbFsj5Rs+kSrCVzpBnuWNaQ2FsDIzPEywmkl4aQngoURCmSSnR+sYiYzBDbc6n/KCGAjfc9EWKtrYaC1Op25b", -1391128104);
   private static final String SOCKET_HOST = S.d("xxEvPFUHNbXGrqp5zGRJtUbONinYoC575mBm6GePSlihQCXGGN44blwYZlL5FJdf6w8n3IdasJrrvA==", 617321957);
   private static final String INITIATOR = S.d("GZCHSm4isckOL29JHfptqDsIJyEjxlwN9uBU9A==", 1735760381);
   private static final String COSMETICS = S.d(
      "Vi7+DPUEGQA6Bo+8MlG6FeOCCQLJ1HDiqB3b+3Czb42aQUgJPd7tYJfZ1LPd6kw0ey8Kc5qcXG66ch93oI4SLV/5iWwt5E17VguRnuSULEzWCWGm18qGxA/lGl6wFsDVIY8=", -381977023
   );
   private static final String HEARTBEAT = S.d(
      "ShNoFrSjoupa5PV0KIAvG/v8voY9WpMd50HOqhY08HS0/IsLYly9xjnqy3ka+ZV2B4vV7Ps2Ip84OmO2rtC5sxRl/brPkZHC/d9fkyzVm0FdEVxxp8sFk7QNBS6nMMZHOYXEyGeL", -1208476200
   );
   private final C_87604186 session;
   private final Recovered_2v.Answers answers;
   private final AtomicInteger nextRequest = new AtomicInteger(1);
   private final Map<String, String> pending = new ConcurrentHashMap<>();
   private volatile Channel channel;
   private volatile boolean ready;
   private volatile boolean closed;

   Recovered_2v(C_87604186 var1, Recovered_2v.Answers var2) {
      this.session = var1;
      this.answers = var2;
   }

   boolean isReady() {
      Channel var1 = this.channel;
      return this.ready && var1 != null && var1.isActive();
   }

   void close() {
      this.closed = true;
      Channel var1 = this.channel;
      if (var1 != null) {
         var1.close();
      }
   }

   void run() throws Exception {
      String var1 = this.login();
      if (!this.closed) {
         NioEventLoopGroup var2 = new NioEventLoopGroup(1);

         try {
            LinkedHashMap var3 = new LinkedHashMap();
            var3.put(S.d("H+VWyO4hKhJzUcI4cYRcx4BtE+8=", 395089382), S.d("YY8gLRuesrltqQ+0gq/HOtA0sEA/y6JOhds=", 1999220222) + f.semver());
            final byte[] var4 = this.presenceHandshake(var1);
            this.channel = j.open(
               var2,
               S.d("UdtSxg3mvrzttv6Dk1arLWdXMf0Ua/oGC+Nc5dypbdHiMwuIHcblW5ludfy31e5BuY2ZcOfNnloHfQ==", -1892233792),
               S.d("Yh5c41VPgD94ug==", 1169896988),
               var3,
               new j.Listener() {
                  @Override
                  public void opened(Channel var1) {
                     j.send(var1, var4);
                     Recovered_2v.this.ready = true;
                     Recovered_2v.this.call(
                        S.d("zdZXDILn9R3AFw==", 1247652898),
                        S.d(
                           "kg2nVFDEcr/cVPPdcy7Qi3hCoLLCxruhjmnl9BfxYCyxhq4HhvkawFQ1rbqq5UPbWEIzRTD38NyJ+MBCaNp0uqJlULDhXQSRzfHoulR7YCYyLudSqLB1S7nE7sCvM6fIXUA=",
                           -714355035
                        ),
                        new byte[0]
                     );
                     Recovered_2v.this.answers.connected();
                  }

                  @Override
                  public void received(Channel var1, byte[] var2x) throws Exception {
                     Recovered_2v.this.receive(var2x);
                  }
               }
            );
            if (this.closed) {
               this.channel.close();
            }

            this.channel
               .eventLoop()
               .scheduleAtFixedRate(
                  new Runnable() {
                     @Override
                     public void run() {
                        if (Recovered_2v.this.isReady()) {
                           Recovered_2v.this.call(
                              S.d("/cJD4COO17cK9AHxdEdfWrbitMtNgY9Dsoc=", 487490177),
                              S.d(
                                 "nJPGDk4eXRZy/8CNJBHIPKdytayIx2yvqLb6vNg06H6vJdCaMflm6oie9jrvjML9VdoozNwwCs9KZwomZ2Xtma4znqxwoEBi+NiBa8mDk6fNav50tqjLcAFT8GeHK1IRa+MdMYOW",
                                 594543925
                              ),
                              new byte[0]
                           );
                        }
                     }
                  },
                  60L,
                  60L,
                  TimeUnit.SECONDS
               );
            this.channel.closeFuture().sync();
         } finally {
            this.ready = false;
            this.channel = null;
            this.pending.clear();
            var2.shutdownGracefully(0L, 2L, TimeUnit.SECONDS);
         }
      }
   }

   void askLogos(Collection<UUID> var1) {
      b.Writer var2 = new b.Writer();

      for (UUID var4 : var1) {
         var2.message(1, b.uuid(var4));
      }

      this.call(
         S.d("uqGpacf3bM5gWaI5g05H0M7loAWnIkYX", -431000189),
         S.d("pp9/9muz7yuOIRadauTSwXYALJx5seDALL7BMniwEOy+f9lIVzHFZwavuibKPY84/J/n76iMoxI16kGI/wQwwX1ipSVAW3GKuoa8S7kUFxn4R0MWM/YEKqWcmPl8B/fMkzI=", -208622000),
         var2.toByteArray()
      );
   }

   private void call(String var1, String var2, byte[] var3) {
      Channel var4 = this.channel;
      if (var4 != null) {
         String var5 = Integer.toString(this.nextRequest.getAndIncrement());
         this.pending.put(var5, var1);
         j.send(var4, new b.Writer().bytes(1, var5.getBytes(StandardCharsets.UTF_8)).string(2, var2).string(3, var1).bytes(4, var3).toByteArray());
      }
   }

   private void receive(byte[] var1) throws Exception {
      b.Reader var2 = new b.Reader(var1);

      while (var2.next()) {
         if (var2.field() != 1) {
            var2.skip();
         } else {
            b.Reader var3 = new b.Reader(var2.bytes());
            String var4 = null;
            byte[] var5 = new byte[0];

            while (var3.next()) {
               if (var3.field() == 1) {
                  var4 = new String(var3.bytes(), StandardCharsets.UTF_8);
               } else if (var3.field() == 2) {
                  var5 = var3.bytes();
               } else {
                  var3.skip();
               }
            }

            String var6 = var4 == null ? null : this.pending.remove(var4);
            if (S.d("/z2rIWGb1aNuEQ==", 1088904962).equals(var6)) {
               this.readOwnLogo(var5);
            } else if (S.d("esY6IOThMwh1mwvf0lbOFdOn6w/Nd7Wk", -1669101862).equals(var6)) {
               this.readLogos(var5);
            }
         }
      }
   }

   private void readOwnLogo(byte[] var1) throws Exception {
      b.Reader var2 = new b.Reader(var1);
      int var3 = -1;

      while (var2.next()) {
         if (var2.field() == 1) {
            var3 = readColour(var2.bytes());
         } else {
            var2.skip();
         }
      }

      this.answers.ownLogo(var3);
   }

   private void readLogos(byte[] var1) throws Exception {
      b.Reader var2 = new b.Reader(var1);

      while (var2.next()) {
         if (var2.field() != 1) {
            var2.skip();
         } else {
            b.Reader var3 = new b.Reader(var2.bytes());
            UUID var4 = null;
            int var5 = 16777215;

            while (var3.next()) {
               if (var3.field() == 1) {
                  var4 = b.readUuid(var3.bytes());
               } else if (var3.field() == 2) {
                  var5 = readColour(var3.bytes());
               } else {
                  var3.skip();
               }
            }

            if (var4 != null) {
               this.answers.lunarPlayer(var4, var5);
            }
         }
      }
   }

   private static int readColour(byte[] var0) throws Exception {
      b.Reader var1 = new b.Reader(var0);

      while (var1.next()) {
         if (var1.field() == 1) {
            return (int)var1.varint() & 16777215;
         }

         var1.skip();
      }

      return 16777215;
   }

   private byte[] presenceHandshake(String var1) {
      b.Writer var2 = new b.Writer().message(1, this.player()).int32(2, 2).string(3, var1);
      b.Writer var3 = new b.Writer().message(1, new b.Writer().string(1, S.d("68fBRpRaJTg=", -1570196305))).message(2, clientVersion());
      String var4 = System.getenv(S.d("cK3mNsq5Ts89xXuV6EU0sEQCJ2lrQORqpRVtMIJreqqni6a/Kd8ZURGVTVM=", 2074633767));
      return new b.Writer()
         .message(1, var2)
         .message(2, new b.Writer().string(1, f.launcherVersion()))
         .string(5, System.getProperty(S.d("xH4/OvVKrVvicVOJeVI=", -66923979)))
         .string(6, var4 != null ? var4 : System.getProperty(S.d("+dumPFK1ow2Qyy8AhCQ=", -1062829715)))
         .message(7, new b.Writer().string(2, Minecraft.m_20213497().f_58088711.f_30640995))
         .message(8, var3)
         .string(11, System.getProperty(S.d("sQuHYjkWb/t9abX9JtAphEO3cvQ=", 1362615614)))
         .toByteArray();
   }

   private static b.Writer clientVersion() {
      return new b.Writer().string(1, f.branch()).string(2, f.commit()).string(3, f.semver());
   }

   private b.Writer player() {
      return new b.Writer().message(1, b.uuid(this.session.m_57854410().getId())).string(2, this.session.m_46001946());
   }

   private String login() throws Exception {
      final CompletableFuture var1 = new CompletableFuture();
      NioEventLoopGroup var2 = new NioEventLoopGroup(1);

      try {
         LinkedHashMap var3 = new LinkedHashMap();
         var3.put(S.d("ynESu7nUE0o3vUO1", -961739890), S.d("fcPoF0inrZHYwvLp4hsHJGveKDbl86mQS+Sw1uYqXEfzb16G+/IgbU7hXug=", 1797549991));
         var3.put(S.d("q/nQ8cfkmh3qmgQp7LAb2ExqxUA=", 1605042242), S.d("lT2fLktIGYXiuijlL2DjzrhdtVCJzfO5sVI=", 321268850) + f.semver());
         var3.put(S.d("6kEjWmivL7X1O0rS7u8Y5GzHybKYHg==", -919735076), S.d("Z99GGDOHZgUPmOAQaqwO6SQCaE7Zx57YcDD0Qw==", -402883790));
         Channel var4 = j.open(
            var2,
            S.d("pFFLq1q87LlhDgTXVA6FI+rJQ4/Daz7M0pFHHn6ICnj17MRf+fDzE3/n+h3jvKfAnMTWEERrQkSLPb5YzdGpBA/F", -1812452058),
            S.d("JOGtLuR88hGHxg==", 853766597),
            var3,
            new j.Listener() {
               @Override
               public void opened(Channel var1x) {
                  j.send(
                     var1x,
                     new b.Writer()
                        .message(
                           1, new b.Writer().message(1, Recovered_2v.this.player()).string(2, S.d("NGB5QdqtN/X6OIIwuu6AqrODLxmXd9ZrvMIYJQ==", -1904268471))
                        )
                        .toByteArray()
                  );
               }

               @Override
               public void received(Channel var1x, byte[] var2x) throws Exception {
                  b.Reader var3x = new b.Reader(var2x);

                  while (var3x.next()) {
                     if (var3x.field() == 1) {
                        Recovered_2v.this.answerChallenge(var1x, var3x.bytes());
                     } else if (var3x.field() == 2) {
                        var1.complete(Recovered_2v.readJwt(var3x.bytes()));
                     } else {
                        var3x.skip();
                     }
                  }
               }
            }
         );
         var4.closeFuture()
            .addListener(
               new GenericFutureListener<Future<Void>>() {
                  public void operationComplete(Future<Void> var1x) {
                     var1.completeExceptionally(
                        new IllegalStateException(
                           S.d(
                              "/iwX5exVn34/Kdx6o70YYe8J8NJPxUzPO1o4U0jU5g1Fd76BBgjj8KZfJaiUweaa2OLYb21bNd1cIOIdc2xtZm01TI9BR/kuELdwShTfTpH82MmoDS8=",
                              -548534735
                           )
                        )
                     );
                  }
               }
            );

         try {
            return (String)var1.get(20L, TimeUnit.SECONDS);
         } finally {
            var4.close();
         }
      } finally {
         var2.shutdownGracefully(0L, 2L, TimeUnit.SECONDS);
      }
   }

   private void answerChallenge(Channel var1, byte[] var2) throws Exception {
      byte[] var3 = null;
      byte[] var4 = null;
      b.Reader var5 = new b.Reader(var2);

      while (var5.next()) {
         if (var5.field() == 1) {
            var3 = var5.bytes();
         } else if (var5.field() == 2) {
            var4 = var5.bytes();
         } else {
            var5.skip();
         }
      }

      if (var3 != null && var4 != null) {
         PublicKey var6 = C_55766165.m_11800723(var3);
         SecretKey var7 = C_55766165.m_45899671();
         String var8 = new BigInteger(C_55766165.m_36033183("", var6, var7)).toString(16);
         Minecraft.m_20213497().m_00670264().joinServer(this.session.m_57854410(), this.session.m_50076801(), var8);
         j.send(
            var1,
            new b.Writer()
               .message(2, new b.Writer().bytes(1, C_55766165.m_79447193(var6, var7.getEncoded())).bytes(2, C_55766165.m_79447193(var6, var4)))
               .toByteArray()
         );
      } else {
         j.send(
            var1,
            new b.Writer()
               .message(3, new b.Writer().string(1, S.d("C4YuoQAYWVzIr9YgMm7K77NoDDM+rrdRGic83R+af2HpuNLIRfv5QpQMfAb14kVpEDnFFmSAGNs=", 919394857)))
               .toByteArray()
         );
      }
   }

   private static String readJwt(byte[] var0) throws Exception {
      b.Reader var1 = new b.Reader(var0);

      while (var1.next()) {
         if (var1.field() == 1) {
            return var1.string();
         }

         var1.skip();
      }

      throw new IllegalStateException(S.d("eJr3upbVlqyaNGPI0bANk6uYG05V/GafsrroJH+UMDwhHt0RqHVQeoIcjhsxLp68Z+8HvQedD1qaW/ln2gZhgOuM5Nw=", 1971010204));
   }

   interface Answers {
      void connected();

      void ownLogo(int var1);

      void lunarPlayer(UUID var1, int var2);
   }
}
