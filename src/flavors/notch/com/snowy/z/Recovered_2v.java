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

final class Recovered_2v {
   private static final String AUTH_HOST = S.d("LvQW5ftPme2jKpe50Eeo1YrxFzrUXkPin9oUg5qgp4BERfyNKUe+f/oiM1U3eyyrLHifMgn9gISEquZ/YMj4fLWI", -897483123);
   private static final String SOCKET_HOST = S.d("PdUOJxy6tr7AnFTW+PwaFJI2I73tFSyhd2Ve0lyqE0v6DYp4DlqFHTa+666sB/9U23DtiHE8zc0KmA==", -2073344174);
   private static final String INITIATOR = S.d("PgBveIUuy0NfPZgp0DvnoZfG6u4P3s5Tz3eM1A==", 2050858217);
   private static final String COSMETICS = S.d(
      "m4rOzDX/MJPPKKk2oDQvAVa0ClqBGhWk/uQiUmKOHfIgmWHJ+YettqAcGnO4gTJ4tJTrnkhOLn4V+0pETwuulwyR3p393sXdTc1cCMRbOg8g7kx+ts6yZsVU3T6YJEt9mfk=", -917982823
   );
   private static final String HEARTBEAT = S.d(
      "temiLg06bolxZoCSDCAaNzJqw4yeRf5sfXdm13PWdZN0XXJKnLCjYzHX7emh7EBaVswQscsmRjgpPse6ZndQNaUsm2yccOKmFWNZSAww9nPB6Y68rn1Qw4Tom/xCR4Wywk2oxVRR", 862733400
   );
   private final avm session;
   private final Recovered_2v.Answers answers;
   private final AtomicInteger nextRequest = new AtomicInteger(1);
   private final Map<String, String> pending = new ConcurrentHashMap<>();
   private volatile Channel channel;
   private volatile boolean ready;
   private volatile boolean closed;

