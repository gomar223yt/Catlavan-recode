package sg;

import java.util.Random;
import java.util.UUID;

public class у诶 extends У6 {
   Random rand;
   ыO horseChest;
   int ticksExisted;
   Вг world;
   lЦ dataManager;
   static чщ HORSE_VARIANT;
   static UUID ARMOR_MODIFIER_UUID;

   @Override
   public _8 func_230254_b_(М3 var1, ф var2) {
      мЕ var3 = var1.getHeldItem(var2);
      if (!this.isChild()) {
         if (this.isTame() && var1.isSecondaryUseActive()) {
            this.openGUI(var1);
            return _8.func_233537_a_(this.world.isRemote);
         }

         if (this.isBeingRidden()) {
            return super.func_230254_b_(var1, var2);
         }
      }

      if (!var3.isEmpty()) {
         if (this.isBreedingItem(var3)) {
            return this.func_241395_b_(var1, var3);
         }

         _8 var4 = var3.interactWithEntity(var1, this, var2);
         if (var4.isSuccessOrConsume()) {
            return var4;
         }

         if (!this.isTame()) {
            this.makeMad();
            return _8.func_233537_a_(this.world.isRemote);
         }

         boolean var5 = !this.isChild() && !this.isHorseSaddled() && var3.getItem() == оТ.SADDLE;
         if (this.isArmor(var3) || var5) {
            this.openGUI(var1);
            return _8.func_233537_a_(this.world.isRemote);
         }
      }

      if (this.isChild()) {
         return super.func_230254_b_(var1, var2);
      } else {
         this.mountTo(var1);
         return _8.func_233537_a_(this.world.isRemote);
      }
   }

   @Override
   protected бВ getAmbientSound() {
      super.getAmbientSound();
      return фы.ENTITY_HORSE_AMBIENT;
   }

   @Override
   public boolean canMateWith(Е_ var1) {
      if (var1 == this) {
         return false;
      } else {
         return !(var1 instanceof Ех) && !(var1 instanceof у诶) ? false : this.canMate() && ((У6)var1).canMate();
      }
   }

   @Override
   protected бВ getAngrySound() {
      super.getAngrySound();
      return фы.ENTITY_HORSE_ANGRY;
   }

   @Override
   protected void playGallopSound(诶ш var1) {
      super.playGallopSound(var1);
      if (this.rand.nextInt(10) == 0) {
         this.playSound(фы.ENTITY_HORSE_BREATHE, var1.getVolume() * 0.6F, var1.getPitch());
      }
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.func_234242_w_(var1.getInt("Variant"));
      if (var1.contains("ArmorItem", 10)) {
         мЕ var2 = мЕ.read(var1.getCompound("ArmorItem"));
         if (!var2.isEmpty() && this.isArmor(var2)) {
            this.horseChest.setInventorySlotContents(1, var2);
         }
      }

      this.func_230275_fc_();
   }

   private void func_234238_a_(сЩ var1, С5 var2) {
      this.func_234242_w_(var1.getId() & 0xFF | var2.getId() << 8 & 0xFF00);
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      сЩ var6;
      if (var4 instanceof 西п) {
         var6 = ((西п)var4).variant;
      } else {
         var6 = (сЩ)诶У.getRandomObject(сЩ.values(), this.rand);
         var4 = new 西п(var6);
      }

      this.func_234238_a_(var6, (С5)诶У.getRandomObject(С5.values(), this.rand));
      return super.onInitialSpawn(var1, var2, var3, (бс)var4, var5);
   }

   @Override
   protected бВ func_230274_fe_() {
      return фы.ENTITY_HORSE_EAT;
   }

   @Override
   protected бВ getDeathSound() {
      super.getDeathSound();
      return фы.ENTITY_HORSE_DEATH;
   }

   @Override
   public void onInventoryChanged(ЬЕ var1) {
      мЕ var2 = this.func_213803_dV();
      super.onInventoryChanged(var1);
      мЕ var3 = this.func_213803_dV();
      if (this.ticksExisted > 20 && this.isArmor(var3) && var2 != var3) {
         this.playSound(фы.ENTITY_HORSE_ARMOR, 0.5F, 1.0F);
      }
   }

