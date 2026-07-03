package sg;

public interface мж extends Ж弟 {
   мж NOOP;

   static void dispenseEntity(ь_ var0, ЪЮ var1, 弟l var2) {
      var1.setPosition(
         var0.getX() + (double)var2.getXOffset() * (0.5000099999997474 - (double)var1.getWidth() / 2.0),
         var0.getY() + (double)var2.getYOffset() * (0.5000099999997474 - (double)var1.getHeight() / 2.0) - (double)var1.getHeight() / 2.0,
         var0.getZ() + (double)var2.getZOffset() * (0.5000099999997474 - (double)var1.getWidth() / 2.0)
      );
   }

   мЕ dispense(ь_ var1, мЕ var2);

   static void яю() {
      NOOP = (var0, var1) -> var1;
   }

   static void init() {
      О.registerDispenseBehavior(оТ.ARROW, new Фу());
      О.registerDispenseBehavior(оТ.TIPPED_ARROW, new пЛ());
      О.registerDispenseBehavior(оТ.SPECTRAL_ARROW, new фЖ());
      О.registerDispenseBehavior(оТ.EGG, new Б诶());
      О.registerDispenseBehavior(оТ.SNOWBALL, new 衣к());
      О.registerDispenseBehavior(оТ.EXPERIENCE_BOTTLE, new 必1());
      О.registerDispenseBehavior(оТ.SPLASH_POTION, new Iш());
      О.registerDispenseBehavior(оТ.LINGERING_POTION, new 弟Л());
      цр var0 = new цр();

      for (6Х var2 : 6Х.getEggs()) {
         О.registerDispenseBehavior(var2, var0);
      }

      О.registerDispenseBehavior(оТ.ARMOR_STAND, new _1());
      О.registerDispenseBehavior(оТ.SADDLE, new Oб());
      ЮЗ var8 = new ЮЗ();
      О.registerDispenseBehavior(оТ.LEATHER_HORSE_ARMOR, var8);
      О.registerDispenseBehavior(оТ.IRON_HORSE_ARMOR, var8);
      О.registerDispenseBehavior(оТ.GOLDEN_HORSE_ARMOR, var8);
      О.registerDispenseBehavior(оТ.DIAMOND_HORSE_ARMOR, var8);
      О.registerDispenseBehavior(оТ.WHITE_CARPET, var8);
      О.registerDispenseBehavior(оТ.ORANGE_CARPET, var8);
      О.registerDispenseBehavior(оТ.CYAN_CARPET, var8);
      О.registerDispenseBehavior(оТ.BLUE_CARPET, var8);
      О.registerDispenseBehavior(оТ.BROWN_CARPET, var8);
      О.registerDispenseBehavior(оТ.BLACK_CARPET, var8);
      О.registerDispenseBehavior(оТ.GRAY_CARPET, var8);
      О.registerDispenseBehavior(оТ.GREEN_CARPET, var8);
      О.registerDispenseBehavior(оТ.LIGHT_BLUE_CARPET, var8);
      О.registerDispenseBehavior(оТ.LIGHT_GRAY_CARPET, var8);
      О.registerDispenseBehavior(оТ.LIME_CARPET, var8);
      О.registerDispenseBehavior(оТ.MAGENTA_CARPET, var8);
      О.registerDispenseBehavior(оТ.PINK_CARPET, var8);
      О.registerDispenseBehavior(оТ.PURPLE_CARPET, var8);
      О.registerDispenseBehavior(оТ.RED_CARPET, var8);
      О.registerDispenseBehavior(оТ.YELLOW_CARPET, var8);
      О.registerDispenseBehavior(оТ.CHEST, new Сш());
      О.registerDispenseBehavior(оТ.FIREWORK_ROCKET, new l0());
      О.registerDispenseBehavior(оТ.FIRE_CHARGE, new яы());
      О.registerDispenseBehavior(оТ.OAK_BOAT, new ос(Ь8.OAK));
      О.registerDispenseBehavior(оТ.SPRUCE_BOAT, new ос(Ь8.SPRUCE));
      О.registerDispenseBehavior(оТ.BIRCH_BOAT, new ос(Ь8.BIRCH));
      О.registerDispenseBehavior(оТ.JUNGLE_BOAT, new ос(Ь8.JUNGLE));
      О.registerDispenseBehavior(оТ.DARK_OAK_BOAT, new ос(Ь8.DARK_OAK));
      О.registerDispenseBehavior(оТ.ACACIA_BOAT, new ос(Ь8.ACACIA));
      ч5 var9 = new ч5();
      О.registerDispenseBehavior(оТ.LAVA_BUCKET, var9);
      О.registerDispenseBehavior(оТ.WATER_BUCKET, var9);
      О.registerDispenseBehavior(оТ.SALMON_BUCKET, var9);
      О.registerDispenseBehavior(оТ.COD_BUCKET, var9);
      О.registerDispenseBehavior(оТ.PUFFERFISH_BUCKET, var9);
      О.registerDispenseBehavior(оТ.TROPICAL_FISH_BUCKET, var9);
      О.registerDispenseBehavior(оТ.BUCKET, new 6Т());
      О.registerDispenseBehavior(оТ.FLINT_AND_STEEL, new нН());
      О.registerDispenseBehavior(оТ.BONE_MEAL, new Хь());
      О.registerDispenseBehavior(Рщ.TNT, new 2Х());
      дЪ var3 = new дЪ();
      О.registerDispenseBehavior(оТ.CREEPER_HEAD, var3);
      О.registerDispenseBehavior(оТ.ZOMBIE_HEAD, var3);
      О.registerDispenseBehavior(оТ.DRAGON_HEAD, var3);
      О.registerDispenseBehavior(оТ.SKELETON_SKULL, var3);
      О.registerDispenseBehavior(оТ.PLAYER_HEAD, var3);
      О.registerDispenseBehavior(оТ.WITHER_SKELETON_SKULL, new Эб());
      О.registerDispenseBehavior(Рщ.CARVED_PUMPKIN, new сы());
      О.registerDispenseBehavior(Рщ.SHULKER_BOX.asItem(), new КВ());

      for (лЗ var7 : лЗ.values()) {
         О.registerDispenseBehavior(о7.getBlockByColor(var7).asItem(), new КВ());
      }

      О.registerDispenseBehavior(оТ.GLASS_BOTTLE.asItem(), new оз());
      О.registerDispenseBehavior(оТ.GLOWSTONE, new жъ());
      О.registerDispenseBehavior(оТ.SHEARS.asItem(), new OШ());
   }
}
