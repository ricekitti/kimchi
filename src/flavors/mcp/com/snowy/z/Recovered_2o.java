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

final class Recovered_2o {
   private static final String AUTH_HOST = S.d("8HpuoxX0SmoG0SMOPTn4jQJvjhS0aiecIGw+CoJo7k6u/UJCClPQry35ncRYN2ZSeKOMq07p7YUTveu/+cZTcCCz", -1004107418);
   private static final String SOCKET_HOST = S.d("nkFs0AIwHSJ0OhxH0srpr4vDIKHzcHtjsCgn3TxU1UQ0pGm39IN5hR/SyC2zRF++CBsKfrvKJlqQMQ==", -1920725922);
   private static final String INITIATOR = S.d("O6fpcaYfh/XQ77F8jd01YU/+D9v5xnd0SSMwEA==", -285169590);
   private static final String COSMETICS = S.d(
      "JmQjhETx1NultbIdOjSuG2uy/tM54pt/eAyxWdo88CwKabhdgXcXw6oZg17bBNQU8xDlzwArqc+uYJzT08InXM8TeLzcgj9weJHHktKvfEB184mbjJYZO4RbaFCQrbcMNfs=", -1094126042
   );
   private static final String HEARTBEAT = S.d(
      "lBnfvcVil7qO+Z+QJakwAqXND47to9qXZ6KCZr8GyRi3FRe0iMp8lid9uApnZJ4lhJXE01Gv18fb/bYUxY4VM/dgmYlpxVtnKAllylSVI8WYO87vgVMxbVH+ulJuIi2OSgVwgz4L", -2050902229
   );
   private final Session session;
   private final Recovered_2o.Answers answers;
   private final AtomicInteger nextRequest = new AtomicInteger(1);
   private final Map<String, String> pending = new ConcurrentHashMap<>();
   private volatile Channel channel;
   private volatile boolean ready;
   private volatile boolean closed;