   @Override
   protected void func_230275_fc_() {
      if (!this.world.isRemote) {
         super.func_230275_fc_();
         this.func_213804_l(this.horseChest.getStackInSlot(1));
         this.setDropChance(м2.CHEST, 0.0F);
      }
   }

   @Override
   protected void func_230273_eI_() {
      this.getAttribute(Эч.MAX_HEALTH).setBaseValue((double)this.getModifiedMaxHealth());
      this.getAttribute(Эч.MOVEMENT_SPEED).setBaseValue(this.getModifiedMovementSpeed());
      this.getAttribute(Эч.HORSE_JUMP_STRENGTH).setBaseValue(this.getModifiedJumpStrength());
   }

   @Override
   public вЮ func_241840_a(Oм var1, вЮ var2) {
      У6 var3;
      if (var2 instanceof Ех) {
         var3 = (У6)1Х.MULE.create(var1);
      } else {
         у诶 var4 = (у诶)var2;
         var3 = (У6)1Х.HORSE.create(var1);
         int var5 = this.rand.nextInt(9);
         сЩ var6;
         if (var5 < 4) {
            var6 = this.func_234239_eK_();
         } else if (var5 < 8) {
            var6 = var4.func_234239_eK_();
         } else {
            var6 = (сЩ)诶У.getRandomObject(сЩ.values(), this.rand);
         }

         int var7 = this.rand.nextInt(5);
         С5 var8;
         if (var7 < 2) {
            var8 = this.func_234240_eM_();
         } else if (var7 < 4) {
            var8 = var4.func_234240_eM_();
         } else {
            var8 = (С5)诶У.getRandomObject(С5.values(), this.rand);
         }

         ((у诶)var3).func_234238_a_(var6, var8);
      }

      this.setOffspringAttributes(var2, var3);
      return var3;
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("Variant", this.func_234241_eS_());
      if (!this.horseChest.getStackInSlot(1).isEmpty()) {
         var1.put("ArmorItem", this.horseChest.getStackInSlot(1).write(new ЛЛ()));
      }
   }

   private int func_234241_eS_() {
      return (Integer)this.dataManager.get(HORSE_VARIANT);
   }

   private void func_213804_l(мЕ var1) {
      this.func_213805_k(var1);
      if (!this.world.isRemote) {
         this.getAttribute(Эч.ARMOR).removeModifier(ARMOR_MODIFIER_UUID);
         if (this.isArmor(var1)) {
            int var2 = ((ту)var1.getItem()).getArmorValue();
            if (var2 != 0) {
               this.getAttribute(Эч.ARMOR).applyNonPersistentModifier(new ЭШ(ARMOR_MODIFIER_UUID, "Horse armor bonus", (double)var2, ЭШ$西.ADDITION));
            }
         }
      }
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      super.getHurtSound(var1);
      return фы.ENTITY_HORSE_HURT;
   }

   private void func_234242_w_(int var1) {
      this.dataManager.set(HORSE_VARIANT, var1);
   }

   public у诶(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public boolean func_230276_fq_() {
      return true;
   }

   public С5 func_234240_eM_() {
      return С5.func_234248_a_((this.func_234241_eS_() & 0xFF00) >> 8);
   }

   public мЕ func_213803_dV() {
      return this.getItemStackFromSlot(м2.CHEST);
   }

   public static void ддД() {
      ARMOR_MODIFIER_UUID = UUID.fromString("556E1665-8B10-40C8-8F9D-CF9B1667F295");
      HORSE_VARIANT = lЦ.createKey(у诶.class, КМ.VARINT);
   }

   private void func_213805_k(мЕ var1) {
      this.setItemStackToSlot(м2.CHEST, var1);
      this.setDropChance(м2.CHEST, 0.0F);
   }

   @Override
   public boolean isArmor(мЕ var1) {
      return var1.getItem() instanceof ту;
   }

   public сЩ func_234239_eK_() {
      return сЩ.func_234254_a_(this.func_234241_eS_() & 0xFF);
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(HORSE_VARIANT, 0);
   }
}
