package sg;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

public class 弟к extends а衣 {
   Random rand;
   Вг world;
   lЦ dataManager;
   чщ ATTACHED_FACE;
   чщ ATTACHED_BLOCK_POS;
   чщ PEEK_TICK;
   float prevPeekAmount;
   float peekAmount;
   Ря goalSelector;
   Ря targetSelector;
   цМ currentAttachmentPosition = null;
   чщ COLOR;
   int experienceValue = 5;
   UUID COVERED_ARMOR_BONUS_ID;
   ЭШ COVERED_ARMOR_BONUS_MODIFIER;
   float prevRenderYawOffset;
   float renderYawOffset;
   float rotationYaw;
   int clientSideTeleportInterpolation;
   int ticksExisted;
   boolean isAirBorne;
   int newPosRotationIncrements;

   @Override
   protected boolean canTriggerWalking() {
      return false;
   }

   protected 弟l func_234299_g_(цМ var1) {
      for (弟l var5 : 弟l.values()) {
         if (this.func_234298_a_(var1, var5)) {
            return var5;
         }
      }

      return null;
   }

   @Override
   public void move(弟А var1, Ды var2) {
      if (var1 == 弟А.SHULKER_BOX) {
         this.tryTeleportToNewPosition();
      } else {
         super.move(var1, var2);
      }
   }

   @Override
   protected ъя createBodyController() {
      return new O3(this, this);
   }

   protected boolean tryTeleportToNewPosition() {
      if (!this.isAIDisabled() && this.isAlive()) {
         цМ var1 = this.getPosition();

         for (int var2 = 0; var2 < 5; var2++) {
            цМ var3 = var1.add(8 - this.rand.nextInt(17), 8 - this.rand.nextInt(17), 8 - this.rand.nextInt(17));
            if (var3.getY() > 0 && this.world.isAirBlock(var3) && this.world.getWorldBorder().contains(var3) && this.world.hasNoCollisions(this, new эл(var3))) {
               弟l var4 = this.func_234299_g_(var3);
               if (var4 != null) {
                  this.dataManager.set(ATTACHED_FACE, var4);
                  this.playSound(фы.ENTITY_SHULKER_TELEPORT, 1.0F, 1.0F);
                  this.dataManager.set(ATTACHED_BLOCK_POS, Optional.of(var3));
                  this.dataManager.set(PEEK_TICK, (byte)0);
                  this.setAttackTarget((ск)null);
                  return true;
               }
            }
         }

         return false;
      } else {
         return true;
      }
   }

   @Override
   public boolean func_241845_aY() {
      return this.isAlive();
   }

   @Override
   public void playAmbientSound() {
      if (!this.isClosed()) {
         super.playAmbientSound();
      }
   }

   public float getClientPeekAmount(float var1) {
      return УХ.lerp(var1, this.prevPeekAmount, this.peekAmount);
   }

   @Override
   public int getHorizontalFaceSpeed() {
      return 180;
   }

   private boolean isClosed() {
      return this.getPeekTick() == 0;
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_SHULKER_DEATH;
   }

   @Override
   public float getCollisionBorderSize() {
      return 0.0F;
   }

   public static 西0$西 func_234300_m_() {
      return 0Ф.func_233666_p_().createMutableAttribute(Эч.MAX_HEALTH, 30.0);
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(1, new ЖЛ(this, М3.class, 8.0F));
      this.goalSelector.addGoal(4, new Из(this));
      this.goalSelector.addGoal(7, new бН(this));
      this.goalSelector.addGoal(8, new 衣э(this));
      this.targetSelector.addGoal(1, new Зщ(this).setCallsForHelp());
      this.targetSelector.addGoal(2, new 7西(this, this));
      this.targetSelector.addGoal(3, new ПО(this));
   }

   public цМ getOldAttachPos() {
      return this.currentAttachmentPosition;
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putByte("AttachFace", (byte)((弟l)this.dataManager.get(ATTACHED_FACE)).getIndex());
      var1.putByte("Peek", (Byte)this.dataManager.get(PEEK_TICK));
      var1.putByte("Color", (Byte)this.dataManager.get(COLOR));
      цМ var2 = this.getAttachmentPos();
      if (var2 != null) {
         var1.putInt("APX", var2.getX());
         var1.putInt("APY", var2.getY());
         var1.putInt("APZ", var2.getZ());
      }
   }

   public 弟к(1Х var1, Вг var2) {
      super(var1, var2);
   }

   public static void ья() {
      COVERED_ARMOR_BONUS_ID = UUID.fromString("7E0292F2-9434-48D5-A29F-9583AF7DF27F");
      COVERED_ARMOR_BONUS_MODIFIER = new ЭШ(COVERED_ARMOR_BONUS_ID, "Covered armor bonus", 20.0, ЭШ$西.ADDITION);
      ATTACHED_FACE = lЦ.createKey(弟к.class, КМ.DIRECTION);
      ATTACHED_BLOCK_POS = lЦ.createKey(弟к.class, КМ.OPTIONAL_BLOCK_POS);
      PEEK_TICK = lЦ.createKey(弟к.class, КМ.BYTE);
      COLOR = lЦ.createKey(弟к.class, КМ.BYTE);
   }

