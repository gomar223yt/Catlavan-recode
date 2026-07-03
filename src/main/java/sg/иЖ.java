package sg;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;

public class иЖ implements Comparable {
   String keyDescription;
   ЭП keyCode;
   ЭП keyCodeDefault;
   String keyCategory;
   static Map KEYBIND_ARRAY;
   static Map HASH;
   static Set KEYBIND_SET;
   Map CATEGORY_ORDER;
   boolean pressed;
   int pressTime;

   public иЖ(String var1, 必я var2, int var3, String var4) {
      this.keyDescription = var1;
      this.keyCode = var2.getOrMakeInput(var3);
      this.keyCodeDefault = this.keyCode;
      this.keyCategory = var4;
      KEYBIND_ARRAY.put(var1, this);
      HASH.put(this.keyCode, this);
      KEYBIND_SET.add(var4);
   }

   public int compareTo(иЖ var1) {
      return this.keyCategory.equals(var1.keyCategory)
         ? Х6.format(this.keyDescription).compareTo(Х6.format(var1.keyDescription))
         : ((Integer)CATEGORY_ORDER.get(this.keyCategory)).compareTo((Integer)CATEGORY_ORDER.get(var1.keyCategory));
   }

   public boolean isDefault() {
      return this.keyCode.equals(this.keyCodeDefault);
   }

   public иЖ(String var1, int var2, String var3) {
      this(var1, 必я.KEYSYM, var2, var3);
   }

   public boolean matchesMouseKey(int var1) {
      return this.keyCode.getType() == 必я.MOUSE && this.keyCode.getKeyCode() == var1;
   }

   public static void setKeyBindState(ЭП var0, boolean var1) {
      иЖ var2 = (иЖ)HASH.get(var0);
      if (var2 != null) {
         var2.setPressed(var1);
      }
   }

   public String getKeyCategory() {
      return this.keyCategory;
   }

   public static void resetKeyBindingArrayAndHash() {
      HASH.clear();

      for (иЖ var1 : KEYBIND_ARRAY.values()) {
         HASH.put(var1.keyCode, var1);
      }
   }

   public static void вЖ() {
      KEYBIND_ARRAY = Maps.newHashMap();
      HASH = Maps.newHashMap();
      KEYBIND_SET = Sets.newHashSet();
      CATEGORY_ORDER = (Map)诶У.make(Maps.newHashMap(), var0 -> {
         var0.put("key.categories.movement", 1);
         var0.put("key.categories.gameplay", 2);
         var0.put("key.categories.inventory", 3);
         var0.put("key.categories.creative", 4);
         var0.put("key.categories.multiplayer", 5);
         var0.put("key.categories.ui", 6);
         var0.put("key.categories.misc", 7);
      });
   }

   public ЭП getDefault() {
      return this.keyCodeDefault;
   }

   public static void unPressAllKeys() {
      for (иЖ var1 : KEYBIND_ARRAY.values()) {
         var1.unpressKey();
      }
   }

   public void setPressed(boolean var1) {
      this.pressed = var1;
   }

   private void unpressKey() {
      this.pressTime = 0;
      this.setPressed(false);
   }

   public void bind(ЭП var1) {
      this.keyCode = var1;
   }

   public boolean matchesKey(int var1, int var2) {
      return var1 == Я4.INPUT_INVALID.getKeyCode()
         ? this.keyCode.getType() == 必я.SCANCODE && this.keyCode.getKeyCode() == var2
         : this.keyCode.getType() == 必я.KEYSYM && this.keyCode.getKeyCode() == var1;
   }

   public boolean isInvalid() {
      return this.keyCode.equals(Я4.INPUT_INVALID);
   }

   public static void updateKeyBindState() {
      for (иЖ var1 : KEYBIND_ARRAY.values()) {
         if (var1.keyCode.getType() == 必я.KEYSYM && var1.keyCode.getKeyCode() != Я4.INPUT_INVALID.getKeyCode()) {
            var1.setPressed(Я4.isKeyDown(西ж.getInstance().getMainWindow().getHandle(), var1.keyCode.getKeyCode()));
         }
      }
   }

   public static void onTick(ЭП var0) {
      иЖ var1 = (иЖ)HASH.get(var0);
      if (var1 != null) {
         var1.pressTime++;
      }
   }

   public boolean conflicts(иЖ var1) {
      return this.keyCode.equals(var1.keyCode);
   }

   public String getKeyDescription() {
      return this.keyDescription;
   }

   public static Supplier getDisplayString(String var0) {
      иЖ var1 = (иЖ)KEYBIND_ARRAY.get(var0);
      return var1 == null ? () -> new йа(var0) : var1::func_238171_j_;
   }

   public String getTranslationKey() {
      return this.keyCode.getTranslationKey();
   }

   public щЖ func_238171_j_() {
      return this.keyCode.func_237520_d_();
   }

   public boolean isKeyDown() {
      return this.pressed;
   }

   public boolean isPressed() {
      if (this.pressTime == 0) {
         return false;
      } else {
         this.pressTime--;
         return true;
      }
   }
}
