package sg;

import java.io.File;
import java.io.FileFilter;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class фс implements Ц2 {
   static FileFilter FILE_FILTER;
   File folder;
   л8 field_232610_c_;

   private Supplier makePackSupplier(File var1) {
      return var1.isDirectory() ? () -> new 9к(var1) : () -> new аз(var1);
   }

   public static void Иц() {
      FILE_FILTER = var0 -> {
         boolean var1 = var0.isFile() && var0.getName().endsWith(".zip");
         boolean var2 = var0.isDirectory() && new File(var0, "pack.mcmeta").isFile();
         return var1 || var2;
      };
   }

   public фс(File var1, л8 var2) {
      this.folder = var1;
      this.field_232610_c_ = var2;
   }

   @Override
   public void findPacks(Consumer var1, эд$ф var2) {
      if (!this.folder.isDirectory()) {
         this.folder.mkdirs();
      }

      File[] var3 = this.folder.listFiles(FILE_FILTER);
      if (var3 != null) {
         for (File var7 : var3) {
            String var8 = "file/" + var7.getName();
            эд var9 = эд.createResourcePack(var8, false, this.makePackSupplier(var7), var2, эд$西.TOP, this.field_232610_c_);
            if (var9 != null) {
               var1.accept(var9);
            }
         }
      }
   }
}