   @Override
   public void livingTick() {
      super.livingTick();
      this.setMotion(Ды.ZERO);
      if (!this.isAIDisabled()) {
         this.prevRenderYawOffset = 0.0F;
         this.renderYawOffset = 0.0F;
      }
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_SHULKER_AMBIENT;
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      if (this.isClosed()) {
         ЪЮ var3 = var1.getImmediateSource();
         if (var3 instanceof жг) {
            return false;
         }
      }

      if (super.attackEntityFrom(var1, var2)) {
         if ((double)this.getHealth() < (double)this.getMaxHealth() * 0.5 && this.rand.nextInt(4) == 0) {
            this.tryTeleportToNewPosition();
         }

         return true;
      } else {
         return false;
      }
   }

   public int getPeekTick() {
      return (Byte)this.dataManager.get(PEEK_TICK);
   }

   @Override
   public int getVerticalFaceSpeed() {
      return 180;
   }

   public void setAttachmentPos(цМ var1) {
      this.dataManager.set(ATTACHED_BLOCK_POS, Optional.ofNullable(var1));
   }

   public лЗ getColor() {
      Byte var1 = (Byte)this.dataManager.get(COLOR);
      return var1 != 16 && var1 <= 15 ? лЗ.byId(var1) : null;
   }

   @Override
   public void tick() {
      super.tick();
      цМ var1 = (цМ)((Optional)this.dataManager.get(ATTACHED_BLOCK_POS)).orElse((цМ)null);
      if (var1 == null && !this.world.isRemote) {
         var1 = this.getPosition();
         this.dataManager.set(ATTACHED_BLOCK_POS, Optional.of(var1));
      }

      if (this.isPassenger()) {
         var1 = null;
         float var2 = this.getRidingEntity().rotationYaw;
         this.rotationYaw = var2;
         this.renderYawOffset = var2;
         this.prevRenderYawOffset = var2;
         this.clientSideTeleportInterpolation = 0;
      } else if (!this.world.isRemote) {
         йщ var13 = this.world.getBlockState(var1);
         if (!var13.isAir()) {
            if (var13.isIn(Рщ.MOVING_PISTON)) {
               弟l var3 = (弟l)var13.get(пр.FACING);
               if (this.world.isAirBlock(var1.offset(var3))) {
                  var1 = var1.offset(var3);
                  this.dataManager.set(ATTACHED_BLOCK_POS, Optional.of(var1));
               } else {
                  this.tryTeleportToNewPosition();
               }
            } else if (var13.isIn(Рщ.PISTON_HEAD)) {
               弟l var15 = (弟l)var13.get(Чд.FACING);
               if (this.world.isAirBlock(var1.offset(var15))) {
                  var1 = var1.offset(var15);
                  this.dataManager.set(ATTACHED_BLOCK_POS, Optional.of(var1));
               } else {
                  this.tryTeleportToNewPosition();
               }
            } else {
               this.tryTeleportToNewPosition();
            }
         }

         弟l var16 = this.getAttachmentFacing();
         if (!this.func_234298_a_(var1, var16)) {
            弟l var4 = this.func_234299_g_(var1);
            if (var4 != null) {
               this.dataManager.set(ATTACHED_FACE, var4);
            } else {
               this.tryTeleportToNewPosition();
            }
         }
      }

      float var14 = (float)this.getPeekTick() * 0.01F;
      this.prevPeekAmount = this.peekAmount;
      if (this.peekAmount > var14) {
         this.peekAmount = УХ.clamp(this.peekAmount - 0.05F, var14, 1.0F);
      } else if (this.peekAmount < var14) {
         this.peekAmount = УХ.clamp(this.peekAmount + 0.05F, 0.0F, var14);
      }

      if (var1 != null) {
         if (this.world.isRemote) {
            if (this.clientSideTeleportInterpolation > 0 && this.currentAttachmentPosition != null) {
               this.clientSideTeleportInterpolation--;
            } else {
               this.currentAttachmentPosition = var1;
            }
         }

         this.forceSetPosition((double)var1.getX() + 0.5, (double)var1.getY(), (double)var1.getZ() + 0.5);
         double var17 = 0.5 - (double)УХ.sin((0.5F + this.peekAmount) * (float) Math.PI) * 0.5;
         double var5 = 0.5 - (double)УХ.sin((0.5F + this.prevPeekAmount) * (float) Math.PI) * 0.5;
         弟l var7 = this.getAttachmentFacing().getOpposite();
         this.setBoundingBox(
            new эл(this.getPosX() - 0.5, this.getPosY(), this.getPosZ() - 0.5, this.getPosX() + 0.5, this.getPosY() + 1.0, this.getPosZ() + 0.5)
               .expand((double)var7.getXOffset() * var17, (double)var7.getYOffset() * var17, (double)var7.getZOffset() * var17)
         );
         double var8 = var17 - var5;
         if (var8 > 0.0) {
            List var10 = this.world.getEntitiesWithinAABBExcludingEntity(this, this.getBoundingBox());
            if (!var10.isEmpty()) {
               for (ЪЮ var12 : var10) {
                  if (!(var12 instanceof 弟к) && !var12.noClip) {
                     var12.move(弟А.SHULKER, new Ды(var8 * (double)var7.getXOffset(), var8 * (double)var7.getYOffset(), var8 * (double)var7.getZOffset()));
                  }
               }
            }
         }
      }
   }

