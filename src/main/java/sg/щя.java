package sg;

import catlavan.event.EventBus;
import catlavan.util.ComparableNode;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public abstract class щя implements Ж弟 {
   до lootTable;
   щЩ material;
   boolean canCollide;
   float blastResistance;
   boolean ticksRandomly;
   诶ш soundType;
   float slipperiness;
   float speedFactor;
   float jumpFactor;
   boolean variableOpacity;
   щя$ф properties;
   弟l[] UPDATE_ORDER;

   public щя$Л getOffsetType() {
      return щя$Л.NONE;
   }

   public Сй getFluidState(йщ var1) {
      return яЙ.EMPTY.getDefaultState();
   }

   public boolean hasComparatorInputOverride(йщ var1) {
      return false;
   }

   public final до getLootTable() {
      if (this.lootTable == null) {
         до var1 = 2У.BLOCK.getKey(this.getSelf());
         this.lootTable = new до(var1.getNamespace(), "blocks/" + var1.getPath());
      }

      return this.lootTable;
   }

   public void onBlockClicked(йщ var1, Вг var2, цМ var3, М3 var4) {
   }

   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return var1;
   }

   public void spawnAdditionalDrops(йщ var1, Oм var2, цМ var3, мЕ var4) {
   }

   public boolean isTransparent(йщ var1) {
      return false;
   }

   public щя(щя$ф var1) {
      this.material = var1.material;
      this.canCollide = var1.blocksMovement;
      this.lootTable = var1.lootTable;
      this.blastResistance = var1.resistance;
      this.ticksRandomly = var1.ticksRandomly;
      this.soundType = var1.soundType;
      this.slipperiness = var1.slipperiness;
      this.speedFactor = var1.speedFactor;
      this.jumpFactor = var1.jumpFactor;
      this.variableOpacity = var1.variableOpacity;
      this.properties = var1;
   }

   public void onReplaced(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (this.isTileEntityProvider() && !var1.isIn(var4.getBlock())) {
         var2.removeTileEntity(var3);
      }
   }

   public boolean eventReceived(йщ var1, Вг var2, цМ var3, int var4, int var5) {
      return false;
   }

   public void onEntityCollision(йщ var1, Вг var2, цМ var3, ЪЮ var4) {
   }

   public int getStrongPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return 0;
   }

   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return OЯ.fullCube();
   }

   public boolean canProvidePower(йщ var1) {
      return false;
   }

   public Чг getMaterialColor() {
      return (Чг)this.properties.blockColors.apply(this.getSelf().getDefaultState());
   }

   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      return true;
   }

   public int getOpacity(йщ var1, O0 var2, цМ var3) {
      if (var1.isOpaqueCube(var2, var3)) {
         return var2.getMaxLightLevel();
      } else {
         return var1.propagatesSkylightDown(var2, var3) ? 0 : 1;
      }
   }

   public static void ЛВ() {
      UPDATE_ORDER = new 弟l[]{弟l.WEST, 弟l.EAST, 弟l.NORTH, 弟l.SOUTH, 弟l.DOWN, 弟l.UP};
   }

   public Б9 getPushReaction(йщ var1) {
      return this.material.getPushReaction();
   }

   public boolean isReplaceable(йщ var1, Рм var2) {
      return this.material.isReplaceable() && (var2.getItem().isEmpty() || var2.getItem().getItem() != this.asItem());
   }

   public void neighborChanged(йщ var1, Вг var2, цМ var3, Лм var4, цМ var5, boolean var6) {
      Э9.func_218806_a(var2, var3);
   }

   public йщ mirror(йщ var1, СЮ var2) {
      return var1;
   }

   public 9Ы getRaytraceShape(йщ var1, O0 var2, цМ var3) {
      return OЯ.empty();
   }

   public float getPlayerRelativeBlockHardness(йщ var1, М3 var2, O0 var3, цМ var4) {
      float var5 = var1.getBlockHardness(var3, var4);
      if (var5 == -1.0F) {
         return 0.0F;
      } else {
         int var6 = var2.func_234569_d_(var1) ? 30 : 100;
         return var2.getDigSpeed(var1) / var5 / (float)var6;
      }
   }

   public boolean isSideInvisible(йщ var1, йщ var2, 弟l var3) {
      return false;
   }

   public float getAmbientOcclusionLightValue(йщ var1, O0 var2, цМ var3) {
      return var1.hasOpaqueCollisionShape(var2, var3) ? 0.2F : 1.0F;
   }

   public final boolean isTileEntityProvider() {
      return this instanceof 4ь;
   }

   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      switch (щя$Б.$SwitchMap$net$minecraft$pathfinding$PathType[var4.ordinal()]) {
         case 1:
            return !var1.hasOpaqueCollisionShape(var2, var3);
         case 2:
            return var2.getFluidState(var3).isTagged(оI.WATER);
         case 3:
            return !var1.hasOpaqueCollisionShape(var2, var3);
         default:
            return false;
      }
   }

   public 9Ы getRenderShape(йщ var1, O0 var2, цМ var3) {
      return var1.getShape(var2, var3);
   }

   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
   }

   public int getComparatorInputOverride(йщ var1, Вг var2, цМ var3) {
      return 0;
   }

   public Л4 getContainer(йщ var1, Вг var2, цМ var3) {
      return null;
   }

   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
   }

   public long getPositionRandom(йщ var1, цМ var2) {
      return УХ.getPositionRandom(var2);
   }

   public List getDrops(йщ var1, 9O$ж var2) {
      до var3 = this.getLootTable();
      if (var3 == У2.EMPTY) {
         return Collections.emptyList();
      } else {
         9O var4 = var2.withParameter(西т.BLOCK_STATE, var1).build(0у.BLOCK);
         Oм var5 = var4.getWorld();
         ЬО var6 = var5.getServer().getLootTableManager().getLootTableFromLocation(var3);
         return var6.generate(var4);
      }
   }

   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      return _8.PASS;
   }

   @Override
   public abstract ф9 asItem();

   public 9Ы getRayTraceShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return this.getCollisionShape(var1, var2, var3, var4);
   }

   public 9Ы getCollisionShape(йщ var1, O0 var2, цМ var3) {
      return this.getCollisionShape(var1, var2, var3, 弟н.dummy());
   }

   public йщ rotate(йщ var1, Х9 var2) {
      return var1;
   }

   public void onProjectileCollision(Вг var1, йщ var2, 8衣 var3, Щ7 var4) {
   }

   public void randomTick(йщ var1, Oм var2, цМ var3, Random var4) {
      this.tick(var1, var2, var3, var4);
   }

   public int getWeakPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return 0;
   }

   public void updateDiagonalNeighbors(йщ var1, 西Б var2, цМ var3, int var4, int var5) {
   }

   protected abstract Лм getSelf();

   public ЪН getRenderType(йщ var1) {
      return ЪН.MODEL;
   }

   public 9Ы getCollisionShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      ComparableNode var5 = new ComparableNode(var3);
      EventBus.post(var5);
      return !var5.isCancelled() && this.canCollide ? var1.getShape(var2, var3) : OЯ.empty();
   }

   public boolean isReplaceable(йщ var1, Хц var2) {
      return this.material.isReplaceable() || !this.material.isSolid();
   }
}
