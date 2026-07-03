package sg;

import java.util.Random;
import java.util.function.Predicate;

public class ФИ extends Е_ {
   lЦ dataManager;
   чщ TRAVELLING;
   чщ HOME_POS;
   чщ HAS_EGG;
   чщ IS_DIGGING;
   чщ TRAVEL_POS;
   чщ GOING_HOME;
   Predicate TARGET_DRY_BABY;
   Random rand;
   зЯ moveController;
   float stepHeight;
   int isDigging;
   float distanceWalkedOnStepModified;
   boolean onGround;
   Вг world;
   Ря goalSelector;

   @Override
   public int getTalkInterval() {
      return 200;
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return this.isChild() ? фы.ENTITY_TURTLE_HURT_BABY : фы.ENTITY_TURTLE_HURT;
   }

   @Override
   public void func_241841_a(Oм var1, АР var2) {
      this.attackEntityFrom(ЪЭ.LIGHTNING_BOLT, Float.MAX_VALUE);
   }

   @Override
   public boolean canFallInLove() {
      return super.canFallInLove() && !this.hasEgg();
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("HomePosX", this.getHome().getX());
      var1.putInt("HomePosY", this.getHome().getY());
      var1.putInt("HomePosZ", this.getHome().getZ());
      var1.putBoolean("HasEgg", this.hasEgg());
      var1.putInt("TravelPosX", this.getTravelPos().getX());
      var1.putInt("TravelPosY", this.getTravelPos().getY());
      var1.putInt("TravelPosZ", this.getTravelPos().getZ());
   }

   private boolean isTravelling() {
      return (Boolean)this.dataManager.get(TRAVELLING);
   }

   public static void Ща() {
      HOME_POS = lЦ.createKey(ФИ.class, КМ.BLOCK_POS);
      HAS_EGG = lЦ.createKey(ФИ.class, КМ.BOOLEAN);
      IS_DIGGING = lЦ.createKey(ФИ.class, КМ.BOOLEAN);
      TRAVEL_POS = lЦ.createKey(ФИ.class, КМ.BLOCK_POS);
      GOING_HOME = lЦ.createKey(ФИ.class, КМ.BOOLEAN);
      TRAVELLING = lЦ.createKey(ФИ.class, КМ.BOOLEAN);
      TARGET_DRY_BABY = var0 -> var0.isChild() && !var0.isInWater();
   }

   public void setHome(цМ var1) {
      this.dataManager.set(HOME_POS, var1);
   }

   public ФИ(1Х var1, Вг var2) {
      super(var1, var2);
      this.setPathPriority(lМ.WATER, 0.0F);
      this.moveController = new цБ(this);
      this.stepHeight = 1.0F;
   }

   private цМ getHome() {
      return (цМ)this.dataManager.get(HOME_POS);
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      this.setHome(this.getPosition());
      this.setTravelPos(цМ.ZERO);
      return super.onInitialSpawn(var1, var2, var3, var4, var5);
   }

   public static boolean func_223322_c(1Х var0, 西Б var1, Ар var2, цМ var3, Random var4) {
      return var3.getY() < var1.getSeaLevel() + 4 && В弟.hasProperHabitat(var1, var3) && var1.getLightSubtracted(var3, 0) > 8;
   }

   private цМ getTravelPos() {
      return (цМ)this.dataManager.get(TRAVEL_POS);
   }

   @Override
   protected void playSwimSound(float var1) {
      super.playSwimSound(var1 * 1.5F);
   }

   @Override
   public boolean canBreatheUnderwater() {
      return true;
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(HOME_POS, цМ.ZERO);
      this.dataManager.register(HAS_EGG, false);
      this.dataManager.register(TRAVEL_POS, цМ.ZERO);
      this.dataManager.register(GOING_HOME, false);
      this.dataManager.register(TRAVELLING, false);
      this.dataManager.register(IS_DIGGING, false);
   }

   @Override
   public boolean canBeLeashedTo(М3 var1) {
      return false;
   }

   @Override
   public float getRenderScale() {
      return this.isChild() ? 0.3F : 1.0F;
   }

   @Override
   protected бВ getSwimSound() {
      return фы.ENTITY_TURTLE_SWIM;
   }

   private void setDigging(boolean var1) {
      this.isDigging = var1 ? 1 : 0;
      this.dataManager.set(IS_DIGGING, var1);
   }

   @Override
   protected float determineNextStepDistance() {
      return this.distanceWalkedOnStepModified + 0.15F;
   }

   @Override
   public float getBlockPathWeight(цМ var1, да var2) {
      if (!this.isGoingHome() && var2.getFluidState(var1).isTagged(оI.WATER)) {
         return 10.0F;
      } else {
         return В弟.hasProperHabitat(var2, var1) ? 10.0F : var2.getBrightness(var1) - 0.5F;
      }
   }

