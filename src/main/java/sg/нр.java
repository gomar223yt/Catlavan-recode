package sg;

import java.util.Objects;
import java.util.Random;
import java.util.UUID;

public class нр extends ЪЮ implements Ащ, Чй {
   float hoverStart;
   Вг world;
   int health = 5;
   int age;
   UUID thrower;
   static чщ ITEM;
   int pickupDelay;
   double prevPosX;
   double prevPosY;
   double prevPosZ;
   boolean noClip;
   boolean onGround;
   int ticksExisted;
   Random rand;
   boolean isAirBorne;
   UUID owner;
   boolean removed;
   float rotationYaw;

   public float getItemHover(float var1) {
      return ((float)this.getAge() + var1) / 20.0F + this.hoverStart;
   }

   private нр(нр var1) {
      super(var1.getType(), var1.world);
      this.setItem(var1.getItem().copy());
      this.copyLocationAndAnglesFrom(var1);
      this.age = var1.age;
      this.hoverStart = var1.hoverStart;
   }

   public UUID getThrowerId() {
      return this.thrower;
   }

   public нр(Вг var1, double var2, double var4, double var6, мЕ var8) {
      this(var1, var2, var4, var6);
      this.setItem(var8);
   }

   private void applyFloatMotion() {
      Ды var1 = this.getMotion();
      this.setMotion(var1.x * 0.99F, var1.y + (double)(var1.y < 0.06F ? 5.0E-4F : 0.0F), var1.z * 0.99F);
   }

   public static void _в/* $VF was: 6в*/() {
      ITEM = lЦ.createKey(нр.class, КМ.ITEMSTACK);
   }

   @Override
   public void tick() {
      if (this.getItem().isEmpty()) {
         this.remove();
      } else {
         super.tick();
         if (this.pickupDelay > 0 && this.pickupDelay != 32767) {
            this.pickupDelay--;
         }

         this.prevPosX = this.getPosX();
         this.prevPosY = this.getPosY();
         this.prevPosZ = this.getPosZ();
         Ды var1 = this.getMotion();
         float var2 = this.getEyeHeight() - 0.11111111F;
         if (this.isInWater() && this.func_233571_b_(оI.WATER) > (double)var2) {
            this.applyFloatMotion();
         } else if (this.isInLava() && this.func_233571_b_(оI.LAVA) > (double)var2) {
            this.func_234274_v_();
         } else if (!this.hasNoGravity()) {
            this.setMotion(this.getMotion().add(0.0, -0.04, 0.0));
         }

         if (this.world.isRemote) {
            this.noClip = false;
         } else {
            this.noClip = !this.world.hasNoCollisions(this);
            if (this.noClip) {
               this.pushOutOfBlocks(this.getPosX(), (this.getBoundingBox().minY + this.getBoundingBox().maxY) / 2.0, this.getPosZ());
            }
         }

         if (!this.onGround || horizontalMag(this.getMotion()) > 1.0E-5F || (this.ticksExisted + this.getEntityId()) % 4 == 0) {
            this.move(弟А.SELF, this.getMotion());
            float var3 = 0.98F;
            if (this.onGround) {
               var3 = this.world.getBlockState(new цМ(this.getPosX(), this.getPosY() - 1.0, this.getPosZ())).getBlock().getSlipperiness() * 0.98F;
            }

            this.setMotion(this.getMotion().mul((double)var3, 0.98, (double)var3));
            if (this.onGround) {
               Ды var4 = this.getMotion();
               if (var4.y < 0.0) {
                  this.setMotion(var4.mul(1.0, -0.5, 1.0));
               }
            }
         }

         boolean var7 = УХ.floor(this.prevPosX) != УХ.floor(this.getPosX())
            || УХ.floor(this.prevPosY) != УХ.floor(this.getPosY())
            || УХ.floor(this.prevPosZ) != УХ.floor(this.getPosZ());
         int var8 = var7 ? 2 : 40;
         if (this.ticksExisted % var8 == 0) {
            if (this.world.getFluidState(this.getPosition()).isTagged(оI.LAVA) && !this.isImmuneToFire()) {
               this.playSound(фы.ENTITY_GENERIC_BURN, 0.4F, 2.0F + this.rand.nextFloat() * 0.4F);
            }

            if (!this.world.isRemote && this.func_213857_z()) {
               this.searchForOtherItemsNearby();
            }
         }

         if (this.age != -32768) {
            this.age++;
         }

         this.isAirBorne = this.isAirBorne | this.func_233566_aG_();
         if (!this.world.isRemote) {
            double var5 = this.getMotion().subtract(var1).lengthSquared();
            if (var5 > 0.01) {
               this.isAirBorne = true;
            }
         }

         if (!this.world.isRemote && this.age >= 6000) {
            this.remove();
         }
      }
   }

