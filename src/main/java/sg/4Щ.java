package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.CustomColors;
import catlavan.render.RenderSystem;
import catlavan.render.ShadersRender;

public class 4Щ implements AutoCloseable {
   boolean allowed = true;
   西ж client;
   до resourceLocation;
   0с tempVector;
   int MAX_BRIGHTNESS;
   boolean needsUpdate;
   boolean custom = false;
   float torchFlicker;
   Н3 nativeImage;
   х_ dynamicTexture;
   Шг entityRenderer;

   public void enableLightmap() {
      if (this.allowed) {
         RenderSystem.bindTexture(33986);
         RenderSystem.bindFramebuffer(5890);
         RenderSystem.enableDepthTest();
         float var1 = 0.00390625F;
         RenderSystem.scale3f(0.00390625F, 0.00390625F, 0.00390625F);
         RenderSystem.translate3f(8.0F, 8.0F, 8.0F);
         RenderSystem.bindFramebuffer(5888);
         this.client.getTextureManager().bindTexture(this.resourceLocation);
         RenderSystem.texParameterI(3553, 10241, 9729);
         RenderSystem.texParameterI(3553, 10240, 9729);
         RenderSystem.texParameterI(3553, 10242, 33071);
         RenderSystem.texParameterI(3553, 10243, 33071);
         RenderSystem.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
         RenderSystem.disableScissorTest();
         RenderSystem.bindTexture(33984);
         if (Config.isShaders()) {
            ShadersRender.beginWater();
         }
      }
   }

   public static int getLightBlock(int var0) {
      return (var0 & 65535) >> 4;
   }

   private 0с getTempVector3f(float var1, float var2, float var3) {
      this.tempVector.set(var1, var2, var3);
      return this.tempVector;
   }

   public static void п4() {
      MAX_BRIGHTNESS = packLight(15, 15);
   }

   private float invGamma(float var1) {
      float var2 = 1.0F - var1;
      return 1.0F - var2 * var2 * var2 * var2;
   }

   public boolean isAllowed() {
      return this.allowed;
   }

   private 0с getTempCopy(0с var1) {
      this.tempVector.set(var1.getX(), var1.getY(), var1.getZ());
      return this.tempVector;
   }

   public static int packLight(int var0, int var1) {
      return var0 << 4 | var1 << 20;
   }

