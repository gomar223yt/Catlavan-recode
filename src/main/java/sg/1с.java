package sg;

public class 1с implements Вя {
   щш action;
   int entityId;
   boolean field_241791_e_;
   ф hand;
   Ды hitVec;

   public щш getAction() {
      return this.action;
   }

   public void processPacket(必к var1) {
      var1.processUseEntity(this);
   }

   public ЪЮ getEntityFromWorld(Вг var1) {
      return var1.getEntityByID(this.entityId);
   }

   public boolean func_241792_e_() {
      return this.field_241791_e_;
   }

   public _с/* $VF was: 1с*/(ЪЮ var1, ф var2, boolean var3) {
      this.entityId = var1.getEntityId();
      this.action = щш.INTERACT;
      this.hand = var2;
      this.field_241791_e_ = var3;
   }

   public ф getHand() {
      return this.hand;
   }

   public _с/* $VF was: 1с*/() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityId = var1.readVarInt();
      this.action = (щш)var1.readEnumValue(щш.class);
      if (this.action == щш.INTERACT_AT) {
         this.hitVec = new Ды((double)var1.readFloat(), (double)var1.readFloat(), (double)var1.readFloat());
      }

      if (this.action == щш.INTERACT || this.action == щш.INTERACT_AT) {
         this.hand = (ф)var1.readEnumValue(ф.class);
      }

      this.field_241791_e_ = var1.readBoolean();
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityId);
      var1.writeEnumValue(this.action);
      if (this.action == щш.INTERACT_AT) {
         var1.writeFloat((float)this.hitVec.x);
         var1.writeFloat((float)this.hitVec.y);
         var1.writeFloat((float)this.hitVec.z);
      }

      if (this.action == щш.INTERACT || this.action == щш.INTERACT_AT) {
         var1.writeEnumValue(this.hand);
      }

      var1.writeBoolean(this.field_241791_e_);
   }

   public Ды getHitVec() {
      return this.hitVec;
   }

   public _с/* $VF was: 1с*/(ЪЮ var1, ф var2, Ды var3, boolean var4) {
      this.entityId = var1.getEntityId();
      this.action = щш.INTERACT_AT;
      this.hand = var2;
      this.hitVec = var3;
      this.field_241791_e_ = var4;
   }

   public _с/* $VF was: 1с*/(ЪЮ var1, boolean var2) {
      this.entityId = var1.getEntityId();
      this.action = щш.ATTACK;
      this.field_241791_e_ = var2;
   }
}
