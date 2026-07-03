package sg;

public abstract class 0И extends РК implements Ащ, Чй, ЕЦ {
   чщ STACK;

   public static void 诶弟() {
      STACK = lЦ.createKey(0И.class, КМ.ITEMSTACK);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      мЕ var2 = мЕ.read(var1.getCompound("Item"));
      this.setStack(var2);
   }

   @Override
   protected void registerData() {
      this.getDataManager().register(STACK, мЕ.EMPTY);
   }

   @Override
   public мЕ getItem() {
      мЕ var1 = this.getStack();
      return var1.isEmpty() ? new мЕ(оТ.FIRE_CHARGE) : var1;
   }

   public _И/* $VF was: 0И*/(1Х var1, Вг var2) {
      super(var1, var2);
   }

   public void setStack(мЕ var1) {
      if (var1.getItem() != оТ.FIRE_CHARGE || var1.hasTag()) {
         this.getDataManager().set(STACK, (мЕ)诶У.make(var1.copy(), var0 -> var0.setCount(1)));
      }
   }

   protected мЕ getStack() {
      return (мЕ)this.getDataManager().get(STACK);
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      мЕ var2 = this.getStack();
      if (!var2.isEmpty()) {
         var1.put("Item", var2.write(new ЛЛ()));
      }
   }

   public _И/* $VF was: 0И*/(1Х var1, double var2, double var4, double var6, double var8, double var10, double var12, Вг var14) {
      super(var1, var2, var4, var6, var8, var10, var12, var14);
   }

   public _И/* $VF was: 0И*/(1Х var1, ск var2, double var3, double var5, double var7, Вг var9) {
      super(var1, var2, var3, var5, var7, var9);
   }
}
