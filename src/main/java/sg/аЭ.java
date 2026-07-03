package sg;

import java.util.function.Supplier;

public class аЭ implements Supplier {
   аЭ$西 factory;
   аЭ GENERIC_9X1;
   аЭ GENERIC_9X2;
   аЭ GENERIC_9X3;
   аЭ GENERIC_9X4;
   аЭ GENERIC_9X5;
   аЭ GENERIC_9X6;
   аЭ GENERIC_3X3;
   аЭ ANVIL;
   аЭ BEACON;
   аЭ BLAST_FURNACE;
   аЭ BREWING_STAND;
   аЭ CRAFTING;
   аЭ ENCHANTMENT;
   аЭ FURNACE;
   аЭ GRINDSTONE;
   аЭ HOPPER;
   аЭ LECTERN;
   аЭ LOOM;
   аЭ MERCHANT;
   аЭ SHULKER_BOX;
   аЭ SMITHING;
   аЭ SMOKER;
   аЭ CARTOGRAPHY_TABLE;
   аЭ STONECUTTER;

   private аЭ(аЭ$西 var1) {
      this.factory = var1;
   }

   private static аЭ register(String var0, аЭ$西 var1) {
      return (аЭ)2У.register(2У.MENU, var0, new аЭ(var1));
   }

   public КУ create(int var1, ЭЯ var2) {
      return this.factory.create(var1, var2);
   }

   public static void цЦ() {
      GENERIC_9X1 = register("generic_9x1", ЦФ::createGeneric9X1);
      GENERIC_9X2 = register("generic_9x2", ЦФ::createGeneric9X2);
      GENERIC_9X3 = register("generic_9x3", ЦФ::createGeneric9X3);
      GENERIC_9X4 = register("generic_9x4", ЦФ::createGeneric9X4);
      GENERIC_9X5 = register("generic_9x5", ЦФ::createGeneric9X5);
      GENERIC_9X6 = register("generic_9x6", ЦФ::createGeneric9X6);
      GENERIC_3X3 = register("generic_3x3", ИС::new);
      ANVIL = register("anvil", ША::new);
      BEACON = register("beacon", У_::new);
      BLAST_FURNACE = register("blast_furnace", ЧЬ::new);
      BREWING_STAND = register("brewing_stand", рж::new);
      CRAFTING = register("crafting", эЩ::new);
      ENCHANTMENT = register("enchantment", зХ::new);
      FURNACE = register("furnace", я0::new);
      GRINDSTONE = register("grindstone", юИ::new);
      HOPPER = register("hopper", Щф::new);
      LECTERN = register("lectern", (var0, var1) -> new Ыш(var0));
      LOOM = register("loom", пР::new);
      MERCHANT = register("merchant", Ич::new);
      SHULKER_BOX = register("shulker_box", Аl::new);
      SMITHING = register("smithing", 3ъ::new);
      SMOKER = register("smoker", Эо::new);
      CARTOGRAPHY_TABLE = register("cartography_table", фо::new);
      STONECUTTER = register("stonecutter", нф::new);
   }
}
