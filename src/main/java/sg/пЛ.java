package sg;

class пЛ extends НЮ implements мж {
   @Override
   protected Щ7 getProjectileEntity(Вг var1, зВ var2, мЕ var3) {
      ЮБ var4 = new ЮБ(var1, var2.getX(), var2.getY(), var2.getZ());
      var4.setPotionEffect(var3);
      var4.pickupStatus = сИ.ALLOWED;
      return var4;
   }
}
