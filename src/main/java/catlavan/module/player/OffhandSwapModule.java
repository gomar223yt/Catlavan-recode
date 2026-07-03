package catlavan.module.player;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BindSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.gui.hud.NotificationRenderer;
import catlavan.module.Module;
import catlavan.network.PacketData;
import catlavan.network.PlayerMovePacket;
import catlavan.util.IntValuePredicate;
import catlavan.util.McContextHolder;
import java.util.function.Predicate;
import org.lwjgl.glfw.GLFW;
import sg.88;
import sg._Ь;
import sg.Ас;
import sg.Д5;
import sg.ММ;
import sg.Я4;
import sg.жм;
import sg.иЛ;
import sg.м2;
import sg.мЕ;
import sg.мн;
import sg.оТ;
import sg.рЗ;
import sg.ф9;
import sg.фБ;
import sg.西ж;

public class OffhandSwapModule extends Module implements McContextHolder {
   ModeSetting swapModeOption;
   static String ITEMS_MODE_LABEL = "Предметы";
   ModeSetting handModeOption;
   static String HEAD_LABEL = "Голова";
   static 西ж mc;
   String wheelModeValue;
   int activeSlotIndex;
   мЕ[] slotItems;
   boolean swapPending;
   static String ITEMS_CATEGORY_LABEL = "Предметы";
   BindSetting swapKeyBind;
   boolean slotChanged;
   static String SWAP_MODE_RU_LABEL = "Мод свап";
   static String SWAP_MODE_EN_LABEL = "Swap mode";
   static String HAND_RU_LABEL = "Рука";
   static String HAND_MODE_OPTION3_LABEL;
   static String HAND_MODE_OPTION4_LABEL;
   static String MODE_RU_LABEL = "Режим";
   static String MODE_EN_LABEL = "Mode";
   static String ITEMS_RU_LABEL = "Предметы";
   static String HEAD_SWAP_RU_LABEL;
   static String HEAD_SWAP_EN_LABEL;
   static String BALL_AND_BALL_LABEL = "Свап головы";
   static String FIRST_ITEM_RU_LABEL = "Head swap";
   static String FIRST_ITEM_EN_LABEL = "Шар и Шар";
   static String SECOND_ITEM_BALL_LABEL;
   static String SECOND_ITEM_RU_LABEL;
   ModeSetting headSwapOption;
   static String SECOND_ITEM_EN_LABEL = "Первый предмет";
   static String SECOND_ITEM_BALL2_LABEL = "First item";
   static String TOTEM_LABEL = "Тотем";
   static String SECOND_ITEM_TOTEM_LABEL;
   static String SECOND_ITEM_HEAD_LABEL;
   static String SECOND_ITEM_SHIELD_LABEL;
   static String SECOND_ITEM_FIREWORK_LABEL;
   static String SECOND_ITEM_OPTION_LABEL;
   static String SECOND_ITEM_FOOD_LABEL;
   ModeSetting firstItemOption;
   static String SECOND_ITEM_RU2_LABEL = "Второй предмет";
   static String SECOND_ITEM_EN2_LABEL = "Second item";
   static String BALL_RU_LABEL = "Шар";
   static String SECOND_ITEM_BALL3_LABEL;
   static String SECOND_ITEM_FOOD2_LABEL;
   static String SECOND_ITEM_FOOD3_LABEL;
   static String SECOND_ITEM_FOOD4_LABEL;
   static String SECOND_ITEM_FOOD5_LABEL;
   static String SWAP_KEY_RU_LABEL;
   ModeSetting field_Lsg;
   static String SWAP_KEY_EN_LABEL = "Кнопка свапа";
   static String WHEEL_KEY_RU_LABEL = "Swap key";
   static String WHEEL_KEY_EN_LABEL = "Кнопка колеса";
   static String IGNORE_VANILLA_TOTEMS_RU_LABEL = "Wheel key";
   BindSetting wheelKeyBind;
   static String IGNORE_VANILLA_TOTEMS_EN_LABEL = "Игнорировать обычные тотемы";
   static String HOLYWORLD_BYPASS_RU_LABEL = "Ignore vanilla totems";
   BooleanSetting firstItemToggle;
   static String HOLYWORLD_BYPASS_EN_LABEL = "Обход HolyWorld";
   static String OFFHAND_HAND_LABEL = "HolyWorld bypass";
   BooleanSetting secondItemToggle;
   int swapDelayTicks;
   int pendingSwapSlot;
   int swapCooldown;
   boolean wheelKeyHeld;
   int pickItemSlot;
   boolean pickItemPending;
   static OffhandSwapModule INSTANCE;
   String itemsOptionValue;
   String ballAndHelmetModeValue;
   static String ITEMS_WHEEL_LABEL = "Предметы";
   String totemItemValue;
   String shieldItemValue;
   String fireworkItemValue;
   String goldenAppleItemValue;
   String playerHeadItemValue;
   String anyFoodModeValue;
   String ballAndHelmetModeValue2;
   String swappedToPrefix;
   static String ITEMS_OPTIONS_LABEL = "Предметы";
   String wheelCategoryLabel;
   static String WHEEL_ITEMS_LABEL = "Колесо";
   static String ITEMS_FIRST_LABEL = "Предметы";
   String alreadyInWheelMsg;
   String alreadyInWheelKey;
   static String ITEMS_SECOND_LABEL = "Предметы";
   static String OFFHAND_MODE_LABEL = "Рука";

