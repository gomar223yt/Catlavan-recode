package sg;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

public class ф9 implements Ж弟 {
   ЬШ group;
   Хг rarity;
   ф9 containerItem;
   int maxDamage;
   int maxStackSize;
   БР food;
   boolean burnable;
   String translationKey;
   static Map BLOCK_TO_ITEM;
   UUID ATTACK_DAMAGE_MODIFIER;
   UUID ATTACK_SPEED_MODIFIER;
   Random random;

   public int getUseDuration(мЕ var1) {
      if (var1.getItem().isFood()) {
         return this.getFood().isFastEating() ? 16 : 32;
      } else {
         return 0;
      }
   }

   public мЕ onItemUseFinish(мЕ var1, Вг var2, ск var3) {
      return this.isFood() ? var3.onFoodEaten(var2, var1) : var1;
   }

   public boolean updateItemStackNBT(ЛЛ var1) {
      return false;
   }

   public бВ getEatSound() {
      return фы.ENTITY_GENERIC_EAT;
   }

   public ф9(ф9$西 var1) {
      this.group = var1.group;
      this.rarity = var1.rarity;
      this.containerItem = var1.containerItem;
      this.maxDamage = var1.maxDamage;
      this.maxStackSize = var1.maxStackSize;
      this.food = var1.food;
      this.burnable = var1.immuneToFire;
   }

   public boolean onBlockDestroyed(мЕ var1, Вг var2, йщ var3, цМ var4, ск var5) {
      return false;
   }

   public void onCreated(мЕ var1, Вг var2, М3 var3) {
   }

   public boolean isDamageable() {
      return this.maxDamage > 0;
   }

   public boolean isFood() {
      return this.food != null;
   }

   public String getTranslationKey(мЕ var1) {
      return this.getTranslationKey();
   }

   public ащ onItemRightClick(Вг var1, М3 var2, ф var3) {
      if (this.isFood()) {
         мЕ var4 = var2.getHeldItem(var3);
         if (var2.canEat(this.getFood().canEatWhenFull())) {
            var2.setActiveHand(var3);
            return ащ.resultConsume(var4);
         } else {
            return ащ.resultFail(var4);
         }
      } else {
         return ащ.resultPass(var2.getHeldItem(var3));
      }
   }

   public _8 itemInteractionForEntity(мЕ var1, М3 var2, ск var3, ф var4) {
      return _8.PASS;
   }

   public int getItemEnchantability() {
      return 0;
   }

   protected boolean isInGroup(ЬШ var1) {
      ЬШ var2 = this.getGroup();
      return var2 != null && (var1 == ЬШ.SEARCH || var1 == var2);
   }

   @Override
   public String toString() {
      return 2У.ITEM.getKey(this).getPath();
   }

   public String getTranslationKey() {
      return this.getDefaultTranslationKey();
   }

   public boolean isCrossbow(мЕ var1) {
      return var1.getItem() == оТ.CROSSBOW;
   }

   public boolean hasEffect(мЕ var1) {
      return var1.isEnchanted();
   }

   public БР getFood() {
      return this.food;
   }

   protected String getDefaultTranslationKey() {
      if (this.translationKey == null) {
         this.translationKey = 诶У.makeTranslationKey("item", 2У.ITEM.getKey(this));
      }

      return this.translationKey;
   }

   public static int getIdFromItem(ф9 var0) {
      return var0 == null ? 0 : 2У.ITEM.getId(var0);
   }

   public static void эсЕ() {
      BLOCK_TO_ITEM = Maps.newHashMap();
      ATTACK_DAMAGE_MODIFIER = UUID.fromString("CB3F55D3-645C-4F38-A497-9C13A33DB5CF");
      ATTACK_SPEED_MODIFIER = UUID.fromString("FA233E1C-4180-4865-B01B-BCCE9785ACA3");
      random = new Random();
   }

   public boolean isImmuneToFire() {
      return this.burnable;
   }

   public boolean isComplex() {
      return false;
   }

   public boolean hasContainerItem() {
      return this.containerItem != null;
   }

