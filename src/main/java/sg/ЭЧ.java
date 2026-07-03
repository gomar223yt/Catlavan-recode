package sg;

import com.google.common.collect.Sets;
import java.util.HashSet;
import java.util.Random;

public abstract class ЭЧ extends вЮ {
   ыO villagerInventory = new ыO(8);
   static чщ SHAKE_HEAD_TICKS;
   Вг world;
   int livingSoundTime;
   lЦ dataManager;
   М3 customer;
   Random rand;
   жа offers;
   float prevRenderYawOffset;
   float renderYawOffset;

   public ЭЧ(1Х var1, Вг var2) {
      super(var1, var2);
      this.setPathPriority(lМ.DANGER_FIRE, 16.0F);
      this.setPathPriority(lМ.DAMAGE_FIRE, -1.0F);
   }

   public ыO getVillagerInventory() {
      return this.villagerInventory;
   }

   public static void _Г/* $VF was: 0Г*/() {
      SHAKE_HEAD_TICKS = lЦ.createKey(ЭЧ.class, КМ.VARINT);
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      if (var4 == null) {
         var4 = new ВЖ(false);
      }

      return super.onInitialSpawn(var1, var2, var3, (бс)var4, var5);
   }

   public void setClientSideOffers(жа var1) {
   }

   public void setXP(int var1) {
   }

   public void verifySellingItem(мЕ var1) {
      if (!this.world.isRemote && this.livingSoundTime > -this.getTalkInterval() + 20) {
         this.livingSoundTime = -this.getTalkInterval();
         this.playSound(this.getVillagerYesNoSound(!var1.isEmpty()), this.getSoundVolume(), this.getSoundPitch());
      }
   }

   @Override
   public ЪЮ changeDimension(Oм var1) {
      this.resetCustomer();
      return super.changeDimension(var1);
   }

   public бВ getYesSound() {
      return фы.ENTITY_VILLAGER_YES;
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(SHAKE_HEAD_TICKS, 0);
   }

   public М3 getCustomer() {
      return this.customer;
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      жа var2 = this.getOffers();
      if (!var2.isEmpty()) {
         var1.put("Offers", var2.write());
      }

      var1.put("Inventory", this.villagerInventory.write());
   }

   protected void spawnParticles(Х5 var1) {
      for (int var2 = 0; var2 < 5; var2++) {
         double var3 = this.rand.nextGaussian() * 0.02;
         double var5 = this.rand.nextGaussian() * 0.02;
         double var7 = this.rand.nextGaussian() * 0.02;
         this.world.addParticle(var1, this.getPosXRandom(1.0), this.getPosYRandom() + 1.0, this.getPosZRandom(1.0), var3, var5, var7);
      }
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return this.isChild() ? 0.81F : 1.62F;
   }

   protected бВ getVillagerYesNoSound(boolean var1) {
      return var1 ? фы.ENTITY_VILLAGER_YES : фы.ENTITY_VILLAGER_NO;
   }

   protected abstract void onVillagerTrade(зК var1);

   public int getXp() {
      return 0;
   }

   public void setCustomer(М3 var1) {
      this.customer = var1;
   }

   protected void resetCustomer() {
      this.setCustomer((М3)null);
   }

   protected abstract void populateTradeData();

   public boolean hasXPBar() {
      return true;
   }

   @Override
   public boolean canBeLeashedTo(М3 var1) {
      return false;
   }

   public int getShakeHeadTicks() {
      return (Integer)this.dataManager.get(SHAKE_HEAD_TICKS);
   }

   public жа getOffers() {
      if (this.offers == null) {
         this.offers = new жа();
         this.populateTradeData();
      }

      return this.offers;
   }

   public void setShakeHeadTicks(int var1) {
      this.dataManager.set(SHAKE_HEAD_TICKS, var1);
   }

   public void onTrade(зК var1) {
      var1.increaseUses();
      this.livingSoundTime = -this.getTalkInterval();
      this.onVillagerTrade(var1);
      if (this.customer instanceof ГЕ) {
         Сl.VILLAGER_TRADE.test((ГЕ)this.customer, this, var1.getSellingStack());
      }
   }

   @Override
   public Ды getLeashPosition(float var1) {
      float var2 = УХ.lerp(var1, this.prevRenderYawOffset, this.renderYawOffset) * (float) (Math.PI / 180.0);
      Ды var3 = new Ды(0.0, this.getBoundingBox().getYSize() - 1.0, 0.2);
      return this.func_242282_l(var1).add(var3.rotateYaw(-var2));
   }

   protected void addTrades(жа var1, Цж[] var2, int var3) {
      HashSet var4 = Sets.newHashSet();
      if (var2.length > var3) {
         while (var4.size() < var3) {
            var4.add(this.rand.nextInt(var2.length));
         }
      } else {
         for (int var5 = 0; var5 < var2.length; var5++) {
            var4.add(var5);
         }
      }

      for (Integer var6 : var4) {
         Цж var7 = var2[var6];
         зК var8 = var7.getOffer(this, this.rand);
         if (var8 != null) {
            var1.add(var8);
         }
      }
   }

   @Override
   public boolean replaceItemInInventory(int var1, мЕ var2) {
      if (super.replaceItemInInventory(var1, var2)) {
         return true;
      } else {
         int var3 = var1 - 300;
         if (var3 >= 0 && var3 < this.villagerInventory.getSizeInventory()) {
            this.villagerInventory.setInventorySlotContents(var3, var2);
            return true;
         } else {
            return false;
         }
      }
   }

   public Вг getWorld() {
      return this.world;
   }

   @Override
   public void onDeath(ЪЭ var1) {
      super.onDeath(var1);
      this.resetCustomer();
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      if (var1.contains("Offers", 10)) {
         this.offers = new жа(var1.getCompound("Offers"));
      }

      this.villagerInventory.read(var1.getList("Inventory", 10));
   }

   public boolean hasCustomer() {
      return this.customer != null;
   }

   public void playCelebrateSound() {
      this.playSound(фы.ENTITY_VILLAGER_CELEBRATE, this.getSoundVolume(), this.getSoundPitch());
   }
}
