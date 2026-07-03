package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Supplier;

class ДЙ extends ды implements Supplier {
   еъ tag;

   @Override
   public boolean test(1Х var1) {
      return this.tag.contains(var1);
   }

   @Override
   public JsonElement serialize() {
      return new JsonPrimitive("#" + зж.getManager().getEntityTypeTags().getValidatedIdFromTag(this.tag));
   }

   public ДЙ(еъ var1) {
      this.tag = var1;
   }
}
