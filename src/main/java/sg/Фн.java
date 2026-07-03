package sg;

import catlavan.lib.optifine.Config;
import catlavan.lib.optifine.TextureUtils;
import catlavan.render.GlStateManager;
import catlavan.render.RenderSystem;
import catlavan.render.ShadersRender;
import catlavan.render.SmartAnimationTracker;
import catlavan.util.IntRectCallback;
import catlavan.util.SynchronizedCounter;
import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

public class Фн implements э2, AutoCloseable {
   static до BLOCK_ATLAS;
   int y;
   ХЕ atlasTexture;
   Йу resourceManager;
   int mipmapLevels;
   int sheetWidth;
   int sheetHeight;
   int x;
   boolean terrain;
   boolean multiTexture;
   boolean isSpriteSingle;
   Фн spriteSingle;
   ТГ animationMetadata;
   boolean usesParentAnimationTime;
   float minV;
   2Ч spriteInfo;
   boolean shaders;
   Фн spriteNormal;
   Фн spriteSpecular;
   float maxV;
   float maxU;
   float minU;
   int glSpriteTextureId;
   float baseU;
   float baseV;
   int indexInMap = -1;
   1l spriteShadersType;
   Фн spriteEmissive;
   boolean isSpriteEmissive;
   int animationIndex;
   boolean animationActive;
   int[] framesX;
   int[] framesY;
   Н3[] frames;
   ьЬ interpolationData;
   int tickCounter;
   int frameCounter;

   @Override
   public void close() {
      for (Н3 var4 : this.frames) {
         if (var4 != null) {
            var4.close();
         }
      }

      if (this.interpolationData != null) {
         this.interpolationData.close();
      }

      if (this.spriteSingle != null) {
      }

      if (this.spriteNormal != null) {
         this.spriteNormal.close();
      }

      if (this.spriteSpecular != null) {
         this.spriteSpecular.close();
      }
   }

   public void uploadMipmaps() {
      this.uploadFrames(0);
   }

   public int getFrameCount() {
      return this.framesX.length;
   }

   public int getAnimationIndex() {
      return this.animationIndex;
   }

   public boolean isAnimationActive() {
      return this.animationActive;
   }

   @Override
   public String toString() {
      int var1 = this.framesX.length;
      return "TextureAtlasSprite{name='"
         + this.spriteInfo.spriteLocation
         + "', frameCount="
         + var1
         + ", x="
         + this.x
         + ", y="
         + this.y
         + ", height="
         + this.spriteInfo.spriteHeight
         + ", width="
         + this.spriteInfo.spriteWidth
         + ", u0="
         + this.minU
         + ", u1="
         + this.maxU
         + ", v0="
         + this.minV
         + ", v1="
         + this.maxV
         + "}";
   }

   public float getUnInterpolatedV(float var1) {
      float var2 = this.maxV - this.minV;
      return (var1 - this.minV) / var2 * 16.0F;
   }

