package sg;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class 8х implements Вя {
   boolean firstSync;
   Map advancementsToAdd;
   Set advancementsToRemove;
   Map progressUpdates;

   public void processPacket(8_ var1) {
      var1.handleAdvancementInfo(this);
   }

   public _х/* $VF was: 8х*/(boolean var1, Collection var2, Set var3, Map var4) {
      this.firstSync = var1;
      this.advancementsToAdd = Maps.newHashMap();

      for (6а var6 : var2) {
         this.advancementsToAdd.put(var6.getId(), var6.copy());
      }

      this.advancementsToRemove = var3;
      this.progressUpdates = Maps.newHashMap(var4);
   }

   public Set getAdvancementsToRemove() {
      return this.advancementsToRemove;
   }

   public Map getProgressUpdates() {
      return this.progressUpdates;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeBoolean(this.firstSync);
      var1.writeVarInt(this.advancementsToAdd.size());

      for (Entry var3 : this.advancementsToAdd.entrySet()) {
         до var4 = (до)var3.getKey();
         6а$西 var5 = (6а$西)var3.getValue();
         var1.writeResourceLocation(var4);
         var5.writeTo(var1);
      }

      var1.writeVarInt(this.advancementsToRemove.size());

      for (до var8 : this.advancementsToRemove) {
         var1.writeResourceLocation(var8);
      }

      var1.writeVarInt(this.progressUpdates.size());

      for (Entry var9 : this.progressUpdates.entrySet()) {
         var1.writeResourceLocation((до)var9.getKey());
         ((к5)var9.getValue()).serializeToNetwork(var1);
      }
   }

   public _х/* $VF was: 8х*/() {
   }

   public Map getAdvancementsToAdd() {
      return this.advancementsToAdd;
   }

   public boolean isFirstSync() {
      return this.firstSync;
   }

   @Override
   public void readPacketData(6д var1) {
      this.firstSync = var1.readBoolean();
      this.advancementsToAdd = Maps.newHashMap();
      this.advancementsToRemove = Sets.newLinkedHashSet();
      this.progressUpdates = Maps.newHashMap();
      int var2 = var1.readVarInt();

      for (int var3 = 0; var3 < var2; var3++) {
         до var4 = var1.readResourceLocation();
         6а$西 var5 = 6а$西.readFrom(var1);
         this.advancementsToAdd.put(var4, var5);
      }

      var2 = var1.readVarInt();

      for (int var8 = 0; var8 < var2; var8++) {
         до var10 = var1.readResourceLocation();
         this.advancementsToRemove.add(var10);
      }

      var2 = var1.readVarInt();

      for (int var9 = 0; var9 < var2; var9++) {
         до var11 = var1.readResourceLocation();
         this.progressUpdates.put(var11, к5.fromNetwork(var1));
      }
   }
}