   public void updateLightmap(float var1) {
      if (this.needsUpdate) {
         this.needsUpdate = false;
         this.client.getProfiler().startSection("lightTex");
         Э诶 var2 = this.client.world;
         if (var2 != null) {
            this.custom = false;
            if (Config.isAnimatedSmoke()) {
               boolean var3 = this.client.player.isPotionActive(кЕ.NIGHT_VISION) || this.client.player.isPotionActive(кЕ.CONDUIT_POWER);
               if (CustomColors.applyLightmapColor(var2, this.torchFlicker, this.nativeImage, var3, var1)) {
                  this.dynamicTexture.updateDynamicTexture();
                  this.needsUpdate = false;
                  this.client.getProfiler().endSection();
                  this.custom = true;
                  return;
               }
            }

            float var22 = var2.getSunBrightness(1.0F);
            float var4;
            if (var2.getTimeLightningFlash() > 0) {
               var4 = 1.0F;
            } else {
               var4 = var22 * 0.95F + 0.05F;
            }

            float var5 = this.client.player.getWaterBrightness();
            float var6;
            if (this.client.player.isPotionActive(кЕ.NIGHT_VISION)) {
               var6 = Шг.getNightVisionBrightness(this.client.player, var1);
            } else if (var5 > 0.0F && this.client.player.isPotionActive(кЕ.CONDUIT_POWER)) {
               var6 = var5;
            } else {
               var6 = 0.0F;
            }

            0с var7 = new 0с(var22, var22, 1.0F);
            var7.lerp(new 0с(1.0F, 1.0F, 1.0F), 0.35F);
            float var8 = this.torchFlicker + 1.5F;
            0с var9 = new 0с();

            for (int var10 = 0; var10 < 16; var10++) {
               for (int var11 = 0; var11 < 16; var11++) {
                  float var12 = this.getLightBrightness(var2, var10) * var4;
                  float var13 = this.getLightBrightness(var2, var11) * var8;
                  float var14 = var13 * ((var13 * 0.6F + 0.4F) * 0.6F + 0.4F);
                  float var15 = var13 * (var13 * var13 * 0.6F + 0.4F);
                  var9.set(var13, var14, var15);
                  if (var2.func_239132_a_().func_241684_d_()) {
                     var9.lerp(this.getTempVector3f(0.99F, 1.12F, 1.0F), 0.25F);
                  } else {
                     0с var16 = this.getTempCopy(var7);
                     var16.mul(var12);
                     var9.add(var16);
                     var9.lerp(this.getTempVector3f(0.75F, 0.75F, 0.75F), 0.04F);
                     if (this.entityRenderer.getBossColorModifier(var1) > 0.0F) {
                        float var17 = this.entityRenderer.getBossColorModifier(var1);
                        0с var18 = this.getTempCopy(var9);
                        var18.mul(0.7F, 0.6F, 0.6F);
                        var9.lerp(var18, var17);
                     }
                  }

                  var9.clamp(0.0F, 1.0F);
                  if (var6 > 0.0F) {
                     float var23 = Math.max(var9.getX(), Math.max(var9.getY(), var9.getZ()));
                     if (var23 < 1.0F) {
                        float var25 = 1.0F / var23;
                        0с var27 = this.getTempCopy(var9);
                        var27.mul(var25);
                        var9.lerp(var27, var6);
                     }
                  }

                  float var24 = (float)this.client.gameSettings.gamma;
                  0с var26 = this.getTempCopy(var9);
                  var26.apply(this::invGamma);
                  var9.lerp(var26, var24);
                  var9.lerp(this.getTempVector3f(0.75F, 0.75F, 0.75F), 0.04F);
                  var9.clamp(0.0F, 1.0F);
                  var9.mul(255.0F);
                  short var28 = 255;
                  int var19 = (int)var9.getX();
                  int var20 = (int)var9.getY();
                  int var21 = (int)var9.getZ();
                  this.nativeImage.setPixelRGBA(var11, var10, 0xFF000000 | var21 << 16 | var20 << 8 | var19);
               }
            }

            this.dynamicTexture.updateDynamicTexture();
            this.client.getProfiler().endSection();
         }
      }
   }

   private float getLightBrightness(Вг var1, int var2) {
      return var1.getDimensionType().getAmbientLight(var2);
   }

   public static int getLightSky(int var0) {
      return var0 >> 20 & 65535;
   }

   public void tick() {
      this.torchFlicker = (float)((double)this.torchFlicker + (Math.random() - Math.random()) * Math.random() * Math.random() * 0.1);
      this.torchFlicker = (float)((double)this.torchFlicker * 0.9);
      this.needsUpdate = true;
   }

   public void disableLightmap() {
      RenderSystem.bindTexture(33986);
      RenderSystem.enableTexture();
      RenderSystem.bindTexture(33984);
      if (Config.isShaders()) {
         ShadersRender.endTranslucent();
      }
   }

   public boolean isCustom() {
      return this.custom;
   }

   public _Щ/* $VF was: 4Щ*/(Шг var1, 西ж var2) {
      this.tempVector = new 0с();
      this.entityRenderer = var1;
      this.client = var2;
      this.dynamicTexture = new х_(16, 16, false);
      this.resourceLocation = this.client.getTextureManager().getDynamicTextureLocation("light_map", this.dynamicTexture);
      this.nativeImage = this.dynamicTexture.getTextureData();

      for (int var3 = 0; var3 < 16; var3++) {
         for (int var4 = 0; var4 < 16; var4++) {
            this.nativeImage.setPixelRGBA(var4, var3, -1);
         }
      }

      this.dynamicTexture.updateDynamicTexture();
   }

   @Override
   public void close() {
      this.dynamicTexture.close();
   }

   public void setAllowed(boolean var1) {
      this.allowed = var1;
   }
}