   private boolean isOffhandMode() {
      return this.handModeOption.is(HEAD_LABEL);
   }

   private boolean isArmorHelmet(мЕ var1) {
      return var1 != null && !var1.isEmpty() && var1.getItem() instanceof _Ь && ((_Ь)var1.getItem()).getEquipmentSlot() == м2.HEAD;
   }

   private void swapWithFreeSlot(int var1, int var2) {
      int var3 = this.hotbarToInventorySlot(var2);
      if (var3 >= 0) {
         mc.playerController.windowClick(var1, 5, var3, ММ.SWAP, mc.player);
      } else {
         int var4 = this.findFreeHotbarSlot();
         if (var4 >= 0) {
            mc.playerController.windowClick(var1, var2, var4, ММ.SWAP, mc.player);
            mc.playerController.windowClick(var1, 5, var4, ММ.SWAP, mc.player);
            mc.playerController.windowClick(var1, var2, var4, ММ.SWAP, mc.player);
         }
      }
   }

   private int method8475(мЕ var1) {
      if (var1 == null || var1.isEmpty()) {
         return -1;
      } else {
         return !this.swapModeOption.is(wheelModeValue)
            ? this.findItemSlot(var1.getItem())
            : this.findSlotByPredicate(var1x -> areItemStacksMatching(var1x, var1));
      }
   }

   private int toContainerSlot(int var1) {
      return var1 < 9 ? var1 + 36 : var1;
   }

   public int getActiveSlotIndex() {
      return this.activeSlotIndex;
   }

   private boolean isItemAlreadyInSlot(мЕ var1, int var2) {
      for (int var3 = 0; var3 < this.slotItems.length; var3++) {
         if (var3 != var2) {
            мЕ var4 = this.slotItems[var3];
            if (areItemStacksMatching(var4, var1)) {
               return true;
            }
         }
      }

      return false;
   }

   private void trySwapCurrentItem() {
      int var1 = this.getPendingSwapSlot();
      if (var1 < 0) {
         this.swapPending = false;
      } else {
         this.doSwapToSlot(var1);
      }
   }

   private void handleKeyInputEvent(IntValuePredicate var1) {
      int var2 = var1.value;
      if (this.swapModeOption.is(ITEMS_CATEGORY_LABEL)) {
         if (mc.currentScreen != null) {
            return;
         }

         if (this.swapKeyBind.getKeyCode() != 0 && var2 == this.swapKeyBind.getKeyCode()) {
            this.swapPending = true;
         }
      }
   }

