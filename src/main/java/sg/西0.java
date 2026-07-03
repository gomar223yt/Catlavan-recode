package sg;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;

public class 西0 implements Consumer {
   Map attributeMap;

   public static 西0$西 createMutableAttribute() {
      return new 西0$西();
   }

   public double getAttributeBaseValue(Фч var1) {
      return this.getModifier(var1).getBaseValue();
   }

   public boolean hasAttribute(Фч var1) {
      return this.attributeMap.containsKey(var1);
   }

   public double getAttributeValue(Фч var1) {
      return this.getModifier(var1).getValue();
   }

   public 西0(Map var1) {
      this.attributeMap = ImmutableMap.copyOf(var1);
   }

   public лр createImmutableAttributeInstance(Consumer var1, Фч var2) {
      лр var3 = (лр)this.attributeMap.get(var2);
      if (var3 == null) {
         return null;
      } else {
         лр var4 = new лр(var2, var1);
         var4.copyValuesFromInstance(var3);
         return var4;
      }
   }

   private лр getModifier(Фч var1) {
      лр var2 = (лр)this.attributeMap.get(var1);
      if (var2 == null) {
         throw new IllegalArgumentException("Can't find attribute " + 2У.ATTRIBUTE.getKey(var1));
      } else {
         return var2;
      }
   }

   public boolean hasModifier(Фч var1, UUID var2) {
      лр var3 = (лр)this.attributeMap.get(var1);
      return var3 != null && var3.getModifier(var2) != null;
   }

   public double getAttributeModifierValue(Фч var1, UUID var2) {
      ЭШ var3 = this.getModifier(var1).getModifier(var2);
      if (var3 == null) {
         throw new IllegalArgumentException("Can't find modifier " + var2 + " on attribute " + 2У.ATTRIBUTE.getKey(var1));
      } else {
         return var3.getAmount();
      }
   }
}
