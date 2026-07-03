package sg;

import catlavan.module.render.AntiEffectsModule;
import catlavan.util.BiConsumerImpl;
import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.MapCodec;
import java.util.List;
import java.util.Random;
import java.util.function.Predicate;

public abstract class щя$И extends 必Э implements Comparable {
   Object instance;
   щя$西 cache;
   щЩ material;
   boolean requiresTool;
   boolean isSolid;
   Чг materialColor;
   щя$ы isNormalCube;
   float hardness;
   boolean isAir;
   boolean transparent;
   int lightLevel;
   щя$ы blocksVision;
   щя$ы blocksVisionChecker;
   щя$ы needsPostProcessing;
   щя$ы emissiveRendering;

   protected abstract йщ getSelf();

   public Лм getBlock() {
      return (Лм)this.instance;
   }

   public int getOpacity(O0 var1, цМ var2) {
      return this.cache != null ? this.cache.opacity : this.getBlock().getOpacity(this.getSelf(), var1, var2);
   }

   public щЩ getMaterial() {
      return this.material;
   }

   public boolean propagatesSkylightDown(O0 var1, цМ var2) {
      return this.cache != null ? this.cache.propagatesSkylightDown : this.getBlock().propagatesSkylightDown(this.getSelf(), var1, var2);
   }

   public boolean isIn(Лм var1) {
      return this.getBlock().matchesBlock(var1);
   }

   public int getWeakPower(O0 var1, цМ var2, 弟l var3) {
      return this.getBlock().getWeakPower(this.getSelf(), var1, var2, var3);
   }

   public boolean getRequiresTool() {
      return this.requiresTool;
   }

   public boolean canProvidePower() {
      return this.getBlock().canProvidePower(this.getSelf());
   }

   public boolean allowsMovement(O0 var1, цМ var2, Бо var3) {
      return this.getBlock().allowsMovement(this.getSelf(), var1, var2, var3);
   }

   public List getDrops(9O$ж var1) {
      return this.getBlock().getDrops(this.getSelf(), var1);
   }

   public 9Ы getFaceOcclusionShape(O0 var1, цМ var2, 弟l var3) {
      return this.cache != null && this.cache.renderShapes != null
         ? this.cache.renderShapes[var3.ordinal()]
         : OЯ.getFaceShape(this.getRenderShapeTrue(var1, var2), var3);
   }

   public void randomTick(Oм var1, цМ var2, Random var3) {
      this.getBlock().randomTick(this.getSelf(), var1, var2, var3);
   }

   public 9Ы getRenderShapeTrue(O0 var1, цМ var2) {
      return this.getBlock().getRenderShape(this.getSelf(), var1, var2);
   }

   public void onProjectileCollision(Вг var1, йщ var2, 8衣 var3, Щ7 var4) {
      this.getBlock().onProjectileCollision(var1, var2, var3, var4);
   }

   public ЪН getRenderType() {
      return this.getBlock().getRenderType(this.getSelf());
   }

   public 9Ы getCollisionShape(O0 var1, цМ var2, 弟н var3) {
      return this.getBlock().getCollisionShape(this.getSelf(), var1, var2, var3);
   }

   public boolean hasComparatorInputOverride() {
      return this.getBlock().hasComparatorInputOverride(this.getSelf());
   }

   public boolean isSolid() {
      return this.isSolid;
   }

   public boolean ticksRandomly() {
      return this.getBlock().ticksRandomly(this.getSelf());
   }

   public boolean isReplaceable(Хц var1) {
      return this.getBlock().isReplaceable(this.getSelf(), var1);
   }

   public boolean isInAndMatches(еъ var1, Predicate var2) {
      return this.getBlock().isIn(var1) && var2.test(this);
   }

   public void updateDiagonalNeighbors(西Б var1, цМ var2, int var3, int var4) {
      this.getBlock().updateDiagonalNeighbors(this.getSelf(), var1, var2, var3, var4);
   }

   public Чг getMaterialColor(O0 var1, цМ var2) {
      return this.materialColor;
   }

   public final void updateNeighbours(西Б var1, цМ var2, int var3, int var4) {
      this.getBlock();
      цМ$Л var5 = new цМ$Л();

      for (弟l var9 : щя.UPDATE_ORDER) {
         var5.setAndMove(var2, var9);
         йщ var10 = var1.getBlockState(var5);
         йщ var11 = var10.updatePostPlacement(var9.getOpposite(), this.getSelf(), var1, var5, var2);
         Лм.replaceBlockState(var10, var11, var1, var5, var3, var4);
      }
   }

   public 9Ы getShape(O0 var1, цМ var2, 弟н var3) {
      return this.getBlock().getShape(this.getSelf(), var1, var2, var3);
   }

   public йщ mirror(СЮ var1) {
      return this.getBlock().mirror(this.getSelf(), var1);
   }

