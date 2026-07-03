package sg;

import java.util.Random;

public class ЩO extends ГЫ {
   lЦ dataManager;
   чщ VARIANT;
   до[] BODY_TEXTURES;
   boolean field_204228_bA = true;
   до[] PATTERN_TEXTURES_A;
   до[] PATTERN_TEXTURES_B;
   int[] SPECIAL_VARIANTS;
   Random rand;

   public static String func_212324_b(int var0) {
      return "entity.minecraft.tropical_fish.predefined." + var0;
   }

   private static int getBodyColor(int var0) {
      return (var0 & 0xFF0000) >> 16;
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_TROPICAL_FISH_DEATH;
   }

   private static int pack(衣l var0, лЗ var1, лЗ var2) {
      return var0.func_212550_a() & 0xFF | (var0.func_212551_b() & 0xFF) << 8 | (var1.getId() & 0xFF) << 16 | (var2.getId() & 0xFF) << 24;
   }

   public float[] func_204219_dC() {
      return лЗ.byId(getBodyColor(this.getVariant())).getColorComponentValues();
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.setVariant(var1.getInt("Variant"));
   }

   private static int getPatternColor(int var0) {
      return (var0 & 0xFF000000) >> 24;
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_TROPICAL_FISH_HURT;
   }

   public static int func_212325_s(int var0) {
      return Math.min(var0 & 0xFF, 1);
   }

   public void setVariant(int var1) {
      this.dataManager.set(VARIANT, var1);
   }

   @Override
   protected мЕ getFishBucket() {
      return new мЕ(оТ.TROPICAL_FISH_BUCKET);
   }

   public до getBodyTexture() {
      return BODY_TEXTURES[func_212325_s(this.getVariant())];
   }

   public ЩO(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_TROPICAL_FISH_AMBIENT;
   }

   public static String func_212327_q(int var0) {
      int var1 = func_212325_s(var0);
      int var2 = getPattern(var0);
      return "entity.minecraft.tropical_fish.type." + 衣l.func_212548_a(var1, var2);
   }

   public int getSize() {
      return func_212325_s(this.getVariant());
   }

   @Override
   protected void setBucketData(мЕ var1) {
      super.setBucketData(var1);
      ЛЛ var2 = var1.getOrCreateTag();
      var2.putInt("BucketVariantTag", this.getVariant());
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(VARIANT, 0);
   }

   public float[] func_204222_dD() {
      return лЗ.byId(getPatternColor(this.getVariant())).getColorComponentValues();
   }

