package sg;

import catlavan.lib.optifine.Config;
import catlavan.util.OptiFineForgeCompat;
import catlavan.util.Reflector;
import it.unimi.dsi.fastutil.objects.Object2ObjectFunction;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectSortedMap;
import java.util.Map;
import java.util.SequencedMap;
import java.util.SortedMap;
import java.util.function.Function;

public class лС
   implements Function,
   it.unimi.dsi.fastutil.Function,
   Object2ObjectFunction,
   Map,
   Object2ObjectMap,
   SequencedMap,
   SortedMap,
   Object2ObjectSortedMap {
   static float SCALE_ROTATION_22_5 = 0.082392216F;
   static float SCALE_ROTATION_GENERAL = 0.41421354F;

   public зЦ bakeQuad(0с var1, 0с var2, сл var3, Фн var4, 弟l var5, мМ var6, бЭ var7, boolean var8, до var9) {
      еЫ var10 = var3.blockFaceUV;
      if (var6.isUvLock()) {
         var10 = updateFaceUV(var3.blockFaceUV, var5, var6.getRotation(), var9);
      }

      float[] var11 = new float[var10.uvs.length];
      System.arraycopy(var10.uvs, 0, var11, 0, var11.length);
      float var12 = var4.getUvShrinkRatio();
      float var13 = (var10.uvs[0] + var10.uvs[0] + var10.uvs[2] + var10.uvs[2]) / 4.0F;
      float var14 = (var10.uvs[1] + var10.uvs[1] + var10.uvs[3] + var10.uvs[3]) / 4.0F;
      var10.uvs[0] = УХ.lerp(var12, var10.uvs[0], var13);
      var10.uvs[2] = УХ.lerp(var12, var10.uvs[2], var13);
      var10.uvs[1] = УХ.lerp(var12, var10.uvs[1], var14);
      var10.uvs[3] = УХ.lerp(var12, var10.uvs[3], var14);
      boolean var15 = Reflector.forgeHooksOnLivingJump.3ч() ? false : var8;
      int[] var16 = this.makeQuadVertexData(var10, var4, var5, this.getPositionsDiv16(var1, var2), var6.getRotation(), var7, var15);
      弟l var17 = getFacingFromVertexData(var16);
      System.arraycopy(var11, 0, var10.uvs, 0, var11.length);
      if (var7 == null) {
         this.applyFacing(var16, var17);
      }

      if (Reflector.forgeHooksOnLivingJump.3ч()) {
         OptiFineForgeCompat.computeNormals(var16, var17);
         return new зЦ(var16, var3.tintIndex, var17, var4, var8);
      } else {
         return new зЦ(var16, var3.tintIndex, var17, var4, var8);
      }
   }

   private void fillVertexData(int[] var1, int var2, 弟l var3, еЫ var4, float[] var5, Фн var6, АЫ var7, бЭ var8, boolean var9) {
      Шп var10 = Ся.getFacing(var3).getVertexInformation(var2);
      0с var11 = new 0с(var5[var10.xIndex], var5[var10.yIndex], var5[var10.zIndex]);
      this.rotatePart(var11, var8);
      this.rotateVertex(var11, var7);
      ЕВ.6(var11);
      this.fillVertexData(var1, var2, var11, var6, var4);
   }

   public static 弟l getFacingFromVertexData(int[] var0) {
      int var1 = var0.length / 4;
      int var2 = var1 * 2;
      0с var3 = new 0с(Float.intBitsToFloat(var0[0]), Float.intBitsToFloat(var0[1]), Float.intBitsToFloat(var0[2]));
      0с var4 = new 0с(Float.intBitsToFloat(var0[var1]), Float.intBitsToFloat(var0[var1 + 1]), Float.intBitsToFloat(var0[var1 + 2]));
      0с var5 = new 0с(Float.intBitsToFloat(var0[var2]), Float.intBitsToFloat(var0[var2 + 1]), Float.intBitsToFloat(var0[var2 + 2]));
      0с var6 = var3.copy();
      var6.sub(var4);
      0с var7 = var5.copy();
      var7.sub(var4);
      0с var8 = var7.copy();
      var8.cross(var6);
      var8.normalize();
      弟l var9 = null;
      float var10 = 0.0F;

      for (弟l var14 : 弟l.values()) {
         3й var15 = var14.getDirectionVec();
         0с var16 = new 0с((float)var15.getX(), (float)var15.getY(), (float)var15.getZ());
         float var17 = var8.dot(var16);
         if (var17 >= 0.0F && var17 > var10) {
            var10 = var17;
            var9 = var14;
         }
      }

      return var9 == null ? 弟l.UP : var9;
   }

   public static void ЬЦ() {
      SCALE_ROTATION_22_5 = 1.0F / (float)Math.cos((float) (Math.PI / 8)) - 1.0F;
      SCALE_ROTATION_GENERAL = 1.0F / (float)Math.cos((float) (Math.PI / 4)) - 1.0F;
   }

   private void rotateScale(0с var1, 0с var2, Ф8 var3, 0с var4) {
      ъХ var5 = new ъХ(var1.getX() - var2.getX(), var1.getY() - var2.getY(), var1.getZ() - var2.getZ(), 1.0F);
      var5.transform(var3);
      var5.scale(var4);
      var1.set(var5.getX() + var2.getX(), var5.getY() + var2.getY(), var5.getZ() + var2.getZ());
   }

   public void rotateVertex(0с var1, АЫ var2) {
      if (var2 != АЫ.identity()) {
         this.rotateScale(var1, new 0с(0.5F, 0.5F, 0.5F), var2.getMatrix(), new 0с(1.0F, 1.0F, 1.0F));
      }
   }

   private void rotatePart(0с var1, бЭ var2) {
      if (var2 != null) {
         0с var3;
         0с var4;
         switch (Зх.$SwitchMap$net$minecraft$util$Direction$Axis[var2.axis.ordinal()]) {
            case 1:
               var3 = new 0с(1.0F, 0.0F, 0.0F);
               var4 = new 0с(0.0F, 1.0F, 1.0F);
               break;
            case 2:
               var3 = new 0с(0.0F, 1.0F, 0.0F);
               var4 = new 0с(1.0F, 0.0F, 1.0F);
               break;
            case 3:
               var3 = new 0с(0.0F, 0.0F, 1.0F);
               var4 = new 0с(1.0F, 1.0F, 0.0F);
               break;
            default:
               throw new IllegalArgumentException("There are only 3 axes");
         }

         ъO var5 = new ъO(var3, var2.angle, true);
         if (var2.rescale) {
            if (Math.abs(var2.angle) == 22.5F) {
               var4.mul(SCALE_ROTATION_22_5);
            } else {
               var4.mul(SCALE_ROTATION_GENERAL);
            }

            var4.add(1.0F, 1.0F, 1.0F);
         } else {
            var4.set(1.0F, 1.0F, 1.0F);
         }

         this.rotateScale(var1, var2.origin.copy(), new Ф8(var5), var4);
      }
   }

   private void fillVertexData(int[] var1, int var2, 0с var3, Фн var4, еЫ var5) {
      int var6 = var1.length / 4;
      int var7 = var2 * var6;
      var1[var7] = Float.floatToRawIntBits(var3.getX());
      var1[var7 + 1] = Float.floatToRawIntBits(var3.getY());
      var1[var7 + 2] = Float.floatToRawIntBits(var3.getZ());
      var1[var7 + 3] = -1;
      var1[var7 + 4] = Float.floatToRawIntBits(var4.getInterpolatedU((double)var5.getVertexU(var2)));
      var1[var7 + 4 + 1] = Float.floatToRawIntBits(var4.getInterpolatedV((double)var5.getVertexV(var2)));
   }

   private float[] getPositionsDiv16(0с var1, 0с var2) {
      float[] var3 = new float[弟l.values().length];
      var3[ГЮ.WEST_INDEX] = var1.getX() / 16.0F;
      var3[ГЮ.DOWN_INDEX] = var1.getY() / 16.0F;
      var3[ГЮ.NORTH_INDEX] = var1.getZ() / 16.0F;
      var3[ГЮ.EAST_INDEX] = var2.getX() / 16.0F;
      var3[ГЮ.UP_INDEX] = var2.getY() / 16.0F;
      var3[ГЮ.SOUTH_INDEX] = var2.getZ() / 16.0F;
      return var3;
   }

   public static еЫ updateFaceUV(еЫ var0, 弟l var1, АЫ var2, до var3) {
      Ф8 var4 = гя.getUVLockTransform(var2, var1, () -> "Unable to resolve UVLock for model: " + var3).getMatrix();
      float var5 = var0.getVertexU(var0.getVertexRotatedRev(0));
      float var6 = var0.getVertexV(var0.getVertexRotatedRev(0));
      ъХ var7 = new ъХ(var5 / 16.0F, var6 / 16.0F, 0.0F, 1.0F);
      var7.transform(var4);
      float var8 = 16.0F * var7.getX();
      float var9 = 16.0F * var7.getY();
      float var10 = var0.getVertexU(var0.getVertexRotatedRev(2));
      float var11 = var0.getVertexV(var0.getVertexRotatedRev(2));
      ъХ var12 = new ъХ(var10 / 16.0F, var11 / 16.0F, 0.0F, 1.0F);
      var12.transform(var4);
      float var13 = 16.0F * var12.getX();
      float var14 = 16.0F * var12.getY();
      float var15;
      float var16;
      if (Math.signum(var10 - var5) == Math.signum(var13 - var8)) {
         var15 = var8;
         var16 = var13;
      } else {
         var15 = var13;
         var16 = var8;
      }

      float var17;
      float var18;
      if (Math.signum(var11 - var6) == Math.signum(var14 - var9)) {
         var17 = var9;
         var18 = var14;
      } else {
         var17 = var14;
         var18 = var9;
      }

      float var19 = (float)Math.toRadians((double)var0.rotation);
      0с var20 = new 0с(УХ.cos(var19), УХ.sin(var19), 0.0F);
      2Ф var21 = new 2Ф(var4);
      var20.transform(var21);
      int var22 = Math.floorMod(-((int)Math.round(Math.toDegrees(Math.atan2((double)var20.getY(), (double)var20.getX())) / 90.0)) * 90, 360);
      return new еЫ(new float[]{var15, var17, var16, var18}, var22);
   }

   private int[] makeQuadVertexData(еЫ var1, Фн var2, 弟l var3, float[] var4, АЫ var5, бЭ var6, boolean var7) {
      int var8 = Config.isShaders() ? лМ.BLOCK_SHADERS_SIZE : лМ.BLOCK_VANILLA_SIZE;
      int[] var9 = new int[var8];

      for (int var10 = 0; var10 < 4; var10++) {
         this.fillVertexData(var9, var10, var3, var1, var4, var2, var5, var6, var7);
      }

      return var9;
   }

   private void applyFacing(int[] var1, 弟l var2) {
      int[] var3 = new int[var1.length];
      System.arraycopy(var1, 0, var3, 0, var1.length);
      float[] var4 = new float[弟l.values().length];
      var4[ГЮ.WEST_INDEX] = 999.0F;
      var4[ГЮ.DOWN_INDEX] = 999.0F;
      var4[ГЮ.NORTH_INDEX] = 999.0F;
      var4[ГЮ.EAST_INDEX] = -999.0F;
      var4[ГЮ.UP_INDEX] = -999.0F;
      var4[ГЮ.SOUTH_INDEX] = -999.0F;
      int var5 = var1.length / 4;

      for (int var6 = 0; var6 < 4; var6++) {
         int var7 = var5 * var6;
         float var8 = Float.intBitsToFloat(var3[var7]);
         float var9 = Float.intBitsToFloat(var3[var7 + 1]);
         float var10 = Float.intBitsToFloat(var3[var7 + 2]);
         if (var8 < var4[ГЮ.WEST_INDEX]) {
            var4[ГЮ.WEST_INDEX] = var8;
         }

         if (var9 < var4[ГЮ.DOWN_INDEX]) {
            var4[ГЮ.DOWN_INDEX] = var9;
         }

         if (var10 < var4[ГЮ.NORTH_INDEX]) {
            var4[ГЮ.NORTH_INDEX] = var10;
         }

         if (var8 > var4[ГЮ.EAST_INDEX]) {
            var4[ГЮ.EAST_INDEX] = var8;
         }

         if (var9 > var4[ГЮ.UP_INDEX]) {
            var4[ГЮ.UP_INDEX] = var9;
         }

         if (var10 > var4[ГЮ.SOUTH_INDEX]) {
            var4[ГЮ.SOUTH_INDEX] = var10;
         }
      }

      Ся var18 = Ся.getFacing(var2);

      for (int var19 = 0; var19 < 4; var19++) {
         int var20 = var5 * var19;
         Шп var21 = var18.getVertexInformation(var19);
         float var22 = var4[var21.xIndex];
         float var11 = var4[var21.yIndex];
         float var12 = var4[var21.zIndex];
         var1[var20] = Float.floatToRawIntBits(var22);
         var1[var20 + 1] = Float.floatToRawIntBits(var11);
         var1[var20 + 2] = Float.floatToRawIntBits(var12);

         for (int var13 = 0; var13 < 4; var13++) {
            int var14 = var5 * var13;
            float var15 = Float.intBitsToFloat(var3[var14]);
            float var16 = Float.intBitsToFloat(var3[var14 + 1]);
            float var17 = Float.intBitsToFloat(var3[var14 + 2]);
            if (УХ.epsilonEquals(var22, var15) && УХ.epsilonEquals(var11, var16) && УХ.epsilonEquals(var12, var17)) {
               var1[var20 + 4] = var3[var14 + 4];
               var1[var20 + 4 + 1] = var3[var14 + 4 + 1];
            }
         }
      }
   }
}
