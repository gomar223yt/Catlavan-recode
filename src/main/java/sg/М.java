package sg;

import com.mojang.datafixers.DataFixer;
import java.io.File;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class М {
   File playerDataFolder;
   Logger LOGGER;
   DataFixer fixer;

   public String[] getSeenPlayerUUIDs() {
      String[] var1 = this.playerDataFolder.list();
      if (var1 == null) {
         var1 = new String[0];
      }

      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var1[var2].endsWith(".dat")) {
            var1[var2] = var1[var2].substring(0, var1[var2].length() - 4);
         }
      }

      return var1;
   }

   public void savePlayerData(М3 var1) {
      ЛЛ var2 = var1.writeWithoutTypeId(new ЛЛ());
      File var3 = File.createTempFile(var1.getCachedUniqueIdString() + "-", ".dat", this.playerDataFolder);
      В1.writeCompressed(var2, var3);
      File var4 = new File(this.playerDataFolder, var1.getCachedUniqueIdString() + ".dat");
      File var5 = new File(this.playerDataFolder, var1.getCachedUniqueIdString() + ".dat_old");
      诶У.backupThenUpdate(var4, var3, var5);
   }

   public static void OШ() {
      LOGGER = LogManager.getLogger();
   }

   public М(Б衣$西 var1, DataFixer var2) {
      this.fixer = var2;
      this.playerDataFolder = var1.resolveFilePath(и1.PLAYERDATA).toFile();
      this.playerDataFolder.mkdirs();
   }

   public ЛЛ loadPlayerData(М3 var1) {
      ЛЛ var2 = null;
      File var3 = new File(this.playerDataFolder, var1.getCachedUniqueIdString() + ".dat");
      if (var3.exists() && var3.isFile()) {
         var2 = В1.readCompressed(var3);
      }

      if (var2 != null) {
         int var4 = var2.contains("DataVersion", 3) ? var2.getInt("DataVersion") : -1;
         var1.read(ЦР.update(this.fixer, пС.PLAYER, var2, var4));
      }

      return var2;
   }
}