   public static void _у/* $VF was: 8у*/() {
      VARIANT = lЦ.createKey(ЩO.class, КМ.VARINT);
      BODY_TEXTURES = new до[]{new до("textures/entity/fish/tropical_a.png"), new до("textures/entity/fish/tropical_b.png")};
      PATTERN_TEXTURES_A = new до[]{
         new до("textures/entity/fish/tropical_a_pattern_1.png"),
         new до("textures/entity/fish/tropical_a_pattern_2.png"),
         new до("textures/entity/fish/tropical_a_pattern_3.png"),
         new до("textures/entity/fish/tropical_a_pattern_4.png"),
         new до("textures/entity/fish/tropical_a_pattern_5.png"),
         new до("textures/entity/fish/tropical_a_pattern_6.png")
      };
      PATTERN_TEXTURES_B = new до[]{
         new до("textures/entity/fish/tropical_b_pattern_1.png"),
         new до("textures/entity/fish/tropical_b_pattern_2.png"),
         new до("textures/entity/fish/tropical_b_pattern_3.png"),
         new до("textures/entity/fish/tropical_b_pattern_4.png"),
         new до("textures/entity/fish/tropical_b_pattern_5.png"),
         new до("textures/entity/fish/tropical_b_pattern_6.png")
      };
      SPECIAL_VARIANTS = new int[]{
         pack(衣l.STRIPEY, лЗ.ORANGE, лЗ.GRAY),
         pack(衣l.FLOPPER, лЗ.GRAY, лЗ.GRAY),
         pack(衣l.FLOPPER, лЗ.GRAY, лЗ.BLUE),
         pack(衣l.CLAYFISH, лЗ.WHITE, лЗ.GRAY),
         pack(衣l.SUNSTREAK, лЗ.BLUE, лЗ.GRAY),
         pack(衣l.KOB, лЗ.ORANGE, лЗ.WHITE),
         pack(衣l.SPOTTY, лЗ.PINK, лЗ.LIGHT_BLUE),
         pack(衣l.BLOCKFISH, лЗ.PURPLE, лЗ.YELLOW),
         pack(衣l.CLAYFISH, лЗ.WHITE, лЗ.RED),
         pack(衣l.SPOTTY, лЗ.WHITE, лЗ.YELLOW),
         pack(衣l.GLITTER, лЗ.WHITE, лЗ.GRAY),
         pack(衣l.CLAYFISH, лЗ.WHITE, лЗ.ORANGE),
         pack(衣l.DASHER, лЗ.CYAN, лЗ.PINK),
         pack(衣l.BRINELY, лЗ.LIME, лЗ.LIGHT_BLUE),
         pack(衣l.BETTY, лЗ.RED, лЗ.WHITE),
         pack(衣l.SNOOPER, лЗ.GRAY, лЗ.RED),
         pack(衣l.BLOCKFISH, лЗ.RED, лЗ.WHITE),
         pack(衣l.FLOPPER, лЗ.WHITE, лЗ.YELLOW),
         pack(衣l.KOB, лЗ.RED, лЗ.WHITE),
         pack(衣l.SUNSTREAK, лЗ.GRAY, лЗ.WHITE),
         pack(衣l.DASHER, лЗ.CYAN, лЗ.YELLOW),
         pack(衣l.FLOPPER, лЗ.YELLOW, лЗ.YELLOW)
      };
   }

   public static лЗ func_212323_p(int var0) {
      return лЗ.byId(getPatternColor(var0));
   }

   @Override
   public boolean isMaxGroupSize(int var1) {
      return !this.field_204228_bA;
   }

   private static int getPattern(int var0) {
      return Math.min((var0 & 0xFF00) >> 8, 5);
   }

   @Override
   protected бВ getFlopSound() {
      return фы.ENTITY_TROPICAL_FISH_FLOP;
   }

   public int getVariant() {
      return (Integer)this.dataManager.get(VARIANT);
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("Variant", this.getVariant());
   }

   public до getPatternTexture() {
      return func_212325_s(this.getVariant()) == 0 ? PATTERN_TEXTURES_A[getPattern(this.getVariant())] : PATTERN_TEXTURES_B[getPattern(this.getVariant())];
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      var4 = super.onInitialSpawn(var1, var2, var3, var4, var5);
      if (var5 != null && var5.contains("BucketVariantTag", 3)) {
         this.setVariant(var5.getInt("BucketVariantTag"));
         return var4;
      } else {
         int var6;
         int var7;
         int var8;
         int var9;
         if (var4 instanceof 9西) {
            9西 var10 = (9西)var4;
            var6 = var10.size;
            var7 = var10.pattern;
            var8 = var10.bodyColor;
            var9 = var10.patternColor;
         } else if ((double)this.rand.nextFloat() < 0.9) {
            int var12 = 诶У.getRandomInt(SPECIAL_VARIANTS, this.rand);
            var6 = var12 & 0xFF;
            var7 = (var12 & 0xFF00) >> 8;
            var8 = (var12 & 0xFF0000) >> 16;
            var9 = (var12 & 0xFF000000) >> 24;
            var4 = new 9西(this, var6, var7, var8, var9);
         } else {
            this.field_204228_bA = false;
            var6 = this.rand.nextInt(2);
            var7 = this.rand.nextInt(6);
            var8 = this.rand.nextInt(15);
            var9 = this.rand.nextInt(15);
         }

         this.setVariant(var6 | var7 << 8 | var8 << 16 | var9 << 24);
         return var4;
      }
   }

   public static лЗ func_212326_d(int var0) {
      return лЗ.byId(getBodyColor(var0));
   }
}
