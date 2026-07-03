package sg;

import com.google.common.collect.Maps;
import java.util.Map;

public class 弟8 extends щи implements Ж弟, 4ь {
   static тФ ROTATION;
   4ч stateContainer;
   static Map BANNERS_BY_COLOR;
   static 9Ы SHAPE;

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(ROTATION);
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return (йщ)this.getDefaultState().with(ROTATION, Integer.valueOf(УХ.floor((double)((180.0F + var1.getPlacementYaw()) * 16.0F / 360.0F) + 0.5) & 15));
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return var2 == 弟l.DOWN && !var1.isValidPosition(var4, var5) ? Рщ.AIR.getDefaultState() : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   public 弟8(лЗ var1, щя$ф var2) {
      super(var1, var2);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(ROTATION, Integer.valueOf(0)));
      BANNERS_BY_COLOR.put(var1, this);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return (йщ)var1.with(ROTATION, Integer.valueOf(var2.mirrorRotation((Integer)var1.get(ROTATION), 16)));
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(ROTATION, Integer.valueOf(var2.rotate((Integer)var1.get(ROTATION), 16)));
   }

   public static void _М() {
      ROTATION = Бм.ROTATION_0_15;
      BANNERS_BY_COLOR = Maps.newHashMap();
      SHAPE = Лм.makeCuboidShape(4.0, 0.0, 4.0, 12.0, 16.0, 12.0);
   }

   public static Лм forColor(лЗ var0) {
      return BANNERS_BY_COLOR.getOrDefault(var0, Рщ.WHITE_BANNER);
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      return var2.getBlockState(var3.down()).getMaterial().isSolid();
   }
}
