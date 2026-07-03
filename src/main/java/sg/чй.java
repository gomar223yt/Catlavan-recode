package sg;

import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class чй implements AutoCloseable, Ж诶 {
   Logger LOGGER;
   File file;

   private static String getFullPath(ЩС var0, до var1) {
      return String.format("%s/%s/%s", var0.getDirectoryName(), var1.getNamespace(), var1.getPath());
   }

   public static void НЬ() {
      LOGGER = LogManager.getLogger();
   }

   @Override
   public InputStream getResourceStream(ЩС var1, до var2) {
      return this.getInputStream(getFullPath(var1, var2));
   }

   @Override
   public String getName() {
      return this.file.getName();
   }

   protected static String getRelativeString(File var0, File var1) {
      return var0.toURI().relativize(var1.toURI()).getPath();
   }

   protected void onIgnoreNonLowercaseNamespace(String var1) {
      LOGGER.warn("ResourcePack: ignored non-lowercase namespace: {} in {}", var1, this.file);
   }

   @Override
   public Object getMetadata(Шй var1) {
      InputStream var3 = this.getInputStream("pack.mcmeta");
      Object var2 = getResourceMetadata(var1, var3);
      if (var3 != null) {
         var3.close();
      }

      return var2;
   }

   public чй(File var1) {
      this.file = var1;
   }

   protected abstract InputStream getInputStream(String var1);

   @Override
   public InputStream getRootResourceStream(String var1) {
      if (!var1.contains("/") && !var1.contains("\\")) {
         return this.getInputStream(var1);
      } else {
         throw new IllegalArgumentException("Root resources can only be filenames, not paths (no / allowed!)");
      }
   }

   public static Object getResourceMetadata(Шй var0, InputStream var1) {
      BufferedReader var3 = new BufferedReader(new InputStreamReader(var1, StandardCharsets.UTF_8));
      JsonObject var2 = 必Ь.fromJson(var3);
      var3.close();
      return !var2.has(var0.getSectionName()) ? null : var0.deserialize(必Ь.getJsonObject(var2, var0.getSectionName()));
   }

   protected abstract boolean resourceExists(String var1);

   @Override
   public boolean resourceExists(ЩС var1, до var2) {
      return this.resourceExists(getFullPath(var1, var2));
   }
}