   public boolean consumeSlotChanged() {
      if (!this.slotChanged) {
         return false;
      } else {
         this.slotChanged = false;
         return true;
      }
   }

   public OffhandSwapModule() {
      this.handModeOption = new ModeSetting(SWAP_MODE_RU_LABEL, SWAP_MODE_EN_LABEL, HAND_RU_LABEL, HAND_MODE_OPTION3_LABEL, HAND_MODE_OPTION4_LABEL);
      this.swapModeOption = new ModeSetting(MODE_RU_LABEL, MODE_EN_LABEL, ITEMS_RU_LABEL, HEAD_SWAP_RU_LABEL, HEAD_SWAP_EN_LABEL);
      this.headSwapOption = new ModeSetting(BALL_AND_BALL_LABEL, FIRST_ITEM_RU_LABEL, FIRST_ITEM_EN_LABEL, SECOND_ITEM_BALL_LABEL, SECOND_ITEM_RU_LABEL)
         .setVisibility(this::isOffhandMode);
      this.firstItemOption = new ModeSetting(
            SECOND_ITEM_EN_LABEL,
            SECOND_ITEM_BALL2_LABEL,
            TOTEM_LABEL,
            SECOND_ITEM_TOTEM_LABEL,
            SECOND_ITEM_HEAD_LABEL,
            SECOND_ITEM_SHIELD_LABEL,
            SECOND_ITEM_FIREWORK_LABEL,
            SECOND_ITEM_OPTION_LABEL,
            SECOND_ITEM_FOOD_LABEL
         )
         .setVisibility(() -> this.swapModeOption.is(ITEMS_WHEEL_LABEL) && this.isHolyWorldBypass());
      this.field_Lsg = new ModeSetting(
            SECOND_ITEM_RU2_LABEL,
            SECOND_ITEM_EN2_LABEL,
            BALL_RU_LABEL,
            SECOND_ITEM_BALL3_LABEL,
            SECOND_ITEM_FOOD2_LABEL,
            SECOND_ITEM_FOOD3_LABEL,
            SECOND_ITEM_FOOD4_LABEL,
            SECOND_ITEM_FOOD5_LABEL,
            SWAP_KEY_RU_LABEL
         )
         .setVisibility(() -> this.swapModeOption.is(ITEMS_SECOND_LABEL) && this.isHolyWorldBypass());
      this.swapKeyBind = new BindSetting(SWAP_KEY_EN_LABEL, 0, WHEEL_KEY_RU_LABEL, null).withSupplier(() -> this.swapModeOption.is(ITEMS_FIRST_LABEL));
      this.wheelKeyBind = new BindSetting(WHEEL_KEY_EN_LABEL, 0, IGNORE_VANILLA_TOTEMS_RU_LABEL, null)
         .withSupplier(() -> this.swapModeOption.is(WHEEL_ITEMS_LABEL));
      this.firstItemToggle = new BooleanSetting(IGNORE_VANILLA_TOTEMS_EN_LABEL, true, HOLYWORLD_BYPASS_RU_LABEL)
         .setSupplier(() -> this.swapModeOption.is(ITEMS_MODE_LABEL) && this.isHolyWorldBypass());
      this.secondItemToggle = new BooleanSetting(HOLYWORLD_BYPASS_EN_LABEL, true, OFFHAND_HAND_LABEL);
      this.swapPending = false;
      this.swapDelayTicks = 0;
      this.pendingSwapSlot = -1;
      this.swapCooldown = 0;
      this.wheelKeyHeld = false;
      this.pickItemSlot = -1;
      this.pickItemPending = false;
      this.slotChanged = false;
      this.activeSlotIndex = -1;
      this.slotItems = new мЕ[3];
      INSTANCE = this;
      this.addSettings(
         new AbstractModuleSetting[]{
            this.handModeOption,
            this.swapModeOption,
            this.headSwapOption,
            this.firstItemOption,
            this.field_Lsg,
            this.swapKeyBind,
            this.wheelKeyBind,
            this.firstItemToggle,
            this.secondItemToggle
         }
      );
   }

