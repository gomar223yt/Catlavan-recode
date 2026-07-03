package sg;

public class l2 extends Лм implements Ж弟 {
   static тФ BITES;
   4ч stateContainer;
   static 9Ы[] SHAPES;

   private _8 eatSlice(西Б var1, цМ var2, йщ var3, М3 var4) {
      if (!var4.canEat(false)) {
         return _8.PASS;
      } else {
         var4.addStat(Oс.EAT_CAKE_SLICE);
         var4.getFoodStats().addStats(2, 0.1F);
         int var5 = (Integer)var3.get(BITES);
         if (var5 < 6) {
            var1.setBlockState(var2, (йщ)var3.with(BITES, Integer.valueOf(var5 + 1)), 3);
         } else {
            var1.removeBlock(var2, false);
         }

         return _8.SUCCESS;
      }
   }

   @Override
   public boolean hasComparatorInputOverride(йщ var1) {
      return true;
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      return var2.getBlockState(var3.down()).getMaterial().isSolid();
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(BITES);
   }

   protected l2(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(BITES, Integer.valueOf(0)));
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return var2 == 弟l.DOWN && !var1.isValidPosition(var4, var5) ? Рщ.AIR.getDefaultState() : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPES[var1.get(BITES)];
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      if (var2.isRemote) {
         мЕ var7 = var4.getHeldItem(var5);
         if (this.eatSlice(var2, var3, var1, var4).isSuccessOrConsume()) {
            return _8.SUCCESS;
         }

         if (var7.isEmpty()) {
            return _8.CONSUME;
         }
      }

      return this.eatSlice(var2, var3, var1, var4);
   }

   public static void ЧО() {
      BITES = Бм.BITES_0_6;
      SHAPES = new 9Ы[]{
         Лм.makeCuboidShape(1.0, 0.0, 1.0, 15.0, 8.0, 15.0),
         Лм.makeCuboidShape(3.0, 0.0, 1.0, 15.0, 8.0, 15.0),
         Лм.makeCuboidShape(5.0, 0.0, 1.0, 15.0, 8.0, 15.0),
         Лм.makeCuboidShape(7.0, 0.0, 1.0, 15.0, 8.0, 15.0),
         Лм.makeCuboidShape(9.0, 0.0, 1.0, 15.0, 8.0, 15.0),
         Лм.makeCuboidShape(11.0, 0.0, 1.0, 15.0, 8.0, 15.0),
         Лм.makeCuboidShape(13.0, 0.0, 1.0, 15.0, 8.0, 15.0)
      };
   }

   @Override
   public int getComparatorInputOverride(йщ var1, Вг var2, цМ var3) {
      return (7 - (Integer)var1.get(BITES)) * 2;
   }
}
