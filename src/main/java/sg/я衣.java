package sg;

import catlavan.event.EventBus;
import catlavan.network.PacketEntry;
import catlavan.util.SoundUtil;
import com.google.common.collect.Queues;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandler;
import io.netty.channel.DefaultEventLoopGroup;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.epoll.Epoll;
import io.netty.channel.epoll.EpollEventLoopGroup;
import io.netty.channel.epoll.EpollSocketChannel;
import io.netty.channel.local.LocalChannel;
import io.netty.channel.local.LocalServerChannel;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.timeout.TimeoutException;
import io.netty.util.AttributeKey;
import io.netty.util.concurrent.GenericFutureListener;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.util.Queue;
import javax.crypto.Cipher;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;
import sg.я衣.西;

public class я衣 extends SimpleChannelInboundHandler implements ChannelHandler, ChannelInboundHandler {
   Channel channel;
   SocketAddress socketAddress;
   static Logger LOGGER;
   Queue outboundPacketsQueue = Queues.newConcurrentLinkedQueue();
   int field_211395_r;
   float field_211397_t;
   int field_211394_q;
   float field_211396_s;
   Marker NETWORK_MARKER;
   Marker NETWORK_PACKETS_MARKER;
   static AttributeKey PROTOCOL_ATTRIBUTE_KEY;
   0з CLIENT_NIO_EVENTLOOP;
   0з CLIENT_EPOLL_EVENTLOOP;
   static 0з CLIENT_LOCAL_EVENTLOOP;
   boolean disconnected;
   щЖ terminationReason;
   2о packetListener;
   int ticks;
   boolean isEncrypted;
   щ_ direction;
   boolean field_211399_v;

   protected void func_241877_b() {
      this.field_211397_t = УХ.lerp(0.75F, (float)this.field_211395_r, this.field_211397_t);
      this.field_211396_s = УХ.lerp(0.75F, (float)this.field_211394_q, this.field_211396_s);
      this.field_211395_r = 0;
      this.field_211394_q = 0;
   }

   public SocketAddress getRemoteAddress() {
      return this.socketAddress;
   }

   public static void _5/* $VF was: 05*/() {
      LOGGER = LogManager.getLogger();
      NETWORK_MARKER = MarkerManager.getMarker("NETWORK");
      NETWORK_PACKETS_MARKER = MarkerManager.getMarker("NETWORK_PACKETS", NETWORK_MARKER);
      PROTOCOL_ATTRIBUTE_KEY = AttributeKey.valueOf("protocol");
      CLIENT_NIO_EVENTLOOP = new 0з(() -> new NioEventLoopGroup(0, new ThreadFactoryBuilder().setNameFormat("Netty Client IO #%d").setDaemon(true).build()));
      CLIENT_EPOLL_EVENTLOOP = new 0з(
         () -> new EpollEventLoopGroup(0, new ThreadFactoryBuilder().setNameFormat("Netty Epoll Client IO #%d").setDaemon(true).build())
      );
      CLIENT_LOCAL_EVENTLOOP = new 0з(
         () -> new DefaultEventLoopGroup(0, new ThreadFactoryBuilder().setNameFormat("Netty Local Client IO #%d").setDaemon(true).build())
      );
   }

