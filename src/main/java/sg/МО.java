package sg;

import catlavan.event.EventBus;
import catlavan.module.world.BlockFilterSetting;
import catlavan.network.PacketData;
import catlavan.util.BiConsumerImpl;
import catlavan.util.EntityConsumerNode;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class МО implements ЩЧ, Вр, O0, ю3, ют$西, В8, щ弟, ыД, да, Фх, ТУ, AutoCloseable, 西Б {
   西ж mc;
   int currentPlayerItem;
   Нг connection;
   ТШ currentGameType;
   цМ currentBlock = new цМ(-1, -1, -1);
   мЕ currentItemHittingBlock = мЕ.EMPTY;
   ТШ field_239166_k_;
   Object2ObjectLinkedOpenHashMap unacknowledgedDiggingPackets;
   boolean isHittingBlock;
   float curBlockDamageMP;
   int snapTicks;
   Logger LOGGER;
   int blockHitDelay;
   float stepSoundTickCounter;

   public void syncCurrentPlayItem() {
      int var1 = this.mc.player.inventory.currentItem;
      if (var1 != this.currentPlayerItem) {
         this.currentPlayerItem = var1;
         this.connection.sendPacket(new чЛ(this.currentPlayerItem));
      }
   }

   public boolean isNotCreative() {
      return !this.currentGameType.isCreative();
   }

   public мЕ windowClick(int var1, int var2, int var3, ММ var4, мЕ var5, М3 var6) {
      short var7 = var6.openContainer.getNextTransactionID(var6.inventory);
      мЕ var8 = var6.openContainer.slotClick(var2, var3, var4, var6);
      this.connection.sendPacket(new Ьц(var1, var2, var3, var4, var5, var7));
      return var8;
   }

   public boolean isSpectatorMode() {
      return this.currentGameType == ТШ.SPECTATOR;
   }

   public _8 interactWithEntity(М3 var1, ЪЮ var2, пк var3, ф var4) {
      this.syncCurrentPlayItem();
      Ды var5 = var3.getHitVec().subtract(var2.getPosX(), var2.getPosY(), var2.getPosZ());
      this.connection.sendPacket(new 1с(var2, var4, var5, var1.isSneaking()));
      return this.currentGameType == ТШ.SPECTATOR ? _8.PASS : var2.applyPlayerInteraction(var1, var5, var4);
   }

   public boolean isRidingHorse() {
      return this.mc.player.isPassenger() && this.mc.player.getRidingEntity() instanceof У6;
   }

   public float getBlockReachDistance() {
      return this.currentGameType.isCreative() ? 5.0F : 4.5F;
   }

   public МО(西ж var1, Нг var2) {
      this.currentGameType = ТШ.SURVIVAL;
      this.field_239166_k_ = ТШ.NOT_SET;
      this.unacknowledgedDiggingPackets = new Object2ObjectLinkedOpenHashMap();
      this.mc = var1;
      this.connection = var2;
   }

   public boolean onPlayerDestroyBlock(цМ var1) {
      if (this.mc.player.blockActionRestricted(this.mc.world, var1, this.currentGameType)) {
         return false;
      } else {
         Э诶 var2 = this.mc.world;
         йщ var3 = var2.getBlockState(var1);
         if (!this.mc.player.getHeldItemMainhand().getItem().canPlayerBreakBlockWhileHolding(var3, var2, var1, this.mc.player)) {
            return false;
         } else {
            Лм var4 = var3.getBlock();
            if ((var4 instanceof ЗМ || var4 instanceof 3Ф || var4 instanceof т衣) && !this.mc.player.canUseCommandBlock()) {
               return false;
            } else if (var3.isAir()) {
               return false;
            } else {
               var4.onBlockHarvested(var2, var1, var3, this.mc.player);
               Сй var5 = var2.getFluidState(var1);
               boolean var6 = var2.setBlockState(var1, var5.getBlockState(), 11);
               if (var6) {
                  var4.onPlayerDestroy(var2, var1, var3);
               }

               return var6;
            }
         }
      }
   }

   public void setPlayerCapabilities(М3 var1) {
      this.currentGameType.configurePlayerCapabilities(var1.abilities);
   }

   public void onStoppedUsingItem(М3 var1) {
      this.syncCurrentPlayItem();
      this.connection.sendPacket(new а4(必И.RELEASE_USE_ITEM, цМ.ZERO, 弟l.DOWN));
      var1.stopActiveHand();
   }

   public void sendEnchantPacket(int var1, int var2) {
      this.connection.sendPacket(new иД(var1, var2));
   }

   public void resetBlockRemoving() {
      if (this.isHittingBlock) {
         йщ var1 = this.mc.world.getBlockState(this.currentBlock);
         this.mc.getTutorial().onHitBlock(this.mc.world, this.currentBlock, var1, -1.0F);
         this.sendDiggingPacket(必И.ABORT_DESTROY_BLOCK, this.currentBlock, 弟l.DOWN);
         this.isHittingBlock = false;
         this.curBlockDamageMP = 0.0F;
         this.mc.world.sendBlockBreakProgress(this.mc.player.getEntityId(), this.currentBlock, -1);
         this.mc.player.resetCooldown();
      }
   }

   public void attackEntity(М3 var1, ЪЮ var2) {
      this.snapTicks = 0;
      EventBus.post(new EntityConsumerNode(var2));
      this.syncCurrentPlayItem();
      this.connection.sendPacket(new 1с(var2, var1.isSneaking()));
      if (this.currentGameType != ТШ.SPECTATOR) {
         var1.attackTargetEntityWithCurrentItem(var2);
         var1.resetCooldown();
      }
   }

   public void func_241675_a_(ТШ var1) {
      this.field_239166_k_ = var1;
   }

   public _8 processRightClick(М3 var1, Вг var2, ф var3) {
      if (this.currentGameType == ТШ.SPECTATOR) {
         return _8.PASS;
      } else {
         this.syncCurrentPlayItem();
         this.connection.sendPacket(new ъй(var3));
         мЕ var4 = var1.getHeldItem(var3);
         if (var1.getCooldownTracker().hasCooldown(var4.getItem())) {
            return _8.PASS;
         } else {
            int var5 = var4.getCount();
            ащ var6 = var4.useItemRightClick(var2, var1, var3);
            мЕ var7 = (мЕ)var6.getResult();
            if (var7 != var4) {
               var1.setHeldItem(var3, var7);
            }

            return var6.getType();
         }
      }
   }

   private void sendDiggingPacket(必И var1, цМ var2, 弟l var3) {
      п7 var4 = this.mc.player;
      this.unacknowledgedDiggingPackets.put(Pair.of(var2, var1), var4.getPositionVec());
      this.connection.sendPacket(new а4(var1, var2, var3));
   }

   public void tick() {
      this.snapTicks++;
      this.syncCurrentPlayItem();
      if (this.connection.getNetworkManager().isChannelOpen()) {
         this.connection.getNetworkManager().tick();
      } else {
         this.connection.getNetworkManager().handleDisconnection();
      }
   }

   public ТШ getCurrentGameType() {
      return this.currentGameType;
   }

   public void pickItem(int var1) {
      this.connection.sendPacket(new ъТ(var1));
   }

   public static void Ыд() {
      LOGGER = LogManager.getLogger();
   }

   private boolean isHittingPosition(цМ var1) {
      мЕ var2 = this.mc.player.getHeldItemMainhand();
      boolean var3 = this.currentItemHittingBlock.isEmpty() && var2.isEmpty();
      if (!this.currentItemHittingBlock.isEmpty() && !var2.isEmpty()) {
         var3 = var2.getItem() == this.currentItemHittingBlock.getItem()
            && мЕ.areItemStackTagsEqual(var2, this.currentItemHittingBlock)
            && (var2.isDamageable() || var2.getDamage() == this.currentItemHittingBlock.getDamage());
      }

      return var1.equals(this.currentBlock) && var3;
   }

   public мЕ windowClick(int var1, int var2, int var3, ММ var4, М3 var5) {
      short var6 = var5.openContainer.getNextTransactionID(var5.inventory);
      мЕ var7 = var5.openContainer.slotClick(var2, var3, var4, var5);
      PacketData var8 = new PacketData(var1, var2, var3, var4, var7, var6);
      EventBus.post(var8);
      if (!var8.isCancelled()) {
         this.connection.sendPacket(new Ьц(var8.getX(), var8.method6259(), var8.getCount(), var8.getDirection(), var8.getType(), var8.getSlot()));
      }

      return var7;
   }

   public boolean clickBlock(цМ var1, 弟l var2) {
      if (this.mc.player.blockActionRestricted(this.mc.world, var1, this.currentGameType)) {
         return false;
      } else if (!this.mc.world.getWorldBorder().contains(var1)) {
         return false;
      } else {
         if (this.currentGameType.isCreative()) {
            йщ var3 = this.mc.world.getBlockState(var1);
            this.mc.getTutorial().onHitBlock(this.mc.world, var1, var3, 1.0F);
            this.sendDiggingPacket(必И.START_DESTROY_BLOCK, var1, var2);
            this.onPlayerDestroyBlock(var1);
            this.blockHitDelay = 5;
         } else if (!this.isHittingBlock || !this.isHittingPosition(var1)) {
            if (this.isHittingBlock) {
               this.sendDiggingPacket(必И.ABORT_DESTROY_BLOCK, this.currentBlock, var2);
            }

            йщ var5 = this.mc.world.getBlockState(var1);
            this.mc.getTutorial().onHitBlock(this.mc.world, var1, var5, 0.0F);
            this.sendDiggingPacket(必И.START_DESTROY_BLOCK, var1, var2);
            boolean var4 = !var5.isAir();
            if (var4 && this.curBlockDamageMP == 0.0F) {
               var5.onBlockClicked(this.mc.world, var1, this.mc.player);
            }

            if (var4 && var5.getPlayerRelativeBlockHardness(this.mc.player, this.mc.player.world, var1) >= 1.0F) {
               this.onPlayerDestroyBlock(var1);
            } else {
               this.isHittingBlock = true;
               this.currentBlock = var1;
               this.currentItemHittingBlock = this.mc.player.getHeldItemMainhand();
               this.curBlockDamageMP = 0.0F;
               this.stepSoundTickCounter = 0.0F;
               this.mc.world.sendBlockBreakProgress(this.mc.player.getEntityId(), this.currentBlock, (int)(this.curBlockDamageMP * 10.0F) - 1);
            }
         }

         return true;
      }
   }

   public boolean getIsHittingBlock() {
      return this.isHittingBlock;
   }

   public ТШ func_241822_k() {
      return this.field_239166_k_;
   }

   public void sendPlaceRecipePacket(int var1, иЙ var2, boolean var3) {
      this.connection.sendPacket(new эР(var1, var2, var3));
   }

   public void acknowledgePlayerDiggingReceived(Э诶 var1, цМ var2, йщ var3, 必И var4, boolean var5) {
      Ды var6 = (Ды)this.unacknowledgedDiggingPackets.remove(Pair.of(var2, var4));
      йщ var7 = var1.getBlockState(var2);
      if ((var6 == null || !var5 || var4 != 必И.START_DESTROY_BLOCK && var7 != var3) && var7 != var3) {
         var1.invalidateRegionAndSetBlock(var2, var3);
         п7 var8 = this.mc.player;
         if (var6 != null && var1 == var8.world && var8.func_242278_a(var2, var3)) {
            var8.func_242281_f(var6.x, var6.y, var6.z);
         }
      }

      while (this.unacknowledgedDiggingPackets.size() >= 50) {
         Pair var9 = (Pair)this.unacknowledgedDiggingPackets.firstKey();
         this.unacknowledgedDiggingPackets.removeFirst();
         LOGGER.error("Too many unacked block actions, dropping " + var9);
      }
   }

   public void setGameType(ТШ var1) {
      if (var1 != this.currentGameType) {
         this.field_239166_k_ = this.currentGameType;
      }

      this.currentGameType = var1;
      this.currentGameType.configurePlayerCapabilities(this.mc.player.abilities);
   }

   public boolean onPlayerDamageBlock(цМ var1, 弟l var2) {
      this.syncCurrentPlayItem();
      if (this.blockHitDelay > 0) {
         this.blockHitDelay--;
         return true;
      } else if (this.currentGameType.isCreative() && this.mc.world.getWorldBorder().contains(var1)) {
         this.blockHitDelay = 5;
         йщ var5 = this.mc.world.getBlockState(var1);
         this.mc.getTutorial().onHitBlock(this.mc.world, var1, var5, 1.0F);
         this.sendDiggingPacket(必И.START_DESTROY_BLOCK, var1, var2);
         this.onPlayerDestroyBlock(var1);
         return true;
      } else if (this.isHittingPosition(var1)) {
         йщ var3 = this.mc.world.getBlockState(var1);
         if (var3.isAir()) {
            this.isHittingBlock = false;
            return false;
         } else {
            this.curBlockDamageMP = this.curBlockDamageMP + var3.getPlayerRelativeBlockHardness(this.mc.player, this.mc.player.world, var1);
            if (this.stepSoundTickCounter % 4.0F == 0.0F) {
               诶ш var4 = var3.getSoundType();
               this.mc.getSoundHandler().play(new цъ(var4.getHitSound(), А衣.BLOCKS, (var4.getVolume() + 1.0F) / 8.0F, var4.getPitch() * 0.5F, var1));
            }

            this.stepSoundTickCounter++;
            this.mc.getTutorial().onHitBlock(this.mc.world, var1, var3, УХ.clamp(this.curBlockDamageMP, 0.0F, 1.0F));
            if (this.curBlockDamageMP >= 1.0F) {
               this.isHittingBlock = false;
               this.sendDiggingPacket(必И.STOP_DESTROY_BLOCK, var1, var2);
               this.onPlayerDestroyBlock(var1);
               this.curBlockDamageMP = 0.0F;
               this.stepSoundTickCounter = 0.0F;
               this.blockHitDelay = 5;
            }

            this.mc.world.sendBlockBreakProgress(this.mc.player.getEntityId(), this.currentBlock, (int)(this.curBlockDamageMP * 10.0F) - 1);
            return true;
         }
      } else {
         return this.clickBlock(var1, var2);
      }
   }

   public boolean shouldDrawHUD() {
      return this.currentGameType.isSurvivalOrAdventure();
   }

   public _8 processRightClickBlock(п7 var1, Э诶 var2, ф var3, 8衣 var4) {
      this.syncCurrentPlayItem();
      цМ var5 = var4.getPos();
      if (!this.mc.world.getWorldBorder().contains(var5)) {
         return _8.FAIL;
      } else {
         мЕ var6 = var1.getHeldItem(var3);
         if (this.currentGameType == ТШ.SPECTATOR) {
            this.connection.sendPacket(new 5Ъ(var3, var4));
            return _8.SUCCESS;
         } else {
            boolean var7 = !var1.getHeldItemMainhand().isEmpty() || !var1.getHeldItemOffhand().isEmpty();
            boolean var8 = var1.isSecondaryUseActive() && var7;
            йщ var9 = var2.getBlockState(var5);
            BlockFilterSetting var10 = BiConsumerImpl.й.module12;
            boolean var11 = var10 != null && var10.enabled && (!var10.onlyWithAuraSetting.getValue() || BiConsumerImpl.й.module0.enabled);
            if (var11 && !var8 && var10.matchesBlockState(var9)) {
               return _8.FAIL;
            } else {
               if (!var8) {
                  _8 var12 = var9.onBlockActivated(var2, var1, var3, var4);
                  if (var12.isSuccessOrConsume()) {
                     this.connection.sendPacket(new 5Ъ(var3, var4));
                     return var12;
                  }
               }

               this.connection.sendPacket(new 5Ъ(var3, var4));
               if (!var6.isEmpty() && !var1.getCooldownTracker().hasCooldown(var6.getItem())) {
                  西П var15 = new 西П(var1, var3, var4);
                  _8 var13;
                  if (this.currentGameType.isCreative()) {
                     int var14 = var6.getCount();
                     var13 = var6.onItemUse(var15);
                     var6.setCount(var14);
                  } else {
                     var13 = var6.onItemUse(var15);
                  }

                  return var13;
               } else {
                  return _8.PASS;
               }
            }
         }
      }
   }

   public void sendPacketDropItem(мЕ var1) {
      if (this.currentGameType.isCreative() && !var1.isEmpty()) {
         this.connection.sendPacket(new ФФ(-1, var1));
      }
   }

   public _8 interactWithEntity(М3 var1, ЪЮ var2, ф var3) {
      this.syncCurrentPlayItem();
      this.connection.sendPacket(new 1с(var2, var3, var1.isSneaking()));
      return this.currentGameType == ТШ.SPECTATOR ? _8.PASS : var1.interactOn(var2, var3);
   }

   public boolean isInCreativeMode() {
      return this.currentGameType.isCreative();
   }

   public п7 createPlayer(Э诶 var1, ХЗ var2, йЖ var3) {
      return this.func_239167_a_(var1, var2, var3, false, false);
   }

   public п7 func_239167_a_(Э诶 var1, ХЗ var2, йЖ var3, boolean var4, boolean var5) {
      return new п7(this.mc, var1, this.connection, var2, var3, var4, var5);
   }

   public boolean extendedReach() {
      return this.currentGameType.isCreative();
   }

   public boolean gameIsSurvivalOrAdventure() {
      return this.currentGameType.isSurvivalOrAdventure();
   }

   public void sendSlotPacket(мЕ var1, int var2) {
      if (this.currentGameType.isCreative()) {
         this.connection.sendPacket(new ФФ(var2, var1));
      }
   }

   public void updateController() {
   }
}
