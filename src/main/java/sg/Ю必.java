package sg;

class Ю必 extends ьы implements КЩ {
   @Override
   protected Га func_241869_a(2У var1, 2У var2, long var3) {
      return new Оя(new оЗ((1У)var1.getOrThrow(Бк.PLAINS)), var3, () -> (л4)var2.getOrThrow(л4.field_242738_g));
   }

   Ю必(String var1) {
      super(var1);
   }

   @Override
   public И2 func_241220_a_(п1$ф var1, long var2, boolean var4, boolean var5) {
      ДХ var6 = var1.getRegistry(2У.BIOME_KEY);
      ДХ var7 = var1.getRegistry(2У.DIMENSION_TYPE_KEY);
      ДХ var8 = var1.getRegistry(2У.NOISE_SETTINGS_KEY);
      return new И2(
         var2,
         var4,
         var5,
         И2.func_241520_a_(
            ИУ.getDefaultSimpleRegistry(var7, var6, var8, var2), () -> (ИУ)var7.getOrThrow(ИУ.OVERWORLD_CAVES), this.func_241869_a(var6, var8, var2)
         )
      );
   }
}
