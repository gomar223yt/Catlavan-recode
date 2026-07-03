package sg;

import java.util.Map;

public class А5 extends _ш implements Ж弟, 6ь, Оз, 4l {
   static Map FACING_TO_PROPERTY_MAP;
   static ъо NORTH;
   static ъо SOUTH;
   static ъо WEST;
   static ъо EAST;
   static ъо WATERLOGGED;
   4ч stateContainer;

   @Override
   public boolean isSideInvisible(йщ var1, йщ var2, 弟l var3) {
      if (var2.isIn(this)) {
         if (!var3.getAxis().isHorizontal()) {
            return true;
         }

         if ((Boolean)var1.get((ЩФ)FACING_TO_PROPERTY_MAP.get(var3)) && (Boolean)var2.get((ЩФ)FACING_TO_PROPERTY_MAP.get(var3.getOpposite()))) {
            return true;
         }
      }

      return super.isSideInvisible(var1, var2, var3);
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      Вг var2 = var1.getWorld();
      цМ var3 = var1.getPos();
      Сй var4 = var1.getWorld().getFluidState(var1.getPos());
      цМ var5 = var3.north();
      цМ var6 = var3.south();
      цМ var7 = var3.west();
      цМ var8 = var3.east();
      йщ var9 = var2.getBlockState(var5);
      йщ var10 = var2.getBlockState(var6);
      йщ var11 = var2.getBlockState(var7);
      йщ var12 = var2.getBlockState(var8);
      return (йщ)((йщ)((йщ)((йщ)((йщ)this.getDefaultState().with(NORTH, Boolean.valueOf(this.canAttachTo(var9, var9.isSolidSide(var2, var5, 弟l.SOUTH)))))
                  .with(SOUTH, Boolean.valueOf(this.canAttachTo(var10, var10.isSolidSide(var2, var6, 弟l.NORTH)))))
               .with(WEST, Boolean.valueOf(this.canAttachTo(var11, var11.isSolidSide(var2, var7, 弟l.EAST)))))
            .with(EAST, Boolean.valueOf(this.canAttachTo(var12, var12.isSolidSide(var2, var8, 弟l.WEST)))))
         .with(WATERLOGGED, Boolean.valueOf(var4.getFluid() == яЙ.WATER));
   }

   @Override
   public 9Ы getRayTraceShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return OЯ.empty();
   }

   public final boolean canAttachTo(йщ var1, boolean var2) {
      Лм var3 = var1.getBlock();
      return !cannotAttach(var3) && var2 || var3 instanceof А5 || var3.isIn(Еи.WALLS);
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(NORTH, EAST, WEST, SOUTH, WATERLOGGED);
   }

   protected А5(щя$ф var1) {
      super(1.0F, 1.0F, 16.0F, 16.0F, 16.0F, var1);
      this.setDefaultState(
         (йщ)((йщ)((йщ)((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(NORTH, Boolean.valueOf(false))).with(EAST, Boolean.valueOf(false)))
                  .with(SOUTH, Boolean.valueOf(false)))
               .with(WEST, Boolean.valueOf(false)))
            .with(WATERLOGGED, Boolean.valueOf(false))
      );
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if ((Boolean)var1.get(WATERLOGGED)) {
         var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
      }

      return var2.getAxis().isHorizontal()
         ? (йщ)var1.with((ЩФ)FACING_TO_PROPERTY_MAP.get(var2), Boolean.valueOf(this.canAttachTo(var3, var3.isSolidSide(var4, var6, var2.getOpposite()))))
         : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }
}
