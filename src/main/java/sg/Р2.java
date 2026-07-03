package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.util.Map;

public class Р2 extends Дс implements Ж弟, 4ь, Ъ0 {
   static ОП FACING;
   static Map SHAPES;
   4ч stateContainer;

   @Override
   public йщ getStateForPlacement(Рм var1) {
      йщ var2 = this.getDefaultState();
      Вг var3 = var1.getWorld();
      цМ var4 = var1.getPos();
      弟l[] var5 = var1.getNearestLookingDirections();

      for (弟l var9 : var5) {
         if (var9.getAxis().isHorizontal()) {
            弟l var10 = var9.getOpposite();
            var2 = (йщ)var2.with(FACING, var10);
            if (!var3.getBlockState(var4.offset(var9)).isReplaceable(var1)) {
               return var2;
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
      var1.add(FACING);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return (9Ы)SHAPES.get(var1.get(FACING));
   }

   public static void фиИ() {
      FACING = рЬ.HORIZONTAL_FACING;
      SHAPES = Maps.newEnumMap(
         ImmutableMap.of(
            弟l.NORTH,
            Лм.makeCuboidShape(4.0, 4.0, 8.0, 12.0, 12.0, 16.0),
            弟l.SOUTH,
            Лм.makeCuboidShape(4.0, 4.0, 0.0, 12.0, 12.0, 8.0),
            弟l.EAST,
            Лм.makeCuboidShape(0.0, 4.0, 4.0, 8.0, 12.0, 12.0),
            弟l.WEST,
            Лм.makeCuboidShape(8.0, 4.0, 4.0, 16.0, 12.0, 12.0)
         )
      );
   }

   @Override
   public String getTranslationKey() {
      return this.asItem().getTranslationKey();
   }

   protected Р2(Iа var1, щя$ф var2) {
      super(var1, var2);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(FACING, 弟l.NORTH));
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(FACING, var2.rotate((弟l)var1.get(FACING)));
   }
}
