package sg;

import com.google.common.base.MoreObjects;
import java.util.Random;

public class жК extends Лм implements Ж弟 {
   static ъо POWERED;
   static ъо ATTACHED;
   static ОП FACING;
   static 9Ы HOOK_EAST_AABB;
   static 9Ы HOOK_WEST_AABB;
   static 9Ы HOOK_SOUTH_AABB;
   static 9Ы HOOK_NORTH_AABB;
   4ч stateContainer;

   private void notifyNeighbors(Вг var1, цМ var2, 弟l var3) {
      var1.notifyNeighborsOfStateChange(var2, this);
      var1.notifyNeighborsOfStateChange(var2.offset(var3.getOpposite()), this);
   }

   private void playSound(Вг var1, цМ var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      if (var4 && !var6) {
         var1.playSound((М3)null, var2, фы.BLOCK_TRIPWIRE_CLICK_ON, А衣.BLOCKS, 0.4F, 0.6F);
      } else if (!var4 && var6) {
         var1.playSound((М3)null, var2, фы.BLOCK_TRIPWIRE_CLICK_OFF, А衣.BLOCKS, 0.4F, 0.5F);
      } else if (var3 && !var5) {
         var1.playSound((М3)null, var2, фы.BLOCK_TRIPWIRE_ATTACH, А衣.BLOCKS, 0.4F, 0.7F);
      } else if (!var3 && var5) {
         var1.playSound((М3)null, var2, фы.BLOCK_TRIPWIRE_DETACH, А衣.BLOCKS, 0.4F, 1.2F / (var1.rand.nextFloat() * 0.2F + 0.9F));
      }
   }

   @Override
   public boolean canProvidePower(йщ var1) {
      return true;
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      йщ var2 = (йщ)((йщ)this.getDefaultState().with(POWERED, Boolean.valueOf(false))).with(ATTACHED, Boolean.valueOf(false));
      Вг var3 = var1.getWorld();
      цМ var4 = var1.getPos();
      弟l[] var5 = var1.getNearestLookingDirections();

      for (弟l var9 : var5) {
         if (var9.getAxis().isHorizontal()) {
            弟l var10 = var9.getOpposite();
            var2 = (йщ)var2.with(FACING, var10);
            if (var2.isValidPosition(var3, var4)) {
               return var2;
            }
         }
      }

      return null;
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      switch (щЭ.$SwitchMap$net$minecraft$util$Direction[((弟l)var1.get(FACING)).ordinal()]) {
         case 1:
         default:
            return HOOK_EAST_AABB;
         case 2:
            return HOOK_WEST_AABB;
         case 3:
            return HOOK_SOUTH_AABB;
         case 4:
            return HOOK_NORTH_AABB;
      }
   }

   @Override
   public void onBlockPlacedBy(Вг var1, цМ var2, йщ var3, ск var4, мЕ var5) {
      this.calculateState(var1, var2, var3, false, false, -1, (йщ)null);
   }

