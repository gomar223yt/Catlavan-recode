package catlavan.module.render;

import catlavan.event.Event;
import catlavan.event.RenderEventData;
import catlavan.font.CustomFontRenderer;
import catlavan.font.FontManager;
import catlavan.module.Module;
import catlavan.module.combat.TargetComparator;
import catlavan.render.MatrixStack;
import catlavan.render.ProjectionUtil;
import catlavan.render.RenderUtil;
import catlavan.util.ColorUtil;
import catlavan.util.MathUtil;
import catlavan.util.McContextHolder;
import catlavan.util.WorldToScreenUtil;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map.Entry;
import sg.Ды;
import sg.ЪЮ;
import sg.нр;
import sg.щЖ;
import sg.衣х;
import sg.西ж;

public class NameTagsModule extends Module implements McContextHolder {
   static 西ж mc;
   HashMap entityPositions = new HashMap();
   static double heightOffset = 0.35F;
   static float MAX_FLOAT_SENTINEL = Float.MAX_VALUE;
   static float MAX_FLOAT_SENTINEL2 = Float.MAX_VALUE;
   static float tagHeight = 4.5F;
   static float tagPadding = 1.2F;
   static float tagExtraHeight = 1.5F;
   static float fontVerticalOffset = 0.2F;
   static float fontYAdjust = 0.5F;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof RenderEventData) {
         RenderEventData var2 = (RenderEventData)var1;
         if (var2.is3D()) {
            this.collectEntityPositions(var2.partialTicks);
         }
      }

      if (var1 instanceof TargetComparator) {
         TargetComparator var3 = (TargetComparator)var1;
         mc.gameRenderer.setupOverlayRendering(2);
         this.renderNameTags(var3.range);
         mc.gameRenderer.setupOverlayRendering();
      }
   }

   private void collectEntityPositions(float var1) {
      this.entityPositions.clear();

      for (ЪЮ var3 : mc.world.getAllEntities()) {
         if (ProjectionUtil.isEntityInFrustum(var3) && var3 instanceof нр) {
            нр var4 = (нр)var3;
            double var5 = MathUtil.lerp3(var3.getPosX(), var3.lastTickPosX, (double)var1);
            double var7 = MathUtil.lerp3(var3.getPosY(), var3.lastTickPosY, (double)var1) + (double)var3.getHeight() + heightOffset;
            double var9 = MathUtil.lerp3(var3.getPosZ(), var3.lastTickPosZ, (double)var1);
            this.entityPositions.put(var4, new Ды(var5, var7, var9));
         }
      }
   }

   private void renderNameTags(MatrixStack var1) {
      for (Entry var3 : this.entityPositions.entrySet()) {
         нр var4 = (нр)var3.getKey();
         Ды var5 = (Ды)var3.getValue();
         衣х var6 = WorldToScreenUtil.worldToScreen(var5.x, var5.y, var5.z);
         if (var6 != null && var6.x != MAX_FLOAT_SENTINEL && var6.y != MAX_FLOAT_SENTINEL2) {
            float var7 = var6.x;
            float var8 = var6.y;
            щЖ var9 = var4.getItem().getDisplayName();
            CustomFontRenderer var10 = FontManager.fontsSize18[11];
            CustomFontRenderer var11 = FontManager.fontsSize18[13];
            float var12 = var11.getTextWidth(var9);
            float var13 = var7 - var12 / 2.0F;
            float var15 = tagHeight;
            float var16 = tagPadding;
            int var17 = new Color(0, 0, 0, 100).getRGB();
            RenderUtil.drawSimpleRoundedRect(
               var13 - var16, var8 - var16, var12 + var16 * 2.0F, var15 + var16 * 2.0F + tagExtraHeight, 0.0F, ColorUtil.method5926(0, 0, 0, 160)
            );
            var11.drawITextFloat(var1, var9, var13, var8 + var15 / 2.0F - fontVerticalOffset + fontYAdjust, -1);
         }
      }
   }
}
