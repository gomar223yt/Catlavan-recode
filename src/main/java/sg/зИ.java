package sg;

import java.util.Random;

public class зИ extends ХР implements 1р {
   boolean placedMainChest;
   boolean placedHiddenChest;
   boolean placedTrap1;
   boolean placedTrap2;
   Мж MOSS_STONE_SELECTOR;
   int width;
   int depth;

   public зИ(Random var1, int var2, int var3) {
      super(1р.TEJP, var1, var2, 64, var3, 12, 10, 15);
   }

   public зИ(ЗД var1, ЛЛ var2) {
      super(1р.TEJP, var2);
      this.placedMainChest = var2.getBoolean("placedMainChest");
      this.placedHiddenChest = var2.getBoolean("placedHiddenChest");
      this.placedTrap1 = var2.getBoolean("placedTrap1");
      this.placedTrap2 = var2.getBoolean("placedTrap2");
   }

   public static void _д/* $VF was: 8д*/() {
      MOSS_STONE_SELECTOR = new Мж();
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      var1.putBoolean("placedMainChest", this.placedMainChest);
      var1.putBoolean("placedHiddenChest", this.placedHiddenChest);
      var1.putBoolean("placedTrap1", this.placedTrap1);
      var1.putBoolean("placedTrap2", this.placedTrap2);
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      if (!this.isInsideBounds(var1, var5, 0)) {
         return false;
      } else {
         this.fillWithRandomizedBlocks(var1, var5, 0, -4, 0, this.width - 1, 0, this.depth - 1, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 2, 1, 2, 9, 2, 2, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 2, 1, 12, 9, 2, 12, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 2, 1, 3, 2, 2, 11, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 9, 1, 3, 9, 2, 11, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 1, 3, 1, 10, 6, 1, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 1, 3, 13, 10, 6, 13, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 1, 3, 2, 1, 6, 12, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 10, 3, 2, 10, 6, 12, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 2, 3, 2, 9, 3, 12, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 2, 6, 2, 9, 6, 12, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 3, 7, 3, 8, 7, 11, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 4, 8, 4, 7, 8, 10, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithAir(var1, var5, 3, 1, 3, 8, 2, 11);
         this.fillWithAir(var1, var5, 4, 3, 6, 7, 3, 9);
         this.fillWithAir(var1, var5, 2, 4, 2, 9, 5, 12);
         this.fillWithAir(var1, var5, 4, 6, 5, 7, 6, 9);
         this.fillWithAir(var1, var5, 5, 7, 6, 6, 7, 8);
         this.fillWithAir(var1, var5, 5, 1, 2, 6, 2, 2);
         this.fillWithAir(var1, var5, 5, 2, 12, 6, 2, 12);
         this.fillWithAir(var1, var5, 5, 5, 1, 6, 5, 1);
         this.fillWithAir(var1, var5, 5, 5, 13, 6, 5, 13);
         this.setBlockState(var1, Рщ.AIR.getDefaultState(), 1, 5, 5, var5);
         this.setBlockState(var1, Рщ.AIR.getDefaultState(), 10, 5, 5, var5);
         this.setBlockState(var1, Рщ.AIR.getDefaultState(), 1, 5, 9, var5);
         this.setBlockState(var1, Рщ.AIR.getDefaultState(), 10, 5, 9, var5);

         for (byte var8 = 0; var8 <= 14; var8 += 14) {
            this.fillWithRandomizedBlocks(var1, var5, 2, 4, var8, 2, 5, var8, false, var4, MOSS_STONE_SELECTOR);
            this.fillWithRandomizedBlocks(var1, var5, 4, 4, var8, 4, 5, var8, false, var4, MOSS_STONE_SELECTOR);
            this.fillWithRandomizedBlocks(var1, var5, 7, 4, var8, 7, 5, var8, false, var4, MOSS_STONE_SELECTOR);
            this.fillWithRandomizedBlocks(var1, var5, 9, 4, var8, 9, 5, var8, false, var4, MOSS_STONE_SELECTOR);
         }

         this.fillWithRandomizedBlocks(var1, var5, 5, 6, 0, 6, 6, 0, false, var4, MOSS_STONE_SELECTOR);

         for (byte var14 = 0; var14 <= 11; var14 += 11) {
            for (byte var9 = 2; var9 <= 12; var9 += 2) {
               this.fillWithRandomizedBlocks(var1, var5, var14, 4, var9, var14, 5, var9, false, var4, MOSS_STONE_SELECTOR);
            }

            this.fillWithRandomizedBlocks(var1, var5, var14, 6, 5, var14, 6, 5, false, var4, MOSS_STONE_SELECTOR);
            this.fillWithRandomizedBlocks(var1, var5, var14, 6, 9, var14, 6, 9, false, var4, MOSS_STONE_SELECTOR);
         }

         this.fillWithRandomizedBlocks(var1, var5, 2, 7, 2, 2, 9, 2, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 9, 7, 2, 9, 9, 2, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 2, 7, 12, 2, 9, 12, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 9, 7, 12, 9, 9, 12, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 4, 9, 4, 4, 9, 4, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 7, 9, 4, 7, 9, 4, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 4, 9, 10, 4, 9, 10, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 7, 9, 10, 7, 9, 10, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 5, 9, 7, 6, 9, 7, false, var4, MOSS_STONE_SELECTOR);
         йщ var15 = (йщ)Рщ.COBBLESTONE_STAIRS.getDefaultState().with(у1.FACING, 弟l.EAST);
         йщ var16 = (йщ)Рщ.COBBLESTONE_STAIRS.getDefaultState().with(у1.FACING, 弟l.WEST);
         йщ var10 = (йщ)Рщ.COBBLESTONE_STAIRS.getDefaultState().with(у1.FACING, 弟l.SOUTH);
         йщ var11 = (йщ)Рщ.COBBLESTONE_STAIRS.getDefaultState().with(у1.FACING, 弟l.NORTH);
         this.setBlockState(var1, var11, 5, 9, 6, var5);
         this.setBlockState(var1, var11, 6, 9, 6, var5);
         this.setBlockState(var1, var10, 5, 9, 8, var5);
         this.setBlockState(var1, var10, 6, 9, 8, var5);
         this.setBlockState(var1, var11, 4, 0, 0, var5);
         this.setBlockState(var1, var11, 5, 0, 0, var5);
         this.setBlockState(var1, var11, 6, 0, 0, var5);
         this.setBlockState(var1, var11, 7, 0, 0, var5);
         this.setBlockState(var1, var11, 4, 1, 8, var5);
         this.setBlockState(var1, var11, 4, 2, 9, var5);
         this.setBlockState(var1, var11, 4, 3, 10, var5);
         this.setBlockState(var1, var11, 7, 1, 8, var5);
         this.setBlockState(var1, var11, 7, 2, 9, var5);
         this.setBlockState(var1, var11, 7, 3, 10, var5);
         this.fillWithRandomizedBlocks(var1, var5, 4, 1, 9, 4, 1, 9, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 7, 1, 9, 7, 1, 9, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 4, 1, 10, 7, 2, 10, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 5, 4, 5, 6, 4, 5, false, var4, MOSS_STONE_SELECTOR);
         this.setBlockState(var1, var15, 4, 4, 5, var5);
         this.setBlockState(var1, var16, 7, 4, 5, var5);

         for (int var12 = 0; var12 < 4; var12++) {
            this.setBlockState(var1, var10, 5, 0 - var12, 6 + var12, var5);
            this.setBlockState(var1, var10, 6, 0 - var12, 6 + var12, var5);
            this.fillWithAir(var1, var5, 5, 0 - var12, 7 + var12, 6, 0 - var12, 9 + var12);
         }

         this.fillWithAir(var1, var5, 1, -3, 12, 10, -1, 13);
         this.fillWithAir(var1, var5, 1, -3, 1, 3, -1, 13);
         this.fillWithAir(var1, var5, 1, -3, 1, 9, -1, 5);

         for (byte var17 = 1; var17 <= 13; var17 += 2) {
            this.fillWithRandomizedBlocks(var1, var5, 1, -3, var17, 1, -2, var17, false, var4, MOSS_STONE_SELECTOR);
         }

         for (byte var18 = 2; var18 <= 12; var18 += 2) {
            this.fillWithRandomizedBlocks(var1, var5, 1, -1, var18, 3, -1, var18, false, var4, MOSS_STONE_SELECTOR);
         }

         this.fillWithRandomizedBlocks(var1, var5, 2, -2, 1, 5, -2, 1, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 7, -2, 1, 9, -2, 1, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 6, -3, 1, 6, -3, 1, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 6, -1, 1, 6, -1, 1, false, var4, MOSS_STONE_SELECTOR);
         this.setBlockState(
            var1, (йщ)((йщ)Рщ.TRIPWIRE_HOOK.getDefaultState().with(жК.FACING, 弟l.EAST)).with(жК.ATTACHED, Boolean.valueOf(true)), 1, -3, 8, var5
         );
         this.setBlockState(
            var1, (йщ)((йщ)Рщ.TRIPWIRE_HOOK.getDefaultState().with(жК.FACING, 弟l.WEST)).with(жК.ATTACHED, Boolean.valueOf(true)), 4, -3, 8, var5
         );
         this.setBlockState(
            var1,
            (йщ)((йщ)((йщ)Рщ.TRIPWIRE.getDefaultState().with(РГ.EAST, Boolean.valueOf(true))).with(РГ.WEST, Boolean.valueOf(true)))
               .with(РГ.ATTACHED, Boolean.valueOf(true)),
            2,
            -3,
            8,
            var5
         );
         this.setBlockState(
            var1,
            (йщ)((йщ)((йщ)Рщ.TRIPWIRE.getDefaultState().with(РГ.EAST, Boolean.valueOf(true))).with(РГ.WEST, Boolean.valueOf(true)))
               .with(РГ.ATTACHED, Boolean.valueOf(true)),
            3,
            -3,
            8,
            var5
         );
         йщ var19 = (йщ)((йщ)Рщ.REDSTONE_WIRE.getDefaultState().with(уФ.NORTH, Й4.SIDE)).with(уФ.SOUTH, Й4.SIDE);
         this.setBlockState(var1, var19, 5, -3, 7, var5);
         this.setBlockState(var1, var19, 5, -3, 6, var5);
         this.setBlockState(var1, var19, 5, -3, 5, var5);
         this.setBlockState(var1, var19, 5, -3, 4, var5);
         this.setBlockState(var1, var19, 5, -3, 3, var5);
         this.setBlockState(var1, var19, 5, -3, 2, var5);
         this.setBlockState(var1, (йщ)((йщ)Рщ.REDSTONE_WIRE.getDefaultState().with(уФ.NORTH, Й4.SIDE)).with(уФ.WEST, Й4.SIDE), 5, -3, 1, var5);
         this.setBlockState(var1, (йщ)((йщ)Рщ.REDSTONE_WIRE.getDefaultState().with(уФ.EAST, Й4.SIDE)).with(уФ.WEST, Й4.SIDE), 4, -3, 1, var5);
         this.setBlockState(var1, Рщ.MOSSY_COBBLESTONE.getDefaultState(), 3, -3, 1, var5);
         if (!this.placedTrap1) {
            this.placedTrap1 = this.createDispenser(var1, var5, var4, 3, -2, 1, 弟l.NORTH, У2.CHESTS_JUNGLE_TEMPLE_DISPENSER);
         }

         this.setBlockState(var1, (йщ)Рщ.VINE.getDefaultState().with(Щ5.SOUTH, Boolean.valueOf(true)), 3, -2, 2, var5);
         this.setBlockState(
            var1, (йщ)((йщ)Рщ.TRIPWIRE_HOOK.getDefaultState().with(жК.FACING, 弟l.NORTH)).with(жК.ATTACHED, Boolean.valueOf(true)), 7, -3, 1, var5
         );
         this.setBlockState(
            var1, (йщ)((йщ)Рщ.TRIPWIRE_HOOK.getDefaultState().with(жК.FACING, 弟l.SOUTH)).with(жК.ATTACHED, Boolean.valueOf(true)), 7, -3, 5, var5
         );
         this.setBlockState(
            var1,
            (йщ)((йщ)((йщ)Рщ.TRIPWIRE.getDefaultState().with(РГ.NORTH, Boolean.valueOf(true))).with(РГ.SOUTH, Boolean.valueOf(true)))
               .with(РГ.ATTACHED, Boolean.valueOf(true)),
            7,
            -3,
            2,
            var5
         );
         this.setBlockState(
            var1,
            (йщ)((йщ)((йщ)Рщ.TRIPWIRE.getDefaultState().with(РГ.NORTH, Boolean.valueOf(true))).with(РГ.SOUTH, Boolean.valueOf(true)))
               .with(РГ.ATTACHED, Boolean.valueOf(true)),
            7,
            -3,
            3,
            var5
         );
         this.setBlockState(
            var1,
            (йщ)((йщ)((йщ)Рщ.TRIPWIRE.getDefaultState().with(РГ.NORTH, Boolean.valueOf(true))).with(РГ.SOUTH, Boolean.valueOf(true)))
               .with(РГ.ATTACHED, Boolean.valueOf(true)),
            7,
            -3,
            4,
            var5
         );
         this.setBlockState(var1, (йщ)((йщ)Рщ.REDSTONE_WIRE.getDefaultState().with(уФ.EAST, Й4.SIDE)).with(уФ.WEST, Й4.SIDE), 8, -3, 6, var5);
         this.setBlockState(var1, (йщ)((йщ)Рщ.REDSTONE_WIRE.getDefaultState().with(уФ.WEST, Й4.SIDE)).with(уФ.SOUTH, Й4.SIDE), 9, -3, 6, var5);
         this.setBlockState(var1, (йщ)((йщ)Рщ.REDSTONE_WIRE.getDefaultState().with(уФ.NORTH, Й4.SIDE)).with(уФ.SOUTH, Й4.UP), 9, -3, 5, var5);
         this.setBlockState(var1, Рщ.MOSSY_COBBLESTONE.getDefaultState(), 9, -3, 4, var5);
         this.setBlockState(var1, var19, 9, -2, 4, var5);
         if (!this.placedTrap2) {
            this.placedTrap2 = this.createDispenser(var1, var5, var4, 9, -2, 3, 弟l.WEST, У2.CHESTS_JUNGLE_TEMPLE_DISPENSER);
         }

         this.setBlockState(var1, (йщ)Рщ.VINE.getDefaultState().with(Щ5.EAST, Boolean.valueOf(true)), 8, -1, 3, var5);
         this.setBlockState(var1, (йщ)Рщ.VINE.getDefaultState().with(Щ5.EAST, Boolean.valueOf(true)), 8, -2, 3, var5);
         if (!this.placedMainChest) {
            this.placedMainChest = this.generateChest(var1, var5, var4, 8, -3, 3, У2.CHESTS_JUNGLE_TEMPLE);
         }

         this.setBlockState(var1, Рщ.MOSSY_COBBLESTONE.getDefaultState(), 9, -3, 2, var5);
         this.setBlockState(var1, Рщ.MOSSY_COBBLESTONE.getDefaultState(), 8, -3, 1, var5);
         this.setBlockState(var1, Рщ.MOSSY_COBBLESTONE.getDefaultState(), 4, -3, 5, var5);
         this.setBlockState(var1, Рщ.MOSSY_COBBLESTONE.getDefaultState(), 5, -2, 5, var5);
         this.setBlockState(var1, Рщ.MOSSY_COBBLESTONE.getDefaultState(), 5, -1, 5, var5);
         this.setBlockState(var1, Рщ.MOSSY_COBBLESTONE.getDefaultState(), 6, -3, 5, var5);
         this.setBlockState(var1, Рщ.MOSSY_COBBLESTONE.getDefaultState(), 7, -2, 5, var5);
         this.setBlockState(var1, Рщ.MOSSY_COBBLESTONE.getDefaultState(), 7, -1, 5, var5);
         this.setBlockState(var1, Рщ.MOSSY_COBBLESTONE.getDefaultState(), 8, -3, 5, var5);
         this.fillWithRandomizedBlocks(var1, var5, 9, -1, 1, 9, -1, 5, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithAir(var1, var5, 8, -3, 8, 10, -1, 10);
         this.setBlockState(var1, Рщ.CHISELED_STONE_BRICKS.getDefaultState(), 8, -2, 11, var5);
         this.setBlockState(var1, Рщ.CHISELED_STONE_BRICKS.getDefaultState(), 9, -2, 11, var5);
         this.setBlockState(var1, Рщ.CHISELED_STONE_BRICKS.getDefaultState(), 10, -2, 11, var5);
         йщ var13 = (йщ)((йщ)Рщ.LEVER.getDefaultState().with(е.HORIZONTAL_FACING, 弟l.NORTH)).with(е.FACE, фл.WALL);
         this.setBlockState(var1, var13, 8, -2, 12, var5);
         this.setBlockState(var1, var13, 9, -2, 12, var5);
         this.setBlockState(var1, var13, 10, -2, 12, var5);
         this.fillWithRandomizedBlocks(var1, var5, 8, -3, 8, 8, -3, 10, false, var4, MOSS_STONE_SELECTOR);
         this.fillWithRandomizedBlocks(var1, var5, 10, -3, 8, 10, -3, 10, false, var4, MOSS_STONE_SELECTOR);
         this.setBlockState(var1, Рщ.MOSSY_COBBLESTONE.getDefaultState(), 10, -2, 9, var5);
         this.setBlockState(var1, var19, 8, -2, 9, var5);
         this.setBlockState(var1, var19, 8, -2, 10, var5);
         this.setBlockState(
            var1,
            (йщ)((йщ)((йщ)((йщ)Рщ.REDSTONE_WIRE.getDefaultState().with(уФ.NORTH, Й4.SIDE)).with(уФ.SOUTH, Й4.SIDE)).with(уФ.EAST, Й4.SIDE))
               .with(уФ.WEST, Й4.SIDE),
            10,
            -1,
            9,
            var5
         );
         this.setBlockState(var1, (йщ)Рщ.STICKY_PISTON.getDefaultState().with(пр.FACING, 弟l.UP), 9, -2, 8, var5);
         this.setBlockState(var1, (йщ)Рщ.STICKY_PISTON.getDefaultState().with(пр.FACING, 弟l.WEST), 10, -2, 8, var5);
         this.setBlockState(var1, (йщ)Рщ.STICKY_PISTON.getDefaultState().with(пр.FACING, 弟l.WEST), 10, -1, 8, var5);
         this.setBlockState(var1, (йщ)Рщ.REPEATER.getDefaultState().with(эO.HORIZONTAL_FACING, 弟l.NORTH), 10, -2, 10, var5);
         if (!this.placedHiddenChest) {
            this.placedHiddenChest = this.generateChest(var1, var5, var4, 9, -3, 10, У2.CHESTS_JUNGLE_TEMPLE);
         }

         return true;
      }
   }
}
