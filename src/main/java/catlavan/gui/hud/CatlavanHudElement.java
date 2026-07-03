package catlavan.gui.hud;

import S5iauy.Xe8;
import catlavan.font.FontManager;
import catlavan.gui.clickgui.ScrollPositionHelper;
import catlavan.module.combat.TargetComparator;
import catlavan.module.render.HudElementsModule;
import catlavan.render.MatrixStack;
import catlavan.render.RenderUtil;
import catlavan.util.ClientInitializer;
import catlavan.util.ColorUtil;
import catlavan.util.McContextHolder;
import java.util.Locale;
import sg.аЖ;
import sg.西ж;

public class CatlavanHudElement extends ScrollPositionHelper implements McContextHolder {
   DraggableHudElement hudConfig;
   static float DEFAULT_WIDTH = 67.5F;
   static float DEFAULT_HEIGHT = 22.0F;
   static 西ж minecraft;
   static String HIDDEN_USERNAME = "gena7";
   String REPLACE_USERNAME;
   static float totalWidth = 90.0F;
   static float outerBgOffsetX = 0.5F;
   static float outerBgOffsetY = 0.5F;
   static float outerBgWidth = 68.5F;
   static float outerBgHeight = 23.0F;
   static float outerBgCorner = 8.0F;
   static float innerBgX = 67.5F;
   static float innerBgY = 22.0F;
   static float innerBgCorner = 8.0F;
   static float decorOffsetX = 0.5F;
   static float decorOffsetY = 0.5F;
   static float decorWidth = 23.0F;
   static float decorHeight = 23.0F;
   static float decorCorner = 8.0F;
   static float innerDecorWidth = 22.0F;
   static float innerDecorHeight = 22.0F;
   static float innerDecorCorner = 8.0F;
   static String CLIENT_LABEL = "a";
   static float clientLabelX = 7.0F;
   static float clientLabelY = 10.5F;
   static String CLIENT_NAME = "Catlavan";
   static float clientNameX = 30.0F;
   static float clientNameY = 10.5F;
   static float fpsBgOffsetX = 67.5F;
   static float fpsBgOffsetY2 = 5.0F;
   static float fpsBgWidth = 0.5F;
   static float fpsBgHeight = 0.5F;
   static float fpsBgCorner = 23.0F;
   static float fpsInnerBgX = 8.0F;
   static float fpsInnerBgY = 67.5F;
   static float fpsInnerBgCorner = 5.0F;
   static float fpsLabelX = 22.0F;
   static float fpsLabelY = 8.0F;
   static String FPS_LABEL = "w";
   static float fpsLabelOffsetX = 67.5F;
   static float fpsValueX = 13.0F;
   static float fpsValueY = 10.5F;
   static float usernameBgX = 67.5F;
   static float usernameBgX2 = 13.0F;
   static float usernameBgX3 = 15.0F;
   static float usernameBgOffsetX = 4.0F;
   static float usernameTextY = 10.5F;
   static float usernameBgPosX = 67.5F;
   static float usernameBgPosX2 = 13.0F;
   static float usernameBgPosX3 = 15.0F;
   static float usernameBgAddX = 10.0F;
   static float usernameBgSubX = 4.0F;
   static float usernameBgTopY = 8.0F;
   static float usernameSepWidth = 1.5F;
   static float usernameSepHeight = 7.0F;
   static float usernameSepCorner = 0.5F;
   static String KILLS_LABEL = "k";
   static float killsLabelX = 67.5F;
   static float killsLabelX2 = 13.0F;
   static float killsLabelX3 = 15.0F;
   static float killsLabelAddX = 10.0F;
   static float killsLabelAddX2 = 10.0F;
   static float killsLabelSubX = 4.0F;
   static float killsLabelY = 10.5F;
   static float fpsValuePosX = 67.5F;
   static float fpsValuePosX2 = 13.0F;
   static float fpsValuePosX3 = 15.0F;
   static float fpsValueAddX = 10.0F;
   static float fpsValueAddX2 = 25.0F;
   static float fpsValueSubX = 8.0F;
   static float fpsValueY2 = 10.5F;
   static float msBgPosX = 67.5F;
   static float msBgPosX2 = 13.0F;
   static float msBgPosX3 = 15.0F;
   static float msBgAddX = 10.0F;
   static float msBgAddX2 = 25.0F;
   static float msBgAddX3 = 10.0F;
   static float msBgSubX = 8.0F;
   static float msBgTopY = 8.0F;
   static float msSepWidth = 1.5F;
   static float msSepHeight = 7.0F;
   static float msSepCorner = 0.5F;
   static String PING_LABEL = "p";
   static float pingLabelX = 67.5F;
   static float pingLabelX2 = 13.0F;
   static float pingLabelX3 = 15.0F;
   static float pingLabelAddX = 10.0F;
   static float pingLabelAddX2 = 25.0F;
   static float pingLabelAddX3 = 10.0F;
   static float pingLabelSubX = 8.0F;
   static float pingLabelY = 4.0F;
   static float msValueY = 10.5F;
   static float field_F = 67.5F;
   static float msValuePosX = 13.0F;
   static float msValuePosX2 = 15.0F;
   static float msValuePosX3 = 10.0F;
   static float msValueAddX = 25.0F;
   static float msValueAddX2 = 10.0F;
   static float msValueAddX3 = 24.0F;
   static float msValueSubX = 8.0F;
   static float msValueY2 = 10.5F;
   static float coordSectionOffsetY = 28.0F;
   static String SPEED_FORMAT = "%.1f";
   static double SPEED_MULTIPLIER = 20.0;
   static float coordTotalWidth = 91.0F;
   static float coordBgOffsetX = 0.5F;
   static float coordBgOffsetY = 0.5F;
   static float coordBgWidth = 23.0F;
   static float coordBgHeight = 8.0F;
   static float coordInnerBgWidth = 22.0F;
   static float coordInnerBgHeight = 8.0F;
   static float coordDecorOffsetX = 0.5F;
   static float coordDecorOffsetY = 0.5F;
   static float coordDecorWidth = 23.0F;
   static float coordDecorHeight = 23.0F;
   static float coordDecorCorner = 8.0F;
   static float coordInnerDecorWidth = 22.0F;
   static float coordInnerDecorHeight = 22.0F;
   static float coordInnerDecorCorner = 8.0F;
   static String SPEED_LABEL = "s";
   static float speedLabelX = 7.0F;
   static float coordsLabelY = 10.5F;
   static String HEIGHT_LABEL = "h";
   static float coordsLabelX = 30.0F;
   static float coordsLabelY2 = 10.5F;
   static float coordsValueX = 41.0F;
   static float coordsValueY = 10.5F;
   static float coordsSepX = 10.0F;
   static float coordsSepX2 = 13.0F;
   static float coordsSepX3 = 15.0F;
   static float coordsSepAddX = 17.0F;
   static float coordsSepSubX = 4.0F;
   static float coordsSepTopY = 8.0F;
   static float coordsInnerSepWidth = 1.5F;
   static float coordsInnerSepHeight = 7.0F;
   static float coordsInnerSepCorner = 0.5F;
   static String DIRECTION_LABEL = "d";
   static float dirLabelX = 10.0F;
   static float dirLabelX2 = 13.0F;
   static float dirLabelX3 = 15.0F;
   static float dirLabelAddX = 23.0F;
   static float dirLabelY = 10.5F;
   static float speedValueX = 10.0F;
   static float speedValueX2 = 13.0F;
   static float speedValueX3 = 15.0F;
   static float speedValueAddX = 34.0F;
   static float speedValueY = 10.5F;