   @Override
   public void setPosition(double var1, double var3, double var5) {
      super.setPosition(var1, var3, var5);
      if (this.dataManager != null && this.ticksExisted != 0) {
         Optional var7 = (Optional)this.dataManager.get(ATTACHED_BLOCK_POS);
         Optional var8 = Optional.of(new цМ(var1, var3, var5));
         if (!var8.equals(var7)) {
            this.dataManager.set(ATTACHED_BLOCK_POS, var8);
            this.dataManager.set(PEEK_TICK, (byte)0);
            this.isAirBorne = true;
         }
      }
   }

   public 弟l getAttachmentFacing() {
      return (弟l)this.dataManager.get(ATTACHED_FACE);
   }

   public boolean isAttachedToBlock() {
      return this.currentAttachmentPosition != null && this.getAttachmentPos() != null;
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(ATTACHED_FACE, 弟l.DOWN);
      this.dataManager.register(ATTACHED_BLOCK_POS, Optional.empty());
      this.dataManager.register(PEEK_TICK, (byte)0);
      this.dataManager.register(COLOR, (byte)16);
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return 0.5F;
   }

   @Override
   public А衣 getSoundCategory() {
      return А衣.HOSTILE;
   }

   public цМ getAttachmentPos() {
      return (цМ)((Optional)this.dataManager.get(ATTACHED_BLOCK_POS)).orElse((цМ)null);
   }

   public void updateArmorModifier(int var1) {
      if (!this.world.isRemote) {
         this.getAttribute(Эч.ARMOR).removeModifier(COVERED_ARMOR_BONUS_MODIFIER);
         if (var1 == 0) {
            this.getAttribute(Эч.ARMOR).applyPersistentModifier(COVERED_ARMOR_BONUS_MODIFIER);
            this.playSound(фы.ENTITY_SHULKER_CLOSE, 1.0F, 1.0F);
         } else {
            this.playSound(фы.ENTITY_SHULKER_OPEN, 1.0F, 1.0F);
         }
      }

      this.dataManager.set(PEEK_TICK, (byte)var1);
   }

   @Override
   public void notifyDataManagerChange(чщ var1) {
      if (ATTACHED_BLOCK_POS.equals(var1) && this.world.isRemote && !this.isPassenger()) {
         цМ var2 = this.getAttachmentPos();
         if (var2 != null) {
            if (this.currentAttachmentPosition == null) {
               this.currentAttachmentPosition = var2;
            } else {
               this.clientSideTeleportInterpolation = 6;
            }

            this.forceSetPosition((double)var2.getX() + 0.5, (double)var2.getY(), (double)var2.getZ() + 0.5);
         }
      }

      super.notifyDataManagerChange(var1);
   }

   private boolean func_234298_a_(цМ var1, 弟l var2) {
      return this.world.isDirectionSolid(var1.offset(var2), this, var2.getOpposite())
         && this.world.hasNoCollisions(this, о2.getOpenedCollisionBox(var1, var2.getOpposite()));
   }

   @Override
   public void applyEntityCollision(ЪЮ var1) {
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.dataManager.set(ATTACHED_FACE, 弟l.byIndex(var1.getByte("AttachFace")));
      this.dataManager.set(PEEK_TICK, var1.getByte("Peek"));
      this.dataManager.set(COLOR, var1.getByte("Color"));
      if (var1.contains("APX")) {
         int var2 = var1.getInt("APX");
         int var3 = var1.getInt("APY");
         int var4 = var1.getInt("APZ");
         this.dataManager.set(ATTACHED_BLOCK_POS, Optional.of(new цМ(var2, var3, var4)));
      } else {
         this.dataManager.set(ATTACHED_BLOCK_POS, Optional.empty());
      }
   }

   @Override
   public void setPositionAndRotationDirect(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.newPosRotationIncrements = 0;
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return this.isClosed() ? фы.ENTITY_SHULKER_HURT_CLOSED : фы.ENTITY_SHULKER_HURT;
   }

   public int getClientTeleportInterp() {
      return this.clientSideTeleportInterpolation;
   }
}
