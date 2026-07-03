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
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.Map;
import java.util.stream.Collectors;
import sg.Х6;
import sg.аЖ;
import sg.жм;
import sg.иУ;
import sg.хЛ;
import sg.ъЬ;
import sg.西ж;

public class PotionHudElement extends ScrollPositionHelper implements McContextHolder {
   DraggableHudElement hudPosition;
   static float HEADER_X = 22.0F;
   static float HEADER_CORNER_RADIUS = 3.0F;
   static float HEADER_HEIGHT = 13.0F;
   static float HEADER_WIDTH = 31.0F;
   static float HEADER_INNER_WIDTH = 95.0F;
   ObjectArrayList effectEntries = new ObjectArrayList();
   double textWidthPad;
   double entryHeightPad;
   static float bgOffsetX = 22.0F;
   static float bgOffsetY = 3.0F;
   static float bgWidth = 31.0F;
   static float bgHeight = 13.0F;
   static float bgCornerX = 0.5F;
   static float bgCornerY = 0.5F;
   static float bgInnerOffset = 3.0F;
   static float innerBgRadius = 8.0F;
   static float innerBgOffsetY = 3.0F;
   static float innerBgHeight = 8.0F;
   static float headerBarOffsetX = 0.5F;
   static float headerBarOffsetY = 0.5F;
   static float headerBarHeight = 23.0F;
   static float headerBarRadius = 8.0F;
   static float headerTextOffsetX = 22.0F;
   static float headerTextOffsetY = 8.0F;
   static String HEADER_TITLE = "Potions";
   static float titleTextX = 8.0F;
   static float titleTextY = 10.5F;
   static String sortIndicator = "q";
   static float sortTextX = 16.5F;
   static float sortTextY = 10.5F;
   static float scrollAreaY = 3.0F;
   float entryNameX;
   float entryNameY;
   double alphaScale;
   float entryNameOffsetX;
   double nameScrollSpeed;
   float timerOffsetX;
   double timerScrollSpeed;
   double timerTextOffsetX;
   double entryRowHeight;
   static float entryBottomPad = 3.0F;
   String timerFormat;
   static 西ж context;

