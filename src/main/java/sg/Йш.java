package sg;

import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Йш implements иЦ {
   4ч stateContainer;
   List selectors;

   @Override
   public УI bakeModel(必Т var1, Function var2, мМ var3, до var4) {
      西з var5 = new 西з();

      for (IЬ var7 : this.getSelectors()) {
         УI var8 = var7.getVariantList().bakeModel(var1, var2, var3, var4);
         if (var8 != null) {
            var5.putModel(var7.getPredicate(this.stateContainer), var8);
         }
      }

      return var5.build();
   }

   @Override
   public Collection getTextures(Function var1, Set var2) {
      return this.getSelectors().stream().flatMap(var2x -> var2x.getVariantList().getTextures(var1, var2).stream()).collect(Collectors.toSet());
   }

   public Set getVariants() {
      HashSet var1 = Sets.newHashSet();

      for (IЬ var3 : this.selectors) {
         var1.add(var3.getVariantList());
      }

      return var1;
   }

   public Йш(4ч var1, List var2) {
      this.stateContainer = var1;
      this.selectors = var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Йш)) {
         return false;
      } else {
         Йш var2 = (Йш)var1;
         return Objects.equals(this.stateContainer, var2.stateContainer) && Objects.equals(this.selectors, var2.selectors);
      }
   }

   @Override
   public Collection getDependencies() {
      return this.getSelectors().stream().flatMap(var0 -> var0.getVariantList().getDependencies().stream()).collect(Collectors.toSet());
   }

   public List getSelectors() {
      return this.selectors;
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.stateContainer, this.selectors);
   }
}
