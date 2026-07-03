package sg;

import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSortedMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.UnmodifiableIterator;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.Encoder;
import com.mojang.serialization.MapCodec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class 4ч implements Supplier {
   ImmutableList validStates;
   ImmutableSortedMap properties;
   Object owner;
   Pattern NAME_PATTERN;

   public ImmutableList getValidStates() {
      return this.validStates;
   }

   public 必Э getBaseState() {
      return (必Э)this.validStates.get(0);
   }

   public ЩФ getProperty(String var1) {
      return (ЩФ)this.properties.get(var1);
   }

   protected _ч/* $VF was: 4ч*/(Function var1, Object var2, 4ч$西 var3, Map var4) {
      this.owner = var2;
      this.properties = ImmutableSortedMap.copyOf(var4);
      Supplier var5 = () -> (必Э)var1.apply(var2);
      MapCodec var6 = MapCodec.of(Encoder.empty(), Decoder.unit(var5));
      UnmodifiableIterator var7 = this.properties.entrySet().iterator();

      while (var7.hasNext()) {
         Entry var8 = (Entry)var7.next();
         var6 = func_241487_a_(var6, var5, (String)var8.getKey(), (ЩФ)var8.getValue());
      }

      MapCodec var13 = var6;
      LinkedHashMap var14 = Maps.newLinkedHashMap();
      ArrayList var9 = Lists.newArrayList();
      Stream var10 = Stream.of(Collections.emptyList());
      UnmodifiableIterator var11 = this.properties.values().iterator();

      while (var11.hasNext()) {
         ЩФ var12 = (ЩФ)var11.next();
         var10 = var10.flatMap(var1x -> var12.getAllowedValues().stream().map(var2x -> {
               ArrayList var3x = Lists.newArrayList(var1x);
               var3x.add(Pair.of(var12, var2x));
               return var3x;
            }));
      }

      var10.forEach(var5x -> {
         ImmutableMap var6x = var5x.stream().collect(ImmutableMap.toImmutableMap(Pair::getFirst, Pair::getSecond));
         必Э var7x = (必Э)var3.create(var2, var6x, var13);
         var14.put(var6x, var7x);
         var9.add(var7x);
      });

      for (必Э var16 : var9) {
         var16.func_235899_a_(var14);
      }

      this.validStates = ImmutableList.copyOf(var9);
   }

   public Collection getProperties() {
      return this.properties.values();
   }

   public static void _и/* $VF was: 4и*/() {
      NAME_PATTERN = Pattern.compile("^[a-z0-9_]+$");
   }

   @Override
   public String toString() {
      return MoreObjects.toStringHelper(this)
         .add("block", this.owner)
         .add("properties", this.properties.values().stream().map(ЩФ::getName).collect(Collectors.toList()))
         .toString();
   }

   public Object getOwner() {
      return this.owner;
   }

   private static MapCodec func_241487_a_(MapCodec var0, Supplier var1, String var2, ЩФ var3) {
      return Codec.mapPair(var0, var3.func_241492_e_().fieldOf(var2).setPartial(() -> var3.func_241489_a_((必Э)var1.get())))
         .xmap(var1x -> (必Э)((必Э)var1x.getFirst()).with(var3, ((ЩФ$西)var1x.getSecond()).func_241493_b_()), var1x -> Pair.of(var1x, var3.func_241489_a_(var1x)));
   }
}
