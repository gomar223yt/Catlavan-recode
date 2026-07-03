package catlavan.gui.hud;

import catlavan.font.FontManager;
import catlavan.gui.clickgui.ScrollPositionHelper;
import catlavan.module.combat.KillAuraModule;
import catlavan.module.combat.TargetComparator;
import catlavan.render.MatrixStack;
import catlavan.render.RenderUtil;
import catlavan.render.ScissorUtil;
import catlavan.util.AnimationUtil;
import catlavan.util.ColorUtil;
import catlavan.util.MathUtil;
import catlavan.util.McContextHolder;
import catlavan.util.UiScaleUtil;
import sg.Ж必;
import sg.Иц;
import sg.М3;
import sg.ТЙ;
import sg.УХ;
import sg.а诶;
import sg.ъЬ;
import sg.西ж;

public class TargetHudElement extends ScrollPositionHelper implements McContextHolder {
   DraggableHudElement hudPos;
   static float PANEL_WIDTH = 95.0F;
   static float PANEL_HEIGHT = 37.0F;
   М3 currentTarget = null;
   float smoothedHealth;
   static float HEALTH_LERP_SPEED = 5.0F;
   float absorbedHealth;
   static float ABSORB_LERP_SPEED = 5.0F;
   ТЙ absorbAnimator;
   static float ALPHA_LERP_SPEED = 0.5F;
   static float PADDING_TOP = 0.5F;
   static float PADDING_SIDE = 9.0F;
   ТЙ alphaAnimator = new Ж必(200, 1.0);
   static double BG_ALPHA_OUTER = 255.0;
   static float ICON_OFFSET_X = 9.0F;
   static double BG_ALPHA_INNER = 255.0;
   static float ICON_SIZE = 5.0F;
   static float ICON_PADDING_X = 5.0F;
   static float ICON_WIDTH = 22.0F;
   static float ICON_HEIGHT = 22.0F;
   static float ICON_RADIUS = 6.0F;
   static float SEP_OFFSET_X = 5.0F;
   static float SEP_OFFSET_Y = 7.0F;
   static float SEP_WIDTH = 10.0F;
   static float SEP_HEIGHT = 4.0F;
   static float SEP_ALPHA = 0.2F;
   static double SEP_ALPHA_MAX = 255.0;
   static float HP_BAR_OFFSET_X = 5.0F;
   static float HP_BAR_OFFSET_Y = 7.0F;
   static float HP_BAR_WIDTH_OFFSET = 10.0F;
   static float HP_BAR_HEIGHT = 4.0F;
   static float HP_BAR_ALPHA = 0.2F;
   static double HP_BAR_ALPHA_MAX = 255.0;
   static float ABSORB_BAR_OFFSET_X = 0.2F;
   static double ABSORB_BAR_ALPHA_START = 255.0;
   static double ABSORB_BAR_ALPHA_END = 255.0;
   static double ABSORB_BAR_ALPHA_MAX = 255.0;
   static float ABSORB_BAR_OFFSET_X2 = 5.0F;
   static float ABSORB_BAR_OFFSET_Y = 7.0F;
   static float ABSORB_BAR_WIDTH_OFFSET = 10.0F;
   static float ABSORB_BAR_HEIGHT = 4.0F;
   static float ABSORB_BAR_ALPHA = 0.2F;
   static double NAME_ALPHA_MAX = 255.0;
   static float HP_TEXT_OFFSET_X = 0.2F;
   static double HP_TEXT_ALPHA_MAX = 255.0;
   static double HP_YELLOW_ALPHA_MAX = 255.0;
   static double HP_COLOR_ALPHA_MAX = 255.0;
   static float NAME_OFFSET_X = 31.0F;
   static float NAME_OFFSET_Y = 9.0F;
   static double HP_BAR_BG_ALPHA = 255.0;
   static float HP_TEXT_OFFSET_X2 = 31.0F;
   static float HP_TEXT_OFFSET_Y = 19.0F;
   static double HP_TEXT_ALPHA_MAX2 = 255.0;
   static 西ж mc;

