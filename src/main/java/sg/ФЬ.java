package sg;

public class ФЬ implements Вя {
   до field_244320_a;

   public void processPacket(必к var1) {
      var1.handleRecipeBookUpdate(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeResourceLocation(this.field_244320_a);
   }

   public ФЬ() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.field_244320_a = var1.readResourceLocation();
   }

   public ФЬ(иЙ var1) {
      this.field_244320_a = var1.getId();
   }

   public до func_244321_b() {
      return this.field_244320_a;
   }
}
