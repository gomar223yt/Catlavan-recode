package sg;

public class ГO implements Вя {
   int fadeInTime;
   щЖ message;
   2Ю type;
   int displayTime;
   int fadeOutTime;

   public int getFadeInTime() {
      return this.fadeInTime;
   }

   public ГO(int var1, int var2, int var3) {
      this(2Ю.TIMES, (щЖ)null, var1, var2, var3);
   }

   public щЖ getMessage() {
      return this.message;
   }

   public ГO(2Ю var1, щЖ var2, int var3, int var4, int var5) {
      this.type = var1;
      this.message = var2;
      this.fadeInTime = var3;
      this.displayTime = var4;
      this.fadeOutTime = var5;
   }

   public void processPacket(8_ var1) {
      var1.handleTitle(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.type = (2Ю)var1.readEnumValue(2Ю.class);
      if (this.type == 2Ю.TITLE || this.type == 2Ю.SUBTITLE || this.type == 2Ю.ACTIONBAR) {
         this.message = var1.readTextComponent();
      }

      if (this.type == 2Ю.TIMES) {
         this.fadeInTime = var1.readInt();
         this.displayTime = var1.readInt();
         this.fadeOutTime = var1.readInt();
      }
   }

   public ГO() {
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeEnumValue(this.type);
      if (this.type == 2Ю.TITLE || this.type == 2Ю.SUBTITLE || this.type == 2Ю.ACTIONBAR) {
         var1.writeTextComponent(this.message);
      }

      if (this.type == 2Ю.TIMES) {
         var1.writeInt(this.fadeInTime);
         var1.writeInt(this.displayTime);
         var1.writeInt(this.fadeOutTime);
      }
   }

   public ГO(2Ю var1, щЖ var2) {
      this(var1, var2, -1, -1, -1);
   }

   public int getDisplayTime() {
      return this.displayTime;
   }

   public int getFadeOutTime() {
      return this.fadeOutTime;
   }

   public 2Ю getType() {
      return this.type;
   }
}
