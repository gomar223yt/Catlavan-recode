package sg;

import com.google.common.collect.Lists;
import java.lang.constant.Constable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class зы extends Их implements Constable, Comparable {
   Set recipes;
   Logger LOGGER;
   Set newRecipes;

   private void sendPacket(ке var1, ГЕ var2, List var3) {
      var2.connection.sendPacket(new ДЕ(var1, var3, Collections.emptyList(), this.func_242139_a()));
   }

   public int remove(Collection var1, ГЕ var2) {
      ArrayList var3 = Lists.newArrayList();
      int var4 = 0;

      for (иЙ var6 : var1) {
         до var7 = var6.getId();
         if (this.recipes.contains(var7)) {
            this.lock(var7);
            var3.add(var7);
            var4++;
         }
      }

      this.sendPacket(ке.REMOVE, var2, var3);
      return var4;
   }

   private void deserializeRecipes(Мк var1, Consumer var2, фП var3) {
      for (int var4 = 0; var4 < var1.size(); var4++) {
         String var5 = var1.getString(var4);
         до var6 = new до(var5);
         Optional var7 = var3.getRecipe(var6);
         if (!var7.isPresent()) {
            LOGGER.error("Tried to load unrecognized recipe: {} removed now.", var6);
         } else {
            var2.accept((иЙ)var7.get());
         }
      }
   }

   public void read(ЛЛ var1, фП var2) {
      this.func_242140_a(г西.func_242154_a(var1));
      Мк var3 = var1.getList("recipes", 8);
      this.deserializeRecipes(var3, this::unlock, var2);
      Мк var4 = var1.getList("toBeDisplayed", 8);
      this.deserializeRecipes(var4, this::markNew, var2);
   }

   public void init(ГЕ var1) {
      var1.connection.sendPacket(new ДЕ(ке.INIT, this.recipes, this.newRecipes, this.func_242139_a()));
   }

   public int add(Collection var1, ГЕ var2) {
      ArrayList var3 = Lists.newArrayList();
      int var4 = 0;

      for (иЙ var6 : var1) {
         до var7 = var6.getId();
         if (!this.recipes.contains(var7) && !var6.isDynamic()) {
            this.unlock(var7);
            this.markNew(var7);
            var3.add(var7);
            Сl.RECIPE_UNLOCKED.trigger(var2, var6);
            var4++;
         }
      }

      this.sendPacket(ке.ADD, var2, var3);
      return var4;
   }

   public static void АЯ() {
      LOGGER = LogManager.getLogger();
   }

   public ЛЛ write() {
      ЛЛ var1 = new ЛЛ();
      this.func_242139_a().func_242160_b(var1);
      Мк var2 = new Мк();

      for (до var4 : this.recipes) {
         var2.add(яф.valueOf(var4.toString()));
      }

      var1.put("recipes", var2);
      Мк var6 = new Мк();

      for (до var5 : this.newRecipes) {
         var6.add(яф.valueOf(var5.toString()));
      }

      var1.put("toBeDisplayed", var6);
      return var1;
   }
}
