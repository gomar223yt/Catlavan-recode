package sg;

public class Фт extends ф9 implements Ж弟, Ъ0 {
   public static boolean isUsable(мЕ var0) {
      return var0.getDamage() < var0.getMaxDamage() - 1;
   }

   @Override
   public boolean getIsRepairable(мЕ var1, мЕ var2) {
      return var2.getItem() == оТ.PHANTOM_MEMBRANE;
   }

   public Фт(ф9$西 var1) {
      super(var1);
      О.registerDispenseBehavior(this, _Ь.DISPENSER_BEHAVIOR);
   }

   @Override
   public ащ onItemRightClick(Вг var1, М3 var2, ф var3) {
      мЕ var4 = var2.getHeldItem(var3);
      м2 var5 = 0Ф.getSlotForItemStack(var4);
      мЕ var6 = var2.getItemStackFromSlot(var5);
      if (var6.isEmpty()) {
         var2.setItemStackToSlot(var5, var4.copy());
         var4.setCount(0);
         return ащ.func_233538_a_(var4, var1.isRemote());
      } else {
         return ащ.resultFail(var4);
      }
   }
}
