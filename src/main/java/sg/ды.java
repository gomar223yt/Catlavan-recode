package sg;

import com.google.common.base.Joiner;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;

public abstract class ды {
   static ды ANY;
   Joiner JOINER;

   public static ды deserialize(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         String var1 = 必Ь.getString(var0, "type");
         if (var1.startsWith("#")) {
            до var4 = new до(var1.substring(1));
            return new ДЙ(зж.getManager().getEntityTypeTags().getTagByID(var4));
         } else {
            до var2 = new до(var1);
            1Х var3 = (1Х)2У.ENTITY_TYPE
               .getOptional(var2)
               .orElseThrow(() -> new JsonSyntaxException("Unknown entity type '" + var2 + "', valid types are: " + JOINER.join(2У.ENTITY_TYPE.keySet())));
            return new и4(var3);
         }
      } else {
         return ANY;
      }
   }

   public static ды fromType(1Х var0) {
      return new и4(var0);
   }

   public abstract boolean test(1Х var1);

   public static ды fromTag(еъ var0) {
      return new ДЙ(var0);
   }

   public static void _弟/* $VF was: 1弟*/() {
      ANY = new НЭ();
      JOINER = Joiner.on(", ");
   }

   public abstract JsonElement serialize();
}