   @Override
   public int getStrongPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      if (!(Boolean)var1.get(POWERED)) {
         return 0;
      } else {
         return var1.get(FACING) == var4 ? 15 : 0;
      }
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(FACING, var2.rotate((弟l)var1.get(FACING)));
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return var2.getOpposite() == var1.get(FACING) && !var1.isValidPosition(var4, var5)
         ? Рщ.AIR.getDefaultState()
         : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public int getWeakPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return var1.get(POWERED) ? 15 : 0;
   }

   public static void Цы() {
      FACING = рЬ.HORIZONTAL_FACING;
      POWERED = Бм.POWERED;
      ATTACHED = Бм.ATTACHED;
      HOOK_NORTH_AABB = Лм.makeCuboidShape(5.0, 0.0, 10.0, 11.0, 10.0, 16.0);
      HOOK_SOUTH_AABB = Лм.makeCuboidShape(5.0, 0.0, 0.0, 11.0, 10.0, 6.0);
      HOOK_WEST_AABB = Лм.makeCuboidShape(10.0, 0.0, 5.0, 16.0, 10.0, 11.0);
      HOOK_EAST_AABB = Лм.makeCuboidShape(0.0, 0.0, 5.0, 6.0, 10.0, 11.0);
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(FACING, POWERED, ATTACHED);
   }

   public void calculateState(Вг var1, цМ var2, йщ var3, boolean var4, boolean var5, int var6, йщ var7) {
      弟l var8 = (弟l)var3.get(FACING);
      boolean var9 = (Boolean)var3.get(ATTACHED);
      boolean var10 = (Boolean)var3.get(POWERED);
      boolean var11 = !var4;
      boolean var12 = false;
      int var13 = 0;
      йщ[] var14 = new йщ[42];

      for (int var15 = 1; var15 < 42; var15++) {
         цМ var16 = var2.offset(var8, var15);
         йщ var17 = var1.getBlockState(var16);
         if (var17.isIn(Рщ.TRIPWIRE_HOOK)) {
            if (var17.get(FACING) == var8.getOpposite()) {
               var13 = var15;
            }
            break;
         }

         if (!var17.isIn(Рщ.TRIPWIRE) && var15 != var6) {
            var14[var15] = null;
            var11 = false;
         } else {
            if (var15 == var6) {
               var17 = (йщ)MoreObjects.firstNonNull(var7, var17);
            }

            boolean var18 = !(Boolean)var17.get(РГ.DISARMED);
            boolean var19 = (Boolean)var17.get(РГ.POWERED);
            var12 |= var18 && var19;
            var14[var15] = var17;
            if (var15 == var6) {
               var1.getPendingBlockTicks().scheduleTick(var2, this, 10);
               var11 &= var18;
            }
         }
      }

      var11 &= var13 > 1;
      var12 &= var11;
      йщ var22 = (йщ)((йщ)this.getDefaultState().with(ATTACHED, Boolean.valueOf(var11))).with(POWERED, Boolean.valueOf(var12));
      if (var13 > 0) {
         цМ var23 = var2.offset(var8, var13);
         弟l var25 = var8.getOpposite();
         var1.setBlockState(var23, (йщ)var22.with(FACING, var25), 3);
         this.notifyNeighbors(var1, var23, var25);
         this.playSound(var1, var23, var11, var12, var9, var10);
      }

      this.playSound(var1, var2, var11, var12, var9, var10);
      if (!var4) {
         var1.setBlockState(var2, (йщ)var22.with(FACING, var8), 3);
         if (var5) {
            this.notifyNeighbors(var1, var2, var8);
         }
      }

      if (var9 != var11) {
         for (int var24 = 1; var24 < var13; var24++) {
            цМ var26 = var2.offset(var8, var24);
            йщ var27 = var14[var24];
            if (var27 != null) {
               var1.setBlockState(var26, (йщ)var27.with(ATTACHED, Boolean.valueOf(var11)), 3);
               if (!var1.getBlockState(var26).isAir()) {
               }
            }
         }
      }
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return var1.rotate(var2.toRotation((弟l)var1.get(FACING)));
   }

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      this.calculateState(var2, var3, var1, false, true, -1, (йщ)null);
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      弟l var4 = (弟l)var1.get(FACING);
      цМ var5 = var3.offset(var4.getOpposite());
      йщ var6 = var2.getBlockState(var5);
      return var4.getAxis().isHorizontal() && var6.isSolidSide(var2, var5, var4);
   }

   @Override
   public void onReplaced(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var5 && !var1.isIn(var4.getBlock())) {
         boolean var6 = (Boolean)var1.get(ATTACHED);
         boolean var7 = (Boolean)var1.get(POWERED);
         if (var6 || var7) {
            this.calculateState(var2, var3, var1, true, false, -1, (йщ)null);
         }

         if (var7) {
            var2.notifyNeighborsOfStateChange(var3, this);
            var2.notifyNeighborsOfStateChange(var3.offset(((弟l)var1.get(FACING)).getOpposite()), this);
         }

         super.onReplaced(var1, var2, var3, var4, var5);
      }
   }

   public жК(щя$ф var1) {
      super(var1);
      this.setDefaultState(
         (йщ)((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(FACING, 弟l.NORTH)).with(POWERED, Boolean.valueOf(false)))
            .with(ATTACHED, Boolean.valueOf(false))
      );
   }
}
