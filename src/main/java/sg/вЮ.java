package sg;

import java.util.Random;

public abstract class вЮ extends Гл {
   static чщ BABY;
   int growingAge;
   lЦ dataManager;
   int forcedAge;
   Вг world;
   int forcedAgeTimer;
   Random rand;

   public static void _Ь/* $VF was: 6Ь*/() {
      BABY = lЦ.createKey(вЮ.class, КМ.BOOLEAN);
   }

   @Override
   public void notifyDataManagerChange(чщ var1) {
      if (BABY.equals(var1)) {
         this.recalculateSize();
      }

      super.notifyDataManagerChange(var1);
   }

   public void addGrowth(int var1) {
      this.ageUp(var1, false);
   }

   protected void onGrowingAdult() {
   }

   @Override
   public void setChild(boolean var1) {
      this.setGrowingAge(var1 ? -24000 : 0);
   }

   public void setGrowingAge(int var1) {
      int var2 = this.growingAge;
      this.growingAge = var1;
      if (var2 < 0 && var1 >= 0 || var2 >= 0 && var1 < 0) {
         this.dataManager.set(BABY, var1 < 0);
         this.onGrowingAdult();
      }
   }

   protected вЮ(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("Age", this.getGrowingAge());
      var1.putInt("ForcedAge", this.forcedAge);
   }

   @Override
   public void livingTick() {
      super.livingTick();
      if (this.world.isRemote) {
         if (this.forcedAgeTimer > 0) {
            if (this.forcedAgeTimer % 4 == 0) {
               this.world.addParticle(ъН.HAPPY_VILLAGER, this.getPosXRandom(1.0), this.getPosYRandom() + 0.5, this.getPosZRandom(1.0), 0.0, 0.0, 0.0);
            }

            this.forcedAgeTimer--;
         }
      } else if (this.isAlive()) {
         int var1 = this.getGrowingAge();
         if (var1 < 0) {
            this.setGrowingAge(++var1);
         } else if (var1 > 0) {
            this.setGrowingAge(--var1);
         }
      }
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      if (var4 == null) {
         var4 = new ВЖ(true);
      }

      ВЖ var6 = (ВЖ)var4;
      if (var6.canBabySpawn() && var6.getIndexInGroup() > 0 && this.rand.nextFloat() <= var6.getBabySpawnProbability()) {
         this.setGrowingAge(-24000);
      }

      var6.incrementIndexInGroup();
      return super.onInitialSpawn(var1, var2, var3, (бс)var4, var5);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.setGrowingAge(var1.getInt("Age"));
      this.forcedAge = var1.getInt("ForcedAge");
   }

   public int getGrowingAge() {
      if (this.world.isRemote) {
         return this.dataManager.get(BABY) ? -1 : 1;
      } else {
         return this.growingAge;
      }
   }

   public void ageUp(int var1, boolean var2) {
      int var3 = this.getGrowingAge();
      var3 += var1 * 20;
      if (var3 > 0) {
         var3 = 0;
      }

      int var4 = var3 - var3;
      this.setGrowingAge(var3);
      if (var2) {
         this.forcedAge += var4;
         if (this.forcedAgeTimer == 0) {
            this.forcedAgeTimer = 40;
         }
      }

      if (this.getGrowingAge() == 0) {
         this.setGrowingAge(this.forcedAge);
      }
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(BABY, false);
   }

   public boolean canBreed() {
      return false;
   }

   @Override
   public boolean isChild() {
      return this.getGrowingAge() < 0;
   }

   public abstract вЮ func_241840_a(Oм var1, вЮ var2);
}
