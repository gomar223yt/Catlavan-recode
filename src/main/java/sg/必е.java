package sg;

import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import java.util.function.Consumer;
import java.util.stream.Stream;

public final class 必е implements Consumer {
   Object2BooleanMap generatingPlayers = new Object2BooleanOpenHashMap();

   public void enableGeneration(ГЕ var1) {
      this.generatingPlayers.replace(var1, false);
   }

   public void disableGeneration(ГЕ var1) {
      this.generatingPlayers.replace(var1, true);
   }

   public void removePlayer(long var1, ГЕ var3) {
      this.generatingPlayers.removeBoolean(var3);
   }

   public Stream getGeneratingPlayers(long var1) {
      return this.generatingPlayers.keySet().stream();
   }

   public void updatePlayerPosition(long var1, long var3, ГЕ var5) {
   }

   public boolean canGeneratePlayer(ГЕ var1) {
      return this.generatingPlayers.getBoolean(var1);
   }

   public boolean cannotGenerateChunks(ГЕ var1) {
      return this.generatingPlayers.getOrDefault(var1, true);
   }

   public void addPlayer(long var1, ГЕ var3, boolean var4) {
      this.generatingPlayers.put(var3, var4);
   }
}
