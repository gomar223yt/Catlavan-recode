package sg;

public class ЫТ implements Вя {
   цМ field_240831_a_;
   float field_244312_b;

   public ЫТ(цМ var1, float var2) {
      this.field_240831_a_ = var1;
      this.field_244312_b = var2;
   }

   @Override
   public void readPacketData(6д var1) {
      this.field_240831_a_ = var1.readBlockPos();
   }

   public void processPacket(8_ var1) {
      var1.func_230488_a_(this);
   }

   public ЫТ() {
   }

   public float func_244313_c() {
      return this.field_244312_b;
   }

   public цМ func_240832_b_() {
      return this.field_240831_a_;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeBlockPos(this.field_240831_a_);
   }
}
