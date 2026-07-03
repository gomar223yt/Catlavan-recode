package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.lib.optifine.TextureUtils;
import catlavan.util.IntBuffer;
import java.lang.constant.Constable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import sg.3С;
import sg.Аж;
import sg.Фн;
import sg.ом;

public class TextureQuadProcessor implements Constable, Comparable {
   boolean[] seenSprites = new boolean[256];
   List quadGroups = new ArrayList();
   IntBuffer posBuffer = new IntBuffer(16);
   IntBuffer uvBuffer = new IntBuffer(16);
   int vertexCount;
   Фн[] sprites;
   boolean hasCustomSprite;
   Аж vertexData;

   private int processSprite(Фн var1, int var2) {
      this.posBuffer.reset();
      this.uvBuffer.reset();
      int var3 = -1;
      int var4 = -1;
      int var5 = this.vertexCount / 4;

      for (int var6 = var2; var6 < var5; var6++) {
         Фн var7 = this.sprites[var6];
         if (var7 == var1) {
            if (var4 < 0) {
               var4 = var6;
            }
         } else if (var4 >= 0) {
            this.extractQuadData(var4, var6);
            if (!this.hasCustomSprite) {
               this.quadGroups.add(new ом(var1, this.posBuffer.toArray(), this.uvBuffer.toArray()));
               return var6;
            }

            var4 = -1;
            if (var3 < 0) {
               var3 = var6;
            }
         }
      }

      if (var4 >= 0) {
         this.extractQuadData(var4, var5);
      }

      if (var3 < 0) {
         var3 = var5;
      }

      this.quadGroups.add(new ом(var1, this.posBuffer.toArray(), this.uvBuffer.toArray()));
      return var3;
   }

   private void extractQuadData(int var1, int var2) {
      int var3 = var2 - var1;
      if (var3 > 0) {
         int var4 = var1 * 4;
         int var5 = var3 * 4;
         this.posBuffer.put(var4);
         this.uvBuffer.put(var5);
      }
   }

   public 3С buildQuadList(int var1, Аж var2, Фн[] var3) {
      if (var3 == null) {
         return null;
      } else {
         this.vertexCount = var1;
         this.vertexData = var2;
         this.sprites = var3;
         this.hasCustomSprite = this.vertexData != RenderLayerCache.translucent;
         int var4 = Config.getAtlasTexture().getCountRegisteredSprites();
         if (this.seenSprites.length <= var4) {
            this.seenSprites = new boolean[var4 + 1];
         }

         Arrays.fill(this.seenSprites, false);
         this.quadGroups.clear();
         int var5 = 0;
         int var6 = -1;
         int var7 = this.vertexCount / 4;

         for (int var8 = 0; var8 < var7; var8++) {
            Фн var9 = this.sprites[var8];
            if (var9 != null) {
               int var10 = var9.getIndexInMap();
               if (!this.seenSprites[var10]) {
                  if (var9 == TextureUtils.grassSideOverlaySprite) {
                     if (var6 < 0) {
                        var6 = var8;
                     }
                  } else {
                     var8 = this.processSprite(var9, var8) - 1;
                     var5++;
                     if (this.hasCustomSprite) {
                        this.seenSprites[var10] = true;
                     }
                  }
               }
            }
         }

         if (var6 >= 0) {
            this.processSprite(TextureUtils.grassSideOverlaySprite, var6);
            var5++;
         }

         ом[] var12 = this.quadGroups.toArray(new ом[this.quadGroups.size()]);
         return new 3С(var12);
      }
   }
}
