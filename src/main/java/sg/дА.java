package sg;

public class дА {
   Boolean onFire;
   Boolean sneaking;
   Boolean sprinting;
   Boolean swimming;
   Boolean baby;

   public дА onFire(Boolean var1) {
      this.onFire = var1;
      return this;
   }

   public static дА create() {
      return new дА();
   }

   public ФЮ build() {
      return new ФЮ(this.onFire, this.sneaking, this.sprinting, this.swimming, this.baby);
   }

   public дА isBaby(Boolean var1) {
      this.baby = var1;
      return this;
   }
}
