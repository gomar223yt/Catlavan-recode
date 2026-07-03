package sg;

public class йы implements 弟5 {
   Ия EMPTY;
   Ия ITEM;
   Ия LOOT_TABLE;
   Ия DYNAMIC;
   Ия TAG;
   Ия ALTERNATIVE;
   Ия SEQUENCE;
   Ия GROUP;

   public static Object func_237418_a_() {
      return юН.getLootTypeRegistryWrapper(2У.LOOT_POOL_ENTRY_TYPE, "entry", "type", пЯ::func_230420_a_).getSerializer();
   }

   private static Ия register(String var0, 弟5 var1) {
      return (Ия)2У.register(2У.LOOT_POOL_ENTRY_TYPE, new до(var0), new Ия(var1));
   }

   public static void 衣Н() {
      EMPTY = register("empty", new ю9());
      ITEM = register("item", new ъч());
      LOOT_TABLE = register("loot_table", new Лl());
      DYNAMIC = register("dynamic", new УВ());
      TAG = register("tag", new И1());
      ALTERNATIVE = register("alternatives", Пр.getSerializer(Му::new));
      SEQUENCE = register("sequence", Пр.getSerializer(ьт::new));
      GROUP = register("group", Пр.getSerializer(юЮ::new));
   }
}