   public static boolean canMergeStacks(мЕ var0, мЕ var1) {
      if (var1.getItem() != var0.getItem()) {
         return false;
      } else if (var1.getCount() + var0.getCount() > var1.getMaxStackSize()) {
         return false;
      } else {
         return var1.hasTag() ^ var0.hasTag() ? false : !var1.hasTag() || var1.getTag().equals(var0.getTag());
      }
   }

   @Override
   public void notifyDataManagerChange(чщ var1) {
      super.notifyDataManagerChange(var1);
      if (ITEM.equals(var1)) {
         this.getItem().setAttachedEntity(this);
      }
   }

   public мЕ getItem() {
      return (мЕ)this.getDataManager().get(ITEM);
   }

   @Override
   public щЖ getName() {
      щЖ var1 = this.getCustomName();
      return (щЖ)(var1 != null ? var1 : new йа(this.getItem().getTranslationKey()));
   }

   public нр(1Х var1, Вг var2) {
      super(var1, var2);
      this.hoverStart = (float)(Math.random() * Math.PI * 2.0);
   }

   public void setOwnerId(UUID var1) {
      this.owner = var1;
   }

   @Override
   public Вя createSpawnPacket() {
      return new хЩ(this);
   }

   public boolean cannotPickup() {
      return this.pickupDelay > 0;
   }

   public int getAge() {
      return this.age;
   }

   @Override
   public boolean canBeAttackedWithItem() {
      return false;
   }

   public нр func_234273_t_() {
      return new нр(this);
   }

   public void setNoPickupDelay() {
      this.pickupDelay = 0;
   }

   private void func_234274_v_() {
      Ды var1 = this.getMotion();
      this.setMotion(var1.x * 0.95F, var1.y + (double)(var1.y < 0.06F ? 5.0E-4F : 0.0F), var1.z * 0.95F);
   }

   @Override
   public boolean isImmuneToFire() {
      return this.getItem().getItem().isImmuneToFire() || super.isImmuneToFire();
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      var1.putShort("Health", (short)this.health);
      var1.putShort("Age", (short)this.age);
      var1.putShort("PickupDelay", (short)this.pickupDelay);
      if (this.getThrowerId() != null) {
         var1.putUniqueId("Thrower", this.getThrowerId());
      }

      if (this.getOwnerId() != null) {
         var1.putUniqueId("Owner", this.getOwnerId());
      }

      if (!this.getItem().isEmpty()) {
         var1.put("Item", this.getItem().write(new ЛЛ()));
      }
   }

   @Override
   public ЪЮ changeDimension(Oм var1) {
      ЪЮ var2 = super.changeDimension(var1);
      if (!this.world.isRemote && var2 instanceof нр) {
         ((нр)var2).searchForOtherItemsNearby();
      }

      return var2;
   }

   private static void func_213858_a(нр var0, мЕ var1, нр var2, мЕ var3) {
      func_226531_a_(var0, var1, var3);
      var0.pickupDelay = Math.max(var0.pickupDelay, var2.pickupDelay);
      var0.age = Math.min(var0.age, var2.age);
      if (var3.isEmpty()) {
         var2.remove();
      }
   }

   public void setPickupDelay(int var1) {
      this.pickupDelay = var1;
   }

   private void searchForOtherItemsNearby() {
      if (this.func_213857_z()) {
         for (нр var2 : this.world.getEntitiesWithinAABB(нр.class, this.getBoundingBox().grow(0.5, 0.0, 0.5), var1 -> var1 != this && var1.func_213857_z())) {
            if (var2.func_213857_z()) {
               this.func_226530_a_(var2);
               if (this.removed) {
                  break;
               }
            }
         }
      }
   }

