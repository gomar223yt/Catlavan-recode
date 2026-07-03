package catlavan.util;

import catlavan.font.CustomFontRenderer;
import catlavan.font.FontManager;
import catlavan.render.MatrixStack;
import catlavan.render.RenderUtil;
import java.awt.Color;
import org.lwjgl.opengl.GL11;
import sg.ж诶;
import sg.衣х;
import sg.西ж;

public class GpsCommand extends AbstractCommand implements McContextHolder {
   static boolean ENABLED = false;
   衣х targetCoords;
   double MARKER_Y;
   float MARKER_WIDTH;
   float MARKER_HEIGHT;
   float MARKER_BORDER;
   double LABEL_Y;
   西ж mc;
   double NETHER_SCALE_X;
   double NETHER_SCALE_Z;
   double DIST_POW_X;
   double DIST_POW_Z;
   float LABEL_PADDING_X;
   float LABEL_HEIGHT;
   float LABEL_PADDING_Y;
   String CMD_OFF;
   float TEXT_SCALE;

   public static void renderMarker(MatrixStack var0) {
      if (ENABLED) {
         double var1 = (double)targetCoords.x;
         double var3 = MARKER_Y;
         double var5 = (double)targetCoords.y;
         衣х var7 = WorldToScreenUtil.worldToScreen(var1, var3, var5);
         float var8 = var7.x;
         float var9 = var7.y;
         if (var7 != null) {
            float var10 = MARKER_WIDTH;
            float var11 = MARKER_HEIGHT;
            RenderUtil.drawSimpleRoundedRect(var8, var9, var10, var11, MARKER_BORDER, -1);
         }
      }
   }

   public static void renderDistanceLabel(MatrixStack var0) {
      if (ENABLED) {
         double var1 = (double)targetCoords.x;
         double var3 = LABEL_Y;
         double var5 = (double)targetCoords.y;
         if (DimensionUtil.isNether(mc.world)) {
            var1 /= NETHER_SCALE_X;
            var5 /= NETHER_SCALE_Z;
         }

         CustomFontRenderer var7 = FontManager.fontsSize16[12];
         衣х var8 = WorldToScreenUtil.worldToScreen(var1, var3, var5);
         int var9 = (int)Math.sqrt(Math.pow(var1 - mc.player.getPosX(), DIST_POW_X) + Math.pow(var5 - mc.player.getPosZ(), DIST_POW_Z));
         if (var8 != null) {
            GL11.glPushMatrix();
            CustomFontRenderer var10 = FontManager.fontsSize16[13];
            String var11 = var9 + "";
            float var12 = var10.measureStringWidth(var11) + LABEL_PADDING_X;
            float var13 = LABEL_HEIGHT;
            float var14 = var8.x - var12 / 2.0F;
            float var15 = var8.y - var13 / 2.0F;
            RenderUtil.drawRoundedRectWithRadius(var14, var15, var12, var13, 0.0F, new Color(5, 5, 5, 180).getRGB(), 1.0F);
            var10.drawString(
               var0,
               var11,
               (double)(var14 + var12 / 2.0F - var10.measureStringWidth(var11) / 2.0F),
               (double)(var15 + LABEL_PADDING_Y),
               new Color(255, 255, 255, 255).getRGB()
            );
            GL11.glPopMatrix();
         }
      }
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length > 1) {
         if (var1[1].equalsIgnoreCase(CMD_OFF)) {
            ChatMessageUtil.sendPrefixedMessage(ж诶.GRAY + "");
            ENABLED = false;
            return;
         }

         if (var1.length == 3) {
            int var2 = Integer.parseInt(var1[1]);
            int var3 = Integer.parseInt(var1[2]);
            ENABLED = true;
            targetCoords = new 衣х((float)var2, (float)var3);
            int var4 = (int)MathUtil.method1659(1.0F, TEXT_SCALE);
            ChatMessageUtil.sendPrefixedMessage("" + ж诶.GRAY + var2 + var3);
         }
      } else {
         this.printUsage();
      }
   }

   @Override
   public void printUsage() {
      this.sendFeedback(ж诶.GRAY + "");
      this.sendFeedback("" + ж诶.WHITE + ж诶.RED + ж诶.RESET);
      this.sendFeedback("" + ж诶.WHITE + ж诶.RED + ж诶.RESET);
   }

   static {
      Йт = "\u0001Навигатор отключен.";
      Й3 = "\u0001Навигатор установлен. x: \u0001, y: \u0001";
      Йш = "Навигатор [\u0001m]";
      Й弟 = "\u0001Ошибка в использовании:";
      Йб = "\u0001.gps \u0001<x, z>\u0001 - Ставит метку на ваши координаты";
      ЙЦ = "\u0001.gps \u0001<off>\u0001 - Убирает поставленную метку";
   }
}
