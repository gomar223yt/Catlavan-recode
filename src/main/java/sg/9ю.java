package sg;

import com.google.common.base.MoreObjects;
import com.google.common.base.Splitter;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class 9ю implements пВ {
   String key;
   String value;
   static Splitter SPLITTER;

   @Override
   public Predicate getPredicate(4ч var1) {
      ЩФ var2 = var1.getProperty(this.key);
      if (var2 == null) {
         throw new RuntimeException(String.format("Unknown property '%s' on '%s'", this.key, ((Лм)var1.getOwner()).toString()));
      } else {
         String var3 = this.value;
         boolean var4 = !var3.isEmpty() && var3.charAt(0) == '!';
         if (var4) {
            var3 = var3.substring(1);
         }

         List var5 = SPLITTER.splitToList(var3);
         if (var5.isEmpty()) {
            throw new RuntimeException(String.format("Empty value '%s' for property '%s' on '%s'", this.value, this.key, ((Лм)var1.getOwner()).toString()));
         } else {
            Predicate var6;
            if (var5.size() == 1) {
               var6 = this.makePropertyPredicate(var1, var2, var3);
            } else {
               List var7 = var5.stream().map(var3x -> this.makePropertyPredicate(var1, var2, var3x)).collect(Collectors.toList());
               var6 = var1x -> var7.stream().anyMatch(var1xx -> var1xx.test(var1x));
            }

            return var4 ? var6.negate() : var6;
         }
      }
   }

   public static void Же() {
      SPLITTER = Splitter.on('|').omitEmptyStrings();
   }

   public _ю/* $VF was: 9ю*/(String var1, String var2) {
      this.key = var1;
      this.value = var2;
   }

   private Predicate makePropertyPredicate(4ч var1, ЩФ var2, String var3) {
      Optional var4 = var2.parseValue(var3);
      if (!var4.isPresent()) {
         throw new RuntimeException(
            String.format("Unknown value '%s' for property '%s' on '%s' in '%s'", var3, this.key, ((Лм)var1.getOwner()).toString(), this.value)
         );
      } else {
         return var2x -> var2x.get(var2).equals(var4.get());
      }
   }

   @Override
   public String toString() {
      return MoreObjects.toStringHelper(this).add("key", this.key).add("value", this.value).toString();
   }
}
