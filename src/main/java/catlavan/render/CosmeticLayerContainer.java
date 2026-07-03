package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.network.PacketErrorHandler;
import sg.Иц;
import sg.ШС;
import sg.ЫК;

public class CosmeticLayerContainer implements PacketErrorHandler {
   PlayerModelLayer[] layers = new PlayerModelLayer[0];
   boolean enabled = false;

   public void addLayer(PlayerModelLayer var1) {
      this.layers = (PlayerModelLayer[])Config.arrayAppend(this.layers, var1);
   }

   public void render(ШС var1, Иц var2, MatrixStack var3, ЫК var4, int var5, int var6) {
      if (this.enabled) {
         for (int var7 = 0; var7 < this.layers.length; var7++) {
            PlayerModelLayer var8 = this.layers[var7];
            var8.render(var1, var2, var3, var4, var5, var6);
         }
      }
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public PlayerModelLayer[] getLayers() {
      return this.layers;
   }

   public boolean isEnabled() {
      return this.enabled;
   }
}