   @Override
   public void render(TargetComparator var1) {
      MatrixStack var2 = var1.range;
      float var3 = this.hudPos.getY();
      float var4 = this.hudPos.getSavedHeight();
      float var5 = PANEL_WIDTH;
      float var6 = PANEL_HEIGHT;
      float var7 = UiScaleUtil.getScale();
      int var8 = ColorUtil.method5926(16, 16, 17, 255);
      int var9 = ColorUtil.method5926(19, 19, 20, 255);
      int var10 = ColorUtil.getDefaultColor(0.0F);
      this.hudPos.setWidth(var5);
      this.hudPos.setY(var6);
      this.currentTarget = this.resolveTarget(this.currentTarget);
      if (this.currentTarget != null) {
         float var11 = this.currentTarget.getHealth();
         float var12 = this.currentTarget.getMaxHealth();
         this.smoothedHealth = AnimationUtil.lerpFloatAlt(this.smoothedHealth, var11 / var12, HEALTH_LERP_SPEED);
         this.smoothedHealth = УХ.clamp(this.smoothedHealth, 0.0F, 1.0F);
         this.absorbedHealth = AnimationUtil.lerpFloatAlt(this.absorbedHealth, this.currentTarget.getAbsorptionAmount() / var12, ABSORB_LERP_SPEED);
         this.absorbedHealth = УХ.clamp(this.absorbedHealth, 0.0F, 1.0F);
         if (this.currentTarget.getAbsorptionAmount() > 0.0F) {
            this.absorbAnimator.8(ъЬ.FORWARDS);
         } else {
            this.absorbAnimator.8(ъЬ.BACKWARDS);
         }

         double var13 = MathUtil.roundToStep((double)(this.smoothedHealth * var12), 1.0);
         double var15 = MathUtil.roundToStep((double)(this.absorbedHealth * var12), 1.0);
         RenderUtil.drawSimpleRoundedRect(
            var3 - ALPHA_LERP_SPEED,
            var4 - PADDING_TOP,
            var5 + 1.0F,
            var6 + 1.0F,
            PADDING_SIDE,
            ColorUtil.setAlpha(var9, (int)(this.alphaAnimator.l() * BG_ALPHA_OUTER))
         );
         RenderUtil.drawSimpleRoundedRect(var3, var4, var5, var6, ICON_OFFSET_X, ColorUtil.setAlpha(var8, (int)(this.alphaAnimator.l() * BG_ALPHA_INNER)));
         RenderUtil.drawSkinRounded(
            var3 + ICON_SIZE, var4 + ICON_PADDING_X, ICON_WIDTH, ICON_HEIGHT, ICON_RADIUS, (float)this.alphaAnimator.l(), (Иц)this.currentTarget
         );
         RenderUtil.drawSimpleRoundedRect(
            var3 + SEP_OFFSET_X,
            var4 + var6 - SEP_OFFSET_Y,
            var5 - SEP_WIDTH,
            SEP_HEIGHT,
            2.0F,
            ColorUtil.setAlpha(ColorUtil.adjustBrightness(var10, SEP_ALPHA), (int)(this.alphaAnimator.l() * SEP_ALPHA_MAX))
         );
         RenderUtil.drawRoundedRectCorners(
            var3 + HP_BAR_OFFSET_X,
            var4 + var6 - HP_BAR_OFFSET_Y,
            (var5 - HP_BAR_WIDTH_OFFSET) * this.smoothedHealth,
            HP_BAR_HEIGHT,
            2.0F,
            ColorUtil.setAlpha(ColorUtil.adjustBrightness(var10, HP_BAR_ALPHA), (int)(this.alphaAnimator.l() * HP_BAR_ALPHA_MAX)),
            ColorUtil.setAlpha(ColorUtil.adjustBrightness(var10, ABSORB_BAR_OFFSET_X), (int)(this.alphaAnimator.l() * ABSORB_BAR_ALPHA_START)),
            ColorUtil.setAlpha(var10, (int)(this.alphaAnimator.l() * ABSORB_BAR_ALPHA_END)),
            ColorUtil.setAlpha(var10, (int)(this.alphaAnimator.l() * ABSORB_BAR_ALPHA_MAX))
         );
         RenderUtil.drawRoundedRectCorners(
            var3 + ABSORB_BAR_OFFSET_X2,
            var4 + var6 - ABSORB_BAR_OFFSET_Y,
            (var5 - ABSORB_BAR_WIDTH_OFFSET) * this.absorbedHealth,
            ABSORB_BAR_HEIGHT,
            2.0F,
            ColorUtil.setAlpha(
               ColorUtil.adjustBrightness(ColorUtil.method5926(255, 255, 0, 255), ABSORB_BAR_ALPHA), (int)(this.alphaAnimator.l() * NAME_ALPHA_MAX)
            ),
            ColorUtil.setAlpha(
               ColorUtil.adjustBrightness(ColorUtil.method5926(255, 255, 0, 255), HP_TEXT_OFFSET_X), (int)(this.alphaAnimator.l() * HP_TEXT_ALPHA_MAX)
            ),
            ColorUtil.setAlpha(ColorUtil.method5926(255, 255, 0, 255), (int)(this.alphaAnimator.l() * HP_YELLOW_ALPHA_MAX)),
            ColorUtil.setAlpha(ColorUtil.method5926(255, 255, 0, 255), (int)(this.alphaAnimator.l() * HP_COLOR_ALPHA_MAX))
         );
         ScissorUtil.init();
         ScissorUtil.pushScissorScaled((double)var3, (double)var4, (double)var5, (double)var6, var7);
         FontManager.fontsSize18[15]
            .drawString(
               var2,
               this.currentTarget.getName().getString(),
               (double)(var3 + NAME_OFFSET_X),
               (double)(var4 + NAME_OFFSET_Y),
               ColorUtil.setAlpha(-1, (int)(this.alphaAnimator.l() * HP_BAR_BG_ALPHA))
            );
         FontManager.fontsSize18[15]
            .drawString(
               var2,
               var13 + (this.currentTarget.getAbsorptionAmount() > 0.0F ? var15 + "" : ""),
               (double)(var3 + HP_TEXT_OFFSET_X2),
               (double)(var4 + HP_TEXT_OFFSET_Y),
               ColorUtil.setAlpha(-1, (int)(this.alphaAnimator.l() * HP_TEXT_ALPHA_MAX2))
            );
         ScissorUtil.disableScissor();
         ScissorUtil.popState();
      }
   }

   private М3 resolveTarget(М3 var1) {
      Object var2 = var1;
      if (KillAuraModule.getCurrentTarget() instanceof М3) {
         var2 = (М3)KillAuraModule.getCurrentTarget();
         this.alphaAnimator.8(ъЬ.FORWARDS);
      } else if (mc.currentScreen instanceof а诶) {
         var2 = mc.player;
         this.alphaAnimator.8(ъЬ.FORWARDS);
      } else {
         this.alphaAnimator.8(ъЬ.BACKWARDS);
      }

      return (М3)var2;
   }

   public TargetHudElement(DraggableHudElement var1) {
      super(var1);
      this.absorbAnimator = new Ж必(220, 1.0);
   }

   static {
      цп = "(\u0001)";
      цЬ = "HP: \u0001 \u0001";
   }
}
