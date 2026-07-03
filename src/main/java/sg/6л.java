package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.util.Map;

public class 6л extends щи implements Ж弟, 4ь {
   static ОП HORIZONTAL_FACING;
   static Map BANNER_SHAPES;
   4ч stateContainer;

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(HORIZONTAL_FACING);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return (9Ы)BANNER_SHAPES.get(var1.get(HORIZONTAL_FACING));
   }

   @Override
   public String getTranslationKey() {
      return this.asItem().getTranslationKey();
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(HORIZONTAL_FACING, var2.rotate((弟l)var1.get(HORIZONTAL_FACING)));
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return var2 == ((弟l)var1.get(HORIZONTAL_FACING)).getOpposite() && !var1.isValidPosition(var4, var5)
         ? Рщ.AIR.getDefaultState()
         : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   public _л/* $VF was: 6л*/(лЗ var1, щя$ф var2) {
      super(var1, var2);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(HORIZONTAL_FACING, 弟l.NORTH));
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      return var2.getBlockState(var3.offset(((弟l)var1.get(HORIZONTAL_FACING)).getOpposite())).getMaterial().isSolid();
   }

   public static void Го() {
      HORIZONTAL_FACING = рЬ.HORIZONTAL_FACING;
      BANNER_SHAPES = Maps.newEnumMap(
         ImmutableMap.of(
            弟l.NORTH,
            Лм.makeCuboidShape(0.0, 0.0, 14.0, 16.0, 12.5, 16.0),
            弟l.SOUTH,
            Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 12.5, 2.0),
            弟l.WEST,
            Лм.makeCuboidShape(14.0, 0.0, 0.0, 16.0, 12.5, 16.0),
            弟l.EAST,
            Лм.makeCuboidShape(0.0, 0.0, 0.0, 2.0, 12.5, 16.0)
         )
      );
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return var1.rotate(var2.toRotation((弟l)var1.get(HORIZONTAL_FACING)));
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      йщ var2 = this.getDefaultState();
      Вг var3 = var1.getWorld();
      цМ var4 = var1.getPos();
      弟l[] var5 = var1.getNearestLookingDirections();

      for (弟l var9 : var5) {
         if (var9.getAxis().isHorizontal()) {
            弟l var10 = var9.getOpposite();
            var2 = (йщ)var2.with(HORIZONTAL_FACING, var10);
            if (var2.isValidPosition(var3, var4)) {
               return var2;
            }
         }
      }

      return null;
   }
}
