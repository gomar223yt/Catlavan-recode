package sg;

import java.util.List;
import java.util.Random;

public class 8Ш extends 弟Ъ implements 1р {
   boolean expandsX;
   boolean expandsZ;
   гб entryDoor;
   йщ CAVE_AIR;
   сЮ boundingBox;

   public static 8Ш createPiece(List var0, Random var1, int var2, int var3, int var4, 弟l var5, int var6) {
      сЮ var7 = сЮ.getComponentToAddBoundingBox(var2, var3, var4, -1, -1, 0, 5, 5, 7, var5);
      return canStrongholdGoDeeper(var7) && ыц.findIntersecting(var0, var7) == null ? new 8Ш(var6, var1, var7, var5) : null;
   }

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      this.getNextComponentNormal((эк)var1, var2, var3, 1, 1);
      if (this.expandsX) {
         this.getNextComponentX((эк)var1, var2, var3, 1, 2);
      }

      if (this.expandsZ) {
         this.getNextComponentZ((эк)var1, var2, var3, 1, 2);
      }
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithRandomizedBlocks(var1, var5, 0, 0, 0, 4, 4, 6, true, var4, Ър.STRONGHOLD_STONES);
      this.func_242917_a(var1, var4, var5, this.entryDoor, 1, 1, 0);
      this.func_242917_a(var1, var4, var5, гб.OPENING, 1, 1, 6);
      йщ var8 = (йщ)Рщ.WALL_TORCH.getDefaultState().with(5В.HORIZONTAL_FACING, 弟l.EAST);
      йщ var9 = (йщ)Рщ.WALL_TORCH.getDefaultState().with(5В.HORIZONTAL_FACING, 弟l.WEST);
      this.randomlyPlaceBlock(var1, var5, var4, 0.1F, 1, 2, 1, var8);
      this.randomlyPlaceBlock(var1, var5, var4, 0.1F, 3, 2, 1, var9);
      this.randomlyPlaceBlock(var1, var5, var4, 0.1F, 1, 2, 5, var8);
      this.randomlyPlaceBlock(var1, var5, var4, 0.1F, 3, 2, 5, var9);
      if (this.expandsX) {
         this.fillWithBlocks(var1, var5, 0, 1, 2, 0, 3, 4, CAVE_AIR, CAVE_AIR, false);
      }

      if (this.expandsZ) {
         this.fillWithBlocks(var1, var5, 4, 1, 2, 4, 3, 4, CAVE_AIR, CAVE_AIR, false);
      }

      return true;
   }

   public _Ш/* $VF was: 8Ш*/(int var1, Random var2, сЮ var3, 弟l var4) {
      super(1р.SHS, var1);
      this.setCoordBaseMode(var4);
      this.entryDoor = this.getRandomDoor(var2);
      this.boundingBox = var3;
      this.expandsX = var2.nextInt(2) == 0;
      this.expandsZ = var2.nextInt(2) == 0;
   }

   public _Ш/* $VF was: 8Ш*/(ЗД var1, ЛЛ var2) {
      super(1р.SHS, var2);
      this.expandsX = var2.getBoolean("Left");
      this.expandsZ = var2.getBoolean("Right");
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      var1.putBoolean("Left", this.expandsX);
      var1.putBoolean("Right", this.expandsZ);
   }
}
