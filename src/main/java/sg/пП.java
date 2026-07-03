package sg;

public class пП extends ф9 implements Ж弟 {
   public пП(ф9$西 var1) {
      super(var1);
   }

   @Override
   public _8 onItemUse(西П var1) {
      Вг var2 = var1.getWorld();
      цМ var3 = var1.getPos();
      йщ var4 = var2.getBlockState(var3);
      if (var4.isIn(Рщ.LECTERN)) {
         return Нм.tryPlaceBook(var2, var3, var4, var1.getItem()) ? _8.func_233537_a_(var2.isRemote) : _8.PASS;
      } else {
         return _8.PASS;
      }
   }

   @Override
   public ащ onItemRightClick(Вг var1, М3 var2, ф var3) {
      мЕ var4 = var2.getHeldItem(var3);
      var2.openBook(var4, var3);
      var2.addStat(Oс.ITEM_USED.get(this));
      return ащ.func_233538_a_(var4, var1.isRemote());
   }

   public static boolean isNBTValid(ЛЛ var0) {
      if (var0 == null) {
         return false;
      } else if (!var0.contains("pages", 9)) {
         return false;
      } else {
         Мк var1 = var0.getList("pages", 8);

         for (int var2 = 0; var2 < var1.size(); var2++) {
            String var3 = var1.getString(var2);
            if (var3.length() > 32767) {
               return false;
            }
         }

         return true;
      }
   }
}
