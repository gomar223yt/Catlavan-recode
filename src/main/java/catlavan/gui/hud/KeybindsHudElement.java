package catlavan.gui.hud;

import catlavan.font.FontManager;
import catlavan.gui.clickgui.ScrollPositionHelper;
import catlavan.module.Module;
import catlavan.module.combat.TargetComparator;
import catlavan.render.MatrixStack;
import catlavan.render.RenderUtil;
import catlavan.render.ScissorUtil;
import catlavan.util.BiConsumerImpl;
import catlavan.util.ColorUtil;
import catlavan.util.KeyBindingRegistry;
import catlavan.util.McContextHolder;
import catlavan.util.UiScaleUtil;
import java.util.List;
import sg.ъЬ;

public class KeybindsHudElement extends ScrollPositionHelper implements McContextHolder {
   DraggableHudElement elementData;
   static float HEADER_HEIGHT = 22.0F;
   static float PADDING_TOP = 3.0F;
   static float ICON_SIZE = 13.0F;
   static float ITEM_HEIGHT = 31.0F;
   static float MIN_WIDTH = 95.0F;
   static double ICON_OFFSET_X = 23.0;
   static double ICON_OFFSET_Y = 13.0;
   static float HEADER_HEIGHT2 = 22.0F;
   static float PADDING_TOP2 = 3.0F;
   static float ITEM_WIDTH = 31.0F;
   static float ICON_SIZE2 = 13.0F;
   static float ALPHA_MIN = 0.5F;
   static float ALPHA_MAX = 0.5F;
   static float ROW_PADDING = 3.0F;
   static float KEY_TEXT_OFFSET_X = 8.0F;
   static float ROW_SPACING = 3.0F;
   static float MODULE_TEXT_OFFSET_X = 8.0F;
   static float ALPHA_MIN2 = 0.5F;
   static float ALPHA_MAX2 = 0.5F;
   static float TITLE_TEXT_X = 23.0F;
   static float TITLE_TEXT_Y = 8.0F;
   static float TITLE_ICON_X = 22.0F;
   static float TITLE_ICON_Y = 8.0F;
   static String TITLE_TEXT = "Keybinds";
   static float TEXT_MARGIN_LEFT = 8.0F;
   static float TEXT_Y_OFFSET = 10.5F;
   static String LOCK_ICON_CHAR = "l";
   static float LOCK_ICON_X_OFFSET = 16.5F;
   static float LOCK_ICON_Y_OFFSET = 10.5F;
   static float ENTRY_PADDING_LEFT = 3.0F;
   static float ENTRY_PADDING_TOP = 8.0F;
   static float ENTRY_WIDTH = 31.0F;
   static double ALPHA_FULL = 255.0;
   static float MODULE_OFFSET_X = 5.0F;
   static double MODULE_OFFSET_Y = 5.0;
   static float KEY_OFFSET_X = 5.0F;
   static double KEY_OFFSET_Y = 5.0;
   static double ROW_HEIGHT = 18.0;
   static double ICON_ROW_HEIGHT = 13.0;
   static float HEIGHT_EXTRA = 3.0F;

