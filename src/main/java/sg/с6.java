package sg;

public class с6 implements Вя {
   дэ chatVisibility;
   String lang;
   int view;
   boolean enableColors;
   int modelPartFlags;
   аь mainHand;

   public дэ getChatVisibility() {
      return this.chatVisibility;
   }

   @Override
   public void readPacketData(6д var1) {
      this.lang = var1.readString(16);
      this.view = var1.readByte();
      this.chatVisibility = (дэ)var1.readEnumValue(дэ.class);
      this.enableColors = var1.readBoolean();
      this.modelPartFlags = var1.readUnsignedByte();
      this.mainHand = (аь)var1.readEnumValue(аь.class);
   }

   public с6() {
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeString(this.lang);
      var1.writeByte(this.view);
      var1.writeEnumValue(this.chatVisibility);
      var1.writeBoolean(this.enableColors);
      var1.writeByte(this.modelPartFlags);
      var1.writeEnumValue(this.mainHand);
   }

   public boolean isColorsEnabled() {
      return this.enableColors;
   }

   public int getModelPartFlags() {
      return this.modelPartFlags;
   }

   public с6(String var1, int var2, дэ var3, boolean var4, int var5, аь var6) {
      this.lang = var1;
      this.view = var2;
      this.chatVisibility = var3;
      this.enableColors = var4;
      this.modelPartFlags = var5;
      this.mainHand = var6;
   }

   public void processPacket(必к var1) {
      var1.processClientSettings(this);
   }

   public аь getMainHand() {
      return this.mainHand;
   }
}