   protected Фн(ХЕ var1, 2Ч var2, int var3, int var4, int var5, int var6, int var7, Н3 var8) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, (1l)null);
   }

   private void fixTransparentColor(Н3 var1) {
      int[] var2 = new int[var1.getWidth() * var1.getHeight()];
      var1.getBufferRGBA().get(var2);
      this.fixTransparentColor(var2);
      var1.getBufferRGBA().put(var2);
   }

   public float getUvShrinkRatio() {
      float var1 = 4.0F / this.getAtlasSize();
      float var2 = getShrinkRatio(this.getAtlasTexture(), var1, var1);
      return var2 != -1.0F ? var2 : var1;
   }

   public float getUnInterpolatedU(float var1) {
      float var2 = this.maxU - this.minU;
      return (var1 - this.minU) / var2 * 16.0F;
   }

   public float getInterpolatedU(double var1) {
      float var3 = this.maxU - this.minU;
      return this.minU + var3 * (float)var1 / 16.0F;
   }

   private void uploadFrames(int var1, int var2, Н3[] var3) {
      boolean var4 = false;
      boolean var5 = this.isSpriteSingle;

      for (int var6 = 0; var6 < var3.length && this.getWidth() >> var6 > 0 && this.getHeight() >> var6 > 0; var6++) {
         var3[var6]
            .uploadTextureSub(
               var6,
               this.x >> var6,
               this.y >> var6,
               var1 >> var6,
               var2 >> var6,
               this.spriteInfo.spriteWidth >> var6,
               this.spriteInfo.spriteHeight >> var6,
               var4,
               var5,
               var3.length > 1,
               false
            );
      }
   }

   private void uploadFrames(int var1) {
      int var2 = this.framesX[var1] * this.spriteInfo.spriteWidth;
      int var3 = this.framesY[var1] * this.spriteInfo.spriteHeight;
      this.uploadFrames(var2, var3, this.frames);
   }

   public void bindSpriteTexture() {
      if (this.glSpriteTextureId < 0) {
         this.glSpriteTextureId = вO.generateTextureId();
         вO.prepareImage(this.glSpriteTextureId, this.mipmapLevels, this.getWidth(), this.getHeight());
         boolean var1 = this.atlasTexture.isTextureBlend(this.spriteShadersType);
         if (var1) {
            TextureUtils.setupAnisotropicFiltering();
         } else {
            GlStateManager.texParameterf(3553, 34046, 1.0F);
            int var2 = this.mipmapLevels > 0 ? 9984 : 9728;
            GlStateManager.texParameteri(3553, 10241, var2);
            GlStateManager.texParameteri(3553, 10240, 9728);
         }
      }

      TextureUtils.bindTexture(this.glSpriteTextureId);
   }

   public void update(Йу var1) {
      this.resourceManager = var1;
      this.updateIndexInMap(this.atlasTexture.getCounterIndexInMap());
      this.setTerrain(this.atlasTexture.isTerrain());
   }

   public boolean isPixelTransparent(int var1, int var2, int var3) {
      return (
            this.frames[0].getPixelRGBA(var2 + this.framesX[var1] * this.spriteInfo.spriteWidth, var3 + this.framesY[var1] * this.spriteInfo.spriteHeight)
                  >> 24
               & 0xFF
         )
         == 0;
   }

   public boolean isTerrain() {
      return this.terrain;
   }

   public float getMinU() {
      return this.minU;
   }

   public Н3[] getMipmapImages() {
      return this.frames;
   }

   public Фн(до var1) {
      this.glSpriteTextureId = -1;
      this.spriteSingle = null;
      this.isSpriteSingle = false;
      this.mipmapLevels = 0;
      this.spriteNormal = null;
      this.spriteSpecular = null;
      this.spriteShadersType = null;
      this.spriteEmissive = null;
      this.isSpriteEmissive = false;
      this.animationIndex = -1;
      this.animationActive = false;
      this.usesParentAnimationTime = false;
      this.atlasTexture = null;
      this.spriteInfo = new 2Ч(var1, 0, 0, (ТГ)null);
      this.animationMetadata = null;
      this.frames = null;
      this.framesX = new int[0];
      this.framesY = new int[0];
      this.interpolationData = null;
      this.x = 0;
      this.y = 0;
      this.minU = 0.0F;
      this.maxU = 0.0F;
      this.minV = 0.0F;
      this.maxV = 0.0F;
   }

   public ТГ getAnimationMetadata() {
      return this.animationMetadata;
   }

   public int getPixelRGBA(int var1, int var2, int var3) {
      return this.frames[0].getPixelRGBA(var2 + this.framesX[var1] * this.getWidth(), var3 + this.framesY[var1] * this.getHeight());
   }

   public static void ЭЭс() {
      BLOCK_ATLAS = new до("textures/atlas/blocks.png");
   }

   public int getOriginY() {
      return this.y;
   }

   public 5г wrapBuffer(5г var1) {
      if (this.getName() == TextureUtils.EMPTY_CTM_LOCATION) {
         _щ var2 = var1.getRenderTypeBuffer();
         if (var2 != null) {
            return var2.getDummyBuffer();
         }
      }

      return new И衣(var1, this);
   }

   public Фн makeSpriteShaders(1l var1, int var2, ТГ var3) {
      String var4 = var1.ьТ();
      до var5 = new до(this.getName().getNamespace(), this.getName().getPath() + var4);
      до var6 = this.atlasTexture.getSpritePath(var5);
      Фн var7 = null;
      if (this.resourceManager.hasResource(var6)) {
         Ьо var8 = this.resourceManager.getResource(var6);
         Ьо var9 = this.resourceManager.getResource(var6);
         Ян var10 = new Ян(var6.toString(), var9.getInputStream());
         ТГ var11 = (ТГ)var8.getMetadata(ТГ.SERIALIZER);
         if (var11 == null) {
            var11 = ТГ.EMPTY;
         }

         Pair var12 = var11.getSpriteSize(var10.width, var10.height);
         2Ч var13 = new 2Ч(var5, (Integer)var12.getFirst(), (Integer)var12.getSecond(), var11);
         Н3 var14 = Н3.read(var8.getInputStream());
         if (var14.getWidth() != this.getWidth()) {
            Н3 var15 = TextureUtils.scaleNativeImage(var14, this.getWidth());
            if (var15 != var14) {
               double var16 = 1.0 * (double)this.getWidth() / (double)var14.getWidth();
               var14.close();
               var14 = var15;
               var13 = new 2Ч(
                  var5, (int)((double)((Integer)var12.getFirst()).intValue() * var16), (int)((double)((Integer)var12.getSecond()).intValue() * var16), var11
               );
            }
         }

         var7 = new Фн(this.atlasTexture, var13, this.mipmapLevels, this.sheetWidth, this.sheetHeight, this.x, this.y, var14, var1);
         if (var8 != null) {
            var8.close();
         }
      }

      if (var7 == null) {
         Н3 var18 = new Н3(this.getWidth(), this.getHeight(), false);
         int var19 = TextureUtils.swapRgbaChannels(var2);
         var18.fillAreaRGBA(0, 0, var18.getWidth(), var18.getHeight(), var19);
         2Ч var20 = new 2Ч(var5, this.getWidth(), this.getHeight(), ТГ.EMPTY);
         var7 = new Фн(this.atlasTexture, var20, this.mipmapLevels, this.sheetWidth, this.sheetHeight, this.x, this.y, var18, var1);
      }

      if (this.terrain && this.multiTexture && !this.isSpriteSingle) {
         var7.spriteSingle = var7.makeSpriteSingle();
      }

      var7.usesParentAnimationTime = matchesTiming(var7.animationMetadata, var3);
      return var7;
   }

   private void fixTransparentColor(int[] var1) {
      if (var1 != null) {
         long var2 = 0L;
         long var4 = 0L;
         long var6 = 0L;
         long var8 = 0L;

         for (int var10 = 0; var10 < var1.length; var10++) {
            int var11 = var1[var10];
            int var12 = var11 >> 24 & 0xFF;
            if (var12 >= 16) {
               int var13 = var11 >> 16 & 0xFF;
               int var14 = var11 >> 8 & 0xFF;
               int var15 = var11 & 0xFF;
               var2 += (long)var13;
               var4 += (long)var14;
               var6 += (long)var15;
               var8++;
            }
         }

         if (var8 > 0L) {
            int var17 = (int)(var2 / var8);
            int var18 = (int)(var4 / var8);
            int var19 = (int)(var6 / var8);
            int var20 = var17 << 16 | var18 << 8 | var19;

            for (int var21 = 0; var21 < var1.length; var21++) {
               int var22 = var1[var21];
               int var16 = var22 >> 24 & 0xFF;
               if (var16 <= 16) {
                  var1[var21] = var20;
               }
            }
         }
      }
   }

   public float getMinV() {
      return this.minV;
   }

   public int getHeight() {
      return this.spriteInfo.spriteHeight;
   }

   private void setTerrain(boolean var1) {
      this.terrain = var1;
      this.multiTexture = false;
      this.shaders = false;
      if (this.spriteSingle != null) {
         this.deleteSpriteTexture();
         this.spriteSingle = null;
      }

      if (this.spriteNormal != null) {
         if (this.spriteNormal.spriteSingle != null) {
            this.spriteNormal.deleteSpriteTexture();
         }

         this.spriteNormal.close();
         this.spriteNormal = null;
      }

      if (this.spriteSpecular != null) {
         if (this.spriteSpecular.spriteSingle != null) {
            this.spriteSpecular.deleteSpriteTexture();
         }

         this.spriteSpecular.close();
         this.spriteSpecular = null;
      }

      this.multiTexture = Config.isFogEnabled();
      this.shaders = Config.isShaders();
      if (this.terrain && this.multiTexture && !this.isSpriteSingle) {
         this.spriteSingle = this.makeSpriteSingle();
      }

      if (this.shaders && !this.isSpriteSingle) {
         if (this.spriteNormal == null && ShadersRender.oldHandLightSettingEnabled) {
            this.spriteNormal = this.makeSpriteShaders(1l.NORMAL, -8421377, this.animationMetadata);
         }

         if (this.spriteSpecular == null && ShadersRender.enableFrustumCulling) {
            this.spriteSpecular = this.makeSpriteShaders(1l.SPECULAR, 0, this.animationMetadata);
         }
      }
   }

   public double getSpriteV16(float var1) {
      float var2 = this.maxV - this.minV;
      return (double)((var1 - this.minV) / var2 * 16.0F);
   }

   public Фн makeSpriteSingle() {
      Фн var1 = new Фн(this);
      var1.isSpriteSingle = true;
      return var1;
   }

   public float getMaxV() {
      return this.maxV;
   }

   public до getName() {
      return this.spriteInfo.spriteLocation;
   }

   public boolean hasAnimationMetadata() {
      return this.animationMetadata.getFrameCount() > 1;
   }

   private static boolean matchesTiming(ТГ var0, ТГ var1) {
      if (var0 == var1) {
         return true;
      } else if (var0 != null && var1 != null) {
         if (var0.getFrameTime() != var1.getFrameTime()) {
            return false;
         } else if (var0.isInterpolate() != var1.isInterpolate()) {
            return false;
         } else if (var0.getFrameCount() != var1.getFrameCount()) {
            return false;
         } else {
            for (int var2 = 0; var2 < var0.getFrameCount(); var2++) {
               if (var0.getFrameTimeSingle(var2) != var1.getFrameTimeSingle(var2)) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public double getSpriteU16(float var1) {
      float var2 = this.maxU - this.minU;
      return (double)((var1 - this.minU) / var2 * 16.0F);
   }

   public void deleteSpriteTexture() {
      if (this.glSpriteTextureId >= 0) {
         вO.releaseTextureId(this.glSpriteTextureId);
         this.glSpriteTextureId = -1;
      }
   }

   public static float getShrinkRatio(ХЕ var0, float var1, float var2) {
      return var0.getTextureLocation().equals(BLOCK_ATLAS) && var1 == var2 ? 0.0F : -1.0F;
   }

   private float getAtlasSize() {
      float var1 = (float)this.spriteInfo.spriteWidth / (this.maxU - this.minU);
      float var2 = (float)this.spriteInfo.spriteHeight / (this.maxV - this.minV);
      return Math.max(var2, var1);
   }

   public float toSingleU(float var1) {
      var1 -= this.baseU;
      float var2 = (float)this.sheetWidth / (float)this.getWidth();
      return var1 * var2;
   }

   public int getOriginX() {
      return this.x;
   }

   public float getMaxU() {
      return this.maxU;
   }

   public float toSingleV(float var1) {
      var1 -= this.baseV;
      float var2 = (float)this.sheetHeight / (float)this.getHeight();
      return var1 * var2;
   }

   protected Фн(ХЕ var1, 2Ч var2, int var3, int var4, int var5, int var6, int var7, Н3 var8, 1l var9) {
      this.glSpriteTextureId = -1;
      this.spriteSingle = null;
      this.isSpriteSingle = false;
      this.mipmapLevels = 0;
      this.spriteNormal = null;
      this.spriteSpecular = null;
      this.spriteShadersType = null;
      this.spriteEmissive = null;
      this.isSpriteEmissive = false;
      this.animationIndex = -1;
      this.animationActive = false;
      this.usesParentAnimationTime = false;
      this.atlasTexture = var1;
      ТГ var10 = var2.spriteAnimationMetadata;
      int var11 = var2.spriteWidth;
      int var12 = var2.spriteHeight;
      this.x = var6;
      this.y = var7;
      this.minU = (float)var6 / (float)var4;
      this.maxU = (float)(var6 + var11) / (float)var4;
      this.minV = (float)var7 / (float)var5;
      this.maxV = (float)(var7 + var12) / (float)var5;
      if (var2.scaleFactor > 1.0) {
         int var13 = (int)Math.round((double)var8.getWidth() * var2.scaleFactor);
         Н3 var14 = TextureUtils.scaleNativeImage(var8, var13);
         if (var14 != var8) {
            var8.close();
            var8 = var14;
         }
      }

      this.spriteShadersType = var9;
      IntRectCallback var22 = this.atlasTexture.getShadersColorBlender(this.spriteShadersType);
      if (this.spriteShadersType == null && !var2.getSpriteLocation().getPath().endsWith("_leaves")) {
         this.fixTransparentColor(var8);
      }

      int var15 = var8.getWidth() / var10.getFrameWidth(var11);
      int var16 = var8.getHeight() / var10.getFrameHeight(var12);
      if (var10.getFrameCount() > 0) {
         int var17 = var10.getFrameIndexSet().stream().max(Integer::compareTo).get() + 1;
         this.framesX = new int[var17];
         this.framesY = new int[var17];
         Arrays.fill(this.framesX, -1);
         Arrays.fill(this.framesY, -1);

         for (int var19 : var10.getFrameIndexSet()) {
            if (var19 >= var15 * var16) {
               throw new RuntimeException("invalid frameindex " + var19);
            }

            int var20 = var19 / var15;
            int var21 = var19 % var15;
            this.framesX[var19] = var21;
            this.framesY[var19] = var20;
         }
      } else {
         ArrayList var23 = Lists.newArrayList();
         int var24 = var15 * var16;
         this.framesX = new int[var24];
         this.framesY = new int[var24];

         for (int var25 = 0; var25 < var16; var25++) {
            for (int var26 = 0; var26 < var15; var26++) {
               int var27 = var25 * var15 + var26;
               this.framesX[var27] = var26;
               this.framesY[var27] = var25;
               var23.add(new Ух(var27, -1));
            }
         }

         var10 = new ТГ(var23, var11, var12, var10.getFrameTime(), var10.isInterpolate());
      }

      this.spriteInfo = new 2Ч(var2.spriteLocation, var11, var12, var10);
      this.animationMetadata = var10;
      this.frames = ЦЯ.generateMipmaps(var8, var3, var22);
      if (var10.isInterpolate()) {
         this.interpolationData = new ьЬ(this, var2, var3);
      } else {
         this.interpolationData = null;
      }

      this.mipmapLevels = var3;
      this.baseU = Math.min(this.minU, this.maxU);
      this.baseV = Math.min(this.minV, this.maxV);
      this.sheetWidth = var4;
      this.sheetHeight = var5;
   }

   public void updateIndexInMap(SynchronizedCounter var1) {
      if (this.indexInMap < 0) {
         if (this.atlasTexture != null) {
            Фн var2 = this.atlasTexture.getRegisteredSprite(this.getName());
            if (var2 != null) {
               this.indexInMap = var2.getIndexInMap();
            }
         }

         if (this.indexInMap < 0) {
            this.indexInMap = var1.getAndIncrement();
         }
      }
   }

   public int getIndexInMap() {
      return this.indexInMap;
   }

   public void updateAnimation() {
      if (this.animationMetadata != null) {
         this.animationActive = SmartAnimationTracker.isSmartAnimationsActive() ? SmartAnimationTracker.isAnimated(this) : true;
         if (this.animationMetadata.getFrameCount() <= 1) {
            this.animationActive = false;
         }

         if (this.spriteSingle != null && this.spriteSingle.usesParentAnimationTime) {
            this.spriteSingle.tickCounter = this.tickCounter;
            this.spriteSingle.frameCounter = this.frameCounter;
         }

         if (this.spriteNormal != null && this.spriteNormal.usesParentAnimationTime) {
            this.spriteNormal.tickCounter = this.tickCounter;
            this.spriteNormal.frameCounter = this.frameCounter;
         }

         if (this.spriteSpecular != null && this.spriteSpecular.usesParentAnimationTime) {
            this.spriteSpecular.tickCounter = this.tickCounter;
            this.spriteSpecular.frameCounter = this.frameCounter;
         }

         this.tickCounter++;
         if (this.tickCounter >= this.animationMetadata.getFrameTimeSingle(this.frameCounter)) {
            int var1 = this.animationMetadata.getFrameIndex(this.frameCounter);
            int var2 = this.animationMetadata.getFrameCount() == 0 ? this.getFrameCount() : this.animationMetadata.getFrameCount();
            this.frameCounter = (this.frameCounter + 1) % var2;
            this.tickCounter = 0;
            int var3 = this.animationMetadata.getFrameIndex(this.frameCounter);
            if (!this.animationActive) {
               return;
            }

            if (var1 != var3 && var3 >= 0 && var3 < this.getFrameCount()) {
               this.uploadFrames(var3);
            }
         } else if (this.interpolationData != null) {
            if (!this.animationActive) {
               return;
            }

            if (!RenderSystem.isOnRenderThread()) {
               RenderSystem.glObjectLabel(() -> this.interpolationData.uploadInterpolated());
            } else {
               this.interpolationData.uploadInterpolated();
            }
         }
      }
   }

   public ХЕ getAtlasTexture() {
      return this.atlasTexture;
   }

   public void setAnimationIndex(int var1) {
      this.animationIndex = var1;
      if (this.spriteSingle != null) {
         this.spriteSingle.setAnimationIndex(var1);
      }

      if (this.spriteNormal != null) {
         this.spriteNormal.setAnimationIndex(var1);
      }

      if (this.spriteSpecular != null) {
         this.spriteSpecular.setAnimationIndex(var1);
      }
   }

   private Фн(Фн var1) {
      this.glSpriteTextureId = -1;
      this.spriteSingle = null;
      this.isSpriteSingle = false;
      this.mipmapLevels = 0;
      this.spriteNormal = null;
      this.spriteSpecular = null;
      this.spriteShadersType = null;
      this.spriteEmissive = null;
      this.isSpriteEmissive = false;
      this.animationIndex = -1;
      this.animationActive = false;
      this.usesParentAnimationTime = false;
      this.atlasTexture = var1.atlasTexture;
      2Ч var2 = var1.spriteInfo;
      до var3 = var2.getSpriteLocation();
      до var4 = new до(var3.getNamespace(), var3.getPath() + ".sprite_single");
      int var5 = var2.getSpriteWidth();
      int var6 = var2.getSpriteHeight();
      ТГ var7 = var2.getSpriteAnimationMetadata();
      this.spriteInfo = new 2Ч(var4, var5, var6, var7);
      this.animationMetadata = var1.animationMetadata;
      this.usesParentAnimationTime = true;
      this.frames = var1.frames;
      this.framesX = var1.framesX;
      this.framesY = var1.framesY;
      if (var1.interpolationData != null) {
         this.interpolationData = new ьЬ(this, var1.interpolationData.images);
      } else {
         this.interpolationData = null;
      }

      this.x = 0;
      this.y = 0;
      this.minU = 0.0F;
      this.maxU = 1.0F;
      this.minV = 0.0F;
      this.maxV = 1.0F;
      this.frameCounter = var1.frameCounter;
      this.tickCounter = var1.tickCounter;
      this.indexInMap = var1.indexInMap;
      this.baseU = var1.baseU;
      this.baseV = var1.baseV;
      this.sheetWidth = var1.sheetWidth;
      this.sheetHeight = var1.sheetHeight;
      this.isSpriteSingle = true;
      this.mipmapLevels = var1.mipmapLevels;
      this.animationIndex = var1.animationIndex;
      this.animationActive = var1.animationActive;
   }

   public int getWidth() {
      return this.spriteInfo.spriteWidth;
   }

   public float getInterpolatedV(double var1) {
      float var3 = this.maxV - this.minV;
      return this.minV + var3 * (float)var1 / 16.0F;
   }
}
