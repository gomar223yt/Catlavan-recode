package sg;

public class йЗ extends Лм implements Ж弟, 6ь, Оз, 4l {
   static ъо WATERLOGGED;
   9Ы SHAPE;
   4ч stateContainer;

   @Override
   public Сй getFluidState(йщ var1) {
      return var1.get(WATERLOGGED) ? яЙ.WATER.getStillFluidState(false) : super.getFluidState(var1);
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(WATERLOGGED);
   }

   protected void updateIfDry(йщ var1, 西Б var2, цМ var3) {
      if (!isInWater(var1, var2, var3)) {
         var2.getPendingBlockTicks().scheduleTick(var3, this, 60 + var2.getRandom().nextInt(40));
      }
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      Сй var2 = var1.getWorld().getFluidState(var1.getPos());
      return (йщ)this.getDefaultState().with(WATERLOGGED, Boolean.valueOf(var2.isTagged(оI.WATER) && var2.getLevel() == 8));
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }

   protected static boolean isInWater(йщ var0, O0 var1, цМ var2) {
      if ((Boolean)var0.get(WATERLOGGED)) {
         return true;
      } else {
         for (弟l var6 : 弟l.values()) {
            if (var1.getFluidState(var2.offset(var6)).isTagged(оI.WATER)) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if ((Boolean)var1.get(WATERLOGGED)) {
         var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
      }

      return var2 == 弟l.DOWN && !this.isValidPosition(var1, var4, var5)
         ? Рщ.AIR.getDefaultState()
         : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   public static void ыш() {
      WATERLOGGED = Бм.WATERLOGGED;
      SHAPE = Лм.makeCuboidShape(2.0, 0.0, 2.0, 14.0, 4.0, 14.0);
   }

   protected йЗ(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(WATERLOGGED, Boolean.valueOf(true)));
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      цМ var4 = var3.down();
      return var2.getBlockState(var4).isSolidSide(var2, var4, 弟l.UP);
   }
}
