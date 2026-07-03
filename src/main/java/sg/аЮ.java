package sg;

import com.google.common.collect.Sets;
import java.util.Set;
import java.util.function.Supplier;

public class аЮ implements Вя {
   ТШ gameType;
   long hashedSeed;
   boolean reducedDebugInfo;
   ИУ field_240813_g_;
   boolean hardcoreMode;
   Set field_240811_e_;
   boolean enableRespawnScreen;
   int playerId;
   ТШ field_241785_e_;
   п1$ф field_240812_f_;
   мд dimension;
   int maxPlayers;
   int viewDistance;
   boolean field_240814_m_;
   boolean field_240815_n_;

   public ТШ getGameType() {
      return this.gameType;
   }

   public long getHashedSeed() {
      return this.hashedSeed;
   }

   public boolean isReducedDebugInfo() {
      return this.reducedDebugInfo;
   }

   public boolean isHardcoreMode() {
      return this.hardcoreMode;
   }

   public Set func_240816_f_() {
      return this.field_240811_e_;
   }

   public boolean func_229743_k_() {
      return this.enableRespawnScreen;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeInt(this.playerId);
      var1.writeBoolean(this.hardcoreMode);
      var1.writeByte(this.gameType.getID());
      var1.writeByte(this.field_241785_e_.getID());
      var1.writeVarInt(this.field_240811_e_.size());

      for (мд var3 : this.field_240811_e_) {
         var1.writeResourceLocation(var3.getLocation());
      }

      var1.func_240629_a_(п1$ф.registryCodec, this.field_240812_f_);
      var1.func_240629_a_(ИУ.DIMENSION_TYPE_CODEC, (Supplier<ИУ>)() -> this.field_240813_g_);
      var1.writeResourceLocation(this.dimension.getLocation());
      var1.writeLong(this.hashedSeed);
      var1.writeVarInt(this.maxPlayers);
      var1.writeVarInt(this.viewDistance);
      var1.writeBoolean(this.reducedDebugInfo);
      var1.writeBoolean(this.enableRespawnScreen);
      var1.writeBoolean(this.field_240814_m_);
      var1.writeBoolean(this.field_240815_n_);
   }

   public аЮ(
      int var1,
      ТШ var2,
      ТШ var3,
      long var4,
      boolean var6,
      Set var7,
      п1$ф var8,
      ИУ var9,
      мд var10,
      int var11,
      int var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16
   ) {
      this.playerId = var1;
      this.field_240811_e_ = var7;
      this.field_240812_f_ = var8;
      this.field_240813_g_ = var9;
      this.dimension = var10;
      this.hashedSeed = var4;
      this.gameType = var2;
      this.field_241785_e_ = var3;
      this.maxPlayers = var11;
      this.hardcoreMode = var6;
      this.viewDistance = var12;
      this.reducedDebugInfo = var13;
      this.enableRespawnScreen = var14;
      this.field_240814_m_ = var15;
      this.field_240815_n_ = var16;
   }

   public ИУ func_244297_i() {
      return this.field_240813_g_;
   }

   public int getViewDistance() {
      return this.viewDistance;
   }

   public boolean func_240820_n_() {
      return this.field_240814_m_;
   }

   public int getPlayerId() {
      return this.playerId;
   }

   public мд func_240819_i_() {
      return this.dimension;
   }

   public ТШ func_241786_f_() {
      return this.field_241785_e_;
   }

   public п1 func_240817_g_() {
      return this.field_240812_f_;
   }

   public void processPacket(8_ var1) {
      var1.handleJoinGame(this);
   }

   public аЮ() {
   }

   public boolean func_240821_o_() {
      return this.field_240815_n_;
   }

   @Override
   public void readPacketData(6д var1) {
      this.playerId = var1.readInt();
      this.hardcoreMode = var1.readBoolean();
      this.gameType = ТШ.getByID(var1.readByte());
      this.field_241785_e_ = ТШ.getByID(var1.readByte());
      int var2 = var1.readVarInt();
      this.field_240811_e_ = Sets.newHashSet();

      for (int var3 = 0; var3 < var2; var3++) {
         this.field_240811_e_.add(мд.getOrCreateKey(2У.WORLD_KEY, var1.readResourceLocation()));
      }

      this.field_240812_f_ = (п1$ф)var1.func_240628_a_(п1$ф.registryCodec);
      this.field_240813_g_ = (ИУ)((Supplier)var1.func_240628_a_(ИУ.DIMENSION_TYPE_CODEC)).get();
      this.dimension = мд.getOrCreateKey(2У.WORLD_KEY, var1.readResourceLocation());
      this.hashedSeed = var1.readLong();
      this.maxPlayers = var1.readVarInt();
      this.viewDistance = var1.readVarInt();
      this.reducedDebugInfo = var1.readBoolean();
      this.enableRespawnScreen = var1.readBoolean();
      this.field_240814_m_ = var1.readBoolean();
      this.field_240815_n_ = var1.readBoolean();
   }
}
