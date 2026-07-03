package sg;

import com.google.common.collect.Maps;
import com.google.gson.JsonDeserializer;
import java.io.Reader;
import java.util.List;
import java.util.Map;

public class 3Ц implements JsonDeserializer {
   Map mapVariants = Maps.newLinkedHashMap();
   Йш multipart;

   public _Ц/* $VF was: 3Ц*/(List var1) {
      3Ц var2 = null;

      for (3Ц var4 : var1) {
         if (var4.hasMultipartData()) {
            this.mapVariants.clear();
            var2 = var4;
         }

         this.mapVariants.putAll(var4.mapVariants);
      }

      if (var2 != null) {
         this.multipart = var2.multipart;
      }
   }

   public Йш getMultipartData() {
      return this.multipart;
   }

   @Override
   public int hashCode() {
      return 31 * this.mapVariants.hashCode() + (this.hasMultipartData() ? this.multipart.hashCode() : 0);
   }

   public static 3Ц fromJson(жэ var0, Reader var1) {
      return (3Ц)必Ь.fromJson(var0.gson, var1, 3Ц.class);
   }

   public _Ц/* $VF was: 3Ц*/(Map var1, Йш var2) {
      this.multipart = var2;
      this.mapVariants.putAll(var1);
   }

   public boolean hasMultipartData() {
      return this.multipart != null;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         if (var1 instanceof 3Ц) {
            3Ц var2 = (3Ц)var1;
            if (this.mapVariants.equals(var2.mapVariants)) {
               return this.hasMultipartData() ? this.multipart.equals(var2.multipart) : !var2.hasMultipartData();
            }
         }

         return false;
      }
   }

   public Map getVariants() {
      return this.mapVariants;
   }
}
