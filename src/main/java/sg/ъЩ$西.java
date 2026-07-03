package sg;

import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInboundHandler;
import io.netty.channel.ChannelInitializer;

class ъЩ$西 extends ChannelInitializer implements ChannelHandler, ChannelInboundHandler {
   ъЩ this$0;

   ъЩ$西(ъЩ var1) {
      this.this$0 = var1;
      super();
   }

   protected void initChannel(Channel var1) {
      я衣 var2 = new я衣(щ_.SERVERBOUND);
      var2.setNetHandler(new Вц(this.this$0.server, var2));
      this.this$0.networkManagers.add(var2);
      var1.pipeline().addLast("packet_handler", var2);
   }
}
