package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class ЖЦ implements BiConsumer {
   Logger LOGGER;
   static Gson field_240591_b_;
   static Pattern NUMERIC_VARIABLE_PATTERN;
   static ЖЦ field_240592_d_;

   public abstract String func_230503_a_(String var1);

   public static void ыl() {
      LOGGER = LogManager.getLogger();
      field_240591_b_ = new Gson();
      NUMERIC_VARIABLE_PATTERN = Pattern.compile("%(\\d+\\$)?[\\d.]*[df]");
      field_240592_d_ = func_240595_c_();
   }

   public abstract boolean func_230506_b_(String var1);

   public static ЖЦ getInstance() {
      return field_240592_d_;
   }

   public static void func_240594_a_(ЖЦ var0) {
      field_240592_d_ = var0;
   }

   public abstract boolean func_230505_b_();

   private static ЖЦ func_240595_c_() {
      Builder var0 = ImmutableMap.builder();
      BiConsumer var1 = var0::put;
      InputStream var2 = ЖЦ.class.getResourceAsStream("/assets/minecraft/lang/en_us.json");
      func_240593_a_(var2, var1);
      if (var2 != null) {
         var2.close();
      }

      ImmutableMap var5 = var0.build();
      return new Еж(var5);
   }

   public static void func_240593_a_(InputStream var0, BiConsumer var1) {
      JsonObject var2 = (JsonObject)field_240591_b_.fromJson(new InputStreamReader(var0, StandardCharsets.UTF_8), JsonObject.class);

      for (Entry var4 : var2.entrySet()) {
         String var5 = NUMERIC_VARIABLE_PATTERN.matcher(必Ь.getString((JsonElement)var4.getValue(), (String)var4.getKey())).replaceAll("%$1s");
         var1.accept((String)var4.getKey(), var5);
      }
   }

   public List func_244260_a(List var1) {
      return var1.stream().map(getInstance()::func_241870_a).collect(ImmutableList.toImmutableList());
   }

   public abstract и诶 func_241870_a(эГ var1);
}
