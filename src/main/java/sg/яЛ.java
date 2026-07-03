package sg;

import com.google.gson.JsonObject;

public class яЛ implements Шй {
   public Зж deserialize(JsonObject var1) {
      boolean var2 = 必Ь.getBoolean(var1, "blur", false);
      boolean var3 = 必Ь.getBoolean(var1, "clamp", false);
      return new Зж(var2, var3);
   }

   @Override
   public String getSectionName() {
      return "texture";
   }
}
