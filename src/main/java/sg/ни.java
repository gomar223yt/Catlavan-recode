package sg;

public class ни implements Вя {
   Су$西 sourceAnchor;
   double x;
   double y;
   double z;
   boolean isEntity;
   int entityId;
   Су$西 targetAnchor;

   public ни() {
   }

   public Су$西 getSourceAnchor() {
      return this.sourceAnchor;
   }

   public void processPacket(8_ var1) {
      var1.handlePlayerLook(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.sourceAnchor = (Су$西)var1.readEnumValue(Су$西.class);
      this.x = var1.readDouble();
      this.y = var1.readDouble();
      this.z = var1.readDouble();
      if (var1.readBoolean()) {
         this.isEntity = true;
         this.entityId = var1.readVarInt();
         this.targetAnchor = (Су$西)var1.readEnumValue(Су$西.class);
      }
   }

   public Ды getTargetPosition(Вг var1) {
      if (this.isEntity) {
         ЪЮ var2 = var1.getEntityByID(this.entityId);
         return var2 == null ? new Ды(this.x, this.y, this.z) : this.targetAnchor.apply(var2);
      } else {
         return new Ды(this.x, this.y, this.z);
      }
   }

   public ни(Су$西 var1, double var2, double var4, double var6) {
      this.sourceAnchor = var1;
      this.x = var2;
      this.y = var4;
      this.z = var6;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeEnumValue(this.sourceAnchor);
      var1.writeDouble(this.x);
      var1.writeDouble(this.y);
      var1.writeDouble(this.z);
      var1.writeBoolean(this.isEntity);
      if (this.isEntity) {
         var1.writeVarInt(this.entityId);
         var1.writeEnumValue(this.targetAnchor);
      }
   }

   public ни(Су$西 var1, ЪЮ var2, Су$西 var3) {
      this.sourceAnchor = var1;
      this.entityId = var2.getEntityId();
      this.targetAnchor = var3;
      Ды var4 = var3.apply(var2);
      this.x = var4.x;
      this.y = var4.y;
      this.z = var4.z;
      this.isEntity = true;
   }
}
