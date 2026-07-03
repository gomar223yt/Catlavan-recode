package sg;

public class Г4 extends рЬ implements Ж弟 {
   ЦА FACE;
   ОП HORIZONTAL_FACING;

   @Override
   public йщ getStateForPlacement(Рм var1) {
      for (弟l var5 : var1.getNearestLookingDirections()) {
         йщ var6;
         if (var5.getAxis() == 弟l$ы.Y) {
            var6 = (йщ)((йщ)this.getDefaultState().with(FACE, var5 == 弟l.UP ? фл.CEILING : фл.FLOOR))
               .with(HORIZONTAL_FACING, var1.getPlacementHorizontalFacing());
         } else {
            var6 = (йщ)((йщ)this.getDefaultState().with(FACE, фл.WALL)).with(HORIZONTAL_FACING, var5.getOpposite());
         }

         if (var6.isValidPosition(var1.getWorld(), var1.getPos())) {
            return var6;
         }
      }

      return null;
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return getFacing(var1).getOpposite() == var2 && !var1.isValidPosition(var4, var5)
         ? Рщ.AIR.getDefaultState()
         : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   protected Г4(щя$ф var1) {
      super(var1);
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      return isSideSolidForDirection(var2, var3, getFacing(var1).getOpposite());
   }

   public static boolean isSideSolidForDirection(да var0, цМ var1, 弟l var2) {
      цМ var3 = var1.offset(var2);
      return var0.getBlockState(var3).isSolidSide(var0, var3, var2.getOpposite());
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected static 弟l getFacing(йщ var0) {
      switch (рп.$SwitchMap$net$minecraft$state$properties$AttachFace[((фл)var0.get(FACE)).ordinal()]) {
         case 1:
            return 弟l.DOWN;
         case 2:
            return 弟l.UP;
         default:
            return (弟l)var0.get(HORIZONTAL_FACING);
      }
   }

   public static void Эю() {
      FACE = Бм.FACE;
   }
}
