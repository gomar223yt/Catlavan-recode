package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.ints.IntList;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

public class ЧЯ implements Function {
   Set craftable = Sets.newHashSet();
   Set canFit = Sets.newHashSet();
   List recipes;
   Set inBook = Sets.newHashSet();
   boolean singleResultItem;

   private static boolean func_243413_a(List var0) {
      int var1 = var0.size();
      мЕ var2 = ((иЙ)var0.get(0)).getRecipeOutput();

      for (int var3 = 1; var3 < var1; var3++) {
         мЕ var4 = ((иЙ)var0.get(var3)).getRecipeOutput();
         if (!мЕ.areItemsEqual(var2, var4) || !мЕ.areItemStackTagsEqual(var2, var4)) {
            return false;
         }
      }

      return true;
   }

   public boolean isCraftable(иЙ var1) {
      return this.craftable.contains(var1);
   }

   public List getRecipes(boolean var1) {
      ArrayList var2 = Lists.newArrayList();
      Set var3 = var1 ? this.craftable : this.canFit;

      for (иЙ var5 : this.recipes) {
         if (var3.contains(var5)) {
            var2.add(var5);
         }
      }

      return var2;
   }

   public boolean containsCraftableRecipes() {
      return !this.craftable.isEmpty();
   }

   public void canCraft(Ж7 var1, int var2, int var3, Их var4) {
      for (иЙ var6 : this.recipes) {
         boolean var7 = var6.canFit(var2, var3) && var4.isUnlocked(var6);
         if (var7) {
            this.canFit.add(var6);
         } else {
            this.canFit.remove(var6);
         }

         if (var7 && var1.canCraft(var6, (IntList)null)) {
            this.craftable.add(var6);
         } else {
            this.craftable.remove(var6);
         }
      }
   }

   public boolean isNotEmpty() {
      return !this.inBook.isEmpty();
   }

   public boolean containsValidRecipes() {
      return !this.canFit.isEmpty();
   }

   public void updateKnownRecipes(Их var1) {
      for (иЙ var3 : this.recipes) {
         if (var1.isUnlocked(var3)) {
            this.inBook.add(var3);
         }
      }
   }

   public List getDisplayRecipes(boolean var1) {
      ArrayList var2 = Lists.newArrayList();

      for (иЙ var4 : this.recipes) {
         if (this.canFit.contains(var4) && this.craftable.contains(var4) == var1) {
            var2.add(var4);
         }
      }

      return var2;
   }

   public List getRecipes() {
      return this.recipes;
   }

   public ЧЯ(List var1) {
      this.recipes = ImmutableList.copyOf(var1);
      if (var1.size() <= 1) {
         this.singleResultItem = true;
      } else {
         this.singleResultItem = func_243413_a(var1);
      }
   }

   public boolean hasSingleResultItem() {
      return this.singleResultItem;
   }
}
