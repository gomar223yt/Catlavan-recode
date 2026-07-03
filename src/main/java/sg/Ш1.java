package sg;

import com.google.gson.JsonObject;
import java.util.Collection;
import java.util.function.IntFunction;

interface Ш1 extends IntFunction {
   JsonObject serialize();

   Collection getStacks();
}
