package sg;

import com.google.common.collect.Lists;
import java.util.List;

public class ДЩ implements Вя {
   List blockLightData;
   int skyLightUpdateMask;
   int chunkX;
   int chunkZ;
   boolean field_241783_i_;
   int blockLightUpdateMask;
   int skyLightResetMask;
   int blockLightResetMask;
   List skyLightData;

   public List getBlockLightData() {
      return this.blockLightData;
   }

   public int getSkyLightUpdateMask() {
      return this.skyLightUpdateMask;
   }

   @Override
   public void readPacketData(6д var1) {
      this.chunkX = var1.readVarInt();
      this.chunkZ = var1.readVarInt();
      this.field_241783_i_ = var1.readBoolean();
      this.skyLightUpdateMask = var1.readVarInt();
      this.blockLightUpdateMask = var1.readVarInt();
      this.skyLightResetMask = var1.readVarInt();
      this.blockLightResetMask = var1.readVarInt();
      this.skyLightData = Lists.newArrayList();

      for (int var2 = 0; var2 < 18; var2++) {
         if ((this.skyLightUpdateMask & 1 << var2) != 0) {
            this.skyLightData.add(var1.readByteArray(2048));
         }
      }

      this.blockLightData = Lists.newArrayList();

      for (int var3 = 0; var3 < 18; var3++) {
         if ((this.blockLightUpdateMask & 1 << var3) != 0) {
            this.blockLightData.add(var1.readByteArray(2048));
         }
      }
   }

   public List getSkyLightData() {
      return this.skyLightData;
   }

   public ДЩ(ъС var1, 20 var2, int var3, int var4, boolean var5) {
      this.chunkX = var1.x;
      this.chunkZ = var1.z;
      this.field_241783_i_ = var5;
      this.skyLightUpdateMask = var3;
      this.blockLightUpdateMask = var4;
      this.skyLightData = Lists.newArrayList();
      this.blockLightData = Lists.newArrayList();

      for (int var6 = 0; var6 < 18; var6++) {
         if ((this.skyLightUpdateMask & 1 << var6) != 0) {
            1Ъ var7 = var2.getLightEngine(ЮЦ.SKY).getData(Гд.from(var1, -1 + var6));
            if (var7 != null && !var7.isEmpty()) {
               this.skyLightData.add((byte[])var7.getData().clone());
            } else {
               this.skyLightUpdateMask &= ~(1 << var6);
               if (var7 != null) {
                  this.skyLightResetMask |= 1 << var6;
               }
            }
         }

         if ((this.blockLightUpdateMask & 1 << var6) != 0) {
            1Ъ var8 = var2.getLightEngine(ЮЦ.BLOCK).getData(Гд.from(var1, -1 + var6));
            if (var8 != null && !var8.isEmpty()) {
               this.blockLightData.add((byte[])var8.getData().clone());
            } else {
               this.blockLightUpdateMask &= ~(1 << var6);
               if (var8 != null) {
                  this.blockLightResetMask |= 1 << var6;
               }
            }
         }
      }
   }

   public int getChunkZ() {
      return this.chunkZ;
   }

   public boolean func_241784_j_() {
      return this.field_241783_i_;
   }

   public void processPacket(8_ var1) {
      var1.handleUpdateLight(this);
   }

   public ДЩ(ъС var1, 20 var2, boolean var3) {
      this.chunkX = var1.x;
      this.chunkZ = var1.z;
      this.field_241783_i_ = var3;
      this.skyLightData = Lists.newArrayList();
      this.blockLightData = Lists.newArrayList();

      for (int var4 = 0; var4 < 18; var4++) {
         1Ъ var5 = var2.getLightEngine(ЮЦ.SKY).getData(Гд.from(var1, -1 + var4));
         1Ъ var6 = var2.getLightEngine(ЮЦ.BLOCK).getData(Гд.from(var1, -1 + var4));
         if (var5 != null) {
            if (var5.isEmpty()) {
               this.skyLightResetMask |= 1 << var4;
            } else {
               this.skyLightUpdateMask |= 1 << var4;
               this.skyLightData.add((byte[])var5.getData().clone());
            }
         }

         if (var6 != null) {
            if (var6.isEmpty()) {
               this.blockLightResetMask |= 1 << var4;
            } else {
               this.blockLightUpdateMask |= 1 << var4;
               this.blockLightData.add((byte[])var6.getData().clone());
            }
         }
      }
   }

   public int getBlockLightResetMask() {
      return this.blockLightResetMask;
   }

   public int getSkyLightResetMask() {
      return this.skyLightResetMask;
   }

   public ДЩ() {
   }

   public int getBlockLightUpdateMask() {
      return this.blockLightUpdateMask;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.chunkX);
      var1.writeVarInt(this.chunkZ);
      var1.writeBoolean(this.field_241783_i_);
      var1.writeVarInt(this.skyLightUpdateMask);
      var1.writeVarInt(this.blockLightUpdateMask);
      var1.writeVarInt(this.skyLightResetMask);
      var1.writeVarInt(this.blockLightResetMask);

      for (byte[] var3 : this.skyLightData) {
         var1.writeByteArray(var3);
      }

      for (byte[] var5 : this.blockLightData) {
         var1.writeByteArray(var5);
      }
   }

   public int getChunkX() {
      return this.chunkX;
   }
}
