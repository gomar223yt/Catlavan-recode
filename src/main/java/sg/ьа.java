package sg;

import com.mojang.datafixers.util.Function4;
import com.mojang.serialization.Lifecycle;
import java.util.Set;

public interface ьа extends Function4 {
   void addServerBranding(String var1, boolean var2);

   void setGameType(ТШ var1);

   ЛЛ serialize(п1 var1, ЛЛ var2);

   String getWorldName();

   default void addToCrashReport(西Ъ var1) {
      var1.addDetail("Known server brands", () -> String.join(", ", this.getServerBranding()));
      var1.addDetail("Level was modded", () -> Boolean.toString(this.isModded()));
      var1.addDetail("Level storage version", () -> {
         int var1x = this.getStorageVersionId();
         return String.format("0x%05X - %s", var1x, this.getStorageVersionName(var1x));
      });
   }

   яl getDifficulty();

   void setDragonFightData(ЛЛ var1);

   мц getDatapackCodec();

   boolean isDifficultyLocked();

   void setDatapackCodec(мц var1);

   вЯ getGameRulesInstance();

   void setDifficulty(яl var1);

   Lifecycle getLifecycle();

   boolean isHardcore();

   ТШ getGameType();

   ЛЛ getDragonFightData();

   ЛЛ getHostPlayerNBT();

   ап getWorldSettings();

   И2 getDimensionGeneratorSettings();

   void setDifficultyLocked(boolean var1);

   boolean areCommandsAllowed();

   default String getStorageVersionName(int var1) {
      switch (var1) {
         case 19132:
            return "McRegion";
         case 19133:
            return "Anvil";
         default:
            return "Unknown?";
      }
   }

   void setCustomBossEventData(ЛЛ var1);

   5р getServerWorldInfo();

   ЛЛ getCustomBossEventData();

   Set getServerBranding();

   int getStorageVersionId();

   boolean isModded();
}