   public void cacheState() {
      if (!this.getBlock().isVariableOpacity()) {
         this.cache = new щя$西(this.getSelf());
      }
   }

   public boolean func_242698_a(O0 var1, цМ var2, 弟l var3, Щ诶 var4) {
      return this.cache != null ? this.cache.isSolidSide(var3, var4) : var4.func_241854_a(this.getSelf(), var1, var2, var3);
   }

   public boolean isOpaqueCube(O0 var1, цМ var2) {
      if (this.cache != null) {
         return this.cache.opaqueCube;
      } else {
         йщ var3 = this.getSelf();
         return var3.isSolid() ? Лм.isOpaque(var3.getRenderShapeTrue(var1, var2)) : false;
      }
   }

   public void onBlockAdded(Вг var1, цМ var2, йщ var3, boolean var4) {
      this.getBlock().onBlockAdded(this.getSelf(), var1, var2, var3, var4);
   }

   public _8 onBlockActivated(Вг var1, М3 var2, ф var3, 8衣 var4) {
      return this.getBlock().onBlockActivated(this.getSelf(), var1, var4.getPos(), var2, var3, var4);
   }

   public int getStrongPower(O0 var1, цМ var2, 弟l var3) {
      return this.getBlock().getStrongPower(this.getSelf(), var1, var2, var3);
   }

   public final void updateDiagonalNeighbors(西Б var1, цМ var2, int var3) {
      this.updateDiagonalNeighbors(var1, var2, var3, 512);
   }

   public void onBlockClicked(Вг var1, цМ var2, М3 var3) {
      this.getBlock().onBlockClicked(this.getSelf(), var1, var2, var3);
   }

   public boolean isNormalCube(O0 var1, цМ var2) {
      return this.isNormalCube.test(this.getSelf(), var1, var2);
   }

   public float getBlockHardness(O0 var1, цМ var2) {
      return this.hardness;
   }

   public boolean isAir() {
      return this.isAir;
   }

   public float getAmbientOcclusionLightValue(O0 var1, цМ var2) {
      return this.getBlock().getAmbientOcclusionLightValue(this.getSelf(), var1, var2);
   }

   public Б9 getPushReaction() {
      return this.getBlock().getPushReaction(this.getSelf());
   }

   public boolean isTransparent() {
      return this.transparent;
   }

   public int getLightValue() {
      return this.lightLevel;
   }

   public boolean causesSuffocation(O0 var1, цМ var2) {
      return BiConsumerImpl.й.module62.enabled && AntiEffectsModule.boolSettingsGroup.isCheckedByIndex(6)
         ? false
         : this.blocksVision.test(this.getSelf(), var1, var2);
   }

   protected щя$И(Лм var1, ImmutableMap var2, MapCodec var3) {
      super(var1, var2, var3);
      щя$ф var4 = var1.properties;
      this.lightLevel = var4.lightLevel.applyAsInt(this.getSelf());
      this.transparent = var1.isTransparent(this.getSelf());
      this.isAir = var4.isAir;
      this.material = var4.material;
      this.materialColor = (Чг)var4.blockColors.apply(this.getSelf());
      this.hardness = var4.hardness;
      this.requiresTool = var4.requiresTool;
      this.isSolid = var4.isSolid;
      this.isNormalCube = var4.isOpaque;
      this.blocksVisionChecker = var4.suffocates;
      this.blocksVision = var4.blocksVision;
      this.needsPostProcessing = var4.needsPostProcessing;
      this.emissiveRendering = var4.emmissiveRendering;
   }

   public int getComparatorInputOverride(Вг var1, цМ var2) {
      return this.getBlock().getComparatorInputOverride(this.getSelf(), var1, var2);
   }

   public void onReplaced(Вг var1, цМ var2, йщ var3, boolean var4) {
      this.getBlock().onReplaced(this.getSelf(), var1, var2, var3, var4);
   }

   public 9Ы getRaytraceShape(O0 var1, цМ var2, 弟н var3) {
      return this.getBlock().getRayTraceShape(this.getSelf(), var1, var2, var3);
   }

   public boolean isSideInvisible(йщ var1, 弟l var2) {
      return this.getBlock().isSideInvisible(this.getSelf(), var1, var2);
   }

   public 9Ы getShape(O0 var1, цМ var2) {
      return this.getShape(var1, var2, 弟н.dummy());
   }

   public йщ rotate(Х9 var1) {
      return this.getBlock().rotate(this.getSelf(), var1);
   }

   public boolean isSolidSide(O0 var1, цМ var2, 弟l var3) {
      return this.func_242698_a(var1, var2, var3, Щ诶.FULL);
   }

   public final boolean isTopSolid(O0 var1, цМ var2, ЪЮ var3, 弟l var4) {
      return Лм.doesSideFillSquare(this.getCollisionShape(var1, var2, 弟н.forEntity(var3)), var4);
   }

