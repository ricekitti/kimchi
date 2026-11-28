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
import net.minecraft.util.CryptManager;
import net.minecraft.util.Session;

final class Recovered_2y {
   private static final String AUTH_HOST = S.d("a+74Vj8p6NnIndehwpEGVvGAYeQIKj0QSHQpIu2e4qz+RS9buA77smc3nPa6xrCNr2zkXH3GJD3rxwAciGPtbJ9f", -513924957);
   private static final String SOCKET_HOST = S.d("4qC7/DqJRdCTQ55RvZY+5VJcWoyCBitIgTJTND5A7EOi6FQlzxZSX/vduuvu/BRbM3n5Ou6apNX1eQ==", 1725906406);
   private static final String INITIATOR = S.d("zSdE0KxBMQ4Fm+Xh8ZlBQDGLY41TK9oew4uptA==", -1027652537);
   private static final String COSMETICS = S.d(
      "h0mRnNNWfZm8byVAvjB1Q9nWN92/Kul/YAR1FzR6o1fWZ1+i1Ms9Lh9NWWNHRuns6dgpy3ro4yA3YHoqET86qbqiZ/HNSVmGaoIkKHRTMmCRkWGN3zt4RuN3z30kulSaDfQ=", -53314403
   );
   private static final String HEARTBEAT = S.d(
      "w8XK8ml95jAGDCfD0PIbu4fh1ZmwXNbpzadVI0tUrw3OGlWA+YGUsiHIIOEY609K4PYU/luLbP4YVuhHHrZnzy0XwK/8nvjFm1PZw/mPkz08NdYhjfGLTyXM+qSk6Q0Da6Nwad6F", 947148290
   );
   private final Session session;
   private final Recovered_2y.Answers answers;
   private final AtomicInteger nextRequest = new AtomicInteger(1);
   private final Map<String, String> pending = new ConcurrentHashMap<>();
   private volatile Channel channel;
   private volatile boolean ready;
   private volatile boolean closed;

