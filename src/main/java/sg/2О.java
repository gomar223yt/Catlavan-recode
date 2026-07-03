package sg;

public class 2О implements Вя {
   Ъ6 field_210392_b;
   long seed;
   СЮ mirror;
   цМ field_210395_e;
   boolean field_210400_j;
   boolean field_210401_k;
   цМ pos;
   弟Г mode;
   String name;
   цМ size;
   Х9 rotation;
   String field_210399_i;
   float integrity;
   boolean field_210402_l;

   public Ъ6 func_210384_b() {
      return this.field_210392_b;
   }

   public long getSeed() {
      return this.seed;
   }

   public СЮ getMirror() {
      return this.mirror;
   }

   public цМ getPosition() {
      return this.field_210395_e;
   }

   public boolean shouldIgnoreEntities() {
      return this.field_210400_j;
   }

   public boolean shouldShowAir() {
      return this.field_210401_k;
   }

   @Override
   public void readPacketData(6д var1) {
      this.pos = var1.readBlockPos();
      this.field_210392_b = (Ъ6)var1.readEnumValue(Ъ6.class);
      this.mode = (弟Г)var1.readEnumValue(弟Г.class);
      this.name = var1.readString(32767);
      byte var2 = 48;
      this.field_210395_e = new цМ(УХ.clamp(var1.readByte(), -48, 48), УХ.clamp(var1.readByte(), -48, 48), УХ.clamp(var1.readByte(), -48, 48));
      byte var3 = 48;
      this.size = new цМ(УХ.clamp(var1.readByte(), 0, 48), УХ.clamp(var1.readByte(), 0, 48), УХ.clamp(var1.readByte(), 0, 48));
      this.mirror = (СЮ)var1.readEnumValue(СЮ.class);
      this.rotation = (Х9)var1.readEnumValue(Х9.class);
      this.field_210399_i = var1.readString(12);
      this.integrity = УХ.clamp(var1.readFloat(), 0.0F, 1.0F);
      this.seed = var1.readVarLong();
      byte var4 = var1.readByte();
      this.field_210400_j = (var4 & 1) != 0;
      this.field_210401_k = (var4 & 2) != 0;
      this.field_210402_l = (var4 & 4) != 0;
   }

   public _О/* $VF was: 2О*/(
      цМ var1,
      Ъ6 var2,
      弟Г var3,
      String var4,
      цМ var5,
      цМ var6,
      СЮ var7,
      Х9 var8,
      String var9,
      boolean var10,
      boolean var11,
      boolean var12,
      float var13,
      long var14
   ) {
      this.pos = var1;
      this.field_210392_b = var2;
      this.mode = var3;
      this.name = var4;
      this.field_210395_e = var5;
      this.size = var6;
      this.mirror = var7;
      this.rotation = var8;
      this.field_210399_i = var9;
      this.field_210400_j = var10;
      this.field_210401_k = var11;
      this.field_210402_l = var12;
      this.integrity = var13;
      this.seed = var14;
   }

   public float getIntegrity() {
      return this.integrity;
   }

   public boolean shouldShowBoundingBox() {
      return this.field_210402_l;
   }

   public Х9 getRotation() {
      return this.rotation;
   }

   public String getName() {
      return this.name;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeBlockPos(this.pos);
      var1.writeEnumValue(this.field_210392_b);
      var1.writeEnumValue(this.mode);
      var1.writeString(this.name);
      var1.writeByte(this.field_210395_e.getX());
      var1.writeByte(this.field_210395_e.getY());
      var1.writeByte(this.field_210395_e.getZ());
      var1.writeByte(this.size.getX());
      var1.writeByte(this.size.getY());
      var1.writeByte(this.size.getZ());
      var1.writeEnumValue(this.mirror);
      var1.writeEnumValue(this.rotation);
      var1.writeString(this.field_210399_i);
      var1.writeFloat(this.integrity);
      var1.writeVarLong(this.seed);
      byte var2 = 0;
      if (this.field_210400_j) {
         var2 |= 1;
      }

      if (this.field_210401_k) {
         var2 |= 2;
      }

      if (this.field_210402_l) {
         var2 |= 4;
      }

      var1.writeByte(var2);
   }

   public 弟Г getMode() {
      return this.mode;
   }

   public цМ getPos() {
      return this.pos;
   }

   public void processPacket(必к var1) {
      var1.processUpdateStructureBlock(this);
   }

   public _О/* $VF was: 2О*/() {
   }

   public цМ getSize() {
      return this.size;
   }

   public String getMetadata() {
      return this.field_210399_i;
   }
}