   public static я衣 provideLocalClient(SocketAddress var0) {
      я衣 var1 = new я衣(щ_.CLIENTBOUND);
      ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)CLIENT_LOCAL_EVENTLOOP.getValue())).handler(new я衣$ж(var1)))
            .channel(LocalChannel.class))
         .connect(var0)
         .syncUninterruptibly();
      return var1;
   }

   public void handleDisconnection() {
      if (this.channel != null && !this.channel.isOpen()) {
         if (this.disconnected) {
            LOGGER.warn("handleDisconnection() called twice");
         } else {
            this.disconnected = true;
            if (this.getExitMessage() != null) {
               this.getNetHandler().onDisconnect(this.getExitMessage());
            } else if (this.getNetHandler() != null) {
               this.getNetHandler().onDisconnect(new йа("multiplayer.disconnect.generic"));
            }
         }
      }
   }

   private static void processPacket(Вя var0, 2о var1) {
      var0.processPacket(var1);
   }

   public void sendPacket(Вя var1) {
      this.sendPacket(var1, (GenericFutureListener)null);
   }

   private void dispatchPacket(Вя var1, GenericFutureListener var2) {
      Дш var3 = Дш.getFromPacket(var1);
      Дш var4 = (Дш)this.channel.attr(PROTOCOL_ATTRIBUTE_KEY).get();
      this.field_211395_r++;
      if (var4 != var3) {
         LOGGER.debug("Disabled auto read");
         this.channel.config().setAutoRead(false);
      }

      if (this.channel.eventLoop().inEventLoop()) {
         if (var3 != var4) {
            this.setConnectionState(var3);
         }

         ChannelFuture var5 = this.channel.writeAndFlush(var1);
         if (var2 != null) {
            var5.addListener(var2);
         }

         var5.addListener(ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
      } else {
         this.channel.eventLoop().execute(() -> {
            if (var3 != var4) {
               this.setConnectionState(var3);
            }

            ChannelFuture var5x = this.channel.writeAndFlush(var1);
            if (var2 != null) {
               var5x.addListener(var2);
            }

            var5x.addListener(ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
         });
      }
   }

   public void closeChannel(щЖ var1) {
      if (this.channel.isOpen()) {
         this.channel.close().awaitUninterruptibly();
         this.terminationReason = var1;
      }
   }

   public 2о getNetHandler() {
      return this.packetListener;
   }

   public boolean isLocalChannel() {
      return this.channel instanceof LocalChannel || this.channel instanceof LocalServerChannel;
   }

   public void sendPacket(Вя var1, GenericFutureListener var2) {
      PacketEntry var3 = new PacketEntry(var1, Мш.SEND);
      EventBus.post(var3);
      if (!var3.isCancelled()) {
         if (this.isChannelOpen()) {
            this.flushOutboundQueue();
            this.dispatchPacket(var1, var2);
         } else {
            this.outboundPacketsQueue.add(new sg.я衣.Л(var1, var2));
         }
      }
   }

   public void sendPacketWithoutEvent(Вя var1, GenericFutureListener var2) {
      if (this.isChannelOpen()) {
         this.flushOutboundQueue();
         this.dispatchPacket(var1, var2);
      } else {
         this.outboundPacketsQueue.add(new sg.я衣.Л(var1, var2));
      }
   }

   public void tick() {
      this.flushOutboundQueue();
      if (this.packetListener instanceof СО) {
         ((СО)this.packetListener).tick();
      }

      if (this.packetListener instanceof 0ю) {
         ((0ю)this.packetListener).tick();
      }

      if (this.channel != null) {
         this.channel.flush();
      }

      if (this.ticks++ % 20 == 0) {
         this.func_241877_b();
      }
   }

   public void setCompressionThreshold(int var1) {
      if (var1 >= 0) {
         if (this.channel.pipeline().get("decompress") instanceof Ц_) {
            ((Ц_)this.channel.pipeline().get("decompress")).setCompressionThreshold(var1);
         } else {
            this.channel.pipeline().addBefore("decoder", "decompress", new Ц_(var1));
         }

         if (this.channel.pipeline().get("compress") instanceof пЗ) {
            ((пЗ)this.channel.pipeline().get("compress")).setCompressionThreshold(var1);
         } else {
            this.channel.pipeline().addBefore("encoder", "compress", new пЗ(var1));
         }
      } else {
         if (this.channel.pipeline().get("decompress") instanceof Ц_) {
            this.channel.pipeline().remove("decompress");
         }

         if (this.channel.pipeline().get("compress") instanceof пЗ) {
            this.channel.pipeline().remove("compress");
         }
      }
   }

   protected void channelRead0(ChannelHandlerContext var1, Вя var2) {
      if (var2 instanceof Рж) {
         Рж var3 = (Рж)var2;
         SoundUtil.onScoreboardUpdate(var3);
      }

      if (this.channel.isOpen()) {
         PacketEntry var5 = new PacketEntry(var2, Мш.RECEIVE);
         EventBus.post(var5);
         if (var5.isCancelled()) {
            return;
         }

         processPacket(var2, this.packetListener);
         this.field_211394_q++;
      }
   }

   public void func_244777_a(Cipher var1, Cipher var2) {
      this.isEncrypted = true;
      this.channel.pipeline().addBefore("splitter", "decrypt", new уШ(var1));
      this.channel.pipeline().addBefore("prepender", "encrypt", new ГС(var2));
   }

   public я衣(щ_ var1) {
      this.direction = var1;
   }

   public float getPacketsReceived() {
      return this.field_211396_s;
   }

   public щЖ getExitMessage() {
      return this.terminationReason;
   }

   public void setNetHandler(2о var1) {
      Validate.notNull(var1, "packetListener", new Object[0]);
      this.packetListener = var1;
   }

   public void channelInactive(ChannelHandlerContext var1) {
      this.closeChannel(new йа("disconnect.endOfStream"));
   }

   public static я衣 createNetworkManagerAndConnect(InetAddress var0, int var1, boolean var2) {
      я衣 var3 = new я衣(щ_.CLIENTBOUND);
      Class<EpollSocketChannel> var4;
      0з var5;
      if (Epoll.isAvailable() && var2) {
         var4 = EpollSocketChannel.class;
         var5 = CLIENT_EPOLL_EVENTLOOP;
      } else {
         var4 = NioSocketChannel.class;
         var5 = CLIENT_NIO_EVENTLOOP;
      }

      ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)var5.getValue())).handler(new 西(var3))).channel(var4))
         .connect(var0, var1)
         .syncUninterruptibly();
      return var3;
   }

   public boolean hasNoChannel() {
      return this.channel == null;
   }

   public boolean isEncrypted() {
      return this.isEncrypted;
   }

   public boolean isChannelOpen() {
      return this.channel != null && this.channel.isOpen();
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
      if (var2 instanceof Яь) {
         LOGGER.debug("Skipping packet due to errors", var2.getCause());
      } else {
         boolean var3 = !this.field_211399_v;
         this.field_211399_v = true;
         if (this.channel.isOpen()) {
            if (var2 instanceof TimeoutException) {
               LOGGER.debug("Timeout", var2);
               this.closeChannel(new йа("disconnect.timeout"));
            } else {
               йа var4 = new йа("disconnect.genericReason", "Internal Exception: " + var2);
               if (var3) {
                  LOGGER.debug("Failed to sent packet", var2);
                  this.sendPacket(new 59(var4), var2x -> this.closeChannel(var4));
                  this.disableAutoRead();
               } else {
                  LOGGER.debug("Double fault", var2);
                  this.closeChannel(var4);
               }
            }
         }
      }
   }

   public float getPacketsSent() {
      return this.field_211397_t;
   }

   public void setConnectionState(Дш var1) {
      this.channel.attr(PROTOCOL_ATTRIBUTE_KEY).set(var1);
      this.channel.config().setAutoRead(true);
      LOGGER.debug("Enabled auto read");
   }

   public void channelActive(ChannelHandlerContext var1) {
      super.channelActive(var1);
      this.channel = var1.channel();
      this.socketAddress = this.channel.remoteAddress();
      this.setConnectionState(Дш.HANDSHAKING);
   }

   public void disableAutoRead() {
      this.channel.config().setAutoRead(false);
   }

   public void sendPacketWithoutEvent(Вя var1) {
      this.sendPacketWithoutEvent(var1, (GenericFutureListener)null);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void flushOutboundQueue() {
      if (this.channel != null && this.channel.isOpen()) {
         Queue var1 = this.outboundPacketsQueue;
         synchronized (this.outboundPacketsQueue){} // $VF: monitorenter 

         sg.я衣.Л var2;
         while ((var2 = (sg.я衣.Л)this.outboundPacketsQueue.poll()) != null) {
            this.dispatchPacket(var2.packet, var2.field_201049_b);
         }

         // $VF: monitorexit
      }
   }
}
