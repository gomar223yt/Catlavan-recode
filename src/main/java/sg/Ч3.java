package sg;

import java.io.IOException;

public class Ч3 implements Вя {
   до channel;
   до BRAND;
   6д data;

   public до getChannelName() {
      return this.channel;
   }

   public static void цЯю() {
      BRAND = new до("brand");
   }

   public Ч3() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.channel = var1.readResourceLocation();
      int var2 = var1.readableBytes();
      if (var2 >= 0 && var2 <= 32767) {
         this.data = new 6д(var1.readBytes(var2));
      } else {
         throw new IOException("Payload may not be larger than 32767 bytes");
      }
   }

   public 6д getBufferData() {
      return this.data;
   }

   public Ч3(до var1, 6д var2) {
      this.channel = var1;
      this.data = var2;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeResourceLocation(this.channel);
      var1.writeBytes(this.data);
   }

   public void processPacket(必к var1) {
      var1.processCustomPayload(this);
      if (this.data != null) {
         this.data.release();
      }
   }
}
