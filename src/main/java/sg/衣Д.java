package sg;

import com.google.common.collect.Maps;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 衣Д implements чр {
   Map field_216344_c = Maps.newHashMap();
   Map field_216345_d = Maps.newHashMap();
   Logger LOGGER;
   衣Д field_216342_a;

   public 衣Д func_216340_a(мН var1) {
      this.field_216344_c.put(var1.func_216310_a(), var1);
      this.field_216345_d.put(var1.func_216311_b(), var1);
      return this;
   }

   private мН func_216338_a(Class var1) {
      return (мН)this.field_216345_d.get(var1);
   }

   public ЛЛ func_216339_a(чр var1) {
      мН var2 = this.func_216338_a(var1.getClass());
      ЛЛ var3 = new ЛЛ();
      var2.write(var3, var1);
      var3.putString("Type", var2.func_216310_a().toString());
      return var3;
   }

   public чр func_216341_a(ЛЛ var1) {
      до var2 = до.tryCreate(var1.getString("Type"));
      мН var3 = (мН)this.field_216344_c.get(var2);
      if (var3 == null) {
         LOGGER.error("Failed to deserialize timer callback: " + var1);
         return null;
      } else {
         return var3.read(var1);
      }
   }

   public static void ШЗ() {
      LOGGER = LogManager.getLogger();
      field_216342_a = new 衣Д().func_216340_a(new у必()).func_216340_a(new рЧ());
   }
}
