package sg;

import java.util.function.Predicate;

public class цс extends яЮ {
   lЦ dataManager;
   чщ PUFF_STATE;
   Ря goalSelector;
   Predicate ENEMY_MATCHER;
   Вг world;
   int puffTimer;
   int deflateTimer;

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.setPuffState(var1.getInt("PuffState"));
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(PUFF_STATE, 0);
   }

   @Override
   protected void registerGoals() {
      super.registerGoals();
      this.goalSelector.addGoal(1, new Тт(this));
   }

   @Override
   public void notifyDataManagerChange(чщ var1) {
      if (PUFF_STATE.equals(var1)) {
         this.recalculateSize();
      }

      super.notifyDataManagerChange(var1);
   }

   public void setPuffState(int var1) {
      this.dataManager.set(PUFF_STATE, var1);
   }

   public int getPuffState() {
      return (Integer)this.dataManager.get(PUFF_STATE);
   }

   @Override
   protected мЕ getFishBucket() {
      return new мЕ(оТ.PUFFERFISH_BUCKET);
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("PuffState", this.getPuffState());
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_PUFFER_FISH_AMBIENT;
   }

   public static void пЦо() {
      PUFF_STATE = lЦ.createKey(цс.class, КМ.VARINT);
      ENEMY_MATCHER = var0 -> {
         if (var0 == null) {
            return false;
         } else {
            return !(var0 instanceof М3) || !var0.isSpectator() && !((М3)var0).isCreative() ? var0.getCreatureAttribute() != lе.WATER : false;
         }
      };
   }

   @Override
   public void onCollideWithPlayer(М3 var1) {
      int var2 = this.getPuffState();
      if (var1 instanceof ГЕ && var2 > 0 && var1.attackEntityFrom(ЪЭ.causeMobDamage(this), (float)(1 + var2))) {
         if (!this.isSilent()) {
            ((ГЕ)var1).connection.sendPacket(new уБ(уБ.field_241773_j_, 0.0F));
         }

         var1.addPotionEffect(new хЛ(кЕ.POISON, 60 * var2, 0));
      }
   }

   @Override
   protected бВ getFlopSound() {
      return фы.ENTITY_PUFFER_FISH_FLOP;
   }

   @Override
   public void tick() {
      if (!this.world.isRemote && this.isAlive() && this.isServerWorld()) {
         if (this.puffTimer > 0) {
            if (this.getPuffState() == 0) {
               this.playSound(фы.ENTITY_PUFFER_FISH_BLOW_UP, this.getSoundVolume(), this.getSoundPitch());
               this.setPuffState(1);
            } else if (this.puffTimer > 40 && this.getPuffState() == 1) {
               this.playSound(фы.ENTITY_PUFFER_FISH_BLOW_UP, this.getSoundVolume(), this.getSoundPitch());
               this.setPuffState(2);
            }

            this.puffTimer++;
         } else if (this.getPuffState() != 0) {
            if (this.deflateTimer > 60 && this.getPuffState() == 2) {
               this.playSound(фы.ENTITY_PUFFER_FISH_BLOW_OUT, this.getSoundVolume(), this.getSoundPitch());
               this.setPuffState(1);
            } else if (this.deflateTimer > 100 && this.getPuffState() == 1) {
               this.playSound(фы.ENTITY_PUFFER_FISH_BLOW_OUT, this.getSoundVolume(), this.getSoundPitch());
               this.setPuffState(0);
            }

            this.deflateTimer++;
         }
      }

      super.tick();
   }

   private void attack(0Ф var1) {
      int var2 = this.getPuffState();
      if (var1.attackEntityFrom(ЪЭ.causeMobDamage(this), (float)(1 + var2))) {
         var1.addPotionEffect(new хЛ(кЕ.POISON, 60 * var2, 0));
         this.playSound(фы.ENTITY_PUFFER_FISH_STING, 1.0F, 1.0F);
      }
   }

   public цс(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public оР getSize(衣й var1) {
      return super.getSize(var1).scale(getPuffSize(this.getPuffState()));
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_PUFFER_FISH_DEATH;
   }

   private static float getPuffSize(int var0) {
      switch (var0) {
         case 0:
            return 0.5F;
         case 1:
            return 0.7F;
         default:
            return 1.0F;
      }
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_PUFFER_FISH_HURT;
   }

   @Override
   public void livingTick() {
      super.livingTick();
      if (this.isAlive() && this.getPuffState() > 0) {
         for (0Ф var2 : this.world.getEntitiesWithinAABB(0Ф.class, this.getBoundingBox().grow(0.3), ENEMY_MATCHER)) {
            if (var2.isAlive()) {
               this.attack(var2);
            }
         }
      }
   }
}
