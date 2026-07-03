package sg;

import java.util.function.Predicate;

public class ОЬ implements Predicate, щй, _Ъ {
   Boolean isProjectile;
   Boolean isExplosion;
   Boolean bypassesArmor;
   Boolean bypassesInvulnerability;
   Boolean bypassesMagic;
   Boolean isFire;
   Boolean isMagic;
   Boolean isLightning;
   иЩ directEntity = иЩ.ANY;
   иЩ sourceEntity = иЩ.ANY;

   public static ОЬ damageType() {
      return new ОЬ();
   }

   public СЕ build() {
      return new СЕ(
         this.isProjectile,
         this.isExplosion,
         this.bypassesArmor,
         this.bypassesInvulnerability,
         this.bypassesMagic,
         this.isFire,
         this.isMagic,
         this.isLightning,
         this.directEntity,
         this.sourceEntity
      );
   }

   public ОЬ isLightning(Boolean var1) {
      this.isLightning = var1;
      return this;
   }

   public ОЬ direct(ОЩ var1) {
      this.directEntity = var1.build();
      return this;
   }

   public ОЬ isProjectile(Boolean var1) {
      this.isProjectile = var1;
      return this;
   }
}
