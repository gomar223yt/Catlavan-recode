package sg;

import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import org.apache.commons.io.IOUtils;

public class кИ implements AutoCloseable, Closeable, Ьо {
   InputStream inputStream;
   String packName;
   до location;
   InputStream metadataInputStream;
   JsonObject metadataJson;
   boolean wasMetadataRead;

   @Override
   public InputStream getInputStream() {
      return this.inputStream;
   }

   @Override
   public int hashCode() {
      int var1 = this.packName != null ? this.packName.hashCode() : 0;
      return 31 * var1 + (this.location != null ? this.location.hashCode() : 0);
   }

   @Override
   public void close() {
      this.inputStream.close();
      if (this.metadataInputStream != null) {
         this.metadataInputStream.close();
      }
   }

   public кИ(String var1, до var2, InputStream var3, InputStream var4) {
      this.packName = var1;
      this.location = var2;
      this.inputStream = var3;
      this.metadataInputStream = var4;
   }

   @Override
   public String getPackName() {
      return this.packName;
   }

   public boolean hasMetadata() {
      return this.metadataInputStream != null;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof кИ)) {
         return false;
      } else {
         кИ var2 = (кИ)var1;
         if (this.location != null) {
            if (!this.location.equals(var2.location)) {
               return false;
            }
         } else if (var2.location != null) {
            return false;
         }

         if (this.packName != null) {
            if (!this.packName.equals(var2.packName)) {
               return false;
            }
         } else if (var2.packName != null) {
            return false;
         }

         return true;
      }
   }

   @Override
   public до getLocation() {
      return this.location;
   }

   @Override
   public Object getMetadata(Шй var1) {
      if (!this.hasMetadata()) {
         return null;
      } else {
         if (this.metadataJson == null && !this.wasMetadataRead) {
            this.wasMetadataRead = true;
            Object var2 = null;
            var2 = new BufferedReader(new InputStreamReader(this.metadataInputStream, StandardCharsets.UTF_8));
            this.metadataJson = 必Ь.fromJson((Reader)var2);
            IOUtils.closeQuietly((Reader)var2);
         }

         if (this.metadataJson == null) {
            return null;
         } else {
            String var5 = var1.getSectionName();
            return this.metadataJson.has(var5) ? var1.deserialize(必Ь.getJsonObject(this.metadataJson, var5)) : null;
         }
      }
   }
}
