package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.util.Map;

public class ф2 extends тЛ implements Ж弟 {
   7O grownFruit;
   Map SHAPES;
   static ОП FACING;
   4ч stateContainer;

   protected ф9 getSeeds() {
      if (this.grownFruit == Рщ.PUMPKIN) {
         return оТ.PUMPKIN_SEEDS;
      } else {
         return this.grownFruit == Рщ.MELON ? оТ.MELON_SEEDS : оТ.AIR;
      }
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return (9Ы)SHAPES.get(var1.get(FACING));
   }

   @Override
   public мЕ getItem(O0 var1, цМ var2, йщ var3) {
      return new мЕ(this.getSeeds());
   }

   public static void _я/* $VF was: 1я*/() {
      FACING = рЬ.HORIZONTAL_FACING;
      SHAPES = Maps.newEnumMap(
         ImmutableMap.of(
            弟l.SOUTH,
            Лм.makeCuboidShape(6.0, 0.0, 6.0, 10.0, 10.0, 16.0),
            弟l.WEST,
            Лм.makeCuboidShape(0.0, 0.0, 6.0, 10.0, 10.0, 10.0),
            弟l.NORTH,
            Лм.makeCuboidShape(6.0, 0.0, 0.0, 10.0, 10.0, 10.0),
            弟l.EAST,
            Лм.makeCuboidShape(6.0, 0.0, 6.0, 16.0, 10.0, 10.0)
         )
      );
   }

   @Override
   protected boolean isValidGround(йщ var1, O0 var2, цМ var3) {
      return var1.isIn(Рщ.FARMLAND);
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return !var3.isIn(this.grownFruit) && var2 == var1.get(FACING)
         ? (йщ)this.grownFruit.getStem().getDefaultState().with(У5.AGE, Integer.valueOf(7))
         : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   protected ф2(7O var1, щя$ф var2) {
      super(var2);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(FACING, 弟l.NORTH));
      this.grownFruit = var1;
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(FACING);
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return var1.rotate(var2.toRotation((弟l)var1.get(FACING)));
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(FACING, var2.rotate((弟l)var1.get(FACING)));
   }
}
