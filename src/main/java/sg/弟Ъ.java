package sg;

import java.util.List;
import java.util.Random;

abstract class 弟Ъ extends ыц implements 1р {
   сЮ boundingBox;
   йщ CAVE_AIR;
   гб entryDoor = гб.OPENING;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected ыц getNextComponentX(эк var1, List var2, Random var3, int var4, int var5) {
      弟l var6 = this.getCoordBaseMode();
      if (var6 != null) {
         switch (lП.$SwitchMap$net$minecraft$util$Direction[var6.ordinal()]) {
            case 1:
               return Ър.generateAndAddPiece(
                  var1, var2, var3, this.boundingBox.minX - 1, this.boundingBox.minY + var4, this.boundingBox.minZ + var5, 弟l.WEST, this.getComponentType()
               );
            case 2:
               return Ър.generateAndAddPiece(
                  var1, var2, var3, this.boundingBox.minX - 1, this.boundingBox.minY + var4, this.boundingBox.minZ + var5, 弟l.WEST, this.getComponentType()
               );
            case 3:
               return Ър.generateAndAddPiece(
                  var1, var2, var3, this.boundingBox.minX + var5, this.boundingBox.minY + var4, this.boundingBox.minZ - 1, 弟l.NORTH, this.getComponentType()
               );
            case 4:
               return Ър.generateAndAddPiece(
                  var1, var2, var3, this.boundingBox.minX + var5, this.boundingBox.minY + var4, this.boundingBox.minZ - 1, 弟l.NORTH, this.getComponentType()
               );
         }
      }

      return null;
   }

