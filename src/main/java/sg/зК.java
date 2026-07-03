package sg;

import java.util.function.Consumer;

public class зК implements Consumer {
   мЕ buyingStackFirst;
   мЕ buyingStackSecond;
   boolean doesRewardEXP = true;
   мЕ sellingStack;
   int specialPrice;
   int uses;
   int demand;
   int maxUses;
   float priceMultiplier;
   int givenEXP = 1;

   public мЕ getBuyingStackFirst() {
      return this.buyingStackFirst;
   }

   public boolean matches(мЕ var1, мЕ var2) {
      return this.equalIgnoringDamage(var1, this.getDiscountedBuyingStackFirst())
         && var1.getCount() >= this.getDiscountedBuyingStackFirst().getCount()
         && this.equalIgnoringDamage(var2, this.buyingStackSecond)
         && var2.getCount() >= this.buyingStackSecond.getCount();
   }

   public boolean getDoesRewardExp() {
      return this.doesRewardEXP;
   }

   public мЕ getSellingStack() {
      return this.sellingStack;
   }

   public int getSpecialPrice() {
      return this.specialPrice;
   }

   private boolean equalIgnoringDamage(мЕ var1, мЕ var2) {
      if (var2.isEmpty() && var1.isEmpty()) {
         return true;
      } else {
         мЕ var3 = var1.copy();
         if (var3.getItem().isDamageable()) {
            var3.setDamage(var3.getDamage());
         }

         return мЕ.areItemsEqual(var3, var2) && (!var2.hasTag() || var3.hasTag() && ЦР.areNBTEquals(var2.getTag(), var3.getTag(), false));
      }
   }

   public boolean hasBeenUsed() {
      return this.uses > 0;
   }

   public void calculateDemand() {
      this.demand = this.demand + this.uses - (this.maxUses - this.uses);
   }

   public void increaseSpecialPrice(int var1) {
      this.specialPrice += var1;
   }

   public мЕ getBuyingStackSecond() {
      return this.buyingStackSecond;
   }

   public void increaseUses() {
      this.uses++;
   }

   public мЕ getCopyOfSellingStack() {
      return this.sellingStack.copy();
   }

   public зК(мЕ var1, мЕ var2, мЕ var3, int var4, int var5, int var6, float var7) {
      this(var1, var2, var3, var4, var5, var6, var7, 0);
   }

   public boolean hasNoUsesLeft() {
      return this.uses >= this.maxUses;
   }

   public зК(мЕ var1, мЕ var2, int var3, int var4, float var5) {
      this(var1, мЕ.EMPTY, var2, var3, var4, var5);
   }

   public мЕ getDiscountedBuyingStackFirst() {
      int var1 = this.buyingStackFirst.getCount();
      мЕ var2 = this.buyingStackFirst.copy();
      int var3 = Math.max(0, УХ.floor((float)(var1 * this.demand) * this.priceMultiplier));
      var2.setCount(УХ.clamp(var1 + var3 + this.specialPrice, 1, this.buyingStackFirst.getItem().getMaxStackSize()));
      return var2;
   }

   public void resetSpecialPrice() {
      this.specialPrice = 0;
   }

   public зК(мЕ var1, мЕ var2, мЕ var3, int var4, int var5, int var6, float var7, int var8) {
      this.buyingStackFirst = var1;
      this.buyingStackSecond = var2;
      this.sellingStack = var3;
      this.uses = var4;
      this.maxUses = var5;
      this.givenEXP = var6;
      this.priceMultiplier = var7;
      this.demand = var8;
   }

   public int getDemand() {
      return this.demand;
   }

   public зК(мЕ var1, мЕ var2, мЕ var3, int var4, int var5, float var6) {
      this(var1, var2, var3, 0, var4, var5, var6);
   }

   public int getGivenExp() {
      return this.givenEXP;
   }

   public ЛЛ write() {
      ЛЛ var1 = new ЛЛ();
      var1.put("buy", this.buyingStackFirst.write(new ЛЛ()));
      var1.put("sell", this.sellingStack.write(new ЛЛ()));
      var1.put("buyB", this.buyingStackSecond.write(new ЛЛ()));
      var1.putInt("uses", this.uses);
      var1.putInt("maxUses", this.maxUses);
      var1.putBoolean("rewardExp", this.doesRewardEXP);
      var1.putInt("xp", this.givenEXP);
      var1.putFloat("priceMultiplier", this.priceMultiplier);
      var1.putInt("specialPrice", this.specialPrice);
      var1.putInt("demand", this.demand);
      return var1;
   }

   public void resetUses() {
      this.uses = 0;
   }

   public int getMaxUses() {
      return this.maxUses;
   }

   public void setSpecialPrice(int var1) {
      this.specialPrice = var1;
   }

   public зК(ЛЛ var1) {
      this.buyingStackFirst = мЕ.read(var1.getCompound("buy"));
      this.buyingStackSecond = мЕ.read(var1.getCompound("buyB"));
      this.sellingStack = мЕ.read(var1.getCompound("sell"));
      this.uses = var1.getInt("uses");
      if (var1.contains("maxUses", 99)) {
         this.maxUses = var1.getInt("maxUses");
      } else {
         this.maxUses = 4;
      }

      if (var1.contains("rewardExp", 1)) {
         this.doesRewardEXP = var1.getBoolean("rewardExp");
      }

      if (var1.contains("xp", 3)) {
         this.givenEXP = var1.getInt("xp");
      }

      if (var1.contains("priceMultiplier", 5)) {
         this.priceMultiplier = var1.getFloat("priceMultiplier");
      }

      this.specialPrice = var1.getInt("specialPrice");
      this.demand = var1.getInt("demand");
   }

   public boolean doTransaction(мЕ var1, мЕ var2) {
      if (!this.matches(var1, var2)) {
         return false;
      } else {
         var1.shrink(this.getDiscountedBuyingStackFirst().getCount());
         if (!this.getBuyingStackSecond().isEmpty()) {
            var2.shrink(this.getBuyingStackSecond().getCount());
         }

         return true;
      }
   }

   public void makeUnavailable() {
      this.uses = this.maxUses;
   }

   public int getUses() {
      return this.uses;
   }

   public float getPriceMultiplier() {
      return this.priceMultiplier;
   }
}
