package sg;

public class Хш extends ЪЭ implements 3ч {
   ЪЮ damageSourceEntity;
   String damageType;
   boolean isThornsDamage;

   @Override
   public щЖ getDeathMessage(ск var1) {
      мЕ var2 = this.damageSourceEntity instanceof ск ? ((ск)this.damageSourceEntity).getHeldItemMainhand() : мЕ.EMPTY;
      String var3 = "death.attack." + this.damageType;
      return !var2.isEmpty() && var2.hasDisplayName()
         ? new йа(var3 + ".item", var1.getDisplayName(), this.damageSourceEntity.getDisplayName(), var2.getTextComponent())
         : new йа(var3, var1.getDisplayName(), this.damageSourceEntity.getDisplayName());
   }

   @Override
   public Ды getDamageLocation() {
      return this.damageSourceEntity != null ? this.damageSourceEntity.getPositionVec() : null;
   }

   @Override
   public ЪЮ getTrueSource() {
      return this.damageSourceEntity;
   }

   public Хш setIsThornsDamage() {
      this.isThornsDamage = true;
      return this;
   }

   @Override
   public String toString() {
      return "EntityDamageSource (" + this.damageSourceEntity + ")";
   }

   @Override
   public boolean isDifficultyScaled() {
      return this.damageSourceEntity != null && this.damageSourceEntity instanceof ск && !(this.damageSourceEntity instanceof М3);
   }

   public Хш(String var1, ЪЮ var2) {
      super(var1);
      this.damageSourceEntity = var2;
   }

   public boolean getIsThornsDamage() {
      return this.isThornsDamage;
   }
}
