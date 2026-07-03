package catlavan.config;

import catlavan.manager.PlayerModelManager;
import catlavan.network.PacketErrorHandler;
import catlavan.render.CosmeticLayerContainer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import sg.лЭ;

public class JsonConfigDownloadCallback implements PacketErrorHandler {
   String configKey = null;

   public JsonConfigDownloadCallback(String var1) {
      this.configKey = var1;
   }

   @Override
   public void onComplete(String var1, byte[] var2, Throwable var3) {
      if (var2 != null) {
         String var4 = new String(var2, "ASCII");
         JsonParser var5 = new JsonParser();
         JsonElement var6 = var5.parse(var4);
         лЭ var7 = new лЭ(this.configKey);
         CosmeticLayerContainer var8 = var7.д(var6);
         if (var8 != null) {
            var8.setEnabled(true);
            PlayerModelManager.putModelData(this.configKey, var8);
         }
      }
   }
}