   Recovered_2o(Session var1, Recovered_2o.Answers var2) {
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
            var3.put(S.d("Xr/1DN5XOZDqGXcDQn5Abrs8HmY=", -678838516), S.d("1rVG4jRpiFl43SfhHw4i5pVvou0yVT3en1Q=", 1671272809) + Recovered_2l.semver());
            final byte[] var4 = this.presenceHandshake(var1);
            this.channel = Recovered_2q.open(
               var2,
               S.d("9QNZO+b7bYouiqsjtg70RmJHzXEJ5ybW60Qw9xYDPqn8BpGyf0K3wfoVvg66cq/lSNqSMxQ0vWLa/g==", -1842296210),
               S.d("FZkLNtjgWlFrsA==", -1153730308),
               var3,
               new Recovered_2q.Listener() {
                  @Override
                  public void opened(Channel var1) {
                     Recovered_2q.send(var1, var4);
                     Recovered_2o.this.ready = true;
                     Recovered_2o.this.call(
                        S.d("/bMh5gg20CyZVQ==", 686598224),
                        S.d(
                           "5+YHoN2pVWAV43cJnmGSgg42CL8Euq1jCRYMvzMm1sXle0FEOmR+2XIYIBpcndGVikcj8Ctq/bGOgzC8f1pE6Dnn2NBEz1ESL5KzW6Mz3Zs/rlJ3MDXC4tFNw053uSCBpTE=",
                           -240489817
                        ),
                        new byte[0]
                     );
                     Recovered_2o.this.answers.connected();
                  }

                  @Override
                  public void received(Channel var1, byte[] var2x) throws Exception {
                     Recovered_2o.this.receive(var2x);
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
                        if (Recovered_2o.this.isReady()) {
                           Recovered_2o.this.call(
                              S.d("AuEuYFyLFwYAQzhb1A6FqrV37bjjizibs2Y=", -1683778755),
                              S.d(
                                 "3aC5IOBs4sY8MV6hpUUgoXp4J3vAUWhKs8awOqov5AWHE5+s9wa5VxkVhINOT3Kts1yXP35y+qsr3XO9nuI/cmO5GG40E/qK+SRw4USWu/0Kgz37cinBBaKetYrbGbVlPafHG61O",
                                 1506662080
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
      Recovered_2n.Writer var2 = new Recovered_2n.Writer();

      for (UUID var4 : var1) {
         var2.message(1, Recovered_2n.uuid(var4));
      }

      this.call(
         S.d("kWDCa+ODpQLqs/NygX9t/9bwyY4PLzkd", 1963225384),
         S.d("eV3/W0ShTdwItKEQtnGYVTOU9tOn5UeNa3/ppPnnhdaZ1JnPxTBsf7X1XBrE2XRr/Mh+Q+FF66qWx8vjDZIwFpMQLvNCIYZYyXmXzmXecKieMFRtBILZM0ZgGWFsig1dk7Q=", 652985423),
         var2.toByteArray()
      );
   }

   private void call(String var1, String var2, byte[] var3) {
      Channel var4 = this.channel;
      if (var4 != null) {
         String var5 = Integer.toString(this.nextRequest.getAndIncrement());
         this.pending.put(var5, var1);
         Recovered_2q.send(
            var4, new Recovered_2n.Writer().bytes(1, var5.getBytes(StandardCharsets.UTF_8)).string(2, var2).string(3, var1).bytes(4, var3).toByteArray()
         );
      }
   }

   private void receive(byte[] var1) throws Exception {
      Recovered_2n.Reader var2 = new Recovered_2n.Reader(var1);

      while (var2.next()) {
         if (var2.field() != 1) {
            var2.skip();
         } else {
            Recovered_2n.Reader var3 = new Recovered_2n.Reader(var2.bytes());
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
            if (S.d("sEJTCv4y135biA==", 671960031).equals(var6)) {
               this.readOwnLogo(var5);
            } else if (S.d("Q0WAuhLLj3WGgh84JIV5Zdqgr/r5J9ZA", 837922837).equals(var6)) {
               this.readLogos(var5);
            }
         }
      }
   }

   private void readOwnLogo(byte[] var1) throws Exception {
      Recovered_2n.Reader var2 = new Recovered_2n.Reader(var1);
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
      Recovered_2n.Reader var2 = new Recovered_2n.Reader(var1);

      while (var2.next()) {
         if (var2.field() != 1) {
            var2.skip();
         } else {
            Recovered_2n.Reader var3 = new Recovered_2n.Reader(var2.bytes());
            UUID var4 = null;
            int var5 = 16777215;

            while (var3.next()) {
               if (var3.field() == 1) {
                  var4 = Recovered_2n.readUuid(var3.bytes());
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
      Recovered_2n.Reader var1 = new Recovered_2n.Reader(var0);

      while (var1.next()) {
         if (var1.field() == 1) {
            return (int)var1.varint() & 16777215;
         }

         var1.skip();
      }

      return 16777215;
   }

   private byte[] presenceHandshake(String var1) {
      Recovered_2n.Writer var2 = new Recovered_2n.Writer().message(1, this.player()).int32(2, 2).string(3, var1);
      Recovered_2n.Writer var3 = new Recovered_2n.Writer()
         .message(1, new Recovered_2n.Writer().string(1, S.d("zX8L9Wa0XsQ=", 1293555989)))
         .message(2, clientVersion());
      String var4 = System.getenv(S.d("eTBYZA1QVd7oScQnXa0WcxFOEO7XRI1ZttcYEy3p+A4cAW0RrERvDLFsrBc=", 1104468409));
      return new Recovered_2n.Writer()
         .message(1, var2)
         .message(2, new Recovered_2n.Writer().string(1, Recovered_2l.launcherVersion()))
         .string(5, System.getProperty(S.d("p0Ufkfrp8JKvPmdgxoU=", 130630748)))
         .string(6, var4 != null ? var4 : System.getProperty(S.d("zSxklyD9TUEKGJKqUJo=", -874749840)))
         .message(7, new Recovered_2n.Writer().string(2, Minecraft.getMinecraft().gameSettings.language))
         .message(8, var3)
         .string(11, System.getProperty(S.d("Did6Nsif9gt+mXu9f5SSgKaLBFY=", 436555557)))
         .toByteArray();
   }

   private static Recovered_2n.Writer clientVersion() {
      return new Recovered_2n.Writer().string(1, Recovered_2l.branch()).string(2, Recovered_2l.commit()).string(3, Recovered_2l.semver());
   }

   private Recovered_2n.Writer player() {
      return new Recovered_2n.Writer().message(1, Recovered_2n.uuid(this.session.getProfile().getId())).string(2, this.session.getUsername());
   }

   private String login() throws Exception {
      final CompletableFuture var1 = new CompletableFuture();
      NioEventLoopGroup var2 = new NioEventLoopGroup(1);

      try {
         LinkedHashMap var3 = new LinkedHashMap();
         var3.put(S.d("nC4YomCeaBWx3FVl", 417537070), S.d("9Wv0aU8bfl8Xvrjw8CNv5DdGFqRCRlufM/V0/l7V7O6XDG0cUiP0aiR/RTM=", 1599071475));
         var3.put(S.d("fvbluaHk8d8umiasf9cxClvmSEc=", -1404859245), S.d("1k0mAST1nD3VOqz3Fr0HKBSz8411RuM5jPI=", -2023543299) + Recovered_2l.semver());
         var3.put(S.d("3BchhtcaNP4N0ulHuZuAgAycF0Pkcw==", 823020107), S.d("AjinDgh2W/X1Pxf+XRxdS60UHLk4cYEQUo0yZA==", 914554499));
         Channel var4 = Recovered_2q.open(
            var2,
            S.d("2qA9Por4FX8Ua8TelORM4AHNud+gbgthFZc/CZtbq5fFtcRD5WdwBvGdd/h9b/orO0eNAtUsTcf54gOl2/dWMRIm", 541593462),
            S.d("Qobso3ZGUfGyTw==", -1049715100),
            var3,
            new Recovered_2q.Listener() {
               @Override
               public void opened(Channel var1x) {
                  Recovered_2q.send(
                     var1x,
                     new Recovered_2n.Writer()
                        .message(
                           1,
                           new Recovered_2n.Writer()
                              .message(1, Recovered_2o.this.player())
                              .string(2, S.d("0zSH2y2281i25yOcO95WioZG1k+SFvA9K+CLiQ==", 156561329))
                        )
                        .toByteArray()
                  );
               }

               @Override
               public void received(Channel var1x, byte[] var2x) throws Exception {
                  Recovered_2n.Reader var3x = new Recovered_2n.Reader(var2x);

                  while (var3x.next()) {
                     if (var3x.field() == 1) {
                        Recovered_2o.this.answerChallenge(var1x, var3x.bytes());
                     } else if (var3x.field() == 2) {
                        var1.complete(Recovered_2o.readJwt(var3x.bytes()));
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
                              "CJ51ogDBIND2q8iI7ialxa9VILAZpbRyy8p8uWGE77lLGQY/TsCm8PbP7/ALW9mYW30btj1UKoy1MN7v5SypQT2BHNp9VKe3/96GOiF7BUiXv2gvFho=", -72009404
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
      Recovered_2n.Reader var5 = new Recovered_2n.Reader(var2);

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
         PublicKey var6 = CryptManager.decodePublicKey(var3);
         SecretKey var7 = CryptManager.createNewSharedKey();
         String var8 = new BigInteger(CryptManager.getServerIdHash("", var6, var7)).toString(16);
         Minecraft.getMinecraft().getSessionService().joinServer(this.session.getProfile(), this.session.getToken(), var8);
         Recovered_2q.send(
            var1,
            new Recovered_2n.Writer()
               .message(2, new Recovered_2n.Writer().bytes(1, CryptManager.encryptData(var6, var7.getEncoded())).bytes(2, CryptManager.encryptData(var6, var4)))
               .toByteArray()
         );
      } else {
         Recovered_2q.send(
            var1,
            new Recovered_2n.Writer()
               .message(3, new Recovered_2n.Writer().string(1, S.d("rxzz/it9/D4ROCjTXEpmD6VIJVmNjlWUgMcc928yTzYJ4SmLxYNiv/dn01GOPyqRJEKdoRy1KQw=", 831217676)))
               .toByteArray()
         );
      }
   }

   private static String readJwt(byte[] var0) throws Exception {
      Recovered_2n.Reader var1 = new Recovered_2n.Reader(var0);

      while (var1.next()) {
         if (var1.field() == 1) {
            return var1.string();
         }

         var1.skip();
      }

      throw new IllegalStateException(S.d("ikDk1WBKrKTNs3lLKPNrxRkVwUQTshI/X8cD5j824ManM0ImdF4JnDBZlK8+BIRPQre9FO/nPMinNmZB94pBVygMox4=", -16555084));
   }

   interface Answers {
      void connected();

      void ownLogo(int var1);

      void lunarPlayer(UUID var1, int var2);
   }
}
