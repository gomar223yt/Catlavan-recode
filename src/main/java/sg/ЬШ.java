package sg;

import java.util.function.Function;

public abstract class ЬШ implements Function {
   String backgroundTexture = "items.png";
   boolean hasScrollbar = true;
   щЖ groupName;
   мЕ icon;
   int index;
   String tabPath;
   String tabLabel;
   3Ы[] enchantmentTypes;
   boolean drawTitle = true;
   ЬШ[] GROUPS;
   ЬШ BUILDING_BLOCKS;
   ЬШ DECORATIONS;
   ЬШ REDSTONE;
   ЬШ TRANSPORTATION;
   ЬШ MISC;
   ЬШ SEARCH;
   ЬШ FOOD;
   ЬШ TOOLS;
   ЬШ COMBAT;
   ЬШ BREWING;
   ЬШ MATERIALS;
   ЬШ HOTBAR;
   ЬШ INVENTORY;

   public String getBackgroundImageName() {
      return this.backgroundTexture;
   }

   public boolean hasScrollbar() {
      return this.hasScrollbar;
   }

   public щЖ getGroupName() {
      return this.groupName;
   }

   public abstract мЕ createIcon();

   public мЕ getIcon() {
      if (this.icon.isEmpty()) {
         this.icon = this.createIcon();
      }

      return this.icon;
   }

   public ЬШ setBackgroundImageName(String var1) {
      this.backgroundTexture = var1;
      return this;
   }

   public void fill(нп var1) {
      for (ф9 var3 : 2У.ITEM) {
         var3.fillItemGroup(this, var1);
      }
   }

   public int getIndex() {
      return this.index;
   }

   public String getPath() {
      return this.tabPath == null ? this.tabLabel : this.tabPath;
   }

   public boolean isAlignedRight() {
      return this.getColumn() == 5;
   }

   public boolean isOnTopRow() {
      return this.index < 6;
   }

   public int getColumn() {
      return this.index % 6;
   }

   public 3Ы[] getRelevantEnchantmentTypes() {
      return this.enchantmentTypes;
   }

   public boolean drawInForegroundOfTab() {
      return this.drawTitle;
   }

   public boolean hasRelevantEnchantmentType(3Ы var1) {
      if (var1 != null) {
         for (3Ы var5 : this.enchantmentTypes) {
            if (var5 == var1) {
               return true;
            }
         }
      }

      return false;
   }

   public ЬШ(int var1, String var2) {
      this.enchantmentTypes = new 3Ы[0];
      this.index = var1;
      this.tabLabel = var2;
      this.groupName = new йа("itemGroup." + var2);
      this.icon = мЕ.EMPTY;
      GROUPS[var1] = this;
   }

   public ЬШ setTabPath(String var1) {
      this.tabPath = var1;
      return this;
   }

   public ЬШ setNoTitle() {
      this.drawTitle = false;
      return this;
   }

   public ЬШ setNoScrollbar() {
      this.hasScrollbar = false;
      return this;
   }

   public static void _l/* $VF was: 8l*/() {
      GROUPS = new ЬШ[12];
      BUILDING_BLOCKS = new ЬШ$И(0, "buildingBlocks").setTabPath("building_blocks");
      DECORATIONS = new ЬШ$ж(1, "decorations");
      REDSTONE = new ЬШ$м(2, "redstone");
      TRANSPORTATION = new ЬШ$Ъ(3, "transportation");
      MISC = new ЬШ$ф(6, "misc");
      SEARCH = new ЬШ$西(5, "search").setBackgroundImageName("item_search.png");
      FOOD = new ЬШ$Л(7, "food");
      TOOLS = new ЬШ$М(8, "tools").setRelevantEnchantmentTypes(new 3Ы[]{3Ы.VANISHABLE, 3Ы.DIGGER, 3Ы.FISHING_ROD, 3Ы.BREAKABLE});
      COMBAT = new ЬШ$Б(9, "combat")
         .setRelevantEnchantmentTypes(
            new 3Ы[]{
               3Ы.VANISHABLE,
               3Ы.ARMOR,
               3Ы.ARMOR_FEET,
               3Ы.ARMOR_HEAD,
               3Ы.ARMOR_LEGS,
               3Ы.ARMOR_CHEST,
               3Ы.BOW,
               3Ы.WEAPON,
               3Ы.WEARABLE,
               3Ы.BREAKABLE,
               3Ы.TRIDENT,
               3Ы.CROSSBOW
            }
         );
      BREWING = new ЬШ$ы(10, "brewing");
      MATERIALS = MISC;
      HOTBAR = new ЬШ$l(4, "hotbar");
      INVENTORY = new ЬШ$Й(11, "inventory").setBackgroundImageName("inventory.png").setNoScrollbar().setNoTitle();
   }

   public ЬШ setRelevantEnchantmentTypes(3Ы... var1) {
      this.enchantmentTypes = var1;
      return this;
   }
}
