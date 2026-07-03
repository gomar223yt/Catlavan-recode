package sg;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.function.LongSupplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class тр implements Runnable {
   int field_233519_d_;
   Logger field_233516_a_;
   ТЕ field_233521_f_;
   File field_233520_e_;
   LongSupplier field_233517_b_ = null;
   long field_233518_c_ = 0L;

   public static тр func_233524_a_(String var0) {
      return null;
   }

   public static Эъ func_233523_a_(Эъ var0, тр var1) {
      return var1 != null ? Эъ.func_233513_a_(var1.func_233522_a_(), var0) : var0;
   }

   public static void юЯ() {
      field_233516_a_ = LogManager.getLogger();
   }

   public void func_233525_b_() {
      if (this.field_233521_f_ != 衣ь.INSTANCE) {
         ЮЭ var1 = this.field_233521_f_.getResults();
         this.field_233521_f_ = 衣ь.INSTANCE;
         if (var1.nanoTime() >= 0L) {
            File var2 = new File(this.field_233520_e_, "tick-results-" + new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date()) + ".txt");
            var1.writeToFile(var2);
            field_233516_a_.info("Recorded long tick -- wrote info to: {}", var2.getAbsolutePath());
         }
      }
   }

   private тр() {
      this.field_233520_e_ = null;
      throw new RuntimeException("Synthetic constructor added by MCP, do not call");
   }

   public Эъ func_233522_a_() {
      this.field_233521_f_ = new Б4(this.field_233517_b_, () -> this.field_233519_d_, false);
      this.field_233519_d_++;
      return this.field_233521_f_;
   }
}
