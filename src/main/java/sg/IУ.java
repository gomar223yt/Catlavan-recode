package sg;

import catlavan.network.ViaVersionManager;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.version.VersionProvider;
import com.viaversion.viaversion.protocols.base.BaseVersionProvider;

public class IУ extends BaseVersionProvider implements VersionProvider {
   public int getClosestServerProtocol(UserConnection var1) {
      return var1.isClientSide() ? ViaVersionManager.getInstance().getActiveVersion().getVersion() : super.getClosestServerProtocol(var1);
   }
}
