package sg;

import catlavan.util.OptiFineLanguageManager;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 4Д extends ЖЦ implements BiConsumer {
   Map field_239495_c_;
   boolean field_239496_d_;
   Logger field_239493_a_;

   public Map getLanguageData() {
      return this.field_239495_c_;
   }

   private _Д/* $VF was: 4Д*/(Map var1, boolean var2) {
      this.field_239495_c_ = var1;
      this.field_239496_d_ = var2;
   }

   @Override
   public String func_230503_a_(String var1) {
      return this.field_239495_c_.getOrDefault(var1, var1);
   }

   private static void func_239498_a_(List var0, Map var1) {
      for (Ьо var3 : var0) {
         InputStream var4 = var3.getInputStream();
         ЖЦ.func_240593_a_(var4, var1::put);
         if (var4 != null) {
            var4.close();
         }
      }
   }

   @Override
   public и诶 func_241870_a(эГ var1) {
      return ЫП.func_243508_a(var1, this.field_239496_d_);
   }

   public static 4Д func_239497_a_(Йу var0, List var1) {
      HashMap var2 = Maps.newHashMap();
      boolean var3 = false;

      for (кГ var5 : var1) {
         var3 |= var5.isBidirectional();
         String var6 = String.format("lang/%s.json", var5.getCode());

         for (String var8 : var0.getResourceNamespaces()) {
            до var9 = new до(var8, var6);
            func_239498_a_(var0.getAllResources(var9), var2);
            OptiFineLanguageManager.loadFromResourceManager(var0, var5.getCode(), var2);
         }
      }

      return new 4Д(ImmutableMap.copyOf(var2), var3);
   }

   @Override
   public boolean func_230506_b_(String var1) {
      return this.field_239495_c_.containsKey(var1);
   }

   public static void _ц/* $VF was: 2ц*/() {
      field_239493_a_ = LogManager.getLogger();
   }

   @Override
   public boolean func_230505_b_() {
      return this.field_239496_d_;
   }
}
