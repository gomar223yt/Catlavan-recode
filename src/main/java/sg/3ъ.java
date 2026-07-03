package sg;

import java.util.List;

public class 3ъ extends 46 implements аЭ$西 {
   гO field_234642_c_;
   бС field_234644_e_;
   дВ field_234652_h_;
   ЬЕ field_234643_d_;
   Вг field_234651_g_;
   List field_241443_i_;

   @Override
   protected мЕ func_230301_a_(М3 var1, мЕ var2) {
      var2.onCrafting(var1.world, var1, var2.getCount());
      this.field_234642_c_.onCrafting(var1);
      this.func_234654_d_(0);
      this.func_234654_d_(1);
      this.field_234644_e_.consume((var0, var1x) -> var0.playEvent(1044, var1x, 0));
      return var2;
   }

   @Override
   protected boolean func_230303_b_(М3 var1, boolean var2) {
      return this.field_234652_h_ != null && this.field_234652_h_.matches(this.field_234643_d_, this.field_234651_g_);
   }

   public _ъ/* $VF was: 3ъ*/(int var1, ЭЯ var2) {
      this(var1, var2, бС.DUMMY);
   }

   private void func_234654_d_(int var1) {
      мЕ var2 = this.field_234643_d_.getStackInSlot(var1);
      var2.shrink(1);
      this.field_234643_d_.setInventorySlotContents(var1, var2);
   }

   @Override
   public boolean canMergeSlot(мЕ var1, иЛ var2) {
      return var2.inventory != this.field_234642_c_ && super.canMergeSlot(var1, var2);
   }

   public _ъ/* $VF was: 3ъ*/(int var1, ЭЯ var2, бС var3) {
      super(аЭ.SMITHING, var1, var2, var3);
      this.field_234651_g_ = var2.player.world;
      this.field_241443_i_ = this.field_234651_g_.getRecipeManager().getRecipesForType(lГ.SMITHING);
   }

   @Override
   protected boolean func_230302_a_(йщ var1) {
      return var1.isIn(Рщ.SMITHING_TABLE);
   }

   @Override
   protected boolean func_241210_a_(мЕ var1) {
      return this.field_241443_i_.stream().anyMatch(var1x -> var1x.isValidAdditionItem(var1));
   }

   @Override
   public void updateRepairOutput() {
      List var1 = this.field_234651_g_.getRecipeManager().getRecipes(lГ.SMITHING, this.field_234643_d_, this.field_234651_g_);
      if (var1.isEmpty()) {
         this.field_234642_c_.setInventorySlotContents(0, мЕ.EMPTY);
      } else {
         this.field_234652_h_ = (дВ)var1.get(0);
         мЕ var2 = this.field_234652_h_.getCraftingResult(this.field_234643_d_);
         this.field_234642_c_.setRecipeUsed(this.field_234652_h_);
         this.field_234642_c_.setInventorySlotContents(0, var2);
      }
   }
}
