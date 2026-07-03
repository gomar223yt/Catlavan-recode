package sg;

import catlavan.lib.optifine.Config;
import catlavan.module.render.AntiEffectsModule;
import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import catlavan.render.ShadersRender;
import catlavan.render.SmartAnimationTracker;
import catlavan.util.BiConsumerImpl;
import catlavan.util.Reflector;
import java.util.function.Supplier;
import org.apache.commons.lang3.tuple.Pair;

public class иВ implements Supplier {
   до TEXTURE_UNDERWATER;

   private static void renderTexture(西ж var0, Фн var1, MatrixStack var2) {
      if (SmartAnimationTracker.isSmartAnimationsActive()) {
         SmartAnimationTracker.addAnimatedTile(var1);
      }

      var0.getTextureManager().bindTexture(var1.getAtlasTexture().getTextureLocation());
      ЖБ var3 = Я3.getInstance().getBuffer();
      float var4 = 0.1F;
      float var5 = -1.0F;
      float var6 = 1.0F;
      float var7 = -1.0F;
      float var8 = 1.0F;
      float var9 = -0.5F;
      float var10 = var1.getMinU();
      float var11 = var1.getMaxU();
      float var12 = var1.getMinV();
      float var13 = var1.getMaxV();
      Ф8 var14 = var2.peek().getKey();
      var3.begin(7, лМ.POSITION_COLOR_TEX);
      var3.Х(var14, -1.0F, -1.0F, -0.5F).Х(0.1F, 0.1F, 0.1F, 1.0F).tex(var11, var13).endVertex();
      var3.Х(var14, 1.0F, -1.0F, -0.5F).Х(0.1F, 0.1F, 0.1F, 1.0F).tex(var10, var13).endVertex();
      var3.Х(var14, 1.0F, 1.0F, -0.5F).Х(0.1F, 0.1F, 0.1F, 1.0F).tex(var10, var12).endVertex();
      var3.Х(var14, -1.0F, 1.0F, -0.5F).Х(0.1F, 0.1F, 0.1F, 1.0F).tex(var11, var12).endVertex();
      var3.finishDrawing();
      Тж.draw(var3);
   }

   public static void renderOverlays(西ж var0, MatrixStack var1) {
      RenderSystem.disableDepthTest();
      п7 var2 = var0.player;
      if (!var2.noClip) {
         if (Reflector.fluidAttributesGetColor.3ч() && Reflector.field_Lsg7.3ч()) {
            Pair var6 = getOverlayBlock(var2);
            if (var6 != null) {
               Object var4 = Reflector.getStaticField(Reflector.overlayTypeBlockField);
               if (!Reflector.fluidAttributesGetColor.7(var2, var1, var4, var6.getLeft(), var6.getRight())) {
                  Фн var5 = (Фн)Reflector.invokeObject(
                     var0.getBlockRendererDispatcher().getBlockModelShapes(), Reflector.field_Lsg7, var6.getLeft(), var0.world, var6.getRight()
                  );
                  renderTexture(var0, var5, var1);
               }
            }
         } else {
            йщ var3 = getViewBlockingState(var2);
            if (var3 != null) {
               renderTexture(var0, var0.getBlockRendererDispatcher().getBlockModelShapes().getTexture(var3), var1);
            }
         }
      }

      if (!var0.player.isSpectator()) {
         if (var0.player.areEyesInFluid(оI.WATER) && !Reflector.forgeEventFactoryCanEntityDespawn.7(var2, var1)) {
            renderUnderwater(var0, var1);
         }

         if (var0.player.isBurning() && !Reflector.itemGetTags.7(var2, var1)) {
            renderFire(var0, var1);
         }
      }

      RenderSystem.clearBuffer();
   }

   private static Pair getOverlayBlock(М3 var0) {
      цМ$Л var1 = new цМ$Л();

      for (int var2 = 0; var2 < 8; var2++) {
         double var3 = var0.getPosX() + (double)(((float)((var2 >> 0) % 2) - 0.5F) * var0.getWidth() * 0.8F);
         double var5 = var0.getPosYEye() + (double)(((float)((var2 >> 1) % 2) - 0.5F) * 0.1F);
         double var7 = var0.getPosZ() + (double)(((float)((var2 >> 2) % 2) - 0.5F) * var0.getWidth() * 0.8F);
         var1.setPos(var3, var5, var7);
         йщ var9 = var0.world.getBlockState(var1);
         if (var9.getRenderType() != ЪН.INVISIBLE && var9.causesSuffocation(var0.world, var1)) {
            return Pair.of(var9, var1.toImmutable());
         }
      }

      return null;
   }

