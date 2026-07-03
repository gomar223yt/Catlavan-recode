package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonPrimitive;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.function.Function;

public class вЭ implements Function {
   static SimpleDateFormat DATE_TIME_FORMATTER;
   Date obtained;

   public static вЭ fromJson(String var0) {
      вЭ var1 = new вЭ();
      var1.obtained = DATE_TIME_FORMATTER.parse(var0);
      return var1;
   }

   public JsonElement serialize() {
      return (JsonElement)(this.obtained != null ? new JsonPrimitive(DATE_TIME_FORMATTER.format(this.obtained)) : JsonNull.INSTANCE);
   }

   public Date getObtained() {
      return this.obtained;
   }

   public static вЭ read(6д var0) {
      вЭ var1 = new вЭ();
      if (var0.readBoolean()) {
         var1.obtained = var0.readTime();
      }

      return var1;
   }

   public static void _в/* $VF was: 7в*/() {
      DATE_TIME_FORMATTER = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");
   }

   public void obtain() {
      this.obtained = new Date();
   }

   public void write(6д var1) {
      var1.writeBoolean(this.obtained != null);
      if (this.obtained != null) {
         var1.writeTime(this.obtained);
      }
   }

   public boolean isObtained() {
      return this.obtained != null;
   }

   @Override
   public String toString() {
      return "CriterionProgress{obtained=" + (this.obtained == null ? "false" : this.obtained) + "}";
   }

   public void reset() {
      this.obtained = null;
   }
}
