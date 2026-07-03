package sg;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 5м {
   Gson field_234048_d_ = 必7.func_237386_a_().create();
   до field_234046_b_;
   Зl field_234047_c_;
   Logger field_234045_a_;

   public _м/* $VF was: 5м*/(до var1, Зl var2) {
      this.field_234046_b_ = var1;
      this.field_234047_c_ = var2;
   }

   public static void аН() {
      field_234045_a_ = LogManager.getLogger();
   }

   public final _Ъ[] func_234050_a_(JsonArray var1, String var2, б必 var3) {
      _Ъ[] var4 = (_Ъ[])this.field_234048_d_.fromJson(var1, _Ъ[].class);
      ъЫ var5 = new ъЫ(var3, this.field_234047_c_::func_227517_a_, var0 -> null);

      for (_Ъ var9 : var4) {
         var9.func_225580_a_(var5);
         var5.getProblems().forEach((var1x, var2x) -> field_234045_a_.warn("Found validation problem in advancement trigger {}/{}: {}", var2, var1x, var2x));
      }

      return var4;
   }

   public до func_234049_a_() {
      return this.field_234046_b_;
   }
}
