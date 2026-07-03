package sg;

import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ЦА extends ЩФ implements Constable, Comparable, Iterable, Predicate {
   ImmutableSet allowedValues;
   Map nameToValue = Maps.newHashMap();

   public static ЦА create(String var0, Class var1, Enum... var2) {
      return create(var0, var1, Lists.newArrayList(var2));
   }

   public static ЦА create(String var0, Class var1, Predicate var2) {
      return create(var0, var1, Arrays.stream((Enum[])var1.getEnumConstants()).filter(var2).collect(Collectors.toList()));
   }

   @Override
   public int computeHashCode() {
      int var1 = super.computeHashCode();
      var1 = 31 * var1 + this.allowedValues.hashCode();
      return 31 * var1 + this.nameToValue.hashCode();
   }

   public static ЦА create(String var0, Class var1) {
      return create(var0, var1, Predicates.alwaysTrue());
   }

   public String getName(Enum var1) {
      return ((НO)var1).getString();
   }

   public static ЦА create(String var0, Class var1, Collection var2) {
      return new ЦА(var0, var1, var2);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 instanceof ЦА && super.equals(var1)) {
         ЦА var2 = (ЦА)var1;
         return this.allowedValues.equals(var2.allowedValues) && this.nameToValue.equals(var2.nameToValue);
      } else {
         return false;
      }
   }

   @Override
   public Optional parseValue(String var1) {
      return Optional.ofNullable((Enum)this.nameToValue.get(var1));
   }

   @Override
   public Collection getAllowedValues() {
      return this.allowedValues;
   }

   protected ЦА(String var1, Class var2, Collection var3) {
      super(var1, var2);
      this.allowedValues = ImmutableSet.copyOf(var3);

      for (Enum var5 : var3) {
         String var6 = ((НO)var5).getString();
         if (this.nameToValue.containsKey(var6)) {
            throw new IllegalArgumentException("Multiple values have the same name '" + var6 + "'");
         }

         this.nameToValue.put(var6, var5);
      }
   }
}
