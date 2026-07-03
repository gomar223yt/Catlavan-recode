package sg;

import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.ArgumentType;
import java.util.function.Supplier;

public interface дб extends Supplier {
   void write(ArgumentType var1, JsonObject var2);

   ArgumentType read(6д var1);

   void write(ArgumentType var1, 6д var2);
}
