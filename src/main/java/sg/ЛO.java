package sg;

import com.google.common.collect.ImmutableMap;
import java.util.function.Predicate;

public class ЛO extends Юо implements Predicate {
   кы field_220591_a;
   Predicate poiType;

   @Override
   protected boolean shouldExecute(Oм var1, ск var2) {
      ъ5 var3 = (ъ5)var2.getBrain().getMemory(this.field_220591_a).get();
      return var1.getDimensionKey() == var3.getDimension() && var3.getPos().withinDistance(var2.getPositionVec(), 16.0);
   }

   public ЛO(Гш var1, кы var2) {
      super(ImmutableMap.of(var2, ро.VALUE_PRESENT));
      this.poiType = var1.getPredicate();
      this.field_220591_a = var2;
   }

   private boolean func_223019_a(Oм var1, цМ var2, ск var3) {
      йщ var4 = var1.getBlockState(var2);
      return var4.getBlock().isIn(Еи.BEDS) && (Boolean)var4.get(КI.OCCUPIED) && !var3.isSleeping();
   }

   private boolean func_223020_a(Oм var1, цМ var2) {
      return !var1.getPointOfInterestManager().exists(var2, this.poiType);
   }

   @Override
   protected void startExecuting(Oм var1, ск var2, long var3) {
      ЭО var5 = var2.getBrain();
      ъ5 var6 = (ъ5)var5.getMemory(this.field_220591_a).get();
      цМ var7 = var6.getPos();
      Oм var8 = var1.getServer().getWorld(var6.getDimension());
      if (var8 == null || this.func_223020_a(var8, var7)) {
         var5.removeMemory(this.field_220591_a);
      } else if (this.func_223019_a(var8, var7, var2)) {
         var5.removeMemory(this.field_220591_a);
         var1.getPointOfInterestManager().release(var7);
         Э9.func_218801_c(var1, var7);
      }
   }
}