   @Override
   public void render(TargetComparator var1) {
      MatrixStack var2 = var1.range;
      float var3 = this.hudConfig.getY();
      float var4 = this.hudConfig.getSavedHeight();
      float var5 = DEFAULT_WIDTH;
      float var6 = DEFAULT_HEIGHT;
      int var7 = ColorUtil.method5926(16, 16, 17, 255);
      int var8 = ColorUtil.method5926(19, 19, 20, 255);
      int var9 = ColorUtil.getDefaultColor(0.0F);
      int var10 = ColorUtil.method5926(36, 36, 38, 255);
      int var11 = minecraft.player.connection.getPlayerInfo(minecraft.player.getUniqueID()) != null
         ? minecraft.player.connection.getPlayerInfo(minecraft.player.getUniqueID()).getResponseTime()
         : 0;
      float var12 = FontManager.fontsSize18[14].getTextWidth(new аЖ(西ж.debugFPS + ""));
      String var13 = ClientInitializer.getUsername();
      if (var13.startsWith(HIDDEN_USERNAME)) {
         var13 = REPLACE_USERNAME;
      }

      float var14 = FontManager.fontsSize18[14].measureStringWidth(var13);
      float var15 = FontManager.fontsSize18[14].getTextWidth(new аЖ(var11 + ""));
      float var16 = var14 + var12 + var15 + totalWidth;
      RenderUtil.drawSimpleRoundedRect(var3 - outerBgOffsetX, var4 - outerBgOffsetY, outerBgWidth, outerBgHeight, outerBgCorner, var8);
      RenderUtil.drawSimpleRoundedRect(var3, var4, innerBgX, innerBgY, innerBgCorner, var7);
      RenderUtil.drawSimpleRoundedRect(var3 - decorOffsetX, var4 - decorOffsetY, decorWidth, decorHeight, decorCorner, ColorUtil.method5926(22, 22, 23, 255));
      RenderUtil.drawSimpleRoundedRect(var3, var4, innerDecorWidth, innerDecorHeight, innerDecorCorner, var8);
      FontManager.fontsSize24[17].drawString(var2, CLIENT_LABEL, (double)(var3 + clientLabelX), (double)(var4 + clientLabelY), var9);
      FontManager.fontsSize18[14].drawString(var2, CLIENT_NAME, (double)(var3 + clientNameX), (double)(var4 + clientNameY), -1);
      RenderUtil.drawSimpleRoundedRect(var3 + fpsBgOffsetX + fpsBgOffsetY2 - fpsBgWidth, var4 - fpsBgHeight, var16 + 1.0F, fpsBgCorner, fpsInnerBgX, var8);
      RenderUtil.drawSimpleRoundedRect(var3 + fpsInnerBgY + fpsInnerBgCorner, var4, var16, fpsLabelX, fpsLabelY, var7);
      FontManager.fontsSize24[17].drawString(var2, FPS_LABEL, (double)(var3 + fpsLabelOffsetX + fpsValueX), (double)(var4 + fpsValueY), var9);
      FontManager.fontsSize18[14]
         .drawString(var2, var13, (double)(var3 + usernameBgX + usernameBgX2 + usernameBgX3 - usernameBgOffsetX), (double)(var4 + usernameTextY), -1);
      RenderUtil.drawSimpleRoundedRect(
         var3 + usernameBgPosX + usernameBgPosX2 + usernameBgPosX3 + var14 + usernameBgAddX - usernameBgSubX,
         var4 + usernameBgTopY,
         usernameSepWidth,
         usernameSepHeight,
         usernameSepCorner,
         var10
      );
      FontManager.fontsSize24[17]
         .drawString(
            var2,
            KILLS_LABEL,
            (double)(var3 + killsLabelX + killsLabelX2 + killsLabelX3 + var14 + killsLabelAddX + killsLabelAddX2 - killsLabelSubX),
            (double)(var4 + killsLabelY),
            var9
         );
      FontManager.fontsSize18[14]
         .drawITextShadow(
            var2,
            new аЖ(西ж.debugFPS + ""),
            (double)(var3 + fpsValuePosX + fpsValuePosX2 + fpsValuePosX3 + var14 + fpsValueAddX + fpsValueAddX2 - fpsValueSubX),
            (double)(var4 + fpsValueY2),
            -1
         );
      RenderUtil.drawSimpleRoundedRect(
         var3 + msBgPosX + msBgPosX2 + msBgPosX3 + var14 + var12 + msBgAddX + msBgAddX2 + msBgAddX3 - msBgSubX,
         var4 + msBgTopY,
         msSepWidth,
         msSepHeight,
         msSepCorner,
         var10
      );
      FontManager.fontsSize24[17]
         .drawString(
            var2,
            PING_LABEL,
            (double)(
               var3 + pingLabelX + pingLabelX2 + pingLabelX3 + var14 + var12 + pingLabelAddX + pingLabelAddX2 + pingLabelAddX3 + pingLabelSubX - pingLabelY
            ),
            (double)(var4 + msValueY),
            var9
         );
      FontManager.fontsSize18[14]
         .drawITextShadow(
            var2,
            new аЖ(var11 + ""),
            (double)(var3 + field_F + msValuePosX + msValuePosX2 + var14 + var12 + msValuePosX3 + msValueAddX + msValueAddX2 + msValueAddX3 - msValueSubX),
            (double)(var4 + msValueY2),
            -1
         );
      float var17 = var4 + coordSectionOffsetY;
      double var18 = minecraft.player.getPosX() - minecraft.player.prevPosX;
      double var20 = minecraft.player.getPosZ() - minecraft.player.prevPosZ;
      double var22 = minecraft.player.getPosY() - minecraft.player.prevPosY;
      double var24 = Math.hypot(var18, var20);
      var24 = Math.hypot(var24, var22);
      String var26 = String.format(Locale.US, SPEED_FORMAT, var24 * SPEED_MULTIPLIER);
      String var27 = "" + (int)minecraft.player.getPosX() + (int)minecraft.player.getPosY() + (int)minecraft.player.getPosZ();
      float var28 = FontManager.fontsSize18[14].measureStringWidth(var26);
      float var29 = FontManager.fontsSize18[14].measureStringWidth(var27);
      float var30 = var29 + var28 + coordTotalWidth;
      if (!HudElementsModule.hideInfoSetting.getValue()) {
         RenderUtil.drawSimpleRoundedRect(var3 - coordBgOffsetX, var17 - coordBgOffsetY, var30 + 1.0F, coordBgWidth, coordBgHeight, var8);
         RenderUtil.drawSimpleRoundedRect(var3, var17, var30, coordInnerBgWidth, coordInnerBgHeight, var7);
         RenderUtil.drawSimpleRoundedRect(
            var3 - coordDecorOffsetX, var17 - coordDecorOffsetY, coordDecorWidth, coordDecorHeight, coordDecorCorner, ColorUtil.method5926(22, 22, 23, 255)
         );
         RenderUtil.drawSimpleRoundedRect(var3, var17, coordInnerDecorWidth, coordInnerDecorHeight, coordInnerDecorCorner, var8);
         FontManager.fontsSize24[17].drawString(var2, SPEED_LABEL, (double)(var3 + speedLabelX), (double)(var17 + coordsLabelY), var9);
         FontManager.fontsSize24[17].drawString(var2, HEIGHT_LABEL, (double)(var3 + coordsLabelX), (double)(var17 + coordsLabelY2), var9);
         FontManager.fontsSize18[14].drawString(var2, var27, (double)(var3 + coordsValueX), (double)(var17 + coordsValueY), -1);
         RenderUtil.drawSimpleRoundedRect(
            var3 + coordsSepX + coordsSepX2 + coordsSepX3 + var29 + coordsSepAddX - coordsSepSubX,
            var17 + coordsSepTopY,
            coordsInnerSepWidth,
            coordsInnerSepHeight,
            coordsInnerSepCorner,
            var10
         );
         FontManager.fontsSize24[17]
            .drawString(var2, DIRECTION_LABEL, (double)(var3 + dirLabelX + dirLabelX2 + dirLabelX3 + var29 + dirLabelAddX), (double)(var17 + dirLabelY), var9);
         FontManager.fontsSize18[14]
            .drawString(
               var2,
               Xe8.зШ<"makeConcatWithConstants">(var26),
               (double)(var3 + speedValueX + speedValueX2 + speedValueX3 + var29 + speedValueAddX),
               (double)(var17 + speedValueY),
               -1
            );
      }
   }

   public CatlavanHudElement(DraggableHudElement var1) {
      super(var1);
   }

   static {
      IТ = "\u0001§7FPS";
      IЯ = "\u0001§7MS";
      нш = "\u0001§7FPS";
      нщ = "\u0001§7MS";
      ну = "\u0001x \u0001y \u0001z";
      Що = "\u0001bps";
   }
}
