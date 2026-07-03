package catlavan.render;

import catlavan.lib.optifine.Config;
import java.util.IdentityHashMap;
import java.util.Map;
import sg.OХ;
import sg.УХ;
import sg.Фн;
import sg.зЦ;
import sg.弟l;

public class NaturalTexturesTransformer implements OХ {
   public NaturalTexturesTransformer(String var1) {
      this.юЮ = 1;
      this.юв = false;
      this.й = new Map[8];
      if (var1.equals("4")) {
         this.юЮ = 4;
      } else if (var1.equals("2")) {
         this.юЮ = 2;
      } else if (var1.equals("F")) {
         this.юв = true;
      } else if (var1.equals("4F")) {
         this.юЮ = 4;
         this.юв = true;
      } else if (var1.equals("2F")) {
         this.юЮ = 2;
         this.юв = true;
      } else {
         Config.warn("NaturalTextures: Unknown type: " + var1);
      }
   }

   public boolean isEnabled() {
      return this.юЮ != 2 && this.юЮ != 4 ? this.юв : true;
   }

   private boolean isAtEdge(зЦ var1) {
      Фн var2 = var1.getSprite();
      float var3 = var2.getMinU();
      float var4 = var2.getMaxU();
      float var5 = var4 - var3;
      float var6 = var5 / 256.0F;
      float var7 = var2.getMinV();
      float var8 = var2.getMaxV();
      float var9 = var8 - var7;
      float var10 = var9 / 256.0F;
      int[] var11 = var1.getVertexData();
      int var12 = var11.length / 4;

      for (int var13 = 0; var13 < 4; var13++) {
         int var14 = var13 * var12;
         float var15 = Float.intBitsToFloat(var11[var14 + 4]);
         float var16 = Float.intBitsToFloat(var11[var14 + 4 + 1]);
         if (!this.isNearTexelEdge(var15, var3, var6) && !this.isNearTexelEdge(var15, var4, var6)) {
            return false;
         }

         if (!this.isNearTexelEdge(var16, var7, var10) && !this.isNearTexelEdge(var16, var8, var10)) {
            return false;
         }
      }

      return true;
   }

   private зЦ rotateQuadPrivate(зЦ var1, int var2, boolean var3) {
      int[] var4 = var1.getVertexData();
      int var5 = var1.getTintIndex();
      弟l var6 = var1.getFace();
      Фн var7 = var1.getSprite();
      boolean var8 = var1.applyDiffuseLighting();
      if (!this.isAtEdge(var1)) {
         var2 = 0;
      }

      var4 = this.rotateVertexData(var4, var2, var3);
      return new зЦ(var4, var5, var6, var7, var8);
   }

   private boolean isNearTexelEdge(float var1, float var2, float var3) {
      float var4 = УХ.abs(var1 - var2);
      return var4 < var3;
   }

   private int[] rotateVertexData(int[] var1, int var2, boolean var3) {
      int[] var4 = (int[])var1.clone();
      int var5 = 4 - var2;
      if (var3) {
         var5 += 3;
      }

      var5 %= 4;
      int var6 = var4.length / 4;

      for (int var7 = 0; var7 < 4; var7++) {
         int var8 = var7 * var6;
         int var9 = var5 * var6;
         var4[var9 + 4] = var1[var8 + 4];
         var4[var9 + 4 + 1] = var1[var8 + 4 + 1];
         if (var3) {
            if (--var5 < 0) {
               var5 = 3;
            }
         } else if (++var5 > 3) {
            var5 = 0;
         }
      }

      return var4;
   }

   public synchronized зЦ rotateQuad(зЦ var1, int var2, boolean var3) {
      int var4 = var2;
      if (var3) {
         var4 = var2 | 4;
      }

      if (var4 > 0 && var4 < this.й.length) {
         Object var5 = this.й[var4];
         if (var5 == null) {
            var5 = new IdentityHashMap(1);
            this.й[var4] = (Map)var5;
         }

         зЦ var6 = (зЦ)var5.get(var1);
         if (var6 == null) {
            var6 = this.rotateQuadPrivate(var1, var2, var3);
            var5.put(var1, var6);
         }

         return var6;
      } else {
         return var1;
      }
   }
}
