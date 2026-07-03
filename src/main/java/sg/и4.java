package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

class и4 extends ды implements lЫ {
   1Х type;

   @Override
   public JsonElement serialize() {
      return new JsonPrimitive(2У.ENTITY_TYPE.getKey(this.type).toString());
   }

   @Override
   public boolean test(1Х var1) {
      return this.type == var1;
   }

   public и4(1Х var1) {
      this.type = var1;
   }
}