   @Override
   public void render(TargetComparator var1) {
      MatrixStack var2 = var1.range;
      float var3 = this.elementData.getY();
      float var4 = this.elementData.getSavedHeight();
      float var5 = HEADER_HEIGHT;
      float var6 = PADDING_TOP;
      float var7 = ICON_SIZE;
      float var8 = ITEM_HEIGHT;
      float var9 = MIN_WIDTH;
      float var10 = 0.0F;
      int var11 = ColorUtil.method5926(16, 16, 17, 255);
      int var12 = ColorUtil.method5926(19, 19, 20, 255);
      int var13 = ColorUtil.getDefaultColor(0.0F);
      float var14 = UiScaleUtil.getScale();
      float var15 = FontManager.fontsSize18[14].getFontHeight();
      List var16 = BiConsumerImpl.й.getModules();

      for (Module var18 : var16) {
         String var19 = KeyBindingRegistry.getDisplayName(var18.keyBind);
         boolean var20 = var18.keyBind != 0 && var19 != null && !var19.isEmpty();
         var18.enableAnimator.8(var20 && var18.isEnabled() ? ъЬ.FORWARDS : ъЬ.BACKWARDS);
         if (var18.enableAnimator.l() > 0.0) {
            var9 = (float)Math.max(
               (double)var9,
               var18.enableAnimator.l() * (double)FontManager.fontsSize18[14].measureStringWidth(var18.name)
                  + (double)FontManager.fontsSize18[14].measureStringWidth(var19)
                  + ICON_OFFSET_X
            );
            var10 += (float)(var18.enableAnimator.l() * ICON_OFFSET_Y);
         }
      }

      float var25 = this.clampScrollOffset(HEADER_HEIGHT2, PADDING_TOP2, ITEM_WIDTH, ICON_SIZE2, var10, var15, var4, var14);
      RenderUtil.drawSimpleRoundedRect(var3 - ALPHA_MIN, var4 - ALPHA_MAX + ROW_PADDING, var9 + 1.0F, var25 + 1.0F, KEY_TEXT_OFFSET_X, var12);
      RenderUtil.drawSimpleRoundedRect(var3, var4 + ROW_SPACING, var9, var25, MODULE_TEXT_OFFSET_X, var11);
      RenderUtil.drawSimpleRoundedRect(var3 - ALPHA_MIN2, var4 - ALPHA_MAX2, var9 + 1.0F, TITLE_TEXT_X, TITLE_TEXT_Y, ColorUtil.method5926(22, 22, 23, 255));
      RenderUtil.drawSimpleRoundedRect(var3, var4, var9, TITLE_ICON_X, TITLE_ICON_Y, var12);
      FontManager.fontsSize18[14].drawString(var2, TITLE_TEXT, (double)(var3 + TEXT_MARGIN_LEFT), (double)(var4 + TEXT_Y_OFFSET), -1);
      FontManager.fontsSize24[17].drawString(var2, LOCK_ICON_CHAR, (double)(var3 + var9 - LOCK_ICON_X_OFFSET), (double)(var4 + LOCK_ICON_Y_OFFSET), var13);
      ScissorUtil.init();
      ScissorUtil.pushScissorScaled((double)var3, (double)(var4 + ENTRY_PADDING_LEFT), (double)var9, (double)var25, var14);
      float var26 = 0.0F;

      for (Module var28 : var16) {
         if (var28.enableAnimator.l() > 0.0) {
            String var21 = KeyBindingRegistry.getDisplayName(var28.keyBind);
            float var22 = var3 + ENTRY_PADDING_TOP;
            float var23 = var4 + var26 + ENTRY_WIDTH;
            int var24 = (int)(var28.enableAnimator.l() * ALPHA_FULL);
            FontManager.fontsSize18[14]
               .drawString(
                  var2,
                  var28.name,
                  (double)(var22 - MODULE_OFFSET_X) + var28.enableAnimator.l() * MODULE_OFFSET_Y,
                  (double)var23,
                  ColorUtil.setAlpha(-1, var24)
               );
            FontManager.fontsSize18[14]
               .drawString(
                  var2,
                  var21,
                  (double)(var22 + KEY_OFFSET_X)
                     - var28.enableAnimator.l() * KEY_OFFSET_Y
                     - (double)FontManager.fontsSize18[14].measureStringWidth(var21)
                     + (double)var9
                     - ROW_HEIGHT,
                  (double)var23,
                  ColorUtil.setAlpha(-1, var24)
               );
            var26 += (float)(var28.enableAnimator.l() * ICON_ROW_HEIGHT);
         }
      }

      ScissorUtil.disableScissor();
      ScissorUtil.popState();
      this.elementData.setWidth(var9);
      this.elementData.setY(var25 + HEIGHT_EXTRA);
   }

   public KeybindsHudElement(DraggableHudElement var1) {
      super(var1);
   }
}
