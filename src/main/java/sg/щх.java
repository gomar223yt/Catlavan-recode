package sg;

import java.util.Map;

public class щх extends Лм implements Ж弟 {
   Map FACING_TO_PROPERTY_MAP;
   static ъо NORTH;
   static ъо SOUTH;
   static ъо EAST;
   static ъо WEST;
   static ъо UP;
   static ъо DOWN;
   4ч stateContainer;

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return var3.isIn(this)
         ? (йщ)var1.with((ЩФ)FACING_TO_PROPERTY_MAP.get(var2), Boolean.valueOf(false))
         : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return (йщ)((йщ)((йщ)((йщ)((йщ)((йщ)var1.with((ЩФ)FACING_TO_PROPERTY_MAP.get(var2.mirror(弟l.NORTH)), (Boolean)var1.get(NORTH)))
                     .with((ЩФ)FACING_TO_PROPERTY_MAP.get(var2.mirror(弟l.SOUTH)), (Boolean)var1.get(SOUTH)))
                  .with((ЩФ)FACING_TO_PROPERTY_MAP.get(var2.mirror(弟l.EAST)), (Boolean)var1.get(EAST)))
               .with((ЩФ)FACING_TO_PROPERTY_MAP.get(var2.mirror(弟l.WEST)), (Boolean)var1.get(WEST)))
            .with((ЩФ)FACING_TO_PROPERTY_MAP.get(var2.mirror(弟l.UP)), (Boolean)var1.get(UP)))
         .with((ЩФ)FACING_TO_PROPERTY_MAP.get(var2.mirror(弟l.DOWN)), (Boolean)var1.get(DOWN));
   }

   public щх(щя$ф var1) {
      super(var1);
      this.setDefaultState(
         (йщ)((йщ)((йщ)((йщ)((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(NORTH, Boolean.valueOf(true))).with(EAST, Boolean.valueOf(true)))
                     .with(SOUTH, Boolean.valueOf(true)))
                  .with(WEST, Boolean.valueOf(true)))
               .with(UP, Boolean.valueOf(true)))
            .with(DOWN, Boolean.valueOf(true))
      );
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(UP, DOWN, NORTH, EAST, SOUTH, WEST);
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)((йщ)((йщ)((йщ)((йщ)((йщ)var1.with((ЩФ)FACING_TO_PROPERTY_MAP.get(var2.rotate(弟l.NORTH)), (Boolean)var1.get(NORTH)))
                     .with((ЩФ)FACING_TO_PROPERTY_MAP.get(var2.rotate(弟l.SOUTH)), (Boolean)var1.get(SOUTH)))
                  .with((ЩФ)FACING_TO_PROPERTY_MAP.get(var2.rotate(弟l.EAST)), (Boolean)var1.get(EAST)))
               .with((ЩФ)FACING_TO_PROPERTY_MAP.get(var2.rotate(弟l.WEST)), (Boolean)var1.get(WEST)))
            .with((ЩФ)FACING_TO_PROPERTY_MAP.get(var2.rotate(弟l.UP)), (Boolean)var1.get(UP)))
         .with((ЩФ)FACING_TO_PROPERTY_MAP.get(var2.rotate(弟l.DOWN)), (Boolean)var1.get(DOWN));
   }

   public static void бТ6() {
      NORTH = пЩ.NORTH;
      EAST = пЩ.EAST;
      SOUTH = пЩ.SOUTH;
      WEST = пЩ.WEST;
      UP = пЩ.UP;
      DOWN = пЩ.DOWN;
      FACING_TO_PROPERTY_MAP = пЩ.FACING_TO_PROPERTY_MAP;
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      Вг var2 = var1.getWorld();
      цМ var3 = var1.getPos();
      return (йщ)((йщ)((йщ)((йщ)((йщ)((йщ)this.getDefaultState().with(DOWN, Boolean.valueOf(this != var2.getBlockState(var3.down()).getBlock())))
                     .with(UP, Boolean.valueOf(this != var2.getBlockState(var3.up()).getBlock())))
                  .with(NORTH, Boolean.valueOf(this != var2.getBlockState(var3.north()).getBlock())))
               .with(EAST, Boolean.valueOf(this != var2.getBlockState(var3.east()).getBlock())))
            .with(SOUTH, Boolean.valueOf(this != var2.getBlockState(var3.south()).getBlock())))
         .with(WEST, Boolean.valueOf(this != var2.getBlockState(var3.west()).getBlock()));
   }
}
