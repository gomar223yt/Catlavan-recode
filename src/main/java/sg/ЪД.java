package sg;

import catlavan.network.ViaVersionManager;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.platform.ViaPlatformLoader;
import com.viaversion.viaversion.api.platform.providers.ViaProviders;
import com.viaversion.viaversion.api.protocol.version.VersionProvider;
import com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.MovementTransmitterProvider;

public class ЪД implements ViaPlatformLoader {
   public void load() {
      ViaProviders var1 = Via.getManager().getProviders();
      var1.use(VersionProvider.class, new IУ());
      var1.use(MovementTransmitterProvider.class, new 6п());
      if (ViaVersionManager.getInstance().getVersionChangeConsumer() != null) {
         ViaVersionManager.getInstance().getVersionChangeConsumer().accept(var1);
      }
   }

   public void unload() {
   }
}
