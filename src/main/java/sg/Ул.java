package sg;

import java.util.List;
import java.util.Random;

public class Ул extends ЙЭ implements 1р {
   boolean isMultipleFloors;
   сЮ boundingBox;
   йщ CAVE_AIR;
   弟l corridorDirection;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static сЮ findCrossing(List var0, Random var1, int var2, int var3, int var4, 弟l var5) {
      сЮ var6 = new сЮ(var2, var3, var4, var2, var3 + 3 - 1, var4);
      if (var1.nextInt(4) == 0) {
         var6.maxY += 4;
      }

      switch (цЛ.$SwitchMap$net$minecraft$util$Direction[var5.ordinal()]) {
         case 1:
         default:
            var6.minX = var2 - 1;
            var6.maxX = var2 + 3;
            var6.minZ = var4 - 4;
            break;
         case 2:
            var6.minX = var2 - 1;
            var6.maxX = var2 + 3;
            var6.maxZ = var4 + 3 + 1;
            break;
         case 3:
            var6.minX = var2 - 4;
            var6.minZ = var4 - 1;
            var6.maxZ = var4 + 3;
            break;
         case 4:
            var6.maxX = var2 + 3 + 1;
            var6.minZ = var4 - 1;
            var6.maxZ = var4 + 3;
      }

      return ыц.findIntersecting(var0, var6) != null ? null : var6;
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      if (this.isLiquidInStructureBoundingBox(var1, var5)) {
         return false;
      } else {
         йщ var8 = this.getPlanksBlock();
         if (this.isMultipleFloors) {
            this.fillWithBlocks(
               var1,
               var5,
               this.boundingBox.minX + 1,
               this.boundingBox.minY,
               this.boundingBox.minZ,
               this.boundingBox.maxX - 1,
               this.boundingBox.minY + 3 - 1,
               this.boundingBox.maxZ,
               CAVE_AIR,
               CAVE_AIR,
               false
            );
            this.fillWithBlocks(
               var1,
               var5,
               this.boundingBox.minX,
               this.boundingBox.minY,
               this.boundingBox.minZ + 1,
               this.boundingBox.maxX,
               this.boundingBox.minY + 3 - 1,
               this.boundingBox.maxZ - 1,
               CAVE_AIR,
               CAVE_AIR,
               false
            );
            this.fillWithBlocks(
               var1,
               var5,
               this.boundingBox.minX + 1,
               this.boundingBox.maxY - 2,
               this.boundingBox.minZ,
               this.boundingBox.maxX - 1,
               this.boundingBox.maxY,
               this.boundingBox.maxZ,
               CAVE_AIR,
               CAVE_AIR,
               false
            );
            this.fillWithBlocks(
               var1,
               var5,
               this.boundingBox.minX,
               this.boundingBox.maxY - 2,
               this.boundingBox.minZ + 1,
               this.boundingBox.maxX,
               this.boundingBox.maxY,
               this.boundingBox.maxZ - 1,
               CAVE_AIR,
               CAVE_AIR,
               false
            );
            this.fillWithBlocks(
               var1,
               var5,
               this.boundingBox.minX + 1,
               this.boundingBox.minY + 3,
               this.boundingBox.minZ + 1,
               this.boundingBox.maxX - 1,
               this.boundingBox.minY + 3,
               this.boundingBox.maxZ - 1,
               CAVE_AIR,
               CAVE_AIR,
               false
            );
         } else {
            this.fillWithBlocks(
               var1,
               var5,
               this.boundingBox.minX + 1,
               this.boundingBox.minY,
               this.boundingBox.minZ,
               this.boundingBox.maxX - 1,
               this.boundingBox.maxY,
               this.boundingBox.maxZ,
               CAVE_AIR,
               CAVE_AIR,
               false
            );
            this.fillWithBlocks(
               var1,
               var5,
               this.boundingBox.minX,
               this.boundingBox.minY,
               this.boundingBox.minZ + 1,
               this.boundingBox.maxX,
               this.boundingBox.maxY,
               this.boundingBox.maxZ - 1,
               CAVE_AIR,
               CAVE_AIR,
               false
            );
         }

         this.placeSupportPillar(var1, var5, this.boundingBox.minX + 1, this.boundingBox.minY, this.boundingBox.minZ + 1, this.boundingBox.maxY);
         this.placeSupportPillar(var1, var5, this.boundingBox.minX + 1, this.boundingBox.minY, this.boundingBox.maxZ - 1, this.boundingBox.maxY);
         this.placeSupportPillar(var1, var5, this.boundingBox.maxX - 1, this.boundingBox.minY, this.boundingBox.minZ + 1, this.boundingBox.maxY);
         this.placeSupportPillar(var1, var5, this.boundingBox.maxX - 1, this.boundingBox.minY, this.boundingBox.maxZ - 1, this.boundingBox.maxY);

         for (int var9 = this.boundingBox.minX; var9 <= this.boundingBox.maxX; var9++) {
            for (int var10 = this.boundingBox.minZ; var10 <= this.boundingBox.maxZ; var10++) {
               if (this.getBlockStateFromPos(var1, var9, this.boundingBox.minY - 1, var10, var5).isAir()
                  && this.getSkyBrightness(var1, var9, this.boundingBox.minY - 1, var10, var5)) {
                  this.setBlockState(var1, var8, var9, this.boundingBox.minY - 1, var10, var5);
               }
            }
         }

         return true;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      int var4 = this.getComponentType();
      switch (цЛ.$SwitchMap$net$minecraft$util$Direction[this.corridorDirection.ordinal()]) {
         case 1:
         default:
            Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.minX + 1, this.boundingBox.minY, this.boundingBox.minZ - 1, 弟l.NORTH, var4);
            Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.minZ + 1, 弟l.WEST, var4);
            Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.minZ + 1, 弟l.EAST, var4);
            break;
         case 2:
            Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.minX + 1, this.boundingBox.minY, this.boundingBox.maxZ + 1, 弟l.SOUTH, var4);
            Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.minZ + 1, 弟l.WEST, var4);
            Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.minZ + 1, 弟l.EAST, var4);
            break;
         case 3:
            Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.minX + 1, this.boundingBox.minY, this.boundingBox.minZ - 1, 弟l.NORTH, var4);
            Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.minX + 1, this.boundingBox.minY, this.boundingBox.maxZ + 1, 弟l.SOUTH, var4);
            Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.minZ + 1, 弟l.WEST, var4);
            break;
         case 4:
            Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.minX + 1, this.boundingBox.minY, this.boundingBox.minZ - 1, 弟l.NORTH, var4);
            Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.minX + 1, this.boundingBox.minY, this.boundingBox.maxZ + 1, 弟l.SOUTH, var4);
            Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.minZ + 1, 弟l.EAST, var4);
      }

      if (this.isMultipleFloors) {
         if (var3.nextBoolean()) {
            Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.minX + 1, this.boundingBox.minY + 3 + 1, this.boundingBox.minZ - 1, 弟l.NORTH, var4);
         }

         if (var3.nextBoolean()) {
            Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.minX - 1, this.boundingBox.minY + 3 + 1, this.boundingBox.minZ + 1, 弟l.WEST, var4);
         }

         if (var3.nextBoolean()) {
            Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.maxX + 1, this.boundingBox.minY + 3 + 1, this.boundingBox.minZ + 1, 弟l.EAST, var4);
         }

         if (var3.nextBoolean()) {
            Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.minX + 1, this.boundingBox.minY + 3 + 1, this.boundingBox.maxZ + 1, 弟l.SOUTH, var4);
         }
      }
   }

   public Ул(ЗД var1, ЛЛ var2) {
      super(1р.MSCROSSING, var2);
      this.isMultipleFloors = var2.getBoolean("tf");
      this.corridorDirection = 弟l.byHorizontalIndex(var2.getInt("D"));
   }

   private void placeSupportPillar(Яу var1, сЮ var2, int var3, int var4, int var5, int var6) {
      if (!this.getBlockStateFromPos(var1, var3, var6 + 1, var5, var2).isAir()) {
         this.fillWithBlocks(var1, var2, var3, var4, var5, var3, var6, var5, this.getPlanksBlock(), CAVE_AIR, false);
      }
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      var1.putBoolean("tf", this.isMultipleFloors);
      var1.putInt("D", this.corridorDirection.getHorizontalIndex());
   }

   public Ул(int var1, сЮ var2, 弟l var3, Жы var4) {
      super(1р.MSCROSSING, var1, var4);
      this.corridorDirection = var3;
      this.boundingBox = var2;
      this.isMultipleFloors = var2.getYSize() > 3;
   }
}
