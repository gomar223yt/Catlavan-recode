package sg;

import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import java.util.List;

public class Ще implements Вя {
   List field_241789_b_;
   int entityID;

   public List func_241790_c_() {
      return this.field_241789_b_;
   }

   public int getEntityID() {
      return this.entityID;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityID);
      int var2 = this.field_241789_b_.size();

      for (int var3 = 0; var3 < var2; var3++) {
         Pair var4 = (Pair)this.field_241789_b_.get(var3);
         м2 var5 = (м2)var4.getFirst();
         boolean var6 = var3 != var2 - 1;
         int var7 = var5.ordinal();
         var1.writeByte(var6 ? var7 | -128 : var7);
         var1.writeItemStack((мЕ)var4.getSecond());
      }
   }

   public void processPacket(8_ var1) {
      var1.handleEntityEquipment(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityID = var1.readVarInt();
      м2[] var2 = м2.values();

      byte var3;
      do {
         var3 = var1.readByte();
         м2 var4 = var2[var3 & 127];
         мЕ var5 = var1.readItemStack();
         this.field_241789_b_.add(Pair.of(var4, var5));
      } while ((var3 & -128) != 0);
   }

   public Ще(int var1, List var2) {
      this.entityID = var1;
      this.field_241789_b_ = var2;
   }

   public Ще() {
      this.field_241789_b_ = Lists.newArrayList();
   }
}
