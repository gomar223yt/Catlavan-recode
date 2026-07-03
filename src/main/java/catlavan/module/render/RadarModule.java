package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.event.Event;
import catlavan.font.CustomFontRenderer;
import catlavan.font.FontManager;
import catlavan.module.Module;
import catlavan.module.combat.TargetComparator;
import catlavan.module.player.FreecamController;
import catlavan.render.GlStateManager;
import catlavan.render.RenderUtil;
import catlavan.util.AnimationUtil;
import catlavan.util.BiConsumerImpl;
import catlavan.util.ColorUtil;
import catlavan.util.MathUtil;
import catlavan.util.McContextHolder;
import catlavan.util.MovementUtil;
import java.awt.Color;
import sg.Д5;
import sg.Иц;
import sg.М3;
import sg.УХ;
import sg.до;
import sg.пЪ;
import sg.西ж;

public class RadarModule extends Module implements McContextHolder {
   float nameTagY;
   static MultiBoxSetting settings;
   static BooleanSetting ignoreNakedOption;
   String MODULE_NAME_RU;
   String MODULE_NAME_EN;
   String VIEW_NICKS_OPTION_NAME;
   String VIEW_HEALTH_OPTION_NAME;
   String VIEW_DISTANCE_OPTION_NAME;
   String IGNORE_NAKED_OPTION_NAME_RU;
   String IGNORE_NAKED_OPTION_NAME_EN;
   String VIEW_NICKS_OPTION_LABEL;
   String VIEW_HEALTH_OPTION_LABEL;
   String VIEW_DISTANCE_OPTION_LABEL;
   float nameTagX;
   float nameCenterX;
   static 西ж mc;
   static float RADAR_RADIUS = 45.0F;
   float RADAR_Y;
   float INVENTORY_OFFSET_Y;
   float CHAT_OFFSET_Y;
   double DEG_TO_RAD;
   float smoothRadius;
   double SIN_DEG_TO_RAD;
   double RAD_TO_DEG_FACTOR;
   double PI_DIVISOR;
   float smoothYaw;
   float ARROW_ROTATION_OFFSET;
   double DISTANCE_POW_X;
   double DISTANCE_POW_Z;
   float NICK_Y_BASE;
   float NICK_X_BASE;
   float NICK_BOX_HEIGHT;
   float NICK_ALPHA;
   float DIST_X_BASE;
   float DIST_Y_BASE;
   float DIST_ALPHA;
   static float SMOOTH_RADIUS_SPEED = 7.0F;
   static float SMOOTH_YAW_SPEED = 12.0F;
   float DOT_Y_OFFSET;
   float healthBarY;
   float healthBarX;
   float healthBarWidth;
   float healthBarPadding;
   float healthColorHue;
   String CAT_ICON_PATH;
   float iconOffsetX;
   float iconOffsetY;
   float iconWidth;
   float iconHeight;

   public RadarModule() {
      this.addSettings(new AbstractModuleSetting[]{settings, ignoreNakedOption});
   }

   public static void initOptions() {
      settings = new MultiBoxSetting(
         MODULE_NAME_RU,
         MODULE_NAME_EN,
         new BooleanSetting(VIEW_NICKS_OPTION_NAME, true, VIEW_HEALTH_OPTION_NAME),
         new BooleanSetting(VIEW_DISTANCE_OPTION_NAME, true, IGNORE_NAKED_OPTION_NAME_RU),
         new BooleanSetting(IGNORE_NAKED_OPTION_NAME_EN, true, VIEW_NICKS_OPTION_LABEL)
      );
      ignoreNakedOption = new BooleanSetting(VIEW_HEALTH_OPTION_LABEL, false, VIEW_DISTANCE_OPTION_LABEL);
   }

