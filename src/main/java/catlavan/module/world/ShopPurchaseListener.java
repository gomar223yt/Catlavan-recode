package catlavan.module.world;

import S5iauy.Xe8;
import catlavan.module.player.AuctionHouseSniper;
import catlavan.network.PacketEntry;
import catlavan.util.BiConsumerImpl;
import catlavan.util.McContextHolder;
import sg.5Э;
import sg.Вя;
import sg.ая;
import sg.ж诶;
import sg.мЕ;
import sg.ф9;
import sg.юШ;
import sg.яН;
import sg.诶O;

public class ShopPurchaseListener implements McContextHolder {
   static String MSG_SUCCESS = "Вы успешно купили";
   static String MSG_ALREADY_BOUGHT = "Этот товар уже купили!";

   public static void onChatReceived(PacketEntry var0) {
      if (var0.isReceive()) {
         Вя var2 = var0.getPacket();
         if (var2 instanceof 诶O) {
            诶O var1 = (诶O)var2;
            String var6 = ж诶.getTextWithoutFormattingCodes(var1.getChatComponent().getString());
            if (var6.contains(MSG_SUCCESS)
               && BiConsumerImpl.й != null
               && BiConsumerImpl.й.customTargetEnabled
               && McContextHolder.mc.currentScreen instanceof яН) {
               ф9 var3 = BiConsumerImpl.й.pendingItemType;
               int var4 = BiConsumerImpl.й.pendingSnipePrice;
               мЕ var5 = BiConsumerImpl.й.pendingItemStack;
               BiConsumerImpl.й.additionalTargets.add(new 5Э(var5, var4, var3));
               ая.ь(Xe8.Ч<"makeConcatWithConstants">(var5.getDisplayName().getString()), 6000, юШ.function_toggle, false);
            }

            if (var6.contains(MSG_ALREADY_BOUGHT)) {
               AuctionHouseSniper.clicksSent++;
            }
         }
      }
   }

   static {
      lЦ = "Успешно куплен предмет \u0001";
   }
}
