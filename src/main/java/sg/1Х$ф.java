package sg;

import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.DSL.TypeReference;

public class 1Х$ф implements TypeReference {
   boolean serializable;
   1Х$西 factory;
   вЦ classification;
   boolean summonable;
   boolean immuneToFire;
   boolean field_225436_f;
   ImmutableSet field_233603_c_ = ImmutableSet.of();
   оР size;
   int field_233604_h_;
   int field_233605_i_;

   public 1Х$ф disableSerialization() {
      this.serializable = false;
      return this;
   }

   public 1Х$ф immuneToFire() {
      this.immuneToFire = true;
      return this;
   }

   public static 1Х$ф create(1Х$西 var0, вЦ var1) {
      return new 1Х$ф(var0, var1);
   }

   public 1Х$ф size(float var1, float var2) {
      this.size = оР.flexible(var1, var2);
      return this;
   }

   public 1Х$ф func_225435_d() {
      this.field_225436_f = true;
      return this;
   }

   public 1Х$ф disableSummoning() {
      this.summonable = false;
      return this;
   }

   private _Х$ф/* $VF was: 1Х$ф*/(1Х$西 var1, вЦ var2) {
      this.serializable = true;
      this.summonable = true;
      this.field_233604_h_ = 5;
      this.field_233605_i_ = 3;
      this.size = оР.flexible(0.6F, 1.8F);
      this.factory = var1;
      this.classification = var2;
      this.field_225436_f = var2 == вЦ.CREATURE || var2 == вЦ.MISC;
   }

   public 1Х$ф func_233608_b_(int var1) {
      this.field_233605_i_ = var1;
      return this;
   }

   public 1Х$ф func_233607_a_(Лм... var1) {
      this.field_233603_c_ = ImmutableSet.copyOf(var1);
      return this;
   }

   public 1Х$ф trackingRange(int var1) {
      this.field_233604_h_ = var1;
      return this;
   }

   public static 1Х$ф create(вЦ var0) {
      return new 1Х$ф((var0x, var1) -> (ЪЮ)null, var0);
   }

   public 1Х build(String var1) {
      if (this.serializable) {
         诶У.attemptDataFix(7з.ENTITY_TYPE, var1);
      }

      return new 1Х(
         this.factory,
         this.classification,
         this.serializable,
         this.summonable,
         this.immuneToFire,
         this.field_225436_f,
         this.field_233603_c_,
         this.size,
         this.field_233604_h_,
         this.field_233605_i_
      );
   }
}
