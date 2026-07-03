package sg;

import java.util.Random;

public class тл extends Лм implements Ж弟 {
   4ч stateContainer;
   static ЦА AXIS;
   static 9Ы Z_AABB;
   static 9Ы X_AABB;

   @Override
   public void animateTick(йщ var1, Вг var2, цМ var3, Random var4) {
      if (var4.nextInt(100) == 0) {
         var2.playSound(
            (double)var3.getX() + 0.5,
            (double)var3.getY() + 0.5,
            (double)var3.getZ() + 0.5,
            фы.BLOCK_PORTAL_AMBIENT,
            А衣.BLOCKS,
            0.5F,
            var4.nextFloat() * 0.4F + 0.8F,
            false
         );
      }

      for (int var5 = 0; var5 < 4; var5++) {
         double var6 = (double)var3.getX() + var4.nextDouble();
         double var8 = (double)var3.getY() + var4.nextDouble();
         double var10 = (double)var3.getZ() + var4.nextDouble();
         double var12 = ((double)var4.nextFloat() - 0.5) * 0.5;
         double var14 = ((double)var4.nextFloat() - 0.5) * 0.5;
         double var16 = ((double)var4.nextFloat() - 0.5) * 0.5;
         int var18 = var4.nextInt(2) * 2 - 1;
         if (!var2.getBlockState(var3.west()).isIn(this) && !var2.getBlockState(var3.east()).isIn(this)) {
            var6 = (double)var3.getX() + 0.5 + 0.25 * (double)var18;
            var12 = (double)(var4.nextFloat() * 2.0F * (float)var18);
         } else {
            var10 = (double)var3.getZ() + 0.5 + 0.25 * (double)var18;
            var16 = (double)(var4.nextFloat() * 2.0F * (float)var18);
         }

         var2.addParticle(ъН.PORTAL, var6, var8, var10, var12, var14, var16);
      }
   }

   public тл(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(AXIS, 弟l$ы.X));
   }

   @Override
   public void onEntityCollision(йщ var1, Вг var2, цМ var3, ЪЮ var4) {
      if (!var4.isPassenger() && !var4.isBeingRidden() && var4.isNonBoss()) {
         var4.setPortal(var3);
      }
   }

   @Override
   public void randomTick(йщ var1, Oм var2, цМ var3, Random var4) {
      if (var2.getDimensionType().isNatural() && var2.getGameRules().getBoolean(вЯ.DO_MOB_SPAWNING) && var4.nextInt(2000) < var2.getDifficulty().getId()) {
         while (var2.getBlockState(var3).isIn(this)) {
            var3 = var3.down();
         }

         if (var2.getBlockState(var3).canEntitySpawn(var2, var3, 1Х.ZOMBIFIED_PIGLIN)) {
            ЪЮ var5 = 1Х.ZOMBIFIED_PIGLIN.spawn(var2, (ЛЛ)null, (щЖ)null, (М3)null, var3.up(), Ар.STRUCTURE, false, false);
            if (var5 != null) {
               var5.func_242279_ag();
            }
         }
      }
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(AXIS);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      switch (БП.$SwitchMap$net$minecraft$util$Direction$Axis[((弟l$ы)var1.get(AXIS)).ordinal()]) {
         case 1:
            return Z_AABB;
         case 2:
         default:
            return X_AABB;
      }
   }

   public static void _Б/* $VF was: 2Б*/() {
      AXIS = Бм.HORIZONTAL_AXIS;
      X_AABB = Лм.makeCuboidShape(0.0, 0.0, 6.0, 16.0, 16.0, 10.0);
      Z_AABB = Лм.makeCuboidShape(6.0, 0.0, 0.0, 10.0, 16.0, 16.0);
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      switch (БП.$SwitchMap$net$minecraft$util$Rotation[var2.ordinal()]) {
         case 1:
         case 2:
            switch (БП.$SwitchMap$net$minecraft$util$Direction$Axis[((弟l$ы)var1.get(AXIS)).ordinal()]) {
               case 1:
                  return (йщ)var1.with(AXIS, 弟l$ы.X);
               case 2:
                  return (йщ)var1.with(AXIS, 弟l$ы.Z);
               default:
                  return var1;
            }
         default:
            return var1;
      }
   }

   @Override
   public мЕ getItem(O0 var1, цМ var2, йщ var3) {
      return мЕ.EMPTY;
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      弟l$ы var7 = var2.getAxis();
      弟l$ы var8 = (弟l$ы)var1.get(AXIS);
      boolean var9 = var8 != var7 && var7.isHorizontal();
      return !var9 && !var3.isIn(this) && !new 0р(var4, var5, var8).validatePortal()
         ? Рщ.AIR.getDefaultState()
         : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }
}
