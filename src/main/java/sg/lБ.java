package sg;

import java.io.IOException;

public class lБ implements Вя {
   int transaction;
   6д payload;

   public void processPacket(я必 var1) {
      var1.processCustomPayloadLogin(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.transaction);
      if (this.payload != null) {
         var1.writeBoolean(true);
         var1.writeBytes(this.payload.copy());
      } else {
         var1.writeBoolean(false);
      }
   }

   @Override
   public void readPacketData(6д var1) {
      this.transaction = var1.readVarInt();
      if (var1.readBoolean()) {
         int var2 = var1.readableBytes();
         if (var2 < 0 || var2 > 1048576) {
            throw new IOException("Payload may not be larger than 1048576 bytes");
         }

         this.payload = new 6д(var1.readBytes(var2));
      } else {
         this.payload = null;
      }
   }

   public lБ() {
   }

   public lБ(int var1, 6д var2) {
      this.transaction = var1;
      this.payload = var2;
   }
}
