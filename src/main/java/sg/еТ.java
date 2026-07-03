package sg;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

public class еТ implements Consumer {
   ск fighter;
   List combatEntries = Lists.newArrayList();
   boolean inCombat;
   int combatStartTime;
   int combatEndTime;
   String fallSuffix;
   int lastDamageTime;
   boolean takingDamage;

   public ск getFighter() {
      return this.fighter;
   }

   public ск getBestAttacker() {
      ск var1 = null;
      М3 var2 = null;
      float var3 = 0.0F;
      float var4 = 0.0F;

      for (Ж1 var6 : this.combatEntries) {
         if (var6.getDamageSrc().getTrueSource() instanceof М3 && (var2 == null || var6.getDamage() > var4)) {
            var4 = var6.getDamage();
            var2 = (М3)var6.getDamageSrc().getTrueSource();
         }

         if (var6.getDamageSrc().getTrueSource() instanceof ск && (var1 == null || var6.getDamage() > var3)) {
            var3 = var6.getDamage();
            var1 = (ск)var6.getDamageSrc().getTrueSource();
         }
      }

      return (ск)(var2 != null && var4 >= var3 / 3.0F ? var2 : var1);
   }

   private String getFallSuffix(Ж1 var1) {
      return var1.getFallSuffix() == null ? "generic" : var1.getFallSuffix();
   }

   public int getCombatDuration() {
      return this.inCombat ? this.fighter.ticksExisted - this.combatStartTime : this.combatEndTime - this.combatStartTime;
   }

   private void resetFallSuffix() {
      this.fallSuffix = null;
   }

   private Ж1 getBestCombatEntry() {
      Ж1 var1 = null;
      Ж1 var2 = null;
      float var3 = 0.0F;
      float var4 = 0.0F;

      for (int var5 = 0; var5 < this.combatEntries.size(); var5++) {
         Ж1 var6 = (Ж1)this.combatEntries.get(var5);
         Ж1 var7 = var5 > 0 ? (Ж1)this.combatEntries.get(var5 - 1) : null;
         if ((var6.getDamageSrc() == ЪЭ.FALL || var6.getDamageSrc() == ЪЭ.OUT_OF_WORLD)
            && var6.getDamageAmount() > 0.0F
            && (var1 == null || var6.getDamageAmount() > var4)) {
            if (var5 > 0) {
               var1 = var7;
            } else {
               var1 = var6;
            }

            var4 = var6.getDamageAmount();
         }

         if (var6.getFallSuffix() != null && (var2 == null || var6.getDamage() > var3)) {
            var2 = var6;
            var3 = var6.getDamage();
         }
      }

      if (var4 > 5.0F && var1 != null) {
         return var1;
      } else {
         return var3 > 5.0F && var2 != null ? var2 : null;
      }
   }

   public еТ(ск var1) {
      this.fighter = var1;
   }

   public void calculateFallSuffix() {
      this.resetFallSuffix();
      Optional var1 = this.fighter.func_233644_dn_();
      if (var1.isPresent()) {
         йщ var2 = this.fighter.world.getBlockState((цМ)var1.get());
         if (var2.isIn(Рщ.LADDER) || var2.isIn(Еи.TRAPDOORS)) {
            this.fallSuffix = "ladder";
         } else if (var2.isIn(Рщ.VINE)) {
            this.fallSuffix = "vines";
         } else if (var2.isIn(Рщ.WEEPING_VINES) || var2.isIn(Рщ.WEEPING_VINES_PLANT)) {
            this.fallSuffix = "weeping_vines";
         } else if (var2.isIn(Рщ.TWISTING_VINES) || var2.isIn(Рщ.TWISTING_VINES_PLANT)) {
            this.fallSuffix = "twisting_vines";
         } else if (var2.isIn(Рщ.SCAFFOLDING)) {
            this.fallSuffix = "scaffolding";
         } else {
            this.fallSuffix = "other_climbable";
         }
      } else if (this.fighter.isInWater()) {
         this.fallSuffix = "water";
      }
   }

   public void trackDamage(ЪЭ var1, float var2, float var3) {
      this.reset();
      this.calculateFallSuffix();
      Ж1 var4 = new Ж1(var1, this.fighter.ticksExisted, var2, var3, this.fallSuffix, this.fighter.fallDistance);
      this.combatEntries.add(var4);
      this.lastDamageTime = this.fighter.ticksExisted;
      this.takingDamage = true;
      if (var4.isLivingDamageSrc() && !this.inCombat && this.fighter.isAlive()) {
         this.inCombat = true;
         this.combatStartTime = this.fighter.ticksExisted;
         this.combatEndTime = this.combatStartTime;
         this.fighter.sendEnterCombat();
      }
   }

   public щЖ getDeathMessage() {
      if (this.combatEntries.isEmpty()) {
         return new йа("death.attack.generic", this.fighter.getDisplayName());
      } else {
         Ж1 var1 = this.getBestCombatEntry();
         Ж1 var2 = (Ж1)this.combatEntries.get(this.combatEntries.size() - 1);
         щЖ var3 = var2.getDamageSrcDisplayName();
         ЪЮ var4 = var2.getDamageSrc().getTrueSource();
         Object var5;
         if (var1 != null && var2.getDamageSrc() == ЪЭ.FALL) {
            щЖ var6 = var1.getDamageSrcDisplayName();
            if (var1.getDamageSrc() == ЪЭ.FALL || var1.getDamageSrc() == ЪЭ.OUT_OF_WORLD) {
               var5 = new йа("death.fell.accident." + this.getFallSuffix(var1), this.fighter.getDisplayName());
            } else if (var6 != null && (var3 == null || !var6.equals(var3))) {
               ЪЮ var9 = var1.getDamageSrc().getTrueSource();
               мЕ var8 = var9 instanceof ск ? ((ск)var9).getHeldItemMainhand() : мЕ.EMPTY;
               if (!var8.isEmpty() && var8.hasDisplayName()) {
                  var5 = new йа("death.fell.assist.item", this.fighter.getDisplayName(), var6, var8.getTextComponent());
               } else {
                  var5 = new йа("death.fell.assist", this.fighter.getDisplayName(), var6);
               }
            } else if (var3 != null) {
               мЕ var7 = var4 instanceof ск ? ((ск)var4).getHeldItemMainhand() : мЕ.EMPTY;
               if (!var7.isEmpty() && var7.hasDisplayName()) {
                  var5 = new йа("death.fell.finish.item", this.fighter.getDisplayName(), var3, var7.getTextComponent());
               } else {
                  var5 = new йа("death.fell.finish", this.fighter.getDisplayName(), var3);
               }
            } else {
               var5 = new йа("death.fell.killer", this.fighter.getDisplayName());
            }
         } else {
            var5 = var2.getDamageSrc().getDeathMessage(this.fighter);
         }

         return (щЖ)var5;
      }
   }

   public void reset() {
      int var1 = this.inCombat ? 300 : 100;
      if (this.takingDamage && (!this.fighter.isAlive() || this.fighter.ticksExisted - this.lastDamageTime > var1)) {
         boolean var2 = this.inCombat;
         this.takingDamage = false;
         this.inCombat = false;
         this.combatEndTime = this.fighter.ticksExisted;
         if (var2) {
            this.fighter.sendEndCombat();
         }

         this.combatEntries.clear();
      }
   }
}
