package sg;

import com.google.common.collect.Sets;
import java.lang.constant.Constable;
import java.util.Set;

public class Их implements Constable, Comparable {
   г西 field_242138_c;
   Set recipes = Sets.newHashSet();
   Set newRecipes = Sets.newHashSet();

   public boolean func_242145_b(АЭ var1) {
      return this.field_242138_c.func_242158_b(var1);
   }

   protected void unlock(до var1) {
      this.recipes.add(var1);
   }

   public void copyFrom(Их var1) {
      this.recipes.clear();
      this.newRecipes.clear();
      this.field_242138_c.func_242150_a(var1.field_242138_c);
      this.recipes.addAll(var1.recipes);
      this.newRecipes.addAll(var1.newRecipes);
   }

   public void func_242146_b(АЭ var1, boolean var2) {
      this.field_242138_c.func_242159_b(var1, var2);
   }

   public boolean func_242141_a(О4 var1) {
      return this.func_242145_b(var1.func_241850_m());
   }

   protected void lock(до var1) {
      this.recipes.remove(var1);
      this.newRecipes.remove(var1);
   }

   public void markNew(иЙ var1) {
      this.markNew(var1.getId());
   }

   public boolean isUnlocked(до var1) {
      return this.recipes.contains(var1);
   }

   public Их() {
      this.field_242138_c = new г西();
   }

   public void lock(иЙ var1) {
      this.lock(var1.getId());
   }

   public void func_242140_a(г西 var1) {
      this.field_242138_c.func_242150_a(var1);
   }

   public boolean isUnlocked(иЙ var1) {
      return var1 == null ? false : this.recipes.contains(var1.getId());
   }

   public void markSeen(иЙ var1) {
      this.newRecipes.remove(var1.getId());
   }

   public boolean isNew(иЙ var1) {
      return this.newRecipes.contains(var1.getId());
   }

   public void func_242144_a(АЭ var1, boolean var2, boolean var3) {
      this.field_242138_c.func_242152_a(var1, var2);
      this.field_242138_c.func_242159_b(var1, var3);
   }

   public г西 func_242139_a() {
      return this.field_242138_c.func_242149_a();
   }

   protected void markNew(до var1) {
      this.newRecipes.add(var1);
   }

   public void func_242143_a(АЭ var1, boolean var2) {
      this.field_242138_c.func_242152_a(var1, var2);
   }

   public void unlock(иЙ var1) {
      if (!var1.isDynamic()) {
         this.unlock(var1.getId());
      }
   }

   public boolean func_242142_a(АЭ var1) {
      return this.field_242138_c.func_242151_a(var1);
   }
}