   private int findItemSlot(ф9 var1) {
      boolean var2 = this.firstItemToggle.getValue() && this.swapModeOption.is(itemsOptionValue) && this.isHolyWorldBypass();
      if (var1 == оТ.TOTEM_OF_UNDYING && var2) {
         return this.findSlotByPredicate(var0 -> var0.getItem() == оТ.TOTEM_OF_UNDYING && var0.isEnchanted());
      } else {
         return var1 == null ? this.getSwapCooldown() : this.findSlotByPredicate(var1x -> var1x.getItem() == var1);
      }
   }

   private int getSwapDelayTicks() {
      мЕ var1 = this.getCurrentHandItem();
      return this.headSwapOption.is(ballAndHelmetModeValue) && this.isPlayerHead(var1)
         ? this.findSlotByPredicate(this::isArmorHelmet)
         : this.findSlotByPredicate(this::isPlayerHead);
   }

   private int hotbarToInventorySlot(int var1) {
      return var1 >= 36 && var1 <= 44 ? var1 - 36 : -1;
   }

   private int getSwapCooldown() {
      if (mc.player == null) {
         return -1;
      } else {
         int var1 = -1;
         int var2 = 0;

         for (int var3 = 0; var3 < 36; var3++) {
            мЕ var4 = mc.player.inventory.getStackInSlot(var3);
            if (!var4.isEmpty() && this.isFood(var4) && var4.getCount() > var2) {
               var1 = var3;
               var2 = var4.getCount();
            }
         }

         return var1 == -1 ? -1 : this.toContainerSlot(var1);
      }
   }

   private ф9 getItemByName(String var1) {
      if (var1.equals(totemItemValue)) {
         return оТ.TOTEM_OF_UNDYING;
      } else if (var1.equals(shieldItemValue)) {
         return оТ.SHIELD;
      } else if (var1.equals(fireworkItemValue)) {
         return оТ.FIREWORK_ROCKET;
      } else if (var1.equals(goldenAppleItemValue)) {
         return оТ.GOLDEN_APPLE;
      } else if (var1.equals(playerHeadItemValue)) {
         return оТ.PLAYER_HEAD;
      } else {
         return var1.equals(anyFoodModeValue) ? null : оТ.AIR;
      }
   }

   public static boolean areItemStacksMatching(мЕ var0, мЕ var1) {
      if (var0 == null || var1 == null || var0.isEmpty() || var1.isEmpty()) {
         return false;
      } else {
         return !мЕ.areItemStacksEqual(var0, var1) ? false : var0.getDisplayName().getString().equals(var1.getDisplayName().getString());
      }
   }

   private boolean isValidForSwap(мЕ var1) {
      return !this.isOffhandMode() || this.isHeadOrHelmet(var1);
   }

   public мЕ getWheelSlotItem(int var1) {
      if (this.isKeyPressed(var1) && mc.player != null) {
         мЕ var2 = this.slotItems[var1];
         if (var2 != null && !var2.isEmpty()) {
            return this.method8111(var2) ? var2 : мЕ.EMPTY;
         } else {
            return мЕ.EMPTY;
         }
      } else {
         return мЕ.EMPTY;
      }
   }

   private мЕ getInventorySlotItem(int var1) {
      return mc.player != null && this.isSlotIndexValid(var1) ? mc.player.inventory.getStackInSlot(this.inventoryToContainerIndex(var1)) : мЕ.EMPTY;
   }

   private int inventoryToContainerIndex(int var1) {
      return var1 >= 36 && var1 <= 44 ? var1 - 36 : var1;
   }

   private boolean method4937(int var1) {
      if (var1 == 0) {
         return false;
      } else if (var1 > 0) {
         return Я4.isKeyDown(mc.getMainWindow().getHandle(), var1);
      } else {
         int var2 = var1 + 100;
         return var2 >= 0 && var2 <= 7 ? GLFW.glfwGetMouseButton(mc.getMainWindow().getHandle(), var2) == 1 : false;
      }
   }

