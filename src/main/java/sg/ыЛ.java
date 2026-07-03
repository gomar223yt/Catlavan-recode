package sg;

public class ыЛ extends зъ implements Ж弟 {
   static 9Ы SHAPES;
   诶ш soundType;

   @Override
   public void onEntityCollision(йщ var1, Вг var2, цМ var3, ЪЮ var4) {
      if (this.isSliding(var3, var4)) {
         this.triggerSlideDownBlock(var4, var3);
         this.setSlideVelocity(var4);
         this.slideEffects(var2, var4);
      }

      super.onEntityCollision(var1, var2, var3, var4);
   }

   private boolean isSliding(цМ var1, ЪЮ var2) {
      if (var2.isOnGround()) {
         return false;
      } else if (var2.getPosY() > (double)var1.getY() + 0.9375 - 1.0E-7) {
         return false;
      } else if (var2.getMotion().y >= -0.08) {
         return false;
      } else {
         double var3 = Math.abs((double)var1.getX() + 0.5 - var2.getPosX());
         double var5 = Math.abs((double)var1.getZ() + 0.5 - var2.getPosZ());
         double var7 = 0.4375 + (double)(var2.getWidth() / 2.0F);
         return var3 + 1.0E-7 > var7 || var5 + 1.0E-7 > var7;
      }
   }

   public static void Рл() {
      SHAPES = Лм.makeCuboidShape(1.0, 0.0, 1.0, 15.0, 15.0, 15.0);
   }

   private void setSlideVelocity(ЪЮ var1) {
      Ды var2 = var1.getMotion();
      if (var2.y < -0.13) {
         double var3 = -0.05 / var2.y;
         var1.setMotion(new Ды(var2.x * var3, -0.05, var2.z * var3));
      } else {
         var1.setMotion(new Ды(var2.x, -0.05, var2.z));
      }

      var1.fallDistance = 0.0F;
   }

   @Override
   public 9Ы getCollisionShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPES;
   }

   public ыЛ(щя$ф var1) {
      super(var1);
   }

   private void triggerSlideDownBlock(ЪЮ var1, цМ var2) {
      if (var1 instanceof ГЕ && var1.world.getGameTime() % 20L == 0L) {
         Сl.SLIDE_DOWN_BLOCK.test((ГЕ)var1, var1.world.getBlockState(var2));
      }
   }

   public static void entitySlideParticles(ЪЮ var0) {
      slideParticles(var0, 5);
   }

   private static void slideParticles(ЪЮ var0, int var1) {
      if (var0.world.isRemote) {
         йщ var2 = Рщ.HONEY_BLOCK.getDefaultState();

         for (int var3 = 0; var3 < var1; var3++) {
            var0.world.addParticle(new ыП(ъН.BLOCK, var2), var0.getPosX(), var0.getPosY(), var0.getPosZ(), 0.0, 0.0, 0.0);
         }
      }
   }

   private void slideEffects(Вг var1, ЪЮ var2) {
      if (hasSlideEffects(var2)) {
         if (var1.rand.nextInt(5) == 0) {
            var2.playSound(фы.BLOCK_HONEY_BLOCK_SLIDE, 1.0F, 1.0F);
         }

         if (!var1.isRemote && var1.rand.nextInt(5) == 0) {
            var1.setEntityState(var2, (byte)53);
         }
      }
   }

   private static boolean hasSlideEffects(ЪЮ var0) {
      return var0 instanceof ск || var0 instanceof Ьй || var0 instanceof рэ || var0 instanceof ьТ;
   }

   @Override
   public void onFallenUpon(Вг var1, цМ var2, ЪЮ var3, float var4) {
      var3.playSound(фы.BLOCK_HONEY_BLOCK_SLIDE, 1.0F, 1.0F);
      if (!var1.isRemote) {
         var1.setEntityState(var3, (byte)54);
      }

      if (var3.onLivingFall(var4, 0.2F)) {
         var3.playSound(this.soundType.getFallSound(), this.soundType.getVolume() * 0.5F, this.soundType.getPitch() * 0.75F);
      }
   }

   public static void livingSlideParticles(ЪЮ var0) {
      slideParticles(var0, 10);
   }
}
