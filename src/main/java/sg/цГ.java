package sg;

import catlavan.network.ViaVersionManager;
import com.viaversion.viaversion.api.ViaAPI;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;

public class цГ extends ProtocolVersion implements ViaAPI {
   int еА;

   public цГ(int var1, String var2, int var3) {
      super(var1, var2);
      this.еА = var3;
   }

   public boolean newerThanOrEqualTo(ProtocolVersion var1) {
      return this.getIndex() <= ViaVersionManager.getVersionByProtocol(var1).getIndex();
   }

   public boolean newerThan(ProtocolVersion var1) {
      return this.getIndex() < ViaVersionManager.getVersionByProtocol(var1).getIndex();
   }

   public boolean olderThanOrEqualTo(ProtocolVersion var1) {
      return this.getIndex() >= ViaVersionManager.getVersionByProtocol(var1).getIndex();
   }

   public boolean olderThan(ProtocolVersion var1) {
      return this.getIndex() > ViaVersionManager.getVersionByProtocol(var1).getIndex();
   }

   public boolean equalTo(ProtocolVersion var1) {
      return this.getIndex() == ViaVersionManager.getVersionByProtocol(var1).getIndex();
   }

   public int getIndex() {
      return this.еА;
   }
}
