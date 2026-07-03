package sg;

import java.util.Optional;
import java.util.Random;
import java.util.UUID;

public abstract class Тм extends Е_ {
   boolean field_233683_bw_;
   lЦ dataManager;
   static чщ TAMED;
   Вг world;
   static чщ OWNER_UNIQUE_ID;
   Random rand;

   public boolean isSitting() {
      return this.field_233683_bw_;
   }

   @Override
   public void handleStatusUpdate(byte var1) {
      if (var1 == 7) {
         this.playTameEffect(true);
      } else if (var1 == 6) {
         this.playTameEffect(false);
      } else {
         super.handleStatusUpdate(var1);
      }
   }

   @Override
   public boolean isSleeping() {
      return ((Byte)this.dataManager.get(TAMED) & 1) != 0;
   }

   @Override
   public boolean canAttack(ск var1) {
      return this.isOwner(var1) ? false : super.canAttack(var1);
   }

   public void setTamed(boolean var1) {
      byte var2 = (Byte)this.dataManager.get(TAMED);
      if (var1) {
         this.dataManager.set(TAMED, (byte)(var2 | 4));
      } else {
         this.dataManager.set(TAMED, (byte)(var2 & -5));
      }

      this.setupTamedAI();
   }

   @Override
   public void onDeath(ЪЭ var1) {
      if (!this.world.isRemote && this.world.getGameRules().getBoolean(вЯ.SHOW_DEATH_MESSAGES) && this.getOwner() instanceof ГЕ) {
         this.getOwner().sendMessage(this.getCombatTracker().getDeathMessage(), 诶У.DUMMY_UUID);
      }

      super.onDeath(var1);
   }

   public UUID getOwnerId() {
      return (UUID)((Optional)this.dataManager.get(OWNER_UNIQUE_ID)).orElse((UUID)null);
   }

   protected void setupTamedAI() {
   }

   public boolean isOwner(ск var1) {
      return var1 == this.getOwner();
   }

   @Override
   public boolean canBeLeashedTo(М3 var1) {
      return !this.getLeashed();
   }

   protected void playTameEffect(boolean var1) {
      Эь var2 = ъН.HEART;
      if (!var1) {
         var2 = ъН.SMOKE;
      }

      for (int var3 = 0; var3 < 7; var3++) {
         double var4 = this.rand.nextGaussian() * 0.02;
         double var6 = this.rand.nextGaussian() * 0.02;
         double var8 = this.rand.nextGaussian() * 0.02;
         this.world.addParticle(var2, this.getPosXRandom(1.0), this.getPosYRandom() + 0.5, this.getPosZRandom(1.0), var4, var6, var8);
      }
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      UUID var2;
      if (var1.hasUniqueId("Owner")) {
         var2 = var1.getUniqueId("Owner");
      } else {
         String var3 = var1.getString("Owner");
         var2 = ТП.convertMobOwnerIfNeeded(this.getServer(), var3);
      }

      if (var2 != null) {
         this.setOwnerId(var2);
         this.setTamed(true);
      }

      this.field_233683_bw_ = var1.getBoolean("Sitting");
      this.setSleeping(this.field_233683_bw_);
   }

   public void setTamedBy(М3 var1) {
      this.setTamed(true);
      this.setOwnerId(var1.getUniqueID());
      if (var1 instanceof ГЕ) {
         Сl.TAME_ANIMAL.trigger((ГЕ)var1, this);
      }
   }

   protected Тм(1Х var1, Вг var2) {
      super(var1, var2);
      this.setupTamedAI();
   }

   @Override
   public ъА getTeam() {
      if (this.isTamed()) {
         ск var1 = this.getOwner();
         if (var1 != null) {
            return var1.getTeam();
         }
      }

      return super.getTeam();
   }

   public static void Ж3() {
      TAMED = lЦ.createKey(Тм.class, КМ.BYTE);
      OWNER_UNIQUE_ID = lЦ.createKey(Тм.class, КМ.OPTIONAL_UNIQUE_ID);
   }

   public void setSleeping(boolean var1) {
      byte var2 = (Byte)this.dataManager.get(TAMED);
      if (var1) {
         this.dataManager.set(TAMED, (byte)(var2 | 1));
      } else {
         this.dataManager.set(TAMED, (byte)(var2 & -2));
      }
   }

   public void setOwnerId(UUID var1) {
      this.dataManager.set(OWNER_UNIQUE_ID, Optional.ofNullable(var1));
   }

   @Override
   public boolean isOnSameTeam(ЪЮ var1) {
      if (this.isTamed()) {
         ск var2 = this.getOwner();
         if (var1 == var2) {
            return true;
         }

         if (var2 != null) {
            return var2.isOnSameTeam(var1);
         }
      }

      return super.isOnSameTeam(var1);
   }

   public void func_233687_w_(boolean var1) {
      this.field_233683_bw_ = var1;
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      if (this.getOwnerId() != null) {
         var1.putUniqueId("Owner", this.getOwnerId());
      }

      var1.putBoolean("Sitting", this.field_233683_bw_);
   }

   public boolean isTamed() {
      return ((Byte)this.dataManager.get(TAMED) & 4) != 0;
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(TAMED, (byte)0);
      this.dataManager.register(OWNER_UNIQUE_ID, Optional.empty());
   }

   public ск getOwner() {
      UUID var1 = this.getOwnerId();
      return var1 == null ? null : this.world.getPlayerByUuid(var1);
   }

   public boolean shouldAttackEntity(ск var1, ск var2) {
      return true;
   }
}
