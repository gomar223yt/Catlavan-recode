package sg;

public class щз implements Вя {
   String message;

   public String getMessage() {
      return this.message;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeString(this.message);
   }

   public щз(String var1) {
      if (var1.length() > 256) {
         var1 = var1.substring(0, 256);
      }

      this.message = var1;
   }

   @Override
   public void readPacketData(6д var1) {
      this.message = var1.readString(256);
   }

   public void processPacket(必к var1) {
      var1.processChatMessage(this);
   }

   public щз() {
   }
}
