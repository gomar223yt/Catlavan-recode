package sg;

import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInboundHandler;
import io.netty.channel.ChannelInitializer;

class я衣$ж extends ChannelInitializer implements ChannelHandler, ChannelInboundHandler {
   я衣 val$networkmanager;

   protected void initChannel(Channel var1) {
      var1.pipeline().addLast("packet_handler", this.val$networkmanager);
   }

   я衣$ж(я衣 var1) {
      this.val$networkmanager = var1;
      super();
   }
}
