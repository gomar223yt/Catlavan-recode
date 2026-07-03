package sg;

import com.google.common.collect.Maps;
import com.mojang.datafixers.DataFixer;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.PushbackInputStream;
import java.util.Map;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Еш implements Supplier {
   Map savedDatum = Maps.newHashMap();
   Logger LOGGER;
   File folder;
   DataFixer dataFixer;

   public void set(Ьм var1) {
      this.savedDatum.put(var1.getName(), var1);
   }

   public Ьм get(Supplier var1, String var2) {
      Ьм var3 = (Ьм)this.savedDatum.get(var2);
      if (var3 == null && !this.savedDatum.containsKey(var2)) {
         var3 = this.loadSavedData(var1, var2);
         this.savedDatum.put(var2, var3);
      }

      return var3;
   }

   public Ьм getOrCreate(Supplier var1, String var2) {
      Ьм var3 = this.get(var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Ьм var4 = (Ьм)var1.get();
         this.set(var4);
         return var4;
      }
   }

   public void save() {
      for (Ьм var2 : this.savedDatum.values()) {
         if (var2 != null) {
            var2.save(this.getDataFile(var2.getName()));
         }
      }
   }

   public static void бп() {
      LOGGER = LogManager.getLogger();
   }

   private File getDataFile(String var1) {
      return new File(this.folder, var1 + ".dat");
   }

   private boolean isCompressed(PushbackInputStream var1) {
      byte[] var2 = new byte[2];
      boolean var3 = false;
      int var4 = var1.read(var2, 0, 2);
      if (var4 == 2) {
         int var5 = (var2[1] & 255) << 8 | var2[0] & 255;
         if (var5 == 35615) {
            var3 = true;
         }
      }

      if (var4 != 0) {
         var1.unread(var2, 0, var4);
      }

      return var3;
   }

   public Еш(File var1, DataFixer var2) {
      this.dataFixer = var2;
      this.folder = var1;
   }

   private Ьм loadSavedData(Supplier var1, String var2) {
      File var3 = this.getDataFile(var2);
      if (var3.exists()) {
         Ьм var4 = (Ьм)var1.get();
         ЛЛ var5 = this.load(var2, Тщ.getVersion().getWorldVersion());
         var4.read(var5.getCompound("data"));
         return var4;
      } else {
         return (Ьм)null;
      }
   }

   public ЛЛ load(String var1, int var2) {
      File var3 = this.getDataFile(var1);
      FileInputStream var5 = new FileInputStream(var3);
      PushbackInputStream var6 = new PushbackInputStream(var5, 2);
      ЛЛ var7;
      if (this.isCompressed(var6)) {
         var7 = В1.readCompressed(var6);
      } else {
         DataInputStream var8 = new DataInputStream(var6);
         var7 = В1.read(var8);
         var8.close();
      }

      int var11 = var7.contains("DataVersion", 99) ? var7.getInt("DataVersion") : 1343;
      ЛЛ var4 = ЦР.update(this.dataFixer, пС.SAVED_DATA, var7, var11, var2);
      var6.close();
      var5.close();
      return var4;
   }
}
