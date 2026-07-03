package sg;

import java.io.IOException;

public class 1Й implements Вя {
   int transaction;
   до channel;
   6д payload;

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.transaction);
      var1.writeResourceLocation(this.channel);
      var1.writeBytes(this.payload.copy());
   }

   public void processPacket(е1 var1) {
      var1.handleCustomPayloadLogin(this);
   }

   public int getTransaction() {
      return this.transaction;
   }

   @Override
   public void readPacketData(6д var1) {
      this.transaction = var1.readVarInt();
      this.channel = var1.readResourceLocation();
      int var2 = var1.readableBytes();
      if (var2 >= 0 && var2 <= 1048576) {
         this.payload = new 6д(var1.readBytes(var2));
      } else {
         throw new IOException("Payload may not be larger than 1048576 bytes");
      }
   }
}