   private void renderRadar(TargetComparator var1) {
      mc.gameRenderer.setupOverlayRendering(2);
      пЪ var2 = mc.getMainWindow();
      float var3 = (float)var2.getScaledWidth() / 2.0F;
      float var4 = (float)var2.getScaledHeight() / 2.0F;
      float var5 = RADAR_RADIUS;

      for (Иц var7 : McContextHolder.mc.world.getPlayers()) {
         if (((float)var7.getTotalArmorValue() != 0.0F || !ignoreNakedOption.getValue() || BiConsumerImpl.й.contains(var7.getName().getString()))
            && var7 != McContextHolder.mc.player
            && var7.getUniqueID().equals(М3.getOfflineUUID(var7.getName().getString()))) {
            float var8 = RADAR_Y;
            double var9 = var7.lastTickPosX
               + (var7.getPosX() - var7.lastTickPosX) * (double)McContextHolder.mc.getRenderPartialTicks()
               - McContextHolder.mc.getRenderManager().info.getProjectedView().getX();
            double var11 = var7.lastTickPosZ
               + (var7.getPosZ() - var7.lastTickPosZ) * (double)McContextHolder.mc.getRenderPartialTicks()
               - McContextHolder.mc.getRenderManager().info.getProjectedView().getZ();
            if (McContextHolder.mc.currentScreen instanceof Д5) {
               var8 += INVENTORY_OFFSET_Y;
            }

            if (MovementUtil.isMoving()) {
               var8 += CHAT_OFFSET_Y;
            }

            var5 = var8;
            double var13 = (double)УХ.cos((float)((double)FreecamController.getYaw() * DEG_TO_RAD));
            float var15 = this.smoothRadius;
            double var16 = (double)УХ.sin((double)var15 * SIN_DEG_TO_RAD);
            double var18 = -(var11 * var13 - var9 * var16);
            double var20 = -(var9 * var13 + var11 * var16);
            float var22 = (float)(Math.atan2(var18, var20) * RAD_TO_DEG_FACTOR / PI_DIVISOR);
            double var23 = (double)(this.smoothYaw * УХ.cos((float)Math.toRadians((double)var22)) + var3);
            double var25 = (double)(this.smoothYaw * УХ.sin(Math.toRadians((double)var22)) + var4);
            CustomFontRenderer var27 = FontManager.fontsSize13[11];
            CustomFontRenderer var28 = FontManager.fontsSize13[13];
            if (settings.isCheckedByIndex(0) || settings.isCheckedByIndex(2)) {
               GlStateManager.pushMatrix();
               GlStateManager.translated(var23, var25, 0.0);
               GlStateManager.rotatef(var22 + ARROW_ROTATION_OFFSET, 0.0F, 0.0F, 1.0F);
               String var29 = var7.getName().getString();
               int var30 = (int)Math.sqrt(
                  Math.pow(var7.getPosX() - mc.player.getPosX(), DISTANCE_POW_X) + Math.pow(var7.getPosZ() - mc.player.getPosZ(), DISTANCE_POW_Z)
               );
               String var31 = var30 + "";
               float var32 = NICK_Y_BASE;
               if (settings.isCheckedByIndex(0)) {
                  MathUtil.matrixScaleAroundUniform(
                     NICK_X_BASE - var27.measureStringWidth(var29) / 2.0F,
                     NICK_BOX_HEIGHT,
                     NICK_ALPHA,
                     () -> var27.drawString(var1.range, var29, (double)(nameTagY - var27.measureStringWidth(var29) / 2.0F), (double)var32, -1)
                  );
               }

               if (settings.isCheckedByIndex(2)) {
                  MathUtil.matrixScaleAroundUniform(DIST_X_BASE - var27.measureStringWidth(var31) / 2.0F, DIST_Y_BASE, DIST_ALPHA, () -> {
                     float var5x = var32;
                     if (settings.isCheckedByIndex(0)) {
                        var5x = nameTagX;
                     }

                     var28.drawString(var1.range, var31, (double)(nameCenterX - var27.measureStringWidth(var31) / 2.0F), (double)var5x, -1);
                  });
               }

               GlStateManager.popMatrix();
            }

            MathUtil.matrixScaleAroundUniform(
               (float)var23,
               (float)var25,
               1.0F,
               () -> {
                  GlStateManager.pushMatrix();
                  GlStateManager.enableBlend();
                  GlStateManager.translated(var23, var25, 0.0);
                  GlStateManager.rotatef(var22, 0.0F, 0.0F, 1.0F);
                  int var6 = BiConsumerImpl.й.contains(var7.getName().getString())
                     ? ColorUtil.method5926(0, 255, 0, 255)
                     : ColorUtil.method5926(255, 255, 255, 255);
                  if (settings.isCheckedByIndex(1)) {
                     float var7x = УХ.clamp(var7.getHealth() / var7.getMaxHealth(), 0.0F, 1.0F);
                     float var8x = DOT_Y_OFFSET;
                     float var9x = healthBarY;
                     float var10 = healthBarX;
                     float var11x = healthBarWidth;
                     float var12 = healthBarPadding;
                     int var13x = new Color(0, 0, 0, 180).getRGB();
                     int var14 = ColorUtil.setAlpha(ColorUtil.getDefaultColor(0.0F), 220);
                     int var15x = ColorUtil.setAlpha(ColorUtil.getDefaultColor(healthColorHue), 220);
                     RenderUtil.drawRoundedRectCorners(var8x, var9x, var10, var11x, 0.0F, var13x, var13x, var13x, var13x);
                     RenderUtil.drawRoundedRectCorners(
                        var8x + var12, var9x + var12, (var10 - var12 * 2.0F) * var7x, var11x - var12 * 2.0F, 0.0F, var14, var14, var15x, var15x
                     );
                  }

                  RenderUtil.drawTextureWithBlend(new до(CAT_ICON_PATH), iconOffsetX, iconOffsetY, iconWidth, iconHeight, var6);
                  GlStateManager.disableStencilTest();
                  GlStateManager.popMatrix();
               }
            );
         }
      }

      this.smoothYaw = AnimationUtil.lerpFloat(this.smoothYaw, var5, SMOOTH_RADIUS_SPEED);
      mc.gameRenderer.setupOverlayRendering();
      this.smoothRadius = AnimationUtil.lerpFloat(this.smoothRadius, mc.player.rotationYaw, SMOOTH_YAW_SPEED);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof TargetComparator) {
         TargetComparator var2 = (TargetComparator)var1;
         this.renderRadar(var2);
      }
   }

   static {
      Нг = "\u0001m";
   }
}
