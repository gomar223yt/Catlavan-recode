package sg;

import java.util.UUID;

public class АУ implements Вя {
   UUID id;

   public АУ(UUID var1) {
      this.id = var1;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeUniqueId(this.id);
   }

   public ЪЮ getEntity(Oм var1) {
      return var1.getEntityByUuid(this.id);
   }

   public АУ() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.id = var1.readUniqueId();
   }

   public void processPacket(必к var1) {
      var1.handleSpectate(this);
   }
}
