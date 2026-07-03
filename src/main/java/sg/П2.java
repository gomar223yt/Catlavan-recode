package sg;

public class П2 extends Щ7 implements Ащ, Чй {
   Вг world;

   @Override
   protected void func_230299_a_(8衣 var1) {
      super.func_230299_a_(var1);
      if (!this.world.isRemote) {
         this.remove();
      }
   }

   public П2(Вг var1, Щг var2) {
      this(1Х.LLAMA_SPIT, var1);
      super.setShooter(var2);
      this.setPosition(
         var2.getPosX() - (double)(var2.getWidth() + 1.0F) * 0.5 * (double)УХ.sin(var2.renderYawOffset * (float) (Math.PI / 180.0)),
         var2.getPosYEye() - 0.1F,
         var2.getPosZ() + (double)(var2.getWidth() + 1.0F) * 0.5 * (double)УХ.cos(var2.renderYawOffset * (float) (Math.PI / 180.0))
      );
   }

   @Override
   public void tick() {
      super.tick();
      Ды var1 = this.getMotion();
      фУ var2 = Хя.func_234618_a_(this, this::func_230298_a_);
      if (var2 != null) {
         this.onImpact(var2);
      }

      double var3 = this.getPosX() + var1.x;
      double var5 = this.getPosY() + var1.y;
      double var7 = this.getPosZ() + var1.z;
      this.func_234617_x_();
      float var9 = 0.99F;
      float var10 = 0.06F;
      if (this.world.func_234853_a_(this.getBoundingBox()).noneMatch(щя$И::isAir)) {
         this.remove();
      } else if (this.isInWaterOrBubbleColumn()) {
         this.remove();
      } else {
         this.setMotion(var1.scale(0.99F));
         if (!this.hasNoGravity()) {
            this.setMotion(this.getMotion().add(0.0, -0.06F, 0.0));
         }

         this.setPosition(var3, var5, var7);
      }
   }

   @Override
   protected void registerData() {
   }

   @Override
   public Вя createSpawnPacket() {
      return new хЩ(this);
   }

   @Override
   protected void onEntityHit(пк var1) {
      super.onEntityHit(var1);
      ЪЮ var2 = this.func_234616_v_();
      if (var2 instanceof ск) {
         var1.getEntity().attackEntityFrom(ЪЭ.causeIndirectDamage(this, (ск)var2).setProjectile(), 1.0F);
      }
   }

   public П2(1Х var1, Вг var2) {
      super(var1, var2);
   }

   public П2(Вг var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      this(1Х.LLAMA_SPIT, var1);
      this.setPosition(var2, var4, var6);

      for (int var14 = 0; var14 < 7; var14++) {
         double var15 = 0.4 + 0.1 * (double)var14;
         var1.addParticle(ъН.SPIT, var2, var4, var6, var8 * var15, var10, var12 * var15);
      }

      this.setMotion(var8, var10, var12);
   }
}