   public boolean hasOpaqueCollisionShape(O0 var1, цМ var2) {
      return this.cache != null ? this.cache.opaqueCollisionShape : Лм.isOpaque(this.getCollisionShape(var1, var2));
   }

   public Сй getFluidState() {
      return this.getBlock().getFluidState(this.getSelf());
   }

   public void onEntityCollision(Вг var1, цМ var2, ЪЮ var3) {
      this.getBlock().onEntityCollision(this.getSelf(), var1, var2, var3);
   }

   public Ды getOffset(O0 var1, цМ var2) {
      щя$Л var3 = this.getBlock().getOffsetType();
      if (var3 == щя$Л.NONE) {
         return Ды.ZERO;
      } else {
         long var4 = УХ.getCoordinateRandom(var2.getX(), 0, var2.getZ());
         return new Ды(
            ((double)((float)(var4 & 15L) / 15.0F) - 0.5) * 0.5,
            var3 == щя$Л.XYZ ? ((double)((float)(var4 >> 4 & 15L) / 15.0F) - 1.0) * 0.2 : 0.0,
            ((double)((float)(var4 >> 8 & 15L) / 15.0F) - 0.5) * 0.5
         );
      }
   }

   public final void updateNeighbours(西Б var1, цМ var2, int var3) {
      this.updateNeighbours(var1, var2, var3, 512);
   }

   public void neighborChanged(Вг var1, цМ var2, Лм var3, цМ var4, boolean var5) {
      this.getBlock().neighborChanged(this.getSelf(), var1, var2, var3, var4, var5);
   }

   public boolean isSuffocating(O0 var1, цМ var2) {
      return this.blocksVisionChecker.test(this.getSelf(), var1, var2);
   }

   public boolean canEntitySpawn(O0 var1, цМ var2, 1Х var3) {
      return this.getBlock().properties.allowsSpawn.test(this.getSelf(), var1, var2, var3);
   }

   public boolean isEmissiveRendering(O0 var1, цМ var2) {
      return this.emissiveRendering.test(this.getSelf(), var1, var2);
   }

   public boolean blockNeedsPostProcessing(O0 var1, цМ var2) {
      return this.needsPostProcessing.test(this.getSelf(), var1, var2);
   }

   public йщ updatePostPlacement(弟l var1, йщ var2, 西Б var3, цМ var4, цМ var5) {
      return this.getBlock().updatePostPlacement(this.getSelf(), var1, var2, var3, var4, var5);
   }

   public float getPlayerRelativeBlockHardness(М3 var1, O0 var2, цМ var3) {
      return this.getBlock().getPlayerRelativeBlockHardness(this.getSelf(), var1, var2, var3);
   }

   public 9Ы getRayTraceShape(O0 var1, цМ var2) {
      return this.getBlock().getRaytraceShape(this.getSelf(), var1, var2);
   }

   public boolean isCollisionShapeLargerThanFullBlock() {
      return this.cache == null || this.cache.isCollisionShapeLargerThanFullBlock;
   }

   public void tick(Oм var1, цМ var2, Random var3) {
      this.getBlock().tick(this.getSelf(), var1, var2, var3);
   }

   public 9Ы getCollisionShape(O0 var1, цМ var2) {
      return this.cache != null ? this.cache.collisionShape : this.getCollisionShape(var1, var2, 弟н.dummy());
   }

   public final boolean canSpawnMobs(O0 var1, цМ var2, ЪЮ var3) {
      return this.isTopSolid(var1, var2, var3, 弟l.UP);
   }

   public Л4 getContainer(Вг var1, цМ var2) {
      return this.getBlock().getContainer(this.getSelf(), var1, var2);
   }

   public void spawnAdditionalDrops(Oм var1, цМ var2, мЕ var3) {
      this.getBlock().spawnAdditionalDrops(this.getSelf(), var1, var2, var3);
   }

   public 诶ш getSoundType() {
      return this.getBlock().getSoundType(this.getSelf());
   }

   public boolean isReplaceable(Рм var1) {
      return this.getBlock().isReplaceable(this.getSelf(), var1);
   }

   public boolean isValidPosition(да var1, цМ var2) {
      return this.getBlock().isValidPosition(this.getSelf(), var1, var2);
   }

   public long getPositionRandom(цМ var1) {
      return this.getBlock().getPositionRandom(this.getSelf(), var1);
   }

   public boolean receiveBlockEvent(Вг var1, цМ var2, int var3, int var4) {
      return this.getBlock().eventReceived(this.getSelf(), var1, var2, var3, var4);
   }

   public boolean isIn(еъ var1) {
      return this.getBlock().isIn(var1);
   }

   public 9Ы getRenderShape(O0 var1, цМ var2) {
      return this.getBlock().getCollisionShape(this.getSelf(), var1, var2);
   }
}
