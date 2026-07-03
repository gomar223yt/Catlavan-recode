package sg;

import org.apache.commons.lang3.Validate;

public class аР implements Вя {
   float field_218769_e;
   бВ field_218765_a;
   А衣 field_218766_b;
   int field_218767_c;
   float field_218768_d;

   public float func_218761_f() {
      return this.field_218769_e;
   }

   @Override
   public void readPacketData(6д var1) {
      this.field_218765_a = (бВ)2У.SOUND_EVENT.getByValue(var1.readVarInt());
      this.field_218766_b = (А衣)var1.readEnumValue(А衣.class);
      this.field_218767_c = var1.readVarInt();
      this.field_218768_d = var1.readFloat();
      this.field_218769_e = var1.readFloat();
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(2У.SOUND_EVENT.getId(this.field_218765_a));
      var1.writeEnumValue(this.field_218766_b);
      var1.writeVarInt(this.field_218767_c);
      var1.writeFloat(this.field_218768_d);
      var1.writeFloat(this.field_218769_e);
   }

   public void processPacket(8_ var1) {
      var1.handleSpawnMovingSoundEffect(this);
   }

   public int func_218762_d() {
      return this.field_218767_c;
   }

   public А衣 func_218760_c() {
      return this.field_218766_b;
   }

   public аР(бВ var1, А衣 var2, ЪЮ var3, float var4, float var5) {
      Validate.notNull(var1, "sound", new Object[0]);
      this.field_218765_a = var1;
      this.field_218766_b = var2;
      this.field_218767_c = var3.getEntityId();
      this.field_218768_d = var4;
      this.field_218769_e = var5;
   }

   public float func_218764_e() {
      return this.field_218768_d;
   }

   public аР() {
   }

   public бВ func_218763_b() {
      return this.field_218765_a;
   }
}
