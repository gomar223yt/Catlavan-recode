package sg;

public class э7 implements рД {
   float posX1;
   float posY1;
   float posZ1;
   float posX2;
   float posY2;
   float posZ2;
   Ш诶[] quads;
   фщ boxVertexPositions;

   private Ш诶 makeTexturedQuad(мв[] var1, int[] var2, boolean var3, float var4, float var5, boolean var6, 弟l var7) {
      if (var2 == null) {
         return null;
      } else {
         return var3
            ? new Ш诶(var1, (float)var2[2], (float)var2[3], (float)var2[0], (float)var2[1], var4, var5, var6, var7)
            : new Ш诶(var1, (float)var2[0], (float)var2[1], (float)var2[2], (float)var2[3], var4, var5, var6, var7);
      }
   }

   public э7(
      int[][] var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      boolean var11,
      float var12,
      float var13
   ) {
      this.posX1 = var2;
      this.posY1 = var3;
      this.posZ1 = var4;
      this.posX2 = var2 + var5;
      this.posY2 = var3 + var6;
      this.posZ2 = var4 + var7;
      this.quads = new Ш诶[6];
      float var14 = var2 + var5;
      float var15 = var3 + var6;
      float var16 = var4 + var7;
      var2 -= var8;
      var3 -= var9;
      var4 -= var10;
      var14 += var8;
      var15 += var9;
      var16 += var10;
      if (var11) {
         float var17 = var14;
         var14 = var2;
         var2 = var17;
      }

      мв var31 = new мв(var2, var3, var4, 0.0F, 0.0F);
      мв var18 = new мв(var14, var3, var4, 0.0F, 8.0F);
      мв var19 = new мв(var14, var15, var4, 8.0F, 8.0F);
      мв var20 = new мв(var2, var15, var4, 8.0F, 0.0F);
      мв var21 = new мв(var2, var3, var16, 0.0F, 0.0F);
      мв var22 = new мв(var14, var3, var16, 0.0F, 8.0F);
      мв var23 = new мв(var14, var15, var16, 8.0F, 8.0F);
      мв var24 = new мв(var2, var15, var16, 8.0F, 0.0F);
      this.quads[2] = this.makeTexturedQuad(new мв[]{var22, var21, var31, var18}, var1[1], true, var12, var13, var11, 弟l.DOWN);
      this.quads[3] = this.makeTexturedQuad(new мв[]{var19, var20, var24, var23}, var1[0], true, var12, var13, var11, 弟l.UP);
      this.quads[1] = this.makeTexturedQuad(new мв[]{var31, var21, var24, var20}, var1[5], false, var12, var13, var11, 弟l.WEST);
      this.quads[4] = this.makeTexturedQuad(new мв[]{var18, var31, var20, var19}, var1[2], false, var12, var13, var11, 弟l.NORTH);
      this.quads[0] = this.makeTexturedQuad(new мв[]{var22, var18, var19, var23}, var1[4], false, var12, var13, var11, 弟l.EAST);
      this.quads[5] = this.makeTexturedQuad(new мв[]{var21, var22, var23, var24}, var1[3], false, var12, var13, var11, 弟l.SOUTH);
   }

   public Ыг[][] getBoxVertexPositions(int var1) {
      if (this.boxVertexPositions == null) {
         this.boxVertexPositions = new фщ();
      }

      return (Ыг[][])this.boxVertexPositions.5(var1);
   }

   public э7(
      int var1,
      int var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      boolean var12,
      float var13,
      float var14
   ) {
      this.posX1 = var3;
      this.posY1 = var4;
      this.posZ1 = var5;
      this.posX2 = var3 + var6;
      this.posY2 = var4 + var7;
      this.posZ2 = var5 + var8;
      this.quads = new Ш诶[6];
      float var15 = var3 + var6;
      float var16 = var4 + var7;
      float var17 = var5 + var8;
      var3 -= var9;
      var4 -= var10;
      var5 -= var11;
      var15 += var9;
      var16 += var10;
      var17 += var11;
      if (var12) {
         float var18 = var15;
         var15 = var3;
         var3 = var18;
      }

      мв var41 = new мв(var3, var4, var5, 0.0F, 0.0F);
      мв var19 = new мв(var15, var4, var5, 0.0F, 8.0F);
      мв var20 = new мв(var15, var16, var5, 8.0F, 8.0F);
      мв var21 = new мв(var3, var16, var5, 8.0F, 0.0F);
      мв var22 = new мв(var3, var4, var17, 0.0F, 0.0F);
      мв var23 = new мв(var15, var4, var17, 0.0F, 8.0F);
      мв var24 = new мв(var15, var16, var17, 8.0F, 8.0F);
      мв var25 = new мв(var3, var16, var17, 8.0F, 0.0F);
      float var26 = (float)var1;
      float var27 = (float)var1 + var8;
      float var28 = (float)var1 + var8 + var6;
      float var29 = (float)var1 + var8 + var6 + var6;
      float var30 = (float)var1 + var8 + var6 + var8;
      float var31 = (float)var1 + var8 + var6 + var8 + var6;
      float var32 = (float)var2;
      float var33 = (float)var2 + var8;
      float var34 = (float)var2 + var8 + var7;
      this.quads[2] = new Ш诶(new мв[]{var23, var22, var41, var19}, var27, var32, var28, var33, var13, var14, var12, 弟l.DOWN);
      this.quads[3] = new Ш诶(new мв[]{var20, var21, var25, var24}, var28, var33, var29, var32, var13, var14, var12, 弟l.UP);
      this.quads[1] = new Ш诶(new мв[]{var41, var22, var25, var21}, var26, var33, var27, var34, var13, var14, var12, 弟l.WEST);
      this.quads[4] = new Ш诶(new мв[]{var19, var41, var21, var20}, var27, var33, var28, var34, var13, var14, var12, 弟l.NORTH);
      this.quads[0] = new Ш诶(new мв[]{var23, var19, var20, var24}, var28, var33, var30, var34, var13, var14, var12, 弟l.EAST);
      this.quads[5] = new Ш诶(new мв[]{var22, var23, var24, var25}, var30, var33, var31, var34, var13, var14, var12, 弟l.SOUTH);
   }
}
