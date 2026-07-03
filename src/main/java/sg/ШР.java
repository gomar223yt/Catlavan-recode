package sg;

import com.mojang.datafixers.DataFixer;
import java.io.File;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ШР {
   File dataFile;
   DataFixer dataFixer;
   西ц[] hotbarSnapshots = new 西ц[9];
   Logger LOGGER;
   boolean loaded;

   private void load() {
      ЛЛ var1 = В1.read(this.dataFile);
      if (var1 != null) {
         if (!var1.contains("DataVersion", 99)) {
            var1.putInt("DataVersion", 1343);
         }

         var1 = ЦР.update(this.dataFixer, пС.HOTBAR, var1, var1.getInt("DataVersion"));

         for (int var2 = 0; var2 < 9; var2++) {
            this.hotbarSnapshots[var2].fromTag(var1.getList(String.valueOf(var2), 10));
         }
      }
   }

   public void save() {
      ЛЛ var1 = new ЛЛ();
      var1.putInt("DataVersion", Тщ.getVersion().getWorldVersion());

      for (int var2 = 0; var2 < 9; var2++) {
         var1.put(String.valueOf(var2), this.getHotbarSnapshot(var2).createTag());
      }

      В1.write(var1, this.dataFile);
   }

   public 西ц getHotbarSnapshot(int var1) {
      if (!this.loaded) {
         this.load();
         this.loaded = true;
      }

      return this.hotbarSnapshots[var1];
   }

   public ШР(File var1, DataFixer var2) {
      this.dataFile = new File(var1, "hotbar.nbt");
      this.dataFixer = var2;

      for (int var3 = 0; var3 < 9; var3++) {
         this.hotbarSnapshots[var3] = new 西ц();
      }
   }

   public static void 诶Ж() {
      LOGGER = LogManager.getLogger();
   }
}
