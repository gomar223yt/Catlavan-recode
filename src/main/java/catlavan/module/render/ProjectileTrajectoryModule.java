package catlavan.module.render;

import S5iauy.Xe8;
import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventData;
import catlavan.font.CustomFontRenderer;
import catlavan.font.FontManager;
import catlavan.module.Module;
import catlavan.render.RenderSystem;
import catlavan.render.RenderUtil;
import catlavan.util.ColorUtil3;
import catlavan.util.McContextHolder;
import catlavan.util.WorldToScreenUtil;
import java.awt.Color;
import java.text.DecimalFormat;
import org.lwjgl.opengl.GL11;
import sg.8衣;
import sg.Ды;
import sg.ЖБ;
import sg.Л;
import sg.Тж;
import sg.Тк;
import sg.ЪЮ;
import sg.ЮБ;
import sg.до;
import sg.жФ;
import sg.кШ;
import sg.лМ;
import sg.мЕ;
import sg.оТ;
import sg.ры;
import sg.ф9;
import sg.ч7;
import sg.弟诶;
import sg.衣х;
import sg.西ж;

public class ProjectileTrajectoryModule extends Module implements McContextHolder {
   static MultiBoxSetting settingsGroup;
   static 西ж mc;
   float lastRenderX;
   float lastRenderY;
   float timePerTick;
   DecimalFormat timeFormat;
   float labelPaddingX;
   float labelHeight;
   float labelOffsetY;
   float labelAlphaRadius;
   String enderPearlTexture;
   String arrowTexture;
   String tridentTexture;
   float iconOffsetX;
   float iconOffsetY;
   float iconScale;
   float textOffsetX;
   float textOffsetY;
   static ЖБ bufferBuilder;
   double waterDragFactor;
   double airDragFactor;
   double pearlGravity;
   double normalGravity;
   String moduleCategoryName;
   String moduleDisplayName;
   String optionEnderPearlName;
   String optionTridentName;
   String optionArrowsName;
   String unusedStr0;
   String unusedStr1;
   String unusedStr2;
   String timeFormatPattern;

   public ProjectileTrajectoryModule() {
      this.addSettings(new AbstractModuleSetting[]{settingsGroup});
   }

   private float[] getColorForTick(int var1) {
      int var2 = new Color(255, 255, 255, 255).getRGB();
      return ColorUtil3.toFloatArray(var2);
   }

   private boolean hasBlockBetween(Ды var1, Ды var2) {
      жФ var3 = new жФ(var2, var1, Тк.COLLIDER, Л.NONE, mc.player);
      8衣 var4 = mc.world.rayTraceBlocks(var3);
      return var4.getType() == ч7.BLOCK;
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof RenderEventData) {
         RenderEventData var2 = (RenderEventData)var1;
         if (var2.is2D()) {
            for (ЪЮ var4 : mc.world.getAllEntities()) {
               if (this.isProjectileMoving(var4)) {
                  boolean var5 = false;
                  if (settingsGroup.isCheckedByIndex(0) && var4 instanceof 弟诶) {
                     var5 = true;
                  }

                  if (settingsGroup.isCheckedByIndex(1) && var4 instanceof ры) {
                     var5 = true;
                  }

                  if (settingsGroup.isCheckedByIndex(2) && var4 instanceof ЮБ) {
                     var5 = true;
                  }

                  if (var5) {
                     Ды var6 = var4.getPositionVec();
                     Ды var7 = var4.getMotion();
                     Ды var8 = var6;
                     int var9 = 0;

                     for (int var10 = 0; var10 <= 300; var10++) {
                        var9++;
                        var8 = var6;
                        var6 = var6.add(var7);
                        var7 = this.applyDragAndGravity(var4, var7);
                        if (this.hasBlockBetween(var6, var8) || var6.y <= 0.0) {
                           break;
                        }
                     }

                     ф9 var25 = var4 instanceof 弟诶 ? оТ.ENDER_PEARL : (var4 instanceof ЮБ ? оТ.ARROW : оТ.TRIDENT);
                     衣х var11 = WorldToScreenUtil.worldToScreen(var8.x, var8.y, var8.z);
                     if (var11.x != lastRenderX || var11.y != lastRenderY) {
                        float var12 = (float)var9 * timePerTick;
                        CustomFontRenderer var13 = FontManager.fontsSize18[12];
                        String var14 = Xe8.о<"makeConcatWithConstants">(timeFormat.format((double)var12));
                        float var15 = var13.measureStringWidth(var14) + labelPaddingX;
                        float var16 = labelHeight;
                        float var17 = var11.x - var15 / 2.0F;
                        float var18 = var11.y + labelOffsetY;
                        RenderUtil.drawSimpleRoundedRect(var17, var18, var15, var16, labelAlphaRadius, new Color(12, 12, 12, 180).getRGB());
                        if (var25 == оТ.ENDER_PEARL) {
                           new до(enderPearlTexture);
                        } else if (var25 == оТ.ARROW) {
                           new до(arrowTexture);
                        } else {
                           new до(tridentTexture);
                        }

                        мЕ var20 = new мЕ(var25);
                        кШ.О(var20, var17 + iconOffsetX, var18 + iconOffsetY, false, true, iconScale);
                        var13.drawString(
                           var2.renderType,
                           var14,
                           (double)(var17 + textOffsetX),
                           (double)(var18 + var16 / 2.0F - textOffsetY),
                           new Color(255, 255, 255, 255).getRGB()
                        );
                     }
                  }
               }
            }
         }
      }

