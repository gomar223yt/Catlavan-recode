package sg;

import java.util.Random;
import java.util.function.Predicate;
import sg.ьЧ.ж;
import sg.ьЧ.西;

public abstract class ьЧ extends ЮИ {
   Вг world;
   int joinDelay;
   lЦ dataManager;
   чщ CELEBRATING;
   int idleTime;
   2Е raid;
   int wave;
   Random rand;
   Ря goalSelector;
   Predicate bannerPredicate;
   boolean canJoinRaid;

   @Override
   public void onDeath(ЪЭ var1) {
      if (this.world instanceof Oм) {
         ЪЮ var2 = var1.getTrueSource();
         2Е var3 = this.getRaid();
         if (var3 != null) {
            if (this.isLeader()) {
               var3.removeLeader(this.getWave());
            }

            if (var2 != null && var2.getType() == 1Х.PLAYER) {
               var3.addHero(var2);
            }

            var3.leaveRaid(this, false);
         }

         if (this.isLeader() && var3 == null && ((Oм)this.world).findRaid(this.getPosition()) == null) {
            мЕ var4 = this.getItemStackFromSlot(м2.HEAD);
            М3 var5 = null;
            if (var2 instanceof М3) {
               var5 = (М3)var2;
            } else if (var2 instanceof Уж) {
               Уж var6 = (Уж)var2;
               ск var7 = var6.getOwner();
               if (var6.isTamed() && var7 instanceof М3) {
                  var5 = (М3)var7;
               }
            }

            if (!var4.isEmpty() && мЕ.areItemStacksEqual(var4, 2Е.createIllagerBanner()) && var5 != null) {
               хЛ var9 = var5.getActivePotionEffect(кЕ.BAD_OMEN);
               int var10 = 1;
               if (var9 != null) {
                  var10 += var9.getAmplifier();
                  var5.removeActivePotionEffect(кЕ.BAD_OMEN);
               } else {
                  var10--;
               }

               var10 = УХ.clamp(var10, 0, 4);
               хЛ var8 = new хЛ(кЕ.BAD_OMEN, 120000, var10, false, false, true);
               if (!this.world.getGameRules().getBoolean(вЯ.DISABLE_RAIDS)) {
                  var5.addPotionEffect(var8);
               }
            }
         }
      }

      super.onDeath(var1);
   }

   public int getJoinDelay() {
      return this.joinDelay;
   }

   public abstract void applyWaveBonus(int var1, boolean var2);

   public void setCelebrating(boolean var1) {
      this.dataManager.set(CELEBRATING, var1);
   }

   @Override
   public void livingTick() {
      if (this.world instanceof Oм && this.isAlive()) {
         2Е var1 = this.getRaid();
         if (this.canJoinRaid()) {
            if (var1 == null) {
               if (this.world.getGameTime() % 20L == 0L) {
                  2Е var2 = ((Oм)this.world).findRaid(this.getPosition());
                  if (var2 != null && Мр.canJoinRaid(this, var2)) {
                     var2.joinRaid(var2.getGroupsSpawned(), this, (цМ)null, true);
                  }
               }
            } else {
               ск var3 = this.getAttackTarget();
               if (var3 != null && (var3.getType() == 1Х.PLAYER || var3.getType() == 1Х.IRON_GOLEM)) {
                  this.idleTime = 0;
               }
            }
         }
      }

      super.livingTick();
   }

   @Override
   public boolean preventDespawn() {
      return super.preventDespawn() || this.getRaid() != null;
   }

   public 2Е getRaid() {
      return this.raid;
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(CELEBRATING, false);
   }

   protected ьЧ(1Х var1, Вг var2) {
      super(var1, var2);
   }

   public boolean isRaidActive() {
      return this.getRaid() != null && this.getRaid().isActive();
   }

   public void setRaid(2Е var1) {
      this.raid = var1;
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      if (this.isRaidActive()) {
         this.getRaid().updateBarPercentage();
      }

      return super.attackEntityFrom(var1, var2);
   }

   @Override
   public boolean canDespawn(double var1) {
      return this.getRaid() == null ? super.canDespawn(var1) : false;
   }

   public int getWave() {
      return this.wave;
   }

   public void setWave(int var1) {
      this.wave = var1;
   }

   public abstract бВ getRaidLossSound();

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      this.setCanJoinRaid(this.getType() != 1Х.WITCH || var3 != Ар.NATURAL);
      return super.onInitialSpawn(var1, var2, var3, var4, var5);
   }

   @Override
   protected void registerGoals() {
      super.registerGoals();
      this.goalSelector.addGoal(1, new 西(this, this));
      this.goalSelector.addGoal(3, new щЙ(this));
      this.goalSelector.addGoal(4, new ж(this, 1.05F, 1));
      this.goalSelector.addGoal(5, new sg.ьЧ.Л(this, this));
   }

   public void setJoinDelay(int var1) {
      this.joinDelay = var1;
   }

   @Override
   protected void idle() {
      this.idleTime += 2;
   }

   @Override
   protected void updateEquipmentIfNeeded(нр var1) {
      мЕ var2 = var1.getItem();
      boolean var3 = this.isRaidActive() && this.getRaid().getLeader(this.getWave()) != null;
      if (this.isRaidActive() && !var3 && мЕ.areItemStacksEqual(var2, 2Е.createIllagerBanner())) {
         м2 var4 = м2.HEAD;
         мЕ var5 = this.getItemStackFromSlot(var4);
         double var6 = (double)this.getDropChance(var4);
         if (!var5.isEmpty() && (double)Math.max(this.rand.nextFloat() - 0.1F, 0.0F) < var6) {
            this.entityDropItem(var5);
         }

         this.triggerItemPickupTrigger(var1);
         this.setItemStackToSlot(var4, var2);
         this.onItemPickup(var1, var2.getCount());
         var1.remove();
         this.getRaid().setLeader(this.getWave(), this);
         this.setLeader(true);
      } else {
         super.updateEquipmentIfNeeded(var1);
      }
   }

   public boolean getCelebrating() {
      return (Boolean)this.dataManager.get(CELEBRATING);
   }

   public static void 诶Г() {
      CELEBRATING = lЦ.createKey(ьЧ.class, КМ.BOOLEAN);
      bannerPredicate = var0 -> !var0.cannotPickup() && var0.isAlive() && мЕ.areItemStacksEqual(var0.getItem(), 2Е.createIllagerBanner());
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.wave = var1.getInt("Wave");
      this.canJoinRaid = var1.getBoolean("CanJoinRaid");
      if (var1.contains("RaidId", 3)) {
         if (this.world instanceof Oм) {
            this.raid = ((Oм)this.world).getRaids().get(var1.getInt("RaidId"));
         }

         if (this.raid != null) {
            this.raid.joinRaid(this.wave, this, false);
            if (this.isLeader()) {
               this.raid.setLeader(this.wave, this);
            }
         }
      }
   }

   public void setCanJoinRaid(boolean var1) {
      this.canJoinRaid = var1;
   }

   public boolean canJoinRaid() {
      return this.canJoinRaid;
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("Wave", this.wave);
      var1.putBoolean("CanJoinRaid", this.canJoinRaid);
      if (this.raid != null) {
         var1.putInt("RaidId", this.raid.getId());
      }
   }

   @Override
   public boolean notInRaid() {
      return !this.isRaidActive();
   }
}
