package sg;

import com.google.common.collect.Maps;
import com.google.common.io.Files;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ъе implements AutoCloseable, Ж诶 {
   Map namespaceFiles;
   Map rootFiles = Maps.newHashMap();
   Logger LOGGER;

   public File getFile(до var1) {
      return (File)this.namespaceFiles.get(var1);
   }

   public Collection getFiles(String var1, String var2, int var3, Predicate var4) {
      return this.namespaceFiles.keySet().stream().filter(var3x -> {
         String var4x = var3x.getPath();
         return var3x.getNamespace().equals(var2) && !var4x.endsWith(".mcmeta") && var4x.startsWith(var1 + "/") && var4.test(var4x);
      }).collect(Collectors.toList());
   }

   public ъе(File var1, String var2) {
      this.namespaceFiles = Maps.newHashMap();
      File var3 = new File(var1, "objects");
      File var4 = new File(var1, "indexes/" + var2 + ".json");
      Object var5 = null;
      var5 = Files.newReader(var4, StandardCharsets.UTF_8);
      JsonObject var6 = 必Ь.fromJson((Reader)var5);
      JsonObject var7 = 必Ь.getJsonObject(var6, "objects", (JsonObject)null);
      if (var7 != null) {
         for (Entry var9 : var7.entrySet()) {
            JsonObject var10 = (JsonObject)var9.getValue();
            String var11 = (String)var9.getKey();
            String[] var12 = var11.split("/", 2);
            String var13 = 必Ь.getString(var10, "hash");
            File var14 = new File(var3, var13.substring(0, 2) + "/" + var13);
            if (var12.length == 1) {
               this.rootFiles.put(var12[0], var14);
            } else {
               this.namespaceFiles.put(new до(var12[0], var12[1]), var14);
            }
         }
      }

      IOUtils.closeQuietly((Reader)var5);
   }

   protected ъе() {
      this.namespaceFiles = Maps.newHashMap();
   }

   public File getFile(String var1) {
      return (File)this.rootFiles.get(var1);
   }

   public static void ТЬ() {
      LOGGER = LogManager.getLogger();
   }
}
