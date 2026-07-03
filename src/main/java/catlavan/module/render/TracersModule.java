package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventData;
import catlavan.module.Module;
import catlavan.util.BiConsumerImpl;
import catlavan.util.ColorUtil;
import catlavan.util.McContextHolder;
import java.awt.Color;
import org.lwjgl.opengl.GL11;
import sg.Ды;
import sg.ЖБ;
import sg.Иц;
import sg.М3;
import sg.ЪЮ;
import sg.Я3;
import sg.лМ;
import sg.西ж;

public class TracersModule extends Module implements McContextHolder {
   static String settingNameWidth = "Ширина";
   static float defaultLineWidth = 0.8F;
   static float minLineWidth = 0.5F;
   static float maxLineWidth = 1.5F;
   static float stepLineWidth = 0.1F;
   static String displayNameWidth = "Width";
   FloatSliderSetting widthSetting = new FloatSliderSetting(settingNameWidth, defaultLineWidth, minLineWidth, maxLineWidth, stepLineWidth, displayNameWidth);
   static 西ж mc;
   static double lineDepth = 150.0;
   ЖБ tessellator;
   Я3 bufferBuilder;

   public Ды getPrevPos(ЪЮ var1) {
      return new Ды(var1.prevPosX, var1.prevPosY, var1.prevPosZ);
   }

   public TracersModule() {
      this.addSettings(new AbstractModuleSetting[]{this.widthSetting});
   }

   public Ды getInterpolatedPos(ЪЮ var1) {
      Ды var2 = this.getPrevPos(var1);
      return var2.add(var1.getPositionVec().subtract(var2).scale((double)mc.getRenderPartialTicks()));
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof RenderEventData) {
         RenderEventData var2 = (RenderEventData)var1;
         if (var2.is3D()) {
            GL11.glPushMatrix();
            GL11.glDisable(3553);
            GL11.glDisable(2929);
            GL11.glEnable(3042);
            GL11.glEnable(2848);
            GL11.glLineWidth(this.widthSetting.get().floatValue());
            Ды var3 = new Ды(0.0, 0.0, lineDepth)
               .rotatePitch((float)(-Math.toRadians((double)mc.getRenderManager().info.getPitch())))
               .rotateYaw((float)(-Math.toRadians((double)mc.getRenderManager().info.getYaw())));

            for (Иц var5 : mc.world.getPlayers()) {
               if (var5.isAlive() && mc.player != var5 && var5.getUniqueID().equals(М3.getOfflineUUID(var5.getName().getString()))) {
                  Ды var6 = this.getInterpolatedPos(var5).subtract(mc.getRenderManager().info.getProjectedView());
                  int var7 = new Color(255, 255, 255, 255).getRGB();
                  if (BiConsumerImpl.й.contains(var5.getName().getString())) {
                     var7 = new Color(0, 255, 0, 255).getRGB();
                  }

                  ColorUtil.initDefaultColor(var7);
                  tessellator.begin(1, лМ.POSITION);
                  tessellator.pos(var3.x, var3.y, var3.z).endVertex();
                  tessellator.pos(var6.x, var6.y, var6.z).endVertex();
                  bufferBuilder.draw();
               }
            }

            GL11.glDisable(3042);
            GL11.glDisable(2848);
            GL11.glEnable(3553);
            GL11.glEnable(2929);
            GL11.glPopMatrix();
         }
      }
   }
}
