package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.function.Predicate;

public class тС extends Юо implements Predicate {
   int idleTime;
   long taskCooldown;
   List farmableBlocks = Lists.newArrayList();
   цМ field_220422_a;

   protected boolean shouldContinueExecuting(Oм var1, йИ var2, long var3) {
      return this.idleTime < 200;
   }

   protected void resetTask(Oм var1, йИ var2, long var3) {
      var2.getBrain().removeMemory(кы.LOOK_TARGET);
      var2.getBrain().removeMemory(кы.WALK_TARGET);
      this.idleTime = 0;
      this.taskCooldown = var3 + 40L;
   }

   private boolean isValidPosForFarming(цМ var1, Oм var2) {
      йщ var3 = var2.getBlockState(var1);
      Лм var4 = var3.getBlock();
      Лм var5 = var2.getBlockState(var1.down()).getBlock();
      return var4 instanceof Йк && ((Йк)var4).isMaxAge(var3) || var3.isAir() && var5 instanceof 6А;
   }

   public тС() {
      super(ImmutableMap.of(кы.LOOK_TARGET, ро.VALUE_ABSENT, кы.WALK_TARGET, ро.VALUE_ABSENT, кы.SECONDARY_JOB_SITE, ро.VALUE_PRESENT));
   }

   protected boolean shouldExecute(Oм var1, йИ var2) {
      if (!var1.getGameRules().getBoolean(вЯ.MOB_GRIEFING)) {
         return false;
      } else if (var2.getVillagerData().getProfession() != СХ.FARMER) {
         return false;
      } else {
         цМ$Л var3 = var2.getPosition().toMutable();
         this.farmableBlocks.clear();

         for (int var4 = -1; var4 <= 1; var4++) {
            for (int var5 = -1; var5 <= 1; var5++) {
               for (int var6 = -1; var6 <= 1; var6++) {
                  var3.setPos(var2.getPosX() + (double)var4, var2.getPosY() + (double)var5, var2.getPosZ() + (double)var6);
                  if (this.isValidPosForFarming(var3, var1)) {
                     this.farmableBlocks.add(new цМ(var3));
                  }
               }
            }
         }

         this.field_220422_a = this.getNextPosForFarming(var1);
         return this.field_220422_a != null;
      }
   }

   protected void updateTask(Oм var1, йИ var2, long var3) {
      if (this.field_220422_a == null || this.field_220422_a.withinDistance(var2.getPositionVec(), 1.0)) {
         if (this.field_220422_a != null && var3 > this.taskCooldown) {
            йщ var5 = var1.getBlockState(this.field_220422_a);
            Лм var6 = var5.getBlock();
            Лм var7 = var1.getBlockState(this.field_220422_a.down()).getBlock();
            if (var6 instanceof Йк && ((Йк)var6).isMaxAge(var5)) {
               var1.destroyBlock(this.field_220422_a, true, var2);
            }

            if (var5.isAir() && var7 instanceof 6А && var2.isFarmItemInInventory()) {
               ыO var8 = var2.getVillagerInventory();

               for (int var9 = 0; var9 < var8.getSizeInventory(); var9++) {
                  мЕ var10 = var8.getStackInSlot(var9);
                  boolean var11 = false;
                  if (!var10.isEmpty()) {
                     if (var10.getItem() == оТ.WHEAT_SEEDS) {
                        var1.setBlockState(this.field_220422_a, Рщ.WHEAT.getDefaultState(), 3);
                        var11 = true;
                     } else if (var10.getItem() == оТ.POTATO) {
                        var1.setBlockState(this.field_220422_a, Рщ.POTATOES.getDefaultState(), 3);
                        var11 = true;
                     } else if (var10.getItem() == оТ.CARROT) {
                        var1.setBlockState(this.field_220422_a, Рщ.CARROTS.getDefaultState(), 3);
                        var11 = true;
                     } else if (var10.getItem() == оТ.BEETROOT_SEEDS) {
                        var1.setBlockState(this.field_220422_a, Рщ.BEETROOTS.getDefaultState(), 3);
                        var11 = true;
                     }
                  }

                  if (var11) {
                     var1.playSound(
                        (М3)null,
                        (double)this.field_220422_a.getX(),
                        (double)this.field_220422_a.getY(),
                        (double)this.field_220422_a.getZ(),
                        фы.ITEM_CROP_PLANT,
                        А衣.BLOCKS,
                        1.0F,
                        1.0F
                     );
                     var10.shrink(1);
                     if (var10.isEmpty()) {
                        var8.setInventorySlotContents(var9, мЕ.EMPTY);
                     }
                     break;
                  }
               }
            }

            if (var6 instanceof Йк && !((Йк)var6).isMaxAge(var5)) {
               this.farmableBlocks.remove(this.field_220422_a);
               this.field_220422_a = this.getNextPosForFarming(var1);
               if (this.field_220422_a != null) {
                  this.taskCooldown = var3 + 20L;
                  var2.getBrain().setMemory(кы.WALK_TARGET, new lИ(new Вл(this.field_220422_a), 0.5F, 1));
                  var2.getBrain().setMemory(кы.LOOK_TARGET, new Вл(this.field_220422_a));
               }
            }
         }

         this.idleTime++;
      }
   }

   private цМ getNextPosForFarming(Oм var1) {
      return this.farmableBlocks.isEmpty() ? null : (цМ)this.farmableBlocks.get(var1.getRandom().nextInt(this.farmableBlocks.size()));
   }

   protected void startExecuting(Oм var1, йИ var2, long var3) {
      if (var3 > this.taskCooldown && this.field_220422_a != null) {
         var2.getBrain().setMemory(кы.LOOK_TARGET, new Вл(this.field_220422_a));
         var2.getBrain().setMemory(кы.WALK_TARGET, new lИ(new Вл(this.field_220422_a), 0.5F, 1));
      }
   }
}
