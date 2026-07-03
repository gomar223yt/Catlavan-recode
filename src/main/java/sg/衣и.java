package sg;

public class 衣и implements Вя {
   до name;
   А衣 category;

   public до getName() {
      return this.name;
   }

   public 衣и() {
   }

   public А衣 getCategory() {
      return this.category;
   }

   public void processPacket(8_ var1) {
      var1.handleStopSound(this);
   }

   @Override
   public void readPacketData(6д var1) {
      byte var2 = var1.readByte();
      if ((var2 & 1) > 0) {
         this.category = (А衣)var1.readEnumValue(А衣.class);
      }

      if ((var2 & 2) > 0) {
         this.name = var1.readResourceLocation();
      }
   }

   public 衣и(до var1, А衣 var2) {
      this.name = var1;
      this.category = var2;
   }

   @Override
   public void writePacketData(6д var1) {
      if (this.category != null) {
         if (this.name != null) {
            var1.writeByte(3);
            var1.writeEnumValue(this.category);
            var1.writeResourceLocation(this.name);
         } else {
            var1.writeByte(1);
            var1.writeEnumValue(this.category);
         }
      } else if (this.name != null) {
         var1.writeByte(2);
         var1.writeResourceLocation(this.name);
      } else {
         var1.writeByte(0);
      }
   }
}
