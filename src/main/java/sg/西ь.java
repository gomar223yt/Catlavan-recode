package sg;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class 西ь extends ЙЭ implements 1р {
   List connectedRooms = Lists.newLinkedList();
   Жы mineShaftType;
   сЮ boundingBox;
   йщ CAVE_AIR;

   public 西ь(int var1, Random var2, int var3, int var4, Жы var5) {
      super(1р.MSROOM, var1, var5);
      this.mineShaftType = var5;
      this.boundingBox = new сЮ(var3, 50, var4, var3 + 7 + var2.nextInt(6), 54 + var2.nextInt(6), var4 + 7 + var2.nextInt(6));
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      if (this.isLiquidInStructureBoundingBox(var1, var5)) {
         return false;
      } else {
         this.fillWithBlocks(
            var1,
            var5,
            this.boundingBox.minX,
            this.boundingBox.minY,
            this.boundingBox.minZ,
            this.boundingBox.maxX,
            this.boundingBox.minY,
            this.boundingBox.maxZ,
            Рщ.DIRT.getDefaultState(),
            CAVE_AIR,
            true
         );
         this.fillWithBlocks(
            var1,
            var5,
            this.boundingBox.minX,
            this.boundingBox.minY + 1,
            this.boundingBox.minZ,
            this.boundingBox.maxX,
            Math.min(this.boundingBox.minY + 3, this.boundingBox.maxY),
            this.boundingBox.maxZ,
            CAVE_AIR,
            CAVE_AIR,
            false
         );

         for (сЮ var9 : this.connectedRooms) {
            this.fillWithBlocks(var1, var5, var9.minX, var9.maxY - 2, var9.minZ, var9.maxX, var9.maxY, var9.maxZ, CAVE_AIR, CAVE_AIR, false);
         }

         this.randomlyRareFillWithBlocks(
            var1,
            var5,
            this.boundingBox.minX,
            this.boundingBox.minY + 4,
            this.boundingBox.minZ,
            this.boundingBox.maxX,
            this.boundingBox.maxY,
            this.boundingBox.maxZ,
            CAVE_AIR,
            false
         );
         return true;
      }
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      Мк var2 = new Мк();

      for (сЮ var4 : this.connectedRooms) {
         var2.add(var4.toNBTTagIntArray());
      }

      var1.put("Entrances", var2);
   }

   public 西ь(ЗД var1, ЛЛ var2) {
      super(1р.MSROOM, var2);
      Мк var3 = var2.getList("Entrances", 11);

      for (int var4 = 0; var4 < var3.size(); var4++) {
         this.connectedRooms.add(new сЮ(var3.getIntArray(var4)));
      }
   }

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      int var4 = this.getComponentType();
      int var5 = this.boundingBox.getYSize() - 3 - 1;
      if (var5 <= 0) {
         var5 = 1;
      }

      int var6 = 0;

      while (var6 < this.boundingBox.getXSize()) {
         var6 += var3.nextInt(this.boundingBox.getXSize());
         if (var6 + 3 > this.boundingBox.getXSize()) {
            break;
         }

         ЙЭ var7 = Зч.generateAndAddPiece(
            var1, var2, var3, this.boundingBox.minX + var6, this.boundingBox.minY + var3.nextInt(var5) + 1, this.boundingBox.minZ - 1, 弟l.NORTH, var4
         );
         if (var7 != null) {
            сЮ var8 = var7.getBoundingBox();
            this.connectedRooms.add(new сЮ(var8.minX, var8.minY, this.boundingBox.minZ, var8.maxX, var8.maxY, this.boundingBox.minZ + 1));
         }

         var6 += 4;
      }

      var6 = 0;

      while (var6 < this.boundingBox.getXSize()) {
         var6 += var3.nextInt(this.boundingBox.getXSize());
         if (var6 + 3 > this.boundingBox.getXSize()) {
            break;
         }

         ЙЭ var16 = Зч.generateAndAddPiece(
            var1, var2, var3, this.boundingBox.minX + var6, this.boundingBox.minY + var3.nextInt(var5) + 1, this.boundingBox.maxZ + 1, 弟l.SOUTH, var4
         );
         if (var16 != null) {
            сЮ var19 = var16.getBoundingBox();
            this.connectedRooms.add(new сЮ(var19.minX, var19.minY, this.boundingBox.maxZ - 1, var19.maxX, var19.maxY, this.boundingBox.maxZ));
         }

         var6 += 4;
      }

      var6 = 0;

      while (var6 < this.boundingBox.getZSize()) {
         var6 += var3.nextInt(this.boundingBox.getZSize());
         if (var6 + 3 > this.boundingBox.getZSize()) {
            break;
         }

         ЙЭ var17 = Зч.generateAndAddPiece(
            var1, var2, var3, this.boundingBox.minX - 1, this.boundingBox.minY + var3.nextInt(var5) + 1, this.boundingBox.minZ + var6, 弟l.WEST, var4
         );
         if (var17 != null) {
            сЮ var20 = var17.getBoundingBox();
            this.connectedRooms.add(new сЮ(this.boundingBox.minX, var20.minY, var20.minZ, this.boundingBox.minX + 1, var20.maxY, var20.maxZ));
         }

         var6 += 4;
      }

      var6 = 0;

      while (var6 < this.boundingBox.getZSize()) {
         var6 += var3.nextInt(this.boundingBox.getZSize());
         if (var6 + 3 > this.boundingBox.getZSize()) {
            break;
         }

         ЙЭ var18 = Зч.generateAndAddPiece(
            var1, var2, var3, this.boundingBox.maxX + 1, this.boundingBox.minY + var3.nextInt(var5) + 1, this.boundingBox.minZ + var6, 弟l.EAST, var4
         );
         if (var18 != null) {
            сЮ var21 = var18.getBoundingBox();
            this.connectedRooms.add(new сЮ(this.boundingBox.maxX - 1, var21.minY, var21.minZ, this.boundingBox.maxX, var21.maxY, var21.maxZ));
         }

         var6 += 4;
      }
   }

   @Override
   public void offset(int var1, int var2, int var3) {
      super.offset(var1, var2, var3);

      for (сЮ var5 : this.connectedRooms) {
         var5.offset(var1, var2, var3);
      }
   }
}
