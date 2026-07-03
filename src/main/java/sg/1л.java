package sg;

import com.google.common.collect.Lists;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;

class 1л implements Ш1 {
   еъ tag;

   private _л/* $VF was: 1л*/(еъ var1) {
      this.tag = var1;
   }

   @Override
   public JsonObject serialize() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("tag", зж.getManager().getItemTags().getValidatedIdFromTag(this.tag).toString());
      return var1;
   }

   @Override
   public Collection getStacks() {
      ArrayList var1 = Lists.newArrayList();

      for (ф9 var3 : this.tag.getAllElements()) {
         var1.add(new мЕ(var3));
      }

      return var1;
   }
}
