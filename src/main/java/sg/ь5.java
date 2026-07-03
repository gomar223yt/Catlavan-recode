package sg;

import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import java.util.Random;

public interface ь5 extends JsonSerializer, JsonDeserializer {
   до CONSTANT;
   до UNIFORM;
   до BINOMIAL;

   int generateInt(Random var1);

   static void _п() {
      CONSTANT = new до("constant");
      UNIFORM = new до("uniform");
      BINOMIAL = new до("binomial");
   }

   до getType();
}
