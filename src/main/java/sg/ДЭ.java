package sg;

import java.util.Set;
import java.util.function.Predicate;
import sg._Ъ.西;

public class ДЭ implements Predicate, щй, _Ъ {
   _Ъ term;

   public final boolean test(9O var1) {
      return !this.term.test(var1);
   }

   private ДЭ(_Ъ var1) {
      this.term = var1;
   }

   public static 西 builder(西 var0) {
      ДЭ var1 = new ДЭ(var0.build());
      return () -> var1;
   }

   @Override
   public Set getRequiredParameters() {
      return this.term.getRequiredParameters();
   }

   @Override
   public void func_225580_a_(ъЫ var1) {
      _Ъ.super.func_225580_a_(var1);
      this.term.func_225580_a_(var1);
   }

   public 2А func_230419_b_() {
      return АТ.INVERTED;
   }
}
