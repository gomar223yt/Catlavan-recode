package sg;

import java.util.Random;

public class ВЙ extends 1у {
   Random rand;
   цМ orbitPosition;
   Ря goalSelector;
   Ря targetSelector;
   lЦ dataManager;
   чщ SIZE;
   Ды orbitOffset = Ды.ZERO;
   жи attackPhase;
   int experienceValue;
   зЯ moveController;
   Лъ lookController;
   Вг world;
   int ticksExisted;
   float rotationYaw;

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("AX", this.orbitPosition.getX());
      var1.putInt("AY", this.orbitPosition.getY());
      var1.putInt("AZ", this.orbitPosition.getZ());
      var1.putInt("Size", this.getPhantomSize());
   }

   @Override
   public А衣 getSoundCategory() {
      return А衣.HOSTILE;
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      this.orbitPosition = this.getPosition().up(5);
      this.setPhantomSize(0);
      return super.onInitialSpawn(var1, var2, var3, var4, var5);
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(1, new кХ(this));
      this.goalSelector.addGoal(2, new ЯЖ(this));
      this.goalSelector.addGoal(3, new 5ф(this));
      this.targetSelector.addGoal(1, new ХЭ(this));
   }

   @Override
   protected boolean isDespawnPeaceful() {
      return true;
   }

   @Override
   protected float getSoundVolume() {
      return 1.0F;
   }

   @Override
   protected ъя createBodyController() {
      return new Мх(this, this);
   }

   @Override
   public boolean canAttack(1Х var1) {
      return true;
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(SIZE, 0);
   }

   @Override
   public void livingTick() {
      if (this.isAlive() && this.isInDaylight()) {
         this.setFire(8);
      }

      super.livingTick();
   }

   public int getPhantomSize() {
      return (Integer)this.dataManager.get(SIZE);
   }

   public static void АO() {
      SIZE = lЦ.createKey(ВЙ.class, КМ.VARINT);
   }

   public ВЙ(1Х var1, Вг var2) {
      super(var1, var2);
      this.orbitPosition = цМ.ZERO;
      this.attackPhase = жи.CIRCLE;
      this.experienceValue = 5;
      this.moveController = new _н(this, this);
      this.lookController = new Д7(this, this);
   }

   @Override
   public оР getSize(衣й var1) {
      int var2 = this.getPhantomSize();
      оР var3 = super.getSize(var1);
      float var4 = (var3.width + 0.2F * (float)var2) / var3.width;
      return var3.scale(var4);
   }

   private void updatePhantomSize() {
      this.recalculateSize();
      this.getAttribute(Эч.ATTACK_DAMAGE).setBaseValue((double)(6 + this.getPhantomSize()));
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_PHANTOM_DEATH;
   }

   @Override
   public void notifyDataManagerChange(чщ var1) {
      if (SIZE.equals(var1)) {
         this.updatePhantomSize();
      }

      super.notifyDataManagerChange(var1);
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return var2.height * 0.35F;
   }

   @Override
   public boolean isInRangeToRenderDist(double var1) {
      return true;
   }

   public void setPhantomSize(int var1) {
      this.dataManager.set(SIZE, УХ.clamp(var1, 0, 64));
   }

   @Override
   public void tick() {
      super.tick();
      if (this.world.isRemote) {
         float var1 = УХ.cos((float)(this.getEntityId() * 3 + this.ticksExisted) * 0.13F + (float) Math.PI);
         float var2 = УХ.cos((float)(this.getEntityId() * 3 + this.ticksExisted + 1) * 0.13F + (float) Math.PI);
         if (var1 > 0.0F && var2 <= 0.0F) {
            this.world
               .playSound(
                  this.getPosX(),
                  this.getPosY(),
                  this.getPosZ(),
                  фы.ENTITY_PHANTOM_FLAP,
                  this.getSoundCategory(),
                  0.95F + this.rand.nextFloat() * 0.05F,
                  0.95F + this.rand.nextFloat() * 0.05F,
                  false
               );
         }

         int var3 = this.getPhantomSize();
         float var4 = УХ.cos(this.rotationYaw * (float) (Math.PI / 180.0)) * (1.3F + 0.21F * (float)var3);
         float var5 = УХ.sin(this.rotationYaw * (float) (Math.PI / 180.0)) * (1.3F + 0.21F * (float)var3);
         float var6 = (0.3F + var1 * 0.45F) * ((float)var3 * 0.2F + 1.0F);
         this.world.addParticle(ъН.MYCELIUM, this.getPosX() + (double)var4, this.getPosY() + (double)var6, this.getPosZ() + (double)var5, 0.0, 0.0, 0.0);
         this.world.addParticle(ъН.MYCELIUM, this.getPosX() - (double)var4, this.getPosY() + (double)var6, this.getPosZ() - (double)var5, 0.0, 0.0, 0.0);
      }
   }

   @Override
   protected void updateAITasks() {
      super.updateAITasks();
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_PHANTOM_HURT;
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      if (var1.contains("AX")) {
         this.orbitPosition = new цМ(var1.getInt("AX"), var1.getInt("AY"), var1.getInt("AZ"));
      }

      this.setPhantomSize(var1.getInt("Size"));
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_PHANTOM_AMBIENT;
   }

   @Override
   public lе getCreatureAttribute() {
      return lе.UNDEAD;
   }
}
