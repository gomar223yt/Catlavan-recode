package sg;

import java.util.OptionalInt;

public interface мЮ extends 1Х$西 {
   default boolean canRestockTrades() {
      return false;
   }

   void setClientSideOffers(жа var1);

   default void openMerchantContainer(М3 var1, щЖ var2, int var3) {
      OptionalInt var4 = var1.openContainer(new Лш((var1x, var2x, var3x) -> new Ич(var1x, var2x, this), var2));
      if (var4.isPresent()) {
         жа var5 = this.getOffers();
         if (!var5.isEmpty()) {
            var1.openMerchantContainer(var4.getAsInt(), var5, var3, this.getXp(), this.hasXPBar(), this.canRestockTrades());
         }
      }
   }

   int getXp();

   void setXP(int var1);

   Вг getWorld();

   бВ getYesSound();

   М3 getCustomer();

   void setCustomer(М3 var1);

   жа getOffers();

   void onTrade(зК var1);

   boolean hasXPBar();

   void verifySellingItem(мЕ var1);
}