      if (var1 instanceof RenderEventData) {
         RenderEventData var21 = (RenderEventData)var1;
         if (((RenderEventData)var1).is3D()) {
            RenderSystem.disableDepthMask();
            RenderSystem.translated3dAlt(-mc.getRenderManager().renderPosX(), -mc.getRenderManager().renderPosY(), -mc.getRenderManager().renderPosZ());
            RenderSystem.clearDepth();
            RenderSystem.enableTexture();
            RenderSystem.enableLineSmooth();
            GL11.glEnable(2848);
            RenderSystem.shaderFogDensity(1.0F);
            bufferBuilder.begin(1, лМ.POSITION_COLOR);

            for (ЪЮ var23 : mc.world.getAllEntities()) {
               boolean var24 = false;
               if (var23 instanceof 弟诶 && settingsGroup.isCheckedByIndex(0)) {
                  var24 = true;
               }

               if (var23 instanceof ры && settingsGroup.isCheckedByIndex(1)) {
                  var24 = true;
               }

               if (var23 instanceof ЮБ && settingsGroup.isCheckedByIndex(2)) {
                  var24 = true;
               }

               if (var24) {
                  this.renderProjectileLine(var23, var21);
               }
            }

            bufferBuilder.finishDrawing();
            Тж.draw(bufferBuilder);
            RenderSystem.enableScissor();
            RenderSystem.disableScissorTest();
            RenderSystem.enableCull();
            GL11.glDisable(2848);
            RenderSystem.disablePolygonOffset();
         }
      }
   }

   private Ды applyDragAndGravity(ЪЮ var1, Ды var2) {
      Ды var3;
      if (var1.isInWater()) {
         var3 = var2.scale(waterDragFactor);
      } else {
         var3 = var2.scale(airDragFactor);
      }

      if (!var1.hasNoGravity()) {
         var3.y = var3.y - (var1 instanceof 弟诶 ? pearlGravity : normalGravity);
      }

      return var3;
   }

   private void renderProjectileLine(ЪЮ var1, RenderEventData var2) {
      Ды var3 = var1.getPositionVec().add(0.0, 0.0, 0.0);
      Ды var4 = var1.getMotion();

      for (int var6 = 0; var6 <= 300; var6++) {
         Ды var5 = var3;
         var3 = var3.add(var4);
         var4 = this.applyDragAndGravity(var1, var4);
         if (this.hasBlockBetween(var3.add(0.0, 1.0, 0.0), var5.add(0.0, 1.0, 0.0)) || var3.y <= 0.0) {
            break;
         }

         float[] var7 = this.getColorForTick(var6);
         bufferBuilder.pos(var5.x, var5.y, var5.z).Х(var7[0], var7[1], var7[2], 1.0F).endVertex();
         bufferBuilder.pos(var3.x, var3.y, var3.z).Х(var7[0], var7[1], var7[2], 1.0F).endVertex();
      }
   }

   public static void initModule() {
      settingsGroup = new MultiBoxSetting(
         moduleCategoryName,
         moduleDisplayName,
         new BooleanSetting(optionEnderPearlName, true, optionTridentName),
         new BooleanSetting(optionArrowsName, true, unusedStr0),
         new BooleanSetting(unusedStr1, true, unusedStr2)
      );
      timeFormat = new DecimalFormat(timeFormatPattern);
   }

   boolean isProjectileMoving(ЪЮ var1) {
      return var1.prevPosY != var1.getPosY() || var1.prevPosX != var1.getPosX() || var1.prevPosZ != var1.getPosZ();
   }

   @Override
   public void onDisable() {
      super.onDisable();
   }

   static {
      иХ = "\u0001 сек.";
   }
}
