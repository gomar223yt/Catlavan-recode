package sg;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Щl implements Consumer {
   Map uuid_gossips_mapping = Maps.newHashMap();

   public Dynamic write(DynamicOps var1) {
      return new Dynamic(var1, var1.createList(this.getGossipEntries().map(var1x -> var1x.write(var1)).map(Dynamic::getValue)));
   }

   public int getReputation(UUID var1, Predicate var2) {
      Бы var3 = (Бы)this.uuid_gossips_mapping.get(var1);
      return var3 != null ? var3.weightedValue(var2) : 0;
   }

   public void read(Dynamic var1) {
      var1.asStream()
         .map(5Ф::read)
         .flatMap(var0 -> 诶У.streamOptional(var0.result()))
         .forEach(var1x -> this.getOrCreate(var1x.target).gossipTypeMap.put(var1x.type, var1x.value));
   }

   private static int getMax(int var0, int var1) {
      return Math.max(var0, var1);
   }

   public void transferFrom(Щl var1, Random var2, int var3) {
      Collection var4 = var1.selectGossipsForTransfer(var2, var3);
      var4.forEach(var1x -> {
         int var2x = var1x.value - var1x.type.decayPerTransfer;
         if (var2x >= 2) {
            this.getOrCreate(var1x.target).gossipTypeMap.mergeInt(var1x.type, var2x, Щl::getMax);
         }
      });
   }

   private int mergeValuesForAddition(Щш var1, int var2, int var3) {
      int var4 = var2 + var3;
      return var4 > var1.max ? Math.max(var1.max, var2) : var4;
   }

   public void tick() {
      Iterator var1 = this.uuid_gossips_mapping.values().iterator();

      while (var1.hasNext()) {
         Бы var2 = (Бы)var1.next();
         var2.decay();
         if (var2.isGossipTypeMapEmpty()) {
            var1.remove();
         }
      }
   }

   private Stream getGossipEntries() {
      return this.uuid_gossips_mapping.entrySet().stream().flatMap(var0 -> ((Бы)var0.getValue()).unpack((UUID)var0.getKey()));
   }

   private Бы getOrCreate(UUID var1) {
      return this.uuid_gossips_mapping.computeIfAbsent(var1, var0 -> new Бы());
   }

   public void add(UUID var1, Щш var2, int var3) {
      Бы var4 = this.getOrCreate(var1);
      var4.gossipTypeMap.mergeInt(var2, var3, (var2x, var3x) -> this.mergeValuesForAddition(var2, var2x, var3x));
      var4.putGossipType(var2);
      if (var4.isGossipTypeMapEmpty()) {
         this.uuid_gossips_mapping.remove(var1);
      }
   }

   private Collection selectGossipsForTransfer(Random var1, int var2) {
      List var3 = this.getGossipEntries().collect(Collectors.toList());
      if (var3.isEmpty()) {
         return Collections.emptyList();
      } else {
         int[] var4 = new int[var3.size()];
         int var5 = 0;

         for (int var6 = 0; var6 < var3.size(); var6++) {
            5Ф var7 = (5Ф)var3.get(var6);
            var5 += Math.abs(var7.weightedValue());
            var4[var6] = var5 - 1;
         }

         Set var10 = Sets.newIdentityHashSet();

         for (int var11 = 0; var11 < var2; var11++) {
            int var8 = var1.nextInt(var5);
            int var9 = Arrays.binarySearch(var4, var8);
            var10.add((5Ф)var3.get(var9 < 0 ? -var9 - 1 : var9));
         }

         return var10;
      }
   }
}
