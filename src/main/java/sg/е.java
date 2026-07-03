package sg;

import java.util.Random;

public class е extends Г4 implements Ж弟 {
   static ъо POWERED;
   static 9Ы LEVER_NORTH_AABB;
   static 9Ы LEVER_SOUTH_AABB;
   static 9Ы LEVER_WEST_AABB;
   static 9Ы LEVER_EAST_AABB;
   static 9Ы FLOOR_Z_SHAPE;
   static 9Ы FLOOR_X_SHAPE;
   static 9Ы CEILING_Z_SHAPE;
   static 9Ы CEILING_X_SHAPE;
   4ч stateContainer;
   static ОП HORIZONTAL_FACING;
   static ЦА FACE;

   public static void Ы8() {
      POWERED = Бм.POWERED;
      LEVER_NORTH_AABB = Лм.makeCuboidShape(5.0, 4.0, 10.0, 11.0, 12.0, 16.0);
      LEVER_SOUTH_AABB = Лм.makeCuboidShape(5.0, 4.0, 0.0, 11.0, 12.0, 6.0);
      LEVER_WEST_AABB = Лм.makeCuboidShape(10.0, 4.0, 5.0, 16.0, 12.0, 11.0);
      LEVER_EAST_AABB = Лм.makeCuboidShape(0.0, 4.0, 5.0, 6.0, 12.0, 11.0);
      FLOOR_Z_SHAPE = Лм.makeCuboidShape(5.0, 0.0, 4.0, 11.0, 6.0, 12.0);
      FLOOR_X_SHAPE = Лм.makeCuboidShape(4.0, 0.0, 5.0, 12.0, 6.0, 11.0);
      CEILING_Z_SHAPE = Лм.makeCuboidShape(5.0, 10.0, 4.0, 11.0, 16.0, 12.0);
      CEILING_X_SHAPE = Лм.makeCuboidShape(4.0, 10.0, 5.0, 12.0, 16.0, 11.0);
   }

   @Override
   public void onReplaced(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var5 && !var1.isIn(var4.getBlock())) {
         if ((Boolean)var1.get(POWERED)) {
            this.updateNeighbors(var1, var2, var3);
         }

         super.onReplaced(var1, var2, var3, var4, var5);
      }
   }

   private void updateNeighbors(йщ var1, Вг var2, цМ var3) {
      var2.notifyNeighborsOfStateChange(var3, this);
      var2.notifyNeighborsOfStateChange(var3.offset(getFacing(var1).getOpposite()), this);
   }

   protected е(щя$ф var1) {
      super(var1);
      this.setDefaultState(
         (йщ)((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(HORIZONTAL_FACING, 弟l.NORTH)).with(POWERED, Boolean.valueOf(false))).with(FACE, фл.WALL)
      );
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(FACE, HORIZONTAL_FACING, POWERED);
   }

   @Override
   public void animateTick(йщ var1, Вг var2, цМ var3, Random var4) {
      if ((Boolean)var1.get(POWERED) && var4.nextFloat() < 0.25F) {
         addParticles(var1, var2, var3, 0.5F);
      }
   }

   @Override
   public int getStrongPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return var1.get(POWERED) && getFacing(var1) == var4 ? 15 : 0;
   }

   private static void addParticles(йщ var0, 西Б var1, цМ var2, float var3) {
      弟l var4 = ((弟l)var0.get(HORIZONTAL_FACING)).getOpposite();
      弟l var5 = getFacing(var0).getOpposite();
      double var6 = (double)var2.getX() + 0.5 + 0.1 * (double)var4.getXOffset() + 0.2 * (double)var5.getXOffset();
      double var8 = (double)var2.getY() + 0.5 + 0.1 * (double)var4.getYOffset() + 0.2 * (double)var5.getYOffset();
      double var10 = (double)var2.getZ() + 0.5 + 0.1 * (double)var4.getZOffset() + 0.2 * (double)var5.getZOffset();
      var1.addParticle(new ПЭ(1.0F, 0.0F, 0.0F, var3), var6, var8, var10, 0.0, 0.0, 0.0);
   }

   public йщ setPowered(йщ var1, Вг var2, цМ var3) {
      var1 = (йщ)var1.func_235896_a_(POWERED);
      var2.setBlockState(var3, var1, 3);
      this.updateNeighbors(var1, var2, var3);
      return var1;
   }

   @Override
   public int getWeakPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return var1.get(POWERED) ? 15 : 0;
   }

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      if (var2.isRemote) {
         йщ var9 = (йщ)var1.func_235896_a_(POWERED);
         if ((Boolean)var9.get(POWERED)) {
            addParticles(var9, var2, var3, 1.0F);
         }

         return _8.SUCCESS;
      } else {
         йщ var7 = this.setPowered(var1, var2, var3);
         float var8 = var7.get(POWERED) ? 0.6F : 0.5F;
         var2.playSound((М3)null, var3, фы.BLOCK_LEVER_CLICK, А衣.BLOCKS, 0.3F, var8);
         return _8.CONSUME;
      }
   }

   @Override
   public boolean canProvidePower(йщ var1) {
      return true;
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      switch (Дф.$SwitchMap$net$minecraft$state$properties$AttachFace[((фл)var1.get(FACE)).ordinal()]) {
         case 1:
            switch (Дф.$SwitchMap$net$minecraft$util$Direction$Axis[((弟l)var1.get(HORIZONTAL_FACING)).getAxis().ordinal()]) {
               case 1:
                  return FLOOR_X_SHAPE;
               case 2:
               default:
                  return FLOOR_Z_SHAPE;
            }
         case 2:
            switch (Дф.$SwitchMap$net$minecraft$util$Direction[((弟l)var1.get(HORIZONTAL_FACING)).ordinal()]) {
               case 1:
                  return LEVER_EAST_AABB;
               case 2:
                  return LEVER_WEST_AABB;
               case 3:
                  return LEVER_SOUTH_AABB;
               case 4:
               default:
                  return LEVER_NORTH_AABB;
            }
         case 3:
         default:
            switch (Дф.$SwitchMap$net$minecraft$util$Direction$Axis[((弟l)var1.get(HORIZONTAL_FACING)).getAxis().ordinal()]) {
               case 1:
                  return CEILING_X_SHAPE;
               case 2:
               default:
                  return CEILING_Z_SHAPE;
            }
      }
   }
}
