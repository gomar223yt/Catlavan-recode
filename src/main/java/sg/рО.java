package sg;

import java.util.List;
import java.util.Random;

abstract class рО extends ыц implements 1р {
   сЮ boundingBox;

   private ыц generateAndAddPiece(Пl var1, List var2, Random var3, int var4, int var5, int var6, 弟l var7, int var8, boolean var9) {
      if (Math.abs(var4 - var1.getBoundingBox().minX) <= 112 && Math.abs(var6 - var1.getBoundingBox().minZ) <= 112) {
         List var10 = var1.primaryWeights;
         if (var9) {
            var10 = var1.secondaryWeights;
         }

         рО var11 = this.generatePiece(var1, var10, var2, var3, var4, var5, var6, var7, var8 + 1);
         if (var11 != null) {
            var2.add(var11);
            var1.pendingChildren.add(var11);
         }

         return var11;
      } else {
         return Г西.createPiece(var2, var3, var4, var5, var6, var7, var8);
      }
   }

   private int getTotalWeight(List var1) {
      boolean var2 = false;
      int var3 = 0;

      for (ц5 var5 : var1) {
         if (var5.maxPlaceCount > 0 && var5.placeCount < var5.maxPlaceCount) {
            var2 = true;
         }

         var3 += var5.weight;
      }

      return var2 ? var3 : -1;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected ыц getNextComponentZ(Пl var1, List var2, Random var3, int var4, int var5, boolean var6) {
      弟l var7 = this.getCoordBaseMode();
      if (var7 != null) {
         switch (Уц.$SwitchMap$net$minecraft$util$Direction[var7.ordinal()]) {
            case 1:
               return this.generateAndAddPiece(
                  var1,
                  var2,
                  var3,
                  this.boundingBox.maxX + 1,
                  this.boundingBox.minY + var4,
                  this.boundingBox.minZ + var5,
                  弟l.EAST,
                  this.getComponentType(),
                  var6
               );
            case 2:
               return this.generateAndAddPiece(
                  var1,
                  var2,
                  var3,
                  this.boundingBox.maxX + 1,
                  this.boundingBox.minY + var4,
                  this.boundingBox.minZ + var5,
                  弟l.EAST,
                  this.getComponentType(),
                  var6
               );
            case 3:
               return this.generateAndAddPiece(
                  var1,
                  var2,
                  var3,
                  this.boundingBox.minX + var5,
                  this.boundingBox.minY + var4,
                  this.boundingBox.maxZ + 1,
                  弟l.SOUTH,
                  this.getComponentType(),
                  var6
               );
            case 4:
               return this.generateAndAddPiece(
                  var1,
                  var2,
                  var3,
                  this.boundingBox.minX + var5,
                  this.boundingBox.minY + var4,
                  this.boundingBox.maxZ + 1,
                  弟l.SOUTH,
                  this.getComponentType(),
                  var6
               );
         }
      }

      return null;
   }

   private рО generatePiece(Пl var1, List var2, List var3, Random var4, int var5, int var6, int var7, 弟l var8, int var9) {
      int var10 = this.getTotalWeight(var2);
      boolean var11 = var10 > 0 && var9 <= 30;
      int var12 = 0;

      while (var12 < 5 && var11) {
         var12++;
         int var13 = var4.nextInt(var10);

         for (ц5 var15 : var2) {
            var13 -= var15.weight;
            if (var13 < 0) {
               if (!var15.doPlace(var9) || var15 == var1.lastPlaced && !var15.allowInRow) {
                  break;
               }

               рО var16 = ыд.findAndCreateBridgePieceFactory(var15, var3, var4, var5, var6, var7, var8, var9);
               if (var16 != null) {
                  var15.placeCount++;
                  var1.lastPlaced = var15;
                  if (!var15.isValid()) {
                     var2.remove(var15);
                  }

                  return var16;
               }
            }
         }
      }

      return Г西.createPiece(var3, var4, var5, var6, var7, var8, var9);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected ыц getNextComponentX(Пl var1, List var2, Random var3, int var4, int var5, boolean var6) {
      弟l var7 = this.getCoordBaseMode();
      if (var7 != null) {
         switch (Уц.$SwitchMap$net$minecraft$util$Direction[var7.ordinal()]) {
            case 1:
               return this.generateAndAddPiece(
                  var1,
                  var2,
                  var3,
                  this.boundingBox.minX - 1,
                  this.boundingBox.minY + var4,
                  this.boundingBox.minZ + var5,
                  弟l.WEST,
                  this.getComponentType(),
                  var6
               );
            case 2:
               return this.generateAndAddPiece(
                  var1,
                  var2,
                  var3,
                  this.boundingBox.minX - 1,
                  this.boundingBox.minY + var4,
                  this.boundingBox.minZ + var5,
                  弟l.WEST,
                  this.getComponentType(),
                  var6
               );
            case 3:
               return this.generateAndAddPiece(
                  var1,
                  var2,
                  var3,
                  this.boundingBox.minX + var5,
                  this.boundingBox.minY + var4,
                  this.boundingBox.minZ - 1,
                  弟l.NORTH,
                  this.getComponentType(),
                  var6
               );
            case 4:
               return this.generateAndAddPiece(
                  var1,
                  var2,
                  var3,
                  this.boundingBox.minX + var5,
                  this.boundingBox.minY + var4,
                  this.boundingBox.minZ - 1,
                  弟l.NORTH,
                  this.getComponentType(),
                  var6
               );
         }
      }

      return null;
   }

   protected static boolean isAboveGround(сЮ var0) {
      return var0 != null && var0.minY > 10;
   }

   public рО(1р var1, ЛЛ var2) {
      super(var1, var2);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected ыц getNextComponentNormal(Пl var1, List var2, Random var3, int var4, int var5, boolean var6) {
      弟l var7 = this.getCoordBaseMode();
      if (var7 != null) {
         switch (Уц.$SwitchMap$net$minecraft$util$Direction[var7.ordinal()]) {
            case 1:
               return this.generateAndAddPiece(
                  var1, var2, var3, this.boundingBox.minX + var4, this.boundingBox.minY + var5, this.boundingBox.minZ - 1, var7, this.getComponentType(), var6
               );
            case 2:
               return this.generateAndAddPiece(
                  var1, var2, var3, this.boundingBox.minX + var4, this.boundingBox.minY + var5, this.boundingBox.maxZ + 1, var7, this.getComponentType(), var6
               );
            case 3:
               return this.generateAndAddPiece(
                  var1, var2, var3, this.boundingBox.minX - 1, this.boundingBox.minY + var5, this.boundingBox.minZ + var4, var7, this.getComponentType(), var6
               );
            case 4:
               return this.generateAndAddPiece(
                  var1, var2, var3, this.boundingBox.maxX + 1, this.boundingBox.minY + var5, this.boundingBox.minZ + var4, var7, this.getComponentType(), var6
               );
         }
      }

      return null;
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
   }

   protected рО(1р var1, int var2) {
      super(var1, var2);
   }
}
