package sg;

import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType.StringType;

public class оС implements дб {
   public void write(StringArgumentType var1, 6д var2) {
      var2.writeEnumValue(var1.getType());
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void write(StringArgumentType var1, JsonObject var2) {
      switch (ЦС.$SwitchMap$com$mojang$brigadier$arguments$StringArgumentType$StringType[var1.getType().ordinal()]) {
         case 1:
            var2.addProperty("type", "word");
            break;
         case 2:
            var2.addProperty("type", "phrase");
            break;
         case 3:
         default:
            var2.addProperty("type", "greedy");
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public StringArgumentType read(6д var1) {
      StringType var2 = (StringType)var1.readEnumValue(StringType.class);
      switch (ЦС.$SwitchMap$com$mojang$brigadier$arguments$StringArgumentType$StringType[var2.ordinal()]) {
         case 1:
            return StringArgumentType.word();
         case 2:
            return StringArgumentType.string();
         case 3:
         default:
            return StringArgumentType.greedyString();
      }
   }
}
