package sg;

public class Иь implements Вя {
   ЭВ action;
   int auxData;
   int entityID;
   static boolean lastUpdatedSprint = false;

   public ЭВ getAction() {
      return this.action;
   }

   public int getAuxData() {
      return this.auxData;
   }

   public void processPacket(必к var1) {
      var1.processEntityAction(this);
   }

   public Иь(ЪЮ var1, ЭВ var2) {
      this(var1, var2, 0);
   }

   public Иь(ЪЮ var1, ЭВ var2, int var3) {
      this.entityID = var1.getEntityId();
      this.action = var2;
      this.auxData = var3;
      if (var2 == ЭВ.START_SPRINTING) {
         lastUpdatedSprint = true;
      } else if (var2 == ЭВ.STOP_SPRINTING) {
         lastUpdatedSprint = false;
      }
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityID = var1.readVarInt();
      this.action = (ЭВ)var1.readEnumValue(ЭВ.class);
      this.auxData = var1.readVarInt();
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityID);
      var1.writeEnumValue(this.action);
      var1.writeVarInt(this.auxData);
   }

   public Иь() {
   }
}
