package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.function.Supplier;

public class цО$西 implements Supplier {
   Optional surfaceBuilder = Optional.empty();
   Map carvers = Maps.newLinkedHashMap();
   List features = Lists.newArrayList();
   List structures = Lists.newArrayList();

   public цО$西 withSurfaceBuilder(Supplier var1) {
      this.surfaceBuilder = Optional.of(var1);
      return this;
   }

   public цО build() {
      return new цО(
         (Supplier)this.surfaceBuilder.orElseThrow(() -> new IllegalStateException("Missing surface builder")),
         this.carvers.entrySet().stream().collect(ImmutableMap.toImmutableMap(Entry::getKey, var0 -> ImmutableList.copyOf((Collection)var0.getValue()))),
         this.features.stream().map(ImmutableList::copyOf).collect(ImmutableList.toImmutableList()),
         ImmutableList.copyOf(this.structures)
      );
   }

   private void populateStageEntries(int var1) {
      while (this.features.size() <= var1) {
         this.features.add(Lists.newArrayList());
      }
   }

   public цО$西 withFeature(int var1, Supplier var2) {
      this.populateStageEntries(var1);
      ((List)this.features.get(var1)).add(var2);
      return this;
   }

   public цО$西 withStructure(сI var1) {
      this.structures.add(() -> var1);
      return this;
   }

   public цО$西 withSurfaceBuilder(ф5 var1) {
      return this.withSurfaceBuilder(() -> var1);
   }

   public цО$西 withFeature(ДO var1, ьу var2) {
      return this.withFeature(var1.ordinal(), () -> var2);
   }

   public цО$西 withCarver(Ъ5$西 var1, 0Л var2) {
      this.carvers.computeIfAbsent(var1, var0 -> Lists.newArrayList()).add(() -> var2);
      return this;
   }
}
