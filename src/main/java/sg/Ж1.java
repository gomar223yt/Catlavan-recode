package sg;

import java.util.function.Predicate;

public class Ж1 implements Predicate {
   float damage;
   ЪЭ damageSrc;
   String fallSuffix;
   float fallDistance;
   int time;
   float health;

   public float getDamage() {
      return this.damage;
   }

   public boolean isLivingDamageSrc() {
      return this.damageSrc.getTrueSource() instanceof ск;
   }

   public String getFallSuffix() {
      return this.fallSuffix;
   }

   public float getDamageAmount() {
      return this.damageSrc == ЪЭ.OUT_OF_WORLD ? Float.MAX_VALUE : this.fallDistance;
   }

   public щЖ getDamageSrcDisplayName() {
      return this.getDamageSrc().getTrueSource() == null ? null : this.getDamageSrc().getTrueSource().getDisplayName();
   }

   public Ж1(ЪЭ var1, int var2, float var3, float var4, String var5, float var6) {
      this.damageSrc = var1;
      this.time = var2;
      this.damage = var4;
      this.health = var3;
      this.fallSuffix = var5;
      this.fallDistance = var6;
   }

   public ЪЭ getDamageSrc() {
      return this.damageSrc;
   }
}