   @Override
   public void render(TargetComparator var1) {
      MatrixStack var2 = var1.range;
      float var3 = this.hudPosition.getY();
      float var4 = this.hudPosition.getSavedHeight();
      float var5 = HEADER_X;
      float var6 = HEADER_CORNER_RADIUS;
      float var7 = HEADER_HEIGHT;
      float var8 = HEADER_WIDTH;
      float var9 = HEADER_INNER_WIDTH;
      float var10 = 0.0F;
      int var11 = ColorUtil.method5926(16, 16, 17, 255);
      int var12 = ColorUtil.method5926(19, 19, 20, 255);
      int var13 = ColorUtil.getDefaultColor(0.0F);
      float var14 = UiScaleUtil.getScale();
      float var15 = FontManager.fontsSize18[14].getFontHeight();
      ObjectListIterator var16 = this.effectEntries.iterator();

      while (var16.hasNext()) {
         иУ var17 = (иУ)var16.next();
         var17.я.8(var17.Ъш ? ъЬ.FORWARDS : ъЬ.BACKWARDS);
         if (var17.я.l() > 0.0) {
            String var18 = this.formatDuration(var17.дн);
            аЖ var19 = new аЖ(var17.йН + (var17.дI + 1));
            var9 = (float)Math.max(
               (double)var9,
               var17.я.l() * (double)FontManager.fontsSize18[14].getTextWidth(var19)
                  + (double)FontManager.fontsSize18[14].measureStringWidth(var18)
                  + textWidthPad
            );
            var10 += (float)(var17.я.l() * entryHeightPad);
         }
      }

      float var25 = this.clampScrollOffset(bgOffsetX, bgOffsetY, bgWidth, bgHeight, var10, var15, var4, var14);
      RenderUtil.drawSimpleRoundedRect(var3 - bgCornerX, var4 - bgCornerY + bgInnerOffset, var9 + 1.0F, var25 + 1.0F, innerBgRadius, var12);
      RenderUtil.drawSimpleRoundedRect(var3, var4 + innerBgOffsetY, var9, var25, innerBgHeight, var11);
      RenderUtil.drawSimpleRoundedRect(
         var3 - headerBarOffsetX, var4 - headerBarOffsetY, var9 + 1.0F, headerBarHeight, headerBarRadius, ColorUtil.method5926(22, 22, 23, 255)
      );
      RenderUtil.drawSimpleRoundedRect(var3, var4, var9, headerTextOffsetX, headerTextOffsetY, var12);
      FontManager.fontsSize18[14].drawString(var2, HEADER_TITLE, (double)(var3 + titleTextX), (double)(var4 + titleTextY), -1);
      FontManager.fontsSize24[17].drawString(var2, sortIndicator, (double)(var3 + var9 - sortTextX), (double)(var4 + sortTextY), var13);
      ScissorUtil.init();
      ScissorUtil.pushScissorScaled((double)var3, (double)(var4 + scrollAreaY), (double)var9, (double)var25, var14);
      float var26 = 0.0F;
      ObjectListIterator var27 = this.effectEntries.iterator();

      while (var27.hasNext()) {
         иУ var28 = (иУ)var27.next();
         if (var28.я.l() > 0.0) {
            float var20 = var3 + entryNameX;
            float var21 = var4 + var26 + entryNameY;
            String var22 = this.formatDuration(var28.дн);
            аЖ var23 = new аЖ(var28.йН + (var28.дI + 1));
            int var24 = (int)(var28.я.l() * alphaScale);
            FontManager.fontsSize18[14]
               .drawITextShadow(var2, var23, (double)(var20 - entryNameOffsetX) + var28.я.l() * nameScrollSpeed, (double)var21, ColorUtil.setAlpha(-1, var24));
            FontManager.fontsSize18[14]
               .drawString(
                  var2,
                  var22,
                  (double)(var20 + timerOffsetX)
                     - var28.я.l() * timerScrollSpeed
                     - (double)FontManager.fontsSize18[14].measureStringWidth(var22)
                     + (double)var9
                     - timerTextOffsetX,
                  (double)var21,
                  ColorUtil.setAlpha(-1, var24)
               );
            var26 += (float)(var28.я.l() * entryRowHeight);
         }
      }

      ScissorUtil.disableScissor();
      ScissorUtil.popState();
      this.hudPosition.setWidth(var9);
      this.hudPosition.setY(var25 + entryBottomPad);
   }

   private String formatDuration(int var1) {
      int var2 = var1 / 20;
      int var3 = var2 / 60;
      int var4 = var2 % 60;
      return String.format(timerFormat, var3, var4);
   }

   public void refreshEffects() {
      if (context.player == null) {
         this.effectEntries.clear();
      } else {
         Map var1 = context.player
            .getActivePotionEffects()
            .stream()
            .collect(Collectors.toMap(var0 -> Х6.format(var0.getEffectName()) + var0.getAmplifier(), var0 -> (хЛ)var0, (var0, var1x) -> var0));
         this.effectEntries.forEach(var1x -> {
            String var2 = var1x.йН + var1x.дI;
            хЛ var3 = (хЛ)var1.get(var2);
            if (var3 != null) {
               var1x.дн = var3.getDuration();
               if (!var1x.Ъш) {
                  var1x.я.8(ъЬ.FORWARDS);
               }

               var1x.Ъш = true;
               var1.remove(var2);
            } else {
               var1x.Ъш = false;
            }
         });
         var1.forEach(
            (var1x, var2) -> this.effectEntries.add(new иУ(Х6.format(var2.getEffectName()), var2.getAmplifier(), var2.getDuration(), var2.getPotion()))
         );
         this.effectEntries.removeIf(var0 -> !var0.Ъш && var0.я.l() == 0.0);
      }
   }

   public PotionHudElement(DraggableHudElement var1) {
      super(var1);
   }

   @Override
   public void onGameTick(жм var1) {
      this.refreshEffects();
   }

   static {
      西Ч = "\u0001 §7\u0001";
      西西 = "\u0001 §7\u0001";
      西ж = "\u0001:\u0001";
      西Х = "\u0001:\u0001";
   }
}
