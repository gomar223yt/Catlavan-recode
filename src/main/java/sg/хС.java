package sg;

import catlavan.network.ViaVersionManager;
import com.viaversion.viabackwards.api.ViaBackwardsPlatform;
import java.io.File;
import java.util.logging.Logger;

public class хС implements ViaBackwardsPlatform {
   File д;

   public Logger getLogger() {
      return ViaVersionManager.logger;
   }

   public хС(File var1) {
      this.д = var1;
      this.init(this.д);
   }

   public void disable() {
   }

   public boolean isOutdated() {
      return false;
   }

   public File getDataFolder() {
      return this.д;
   }
}
