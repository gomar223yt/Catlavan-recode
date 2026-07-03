package sg;

public class Ро implements Вя {
   щЖ header;
   щЖ footer;

   public щЖ getHeader() {
      return this.header;
   }

   public щЖ getFooter() {
      return this.footer;
   }

   @Override
   public void readPacketData(6д var1) {
      this.header = var1.readTextComponent();
      this.footer = var1.readTextComponent();
   }

   public void processPacket(8_ var1) {
      var1.handlePlayerListHeaderFooter(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeTextComponent(this.header);
      var1.writeTextComponent(this.footer);
   }
}
