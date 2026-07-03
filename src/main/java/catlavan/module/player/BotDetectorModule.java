package catlavan.module.player;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PacketEntry;
import catlavan.util.McContextHolder;
import java.util.ArrayList;
import java.util.List;
import sg.М3;
import sg.жм;
import sg.мЕ;
import sg.оТ;
import sg.ск;
import sg.уБ;
import sg.西ж;

public class BotDetectorModule extends Module implements McContextHolder {
   static List detectedBots;
   西ж mc;
   String bypassNameRu;
   String bypassNameEn;
   String worldCheckName;
   String modeName4;
   static ModeSetting bypassModeSetting;

   public static boolean isBot(ск var0) {
      return var0 instanceof М3 ? detectedBots.contains(var0) : false;
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof PacketEntry) {
         PacketEntry var2 = (PacketEntry)var1;
         if (var2.getPacket() instanceof уБ && !detectedBots.isEmpty()) {
            detectedBots.clear();
         }
      }

      if (var1 instanceof жм) {
         for (М3 var3 : mc.world.getPlayers()) {
            if (mc.player != var3
               && ((мЕ)var3.inventory.armorInventory.get(0)).getItem() != оТ.AIR
               && ((мЕ)var3.inventory.armorInventory.get(1)).getItem() != оТ.AIR
               && ((мЕ)var3.inventory.armorInventory.get(2)).getItem() != оТ.AIR
               && ((мЕ)var3.inventory.armorInventory.get(3)).getItem() != оТ.AIR
               && ((мЕ)var3.inventory.armorInventory.get(0)).isEnchantable()
               && ((мЕ)var3.inventory.armorInventory.get(1)).isEnchantable()
               && ((мЕ)var3.inventory.armorInventory.get(2)).isEnchantable()
               && ((мЕ)var3.inventory.armorInventory.get(3)).isEnchantable()
               && var3.getHeldItemOffhand().getItem() == оТ.AIR
               && (
                  ((мЕ)var3.inventory.armorInventory.get(0)).getItem() == оТ.LEATHER_BOOTS
                     || ((мЕ)var3.inventory.armorInventory.get(1)).getItem() == оТ.LEATHER_LEGGINGS
                     || ((мЕ)var3.inventory.armorInventory.get(2)).getItem() == оТ.LEATHER_CHESTPLATE
                     || ((мЕ)var3.inventory.armorInventory.get(3)).getItem() == оТ.LEATHER_HELMET
                     || ((мЕ)var3.inventory.armorInventory.get(0)).getItem() == оТ.IRON_BOOTS
                     || ((мЕ)var3.inventory.armorInventory.get(1)).getItem() == оТ.IRON_LEGGINGS
                     || ((мЕ)var3.inventory.armorInventory.get(2)).getItem() == оТ.IRON_CHESTPLATE
                     || ((мЕ)var3.inventory.armorInventory.get(3)).getItem() == оТ.IRON_HELMET
               )
               && var3.getHeldItemMainhand().getItem() != оТ.AIR
               && !((мЕ)var3.inventory.armorInventory.get(0)).isDamaged()
               && !((мЕ)var3.inventory.armorInventory.get(1)).isDamaged()
               && !((мЕ)var3.inventory.armorInventory.get(2)).isDamaged()
               && !((мЕ)var3.inventory.armorInventory.get(3)).isDamaged()
               && var3.getFoodStats().getFoodLevel() == 20) {
               if (!detectedBots.contains(var3)) {
                  detectedBots.add(var3);
               }

               return;
            }
         }
      }
   }

   @Override
   public void onDisable() {
      detectedBots.clear();
      super.onDisable();
   }

   public static void initSettings() {
      bypassModeSetting = new ModeSetting(bypassNameRu, bypassNameEn, worldCheckName, modeName4);
      detectedBots = new ArrayList();
   }

   public BotDetectorModule() {
      this.addSettings(new AbstractModuleSetting[]{bypassModeSetting});
   }
}
