package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Щ implements AutoCloseable {
   ОI reloadListener;
   Map field_238546_d_ = Maps.newHashMap();
   Map field_238547_f_ = ImmutableMap.of();
   цЩ textureManager;
   static до field_238544_a_;
   ЦO field_238545_c_;
   Logger LOGGER;

   public ОI getReloadListener() {
      return this.reloadListener;
   }

   public Щ(цЩ var1) {
      this.reloadListener = new Oу(this);
      this.textureManager = var1;
      this.field_238545_c_ = (ЦO)诶У.make(new ЦO(var1, field_238544_a_), var0 -> var0.setGlyphProviders(Lists.newArrayList(new пЭ[]{new пс()})));
   }

   public бщ func_238548_a_() {
      return new бщ(var1 -> this.field_238546_d_.getOrDefault(this.field_238547_f_.getOrDefault(var1, var1), this.field_238545_c_));
   }

   public static void иК() {
      LOGGER = LogManager.getLogger();
      field_238544_a_ = new до("minecraft", "missing");
   }

   public void func_238551_a_(Map var1) {
      this.field_238547_f_ = var1;
   }

   @Override
   public void close() {
      this.field_238546_d_.values().forEach(ЦO::close);
      this.field_238545_c_.close();
   }
}
