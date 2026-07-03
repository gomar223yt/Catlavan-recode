package sg;

import com.google.common.collect.Maps;
import com.mojang.datafixers.DataFixer;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ЗД implements жА {
   DataFixer fixer;
   Map templates = Maps.newHashMap();
   Logger LOGGER;
   Path pathGenerated;
   Йу field_237130_d_;

   public 9П func_227458_a_(ЛЛ var1) {
      if (!var1.contains("DataVersion", 99)) {
         var1.putInt("DataVersion", 500);
      }

      9П var2 = new 9П();
      var2.read(ЦР.update(this.fixer, пС.STRUCTURE, var1, var1.getInt("DataVersion")));
      return var2;
   }

   public boolean writeToFile(до var1) {
      9П var2 = (9П)this.templates.get(var1);
      if (var2 == null) {
         return false;
      } else {
         Path var3 = this.resolvePath(var1, ".nbt");
         Path var4 = var3.getParent();
         if (var4 == null) {
            return false;
         } else {
            Files.createDirectories(Files.exists(var4) ? var4.toRealPath() : var4);
            ЛЛ var5 = var2.writeToNBT(new ЛЛ());
            FileOutputStream var6 = new FileOutputStream(var3.toFile());
            В1.writeCompressed(var5, var6);
            boolean var7 = true;
            var6.close();
            return var7;
         }
      }
   }

   private 9П loadTemplateFile(до var1) {
      if (!this.pathGenerated.toFile().isDirectory()) {
         return null;
      } else {
         Path var2 = this.resolvePath(var1, ".nbt");
         FileInputStream var3 = new FileInputStream(var2.toFile());
         9П var4 = this.loadTemplate(var3);
         var3.close();
         return var4;
      }
   }

   public Path resolvePathStructures(до var1, String var2) {
      Path var3 = this.pathGenerated.resolve(var1.getNamespace());
      Path var4 = var3.resolve("structures");
      return ЯП.resolveResourcePath(var4, var1.getPath(), var2);
   }

   public static void гЧм() {
      LOGGER = LogManager.getLogger();
   }

   public 9П getTemplate(до var1) {
      return this.templates.computeIfAbsent(var1, var1x -> {
         9П var2 = this.loadTemplateFile(var1x);
         return var2 != null ? var2 : this.loadTemplateResource(var1x);
      });
   }

   private 9П loadTemplateResource(до var1) {
      до var2 = new до(var1.getNamespace(), "structures/" + var1.getPath() + ".nbt");
      Ьо var3 = this.field_237130_d_.getResource(var2);
      9П var4 = this.loadTemplate(var3.getInputStream());
      if (var3 != null) {
         var3.close();
      }

      return var4;
   }

   public void remove(до var1) {
      this.templates.remove(var1);
   }

   public void onResourceManagerReload(Йу var1) {
      this.field_237130_d_ = var1;
      this.templates.clear();
   }

   public 9П getTemplateDefaulted(до var1) {
      9П var2 = this.getTemplate(var1);
      if (var2 == null) {
         var2 = new 9П();
         this.templates.put(var1, var2);
      }

      return var2;
   }

   public ЗД(Йу var1, Б衣$西 var2, DataFixer var3) {
      this.field_237130_d_ = var1;
      this.fixer = var3;
      this.pathGenerated = var2.resolveFilePath(и1.GENERATED).normalize();
   }

   private 9П loadTemplate(InputStream var1) {
      ЛЛ var2 = В1.readCompressed(var1);
      return this.func_227458_a_(var2);
   }

   private Path resolvePath(до var1, String var2) {
      if (var1.getPath().contains("//")) {
         throw new зк("Invalid resource path: " + var1);
      } else {
         Path var3 = this.resolvePathStructures(var1, var2);
         if (var3.startsWith(this.pathGenerated) && ЯП.isNormalized(var3) && ЯП.containsReservedName(var3)) {
            return var3;
         } else {
            throw new зк("Invalid resource path: " + var3);
         }
      }
   }
}
