package sg;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;

public class 2Ы implements Шй {
   @Override
   public String getSectionName() {
      return "pack";
   }

   public ФН deserialize(JsonObject var1) {
      рЗ var2 = щЖ$西.getComponentFromJson(var1.get("description"));
      if (var2 == null) {
         throw new JsonParseException("Invalid/missing description!");
      } else {
         int var3 = 必Ь.getInt(var1, "pack_format");
         return new ФН(var2, var3);
      }
   }
}
