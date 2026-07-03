package sg;

public abstract class б4 extends ЗТ implements Ащ, Чй, ЕЦ {
   чщ ITEMSTACK_DATA;

   protected abstract ф9 getDefaultItem();

   public void setItem(мЕ var1) {
      if (var1.getItem() != this.getDefaultItem() || var1.hasTag()) {
         this.getDataManager().set(ITEMSTACK_DATA, (мЕ)诶У.make(var1.copy(), var0 -> var0.setCount(1)));
      }
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      мЕ var2 = this.func_213882_k();
      if (!var2.isEmpty()) {
         var1.put("Item", var2.write(new ЛЛ()));
      }
   }

   public б4(1Х var1, ск var2, Вг var3) {
      super(var1, var2, var3);
   }

   public static void ГэП() {
      ITEMSTACK_DATA = lЦ.createKey(б4.class, КМ.ITEMSTACK);
   }

   public б4(1Х var1, Вг var2) {
      super(var1, var2);
   }

   protected мЕ func_213882_k() {
      return (мЕ)this.getDataManager().get(ITEMSTACK_DATA);
   }

   public б4(1Х var1, double var2, double var4, double var6, Вг var8) {
      super(var1, var2, var4, var6, var8);
   }

   @Override
   public мЕ getItem() {
      мЕ var1 = this.func_213882_k();
      return var1.isEmpty() ? new мЕ(this.getDefaultItem()) : var1;
   }

   @Override
   protected void registerData() {
      this.getDataManager().register(ITEMSTACK_DATA, мЕ.EMPTY);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      мЕ var2 = мЕ.read(var1.getCompound("Item"));
      this.setItem(var2);
   }
}
