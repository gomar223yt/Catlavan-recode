package sg;

import java.util.function.Supplier;

public class зР implements Вя {
   ИУ field_240822_a_;
   мд dimensionID;
   long hashedSeed;
   ТШ gameType;
   ТШ field_241787_e_;
   boolean field_240823_e_;
   boolean field_240824_f_;
   boolean field_240825_g_;

   public зР(ИУ var1, мд var2, long var3, ТШ var5, ТШ var6, boolean var7, boolean var8, boolean var9) {
      this.field_240822_a_ = var1;
      this.dimensionID = var2;
      this.hashedSeed = var3;
      this.gameType = var5;
      this.field_241787_e_ = var6;
      this.field_240823_e_ = var7;
      this.field_240824_f_ = var8;
      this.field_240825_g_ = var9;
   }

   public boolean func_240830_h_() {
      return this.field_240825_g_;
   }

   public мд func_240827_c_() {
      return this.dimensionID;
   }

   public зР() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.field_240822_a_ = (ИУ)((Supplier)var1.func_240628_a_(ИУ.DIMENSION_TYPE_CODEC)).get();
      this.dimensionID = мд.getOrCreateKey(2У.WORLD_KEY, var1.readResourceLocation());
      this.hashedSeed = var1.readLong();
      this.gameType = ТШ.getByID(var1.readUnsignedByte());
      this.field_241787_e_ = ТШ.getByID(var1.readUnsignedByte());
      this.field_240823_e_ = var1.readBoolean();
      this.field_240824_f_ = var1.readBoolean();
      this.field_240825_g_ = var1.readBoolean();
   }

   public ИУ func_244303_b() {
      return this.field_240822_a_;
   }

   public boolean func_240828_f_() {
      return this.field_240823_e_;
   }

   public ТШ getGameType() {
      return this.gameType;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.func_240629_a_(ИУ.DIMENSION_TYPE_CODEC, (Supplier<ИУ>)() -> this.field_240822_a_);
      var1.writeResourceLocation(this.dimensionID.getLocation());
      var1.writeLong(this.hashedSeed);
      var1.writeByte(this.gameType.getID());
      var1.writeByte(this.field_241787_e_.getID());
      var1.writeBoolean(this.field_240823_e_);
      var1.writeBoolean(this.field_240824_f_);
      var1.writeBoolean(this.field_240825_g_);
   }

   public ТШ func_241788_f_() {
      return this.field_241787_e_;
   }

   public long getHashedSeed() {
      return this.hashedSeed;
   }

   public boolean func_240829_g_() {
      return this.field_240824_f_;
   }

   public void processPacket(8_ var1) {
      var1.handleRespawn(this);
   }
}
