package catlavan.module.player;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.ButtonSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventData;
import catlavan.font.CustomFontRenderer;
import catlavan.font.FontManager;
import catlavan.gui.clickgui.AutoBuyScreen;
import catlavan.module.Module;
import catlavan.render.RenderUtil;
import catlavan.util.BiConsumerImpl;
import catlavan.util.ItemEntry;
import catlavan.util.McContextHolder;
import java.awt.Color;
import java.util.List;
import sg.Ьь;
import sg.ж诶;
import sg.мЕ;
import sg.оТ;
import sg.西ж;

public class ShopModule extends Module implements McContextHolder {
   String BUYER_MODE_RU;
   String MODE_NAME;
   String BUYER_LABEL_RU;
   String PRICE_TIP_NAME;
   String SELL_FORMAT_RU;
   static ModeSetting modeSelector;
   String PRICE_TIP_NAME_RU;
   String SETTING_NAME;
   static BooleanSetting field_Lsg;
   static 西ж context;
   static String SETTING_NAME_RU = "Настроить";
   static String MODE_NAME_RU = "Setting";
   ButtonSetting priceTipButton = new ButtonSetting(SETTING_NAME_RU, MODE_NAME_RU, this::openShopGui);
   float tooltipPadX;
   float tooltipHeight;
   float tooltipCornerRadius;
   float tooltipTextY;
   String SPHERE_TAG;
   String OPEN_SPHERE_STORAGE;
   String WEAPON_TAG;
   String OPEN_WEAPON_STORAGE;
   String TOOL_TAG;
   String OPEN_TOOL_STORAGE;
   String ARMOR_TAG;
   String OPEN_ARMOR_STORAGE;
   String RESOURCE_TAG;
   String OPEN_RESOURCE_STORAGE;

   @Override
   public void onDisable() {
      super.onDisable();
      AuctionHouseSniper.stopControlServer();
   }

   public static void init() {
      modeSelector = new ModeSetting(BUYER_MODE_RU, MODE_NAME, BUYER_LABEL_RU, PRICE_TIP_NAME, SELL_FORMAT_RU);
      field_Lsg = new BooleanSetting(PRICE_TIP_NAME_RU, true, SETTING_NAME).setSupplier(() -> modeSelector.getIndex() == 0);
   }

   public void openShopGui() {
      context.displayGuiScreen(BiConsumerImpl.й);
   }

   public ShopModule() {
      this.addSettings(new AbstractModuleSetting[]{modeSelector, this.priceTipButton, field_Lsg});
   }

   @Override
   public void onEnable() {
      super.onEnable();
      if (modeSelector.getIndex() == 0) {
         AuctionHouseSniper.stopControlServer();
         AuctionHouseSniper.startControlServer(AuctionHouseSniper.confirmServerPort);
      }

      if (modeSelector.getIndex() == 1) {
         AuctionHouseSniper.stopControlServer();
         AuctionHouseSniper.startControlServer(AuctionHouseSniper.ahServerPort);
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof RenderEventData) {
         RenderEventData var2 = (RenderEventData)var1;
         if (modeSelector.getIndex() == 0 && var2.is2D()) {
            мЕ var3 = context.player.inventory.getStackInSlot(context.player.inventory.currentItem);
            if (this.getItemPrice(var3) != -1 && this.getItemPrice(var3) != 0) {
               int var4 = this.getItemPrice(var3) * var3.getCount();
               String var5 = ж诶.GREEN + AutoBuyScreen.formatNumber(var4);
               CustomFontRenderer var6 = FontManager.fontsSize16[13];
               float var7 = tooltipPadX;
               float var8 = var6.measureStringWidth(var5) + var7 * 2.0F;
               float var9 = tooltipHeight;
               float var10 = (float)(context.getMainWindow().getScaledWidth() / 2) - var8 / 2.0F;
               float var11 = (float)(context.getMainWindow().getScaledHeight() / 2 + 35);
               int var12 = new Color(0, 0, 0, 208).getRGB();
               RenderUtil.drawSimpleRoundedRect(var10, var11, var8, var9, tooltipCornerRadius, var12);
               var6.drawString(var2.renderType, var5, (double)(var10 + var7), (double)(var11 + tooltipTextY), -1);
            }
         }
      }
   }

   public int getItemPrice(мЕ var1) {
      for (ItemEntry var3 : BiConsumerImpl.й.snipeTargets) {
         if (var1.getItem() == var3.category && var3.ФИ) {
            int var4 = var3.3Ф;
            boolean var5 = AuctionHouseSniper.isValidEnchantments(var1, var3.itemStack)
               || var3.itemStack.getEnchantmentTagList() == null
               || var3.itemStack == null;
            if (var5
               && var3.category != оТ.POTION
               && var3.category != оТ.SPLASH_POTION
               && var3.category != оТ.PLAYER_HEAD
               && var3.category != оТ.TOTEM_OF_UNDYING
               && var3.category != оТ.TRIPWIRE_HOOK) {
               return var4;
            }

            List var6 = Ьь.getEffectsFromStack(var3.itemStack);
            List var7 = Ьь.getEffectsFromStack(var1);
            boolean var8 = var3.category == оТ.POTION || var3.category == оТ.SPLASH_POTION;
            boolean var9 = var8 && BiConsumerImpl.й.potionEffectsMatch(var6, var7);
            if (var9) {
               return var4;
            }

            if (var3.category == оТ.TRIPWIRE_HOOK) {
               if (var3.name.contains(SPHERE_TAG) && BiConsumerImpl.й.tooltipContains(var1, OPEN_SPHERE_STORAGE)) {
                  return var4;
               }

               if (var3.name.contains(WEAPON_TAG) && BiConsumerImpl.й.tooltipContains(var1, OPEN_WEAPON_STORAGE)) {
                  return var4;
               }

               if (var3.name.contains(TOOL_TAG) && BiConsumerImpl.й.tooltipContains(var1, OPEN_TOOL_STORAGE)) {
                  return var4;
               }

               if (var3.name.contains(ARMOR_TAG) && BiConsumerImpl.й.tooltipContains(var1, OPEN_ARMOR_STORAGE)) {
                  return var4;
               }

               if (var3.name.contains(RESOURCE_TAG) && BiConsumerImpl.й.tooltipContains(var1, OPEN_RESOURCE_STORAGE)) {
                  return var4;
               }
            }

            boolean var10 = var3.category == оТ.PLAYER_HEAD && AuctionHouseSniper.enchantmentsMatch(var3.itemStack, var1);
            if (var10) {
               return var4;
            }

            boolean var11 = var3.category == оТ.TOTEM_OF_UNDYING && BiConsumerImpl.й.attributesMatch(var3.itemStack, var1);
            if (var11) {
               return var4;
            }
         }
      }

      return -1;
   }

   static {
      Ь1 = "Продавать за: \u0001$\u0001";
   }
}
