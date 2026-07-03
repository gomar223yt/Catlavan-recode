package sg;

public class ЮЧ extends Лм implements Ж弟, 6ь, Оз, 4l {
   static ЦА TYPE;
   static 9Ы TOP_SHAPE;
   static 9Ы BOTTOM_SHAPE;
   static ъо WATERLOGGED;

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      Юш var5 = (Юш)var1.get(TYPE);
      switch (2щ.$SwitchMap$net$minecraft$state$properties$SlabType[var5.ordinal()]) {
         case 1:
            return OЯ.fullCube();
         case 2:
            return TOP_SHAPE;
         default:
            return BOTTOM_SHAPE;
      }
   }

   @Override
   public boolean isReplaceable(йщ var1, Рм var2) {
      мЕ var3 = var2.getItem();
      Юш var4 = (Юш)var1.get(TYPE);
      if (var4 == Юш.DOUBLE || var3.getItem() != this.asItem()) {
         return false;
      } else if (var2.replacingClickedOnBlock()) {
         boolean var5 = var2.getHitVec().y - (double)var2.getPos().getY() > 0.5;
         弟l var6 = var2.getFace();
         return var4 == Юш.BOTTOM ? var6 == 弟l.UP || var5 && var6.getAxis().isHorizontal() : var6 == 弟l.DOWN || !var5 && var6.getAxis().isHorizontal();
      } else {
         return true;
      }
   }

   public static void _4/* $VF was: 24*/() {
      TYPE = Бм.SLAB_TYPE;
      WATERLOGGED = Бм.WATERLOGGED;
      BOTTOM_SHAPE = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 8.0, 16.0);
      TOP_SHAPE = Лм.makeCuboidShape(0.0, 8.0, 0.0, 16.0, 16.0, 16.0);
   }

   @Override
   public boolean canContainFluid(O0 var1, цМ var2, йщ var3, Хц var4) {
      return var3.get(TYPE) != Юш.DOUBLE ? 4l.super.canContainFluid(var1, var2, var3, var4) : false;
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if ((Boolean)var1.get(WATERLOGGED)) {
         var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
      }

      return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(TYPE, WATERLOGGED);
   }

   public ЮЧ(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)this.getDefaultState().with(TYPE, Юш.BOTTOM)).with(WATERLOGGED, Boolean.valueOf(false)));
   }

   @Override
   public Сй getFluidState(йщ var1) {
      return var1.get(WATERLOGGED) ? яЙ.WATER.getStillFluidState(false) : super.getFluidState(var1);
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      цМ var2 = var1.getPos();
      йщ var3 = var1.getWorld().getBlockState(var2);
      if (var3.isIn(this)) {
         return (йщ)((йщ)var3.with(TYPE, Юш.DOUBLE)).with(WATERLOGGED, Boolean.valueOf(false));
      } else {
         Сй var4 = var1.getWorld().getFluidState(var2);
         йщ var5 = (йщ)((йщ)this.getDefaultState().with(TYPE, Юш.BOTTOM)).with(WATERLOGGED, Boolean.valueOf(var4.getFluid() == яЙ.WATER));
         弟l var6 = var1.getFace();
         return var6 == 弟l.DOWN || var6 != 弟l.UP && var1.getHitVec().y - (double)var2.getY() > 0.5 ? (йщ)var5.with(TYPE, Юш.TOP) : var5;
      }
   }

   @Override
   public boolean isTransparent(йщ var1) {
      return var1.get(TYPE) != Юш.DOUBLE;
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      switch (2щ.$SwitchMap$net$minecraft$pathfinding$PathType[var4.ordinal()]) {
         case 1:
            return false;
         case 2:
            return var2.getFluidState(var3).isTagged(оI.WATER);
         case 3:
            return false;
         default:
            return false;
      }
   }

   @Override
   public boolean receiveFluid(西Б var1, цМ var2, йщ var3, Сй var4) {
      return var3.get(TYPE) != Юш.DOUBLE ? 4l.super.receiveFluid(var1, var2, var3, var4) : false;
   }
}
