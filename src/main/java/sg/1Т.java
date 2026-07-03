package sg;

import com.viaversion.viaversion.api.platform.ViaInjector;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet;
import com.viaversion.viaversion.libs.fastutil.ints.IntSortedSet;
import com.viaversion.viaversion.libs.gson.JsonObject;

public class 1Т implements ViaInjector {
   public void uninject() {
   }

   public void inject() {
   }

   public String getDecoderName() {
      return "via-decoder";
   }

   public IntSortedSet getServerProtocolVersions() {
      IntLinkedOpenHashSet var1 = new IntLinkedOpenHashSet();

      for (ProtocolVersion var3 : ProtocolVersion.getProtocols()) {
         if (var3.getVersion() >= ProtocolVersion.v1_7_1.getVersion()) {
            var1.add(var3.getVersion());
         }
      }

      return var1;
   }

   public JsonObject getDump() {
      return new JsonObject();
   }

   public String getEncoderName() {
      return "via-encoder";
   }

   public int getServerProtocolVersion() {
      return this.getServerProtocolVersions().firstInt();
   }
}
