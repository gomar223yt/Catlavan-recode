package sg;

import java.io.File;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class Ьм implements Supplier {
   Logger LOGGER;
   String name;
   boolean dirty;

   public abstract void read(ЛЛ var1);

   public void save(File var1) {
      if (this.isDirty()) {
         ЛЛ var2 = new ЛЛ();
         var2.put("data", this.write(new ЛЛ()));
         var2.putInt("DataVersion", Тщ.getVersion().getWorldVersion());
         В1.writeCompressed(var2, var1);
         this.setDirty(false);
      }
   }

   public String getName() {
      return this.name;
   }

   public void markDirty() {
      this.setDirty(true);
   }

   public void setDirty(boolean var1) {
      this.dirty = var1;
   }

   public static void _Ъ/* $VF was: 9Ъ*/() {
      LOGGER = LogManager.getLogger();
   }

   public boolean isDirty() {
      return this.dirty;
   }

   public Ьм(String var1) {
      this.name = var1;
   }

   public abstract ЛЛ write(ЛЛ var1);
}
