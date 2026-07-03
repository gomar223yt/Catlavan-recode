package sg;

public class Юх extends тЛ implements Ж弟 {
   static ЦА HALF;
   4ч stateContainer;

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(HALF);
   }

   @Override
   public щя$Л getOffsetType() {
      return щя$Л.XZ;
   }

   public void placeAt(西Б var1, цМ var2, int var3) {
      var1.setBlockState(var2, (йщ)this.getDefaultState().with(HALF, Ч_.LOWER), var3);
      var1.setBlockState(var2.up(), (йщ)this.getDefaultState().with(HALF, Ч_.UPPER), var3);
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      Ч_ var7 = (Ч_)var1.get(HALF);
      if (var2.getAxis() != 弟l$ы.Y || var7 == Ч_.LOWER != (var2 == 弟l.UP) || var3.isIn(this) && var3.get(HALF) != var7) {
         return var7 == Ч_.LOWER && var2 == 弟l.DOWN && !var1.isValidPosition(var4, var5)
            ? Рщ.AIR.getDefaultState()
            : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
      } else {
         return Рщ.AIR.getDefaultState();
      }
   }

   public Юх(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(HALF, Ч_.LOWER));
   }

   protected static void removeBottomHalf(Вг var0, цМ var1, йщ var2, М3 var3) {
      Ч_ var4 = (Ч_)var2.get(HALF);
      if (var4 == Ч_.UPPER) {
         цМ var5 = var1.down();
         йщ var6 = var0.getBlockState(var5);
         if (var6.getBlock() == var2.getBlock() && var6.get(HALF) == Ч_.LOWER) {
            var0.setBlockState(var5, Рщ.AIR.getDefaultState(), 35);
            var0.playEvent(var3, 2001, var5, Лм.getStateId(var6));
         }
      }
   }

   @Override
   public long getPositionRandom(йщ var1, цМ var2) {
      return УХ.getCoordinateRandom(var2.getX(), var2.down(var1.get(HALF) == Ч_.LOWER ? 0 : 1).getY(), var2.getZ());
   }

   @Override
   public void onBlockHarvested(Вг var1, цМ var2, йщ var3, М3 var4) {
      if (!var1.isRemote) {
         if (var4.isCreative()) {
            removeBottomHalf(var1, var2, var3, var4);
         } else {
            spawnDrops(var3, var1, var2, (ев)null, var4, var4.getHeldItemMainhand());
         }
      }

      super.onBlockHarvested(var1, var2, var3, var4);
   }

   @Override
   public void onBlockPlacedBy(Вг var1, цМ var2, йщ var3, ск var4, мЕ var5) {
      var1.setBlockState(var2.up(), (йщ)this.getDefaultState().with(HALF, Ч_.UPPER), 3);
   }

   @Override
   public void harvestBlock(Вг var1, М3 var2, цМ var3, йщ var4, ев var5, мЕ var6) {
      super.harvestBlock(var1, var2, var3, Рщ.AIR.getDefaultState(), var5, var6);
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      if (var1.get(HALF) != Ч_.UPPER) {
         return super.isValidPosition(var1, var2, var3);
      } else {
         йщ var4 = var2.getBlockState(var3.down());
         return var4.isIn(this) && var4.get(HALF) == Ч_.LOWER;
      }
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      цМ var2 = var1.getPos();
      return var2.getY() < 255 && var1.getWorld().getBlockState(var2.up()).isReplaceable(var1) ? super.getStateForPlacement(var1) : null;
   }

   public static void У5() {
      HALF = Бм.DOUBLE_BLOCK_HALF;
   }
}
