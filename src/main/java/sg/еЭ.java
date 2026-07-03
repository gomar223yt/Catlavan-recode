package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.util.Map;

public class еЭ extends lа implements Ж弟, 6ь, Оз, 4l {
   static ОП FACING;
   static ъо WATERLOGGED;
   static Map SHAPES;
   4ч stateContainer;

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      弟l var4 = (弟l)var1.get(FACING);
      цМ var5 = var3.offset(var4.getOpposite());
      йщ var6 = var2.getBlockState(var5);
      return var6.isSolidSide(var2, var5, var4);
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if ((Boolean)var1.get(WATERLOGGED)) {
         var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
      }

      return var2.getOpposite() == var1.get(FACING) && !var1.isValidPosition(var4, var5) ? Рщ.AIR.getDefaultState() : var1;
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return (9Ы)SHAPES.get(var1.get(FACING));
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(FACING, var2.rotate((弟l)var1.get(FACING)));
   }

   public static void ИЭ() {
      FACING = рЬ.HORIZONTAL_FACING;
      SHAPES = Maps.newEnumMap(
         ImmutableMap.of(
            弟l.NORTH,
            Лм.makeCuboidShape(0.0, 4.0, 5.0, 16.0, 12.0, 16.0),
            弟l.SOUTH,
            Лм.makeCuboidShape(0.0, 4.0, 0.0, 16.0, 12.0, 11.0),
            弟l.WEST,
            Лм.makeCuboidShape(5.0, 4.0, 0.0, 16.0, 12.0, 16.0),
            弟l.EAST,
            Лм.makeCuboidShape(0.0, 4.0, 0.0, 11.0, 12.0, 16.0)
         )
      );
   }

   protected еЭ(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(FACING, 弟l.NORTH)).with(WATERLOGGED, Boolean.valueOf(true)));
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      йщ var2 = super.getStateForPlacement(var1);
      Вг var3 = var1.getWorld();
      цМ var4 = var1.getPos();
      弟l[] var5 = var1.getNearestLookingDirections();

      for (弟l var9 : var5) {
         if (var9.getAxis().isHorizontal()) {
            var2 = (йщ)var2.with(FACING, var9.getOpposite());
            if (var2.isValidPosition(var3, var4)) {
               return var2;
            }
         }
      }

      return null;
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(FACING, WATERLOGGED);
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return var1.rotate(var2.toRotation((弟l)var1.get(FACING)));
   }
}
