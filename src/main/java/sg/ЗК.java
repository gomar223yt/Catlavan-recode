package sg;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Random;

public class ЗК extends ЪЮ implements Ащ, Чй {
   чщ ORIGIN;
   йщ fallTile = Рщ.SAND.getDefaultState();
   lЦ dataManager;
   boolean removed;
   boolean shouldDropItem = true;
   int fallHurtMax = 40;
   float fallHurtAmount = 2.0F;
   int fallTime;
   Вг world;
   double prevPosX;
   double prevPosY;
   double prevPosZ;
   boolean onGround;
   boolean dontSetBlock;
   ЛЛ tileEntityData;
   boolean hurtEntities;
   Random rand;
   boolean preventEntitySpawning;

   public static void АI() {
      ORIGIN = lЦ.createKey(ЗК.class, КМ.BLOCK_POS);
   }

   @Override
   public void fillCrashReport(西Ъ var1) {
      super.fillCrashReport(var1);
      var1.addDetail("Immitating BlockState", this.fallTile.toString());
   }

   public цМ getOrigin() {
      return (цМ)this.dataManager.get(ORIGIN);
   }

   @Override
   protected void registerData() {
      this.dataManager.register(ORIGIN, цМ.ZERO);
   }

   public void setOrigin(цМ var1) {
      this.dataManager.set(ORIGIN, var1);
   }

   @Override
   public boolean canBeCollidedWith() {
      return !this.removed;
   }

