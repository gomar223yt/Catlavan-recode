package sg;

import java.util.Random;

public class АБ extends Ьй implements Ащ, Чй {
   int minecartTNTFuse = -1;
   Вг world;
   Random rand;
   boolean collidedHorizontally;

   public АБ(1Х var1, Вг var2) {
      super(var1, var2);
   }

   public int getFuseTicks() {
      return this.minecartTNTFuse;
   }

   @Override
   public void killMinecart(ЪЭ var1) {
      double var2 = horizontalMag(this.getMotion());
      if (!var1.isFireDamage() && !var1.isExplosion() && !(var2 >= 0.01F)) {
         super.killMinecart(var1);
         if (!var1.isExplosion() && this.world.getGameRules().getBoolean(вЯ.DO_ENTITY_DROPS)) {
            this.entityDropItem(Рщ.TNT);
         }
      } else if (this.minecartTNTFuse < 0) {
         this.ignite();
         this.minecartTNTFuse = this.rand.nextInt(20) + this.rand.nextInt(20);
      }
   }

   public void ignite() {
      this.minecartTNTFuse = 80;
      if (!this.world.isRemote) {
         this.world.setEntityState(this, (byte)10);
         if (!this.isSilent()) {
            this.world.playSound((М3)null, this.getPosX(), this.getPosY(), this.getPosZ(), фы.ENTITY_TNT_PRIMED, А衣.BLOCKS, 1.0F, 1.0F);
         }
      }
   }

   protected void explodeCart(double var1) {
      if (!this.world.isRemote) {
         double var3 = Math.sqrt(var1);
         if (var3 > 5.0) {
            var3 = 5.0;
         }

         this.world.createExplosion(this, this.getPosX(), this.getPosY(), this.getPosZ(), (float)(4.0 + this.rand.nextDouble() * 1.5 * var3), х.BREAK);
         this.remove();
      }
   }

   @Override
   protected void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("TNTFuse", this.minecartTNTFuse);
   }

   @Override
   public boolean canExplosionDestroyBlock(6ю var1, O0 var2, цМ var3, йщ var4, float var5) {
      return this.isIgnited() && (var4.isIn(Еи.RAILS) || var2.getBlockState(var3.up()).isIn(Еи.RAILS))
         ? false
         : super.canExplosionDestroyBlock(var1, var2, var3, var4, var5);
   }

   @Override
   public float getExplosionResistance(6ю var1, O0 var2, цМ var3, йщ var4, Сй var5, float var6) {
      return this.isIgnited() && (var4.isIn(Еи.RAILS) || var2.getBlockState(var3.up()).isIn(Еи.RAILS))
         ? 0.0F
         : super.getExplosionResistance(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void tick() {
      super.tick();
      if (this.minecartTNTFuse > 0) {
         this.minecartTNTFuse--;
         this.world.addParticle(ъН.SMOKE, this.getPosX(), this.getPosY() + 0.5, this.getPosZ(), 0.0, 0.0, 0.0);
      } else if (this.minecartTNTFuse == 0) {
         this.explodeCart(horizontalMag(this.getMotion()));
      }

      if (this.collidedHorizontally) {
         double var1 = horizontalMag(this.getMotion());
         if (var1 >= 0.01F) {
            this.explodeCart(var1);
         }
      }
   }

   @Override
   public void handleStatusUpdate(byte var1) {
      if (var1 == 10) {
         this.ignite();
      } else {
         super.handleStatusUpdate(var1);
      }
   }

   @Override
   public void onActivatorRailPass(int var1, int var2, int var3, boolean var4) {
      if (var4 && this.minecartTNTFuse < 0) {
         this.ignite();
      }
   }

   @Override
   public boolean onLivingFall(float var1, float var2) {
      if (var1 >= 3.0F) {
         float var3 = var1 / 10.0F;
         this.explodeCart((double)(var3 * var3));
      }

      return super.onLivingFall(var1, var2);
   }

   public boolean isIgnited() {
      return this.minecartTNTFuse > -1;
   }

   @Override
   public йщ getDefaultDisplayTile() {
      return Рщ.TNT.getDefaultState();
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      if (var1.contains("TNTFuse", 99)) {
         this.minecartTNTFuse = var1.getInt("TNTFuse");
      }
   }

   @Override
   public Жъ getMinecartType() {
      return Жъ.TNT;
   }

   public АБ(Вг var1, double var2, double var4, double var6) {
      super(1Х.TNT_MINECART, var1, var2, var4, var6);
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      ЪЮ var3 = var1.getImmediateSource();
      if (var3 instanceof жг) {
         жг var4 = (жг)var3;
         if (var4.isBurning()) {
            this.explodeCart(var4.getMotion().lengthSquared());
         }
      }

      return super.attackEntityFrom(var1, var2);
   }
}
