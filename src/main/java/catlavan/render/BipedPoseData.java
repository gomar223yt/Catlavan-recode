package catlavan.render;

import java.util.function.Supplier;

final class BipedPoseData implements Supplier {
   float value0;
   float value1;
   float value2;
   float value3;
   float value4;
   float value5;
   float value6;
   float value7;
   float value8;
   float value9;
   float value10;
   float value11;
   float value12;
   float value13;
   float value14;
   float value15;

   private BipedPoseData(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16
   ) {
      this.value0 = var1;
      this.value1 = var2;
      this.value2 = var3;
      this.value3 = var4;
      this.value4 = var5;
      this.value5 = var6;
      this.value6 = var7;
      this.value7 = var8;
      this.value8 = var9;
      this.value9 = var10;
      this.value10 = var11;
      this.value11 = var12;
      this.value12 = var13;
      this.value13 = var14;
      this.value14 = var15;
      this.value15 = var16;
   }

   private BipedPoseData(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, 0.0F, var12, var13, var14, var15);
   }
}