   public ЗК(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public Вя createSpawnPacket() {
      return new хЩ(this, Лм.getStateId(this.getBlockState()));
   }

   @Override
   protected boolean canTriggerWalking() {
      return false;
   }

   @Override
   public void tick() {
      if (this.fallTile.isAir()) {
         this.remove();
      } else {
         Лм var1 = this.fallTile.getBlock();
         if (this.fallTime++ == 0) {
            цМ var2 = this.getPosition();
            if (this.world.getBlockState(var2).isIn(var1)) {
               this.world.removeBlock(var2, false);
            } else if (!this.world.isRemote) {
               this.remove();
               return;
            }
         }

         if (!this.hasNoGravity()) {
            this.setMotion(this.getMotion().add(0.0, -0.04, 0.0));
         }

         this.move(弟А.SELF, this.getMotion());
         if (!this.world.isRemote) {
            цМ var16 = this.getPosition();
            boolean var3 = this.fallTile.getBlock() instanceof Лх;
            boolean var4 = var3 && this.world.getFluidState(var16).isTagged(оI.WATER);
            double var5 = this.getMotion().lengthSquared();
            if (var3 && var5 > 1.0) {
               8衣 var7 = this.world
                  .rayTraceBlocks(new жФ(new Ды(this.prevPosX, this.prevPosY, this.prevPosZ), this.getPositionVec(), Тк.COLLIDER, Л.SOURCE_ONLY, this));
               if (var7.getType() != ч7.MISS && this.world.getFluidState(var7.getPos()).isTagged(оI.WATER)) {
                  var16 = var7.getPos();
                  var4 = true;
               }
            }

            if (!this.onGround && !var4) {
               if (!this.world.isRemote && (this.fallTime > 100 && (var16.getY() < 1 || var16.getY() > 256) || this.fallTime > 600)) {
                  if (this.shouldDropItem && this.world.getGameRules().getBoolean(вЯ.DO_ENTITY_DROPS)) {
                     this.entityDropItem(var1);
                  }

                  this.remove();
               }
            } else {
               йщ var17 = this.world.getBlockState(var16);
               this.setMotion(this.getMotion().mul(0.7, -0.5, 0.7));
               if (!var17.isIn(Рщ.MOVING_PISTON)) {
                  this.remove();
                  if (this.dontSetBlock) {
                     if (var1 instanceof ЕК) {
                        ((ЕК)var1).onBroken(this.world, var16, this);
                     }
                  } else {
                     boolean var8 = var17.isReplaceable(new жш(this.world, var16, 弟l.DOWN, мЕ.EMPTY, 弟l.UP));
                     boolean var9 = ЕК.canFallThrough(this.world.getBlockState(var16.down())) && (!var3 || !var4);
                     boolean var10 = this.fallTile.isValidPosition(this.world, var16) && !var9;
                     if (var8 && var10) {
                        if (this.fallTile.hasProperty(Бм.WATERLOGGED) && this.world.getFluidState(var16).getFluid() == яЙ.WATER) {
                           this.fallTile = (йщ)this.fallTile.with(Бм.WATERLOGGED, Boolean.valueOf(true));
                        }

                        if (!this.world.setBlockState(var16, this.fallTile, 3)) {
                           if (this.shouldDropItem && this.world.getGameRules().getBoolean(вЯ.DO_ENTITY_DROPS)) {
                              this.entityDropItem(var1);
                           }
                        } else {
                           if (var1 instanceof ЕК) {
                              ((ЕК)var1).onEndFalling(this.world, var16, this.fallTile, var17, this);
                           }

                           if (this.tileEntityData != null && var1 instanceof 4ь) {
                              ев var11 = this.world.getTileEntity(var16);
                              if (var11 != null) {
                                 ЛЛ var12 = var11.write(new ЛЛ());

                                 for (String var14 : this.tileEntityData.keySet()) {
                                    衣弟 var15 = this.tileEntityData.get(var14);
                                    if (!"x".equals(var14) && !"y".equals(var14) && !"z".equals(var14)) {
                                       var12.put(var14, var15.copy());
                                    }
                                 }

                                 var11.read(this.fallTile, var12);
                                 var11.markDirty();
                              }
                           }
                        }
                     } else if (this.shouldDropItem && this.world.getGameRules().getBoolean(вЯ.DO_ENTITY_DROPS)) {
                        this.entityDropItem(var1);
                     }
                  }
               }
            }
         }

         this.setMotion(this.getMotion().scale(0.98));
      }
   }

   @Override
   public boolean ignoreItemEntityData() {
      return true;
   }

   @Override
   protected void writeAdditional(ЛЛ var1) {
      var1.put("BlockState", ЦР.writeBlockState(this.fallTile));
      var1.putInt("Time", this.fallTime);
      var1.putBoolean("DropItem", this.shouldDropItem);
      var1.putBoolean("HurtEntities", this.hurtEntities);
      var1.putFloat("FallHurtAmount", this.fallHurtAmount);
      var1.putInt("FallHurtMax", this.fallHurtMax);
      if (this.tileEntityData != null) {
         var1.put("TileEntityData", this.tileEntityData);
      }
   }

   @Override
   public boolean canRenderOnFire() {
      return false;
   }

   public йщ getBlockState() {
      return this.fallTile;
   }

   @Override
   public boolean onLivingFall(float var1, float var2) {
      if (this.hurtEntities) {
         int var3 = УХ.ceil(var1 - 1.0F);
         if (var3 > 0) {
            ArrayList var4 = Lists.newArrayList(this.world.getEntitiesWithinAABBExcludingEntity(this, this.getBoundingBox()));
            boolean var5 = this.fallTile.isIn(Еи.ANVIL);
            ЪЭ var6 = var5 ? ЪЭ.ANVIL : ЪЭ.FALLING_BLOCK;

            for (ЪЮ var8 : var4) {
               var8.attackEntityFrom(var6, (float)Math.min(УХ.floor((float)var3 * this.fallHurtAmount), this.fallHurtMax));
            }

            if (var5 && (double)this.rand.nextFloat() < 0.05F + (double)var3 * 0.05) {
               йщ var9 = э衣.damage(this.fallTile);
               if (var9 == null) {
                  this.dontSetBlock = true;
               } else {
                  this.fallTile = var9;
               }
            }
         }
      }

      return false;
   }

   public ЗК(Вг var1, double var2, double var4, double var6, йщ var8) {
      this(1Х.FALLING_BLOCK, var1);
      this.fallTile = var8;
      this.preventEntitySpawning = true;
      this.setPosition(var2, var4 + (double)((1.0F - this.getHeight()) / 2.0F), var6);
      this.setMotion(Ды.ZERO);
      this.prevPosX = var2;
      this.prevPosY = var4;
      this.prevPosZ = var6;
      this.setOrigin(this.getPosition());
   }

   public Вг getWorldObj() {
      return this.world;
   }

   public void setHurtEntities(boolean var1) {
      this.hurtEntities = var1;
   }

   @Override
   public boolean canBeAttackedWithItem() {
      return false;
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      this.fallTile = ЦР.readBlockState(var1.getCompound("BlockState"));
      this.fallTime = var1.getInt("Time");
      if (var1.contains("HurtEntities", 99)) {
         this.hurtEntities = var1.getBoolean("HurtEntities");
         this.fallHurtAmount = var1.getFloat("FallHurtAmount");
         this.fallHurtMax = var1.getInt("FallHurtMax");
      } else if (this.fallTile.isIn(Еи.ANVIL)) {
         this.hurtEntities = true;
      }

      if (var1.contains("DropItem", 99)) {
         this.shouldDropItem = var1.getBoolean("DropItem");
      }

      if (var1.contains("TileEntityData", 10)) {
         this.tileEntityData = var1.getCompound("TileEntityData");
      }

      if (this.fallTile.isAir()) {
         this.fallTile = Рщ.SAND.getDefaultState();
      }
   }
}
