package sg;

import com.google.common.collect.Lists;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.epoll.Epoll;
import io.netty.channel.epoll.EpollEventLoopGroup;
import io.netty.channel.epoll.EpollServerSocketChannel;
import io.netty.channel.local.LocalAddress;
import io.netty.channel.local.LocalServerChannel;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ъЩ implements Supplier {
   List networkManagers;
   Logger LOGGER;
   static 0з SERVER_NIO_EVENTLOOP;
   0з SERVER_EPOLL_EVENTLOOP;
   List endpoints = Collections.synchronizedList(Lists.newArrayList());
   ОЮ server;
   boolean isAlive;

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void tick() {
      List var1 = this.networkManagers;
      synchronized (this.networkManagers){} // $VF: monitorenter 
      Iterator var2 = this.networkManagers.iterator();

      while (var2.hasNext()) {
         я衣 var3 = (я衣)var2.next();
         if (!var3.hasNoChannel()) {
            if (var3.isChannelOpen()) {
               var3.tick();
            } else {
               var2.remove();
               var3.handleDisconnection();
            }
         }
      }

      // $VF: monitorexit
   }

   public static void а2() {
      LOGGER = LogManager.getLogger();
      SERVER_NIO_EVENTLOOP = new 0з(() -> new NioEventLoopGroup(0, new ThreadFactoryBuilder().setNameFormat("Netty Server IO #%d").setDaemon(true).build()));
      SERVER_EPOLL_EVENTLOOP = new 0з(
         () -> new EpollEventLoopGroup(0, new ThreadFactoryBuilder().setNameFormat("Netty Epoll Server IO #%d").setDaemon(true).build())
      );
   }

   public ъЩ(ОЮ var1) {
      this.networkManagers = Collections.synchronizedList(Lists.newArrayList());
      this.server = var1;
      this.isAlive = true;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public SocketAddress addLocalEndpoint() {
      List var2 = this.endpoints;
      synchronized (this.endpoints){} // $VF: monitorenter 
      ChannelFuture var1 = ((ServerBootstrap)((ServerBootstrap)new ServerBootstrap().channel(LocalServerChannel.class))
            .childHandler(new ъЩ$西(this))
            .group((EventLoopGroup)SERVER_NIO_EVENTLOOP.getValue())
            .localAddress(LocalAddress.ANY))
         .bind()
         .syncUninterruptibly();
      this.endpoints.add(var1);
      // $VF: monitorexit
      return var1.channel().localAddress();
   }

   public void terminateEndpoints() {
      this.isAlive = false;

      for (ChannelFuture var2 : this.endpoints) {
         var2.channel().close().sync();
      }
   }

   public ОЮ getServer() {
      return this.server;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void addEndpoint(InetAddress var1, int var2) {
      List var3 = this.endpoints;
      synchronized (this.endpoints){} // $VF: monitorenter 
      Class<EpollServerSocketChannel> var4;
      0з var5;
      if (Epoll.isAvailable() && this.server.shouldUseNativeTransport()) {
         var4 = EpollServerSocketChannel.class;
         var5 = SERVER_EPOLL_EVENTLOOP;
         LOGGER.info("Using epoll channel type");
      } else {
         var4 = NioServerSocketChannel.class;
         var5 = SERVER_NIO_EVENTLOOP;
         LOGGER.info("Using default channel type");
      }

      this.endpoints
         .add(
            ((ServerBootstrap)((ServerBootstrap)new ServerBootstrap().channel(var4))
                  .childHandler(new sg.ъЩ.ф(this))
                  .group((EventLoopGroup)var5.getValue())
                  .localAddress(var1, var2))
               .bind()
               .syncUninterruptibly()
         );
      // $VF: monitorexit
   }
}
