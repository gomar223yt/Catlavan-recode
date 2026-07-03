package sg;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public interface Шй extends Supplier {
   String getSectionName();

   Object deserialize(JsonObject var1);
}
