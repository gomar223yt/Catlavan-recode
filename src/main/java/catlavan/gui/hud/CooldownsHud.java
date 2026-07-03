package catlavan.gui.hud;

import catlavan.font.FontManager;
import catlavan.gui.clickgui.ScrollPositionHelper;
import catlavan.module.combat.TargetComparator;
import catlavan.render.MatrixStack;
import catlavan.render.RenderUtil;
import catlavan.render.ScissorUtil;
import catlavan.util.ColorUtil;
import catlavan.util.McContextHolder;
import catlavan.util.UiScaleUtil;
import java.util.Map;
import java.util.Map.Entry;
import sg.ф9;
import sg.ъЬ;
import sg.西ж;
import sg.дП.西;

public class CooldownsHud extends ScrollPositionHelper implements McContextHolder {
   DraggableHudElement hudElement;
   static float DEFAULT_X = 22.0F;
   static float DEFAULT_Y = 3.0F;
   static float DEFAULT_HEIGHT = 13.0F;
   static float DEFAULT_ROW_HEIGHT = 31.0F;
   static float field_F = 95.0F;
   static 西ж mc;
   String TIME_FORMAT;
   double ENTRY_PADDING_X;
   double ENTRY_HEIGHT;
   static float BG_X = 22.0F;
   static float BG_Y = 3.0F;
   static float BG_HEIGHT = 31.0F;
   static float BG_INNER_HEIGHT = 13.0F;
   static float field_F2 = 0.5F;
   static float BG_OFFSET_X = 0.5F;
   static float SHADOW_OFFSET_Y = 3.0F;
   static float SHADOW_RADIUS = 8.0F;
   static float INNER_OFFSET_Y = 3.0F;
   static float INNER_RADIUS = 8.0F;
   static float OUTLINE_OFFSET_X = 0.5F;
   static float OUTLINE_OFFSET_Y = 0.5F;
   static float OUTLINE_HEIGHT = 23.0F;
   static float OUTLINE_RADIUS = 8.0F;
   static float HEADER_BG_Y = 22.0F;
   static float HEADER_BG_RADIUS = 8.0F;
   static String HEADER_TITLE = "Cooldowns";
   static float TITLE_OFFSET_X = 8.0F;
   static float TITLE_OFFSET_Y = 10.5F;
   static String ICON_CHAR = "g";
   static float ICON_OFFSET_X = 16.5F;
   static float ICON_OFFSET_Y = 10.5F;
   static float CONTENT_OFFSET_Y = 3.0F;
   String itemTimeFormat;
   float ITEM_ICON_X;
   float ITEM_NAME_Y;
   double ITEM_ALPHA_SCALE;
   float ITEM_NAME_OFFSET_X;
   double ITEM_ANIM_OFFSET_X;
   float ITEM_TIME_OFFSET_X;
   double ITEM_TIME_ANIM_X;
   double ITEM_TIME_RIGHT_OFFSET;
   double ITEM_ROW_STEP;
   static float BOTTOM_PADDING = 3.0F;
   float TICKS_PER_SECOND;

