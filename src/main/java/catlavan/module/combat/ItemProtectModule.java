package catlavan.module.combat;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.EntityConsumerNode;
import catlavan.util.McContextHolder;
import sg.8衣;
import sg.Ды;
import sg.Л;
import sg.Тк;
import sg.УМ;
import sg.Хя;
import sg.ЪЮ;
import sg.жФ;
import sg.жм;
import sg.нр;
import sg.оТ;
import sg.пк;
import sg.ф;
import sg.ф9;
import sg.цМ;
import sg.ч7;
import sg.эл;
import sg.西ж;

public class ItemProtectModule extends Module implements McContextHolder {
   УМ targetEntity;
   static 西ж mc;
   double AABB_EXPAND_NEG_X;
   double AABB_EXPAND_NEG_Y;
   double AABB_EXPAND_NEG_Z;
   double AABB_EXPAND_POS_X;
   double AABB_EXPAND_POS_Y;
   double AABB_EXPAND_POS_Z;
   double AABB_EXPAND_POS_Z2;
   double TARGET_RANGE;
   double RAY_TRACE_RANGE;
   double RAY_TRACE_ENTITY_RANGE;
   static String OPTION_DISPLAY_NAME = "Не взрывать ресурсы";
   static String OPTION_TAG = "Protect items";
   BooleanSetting field_Lsg = new BooleanSetting(OPTION_DISPLAY_NAME, true, OPTION_TAG);

   private void performAttack() {
      this.targetEntity = this.findTargetEntity();
      if (this.targetEntity != null && mc.gameSettings.keyBindUseItem.isKeyDown()) {
         mc.rightClickDelayTimer = 0;
         mc.playerController.attackEntity(mc.player, this.targetEntity);
         mc.player.swingArm(ф.MAIN_HAND);
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (mc.player != null && mc.world != null && mc.playerController != null) {
         if (var1 instanceof жм) {
            this.performAttack();
         }

         if (var1 instanceof EntityConsumerNode) {
            EntityConsumerNode var2 = (EntityConsumerNode)var1;
            this.onEntityRemove(var2);
         }
      }
   }

   private boolean isValuableItemNearBlock(цМ var1) {
      эл var2 = new эл(
         (double)var1.getX() - AABB_EXPAND_NEG_X,
         (double)var1.getY() - AABB_EXPAND_NEG_Y,
         (double)var1.getZ() - AABB_EXPAND_NEG_Z,
         (double)var1.getX() + AABB_EXPAND_POS_X + 1.0,
         (double)var1.getY() + AABB_EXPAND_POS_Y + AABB_EXPAND_POS_Z,
         (double)var1.getZ() + AABB_EXPAND_POS_Z2 + 1.0
      );

      for (ЪЮ var4 : mc.world.getEntitiesWithinAABBExcludingEntity(null, var2)) {
         if (var4 instanceof нр) {
            нр var5 = (нр)var4;
            ф9 var6 = var5.getItem().getItem();
            if (var6 == оТ.NETHERITE_HELMET
               || var6 == оТ.NETHERITE_CHESTPLATE
               || var6 == оТ.NETHERITE_LEGGINGS
               || var6 == оТ.NETHERITE_BOOTS
               || var6 == оТ.DIAMOND_HELMET
               || var6 == оТ.DIAMOND_CHESTPLATE
               || var6 == оТ.DIAMOND_LEGGINGS
               || var6 == оТ.DIAMOND_BOOTS
               || var6 == оТ.NETHERITE_SWORD
               || var6 == оТ.DIAMOND_SWORD
               || var6 == оТ.NETHERITE_PICKAXE
               || var6 == оТ.DIAMOND_PICKAXE
               || var6 == оТ.NETHERITE_SHOVEL
               || var6 == оТ.DIAMOND_SHOVEL
               || var6 == оТ.NETHERITE_AXE
               || var6 == оТ.DIAMOND_AXE
               || var6 == оТ.TOTEM_OF_UNDYING
               || var6 == оТ.END_CRYSTAL
               || var6 == оТ.ENCHANTED_GOLDEN_APPLE
               || var6 == оТ.GOLDEN_APPLE
               || var6 == оТ.ENDER_PEARL
               || var6 == оТ.TRIDENT
               || var6 == оТ.CROSSBOW
               || var6 == оТ.ELYTRA) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean isWithinTargetRange(УМ var1) {
      return (double)mc.player.getDistance(var1) <= TARGET_RANGE;
   }

   private void onEntityRemove(EntityConsumerNode var1) {
      ЪЮ var3 = var1.target;
      if (var3 instanceof УМ) {
         УМ var2 = (УМ)var3;
         var2.remove();
      }
   }

   private boolean canSeeEntity(УМ var1) {
      цМ var2 = var1.getPosition();
      цМ var3 = var2.down();
      Ды var4 = mc.player.getEyePosition(1.0F);
      Ды var5 = var4.add(mc.player.getLook(1.0F).scale(RAY_TRACE_RANGE));
      пк var6 = Хя.rayTraceEntities(mc.player, var4, var5, new эл(var4, var5).grow(1.0), var1x -> var1x == var1, RAY_TRACE_ENTITY_RANGE);
      if (var6 != null) {
         return true;
      } else {
         8衣 var7 = mc.world.rayTraceBlocks(new жФ(var4, var5, Тк.OUTLINE, Л.NONE, mc.player));
         return var7.getType() == ч7.BLOCK && var7.getPos().equals(var3);
      }
   }

   public ItemProtectModule() {
      this.addSettings(new AbstractModuleSetting[]{this.field_Lsg});
   }

   private УМ findTargetEntity() {
      for (ЪЮ var2 : mc.world.getAllEntities()) {
         if (var2 instanceof УМ) {
            УМ var3 = (УМ)var2;
            if (!var3.removed
               && this.isWithinTargetRange(var3)
               && this.canSeeEntity(var3)
               && (!this.field_Lsg.getValue() || !this.isValuableItemNearBlock(var3.getPosition()))) {
               return var3;
            }
         }
      }

      return null;
   }

   static {
      9 = 0.0;
      ш = 0.0;
   }
}
