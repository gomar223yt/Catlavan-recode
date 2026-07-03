package sg;

import java.util.List;

public class 36 implements Вя {
   int entityId;
   int[] passengerIds;

   public int getEntityId() {
      return this.entityId;
   }

   public _6/* $VF was: 36*/(ЪЮ var1) {
      this.entityId = var1.getEntityId();
      List var2 = var1.getPassengers();
      this.passengerIds = new int[var2.size()];

      for (int var3 = 0; var3 < var2.size(); var3++) {
         this.passengerIds[var3] = ((ЪЮ)var2.get(var3)).getEntityId();
      }
   }

   public _6/* $VF was: 36*/() {
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityId);
      var1.writeVarIntArray(this.passengerIds);
   }

   public int[] getPassengerIds() {
      return this.passengerIds;
   }

   public void processPacket(8_ var1) {
      var1.handleSetPassengers(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityId = var1.readVarInt();
      this.passengerIds = var1.readVarIntArray();
   }
}
