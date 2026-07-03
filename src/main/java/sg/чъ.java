package sg;

import java.util.Map;
import java.util.Random;

public class чъ extends пЩ implements Ж弟 {
   static ъо DOWN;
   static ъо UP;
   static ъо NORTH;
   static ъо EAST;
   static ъо SOUTH;
   static ъо WEST;
   4ч stateContainer;
   Map FACING_TO_PROPERTY_MAP;

   public йщ makeConnections(O0 var1, цМ var2) {
      Лм var3 = var1.getBlockState(var2.down()).getBlock();
      Лм var4 = var1.getBlockState(var2.up()).getBlock();
      Лм var5 = var1.getBlockState(var2.north()).getBlock();
      Лм var6 = var1.getBlockState(var2.east()).getBlock();
      Лм var7 = var1.getBlockState(var2.south()).getBlock();
      Лм var8 = var1.getBlockState(var2.west()).getBlock();
      return (йщ)((йщ)((йщ)((йщ)((йщ)((йщ)this.getDefaultState().with(DOWN, Boolean.valueOf(var3 == this || var3 == Рщ.CHORUS_FLOWER || var3 == Рщ.END_STONE)))
                     .with(UP, Boolean.valueOf(var4 == this || var4 == Рщ.CHORUS_FLOWER)))
                  .with(NORTH, Boolean.valueOf(var5 == this || var5 == Рщ.CHORUS_FLOWER)))
               .with(EAST, Boolean.valueOf(var6 == this || var6 == Рщ.CHORUS_FLOWER)))
            .with(SOUTH, Boolean.valueOf(var7 == this || var7 == Рщ.CHORUS_FLOWER)))
         .with(WEST, Boolean.valueOf(var8 == this || var8 == Рщ.CHORUS_FLOWER));
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return this.makeConnections(var1.getWorld(), var1.getPos());
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(NORTH, EAST, SOUTH, WEST, UP, DOWN);
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      if (!var1.isValidPosition(var2, var3)) {
         var2.destroyBlock(var3, true);
      }
   }

   protected чъ(щя$ф var1) {
      super(0.3125F, var1);
      this.setDefaultState(
         (йщ)((йщ)((йщ)((йщ)((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(NORTH, Boolean.valueOf(false))).with(EAST, Boolean.valueOf(false)))
                     .with(SOUTH, Boolean.valueOf(false)))
                  .with(WEST, Boolean.valueOf(false)))
               .with(UP, Boolean.valueOf(false)))
            .with(DOWN, Boolean.valueOf(false))
      );
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if (!var1.isValidPosition(var4, var5)) {
         var4.getPendingBlockTicks().scheduleTick(var5, this, 1);
         return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
      } else {
         boolean var7 = var3.getBlock() == this || var3.isIn(Рщ.CHORUS_FLOWER) || var2 == 弟l.DOWN && var3.isIn(Рщ.END_STONE);
         return (йщ)var1.with((ЩФ)FACING_TO_PROPERTY_MAP.get(var2), Boolean.valueOf(var7));
      }
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      йщ var4 = var2.getBlockState(var3.down());
      boolean var5 = !var2.getBlockState(var3.up()).isAir() && !var4.isAir();

      for (弟l var7 : 弟l$Б.HORIZONTAL) {
         цМ var8 = var3.offset(var7);
         Лм var9 = var2.getBlockState(var8).getBlock();
         if (var9 == this) {
            if (var5) {
               return false;
            }

            Лм var10 = var2.getBlockState(var8.down()).getBlock();
            if (var10 == this || var10 == Рщ.END_STONE) {
               return true;
            }
         }
      }

      Лм var11 = var4.getBlock();
      return var11 == this || var11 == Рщ.END_STONE;
   }
}
