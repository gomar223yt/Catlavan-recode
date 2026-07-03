package sg;

import com.google.gson.JsonObject;
import java.util.function.Function;

public class У0 implements ъг {
   Function field_222176_t;

   public У0(Function var1) {
      this.field_222176_t = var1;
   }

   @Override
   public иЙ read(до var1, JsonObject var2) {
      return (иЙ)this.field_222176_t.apply(var1);
   }

   @Override
   public void write(6д var1, иЙ var2) {
   }

   @Override
   public иЙ read(до var1, 6д var2) {
      return (иЙ)this.field_222176_t.apply(var1);
   }
}
