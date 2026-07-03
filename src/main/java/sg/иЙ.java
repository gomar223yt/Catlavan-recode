package sg;

public interface иЙ extends пЙ {
   @Override
   мЕ getRecipeOutput();

   @Override
   default нп getIngredients() {
      return нп.create();
   }

   @Override
   default нп getRemainingItems(ЬЕ var1) {
      нп var2 = нп.withSize(var1.getSizeInventory(), мЕ.EMPTY);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         ф9 var4 = var1.getStackInSlot(var3).getItem();
         if (var4.hasContainerItem()) {
            var2.set(var3, new мЕ(var4.getContainerItem()));
         }
      }

      return var2;
   }

   @Override
   boolean canFit(int var1, int var2);

   @Override
   default мЕ getIcon() {
      return new мЕ(Рщ.CRAFTING_TABLE);
   }

   @Override
   default boolean isDynamic() {
      return false;
   }

   @Override
   default String getGroup() {
      return "";
   }

   @Override
   мЕ getCraftingResult(ЬЕ var1);

   @Override
   lГ getType();

   @Override
   boolean matches(ЬЕ var1, Вг var2);

   @Override
   ъг getSerializer();

   @Override
   до getId();
}
