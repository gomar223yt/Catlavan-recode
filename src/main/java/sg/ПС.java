package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.util.Map;

public class ПС extends ыю implements Ж弟, 4ь, 6ь, Оз, 4l {
   static ОП FACING;
   static ъо WATERLOGGED;
   static Map SHAPES;
   4ч stateContainer;

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      return var2.getBlockState(var3.offset(((弟l)var1.get(FACING)).getOpposite())).getMaterial().isSolid();
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      йщ var2 = this.getDefaultState();
      Сй var3 = var1.getWorld().getFluidState(var1.getPos());
      Вг var4 = var1.getWorld();
      цМ var5 = var1.getPos();
      弟l[] var6 = var1.getNearestLookingDirections();

      for (弟l var10 : var6) {
         if (var10.getAxis().isHorizontal()) {
            弟l var11 = var10.getOpposite();
            var2 = (йщ)var2.with(FACING, var11);
            if (var2.isValidPosition(var4, var5)) {
               return (йщ)var2.with(WATERLOGGED, Boolean.valueOf(var3.getFluid() == яЙ.WATER));
            }
         }
      }

      return null;
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return var1.rotate(var2.toRotation((弟l)var1.get(FACING)));
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(FACING, WATERLOGGED);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return (9Ы)SHAPES.get(var1.get(FACING));
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return var2.getOpposite() == var1.get(FACING) && !var1.isValidPosition(var4, var5)
         ? Рщ.AIR.getDefaultState()
         : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   public static void ОК() {
      FACING = рЬ.HORIZONTAL_FACING;
      SHAPES = Maps.newEnumMap(
         ImmutableMap.of(
            弟l.NORTH,
            Лм.makeCuboidShape(0.0, 4.5, 14.0, 16.0, 12.5, 16.0),
            弟l.SOUTH,
            Лм.makeCuboidShape(0.0, 4.5, 0.0, 16.0, 12.5, 2.0),
            弟l.EAST,
            Лм.makeCuboidShape(0.0, 4.5, 0.0, 2.0, 12.5, 16.0),
            弟l.WEST,
            Лм.makeCuboidShape(14.0, 4.5, 0.0, 16.0, 12.5, 16.0)
         )
      );
   }

   @Override
   public String getTranslationKey() {
      return this.asItem().getTranslationKey();
   }

   public ПС(щя$ф var1, ЗЪ var2) {
      super(var1, var2);
      this.setDefaultState((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(FACING, 弟l.NORTH)).with(WATERLOGGED, Boolean.valueOf(false)));
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(FACING, var2.rotate((弟l)var1.get(FACING)));
   }
}
