package sg;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.Map;

public class Я_ implements Вя {
   Object2IntMap statisticMap;

   private void readValues(Пщ var1, 6д var2) {
      int var3 = var2.readVarInt();
      int var4 = var2.readVarInt();
      this.statisticMap.put(var1.get(var1.getRegistry().getByValue(var3)), var4);
   }

   private int func_197683_a(Оы var1) {
      return var1.getType().getRegistry().getId(var1.getValue());
   }

   public Я_() {
   }

   public Map getStatisticMap() {
      return this.statisticMap;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.statisticMap.size());
      ObjectIterator var2 = this.statisticMap.object2IntEntrySet().iterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         Оы var4 = (Оы)var3.getKey();
         var1.writeVarInt(2У.STATS.getId(var4.getType()));
         var1.writeVarInt(this.func_197683_a(var4));
         var1.writeVarInt(var3.getIntValue());
      }
   }

   public Я_(Object2IntMap var1) {
      this.statisticMap = var1;
   }

   @Override
   public void readPacketData(6д var1) {
      int var2 = var1.readVarInt();
      this.statisticMap = new Object2IntOpenHashMap(var2);

      for (int var3 = 0; var3 < var2; var3++) {
         this.readValues((Пщ)2У.STATS.getByValue(var1.readVarInt()), var1);
      }
   }

   public void processPacket(8_ var1) {
      var1.handleStatistics(this);
   }
}
