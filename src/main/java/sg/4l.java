package sg;

import java.util.function.Function;

public interface 4l extends Function {
   default boolean canContainFluid(O0 var1, цМ var2, йщ var3, Хц var4) {
      return !(Boolean)var3.get(Бм.WATERLOGGED) && var4 == яЙ.WATER;
   }

   default boolean receiveFluid(西Б var1, цМ var2, йщ var3, Сй var4) {
      if (!(Boolean)var3.get(Бм.WATERLOGGED) && var4.getFluid() == яЙ.WATER) {
         if (!var1.isRemote()) {
            var1.setBlockState(var2, (йщ)var3.with(Бм.WATERLOGGED, Boolean.valueOf(true)), 3);
            var1.getPendingFluidTicks().scheduleTick(var2, var4.getFluid(), var4.getFluid().getTickRate(var1));
         }

         return true;
      } else {
         return false;
      }
   }

   default Хц pickupFluid(西Б var1, цМ var2, йщ var3) {
      if ((Boolean)var3.get(Бм.WATERLOGGED)) {
         var1.setBlockState(var2, (йщ)var3.with(Бм.WATERLOGGED, Boolean.valueOf(false)), 3);
         return яЙ.WATER;
      } else {
         return яЙ.EMPTY;
      }
   }
}
