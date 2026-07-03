package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Random;

public class 5В extends 3Д implements Ж弟 {
   static ОП HORIZONTAL_FACING;
   static Map SHAPES;
   Х5 particleData;
   4ч stateContainer;

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return var2.getOpposite() == var1.get(HORIZONTAL_FACING) && !var1.isValidPosition(var4, var5) ? Рщ.AIR.getDefaultState() : var1;
   }

   @Override
   public String getTranslationKey() {
      return this.asItem().getTranslationKey();
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      弟l var4 = (弟l)var1.get(HORIZONTAL_FACING);
      цМ var5 = var3.offset(var4.getOpposite());
      йщ var6 = var2.getBlockState(var5);
      return var6.isSolidSide(var2, var5, var4);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return getShapeForState(var1);
   }

   public static 9Ы getShapeForState(йщ var0) {
      return (9Ы)SHAPES.get(var0.get(HORIZONTAL_FACING));
   }

   @Override
   public void animateTick(йщ var1, Вг var2, цМ var3, Random var4) {
      弟l var5 = (弟l)var1.get(HORIZONTAL_FACING);
      double var6 = (double)var3.getX() + 0.5;
      double var8 = (double)var3.getY() + 0.7;
      double var10 = (double)var3.getZ() + 0.5;
      double var12 = 0.22;
      double var14 = 0.27;
      弟l var16 = var5.getOpposite();
      var2.addParticle(ъН.SMOKE, var6 + 0.27 * (double)var16.getXOffset(), var8 + 0.22, var10 + 0.27 * (double)var16.getZOffset(), 0.0, 0.0, 0.0);
      var2.addParticle(this.particleData, var6 + 0.27 * (double)var16.getXOffset(), var8 + 0.22, var10 + 0.27 * (double)var16.getZOffset(), 0.0, 0.0, 0.0);
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(HORIZONTAL_FACING);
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

   public static void _弟/* $VF was: 8弟*/() {
      HORIZONTAL_FACING = рЬ.HORIZONTAL_FACING;
      SHAPES = Maps.newEnumMap(
         ImmutableMap.of(
            弟l.NORTH,
            Лм.makeCuboidShape(5.5, 3.0, 11.0, 10.5, 13.0, 16.0),
            弟l.SOUTH,
            Лм.makeCuboidShape(5.5, 3.0, 0.0, 10.5, 13.0, 5.0),
            弟l.WEST,
            Лм.makeCuboidShape(11.0, 3.0, 5.5, 16.0, 13.0, 10.5),
            弟l.EAST,
            Лм.makeCuboidShape(0.0, 3.0, 5.5, 5.0, 13.0, 10.5)
         )
      );
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(HORIZONTAL_FACING, var2.rotate((弟l)var1.get(HORIZONTAL_FACING)));
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return var1.rotate(var2.toRotation((弟l)var1.get(HORIZONTAL_FACING)));
   }

   protected _В/* $VF was: 5В*/(щя$ф var1, Х5 var2) {
      super(var1, var2);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(HORIZONTAL_FACING, 弟l.NORTH));
   }
}