   Recovered_2y(Session var1, Recovered_2y.Answers var2) {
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
            var3.put(S.d("KOcHWRz7XiCWQwxpf5WCg4tLxAA=", -340587611), S.d("F/W5lYJGXyvIUhqFN6igaGjYdSvx/84WZMs=", -21771284) + d.semver());
            final byte[] var4 = this.presenceHandshake(var1);
            this.channel = h.open(
               var2,
               S.d("LfcfdBeUmeCkf6/BOFGN8bDi9T47/swnIlXlOnsFHIIoOo/EiqfpMVN9saXOFJQtruc5WZE/AYiIQA==", 1872045790),
               S.d("mG0iFdNpYFld2g==", -1698460199),
               var3,
               new h.Listener() {
                  @Override
                  public void opened(Channel var1) {
                     h.send(var1, var4);
                     Recovered_2y.this.ready = true;
                     Recovered_2y.this.call(
                        S.d("P5gikYX7IcEonw==", 237216795),
                        S.d(
                           "/k5bluiWWQTQVEiiaB6iZiimbU0PLuzrEUKACfpRH/vzckgB0mJXYI/NHt7BBFZjr1gkBjgMJTSljgDoy5Xx9jcRLzWnHspWONC9rKSPxiop4S2zCP8lBYk2Mlbd17yjfHc=",
                           1144743062
                        ),
                        new byte[0]
                     );
                     Recovered_2y.this.answers.connected();
                  }

                  @Override
                  public void received(Channel var1, byte[] var2x) throws Exception {
                     Recovered_2y.this.receive(var2x);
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
                        if (Recovered_2y.this.isReady()) {
                           Recovered_2y.this.call(
                              S.d("zjZIKTY6tZPFArwANgSL48I3KPbcZ/QuthY=", 485063158),
                              S.d(
                                 "fQXRRMYP46ZamS3v5yVl9UXsZ46piEqa+ghIUQxeq1gGFUi89Ajh5TqgBEei0WZXat6O43+XD2T+V7e9De/YZTZDUB2/1hUNkAlW42RLLVL21lowazg+VRbKd9gxMMrOl24XDX88",
                                 1564086898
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
      Recovered_9.Writer var2 = new Recovered_9.Writer();

      for (UUID var4 : var1) {
         var2.message(1, Recovered_9.uuid(var4));
      }

      this.call(
         S.d("TBw/1g7bIl+LmZhSLpb4z4aIWHZnn6Os", 972264491),
         S.d(
            "dSqNA7B//H/4jjum6lbrMeqUZoAxhp/Q/+jDfLg/UPfUXEnUklH0PUlLOo40Q2G4uaCzppD4uou7+sHMuZlHlSLbCqA+kI8IEM7+Wu3SD8AQHTPImFokWc+K6+jfDatxD64=", -1447605548
         ),
         var2.toByteArray()
      );
   }

   private void call(String var1, String var2, byte[] var3) {
      Channel var4 = this.channel;
      if (var4 != null) {
         String var5 = Integer.toString(this.nextRequest.getAndIncrement());
         this.pending.put(var5, var1);
         h.send(var4, new Recovered_9.Writer().bytes(1, var5.getBytes(StandardCharsets.UTF_8)).string(2, var2).string(3, var1).bytes(4, var3).toByteArray());
      }
   }

   private void receive(byte[] var1) throws Exception {
      Recovered_9.Reader var2 = new Recovered_9.Reader(var1);

      while (var2.next()) {
         if (var2.field() != 1) {
            var2.skip();
         } else {
            Recovered_9.Reader var3 = new Recovered_9.Reader(var2.bytes());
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
            if (S.d("3/dBK6zs0QOUQA==", -1649916959).equals(var6)) {
               this.readOwnLogo(var5);
            } else if (S.d("K2m2NVsOEyKNTIyU1ozcktJ31e4WoCjK", -92163550).equals(var6)) {
               this.readLogos(var5);
            }
         }
      }
   }

   private void readOwnLogo(byte[] var1) throws Exception {
      Recovered_9.Reader var2 = new Recovered_9.Reader(var1);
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
      Recovered_9.Reader var2 = new Recovered_9.Reader(var1);

      while (var2.next()) {
         if (var2.field() != 1) {
            var2.skip();
         } else {
            Recovered_9.Reader var3 = new Recovered_9.Reader(var2.bytes());
            UUID var4 = null;
            int var5 = 16777215;

            while (var3.next()) {
               if (var3.field() == 1) {
                  var4 = Recovered_9.readUuid(var3.bytes());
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
      Recovered_9.Reader var1 = new Recovered_9.Reader(var0);

      while (var1.next()) {
         if (var1.field() == 1) {
            return (int)var1.varint() & 16777215;
         }

         var1.skip();
      }

      return 16777215;
   }

   private byte[] presenceHandshake(String var1) {
      Recovered_9.Writer var2 = new Recovered_9.Writer().message(1, this.player()).int32(2, 2).string(3, var1);
      Recovered_9.Writer var3 = new Recovered_9.Writer()
         .message(1, new Recovered_9.Writer().string(1, S.d("Um+P6y4gH7U=", 1449464518)))
         .message(2, clientVersion());
      String var4 = System.getenv(S.d("dfiY527Gn/nXN1wszIsVeOb47eq5nkwqA1/HK1HZDwjFrb4vvvXNJFcaKXk=", 757953101));
      return new Recovered_9.Writer()
         .message(1, var2)
         .message(2, new Recovered_9.Writer().string(1, d.launcherVersion()))
         .string(5, System.getProperty(S.d("Ar06sA5KMpGjomYrVBU=", 2088351673)))
         .string(6, var4 != null ? var4 : System.getProperty(S.d("ti0K7Mv0El3vD0KYXKs=", -1563865051)))
         .message(7, new Recovered_9.Writer().string(2, Minecraft.func_71410_x().field_71474_y.field_74363_ab))
         .message(8, var3)
         .string(11, System.getProperty(S.d("RcD0J56J0NfJO+cl7abZl7SnCKM=", -1603871097)))
         .toByteArray();
   }

   private static Recovered_9.Writer clientVersion() {
      return new Recovered_9.Writer().string(1, d.branch()).string(2, d.commit()).string(3, d.semver());
   }

   private Recovered_9.Writer player() {
      return new Recovered_9.Writer().message(1, Recovered_9.uuid(this.session.func_148256_e().getId())).string(2, this.session.func_111285_a());
   }

   private String login() throws Exception {
      final CompletableFuture var1 = new CompletableFuture();
      NioEventLoopGroup var2 = new NioEventLoopGroup(1);

      try {
         LinkedHashMap var3 = new LinkedHashMap();
         var3.put(S.d("SLKWFlDTLl9ydmtj", -435204564), S.d("lyE2YGj7sdsgWGmynyLnXwbPJAPrZOsn4p7pm+3Ra9g1/Zss3sHgXU/tql0=", 12345994));
         var3.put(S.d("ABCI/4Yhqwsg40eN2ry1c9Esi68=", 1464477180), S.d("E/G5a4R4EO89bhNofit2IGSmP/CYFSD9wTo=", 1516617739) + d.semver());
         var3.put(S.d("UyFIz6ZpmyuXyOa+eWeN1zrPWnk/kw==", 2128495743), S.d("OqHLj/KO5/dgGq93YUb5HffKoMVWijeuQMSCFg==", -139579013));
         Channel var4 = h.open(
            var2,
            S.d("kvc+Qj8+kyJXblZMK9IVbpBgtQQXW6/hcGCg9kyujcMi1nVBhT0WA5CNRnTRZMGS86GAbgA4H5nVuf46us7JmIo7", -1444996378),
            S.d("QFpR4HFjVDWt6w==", 1303451135),
            var3,
            new h.Listener() {
               @Override
               public void opened(Channel var1x) {
                  h.send(
                     var1x,
                     new Recovered_9.Writer()
                        .message(
                           1,
                           new Recovered_9.Writer()
                              .message(1, Recovered_2y.this.player())
                              .string(2, S.d("QwSdyYO1tC20gr7t66DmRLr8y6v40t7tOqVDig==", 1604616690))
                        )
                        .toByteArray()
                  );
               }

               @Override
               public void received(Channel var1x, byte[] var2x) throws Exception {
                  Recovered_9.Reader var3x = new Recovered_9.Reader(var2x);

                  while (var3x.next()) {
                     if (var3x.field() == 1) {
                        Recovered_2y.this.answerChallenge(var1x, var3x.bytes());
                     } else if (var3x.field() == 2) {
                        var1.complete(Recovered_2y.readJwt(var3x.bytes()));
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
                              "+pSrW333MyeS5uyMtGSu80NtokDmJcKEutt9bGh8012APCj9HNMIWjS5OacWiNuqbMWhXicRNE+yZPGYZad9nBnzqzUaSNdvZ3kOJYUXB7qUqoC3swM=", -77139977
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
      Recovered_9.Reader var5 = new Recovered_9.Reader(var2);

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
         PublicKey var6 = CryptManager.func_75896_a(var3);
         SecretKey var7 = CryptManager.func_75890_a();
         String var8 = new BigInteger(CryptManager.func_75895_a("", var6, var7)).toString(16);
         Minecraft.func_71410_x().func_152347_ac().joinServer(this.session.func_148256_e(), this.session.func_148254_d(), var8);
         h.send(
            var1,
            new Recovered_9.Writer()
               .message(
                  2, new Recovered_9.Writer().bytes(1, CryptManager.func_75894_a(var6, var7.getEncoded())).bytes(2, CryptManager.func_75894_a(var6, var4))
               )
               .toByteArray()
         );
      } else {
         h.send(
            var1,
            new Recovered_9.Writer()
               .message(3, new Recovered_9.Writer().string(1, S.d("GdymX5pYc74FYfyKrVS4UDcpF4od3E+resrqQU1DFyzO1q5b39nambqcPcZzT87TTHcLTPRZgx0=", 1373845952)))
               .toByteArray()
         );
      }
   }

   private static String readJwt(byte[] var0) throws Exception {
      Recovered_9.Reader var1 = new Recovered_9.Reader(var0);

      while (var1.next()) {
         if (var1.field() == 1) {
            return var1.string();
         }

         var1.skip();
      }

      throw new IllegalStateException(S.d("YCSQDo/Y9GabQnr5FoMn24OazdBA7w+6Wz7HRH8eTYCfhRo+UeAEITpfOUAezUc6N/vj3NXZIj9Ik8/LVejTnotNe5E=", 242303201));
   }

   interface Answers {
      void connected();

      void ownLogo(int var1);

      void lunarPlayer(UUID var1, int var2);
   }
}
