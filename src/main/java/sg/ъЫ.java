package sg;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Multimap;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class ъЫ implements Consumer {
   Multimap field_227519_a_;
   Function field_227524_f_;
   Set field_227523_e_;
   Supplier field_227520_b_;
   б必 field_227521_c_;
   Function field_227522_d_;
   Set field_227525_g_;
   String field_227526_h_;

   public void addProblem(String var1) {
      this.field_227519_a_.put(this.func_227533_b_(), var1);
   }

   public ЬО func_227539_c_(до var1) {
      return (ЬО)this.field_227524_f_.apply(var1);
   }

   public boolean func_227536_b_(до var1) {
      return this.field_227523_e_.contains(var1);
   }

   public ъЫ(Multimap var1, Supplier var2, б必 var3, Function var4, Set var5, Function var6, Set var7) {
      this.field_227519_a_ = var1;
      this.field_227520_b_ = var2;
      this.field_227521_c_ = var3;
      this.field_227522_d_ = var4;
      this.field_227523_e_ = var5;
      this.field_227524_f_ = var6;
      this.field_227525_g_ = var7;
   }

   private String func_227533_b_() {
      if (this.field_227526_h_ == null) {
         this.field_227526_h_ = (String)this.field_227520_b_.get();
      }

      return this.field_227526_h_;
   }

   public ъЫ func_227534_b_(String var1) {
      return new ъЫ(
         this.field_227519_a_,
         () -> this.func_227533_b_() + var1,
         this.field_227521_c_,
         this.field_227522_d_,
         this.field_227523_e_,
         this.field_227524_f_,
         this.field_227525_g_
      );
   }

   public Multimap getProblems() {
      return ImmutableMultimap.copyOf(this.field_227519_a_);
   }

   public ъЫ func_227531_a_(String var1, до var2) {
      ImmutableSet var3 = ImmutableSet.builder().addAll(this.field_227525_g_).add(var2).build();
      return new ъЫ(
         this.field_227519_a_, () -> this.func_227533_b_() + var1, this.field_227521_c_, this.field_227522_d_, this.field_227523_e_, this.field_227524_f_, var3
      );
   }

   public ъЫ(б必 var1, Function var2, Function var3) {
      this(HashMultimap.create(), () -> "", var1, var2, ImmutableSet.of(), var3, ImmutableSet.of());
   }

   public ъЫ func_227529_a_(б必 var1) {
      return new ъЫ(this.field_227519_a_, this.field_227520_b_, var1, this.field_227522_d_, this.field_227523_e_, this.field_227524_f_, this.field_227525_g_);
   }

   public boolean func_227532_a_(до var1) {
      return this.field_227525_g_.contains(var1);
   }

   public ъЫ func_227535_b_(String var1, до var2) {
      ImmutableSet var3 = ImmutableSet.builder().addAll(this.field_227523_e_).add(var2).build();
      return new ъЫ(
         this.field_227519_a_, () -> this.func_227533_b_() + var1, this.field_227521_c_, this.field_227522_d_, var3, this.field_227524_f_, this.field_227525_g_
      );
   }

   public _Ъ func_227541_d_(до var1) {
      return (_Ъ)this.field_227522_d_.apply(var1);
   }

   public void func_227528_a_(щй var1) {
      this.field_227521_c_.func_227556_a_(this, var1);
   }
}