   protected гб getRandomDoor(Random var1) {
      int var2 = var1.nextInt(5);
      switch (var2) {
         case 0:
         case 1:
         default:
            return гб.OPENING;
         case 2:
            return гб.WOOD_DOOR;
         case 3:
            return гб.GRATES;
         case 4:
            return гб.IRON_DOOR;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void func_242917_a(Яу var1, Random var2, сЮ var3, гб var4, int var5, int var6, int var7) {
      switch (lП.$SwitchMap$net$minecraft$world$gen$feature$structure$StrongholdPieces$Stronghold$Door[var4.ordinal()]) {
         case 1:
            this.fillWithBlocks(var1, var3, var5, var6, var7, var5 + 3 - 1, var6 + 3 - 1, var7, CAVE_AIR, CAVE_AIR, false);
            break;
         case 2:
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), var5, var6, var7, var3);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), var5, var6 + 1, var7, var3);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), var5, var6 + 2, var7, var3);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), var5 + 1, var6 + 2, var7, var3);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), var5 + 2, var6 + 2, var7, var3);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), var5 + 2, var6 + 1, var7, var3);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), var5 + 2, var6, var7, var3);
            this.setBlockState(var1, Рщ.OAK_DOOR.getDefaultState(), var5 + 1, var6, var7, var3);
            this.setBlockState(var1, (йщ)Рщ.OAK_DOOR.getDefaultState().with(Г必.HALF, Ч_.UPPER), var5 + 1, var6 + 1, var7, var3);
            break;
         case 3:
            this.setBlockState(var1, Рщ.CAVE_AIR.getDefaultState(), var5 + 1, var6, var7, var3);
            this.setBlockState(var1, Рщ.CAVE_AIR.getDefaultState(), var5 + 1, var6 + 1, var7, var3);
            this.setBlockState(var1, (йщ)Рщ.IRON_BARS.getDefaultState().with(А5.WEST, Boolean.valueOf(true)), var5, var6, var7, var3);
            this.setBlockState(var1, (йщ)Рщ.IRON_BARS.getDefaultState().with(А5.WEST, Boolean.valueOf(true)), var5, var6 + 1, var7, var3);
            this.setBlockState(
               var1,
               (йщ)((йщ)Рщ.IRON_BARS.getDefaultState().with(А5.EAST, Boolean.valueOf(true))).with(А5.WEST, Boolean.valueOf(true)),
               var5,
               var6 + 2,
               var7,
               var3
            );
            this.setBlockState(
               var1,
               (йщ)((йщ)Рщ.IRON_BARS.getDefaultState().with(А5.EAST, Boolean.valueOf(true))).with(А5.WEST, Boolean.valueOf(true)),
               var5 + 1,
               var6 + 2,
               var7,
               var3
            );
            this.setBlockState(
               var1,
               (йщ)((йщ)Рщ.IRON_BARS.getDefaultState().with(А5.EAST, Boolean.valueOf(true))).with(А5.WEST, Boolean.valueOf(true)),
               var5 + 2,
               var6 + 2,
               var7,
               var3
            );
            this.setBlockState(var1, (йщ)Рщ.IRON_BARS.getDefaultState().with(А5.EAST, Boolean.valueOf(true)), var5 + 2, var6 + 1, var7, var3);
            this.setBlockState(var1, (йщ)Рщ.IRON_BARS.getDefaultState().with(А5.EAST, Boolean.valueOf(true)), var5 + 2, var6, var7, var3);
            break;
         case 4:
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), var5, var6, var7, var3);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), var5, var6 + 1, var7, var3);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), var5, var6 + 2, var7, var3);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), var5 + 1, var6 + 2, var7, var3);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), var5 + 2, var6 + 2, var7, var3);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), var5 + 2, var6 + 1, var7, var3);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), var5 + 2, var6, var7, var3);
            this.setBlockState(var1, Рщ.IRON_DOOR.getDefaultState(), var5 + 1, var6, var7, var3);
            this.setBlockState(var1, (йщ)Рщ.IRON_DOOR.getDefaultState().with(Г必.HALF, Ч_.UPPER), var5 + 1, var6 + 1, var7, var3);
            this.setBlockState(var1, (йщ)Рщ.STONE_BUTTON.getDefaultState().with(ц2.HORIZONTAL_FACING, 弟l.NORTH), var5 + 2, var6 + 1, var7 + 1, var3);
            this.setBlockState(var1, (йщ)Рщ.STONE_BUTTON.getDefaultState().with(ц2.HORIZONTAL_FACING, 弟l.SOUTH), var5 + 2, var6 + 1, var7 - 1, var3);
      }
   }

   protected static boolean canStrongholdGoDeeper(сЮ var0) {
      return var0 != null && var0.minY > 10;
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      var1.putString("EntryDoor", this.entryDoor.name());
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected ыц getNextComponentNormal(эк var1, List var2, Random var3, int var4, int var5) {
      弟l var6 = this.getCoordBaseMode();
      if (var6 != null) {
         switch (lП.$SwitchMap$net$minecraft$util$Direction[var6.ordinal()]) {
            case 1:
               return Ър.generateAndAddPiece(
                  var1, var2, var3, this.boundingBox.minX + var4, this.boundingBox.minY + var5, this.boundingBox.minZ - 1, var6, this.getComponentType()
               );
            case 2:
               return Ър.generateAndAddPiece(
                  var1, var2, var3, this.boundingBox.minX + var4, this.boundingBox.minY + var5, this.boundingBox.maxZ + 1, var6, this.getComponentType()
               );
            case 3:
               return Ър.generateAndAddPiece(
                  var1, var2, var3, this.boundingBox.minX - 1, this.boundingBox.minY + var5, this.boundingBox.minZ + var4, var6, this.getComponentType()
               );
            case 4:
               return Ър.generateAndAddPiece(
                  var1, var2, var3, this.boundingBox.maxX + 1, this.boundingBox.minY + var5, this.boundingBox.minZ + var4, var6, this.getComponentType()
               );
         }
      }

      return null;
   }

   public 弟Ъ(1р var1, ЛЛ var2) {
      super(var1, var2);
      this.entryDoor = гб.valueOf(var2.getString("EntryDoor"));
   }

   protected 弟Ъ(1р var1, int var2) {
      super(var1, var2);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected ыц getNextComponentZ(эк var1, List var2, Random var3, int var4, int var5) {
      弟l var6 = this.getCoordBaseMode();
      if (var6 != null) {
         switch (lП.$SwitchMap$net$minecraft$util$Direction[var6.ordinal()]) {
            case 1:
               return Ър.generateAndAddPiece(
                  var1, var2, var3, this.boundingBox.maxX + 1, this.boundingBox.minY + var4, this.boundingBox.minZ + var5, 弟l.EAST, this.getComponentType()
               );
            case 2:
               return Ър.generateAndAddPiece(
                  var1, var2, var3, this.boundingBox.maxX + 1, this.boundingBox.minY + var4, this.boundingBox.minZ + var5, 弟l.EAST, this.getComponentType()
               );
            case 3:
               return Ър.generateAndAddPiece(
                  var1, var2, var3, this.boundingBox.minX + var5, this.boundingBox.minY + var4, this.boundingBox.maxZ + 1, 弟l.SOUTH, this.getComponentType()
               );
            case 4:
               return Ър.generateAndAddPiece(
                  var1, var2, var3, this.boundingBox.minX + var5, this.boundingBox.minY + var4, this.boundingBox.maxZ + 1, 弟l.SOUTH, this.getComponentType()
               );
         }
      }

      return null;
   }
}
