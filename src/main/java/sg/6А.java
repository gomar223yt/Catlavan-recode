package sg;

import java.util.Random;

public class 6А extends Лм implements Ж弟 {
   static тФ MOISTURE;
   4ч stateContainer;
   static 9Ы SHAPE;

   @Override
   public void onFallenUpon(Вг var1, цМ var2, ЪЮ var3, float var4) {
      if (!var1.isRemote
         && var1.rand.nextFloat() < var4 - 0.5F
         && var3 instanceof ск
         && (var3 instanceof М3 || var1.getGameRules().getBoolean(вЯ.MOB_GRIEFING))
         && var3.getWidth() * var3.getWidth() * var3.getHeight() > 0.512F) {
         turnToDirt(var1.getBlockState(var2), var1, var2);
      }

      super.onFallenUpon(var1, var2, var3, var4);
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(MOISTURE);
   }

   @Override
   public boolean isTransparent(йщ var1) {
      return true;
   }

   protected _А/* $VF was: 6А*/(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(MOISTURE, Integer.valueOf(0)));
   }

   private static boolean hasCrops(O0 var0, цМ var1) {
      Лм var2 = var0.getBlockState(var1.up()).getBlock();
      return var2 instanceof Йк || var2 instanceof У5 || var2 instanceof ф2;
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      йщ var4 = var2.getBlockState(var3.up());
      return !var4.getMaterial().isSolid() || var4.getBlock() instanceof ОГ || var4.getBlock() instanceof _З;
   }

   @Override
   public void randomTick(йщ var1, Oм var2, цМ var3, Random var4) {
      int var5 = (Integer)var1.get(MOISTURE);
      if (!hasWater(var2, var3) && !var2.isRainingAt(var3.up())) {
         if (var5 > 0) {
            var2.setBlockState(var3, (йщ)var1.with(MOISTURE, Integer.valueOf(var5 - 1)), 2);
         } else if (!hasCrops(var2, var3)) {
            turnToDirt(var1, var2, var3);
         }
      } else if (var5 < 7) {
         var2.setBlockState(var3, (йщ)var1.with(MOISTURE, Integer.valueOf(7)), 2);
      }
   }

   public static void turnToDirt(йщ var0, Вг var1, цМ var2) {
      var1.setBlockState(var2, nudgeEntitiesWithNewState(var0, Рщ.DIRT.getDefaultState(), var1, var2));
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if (var2 == 弟l.UP && !var1.isValidPosition(var4, var5)) {
         var4.getPendingBlockTicks().scheduleTick(var5, this, 1);
      }

      return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   public static void гмТ() {
      MOISTURE = Бм.MOISTURE_0_7;
      SHAPE = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 15.0, 16.0);
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return !this.getDefaultState().isValidPosition(var1.getWorld(), var1.getPos()) ? Рщ.DIRT.getDefaultState() : super.getStateForPlacement(var1);
   }

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      if (!var1.isValidPosition(var2, var3)) {
         turnToDirt(var1, var2, var3);
      }
   }

   private static boolean hasWater(да var0, цМ var1) {
      for (цМ var3 : цМ.getAllInBoxMutable(var1.add(-4, 0, -4), var1.add(4, 1, 4))) {
         if (var0.getFluidState(var3).isTagged(оI.WATER)) {
            return true;
         }
      }

      return false;
   }
}
