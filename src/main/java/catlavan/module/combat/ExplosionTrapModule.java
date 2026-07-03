package catlavan.module.combat;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BindSetting;
import catlavan.config.BooleanSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PacketEntry;
import catlavan.util.IntValuePredicate;
import catlavan.util.McContextHolder;
import catlavan.util.Timer;
import sg.Вя;
import sg.ЕБ;
import sg.ММ;
import sg.жм;
import sg.оТ;
import sg.уш;
import sg.ф;
import sg.ф9;
import sg.ъй;
import sg.西ж;

public class ExplosionTrapModule extends Module implements McContextHolder {
   boolean pendingSwapBack;
   int swappedFromSlot;
   西ж mc;
   ф9 itemType;
   int savedHotbarSlot;
   String explosionTrapRuName;
   String field_String;
   static BindSetting explosionTrapButton;
   String farewellRumbleRuName;
   String farewellRumbleEnName;
   static BindSetting farewellRumbleButton;
   String snowRuName;
   String snowEnName;
   static BindSetting snowButton;
   String stunRuName;
   String stunEnName;
   static BindSetting stunButton;
   String explosiveStuffRuName;
   String explosiveStuffEnName;
   static BindSetting explosiveStuffButton;
   String trapRuName;
   String trapEnName;
   static BindSetting field_Lsg;
   String itemTimerLabel;
   String itemTimerEnName;
   static BooleanSetting itemTimerOption;
   Timer field_Lsg2;
   String explosionTrapActionName;
   String farewellRumbleActionName;
   String field_String2;
   String stunActionName;
   String snowActionName;
   String explosiveStuffActionName;
   long swapDuration;
   static String explosionSoundId = "entity.generic.explode";
   String trapActionName;

   public static void swapBack() {
      if (pendingSwapBack && swappedFromSlot != -1) {
         if (mc.player.inventory.getStackInSlot(mc.player.inventory.currentItem).getItem() == itemType) {
            mc.player.connection.sendPacket(new ъй(ф.MAIN_HAND));
            mc.playerController.windowClick(0, swappedFromSlot, mc.player.inventory.currentItem, ММ.SWAP, mc.player);
            pendingSwapBack = false;
            swappedFromSlot = -1;
         }
      } else {
         if (mc.player.inventory.getStackInSlot(mc.player.inventory.currentItem).getItem() == itemType) {
            mc.player.connection.sendPacket(new ъй(ф.MAIN_HAND));
            mc.player.swingArm(ф.MAIN_HAND);
         }

         mc.player.inventory.currentItem = savedHotbarSlot;
         savedHotbarSlot = -1;
      }
   }

   public static void initStatic() {
      explosionTrapButton = new BindSetting(explosionTrapRuName, 0, field_String, оТ.PRISMARINE_SHARD);
      farewellRumbleButton = new BindSetting(farewellRumbleRuName, 0, farewellRumbleEnName, оТ.FIREWORK_STAR);
      snowButton = new BindSetting(snowRuName, 0, snowEnName, оТ.SNOWBALL);
      stunButton = new BindSetting(stunRuName, 0, stunEnName, оТ.NETHER_STAR);
      explosiveStuffButton = new BindSetting(explosiveStuffRuName, 0, explosiveStuffEnName, оТ.FIRE_CHARGE);
      field_Lsg = new BindSetting(trapRuName, 0, trapEnName, оТ.POPPED_CHORUS_FRUIT);
      itemTimerOption = new BooleanSetting(itemTimerLabel, true, itemTimerEnName);
      field_Lsg2 = new Timer();
      savedHotbarSlot = -1;
   }

   @Override
   public void onEnable() {
      super.onEnable();
   }

   public ExplosionTrapModule() {
      this.addSettings(
         new AbstractModuleSetting[]{explosionTrapButton, farewellRumbleButton, snowButton, stunButton, explosiveStuffButton, field_Lsg, itemTimerOption}
      );
   }

   public static void swapToItem(ф9 var0, String var1) {
      if (savedHotbarSlot == -1) {
         boolean var2 = false;

         for (int var3 = 0; var3 < 9; var3++) {
            if (mc.player.inventory.getStackInSlot(var3).getItem() == var0) {
               savedHotbarSlot = mc.player.inventory.currentItem;
               itemType = mc.player.inventory.getStackInSlot(var3).getItem();
               mc.player.inventory.currentItem = var3;
               var2 = true;
               field_Lsg2.reset();
               break;
            }
         }

         if (!var2) {
            for (int var4 = 0; var4 < 36; var4++) {
               if (mc.player.inventory.getStackInSlot(var4).getItem() == var0) {
                  mc.playerController.windowClick(0, var4, mc.player.inventory.currentItem, ММ.SWAP, mc.player);
                  pendingSwapBack = true;
                  swappedFromSlot = var4;
                  field_Lsg2.reset();
                  break;
               }
            }
         }
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof IntValuePredicate) {
         IntValuePredicate var2 = (IntValuePredicate)var1;
         if (var2.value == explosionTrapButton.getKeyCode()) {
            swapToItem(оТ.PRISMARINE_SHARD, explosionTrapActionName);
         }

         if (var2.value == farewellRumbleButton.getKeyCode()) {
            swapToItem(оТ.FIREWORK_STAR, farewellRumbleActionName);
         }

         if (var2.value == stunButton.getKeyCode()) {
            swapToItem(оТ.NETHER_STAR, field_String2);
         }

         if (var2.value == snowButton.getKeyCode()) {
            swapToItem(оТ.SNOWBALL, stunActionName);
         }

         if (var2.value == explosiveStuffButton.getKeyCode()) {
            swapToItem(оТ.FIRE_CHARGE, snowActionName);
         }

         if (var2.value == field_Lsg.getKeyCode()) {
            swapToItem(оТ.POPPED_CHORUS_FRUIT, explosiveStuffActionName);
         }
      }

      if (var1 instanceof жм && (savedHotbarSlot != -1 || pendingSwapBack)) {
         if (!field_Lsg2.hasElapsed(swapDuration)) {
            return;
         }

         swapBack();
      }

      if (var1 instanceof PacketEntry) {
         PacketEntry var7 = (PacketEntry)var1;
         if (itemTimerOption.getValue()) {
            Вя var4 = var7.getPacket();
            if (var4 instanceof ЕБ) {
               ЕБ var3 = (ЕБ)var4;
               float var8 = (float)((ЕБ)var7.getPacket()).getX();
               float var5 = (float)((ЕБ)var7.getPacket()).getY();
               float var6 = (float)((ЕБ)var7.getPacket()).getZ();
               if (var3.getSound().getName().getPath().equals(explosionSoundId)) {
                  ItemTimerModule.activeTimers.add(new уш(10000, var8, var5, var6, trapActionName, оТ.POPPED_CHORUS_FRUIT));
               }
            }
         }
      }
   }
}