   private static void renderUnderwater(西ж var0, MatrixStack var1) {
      if (!Config.isShaders() || ShadersRender.isDeferredAvailable()) {
         RenderSystem.disableScissorTest();
         var0.getTextureManager().bindTexture(TEXTURE_UNDERWATER);
         if (SmartAnimationTracker.isSmartAnimationsActive()) {
            SmartAnimationTracker.markTileActive(var0.getTextureManager().getTexture(TEXTURE_UNDERWATER).getGlTextureId());
         }

         ЖБ var2 = Я3.getInstance().getBuffer();
         float var3 = var0.player.getBrightness();
         RenderSystem.clearDepth();
         RenderSystem.setupDefaultBlendFunc();
         float var4 = 4.0F;
         float var5 = -1.0F;
         float var6 = 1.0F;
         float var7 = -1.0F;
         float var8 = 1.0F;
         float var9 = -0.5F;
         float var10 = -var0.player.rotationYaw / 64.0F;
         float var11 = var0.player.rotationPitch / 64.0F;
         Ф8 var12 = var1.peek().getKey();
         var2.begin(7, лМ.POSITION_COLOR_TEX);
         var2.Х(var12, -1.0F, -1.0F, -0.5F).Х(var3, var3, var3, 0.1F).tex(4.0F + var10, 4.0F + var11).endVertex();
         var2.Х(var12, 1.0F, -1.0F, -0.5F).Х(var3, var3, var3, 0.1F).tex(0.0F + var10, 4.0F + var11).endVertex();
         var2.Х(var12, 1.0F, 1.0F, -0.5F).Х(var3, var3, var3, 0.1F).tex(0.0F + var10, 0.0F + var11).endVertex();
         var2.Х(var12, -1.0F, 1.0F, -0.5F).Х(var3, var3, var3, 0.1F).tex(4.0F + var10, 0.0F + var11).endVertex();
         var2.finishDrawing();
         Тж.draw(var2);
         RenderSystem.enableCull();
      }
   }

   public static void ЫЬ() {
      TEXTURE_UNDERWATER = new до("textures/misc/underwater.png");
   }

   private static void renderFire(西ж var0, MatrixStack var1) {
      if (!BiConsumerImpl.й.module62.enabled || !AntiEffectsModule.boolSettingsGroup.isCheckedByIndex(3)) {
         ЖБ var2 = Я3.getInstance().getBuffer();
         RenderSystem.genFramebuffers(519);
         RenderSystem.setLineSmooth(false);
         RenderSystem.clearDepth();
         RenderSystem.setupDefaultBlendFunc();
         RenderSystem.disableScissorTest();
         Фн var3 = 必Т.LOCATION_FIRE_1.getSprite();
         if (SmartAnimationTracker.isSmartAnimationsActive()) {
            SmartAnimationTracker.addAnimatedTile(var3);
         }

         var0.getTextureManager().bindTexture(var3.getAtlasTexture().getTextureLocation());
         float var4 = var3.getMinU();
         float var5 = var3.getMaxU();
         float var6 = (var4 + var5) / 2.0F;
         float var7 = var3.getMinV();
         float var8 = var3.getMaxV();
         float var9 = (var7 + var8) / 2.0F;
         float var10 = var3.getUvShrinkRatio();
         float var11 = УХ.lerp(var10, var4, var6);
         float var12 = УХ.lerp(var10, var5, var6);
         float var13 = УХ.lerp(var10, var7, var9);
         float var14 = УХ.lerp(var10, var8, var9);
         float var15 = 1.0F;

         for (int var16 = 0; var16 < 2; var16++) {
            var1.push();
            float var17 = -0.5F;
            float var18 = 0.5F;
            float var19 = -0.5F;
            float var20 = 0.5F;
            float var21 = -0.5F;
            var1.translate((double)((float)(-(var16 * 2 - 1)) * 0.24F), -0.3F, 0.0);
            var1.multiply(0с.YP.rotationDegrees((float)(var16 * 2 - 1) * 10.0F));
            Ф8 var22 = var1.peek().getKey();
            var2.begin(7, лМ.POSITION_COLOR_TEX);
            var2.Х(var22, -0.5F, -0.5F, -0.5F).Х(1.0F, 1.0F, 1.0F, 0.9F).tex(var12, var14).endVertex();
            var2.Х(var22, 0.5F, -0.5F, -0.5F).Х(1.0F, 1.0F, 1.0F, 0.9F).tex(var11, var14).endVertex();
            var2.Х(var22, 0.5F, 0.5F, -0.5F).Х(1.0F, 1.0F, 1.0F, 0.9F).tex(var11, var13).endVertex();
            var2.Х(var22, -0.5F, 0.5F, -0.5F).Х(1.0F, 1.0F, 1.0F, 0.9F).tex(var12, var13).endVertex();
            var2.finishDrawing();
            Тж.draw(var2);
            var1.pop();
         }

         RenderSystem.enableCull();
         RenderSystem.setLineSmooth(true);
         RenderSystem.genFramebuffers(515);
      }
   }

   private static йщ getViewBlockingState(М3 var0) {
      Pair var1 = getOverlayBlock(var0);
      return var1 == null ? null : (йщ)var1.getLeft();
   }
}
