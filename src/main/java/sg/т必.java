package sg;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class т必 implements иЦ {
   List variantList;

   @Override
   public int hashCode() {
      return this.variantList.hashCode();
   }

   @Override
   public Collection getDependencies() {
      return this.getVariantList().stream().map(УИ::getModelLocation).collect(Collectors.toSet());
   }

   @Override
   public Collection getTextures(Function var1, Set var2) {
      return this.getVariantList()
         .stream()
         .map(УИ::getModelLocation)
         .distinct()
         .flatMap(var2x -> ((иЦ)var1.apply(var2x)).getTextures(var1, var2).stream())
         .collect(Collectors.toSet());
   }

   public т必(List var1) {
      this.variantList = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 instanceof т必) {
         т必 var2 = (т必)var1;
         return this.variantList.equals(var2.variantList);
      } else {
         return false;
      }
   }

   public List getVariantList() {
      return this.variantList;
   }

   @Override
   public УI bakeModel(必Т var1, Function var2, мМ var3, до var4) {
      if (this.getVariantList().isEmpty()) {
         return null;
      } else {
         еж var5 = new еж();

         for (УИ var7 : this.getVariantList()) {
            УI var8 = var1.bake(var7.getModelLocation(), var7);
            var5.add(var8, var7.getWeight());
         }

         return var5.build();
      }
   }
}
