package catlavan.gui.clickgui;

import catlavan.render.RenderUtil;
import catlavan.util.McContextHolder;
import java.awt.Color;
import sg.до;

public class TexturedBackgroundRenderer implements McContextHolder {
   static String texturePath;

   public void render() {
      RenderUtil.drawTextureColored(
         new до(texturePath), 0.0F, 0.0F, (float)McContextHolder.mc.getMainWindow().scaledWidth(), (float)McContextHolder.mc.getMainWindow().scaledHeight(), -1
      );
      RenderUtil.drawSimpleRoundedRect(
         0.0F,
         0.0F,
         (float)McContextHolder.mc.getMainWindow().scaledWidth(),
         (float)McContextHolder.mc.getMainWindow().scaledHeight(),
         0.0F,
         new Color(0, 0, 0, 56).getRGB()
      );
   }
}
