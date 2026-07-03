package sg;

public class 8л implements lЫ {
   Boolean blocked;
   ЯЫ dealt = ЯЫ.UNBOUNDED;
   ЯЫ taken = ЯЫ.UNBOUNDED;
   иЩ sourceEntity = иЩ.ANY;
   СЕ type = СЕ.ANY;

   public 8л blocked(Boolean var1) {
      this.blocked = var1;
      return this;
   }

   public static 8л create() {
      return new 8л();
   }

   public 8л type(ОЬ var1) {
      this.type = var1.build();
      return this;
   }

   public н弟 build() {
      return new н弟(this.dealt, this.taken, this.sourceEntity, this.blocked, this.type);
   }
}