   public static мЕ mergeStacks(мЕ var0, мЕ var1, int var2) {
      int var3 = Math.min(Math.min(var0.getMaxStackSize(), var2) - var0.getCount(), var1.getCount());
      мЕ var4 = var0.copy();
      var4.grow(var3);
      var1.shrink(var3);
      return var4;
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      this.health = var1.getShort("Health");
      this.age = var1.getShort("Age");
      if (var1.contains("PickupDelay")) {
         this.pickupDelay = var1.getShort("PickupDelay");
      }

      if (var1.hasUniqueId("Owner")) {
         this.owner = var1.getUniqueId("Owner");
      }

      if (var1.hasUniqueId("Thrower")) {
         this.thrower = var1.getUniqueId("Thrower");
      }

      ЛЛ var2 = var1.getCompound("Item");
      this.setItem(мЕ.read(var2));
      if (this.getItem().isEmpty()) {
         this.remove();
      }
   }

   @Override
   protected void registerData() {
      this.getDataManager().register(ITEM, мЕ.EMPTY);
   }

   private void func_226530_a_(нр var1) {
      мЕ var2 = this.getItem();
      мЕ var3 = var1.getItem();
      if (Objects.equals(this.getOwnerId(), var1.getOwnerId()) && canMergeStacks(var2, var3)) {
         if (var3.getCount() < var2.getCount()) {
            func_213858_a(this, var2, var1, var3);
         } else {
            func_213858_a(var1, var3, this, var2);
         }
      }
   }

   public нр(Вг var1, double var2, double var4, double var6) {
      this(1Х.ITEM, var1);
      this.setPosition(var2, var4, var6);
      this.rotationYaw = this.rand.nextFloat() * 360.0F;
      this.setMotion(this.rand.nextDouble() * 0.2 - 0.1, 0.2, this.rand.nextDouble() * 0.2 - 0.1);
   }

   public UUID getOwnerId() {
      return this.owner;
   }

   @Override
   protected boolean canTriggerWalking() {
      return false;
   }

   private boolean func_213857_z() {
      мЕ var1 = this.getItem();
      return this.isAlive() && this.pickupDelay != 32767 && this.age != -32768 && this.age < 6000 && var1.getCount() < var1.getMaxStackSize();
   }

   @Override
   public void onCollideWithPlayer(М3 var1) {
      if (!this.world.isRemote) {
         мЕ var2 = this.getItem();
         ф9 var3 = var2.getItem();
         int var4 = var2.getCount();
         if (this.pickupDelay == 0 && (this.owner == null || this.owner.equals(var1.getUniqueID())) && var1.inventory.addItemStackToInventory(var2)) {
            var1.onItemPickup(this, var4);
            if (var2.isEmpty()) {
               this.remove();
               var2.setCount(var4);
            }

            var1.addStat(Oс.ITEM_PICKED_UP.get(var3), var4);
            var1.triggerItemPickupTrigger(this);
         }
      }
   }

   private static void func_226531_a_(нр var0, мЕ var1, мЕ var2) {
      мЕ var3 = mergeStacks(var1, var2, 64);
      var0.setItem(var3);
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      if (this.isInvulnerableTo(var1)) {
         return false;
      } else if (!this.getItem().isEmpty() && this.getItem().getItem() == оТ.NETHER_STAR && var1.isExplosion()) {
         return false;
      } else if (!this.getItem().getItem().isDamageable(var1)) {
         return false;
      } else {
         this.markVelocityChanged();
         this.health = (int)((float)this.health - var2);
         if (this.health <= 0) {
            this.remove();
         }

         return false;
      }
   }

   public void setItem(мЕ var1) {
      this.getDataManager().set(ITEM, var1);
   }

   public void setThrowerId(UUID var1) {
      this.thrower = var1;
   }

   public void setDefaultPickupDelay() {
      this.pickupDelay = 10;
   }

   public void setNoDespawn() {
      this.age = -6000;
   }

   public void setInfinitePickupDelay() {
      this.pickupDelay = 32767;
   }

   public void makeFakeItem() {
      this.setInfinitePickupDelay();
      this.age = 5999;
   }
}
