package sg;

public class тЪ implements Вя {
   String url;
   String hash;

   public String getURL() {
      return this.url;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeString(this.url);
      var1.writeString(this.hash);
   }

   @Override
   public void readPacketData(6д var1) {
      this.url = var1.readString(32767);
      this.hash = var1.readString(40);
   }

   public тЪ(String var1, String var2) {
      this.url = var1;
      this.hash = var2;
      if (var2.length() > 40) {
         throw new IllegalArgumentException("Hash is too long (max 40, was " + var2.length() + ")");
      }
   }

   public String getHash() {
      return this.hash;
   }

   public тЪ() {
   }

   public void processPacket(8_ var1) {
      var1.handleResourcePack(this);
   }
}
