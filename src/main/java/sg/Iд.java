package sg;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public class Iд implements Вя {
   List snapshots = Lists.newArrayList();
   int entityId;

   public Iд(int var1, Collection var2) {
      this.entityId = var1;

      for (лр var4 : var2) {
         this.snapshots.add(new ь必(this, var4.getAttribute(), var4.getBaseValue(), var4.getModifierListCopy()));
      }
   }

   public List getSnapshots() {
      return this.snapshots;
   }

   public void processPacket(8_ var1) {
      var1.handleEntityProperties(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityId);
      var1.writeInt(this.snapshots.size());

      for (ь必 var3 : this.snapshots) {
         var1.writeResourceLocation(2У.ATTRIBUTE.getKey(var3.func_240834_a_()));
         var1.writeDouble(var3.getBaseValue());
         var1.writeVarInt(var3.getModifiers().size());

         for (ЭШ var5 : var3.getModifiers()) {
            var1.writeUniqueId(var5.getID());
            var1.writeDouble(var5.getAmount());
            var1.writeByte(var5.getOperation().getId());
         }
      }
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityId = var1.readVarInt();
      int var2 = var1.readInt();

      for (int var3 = 0; var3 < var2; var3++) {
         до var4 = var1.readResourceLocation();
         Фч var5 = (Фч)2У.ATTRIBUTE.getOrDefault(var4);
         double var6 = var1.readDouble();
         ArrayList var8 = Lists.newArrayList();
         int var9 = var1.readVarInt();

         for (int var10 = 0; var10 < var9; var10++) {
            UUID var11 = var1.readUniqueId();
            var8.add(new ЭШ(var11, "Unknown synced attribute modifier", var1.readDouble(), ЭШ$西.byId(var1.readByte())));
         }

         this.snapshots.add(new ь必(this, var5, var6, var8));
      }
   }

   public int getEntityId() {
      return this.entityId;
   }

   public Iд() {
   }
}