   private boolean isSlotIndexValid(int var1) {
      return var1 >= 9 && var1 <= 44;
   }

   public void clearWheelSlot(int var1) {
      if (!this.isKeyPressed(var1)) {
         this.activeSlotIndex = -1;
      } else {
         if (this.activeSlotIndex != var1) {
            this.activeSlotIndex = var1;
            this.slotChanged = true;
         }
      }
   }

   private boolean isPlayerHead(мЕ var1) {
      return var1 != null && !var1.isEmpty() && var1.getItem() == оТ.PLAYER_HEAD;
   }

   private boolean isHeadOrHelmet(мЕ var1) {
      return this.isPlayerHead(var1) ? true : this.headSwapOption.is(ballAndHelmetModeValue2) && this.isArmorHelmet(var1);
   }

   private int findSlotByPredicate(Predicate var1) {
      if (mc.player == null) {
         return -1;
      } else {
         for (int var2 = 0; var2 < 36; var2++) {
            мЕ var3 = mc.player.inventory.getStackInSlot(var2);
            if (var1.test(var3)) {
               return this.toContainerSlot(var2);
            }
         }

         return -1;
      }
   }

   private void handleMovementInput(PlayerMovePacket var1) {
      if (this.swapCooldown > 0) {
         var1.setYaw(0.0F);
         var1.setPitch(0.0F);
         var1.setSprinting(false);
         var1.setOnGround(false);
      }
   }

   public boolean consumePickItemPending() {
      if (!this.pickItemPending) {
         return false;
      } else {
         this.pickItemPending = false;
         this.pickItemSlot = -1;
         return true;
      }
   }

