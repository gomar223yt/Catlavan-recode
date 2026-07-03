package sg;

import java.util.Random;

public class В弟 extends Лм implements Ж弟 {
   static тФ HATCH;
   static тФ EGGS;
   static 9Ы MULTI_EGG_SHAPE;
   static 9Ы ONE_EGG_SHAPE;
   4ч stateContainer;

   @Override
   public void onFallenUpon(Вг var1, цМ var2, ЪЮ var3, float var4) {
      if (!(var3 instanceof ЭД)) {
         this.tryTrample(var1, var2, var3, 3);
      }

      super.onFallenUpon(var1, var2, var3, var4);
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (hasProperHabitat(var2, var3) && !var2.isRemote) {
         var2.playEvent(2005, var3, 0);
      }
   }

   public static boolean isProperHabitat(O0 var0, цМ var1) {
      return var0.getBlockState(var1).isIn(Еи.SAND);
   }

   public static boolean hasProperHabitat(O0 var0, цМ var1) {
      return isProperHabitat(var0, var1.down());
   }

   @Override
   public void randomTick(йщ var1, Oм var2, цМ var3, Random var4) {
      if (this.canGrow(var2) && hasProperHabitat(var2, var3)) {
         int var5 = (Integer)var1.get(HATCH);
         if (var5 < 2) {
            var2.playSound((М3)null, var3, фы.ENTITY_TURTLE_EGG_CRACK, А衣.BLOCKS, 0.7F, 0.9F + var4.nextFloat() * 0.2F);
            var2.setBlockState(var3, (йщ)var1.with(HATCH, Integer.valueOf(var5 + 1)), 2);
         } else {
            var2.playSound((М3)null, var3, фы.ENTITY_TURTLE_EGG_HATCH, А衣.BLOCKS, 0.7F, 0.9F + var4.nextFloat() * 0.2F);
            var2.removeBlock(var3, false);

            for (int var6 = 0; var6 < var1.get(EGGS); var6++) {
               var2.playEvent(2001, var3, Лм.getStateId(var1));
               ФИ var7 = (ФИ)1Х.TURTLE.create(var2);
               var7.setGrowingAge(-24000);
               var7.setHome(var3);
               var7.setLocationAndAngles((double)var3.getX() + 0.3 + (double)var6 * 0.2, (double)var3.getY(), (double)var3.getZ() + 0.3, 0.0F, 0.0F);
               var2.addEntity(var7);
            }
         }
      }
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return var1.get(EGGS) > 1 ? MULTI_EGG_SHAPE : ONE_EGG_SHAPE;
   }

   public static void рУ() {
      ONE_EGG_SHAPE = Лм.makeCuboidShape(3.0, 0.0, 3.0, 12.0, 7.0, 12.0);
      MULTI_EGG_SHAPE = Лм.makeCuboidShape(1.0, 0.0, 1.0, 15.0, 7.0, 15.0);
      HATCH = Бм.HATCH_0_2;
      EGGS = Бм.EGGS_1_4;
   }

   @Override
   public void onEntityWalk(Вг var1, цМ var2, ЪЮ var3) {
      this.tryTrample(var1, var2, var3, 100);
      super.onEntityWalk(var1, var2, var3);
   }

   private boolean canGrow(Вг var1) {
      float var2 = var1.func_242415_f(1.0F);
      return (double)var2 < 0.69 && (double)var2 > 0.65 ? true : var1.rand.nextInt(500) == 0;
   }

   private void removeOneEgg(Вг var1, цМ var2, йщ var3) {
      var1.playSound((М3)null, var2, фы.ENTITY_TURTLE_EGG_BREAK, А衣.BLOCKS, 0.7F, 0.9F + var1.rand.nextFloat() * 0.2F);
      int var4 = (Integer)var3.get(EGGS);
      if (var4 <= 1) {
         var1.destroyBlock(var2, false);
      } else {
         var1.setBlockState(var2, (йщ)var3.with(EGGS, Integer.valueOf(var4 - 1)), 2);
         var1.playEvent(2001, var2, Лм.getStateId(var3));
      }
   }

   private void tryTrample(Вг var1, цМ var2, ЪЮ var3, int var4) {
      if (this.canTrample(var1, var3) && !var1.isRemote && var1.rand.nextInt(var4) == 0) {
         йщ var5 = var1.getBlockState(var2);
         if (var5.isIn(Рщ.TURTLE_EGG)) {
            this.removeOneEgg(var1, var2, var5);
         }
      }
   }

   public В弟(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(HATCH, Integer.valueOf(0))).with(EGGS, Integer.valueOf(1)));
   }

   @Override
   public void harvestBlock(Вг var1, М3 var2, цМ var3, йщ var4, ев var5, мЕ var6) {
      super.harvestBlock(var1, var2, var3, var4, var5, var6);
      this.removeOneEgg(var1, var3, var4);
   }

   @Override
   public boolean isReplaceable(йщ var1, Рм var2) {
      return var2.getItem().getItem() == this.asItem() && var1.get(EGGS) < 4 ? true : super.isReplaceable(var1, var2);
   }

   private boolean canTrample(Вг var1, ЪЮ var2) {
      if (var2 instanceof ФИ || var2 instanceof чх) {
         return false;
      } else {
         return !(var2 instanceof ск) ? false : var2 instanceof М3 || var1.getGameRules().getBoolean(вЯ.MOB_GRIEFING);
      }
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      йщ var2 = var1.getWorld().getBlockState(var1.getPos());
      return var2.isIn(this) ? (йщ)var2.with(EGGS, Integer.valueOf(Math.min(4, (Integer)var2.get(EGGS) + 1))) : super.getStateForPlacement(var1);
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(HATCH, EGGS);
   }
}