   Recovered_2v(avm var1, Recovered_2v.Answers var2) {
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
            var3.put(S.d("0R3fPyDyDmKvoHJI0Jathh+Ia98=", 2108917179), S.d("7d/ZWcUQO8qqqIZltZMJ9FQGtZd68vs56Ls=", -850764086) + e.semver());
            final byte[] var4 = this.presenceHandshake(var1);
            this.channel = h.open(
               var2,
               S.d("4q1IRRFwNvxO8mD+X/AmVgQWnBmrCZFg3UDZ5QTt1ABepdeuVcCcseQXGqag3g0SMyceAznMZI/SIQ==", 916465321),
               S.d("TRVp9JELpZi9pA==", -897128003),
               var3,
               new h.Listener() {
                  @Override
                  public void opened(Channel var1) {
                     h.send(var1, var4);
                     Recovered_2v.this.ready = true;
                     Recovered_2v.this.call(
                        S.d("8JFuDQyKNOyWdw==", 1240221171),
                        S.d(
                           "MJAun5y1s4uHsBkzgDnSFDeSH7U/IlWV/DRTsNiXn3EBP5t00S8v9sVfV7XBylQp3ShS5lrZTbPTPyxjXxHukCX6Twd9KBkgjQt4/KejAJh3Vlm1r1fdg9eogv+bJMhJ+Lo=",
                           -910323141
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
                              S.d("mf0REqV0SejXZo9iEQcF4mWvoZY9ixFTJRU=", 1011168588),
                              S.d(
                                 "8KJgRBTzP7ptnfCkDHn9V17TYa3fmcxGuk7p6RTGJSw6a++ZTzwmXtXCWMU48SsWkVT0v3d/horxPkJ66qtrhr+3f4sDqC7m5SJrDbY5uRXoXH0ntziW4PtS/agYjh4uTkjmasm8",
                                 1366273176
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
         S.d("pw9P97WSP6HR1BSv+ov+NiZIXk6WabuH", -1939957852),
         S.d("m+2jGgWk9f30Vc2ul5B2BnF1O8b6n0o3epQUKnl6Dp78crzuuB+T4dFP3GyLYSn2FgFHANdld4/gQeEuC3ge9LF6hW1TId+6bGze8s7ieDLJitd3QtX5PfV8Aq4TPd1tdNA=", -586856843),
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
            if (S.d("OfEh4w0uqY06bA==", 1870859422).equals(var6)) {
               this.readOwnLogo(var5);
            } else if (S.d("6XEshQErjVz0d8As5gQHAoa4iZmC7Akm", -2001053262).equals(var6)) {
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
         .message(1, new Recovered_9.Writer().string(1, S.d("R/+aqlXbCLI=", 2103988482)))
         .message(2, clientVersion());
      String var4 = System.getenv(S.d("0A46PmPZl/K07SRNujdpIPTthIC0eedASljSq2YQYnDYO0jiPS1ucS4Biow=", 342010317));
      return new Recovered_9.Writer()
         .message(1, var2)
         .message(2, new Recovered_9.Writer().string(1, e.launcherVersion()))
         .string(5, System.getProperty(S.d("sW7FDD7f0UHGo9rF400=", -30320240)))
         .string(6, var4 != null ? var4 : System.getProperty(S.d("QXOXB1QHslfzm9dqjXY=", 467107428)))
         .message(7, new Recovered_9.Writer().string(2, ave.A().t.aN))
         .message(8, var3)
         .string(11, System.getProperty(S.d("7dGLnYMcRPDuL7ZT2oJUGSdNxEY=", -453181699)))
         .toByteArray();
   }

   private static Recovered_9.Writer clientVersion() {
      return new Recovered_9.Writer().string(1, e.branch()).string(2, e.commit()).string(3, e.semver());
   }

   private Recovered_9.Writer player() {
      return new Recovered_9.Writer().message(1, Recovered_9.uuid(this.session.e().getId())).string(2, this.session.c());
   }

   private String login() throws Exception {
      final CompletableFuture var1 = new CompletableFuture();
      NioEventLoopGroup var2 = new NioEventLoopGroup(1);

      try {
         LinkedHashMap var3 = new LinkedHashMap();
         var3.put(S.d("jUIkBD2eMLVAw6U5", 450989257), S.d("KZlpvz7gpUvMhQW8GhumKFertCVAM3jTD0GFYKfBoT/hwnACbJ0qyBgojWI=", 94611055));
         var3.put(S.d("yvNqreCc2O8ncJVEwanx35xyLU0=", 417993533), S.d("SmoDv3FOUsjjkjIJg5z5LIQHsF011r6jrGU=", 196232520) + e.semver());
         var3.put(S.d("7enpjTGDlFyUfRpFy3H9VUCkD6oP+A==", 823879752), S.d("VHSENIsX2gIzTHb3o41LSt00gShgk80Wc1yxMw==", -1467961385));
         Channel var4 = h.open(
            var2,
            S.d("8VPbozX4l8KZwHHbsa3Uggy0964+eKSP4oH2uVNrcC/k98wkVJY280F4+xtDXkpzc6WM6bhIemn6NMIKTeSy70iZ", 715192483),
            S.d("ApQ3ECsYUM74Rw==", -87617809),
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
                              .message(1, Recovered_2v.this.player())
                              .string(2, S.d("mQbxQGeRzgJrSm4mFbDWqH1yg3Utg5+jEfKdQQ==", 1439931919))
                        )
                        .toByteArray()
                  );
               }

               @Override
               public void received(Channel var1x, byte[] var2x) throws Exception {
                  Recovered_9.Reader var3x = new Recovered_9.Reader(var2x);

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
                              "HpWrwlK16Qq0kFWIIzEY4C88b3n2vLlmpgwKsbvyJFlnk4Xu4TzLmwyg/uHLrTeUO6hLtNI3kRiAy9QC01M5BdHv9gn080Uk5Ou3FpPxhG82/ougsNE=",
                              1626905505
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
         PublicKey var6 = ng.a(var3);
         SecretKey var7 = ng.a();
         String var8 = new BigInteger(ng.a("", var6, var7)).toString(16);
         ave.A().aa().joinServer(this.session.e(), this.session.d(), var8);
         h.send(
            var1,
            new Recovered_9.Writer().message(2, new Recovered_9.Writer().bytes(1, ng.a(var6, var7.getEncoded())).bytes(2, ng.a(var6, var4))).toByteArray()
         );
      } else {
         h.send(
            var1,
            new Recovered_9.Writer()
               .message(3, new Recovered_9.Writer().string(1, S.d("KXsCSYUv7YfOEvDxOhHm7CBMF5egMz+Hcnu5ffwjEPHpXyxSOiSyIY7/kzMTqR5okGxuZfybQLM=", -956447348)))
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

      throw new IllegalStateException(S.d("lOgj+uI0duJsPW7u4MP8pdCVqu8HLzLqhgt1UDsYodWR4lo/c/Maep2OJn8nwx6seDSFEYPDS9gNDJHfPj7WwXVMIXs=", -1472283022));
   }

   interface Answers {
      void connected();

      void ownLogo(int var1);

      void lunarPlayer(UUID var1, int var2);
   }
}
