package sg;

public class ЦЦ extends ф9 implements Ж弟 {
   @Override
   public _8 onItemUse(西П var1) {
      Вг var2 = var1.getWorld();
      цМ var3 = var1.getPos();
      Лм var4 = var2.getBlockState(var3).getBlock();
      if (var4.isIn(Еи.FENCES)) {
         М3 var5 = var1.getPlayer();
         if (!var2.isRemote && var5 != null) {
            bindPlayerMobs(var5, var2, var3);
         }

         return _8.func_233537_a_(var2.isRemote);
      } else {
         return _8.PASS;
      }
   }

   public ЦЦ(ф9$西 var1) {
      super(var1);
   }

   public static _8 bindPlayerMobs(М3 var0, Вг var1, цМ var2) {
      сж var3 = null;
      boolean var4 = false;
      double var5 = 7.0;
      int var7 = var2.getX();
      int var8 = var2.getY();
      int var9 = var2.getZ();

      for (0Ф var11 : var1.getEntitiesWithinAABB(
         0Ф.class, new эл((double)var7 - 7.0, (double)var8 - 7.0, (double)var9 - 7.0, (double)var7 + 7.0, (double)var8 + 7.0, (double)var9 + 7.0)
      )) {
         if (var11.getLeashHolder() == var0) {
            if (var3 == null) {
               var3 = сж.create(var1, var2);
            }

            var11.setLeashHolder(var3, true);
            var4 = true;
         }
      }

      return var4 ? _8.SUCCESS : _8.PASS;
   }
}