   @Override
   public void render(TargetComparator var1) {
      MatrixStack var2 = var1.range;
      float var3 = this.hudElement.getY();
      float var4 = this.hudElement.getSavedHeight();
      float var5 = DEFAULT_X;
      float var6 = DEFAULT_Y;
      float var7 = DEFAULT_HEIGHT;
      float var8 = DEFAULT_ROW_HEIGHT;
      float var9 = field_F;
      float var10 = 0.0F;
      int var11 = ColorUtil.method5926(16, 16, 17, 255);
      int var12 = ColorUtil.method5926(19, 19, 20, 255);
      int var13 = ColorUtil.getDefaultColor(0.0F);
      float var14 = UiScaleUtil.getScale();
      float var15 = FontManager.fontsSize18[14].getFontHeight();
      Map var16 = mc.player.getCooldownTracker().getCooldowns();

      for (Entry var18 : var16.entrySet()) {
         ((西)var18.getValue()).animation.8(!var16.isEmpty() ? ъЬ.FORWARDS : ъЬ.BACKWARDS);
         float var19 = this.getRemainingSeconds((ф9)var18.getKey(), (西)var18.getValue());
         String var20 = String.format(TIME_FORMAT, var19);
         if (((西)var18.getValue()).animation.l() > 0.0) {
            var9 = (float)Math.max(
               (double)var9,
               ((西)var18.getValue()).animation.l() * (double)FontManager.fontsSize18[14].measureStringWidth(((ф9)var18.getKey()).getName().getString())
                  + (double)FontManager.fontsSize18[14].measureStringWidth(var20)
                  + ENTRY_PADDING_X
            );
            var10 += (float)(((西)var18.getValue()).animation.l() * ENTRY_HEIGHT);
         }
      }

      float var26 = this.clampScrollOffset(BG_X, BG_Y, BG_HEIGHT, BG_INNER_HEIGHT, var10, var15, var4, var14);
      RenderUtil.drawSimpleRoundedRect(var3 - field_F2, var4 - BG_OFFSET_X + SHADOW_OFFSET_Y, var9 + 1.0F, var26 + 1.0F, SHADOW_RADIUS, var12);
      RenderUtil.drawSimpleRoundedRect(var3, var4 + INNER_OFFSET_Y, var9, var26, INNER_RADIUS, var11);
      RenderUtil.drawSimpleRoundedRect(
         var3 - OUTLINE_OFFSET_X, var4 - OUTLINE_OFFSET_Y, var9 + 1.0F, OUTLINE_HEIGHT, OUTLINE_RADIUS, ColorUtil.method5926(22, 22, 23, 255)
      );
      RenderUtil.drawSimpleRoundedRect(var3, var4, var9, HEADER_BG_Y, HEADER_BG_RADIUS, var12);
      FontManager.fontsSize18[14].drawString(var2, HEADER_TITLE, (double)(var3 + TITLE_OFFSET_X), (double)(var4 + TITLE_OFFSET_Y), -1);
      FontManager.fontsSize24[17].drawString(var2, ICON_CHAR, (double)(var3 + var9 - ICON_OFFSET_X), (double)(var4 + ICON_OFFSET_Y), var13);
      ScissorUtil.init();
      ScissorUtil.pushScissorScaled((double)var3, (double)(var4 + CONTENT_OFFSET_Y), (double)var9, (double)var26, var14);
      float var27 = 0.0F;

      for (Entry var29 : var16.entrySet()) {
         float var21 = this.getRemainingSeconds((ф9)var29.getKey(), (西)var29.getValue());
         String var22 = String.format(itemTimeFormat, var21);
         if (((西)var29.getValue()).animation.l() > 0.0) {
            float var23 = var3 + ITEM_ICON_X;
            float var24 = var4 + var27 + ITEM_NAME_Y;
            int var25 = (int)(((西)var29.getValue()).animation.l() * ITEM_ALPHA_SCALE);
            FontManager.fontsSize18[14]
               .drawString(
                  var2,
                  ((ф9)var29.getKey()).getName().getString(),
                  (double)(var23 - ITEM_NAME_OFFSET_X) + ((西)var29.getValue()).animation.l() * ITEM_ANIM_OFFSET_X,
                  (double)var24,
                  ColorUtil.setAlpha(-1, var25)
               );
            FontManager.fontsSize18[14]
               .drawString(
                  var2,
                  var22,
                  (double)(var23 + ITEM_TIME_OFFSET_X)
                     - ((西)var29.getValue()).animation.l() * ITEM_TIME_ANIM_X
                     - (double)FontManager.fontsSize18[14].measureStringWidth(var22)
                     + (double)var9
                     - ITEM_TIME_RIGHT_OFFSET,
                  (double)var24,
                  ColorUtil.setAlpha(-1, var25)
               );
            var27 += (float)(((西)var29.getValue()).animation.l() * ITEM_ROW_STEP);
         }
      }

      ScissorUtil.disableScissor();
      ScissorUtil.popState();
      this.hudElement.setWidth(var9);
      this.hudElement.setY(var26 + BOTTOM_PADDING);
   }

   private float getRemainingSeconds(ф9 var1, 西 var2) {
      float var3 = mc.player.getCooldownTracker().getCooldown(var1, mc.getRenderPartialTicks());
      int var4 = var2.expireTicks - var2.createTicks;
      float var5 = var3 * (float)var4;
      return var5 / TICKS_PER_SECOND;
   }

   public CooldownsHud(DraggableHudElement var1) {
      super(var1);
   }
}
