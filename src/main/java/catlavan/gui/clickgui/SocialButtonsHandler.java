package catlavan.gui.clickgui;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BindSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.BiConsumerImpl;
import catlavan.util.ChatMessageUtil;
import catlavan.util.IntValuePredicate;
import catlavan.util.InventoryUtil;
import catlavan.util.McContextHolder;
import sg.ж诶;
import sg.о4;
import sg.оТ;
import sg.ск;
import sg.西ж;

public class SocialButtonsHandler extends Module implements McContextHolder {
   BindSetting field_Lsg;
   BindSetting pearlButton;
   西ж minecraft;
   static String PEARL_BUTTON_LABEL_RU = "Кнопка пёрла";
   static String PEARL_BUTTON_LABEL_EN = "Button Pearl";
   static String FRIEND_BUTTON_LABEL_RU = "Кнопка друга";
   static String FRIEND_BUTTON_LABEL_EN = "Add Friend";

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof IntValuePredicate) {
         IntValuePredicate var2 = (IntValuePredicate)var1;
         if (var2.value == this.field_Lsg.getKeyCode()) {
            InventoryUtil.useItem(оТ.ENDER_PEARL, false, о4.USE_ITEM, null, null);
         }

         if (var2.value == this.pearlButton.getKeyCode() && minecraft.pointedEntity instanceof ск) {
            Object var3 = minecraft.pointedEntity.getName().getString();
            if (BiConsumerImpl.й.contains((String)var3)) {
               BiConsumerImpl.й.remove((String)var3);
               ChatMessageUtil.sendPrefixedMessage(ж诶.RED + var3);
            } else {
               BiConsumerImpl.й.add((String)var3);
               ChatMessageUtil.sendPrefixedMessage(ж诶.GREEN + var3);
            }
         }
      }
   }

   public SocialButtonsHandler() {
      this.field_Lsg = new BindSetting(PEARL_BUTTON_LABEL_RU, 0, PEARL_BUTTON_LABEL_EN, null);
      this.pearlButton = new BindSetting(FRIEND_BUTTON_LABEL_RU, 0, FRIEND_BUTTON_LABEL_EN, null);
      this.addSettings(new AbstractModuleSetting[]{this.field_Lsg, this.pearlButton});
   }

   static {
      弟Щ = "\u0001Был убран из друзей \u0001";
      弟ж = "\u0001Добавлен в друзья \u0001";
   }
}
