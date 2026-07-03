package sg;

import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.List;

public class Уч implements Вя {
   List recipes;

   @Override
   public void readPacketData(6д var1) {
      this.recipes = Lists.newArrayList();
      int var2 = var1.readVarInt();

      for (int var3 = 0; var3 < var2; var3++) {
         this.recipes.add(func_218772_c(var1));
      }
   }

   public static иЙ func_218772_c(6д var0) {
      до var1 = var0.readResourceLocation();
      до var2 = var0.readResourceLocation();
      return ((ъг)2У.RECIPE_SERIALIZER.getOptional(var1).orElseThrow(() -> new IllegalArgumentException("Unknown recipe serializer " + var1))).read(var2, var0);
   }

   public Уч() {
   }

   public void processPacket(8_ var1) {
      var1.handleUpdateRecipes(this);
   }

   public List getRecipes() {
      return this.recipes;
   }

   public static void func_218771_a(иЙ var0, 6д var1) {
      var1.writeResourceLocation(2У.RECIPE_SERIALIZER.getKey(var0.getSerializer()));
      var1.writeResourceLocation(var0.getId());
      var0.getSerializer().write(var1, var0);
   }

   public Уч(Collection var1) {
      this.recipes = Lists.newArrayList(var1);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.recipes.size());

      for (иЙ var3 : this.recipes) {
         func_218771_a(var3, var1);
      }
   }
}
