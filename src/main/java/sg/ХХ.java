package sg;

import java.util.Map;

public class ХХ extends _ш implements Ж弟, 6ь, Оз, 4l {
   static ъо NORTH;
   static ъо EAST;
   static ъо SOUTH;
   static ъо WEST;
   static ъо WATERLOGGED;
   Map FACING_TO_PROPERTY_MAP;
   9Ы[] renderShapes;
   4ч stateContainer;

   @Override
   public йщ getStateForPlacement(Рм var1) {
      Вг var2 = var1.getWorld();
      цМ var3 = var1.getPos();
      Сй var4 = var1.getWorld().getFluidState(var1.getPos());
      цМ var5 = var3.north();
      цМ var6 = var3.east();
      цМ var7 = var3.south();
      цМ var8 = var3.west();
      йщ var9 = var2.getBlockState(var5);
      йщ var10 = var2.getBlockState(var6);
      йщ var11 = var2.getBlockState(var7);
      йщ var12 = var2.getBlockState(var8);
      return (йщ)((йщ)((йщ)((йщ)((йщ)super.getStateForPlacement(var1)
                     .with(NORTH, Boolean.valueOf(this.canConnect(var9, var9.isSolidSide(var2, var5, 弟l.SOUTH), 弟l.SOUTH))))
                  .with(EAST, Boolean.valueOf(this.canConnect(var10, var10.isSolidSide(var2, var6, 弟l.WEST), 弟l.WEST))))
               .with(SOUTH, Boolean.valueOf(this.canConnect(var11, var11.isSolidSide(var2, var7, 弟l.NORTH), 弟l.NORTH))))
            .with(WEST, Boolean.valueOf(this.canConnect(var12, var12.isSolidSide(var2, var8, 弟l.EAST), 弟l.EAST))))
         .with(WATERLOGGED, Boolean.valueOf(var4.getFluid() == яЙ.WATER));
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if ((Boolean)var1.get(WATERLOGGED)) {
         var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
      }

      return var2.getAxis().getPlane() == 弟l$Б.HORIZONTAL
         ? (йщ)var1.with(
            (ЩФ)FACING_TO_PROPERTY_MAP.get(var2), Boolean.valueOf(this.canConnect(var3, var3.isSolidSide(var4, var6, var2.getOpposite()), var2.getOpposite()))
         )
         : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public 9Ы getRayTraceShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return this.getShape(var1, var2, var3, var4);
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(NORTH, EAST, WEST, SOUTH, WATERLOGGED);
   }

   @Override
   public 9Ы getRenderShape(йщ var1, O0 var2, цМ var3) {
      return this.renderShapes[this.getIndex(var1)];
   }

   public boolean canConnect(йщ var1, boolean var2, 弟l var3) {
      Лм var4 = var1.getBlock();
      boolean var5 = this.isWoodenFence(var4);
      boolean var6 = var4 instanceof ОГ && ОГ.isParallel(var1, var3);
      return !cannotAttach(var4) && var2 || var5 || var6;
   }

   public ХХ(щя$ф var1) {
      super(2.0F, 2.0F, 16.0F, 16.0F, 24.0F, var1);
      this.setDefaultState(
         (йщ)((йщ)((йщ)((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(NORTH, Boolean.valueOf(false))).with(EAST, Boolean.valueOf(false)))
                  .with(SOUTH, Boolean.valueOf(false)))
               .with(WEST, Boolean.valueOf(false)))
            .with(WATERLOGGED, Boolean.valueOf(false))
      );
      this.renderShapes = this.makeShapes(2.0F, 1.0F, 16.0F, 6.0F, 15.0F);
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      if (var2.isRemote) {
         мЕ var7 = var4.getHeldItem(var5);
         return var7.getItem() == оТ.LEAD ? _8.SUCCESS : _8.PASS;
      } else {
         return ЦЦ.bindPlayerMobs(var4, var2, var3);
      }
   }

   private boolean isWoodenFence(Лм var1) {
      return var1.isIn(Еи.FENCES) && var1.isIn(Еи.WOODEN_FENCES) == this.getDefaultState().isIn(Еи.WOODEN_FENCES);
   }
}