   private void handleWheelKey() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
      //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:282)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:292)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield catlavan/module/player/OffhandSwapModule.wheelKeyBind Lcatlavan/config/BindSetting;
      // 04: invokevirtual catlavan/config/BindSetting.getKeyCode ()I
      // 07: istore 1
      // 08: aload 0
      // 09: iload 1
      // 0a: invokevirtual catlavan/module/player/OffhandSwapModule.method4937 (I)Z
      // 0d: istore 2
      // 0e: iload 2
      // 0f: ifeq 41
      // 12: aload 0
      // 13: getfield catlavan/module/player/OffhandSwapModule.wheelKeyHeld Z
      // 16: ifne 41
      // 19: aload 0
      // 1a: invokevirtual catlavan/module/player/OffhandSwapModule.canOpenWheelGui ()Z
      // 1d: ifeq 41
      // 20: aload 0
      // 21: bipush 1
      // 22: putfield catlavan/module/player/OffhandSwapModule.swapPending Z
      // 25: getstatic catlavan/module/player/OffhandSwapModule.mc Lsg/西ж;
      // 28: getfield sg/西ж.currentScreen Lsg/мн;
      // 2b: instanceof sg/88
      // 2e: ifne 8a
      // 31: getstatic catlavan/module/player/OffhandSwapModule.mc Lsg/西ж;
      // 34: new sg/88
      // 37: dup
      // 38: invokespecial sg/88.<init> ()V
      // 3b: invokevirtual sg/西ж.displayGuiScreen (Lsg/мн;)V
      // 3e: goto 8a
      // 41: iload 2
      // 42: ifne 8a
      // 45: aload 0
      // 46: getfield catlavan/module/player/OffhandSwapModule.wheelKeyHeld Z
      // 49: ifeq 8a
      // 4c: getstatic catlavan/module/player/OffhandSwapModule.mc Lsg/西ж;
      // 4f: getfield sg/西ж.currentScreen Lsg/мн;
      // 52: astore 4
      // 54: aload 4
      // 56: instanceof sg/88
      // 59: ifeq 8a
      // 5c: aload 4
      // 5e: checkcast sg/88
      // 61: astore 3
      // 62: aload 3
      // 63: invokevirtual sg/88.IС ()I
      // 66: istore 4
      // 68: iload 4
      // 6a: iflt 83
      // 6d: aload 0
      // 6e: iload 4
      // 70: invokevirtual catlavan/module/player/OffhandSwapModule.getWheelSlotItem (I)Lsg/мЕ;
      // 73: astore 5
      // 75: aload 5
      // 77: invokevirtual sg/мЕ.isEmpty ()Z
      // 7a: ifne 83
      // 7d: aload 0
      // 7e: iload 4
      // 80: invokevirtual catlavan/module/player/OffhandSwapModule.clearWheelSlot (I)V
      // 83: getstatic catlavan/module/player/OffhandSwapModule.mc Lsg/西ж;
      // 86: aconst_null
      // 87: invokevirtual sg/西ж.displayGuiScreen (Lsg/мн;)V
      // 8a: aload 0
      // 8b: iload 2
      // 8c: putfield catlavan/module/player/OffhandSwapModule.wheelKeyHeld Z
      // 8f: return
   }

   public void setActiveSlot(int var1) {
      if (this.isKeyPressed(var1)) {
         this.slotItems[var1] = null;
         if (this.activeSlotIndex == var1) {
            this.activeSlotIndex = -1;
         }
      }
   }

   private void sendSwapActionBar(мЕ var1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
      //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:174)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //
      // Bytecode:
      // 00: getstatic catlavan/module/player/OffhandSwapModule.mc Lsg/西ж;
      // 03: getfield sg/西ж.player Lsg/п7;
      // 06: ifnull 20
      // 09: getstatic catlavan/module/player/OffhandSwapModule.mc Lsg/西ж;
      // 0c: getfield sg/西ж.player Lsg/п7;
      // 0f: invokevirtual sg/п7.isAlive ()Z
      // 12: ifeq 20
      // 15: aload 1
      // 16: ifnull 20
      // 19: aload 1
      // 1a: invokevirtual sg/мЕ.isEmpty ()Z
      // 1d: ifeq 21
      // 20: return
      // 21: new sg/аЖ
      // 24: dup
      // 25: getstatic catlavan/module/player/OffhandSwapModule.swappedToPrefix Ljava/lang/String;
      // 28: invokespecial sg/аЖ.<init> (Ljava/lang/String;)V
      // 2b: getstatic sg/ж诶.GRAY Lsg/ж诶;
      // 2e: invokevirtual sg/аЖ.mergeStyle (Lsg/ж诶;)Lsg/рЗ;
      // 31: aload 1
      // 32: invokevirtual sg/мЕ.getDisplayName ()Lsg/щЖ;
      // 35: invokeinterface sg/щЖ.deepCopy ()Lsg/рЗ; 1
      // 3a: getstatic sg/ж诶.WHITE Lsg/ж诶;
      // 3d: invokeinterface sg/рЗ.mergeStyle (Lsg/ж诶;)Lsg/рЗ; 2
      // 42: invokeinterface sg/рЗ.append (Lsg/щЖ;)Lsg/рЗ; 2
      // 47: astore 2
      // 48: aload 1
      // 49: aload 2
      // 4a: invokestatic catlavan/gui/hud/NotificationRenderer.pushComponentNotification (Lsg/мЕ;Lsg/щЖ;)V
      // 4d: return
   }

   private void tickSwapLogic() {
      if (this.swapCooldown > 0) {
         this.swapCooldown--;
      }

      if (this.swapDelayTicks == 1 && this.pendingSwapSlot != -1) {
         мЕ var4 = this.getInventorySlotItem(this.pendingSwapSlot);
         this.performSlotSwap(this.pendingSwapSlot);
         this.swapDelayTicks = 0;
         this.pendingSwapSlot = -1;
         this.swapPending = false;
         this.sendSwapActionBar(var4);
      } else if (this.swapDelayTicks <= 0) {
         if (this.swapModeOption.is(ITEMS_OPTIONS_LABEL)) {
            if (this.swapPending) {
               this.trySwapCurrentItem();
            }
         } else if (this.swapModeOption.is(wheelCategoryLabel)) {
            this.handleWheelKey();
            if (this.activeSlotIndex >= 0) {
               мЕ var1 = this.getWheelSlotItem(this.activeSlotIndex);
               boolean var2 = var1.isEmpty();
               boolean var3 = !var2 && !areItemStacksMatching(this.getCurrentHandItem(), var1);
               if (!this.slotChanged && (var2 || var3)) {
                  this.activeSlotIndex = -1;
               }
            }

            if (this.consumeSlotChanged() && this.swapPending) {
               this.executeSwap();
            }
         }
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof IntValuePredicate) {
         IntValuePredicate var2 = (IntValuePredicate)var1;
         this.handleKeyInputEvent(var2);
      } else if (var1 instanceof жм) {
         this.tickSwapLogic();
      } else if (var1 instanceof PlayerMovePacket) {
         PlayerMovePacket var3 = (PlayerMovePacket)var1;
         this.handleMovementInput(var3);
      } else if (var1 instanceof PacketData) {
         PacketData var4 = (PacketData)var1;
         this.handleContainerClickEvent(var4);
      }
   }

   @Override
   protected void onDisable() {
      this.swapPending = false;
      this.swapDelayTicks = 0;
      this.pendingSwapSlot = -1;
      this.swapCooldown = 0;
      this.wheelKeyHeld = false;
      super.onDisable();
   }

   private мЕ getCurrentHandItem() {
      if (mc.player == null) {
         return мЕ.EMPTY;
      } else {
         return this.isOffhandMode() ? mc.player.getItemStackFromSlot(м2.HEAD) : mc.player.getHeldItemOffhand();
      }
   }

   private boolean method8111(мЕ var1) {
      if (mc.player != null && !var1.isEmpty()) {
         if (areItemStacksMatching(mc.player.getHeldItemOffhand(), var1)) {
            return true;
         } else if (areItemStacksMatching(mc.player.getItemStackFromSlot(м2.HEAD), var1)) {
            return true;
         } else {
            for (int var2 = 0; var2 < 36; var2++) {
               мЕ var3 = mc.player.inventory.getStackInSlot(var2);
               if (areItemStacksMatching(var3, var1)) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   public static OffhandSwapModule getInstance() {
      return INSTANCE;
   }

   private void executeSwap() {
      мЕ var1 = this.method8538();
      мЕ var2 = this.getCurrentHandItem();
      if (!var1.isEmpty() && !areItemStacksMatching(var2, var1) && (!this.isOffhandMode() || this.isHeadOrHelmet(var1))) {
         int var3 = this.method8475(var1);
         if (var3 < 0) {
            this.swapPending = false;
         } else {
            this.doSwapToSlot(var3);
         }
      } else {
         this.swapPending = false;
      }
   }

   private boolean canOpenWheelGui() {
      return this.isOffhandMode()
         ? mc.currentScreen == null || mc.currentScreen instanceof 88
         : mc.currentScreen == null || mc.currentScreen instanceof 88 || mc.currentScreen instanceof фБ;
   }

   public void startPickItem(int var1) {
      if (mc.player != null && this.isKeyPressed(var1)) {
         this.pickItemSlot = var1;
         this.pickItemPending = true;
         mc.displayGuiScreen(new Д5(mc.player));
      }
   }

   private мЕ method8538() {
      return this.activeSlotIndex >= 0 && mc.player != null ? this.getWheelSlotItem(this.activeSlotIndex) : мЕ.EMPTY;
   }

   private boolean isKeyPressed(int var1) {
      return var1 >= 0 && var1 < this.slotItems.length;
   }

   private boolean isFood(мЕ var1) {
      return var1 != null && !var1.isEmpty() && var1.getItem().isFood();
   }

   private int findFreeHotbarSlot() {
      if (mc.player == null) {
         return -1;
      } else {
         for (int var1 = 0; var1 < 9; var1++) {
            if (mc.player.inventory.getStackInSlot(var1).isEmpty()) {
               return var1;
            }
         }

         return mc.player.inventory.currentItem;
      }
   }

   private void handleContainerClickEvent(PacketData var1) {
      if (this.pickItemSlot >= 0) {
         if (mc.player != null && mc.player.openContainer != null) {
            boolean var2 = var1.й == ММ.PICKUP && (var1.йк == 0 || var1.йк == 1) || var1.й == ММ.QUICK_MOVE;
            if (var2) {
               var1.setCancelled(true);
               иЛ var3 = mc.player.openContainer.getSlot(var1.йд);
               if (var3 != null) {
                  мЕ var4 = var3.getStack();
                  if (!var4.isEmpty() && this.isKeyPressed(this.pickItemSlot)) {
                     if (this.isItemAlreadyInSlot(var4, this.pickItemSlot)) {
                        NotificationRenderer.pushModuleNotification(alreadyInWheelMsg, 1800, false, alreadyInWheelKey);
                     } else {
                        this.slotItems[this.pickItemSlot] = var4.copy();
                        if (mc.player != null
                           && (
                              areItemStacksMatching(mc.player.getHeldItemOffhand(), var4)
                                 || areItemStacksMatching(mc.player.getItemStackFromSlot(м2.HEAD), var4)
                           )) {
                           this.activeSlotIndex = this.pickItemSlot;
                           this.slotChanged = false;
                        }
                     }
                  }

                  this.pickItemSlot = -1;
                  if (mc.currentScreen instanceof Д5) {
                     mc.displayGuiScreen(null);
                  }
               }
            }
         }
      }
   }

   private void performSlotSwap(int var1) {
      if (mc.player != null && mc.playerController != null && this.isValidForSwap(this.getInventorySlotItem(var1))) {
         int var2 = mc.player.openContainer.windowId;
         if (this.isHolyWorldBypass()) {
            mc.playerController.windowClick(var2, var1, 40, ММ.SWAP, mc.player);
         } else {
            this.swapWithFreeSlot(var2, var1);
         }

         mc.player.connection.sendPacket(new Ас(var2));
      }
   }

   public boolean isSlotChangedNotified() {
      return this.slotChanged;
   }

   private boolean isHolyWorldBypass() {
      return this.handModeOption.is(OFFHAND_MODE_LABEL);
   }

   private int getPendingSwapSlot() {
      if (this.isOffhandMode()) {
         return this.getSwapDelayTicks();
      } else {
         мЕ var1 = this.getCurrentHandItem();
         ф9 var2 = var1.getItem();
         ф9 var3 = this.getItemByName(this.firstItemOption.getValue());
         ф9 var4 = this.getItemByName(this.field_Lsg.getValue());
         if (var1.isEmpty()) {
            int var6 = this.findItemSlot(var3);
            return var6 >= 0 ? var6 : this.findItemSlot(var4);
         } else if ((var3 == null || var2 != var3) && (var3 != null || !this.isFood(var1))) {
            if ((var4 == null || var2 != var4) && (var4 != null || !this.isFood(var1))) {
               int var5 = this.findItemSlot(var3);
               return var5 >= 0 ? var5 : this.findItemSlot(var4);
            } else {
               return this.findItemSlot(var3);
            }
         } else {
            return this.findItemSlot(var4);
         }
      }
   }

   private void doSwapToSlot(int var1) {
      мЕ var2 = this.getInventorySlotItem(var1);
      if (!this.isValidForSwap(var2)) {
         this.swapPending = false;
      } else {
         if (this.secondItemToggle.getValue()) {
            this.swapCooldown = 2;
            this.swapDelayTicks = 1;
            this.pendingSwapSlot = var1;
         } else {
            this.performSlotSwap(var1);
            this.swapPending = false;
            this.sendSwapActionBar(var2);
         }
      }
   }

   static {
      КЭ = 0;
      Кг = 0;
      КI = 0;
      Кн = 0;
   }
}
