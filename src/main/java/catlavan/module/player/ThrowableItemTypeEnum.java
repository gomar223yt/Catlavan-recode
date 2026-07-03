package catlavan.module.player;

import catlavan.module.combat.ItemTimerModule2;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.function.Supplier;
import sg.мЕ;
import sg.оТ;
import sg.ф9;

public enum ThrowableItemTypeEnum implements Constable, Comparable {
   private ThrowableItemTypeEnum(ф9 var3, Supplier var4, Supplier var5) {
      this.к = var3;
      this.к = var4;
      this.ф = var5;
   }

   public static ThrowableItemTypeEnum method874(мЕ var0) {
      ф9 var1 = var0.getItem();
      return Arrays.stream(values()).filter(var1x -> var1x.к == var1).findFirst().orElse(null);
   }

   public ф9 getItem() {
      return this.к;
   }

   public static void init() {
      GOLDEN_APPLE = new ThrowableItemTypeEnum(
         оТ.GOLDEN_APPLE, () -> ItemTimerModule2.itemTypeConfig.isCheckedByIndex(0), () -> ItemTimerModule2.gAppleSetting.get().floatValue()
      );
      ENDER_PEARL = new ThrowableItemTypeEnum(
         оТ.ENDER_PEARL, () -> ItemTimerModule2.itemTypeConfig.isCheckedByIndex(1), () -> ItemTimerModule2.pearlSetting.get().floatValue()
      );
      ENCHANTED_GOLDEN_APPLE = new ThrowableItemTypeEnum(
         оТ.ENCHANTED_GOLDEN_APPLE, () -> ItemTimerModule2.itemTypeConfig.isCheckedByIndex(2), () -> ItemTimerModule2.enchAppleSetting.get().floatValue()
      );
      CHORUS_FRUIT = new ThrowableItemTypeEnum(
         оТ.CHORUS_FRUIT, () -> ItemTimerModule2.itemTypeConfig.isCheckedByIndex(3), () -> ItemTimerModule2.chorusSetting.get().floatValue()
      );
      $VALUES = $values();
   }

   static {
      GOLDEN_APPLE = new ThrowableItemTypeEnum(null, null, null);
      ENDER_PEARL = new ThrowableItemTypeEnum(null, null, null);
      ENCHANTED_GOLDEN_APPLE = new ThrowableItemTypeEnum(null, null, null);
      CHORUS_FRUIT = new ThrowableItemTypeEnum(null, null, null);
      $VALUES = new ThrowableItemTypeEnum[]{GOLDEN_APPLE, ENDER_PEARL, ENCHANTED_GOLDEN_APPLE, CHORUS_FRUIT};
   }
}
