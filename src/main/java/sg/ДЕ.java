package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.List;

public class ДЕ implements Вя {
   г西 field_244301_d;
   ке state;
   List recipes;
   List displayedRecipes;

   public г西 func_244302_d() {
      return this.field_244301_d;
   }

   @Override
   public void readPacketData(6д var1) {
      this.state = (ке)var1.readEnumValue(ке.class);
      this.field_244301_d = г西.func_242157_a(var1);
      int var2 = var1.readVarInt();
      this.recipes = Lists.newArrayList();

      for (int var3 = 0; var3 < var2; var3++) {
         this.recipes.add(var1.readResourceLocation());
      }

      if (this.state == ке.INIT) {
         var2 = var1.readVarInt();
         this.displayedRecipes = Lists.newArrayList();

         for (int var5 = 0; var5 < var2; var5++) {
            this.displayedRecipes.add(var1.readResourceLocation());
         }
      }
   }

   public List getRecipes() {
      return this.recipes;
   }

   public ке getState() {
      return this.state;
   }

   public ДЕ(ке var1, Collection var2, Collection var3, г西 var4) {
      this.state = var1;
      this.recipes = ImmutableList.copyOf(var2);
      this.displayedRecipes = ImmutableList.copyOf(var3);
      this.field_244301_d = var4;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeEnumValue(this.state);
      this.field_244301_d.func_242161_b(var1);
      var1.writeVarInt(this.recipes.size());

      for (до var3 : this.recipes) {
         var1.writeResourceLocation(var3);
      }

      if (this.state == ке.INIT) {
         var1.writeVarInt(this.displayedRecipes.size());

         for (до var5 : this.displayedRecipes) {
            var1.writeResourceLocation(var5);
         }
      }
   }

   public List getDisplayedRecipes() {
      return this.displayedRecipes;
   }

   public ДЕ() {
   }

   public void processPacket(8_ var1) {
      var1.handleRecipeBook(this);
   }
}
