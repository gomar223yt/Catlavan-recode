package catlavan.module.world;

import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import sg.ЦФ;
import sg.жм;
import sg.иЛ;
import sg.мЕ;
import sg.西ж;

public class ShopPriceAutoStealer extends Module implements McContextHolder {
   static 西ж mc;
   static int bestSlotIndex = -1;
   Pattern pricePattern;
   String nbtDisplayTag;
   String nonDigitPattern;
   static String PRICE_REGEX = "\\$(\\d+(?:,\\d{3})*(?:\\.\\d{2})?)";

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         if (mc.player.openContainer instanceof ЦФ) {
            int var2 = -1;
            ЦФ var3 = (ЦФ)mc.player.openContainer;

            for (int var4 = 0; var4 < var3.inventorySlots.size(); var4++) {
               int var5 = this.extractPrice(((иЛ)var3.inventorySlots.get(var4)).getStack());
               if (var2 > var5 && var5 != -1 || var2 == -1) {
                  boolean var6 = true;
                  if (var6) {
                     bestSlotIndex = var4;
                     var2 = var5;
                  }
               }
            }
         } else {
            bestSlotIndex = -1;
         }
      }
   }

   public int extractPrice(мЕ var1) {
      Matcher var2 = this.pricePattern.matcher(var1.getOrCreateChildTag(nbtDisplayTag).getString());
      return var2.find() ? (int)Math.floor(Double.parseDouble(var2.group(1).replaceAll(nonDigitPattern, "")) / (double)var1.getCount()) : -1;
   }

   public ShopPriceAutoStealer() {
      this.pricePattern = Pattern.compile(PRICE_REGEX);
   }

   public static void resetSlot() {
      bestSlotIndex = 0;
   }
}
