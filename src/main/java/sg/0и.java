package sg;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.Locale;
import java.util.function.Function;

public class 0и implements Хэ {
   ые field_229835_c_;
   до field_229836_d_;
   SuggestionProvider field_229834_b_;
   Function field_229833_a_;

   private _и/* $VF was: 0и*/(ые var1, до var2) {
      this.field_229835_c_ = var1;
      this.field_229836_d_ = var2;
   }

   @Override
   public щЖ getModifiedMessage() {
      return new йа("commands.data.storage.modified", this.field_229836_d_);
   }

   @Override
   public щЖ getGetMessage(й2 var1, double var2, int var4) {
      return new йа("commands.data.storage.get", var1, this.field_229836_d_, String.format(Locale.ROOT, "%.2f", var2), var4);
   }

   private static ые func_229840_b_(CommandContext var0) {
      return ((Эп)var0.getSource()).getServer().func_229735_aN_();
   }

   public static void Ии() {
      field_229834_b_ = (var0, var1) -> Фя.func_212476_a(func_229840_b_(var0).getSavedDataKeys(), var1);
      field_229833_a_ = var0 -> new мЩ(var0);
   }

   @Override
   public ЛЛ getData() {
      return this.field_229835_c_.getData(this.field_229836_d_);
   }

   @Override
   public void mergeData(ЛЛ var1) {
      this.field_229835_c_.setData(this.field_229836_d_, var1);
   }

   @Override
   public щЖ getQueryMessage(衣弟 var1) {
      return new йа("commands.data.storage.query", this.field_229836_d_, var1.toFormattedComponent());
   }
}
