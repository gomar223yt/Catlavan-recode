package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import java.util.List;
import java.util.function.Supplier;

public class хи implements Supplier {
   String baseName;
   ImmutableList effects;

   public хи(хЛ... var1) {
      this((String)null, var1);
   }

   public хи(String var1, хЛ... var2) {
      this.baseName = var1;
      this.effects = ImmutableList.copyOf(var2);
   }

   public boolean hasInstantEffect() {
      if (!this.effects.isEmpty()) {
         UnmodifiableIterator var1 = this.effects.iterator();

         while (var1.hasNext()) {
            хЛ var2 = (хЛ)var1.next();
            if (var2.getPotion().isInstant()) {
               return true;
            }
         }
      }

      return false;
   }

   public String getNamePrefixed(String var1) {
      return var1 + (this.baseName == null ? 2У.POTION.getKey(this).getPath() : this.baseName);
   }

   public static хи getPotionTypeForName(String var0) {
      return (хи)2У.POTION.getOrDefault(до.tryCreate(var0));
   }

   public List getEffects() {
      return this.effects;
   }
}
