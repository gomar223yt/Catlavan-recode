package sg;

import java.util.List;

public class ЯХ implements Вя {
   int entityId;
   List dataManagerEntries;

   @Override
   public void readPacketData(6д var1) {
      this.entityId = var1.readVarInt();
      this.dataManagerEntries = lЦ.readEntries(var1);
   }

   public List getDataManagerEntries() {
      return this.dataManagerEntries;
   }

   public void processPacket(8_ var1) {
      var1.handleEntityMetadata(this);
   }

   public int getEntityId() {
      return this.entityId;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityId);
      lЦ.writeEntries(this.dataManagerEntries, var1);
   }

   public ЯХ() {
   }

   public ЯХ(int var1, lЦ var2, boolean var3) {
      this.entityId = var1;
      if (var3) {
         this.dataManagerEntries = var2.getAll();
         var2.setClean();
      } else {
         this.dataManagerEntries = var2.getDirty();
      }
   }
}
