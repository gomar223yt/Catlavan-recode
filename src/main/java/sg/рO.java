package sg;

import catlavan.util.ArrayBiConsumer;
import catlavan.util.ExtendedChunk;
import com.google.common.collect.Lists;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class рO implements Вя {
   boolean fullChunk;
   int chunkX;
   int chunkZ;
   int availableSections;
   ЛЛ heightmapTags;
   int[] biomes;
   byte[] buffer;
   List tileEntityTags;
   Map customData;

   public int extractChunkData(6д var1, Пх var2, int var3) {
      int var4 = 0;
      кН[] var5 = var2.getSections();
      int var6 = 0;

      for (int var7 = var5.length; var6 < var7; var6++) {
         кН var8 = var5[var6];
         if (var8 != Пх.EMPTY_SECTION && (!this.isFullChunk() || !var8.isEmpty()) && (var3 & 1 << var6) != 0) {
            var4 |= 1 << var6;
            var8.write(var1);
         }
      }

      return var4;
   }

   public boolean isFullChunk() {
      return this.fullChunk;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeInt(this.chunkX);
      var1.writeInt(this.chunkZ);
      var1.writeBoolean(this.fullChunk);
      var1.writeVarInt(this.availableSections);
      var1.writeCompoundTag(this.heightmapTags);
      if (this.biomes != null) {
         var1.writeVarIntArray(this.biomes);
      }

      var1.writeVarInt(this.buffer.length);
      var1.writeBytes(this.buffer);
      var1.writeVarInt(this.tileEntityTags.size());

      for (ЛЛ var3 : this.tileEntityTags) {
         var1.writeCompoundTag(var3);
      }
   }

   @Override
   public void readPacketData(6д var1) {
      this.chunkX = var1.readInt();
      this.chunkZ = var1.readInt();
      this.fullChunk = var1.readBoolean();
      this.availableSections = var1.readVarInt();
      this.heightmapTags = var1.readCompoundTag();
      if (this.fullChunk) {
         this.biomes = var1.readVarIntArray(4К.BIOMES_SIZE);
      }

      int var2 = var1.readVarInt();
      if (var2 > 2097152) {
         throw new RuntimeException("Chunk Packet trying to allocate too much memory on read.");
      } else {
         this.buffer = new byte[var2];
         var1.readBytes(this.buffer);
         int var3 = var1.readVarInt();
         this.tileEntityTags = Lists.newArrayList();

         for (int var4 = 0; var4 < var3; var4++) {
            this.tileEntityTags.add(var1.readCompoundTag());
         }
      }
   }

   public рO(Пх var1, int var2) {
      ъС var3 = var1.getPos();
      this.chunkX = var3.x;
      this.chunkZ = var3.z;
      this.fullChunk = var2 == 65535;
      this.heightmapTags = new ЛЛ();

      for (Entry var5 : var1.getHeightmaps()) {
         if (((必Ч$西)var5.getKey()).isUsageClient()) {
            this.heightmapTags.put(((必Ч$西)var5.getKey()).getId(), new 7н(((必Ч)var5.getValue()).getDataArray()));
         }
      }

      if (this.fullChunk) {
         this.biomes = var1.getBiomes().getBiomeIds();
      }

      this.buffer = new byte[this.calculateChunkSize(var1, var2)];
      this.availableSections = this.extractChunkData(new 6д(this.getWriteBuffer()), var1, var2);
      this.tileEntityTags = Lists.newArrayList();

      for (Entry var12 : var1.getTileEntityMap().entrySet()) {
         цМ var6 = (цМ)var12.getKey();
         ев var7 = (ев)var12.getValue();
         int var8 = var6.getY() >> 4;
         if (this.isFullChunk() || (var2 & 1 << var8) != 0) {
            ЛЛ var9 = var7.getUpdateTag();
            this.tileEntityTags.add(var9);
         }
      }

      this.customData = new HashMap();
      ArrayBiConsumer var11 = ExtendedChunk.captureChunkData(var1);
      this.customData.put("ChunkDataOF", var11);
   }

   protected int calculateChunkSize(Пх var1, int var2) {
      int var3 = 0;
      кН[] var4 = var1.getSections();
      int var5 = 0;

      for (int var6 = var4.length; var5 < var6; var5++) {
         кН var7 = var4[var5];
         if (var7 != Пх.EMPTY_SECTION && (!this.isFullChunk() || !var7.isEmpty()) && (var2 & 1 << var5) != 0) {
            var3 += var7.getSize();
         }
      }

      return var3;
   }

   public ЛЛ getHeightmapTags() {
      return this.heightmapTags;
   }

   public int getChunkX() {
      return this.chunkX;
   }

   public List getTileEntityTags() {
      return this.tileEntityTags;
   }

   public int getChunkZ() {
      return this.chunkZ;
   }

   public void processPacket(8_ var1) {
      var1.handleChunkData(this);
   }

   public рO() {
   }

   public int getAvailableSections() {
      return this.availableSections;
   }

   private ByteBuf getWriteBuffer() {
      ByteBuf var1 = Unpooled.wrappedBuffer(this.buffer);
      var1.writerIndex(0);
      return var1;
   }

   public 6д getReadBuffer() {
      return new 6д(Unpooled.wrappedBuffer(this.buffer), this.customData);
   }

   public int[] func_244296_i() {
      return this.biomes;
   }
}