   @Override
   protected бВ getDeathSound() {
      return this.isChild() ? фы.ENTITY_TURTLE_DEATH_BABY : фы.ENTITY_TURTLE_DEATH;
   }

   private void setTravelPos(цМ var1) {
      this.dataManager.set(TRAVEL_POS, var1);
   }

   private void setTravelling(boolean var1) {
      this.dataManager.set(TRAVELLING, var1);
   }

   @Override
   protected 诶М createNavigator(Вг var1) {
      return new 弟з(this, var1);
   }

   public boolean isDigging() {
      return (Boolean)this.dataManager.get(IS_DIGGING);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      int var2 = var1.getInt("HomePosX");
      int var3 = var1.getInt("HomePosY");
      int var4 = var1.getInt("HomePosZ");
      this.setHome(new цМ(var2, var3, var4));
      super.readAdditional(var1);
      this.setHasEgg(var1.getBoolean("HasEgg"));
      int var5 = var1.getInt("TravelPosX");
      int var6 = var1.getInt("TravelPosY");
      int var7 = var1.getInt("TravelPosZ");
      this.setTravelPos(new цМ(var5, var6, var7));
   }

   @Override
   public void travel(Ды var1) {
      if (this.isServerWorld() && this.isInWater()) {
         this.moveRelative(0.1F, var1);
         this.move(弟А.SELF, this.getMotion());
         this.setMotion(this.getMotion().scale(0.9));
         if (this.getAttackTarget() == null && (!this.isGoingHome() || !this.getHome().withinDistance(this.getPositionVec(), 20.0))) {
            this.setMotion(this.getMotion().add(0.0, -0.005, 0.0));
         }
      } else {
         super.travel(var1);
      }
   }

   public static 西0$西 func_234228_eK_() {
      return 0Ф.func_233666_p_().createMutableAttribute(Эч.MAX_HEALTH, 30.0).createMutableAttribute(Эч.MOVEMENT_SPEED, 0.25);
   }

   @Override
   public boolean isBreedingItem(мЕ var1) {
      return var1.getItem() == Рщ.SEAGRASS.asItem();
   }

   private boolean isGoingHome() {
      return (Boolean)this.dataManager.get(GOING_HOME);
   }

   @Override
   public void livingTick() {
      super.livingTick();
      if (this.isAlive() && this.isDigging() && this.isDigging >= 1 && this.isDigging % 5 == 0) {
         цМ var1 = this.getPosition();
         if (В弟.hasProperHabitat(this.world, var1)) {
            this.world.playEvent(2001, var1, Лм.getStateId(Рщ.SAND.getDefaultState()));
         }
      }
   }

   @Override
   public boolean isPushedByWater() {
      return false;
   }

   @Override
   public вЮ func_241840_a(Oм var1, вЮ var2) {
      return (вЮ)1Х.TURTLE.create(var1);
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(0, new 0С(this, 1.2));
      this.goalSelector.addGoal(1, new Тл(this, 1.0));
      this.goalSelector.addGoal(1, new УO(this, 1.0));
      this.goalSelector.addGoal(2, new Уф(this, 1.1, Рщ.SEAGRASS.asItem()));
      this.goalSelector.addGoal(3, new Мя(this, 1.0));
      this.goalSelector.addGoal(4, new 8ы(this, 1.0));
      this.goalSelector.addGoal(7, new ИХ(this, 1.0));
      this.goalSelector.addGoal(8, new ЖЛ(this, М3.class, 8.0F));
      this.goalSelector.addGoal(9, new I4(this, 1.0, 100));
   }

   @Override
   protected void onGrowingAdult() {
      super.onGrowingAdult();
      if (!this.isChild() && this.world.getGameRules().getBoolean(вЯ.DO_MOB_LOOT)) {
         this.entityDropItem(оТ.SCUTE, 1);
      }
   }

   @Override
   protected бВ getAmbientSound() {
      return !this.isInWater() && this.onGround && !this.isChild() ? фы.ENTITY_TURTLE_AMBIENT_LAND : super.getAmbientSound();
   }

   private void setGoingHome(boolean var1) {
      this.dataManager.set(GOING_HOME, var1);
   }

   @Override
   protected void playStepSound(цМ var1, йщ var2) {
      бВ var3 = this.isChild() ? фы.ENTITY_TURTLE_SHAMBLE_BABY : фы.ENTITY_TURTLE_SHAMBLE;
      this.playSound(var3, 0.15F, 1.0F);
   }

   private void setHasEgg(boolean var1) {
      this.dataManager.set(HAS_EGG, var1);
   }

   public boolean hasEgg() {
      return (Boolean)this.dataManager.get(HAS_EGG);
   }

   @Override
   public lе getCreatureAttribute() {
      return lе.WATER;
   }
}
