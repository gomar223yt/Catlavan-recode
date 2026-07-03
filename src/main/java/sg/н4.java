package sg;

import catlavan.lib.optifine.CITPotionHandler;
import catlavan.lib.optifine.Config;
import catlavan.render.MatrixStack;
import java.util.function.Consumer;

public class н4 extends Бн implements Consumer {
   Лэ modelElytra = new Лэ();
   до TEXTURE_ELYTRA;

   public н4(8у var1) {
      super(var1);
   }

   public boolean shouldRender(мЕ var1, ск var2) {
      return var1.getItem() == оТ.ELYTRA;
   }

   public void render(MatrixStack var1, ЫК var2, int var3, ск var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      мЕ var11 = var4.getItemStackFromSlot(м2.CHEST);
      if (this.shouldRender(var11, var4)) {
         до var12;
         if (var4 instanceof Иц) {
            Иц var13 = (Иц)var4;
            if (var13.isPlayerInfoSet() && var13.getLocationElytra() != null) {
               var12 = var13.getLocationElytra();
            } else if (var13.hasElytraCape() && var13.hasPlayerInfo() && var13.getLocationCape() != null && var13.isWearing(54.CAPE)) {
               var12 = var13.getLocationCape();
            } else {
               var12 = this.getElytraTexture(var11, var4);
               if (Config.isCustomSkyEnabled()) {
                  var12 = CITPotionHandler.method2305(var11, var12);
               }
            }
         } else {
            var12 = this.getElytraTexture(var11, var4);
            if (Config.isCustomSkyEnabled()) {
               var12 = CITPotionHandler.method2305(var11, var12);
            }
         }

         var1.push();
         var1.translate(0.0, 0.0, 0.125);
         this.getEntityModel().copyModelAttributesTo(this.modelElytra);
         this.modelElytra.setRotationAngles(var4, var5, var6, var8, var9, var10);
         5г var14 = 2я.getArmorVertexBuilder(var2, Аж.getArmorCutoutNoCull(var12), false, var11.hasEffect());
         this.modelElytra.render(var1, var14, var3, Ощ.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
         var1.pop();
      }
   }

   public до getElytraTexture(мЕ var1, ск var2) {
      return TEXTURE_ELYTRA;
   }

   public static void дз() {
      TEXTURE_ELYTRA = new до("textures/entity/elytra.png");
   }
}
