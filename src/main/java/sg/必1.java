package sg;

class 必1 extends НЮ implements мж {
   @Override
   protected float getProjectileVelocity() {
      return super.getProjectileVelocity() * 1.25F;
   }

   @Override
   protected float getProjectileInaccuracy() {
      return super.getProjectileInaccuracy() * 0.5F;
   }

   @Override
   protected Щ7 getProjectileEntity(Вг var1, зВ var2, мЕ var3) {
      return (Щ7)诶У.make(new ОР(var1, var2.getX(), var2.getY(), var2.getZ()), var1x -> var1x.setItem(var3));
   }
}
