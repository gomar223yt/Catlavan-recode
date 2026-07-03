package sg;

import com.viaversion.viaversion.api.configuration.ConfigurationProvider;
import com.viaversion.viaversion.api.configuration.ViaVersionConfig;
import com.viaversion.viaversion.configuration.AbstractViaConfig;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class O诶 extends AbstractViaConfig implements ConfigurationProvider, ViaVersionConfig {
   static List 6;

   protected void handleConfig(Map var1) {
   }

   public static void жI() {
      6 = Arrays.asList(
         "anti-xray-patch",
         "bungee-ping-interval",
         "bungee-ping-save",
         "bungee-servers",
         "quick-move-action-fix",
         "nms-player-ticking",
         "velocity-ping-interval",
         "velocity-ping-save",
         "velocity-servers",
         "blockconnection-method",
         "change-1_9-hitbox",
         "change-1_14-hitbox",
         "show-shield-when-sword-in-hand",
         "left-handed-handling"
      );
   }

   public O诶(File var1) {
      super(var1);
      this.reloadConfig();
   }

   public List getUnsupportedOptions() {
      return 6;
   }
}