   public Multimap getAttributeModifiers(м2 var1) {
      return ImmutableMultimap.of();
   }

   public static ф9 getItemFromBlock(Лм var0) {
      return BLOCK_TO_ITEM.getOrDefault(var0, оТ.AIR);
   }

   public boolean getIsRepairable(мЕ var1, мЕ var2) {
      return false;
   }

   @Override
   public ф9 asItem() {
      return this;
   }

   public void fillItemGroup(ЬШ var1, нп var2) {
      if (this.isInGroup(var1)) {
         var2.add(new мЕ(this));
      }
   }

   public щЖ getName() {
      return new йа(this.getTranslationKey());
   }

   public boolean canPlayerBreakBlockWhileHolding(йщ var1, Вг var2, цМ var3, М3 var4) {
      return true;
   }

   public _8 onItemUse(西П var1) {
      return _8.PASS;
   }

   protected static 8衣 rayTrace(Вг var0, М3 var1, Л var2) {
      float var3 = var1.rotationPitch;
      float var4 = var1.rotationYaw;
      Ды var5 = var1.getEyePosition(1.0F);
      float var6 = УХ.cos(-var4 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = УХ.sin(-var4 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var8 = -УХ.cos(-var3 * (float) (Math.PI / 180.0));
      float var9 = УХ.sin(-var3 * (float) (Math.PI / 180.0));
      float var10 = var7 * var8;
      float var11 = var6 * var8;
      double var12 = 5.0;
      Ды var14 = var5.add((double)var10 * 5.0, (double)var9 * 5.0, (double)var11 * 5.0);
      return var0.rayTraceBlocks(new жФ(var5, var14, Тк.OUTLINE, var2, var1));
   }

   public static ф9 getItemById(int var0) {
      return (ф9)2У.ITEM.getByValue(var0);
   }

   public boolean isEnchantable(мЕ var1) {
      return this.getMaxStackSize() == 1 && this.isDamageable();
   }

   public float getDestroySpeed(мЕ var1, йщ var2) {
      return 1.0F;
   }

   public void inventoryTick(мЕ var1, Вг var2, ЪЮ var3, int var4, boolean var5) {
   }

   public 0Щ getUseAction(мЕ var1) {
      return var1.getItem().isFood() ? 0Щ.EAT : 0Щ.NONE;
   }

   public boolean isIn(еъ var1) {
      return var1.contains(this);
   }

   public boolean isDamageable(ЪЭ var1) {
      return !this.burnable || !var1.isFireDamage();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Хг getRarity(мЕ var1) {
      if (!var1.isEnchanted()) {
         return this.rarity;
      } else {
         switch (sg.ф9.ф.$SwitchMap$net$minecraft$item$Rarity[this.rarity.ordinal()]) {
            case 1:
            case 2:
               return Хг.RARE;
            case 3:
               return Хг.EPIC;
            case 4:
            default:
               return this.rarity;
         }
      }
   }

   public мЕ getDefaultInstance() {
      return new мЕ(this);
   }

   public void onUse(Вг var1, ск var2, мЕ var3, int var4) {
   }

   public void onPlayerStoppedUsing(мЕ var1, Вг var2, ск var3, int var4) {
   }

   public final ф9 getContainerItem() {
      return this.containerItem;
   }

   public final int getMaxDamage() {
      return this.maxDamage;
   }

   public final ЬШ getGroup() {
      return this.group;
   }

   public boolean shouldSyncTag() {
      return true;
   }

   public boolean hitEntity(мЕ var1, ск var2, ск var3) {
      return false;
   }

   public void addInformation(мЕ var1, Вг var2, List var3, Яа var4) {
   }

   public щЖ getDisplayName(мЕ var1) {
      return new йа(this.getTranslationKey(var1));
   }

   public boolean canHarvestBlock(йщ var1) {
      return false;
   }

   public бВ getDrinkSound() {
      return фы.ENTITY_GENERIC_DRINK;
   }

   public final int getMaxStackSize() {
      return this.maxStackSize;
   }
}
