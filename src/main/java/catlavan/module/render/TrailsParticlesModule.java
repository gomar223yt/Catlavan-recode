package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventData;
import catlavan.module.Module;
import catlavan.render.RenderUtil;
import catlavan.util.ColorUtil;
import catlavan.util.McContextHolder;
import catlavan.util.Vec3d;
import catlavan.util.Vec3dConsumer;
import catlavan.util.WorldToScreenUtil;
import java.util.ArrayList;
import java.util.List;
import org.lwjgl.opengl.GL11;
import sg.жм;
import sg.кШ;
import sg.оТ;
import sg.рЛ;
import sg.ф9;
import sg.衣х;

public class TrailsParticlesModule extends Module implements McContextHolder {
   List trailPoints = new ArrayList();
   static FloatSliderSetting limitAmountSetting;
   static FloatSliderSetting field_Lsgl;
   float backgroundAlpha;
   float iconOffsetX;
   float iconOffsetY;
   float iconScale;
   String limitAmountNameRu;
   float limitAmountDefault;
   float limitAmountMax;
   String limitAmountNameEn;
   String timeNameRu;
   float timeDefault;
   float timeMin;
   float timeMax;
   float timeStep;
   String timeNameEn;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof Vec3d) {
         Vec3d var2 = (Vec3d)var1;
         this.trailPoints.add(new рЛ(this, (float)var2.method7765(), (float)var2.getY(), (float)var2.getZ()));
      }

      if (var1 instanceof Vec3dConsumer) {
         Vec3dConsumer var10 = (Vec3dConsumer)var1;
      }

      if (var1 instanceof жм) {
         for (рЛ var3 : this.trailPoints) {
            var3.КС++;
         }

         int var12 = limitAmountSetting.get().intValue() / 50;
         this.trailPoints.removeIf(var1x -> var1x.КС > (float)var12);
      }

      if (var1 instanceof RenderEventData) {
         RenderEventData var13 = (RenderEventData)var1;
         if (var13.is2D()) {
            if (this.trailPoints.size() > field_Lsgl.get().intValue()) {
               this.trailPoints.remove(0);
            }

            for (рЛ var4 : this.trailPoints) {
               float var5 = var4.КO;
               float var6 = var4.К3;
               float var7 = var4.К衣;
               衣х var8 = WorldToScreenUtil.worldToScreen((double)var5, (double)var6, (double)var7);
               if (var8 != null) {
                  GL11.glPushMatrix();
                  RenderUtil.drawCircleOutlined(var8.x, var8.y, backgroundAlpha, ColorUtil.method5926(22, 22, 22, 140));
                  ф9 var9 = оТ.FIREWORK_ROCKET;
                  кШ.О(var9.getDefaultInstance(), var8.x - iconOffsetX, var8.y - iconOffsetY, false, true, iconScale);
                  GL11.glPopMatrix();
               }
            }
         }
      }
   }

   public TrailsParticlesModule() {
      this.addSettings(new AbstractModuleSetting[]{field_Lsgl, limitAmountSetting});
   }

   public static void initSettings() {
      field_Lsgl = new FloatSliderSetting(limitAmountNameRu, limitAmountDefault, 1.0F, limitAmountMax, 1.0F, limitAmountNameEn);
      limitAmountSetting = new FloatSliderSetting(timeNameRu, timeDefault, timeMin, timeMax, timeStep, timeNameEn);
   }
}
