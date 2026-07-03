package sg;

import com.google.common.collect.ArrayTable;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.common.collect.Table;
import com.google.common.collect.UnmodifiableIterator;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public abstract class 必Э implements Comparable {
   ImmutableMap properties;
   Table field_235894_e_;
   MapCodec field_235893_d_;
   Object instance;
   Function field_235890_a_;

   private Map func_235902_b_(ЩФ var1, Comparable var2) {
      HashMap var3 = Maps.newHashMap(this.properties);
      var3.put(var1, var2);
      return var3;
   }

   public void func_235899_a_(Map var1) {
      if (this.field_235894_e_ != null) {
         throw new IllegalStateException();
      } else {
         HashBasedTable var2 = HashBasedTable.create();
         UnmodifiableIterator var3 = this.properties.entrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            ЩФ var5 = (ЩФ)var4.getKey();

            for (Comparable var7 : var5.getAllowedValues()) {
               if (var7 != var4.getValue()) {
                  var2.put(var5, var7, var1.get(this.func_235902_b_(var5, var7)));
               }
            }
         }

         this.field_235894_e_ = (Table)(var2.isEmpty() ? var2 : ArrayTable.create(var2));
      }
   }

   public Object func_235896_a_(ЩФ var1) {
      return this.with(var1, (Comparable)func_235898_a_(var1.getAllowedValues(), this.get(var1)));
   }

   public ImmutableMap getValues() {
      return this.properties;
   }

   protected static Object func_235898_a_(Collection var0, Object var1) {
      Iterator var2 = var0.iterator();

      while (var2.hasNext()) {
         if (var2.next().equals(var1)) {
            if (var2.hasNext()) {
               return var2.next();
            }

            return var0.iterator().next();
         }
      }

      return var2.next();
   }

   public Comparable get(ЩФ var1) {
      Comparable var2 = (Comparable)this.properties.get(var1);
      if (var2 == null) {
         throw new IllegalArgumentException("Cannot get property " + var1 + " as it does not exist in " + this.instance);
      } else {
         return (Comparable)var1.getValueClass().cast(var2);
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.instance);
      if (!this.getValues().isEmpty()) {
         var1.append('[');
         var1.append(this.getValues().entrySet().stream().<CharSequence>map(field_235890_a_).collect(Collectors.joining(",")));
         var1.append(']');
      }

      return var1.toString();
   }

   public static void щХ() {
      field_235890_a_ = new 必Э$西();
   }

   public Object with(ЩФ var1, Comparable var2) {
      Comparable var3 = (Comparable)this.properties.get(var1);
      if (var3 == null) {
         throw new IllegalArgumentException("Cannot set property " + var1 + " as it does not exist in " + this.instance);
      } else if (var3 == var2) {
         return this;
      } else {
         Object var4 = this.field_235894_e_.get(var1, var2);
         if (var4 == null) {
            throw new IllegalArgumentException("Cannot set property " + var1 + " to " + var2 + " on " + this.instance + ", it is not an allowed value");
         } else {
            return var4;
         }
      }
   }

   public Collection getProperties() {
      return Collections.unmodifiableCollection(this.properties.keySet());
   }

   public boolean hasProperty(ЩФ var1) {
      return this.properties.containsKey(var1);
   }

   protected static Codec func_235897_a_(Codec var0, Function var1) {
      return var0.dispatch("Name", var0x -> var0x.instance, var1x -> {
         必Э var2 = (必Э)var1.apply(var1x);
         return var2.getValues().isEmpty() ? Codec.unit(var2) : var2.field_235893_d_.fieldOf("Properties").codec();
      });
   }

   protected 必Э(Object var1, ImmutableMap var2, MapCodec var3) {
      this.instance = var1;
      this.properties = var2;
      this.field_235893_d_ = var3;
   }

   public Optional func_235903_d_(ЩФ var1) {
      Comparable var2 = (Comparable)this.properties.get(var1);
      return var2 == null ? Optional.empty() : Optional.of((Comparable)var1.getValueClass().cast(var2));
   }
}
