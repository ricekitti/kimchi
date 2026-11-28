package com.snowy.z;

import com.snowy.auth.S;
import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.http.DefaultHttpHeaders;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpClientCodec;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.websocketx.BinaryWebSocketFrame;
import io.netty.handler.codec.http.websocketx.CloseWebSocketFrame;
import io.netty.handler.codec.http.websocketx.PingWebSocketFrame;
import io.netty.handler.codec.http.websocketx.PongWebSocketFrame;
import io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker;
import io.netty.handler.codec.http.websocketx.WebSocketClientHandshakerFactory;
import io.netty.handler.codec.http.websocketx.WebSocketFrameAggregator;
import io.netty.handler.codec.http.websocketx.WebSocketVersion;
import io.netty.handler.ssl.SslHandler;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.net.URI;
import java.util.Map;
import java.util.Map.Entry;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;

final class Recovered_2q {
   private static final int MAX_MESSAGE = 16777216;

   private Recovered_2q() {
   }

   static void send(Channel var0, byte[] var1) {
      var0.writeAndFlush(new BinaryWebSocketFrame(Unpooled.wrappedBuffer(var1)));
   }

   static Channel open(EventLoopGroup var0, final String var1, String var2, Map<String, String> var3, final Recovered_2q.Listener var4) throws Exception {
      DefaultHttpHeaders var5 = new DefaultHttpHeaders();

      for (Entry var7 : var3.entrySet()) {
         var5.add((String)var7.getKey(), var7.getValue());
      }

      final WebSocketClientHandshaker var8 = WebSocketClientHandshakerFactory.newHandshaker(
         new URI(S.d("qedAGHW4QT3YCTlp", -766073299) + var1 + var2), WebSocketVersion.V13, null, false, var5, 16777216
      );
      return ((Bootstrap)((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group(var0)).channel(NioSocketChannel.class))
               .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 10000))
            .handler(
               new ChannelInitializer<SocketChannel>() {
                  protected void initChannel(final SocketChannel var1x) throws Exception {
                     SSLEngine var2x = SSLContext.getDefault().createSSLEngine(var1, 443);
                     var2x.setUseClientMode(true);
                     SSLParameters var3x = var2x.getSSLParameters();
                     var3x.setEndpointIdentificationAlgorithm(S.d("jTbAuCnnztrenA==", 1248278811));
                     var2x.setSSLParameters(var3x);
                     SslHandler var4x = new SslHandler(var2x);
                     var4x.handshakeFuture().addListener(new GenericFutureListener<Future<Channel>>() {
                        public void operationComplete(Future<Channel> var1xx) {
                           if (var1xx.isSuccess()) {
                              var8.handshake(var1x);
                           } else {
                              var1x.close();
                           }
                        }
                     });
                     var1x.pipeline()
                        .addLast(
                           new ChannelHandler[]{
                              var4x,
                              new HttpClientCodec(),
                              new HttpObjectAggregator(65536),
                              new WebSocketFrameAggregator(16777216),
                              new Recovered_2q.Handler(var8, var4)
                           }
                        );
                  }
               }
            ))
         .connect(var1, 443)
         .sync()
         .channel();
   }

   private static final class Handler extends SimpleChannelInboundHandler<Object> {
      private final WebSocketClientHandshaker handshaker;
      private final Recovered_2q.Listener listener;

      Handler(WebSocketClientHandshaker var1, Recovered_2q.Listener var2) {
         this.handshaker = var1;
         this.listener = var2;
      }

      protected void channelRead0(ChannelHandlerContext var1, Object var2) throws Exception {
         if (!this.handshaker.isHandshakeComplete()) {
            this.handshaker.finishHandshake(var1.channel(), (FullHttpResponse)var2);
            this.listener.opened(var1.channel());
         } else if (var2 instanceof BinaryWebSocketFrame) {
            BinaryWebSocketFrame var3 = (BinaryWebSocketFrame)var2;
            byte[] var4 = new byte[var3.content().readableBytes()];
            var3.content().readBytes(var4);
            this.listener.received(var1.channel(), var4);
         } else if (var2 instanceof PingWebSocketFrame) {
            var1.writeAndFlush(new PongWebSocketFrame(((PingWebSocketFrame)var2).content().retain()));
         } else if (var2 instanceof CloseWebSocketFrame) {
            var1.close();
         }
      }

      public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
         Recovered_2p.LOG.warn(S.d("G/3flfLxDlvHG/JpLPENb3YcJib1adI7ncwzb9RGtMHJWg5o05UXGFHDdVmXqva41Pw=", -647313090), new Object[]{var2.toString()});
         var1.close();
      }
   }

   interface Listener {
      void opened(Channel var1) throws Exception;

      void received(Channel var1, byte[] var2) throws Exception;
   }
}
