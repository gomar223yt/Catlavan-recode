package sg;

import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ЗО implements Function {
   String path;
   static int FILE_TYPE_LENGHT_VALUE = 5;
   static Gson GSON;
   Logger LOGGER;
   String tagType;
   Function idToTagFunction;

   public Яе buildTagCollectionFromMap(Map var1) {
      HashMap var2 = Maps.newHashMap();
      Function var3 = var2::get;
      Function var4 = var1x -> ((Optional)this.idToTagFunction.apply(var1x)).orElse(null);

      while (!var1.isEmpty()) {
         boolean var5 = false;
         Iterator var6 = var1.entrySet().iterator();

         while (var6.hasNext()) {
            Entry var7 = (Entry)var6.next();
            Optional var8 = ((еъ$И)var7.getValue()).build(var3, var4);
            if (var8.isPresent()) {
               var2.put((до)var7.getKey(), (еъ)var8.get());
               var6.remove();
               var5 = true;
            }
         }

         if (!var5) {
            break;
         }
      }

      var1.forEach(
         (var3x, var4x) -> LOGGER.error(
               "Couldn't load {} tag {} as it is missing following references: {}",
               this.tagType,
               var3x,
               var4x.getProxyTags(var3, var4).map(Objects::toString).collect(Collectors.joining(","))
            )
      );
      return Яе.getTagCollectionFromMap(var2);
   }

   public static void чб() {
      LOGGER = LogManager.getLogger();
      GSON = new Gson();
      FILE_TYPE_LENGHT_VALUE = ".json".length();
   }

   public ЗО(Function var1, String var2, String var3) {
      this.idToTagFunction = var1;
      this.path = var2;
      this.tagType = var3;
   }

   public CompletableFuture readTagsFromManager(Йу var1, Executor var2) {
      return CompletableFuture.supplyAsync(() -> {
         HashMap var2x = Maps.newHashMap();

         for (до var4 : var1.getAllResourceLocations(this.path, var0 -> var0.endsWith(".json"))) {
            String var5 = var4.getPath();
            до var6 = new до(var4.getNamespace(), var5.substring(this.path.length() + 1, var5.length() - FILE_TYPE_LENGHT_VALUE));

            for (Ьо var8 : var1.getAllResources(var4)) {
               InputStream var9 = var8.getInputStream();
               BufferedReader var10 = new BufferedReader(new InputStreamReader(var9, StandardCharsets.UTF_8));
               JsonObject var11 = (JsonObject)必Ь.fromJson(GSON, var10, JsonObject.class);
               if (var11 == null) {
                  LOGGER.error("Couldn't load {} tag list {} from {} in data pack {} as it is empty or null", this.tagType, var6, var4, var8.getPackName());
               } else {
                  var2x.computeIfAbsent(var6, var0 -> еъ$И.create()).deserialize(var11, var8.getPackName());
               }

               var10.close();
               if (var9 != null) {
                  var9.close();
               }

               IOUtils.closeQuietly(var8);
            }
         }

         return var2x;
      }, var2);
   }
}
