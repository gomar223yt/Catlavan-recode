package sg;

public class _е extends ЪЮ implements Ащ, Чй {
   @Override
   public boolean isEntityEqual(ЪЮ var1) {
      return this == var1 || this.dragon == var1;
   }

   @Override
   public оР getSize(衣й var1) {
      return this.field_213854_d;
   }

   @Override
   public boolean canBeCollidedWith() {
      return true;
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
   }

   @Override
   protected void registerData() {
   }

   @Override
   public Вя createSpawnPacket() {
      throw new UnsupportedOperationException();
   }

   public _е(БЬ var1, String var2, float var3, float var4) {
      super(var1.getType(), var1.world);
      this.field_213854_d = оР.flexible(var3, var4);
      this.recalculateSize();
      this.dragon = var1;
      this.field_213853_c = var2;
   }

   @Override
   protected void writeAdditional(ЛЛ var1) {
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      return this.isInvulnerableTo(var1) ? false : this.dragon.attackEntityPartFrom(this, var1, var2);
   }
}
