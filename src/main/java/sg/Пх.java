package sg;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.shorts.ShortList;
import it.unimi.dsi.fastutil.shorts.ShortListIterator;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Пх implements эж, O0, чы {
   Supplier locationType;
   Map structureReferences;
   boolean hasEntities;
   Вг world;
   boolean loaded;
   boolean lightCorrect;
   Map deferredTileEntities;
   Map tileEntities;
   Consumer postLoadConsumer;
   boolean dirty;
   Map heightMap;
   19[] entityLists;
   еЦ blocksToBeTicked;
   еЦ fluidsToBeTicked;
   ъС pos;
   long lastSaveTime;
   Map structureStarts;
   4К blockBiomeArray;
   кН[] sections = new кН[16];
   static кН EMPTY_SECTION;
   ShortList[] packedBlockPositions;
   Х1 upgradeData;
   long inhabitedTime;
   Logger LOGGER;

   public void setLocationType(Supplier var1) {
      this.locationType = var1;
   }

   @Override
   public LongSet func_230346_b_(Гь var1) {
      return this.structureReferences.computeIfAbsent(var1, var0 -> new LongOpenHashSet());
   }

   public void setHasEntities(boolean var1) {
      this.hasEntities = var1;
   }

   public Вг getWorld() {
      return this.world;
   }

   public void setLoaded(boolean var1) {
      this.loaded = var1;
   }

   @Override
   public void setLight(boolean var1) {
      this.lightCorrect = var1;
      this.setModified(true);
   }

   @Override
   public Set getTileEntitiesPos() {
      HashSet var1 = Sets.newHashSet(this.deferredTileEntities.keySet());
      var1.addAll(this.tileEntities.keySet());
      return var1;
   }

   public void postLoad() {
      if (this.postLoadConsumer != null) {
         this.postLoadConsumer.accept(this);
         this.postLoadConsumer = null;
      }
   }

   public void markDirty() {
      this.dirty = true;
   }

   @Override
   public Collection getHeightmaps() {
      return Collections.unmodifiableSet(this.heightMap.entrySet());
   }

   public ев getTileEntity(цМ var1, Пх$西 var2) {
      ев var3 = (ев)this.tileEntities.get(var1);
      if (var3 == null) {
         ЛЛ var4 = (ЛЛ)this.deferredTileEntities.remove(var1);
         if (var4 != null) {
            ев var5 = this.setDeferredTileEntity(var1, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      if (var3 == null) {
         if (var2 == Пх$西.IMMEDIATE) {
            var3 = this.createNewTileEntity(var1);
            this.world.setTileEntity(var1, var3);
         }
      } else if (var3.isRemoved()) {
         this.tileEntities.remove(var1);
         return null;
      }

      return var3;
   }

   public void removeEntity(ЪЮ var1) {
      this.removeEntityAtIndex(var1, var1.chunkCoordY);
   }

   @Override
   public РМ getStatus() {
      return РМ.FULL;
   }

   @Override
   public 必Ч getHeightmap(必Ч$西 var1) {
      return this.heightMap.computeIfAbsent(var1, var1x -> new 必Ч(this, var1x));
   }

   public 19[] getEntityLists() {
      return this.entityLists;
   }

   public void addTileEntity(ев var1) {
      this.addTileEntity(var1.getPos(), var1);
      if (this.loaded || this.world.isRemote()) {
         this.world.setTileEntity(var1.getPos(), var1);
      }
   }

   public void rescheduleTicks() {
      if (this.blocksToBeTicked instanceof 4Х) {
         ((4Х)this.blocksToBeTicked).postProcess(this.world.getPendingBlockTicks(), var1 -> this.getBlockState(var1).getBlock());
         this.blocksToBeTicked = хя.get();
      } else if (this.blocksToBeTicked instanceof ЧР) {
         ((ЧР)this.blocksToBeTicked).func_234855_a_(this.world.getPendingBlockTicks());
         this.blocksToBeTicked = хя.get();
      }

      if (this.fluidsToBeTicked instanceof 4Х) {
         ((4Х)this.fluidsToBeTicked).postProcess(this.world.getPendingFluidTicks(), var1 -> this.getFluidState(var1).getFluid());
         this.fluidsToBeTicked = хя.get();
      } else if (this.fluidsToBeTicked instanceof ЧР) {
         ((ЧР)this.fluidsToBeTicked).func_234855_a_(this.world.getPendingFluidTicks());
         this.fluidsToBeTicked = хя.get();
      }
   }

   public Тц$И getLocationType() {
      return this.locationType == null ? Тц$И.BORDER : (Тц$И)this.locationType.get();
   }

   public void saveScheduledTicks(Oм var1) {
      if (this.blocksToBeTicked == хя.get()) {
         this.blocksToBeTicked = new ЧР(2У.BLOCK::getKey, var1.getPendingBlockTicks().getPending(this.pos, true, false), var1.getGameTime());
         this.setModified(true);
      }

      if (this.fluidsToBeTicked == хя.get()) {
         this.fluidsToBeTicked = new ЧР(2У.FLUID::getKey, var1.getPendingFluidTicks().getPending(this.pos, true, false), var1.getGameTime());
         this.setModified(true);
      }
   }

   @Override
   public Stream getLightSources() {
      return StreamSupport.<цМ>stream(
            цМ.getAllInBoxMutable(this.pos.getXStart(), 0, this.pos.getZStart(), this.pos.getXEnd(), 255, this.pos.getZEnd()).spliterator(), false
         )
         .filter(var1 -> this.getBlockState(var1).getLightValue() != 0);
   }

   @Override
   public void setLastSaveTime(long var1) {
      this.lastSaveTime = var1;
   }

   @Override
   public void setStructureStarts(Map var1) {
      this.structureStarts.clear();
      this.structureStarts.putAll(var1);
   }

   @Override
   public void setHeightmap(必Ч$西 var1, long[] var2) {
      ((必Ч)this.heightMap.get(var1)).setDataArray(var2);
   }

   @Override
   public 4К getBiomes() {
      return this.blockBiomeArray;
   }

   @Override
   public void setStructureReferences(Map var1) {
      this.structureReferences.clear();
      this.structureReferences.putAll(var1);
   }

   @Override
   public йщ setBlockState(цМ var1, йщ var2, boolean var3) {
      int var4 = var1.getX() & 15;
      int var5 = var1.getY();
      int var6 = var1.getZ() & 15;
      кН var7 = this.sections[var5 >> 4];
      if (var7 == EMPTY_SECTION) {
         if (var2.isAir()) {
            return null;
         }

         var7 = new кН(var5 >> 4 << 4);
         this.sections[var5 >> 4] = var7;
      }

      boolean var8 = var7.isEmpty();
      йщ var9 = var7.setBlockState(var4, var5 & 15, var6, var2);
      if (var9 == var2) {
         return null;
      } else {
         Лм var10 = var2.getBlock();
         Лм var11 = var9.getBlock();
         ((必Ч)this.heightMap.get(必Ч$西.MOTION_BLOCKING)).update(var4, var5, var6, var2);
         ((必Ч)this.heightMap.get(必Ч$西.MOTION_BLOCKING_NO_LEAVES)).update(var4, var5, var6, var2);
         ((必Ч)this.heightMap.get(必Ч$西.OCEAN_FLOOR)).update(var4, var5, var6, var2);
         ((必Ч)this.heightMap.get(必Ч$西.WORLD_SURFACE)).update(var4, var5, var6, var2);
         boolean var12 = var7.isEmpty();
         if (var8 != var12) {
            this.world.getChunkProvider().getLightManager().func_215567_a(var1, var12);
         }

         if (!this.world.isRemote) {
            var9.onReplaced(this.world, var1, var2, var3);
         } else if (var11 != var10 && var11 instanceof 4ь) {
            this.world.removeTileEntity(var1);
         }

         if (!var7.getBlockState(var4, var5 & 15, var6).isIn(var10)) {
            return null;
         } else {
            if (var11 instanceof 4ь) {
               ев var13 = this.getTileEntity(var1, Пх$西.CHECK);
               if (var13 != null) {
                  var13.updateContainingBlockInfo();
               }
            }

            if (!this.world.isRemote) {
               var2.onBlockAdded(this.world, var1, var9, var3);
            }

            if (var10 instanceof 4ь) {
               ев var14 = this.getTileEntity(var1, Пх$西.CHECK);
               if (var14 == null) {
                  var14 = ((4ь)var10).createNewTileEntity(this.world);
                  this.world.setTileEntity(var1, var14);
               } else {
                  var14.updateContainingBlockInfo();
               }
            }

            this.dirty = true;
            return var9;
         }
      }
   }

   public 20 getWorldLightManager() {
      return this.world.getChunkProvider().getLightManager();
   }

   @Override
   public void addTileEntity(цМ var1, ев var2) {
      if (this.getBlockState(var1).getBlock() instanceof 4ь) {
         var2.setWorldAndPos(this.world, var1);
         var2.validate();
         ев var3 = this.tileEntities.put(var1.toImmutable(), var2);
         if (var3 != null && var3 != var2) {
            var3.remove();
         }
      }
   }

   @Override
   public void addTileEntity(ЛЛ var1) {
      this.deferredTileEntities.put(new цМ(var1.getInt("x"), var1.getInt("y"), var1.getInt("z")), var1);
   }

   @Override
   public ъС getPos() {
      return this.pos;
   }

   public void postProcess() {
      ъС var1 = this.getPos();

      for (int var2 = 0; var2 < this.packedBlockPositions.length; var2++) {
         if (this.packedBlockPositions[var2] != null) {
            ShortListIterator var3 = this.packedBlockPositions[var2].iterator();

            while (var3.hasNext()) {
               Short var4 = (Short)var3.next();
               цМ var5 = ьI.unpackToWorld(var4, var2, var1);
               йщ var6 = this.getBlockState(var5);
               йщ var7 = Лм.getValidBlockForPosition(var6, this.world, var5);
               this.world.setBlockState(var5, var7, 20);
            }

            this.packedBlockPositions[var2].clear();
         }
      }

      this.rescheduleTicks();

      for (цМ var9 : Sets.newHashSet(this.deferredTileEntities.keySet())) {
         this.getTileEntity(var9);
      }

      this.deferredTileEntities.clear();
      this.upgradeData.postProcessChunk(this);
   }

   @Override
   public еЦ getFluidsToBeTicked() {
      return this.fluidsToBeTicked;
   }

   private ев createNewTileEntity(цМ var1) {
      йщ var2 = this.getBlockState(var1);
      Лм var3 = var2.getBlock();
      return !var3.isTileEntityProvider() ? null : ((4ь)var3).createNewTileEntity(this.world);
   }

   public Пх(Вг var1, ьI var2) {
      this(
         var1,
         var2.getPos(),
         var2.getBiomes(),
         var2.getUpgradeData(),
         var2.getBlocksToBeTicked(),
         var2.getFluidsToBeTicked(),
         var2.getInhabitedTime(),
         var2.getSections(),
         (Consumer)null
      );

      for (ЛЛ var4 : var2.getEntities()) {
         1Х.loadEntityAndExecute(var4, var1, var1x -> {
            this.addEntity(var1x);
            return var1x;
         });
      }

      for (ев var8 : var2.getTileEntities().values()) {
         this.addTileEntity(var8);
      }

      this.deferredTileEntities.putAll(var2.getDeferredTileEntities());

      for (int var6 = 0; var6 < var2.getPackedPositions().length; var6++) {
         this.packedBlockPositions[var6] = var2.getPackedPositions()[var6];
      }

      this.setStructureStarts(var2.getStructureStarts());
      this.setStructureReferences(var2.getStructureReferences());

      for (Entry var9 : var2.getHeightmaps()) {
         if (РМ.FULL.getHeightMaps().contains(var9.getKey())) {
            this.getHeightmap((必Ч$西)var9.getKey()).setDataArray(((必Ч)var9.getValue()).getDataArray());
         }
      }

      this.setLight(var2.hasLight());
      this.dirty = true;
   }

   public Map getTileEntityMap() {
      return this.tileEntities;
   }

   public Пх(Вг var1, ъС var2, 4К var3, Х1 var4, еЦ var5, еЦ var6, long var7, кН[] var9, Consumer var10) {
      this.deferredTileEntities = Maps.newHashMap();
      this.heightMap = Maps.newEnumMap(必Ч$西.class);
      this.tileEntities = Maps.newHashMap();
      this.structureStarts = Maps.newHashMap();
      this.structureReferences = Maps.newHashMap();
      this.packedBlockPositions = new ShortList[16];
      this.entityLists = new 19[16];
      this.world = var1;
      this.pos = var2;
      this.upgradeData = var4;

      for (必Ч$西 var14 : 必Ч$西.values()) {
         if (РМ.FULL.getHeightMaps().contains(var14)) {
            this.heightMap.put(var14, new 必Ч(this, var14));
         }
      }

      for (int var15 = 0; var15 < this.entityLists.length; var15++) {
         this.entityLists[var15] = new 19(ЪЮ.class);
      }

      this.blockBiomeArray = var3;
      this.blocksToBeTicked = var5;
      this.fluidsToBeTicked = var6;
      this.inhabitedTime = var7;
      this.postLoadConsumer = var10;
      if (var9 != null) {
         if (this.sections.length == var9.length) {
            System.arraycopy(var9, 0, this.sections, 0, this.sections.length);
         } else {
            LOGGER.warn("Could not set level chunk sections, array length is {} instead of {}", var9.length, this.sections.length);
         }
      }
   }

   @Override
   public Х1 getUpgradeData() {
      return this.upgradeData;
   }

   public static void ШГ() {
      LOGGER = LogManager.getLogger();
      EMPTY_SECTION = null;
   }

   @Override
   public void setModified(boolean var1) {
      this.dirty = var1;
   }

   public void read(4К var1, 6д var2, ЛЛ var3, int var4) {
      boolean var5 = var1 != null;
      Predicate var6 = var5 ? var0 -> true : var1x -> (var4 & 1 << (var1x.getY() >> 4)) != 0;
      Sets.newHashSet(this.tileEntities.keySet()).stream().filter(var6).forEach(this.world::removeTileEntity);

      for (int var7 = 0; var7 < this.sections.length; var7++) {
         кН var8 = this.sections[var7];
         if ((var4 & 1 << var7) == 0) {
            if (var5 && var8 != EMPTY_SECTION) {
               this.sections[var7] = EMPTY_SECTION;
            }
         } else {
            if (var8 == EMPTY_SECTION) {
               var8 = new кН(var7 << 4);
               this.sections[var7] = var8;
            }

            var8.read(var2);
         }
      }

      if (var1 != null) {
         this.blockBiomeArray = var1;
      }

      for (必Ч$西 var10 : 必Ч$西.values()) {
         String var11 = var10.getId();
         if (var3.contains(var11, 12)) {
            this.setHeightmap(var10, var3.getLongArray(var11));
         }
      }

      for (ев var15 : this.tileEntities.values()) {
         var15.updateContainingBlockInfo();
      }
   }

   public Пх(Вг var1, ъС var2, 4К var3) {
      this(var1, var2, var3, Х1.EMPTY, хя.get(), хя.get(), 0L, (кН[])null, (Consumer)null);
   }

   @Override
   public 衣д func_230342_a_(Гь var1) {
      return (衣д)this.structureStarts.get(var1);
   }

   @Override
   public void func_230344_a_(Гь var1, 衣д var2) {
      this.structureStarts.put(var1, var2);
   }

   @Override
   public void addEntity(ЪЮ var1) {
      this.hasEntities = true;
      int var2 = УХ.floor(var1.getPosX() / 16.0);
      int var3 = УХ.floor(var1.getPosZ() / 16.0);
      if (var2 != this.pos.x || var3 != this.pos.z) {
         LOGGER.warn("Wrong location! ({}, {}) should be ({}, {}), {}", var2, var3, this.pos.x, this.pos.z, var1);
         var1.removed = true;
      }

      int var4 = УХ.floor(var1.getPosY() / 16.0);
      if (var4 < 0) {
         var4 = 0;
      }

      if (var4 >= this.entityLists.length) {
         var4 = this.entityLists.length - 1;
      }

      var1.addedToChunk = true;
      var1.chunkCoordX = this.pos.x;
      var1.chunkCoordY = var4;
      var1.chunkCoordZ = this.pos.z;
      this.entityLists[var4].add(var1);
   }

   @Override
   public boolean hasLight() {
      return this.lightCorrect;
   }

   public void getEntitiesWithinAABBForList(1Х var1, эл var2, List var3, Predicate var4) {
      int var5 = УХ.floor((var2.minY - 2.0) / 16.0);
      int var6 = УХ.floor((var2.maxY + 2.0) / 16.0);
      var5 = УХ.clamp(var5, 0, this.entityLists.length - 1);
      var6 = УХ.clamp(var6, 0, this.entityLists.length - 1);

      for (int var7 = var5; var7 <= var6; var7++) {
         for (ЪЮ var9 : this.entityLists[var7].getByClass(ЪЮ.class)) {
            if ((var1 == null || var9.getType() == var1) && var9.getBoundingBox().intersects(var2) && var4.test(var9)) {
               var3.add(var9);
            }
         }
      }
   }

   @Override
   public йщ getBlockState(цМ var1) {
      int var2 = var1.getX();
      int var3 = var1.getY();
      int var4 = var1.getZ();
      if (this.world.isDebug()) {
         йщ var8 = null;
         if (var3 == 60) {
            var8 = Рщ.BARRIER.getDefaultState();
         }

         if (var3 == 70) {
            var8 = 诶诶.getBlockStateFor(var2, var4);
         }

         return var8 == null ? Рщ.AIR.getDefaultState() : var8;
      } else {
         if (var3 >= 0 && var3 >> 4 < this.sections.length) {
            кН var5 = this.sections[var3 >> 4];
            if (!кН.isEmpty(var5)) {
               return var5.getBlockState(var2 & 15, var3 & 15, var4 & 15);
            }
         }

         return Рщ.AIR.getDefaultState();
      }
   }

   @Override
   public ЛЛ getDeferredTileEntity(цМ var1) {
      return (ЛЛ)this.deferredTileEntities.get(var1);
   }

   @Override
   public long getInhabitedTime() {
      return this.inhabitedTime;
   }

   @Override
   public ShortList[] getPackedPositions() {
      return this.packedBlockPositions;
   }

   @Override
   public кН[] getSections() {
      return this.sections;
   }

   @Override
   public Map getStructureReferences() {
      return this.structureReferences;
   }

   @Override
   public еЦ getBlocksToBeTicked() {
      return this.blocksToBeTicked;
   }

   private ев setDeferredTileEntity(цМ var1, ЛЛ var2) {
      йщ var3 = this.getBlockState(var1);
      ев var4;
      if ("DUMMY".equals(var2.getString("id"))) {
         Лм var5 = var3.getBlock();
         if (var5 instanceof 4ь) {
            var4 = ((4ь)var5).createNewTileEntity(this.world);
         } else {
            var4 = null;
            LOGGER.warn("Tried to load a DUMMY block entity @ {} but found not block entity block {} at location", var1, var3);
         }
      } else {
         var4 = ев.readTileEntity(var3, var2);
      }

      if (var4 != null) {
         var4.setWorldAndPos(this.world, var1);
         this.addTileEntity(var4);
      } else {
         LOGGER.warn("Tried to load a block entity for block {} but failed at location {}", var3, var1);
      }

      return var4;
   }

   public void getEntitiesOfTypeWithinAABB(Class var1, эл var2, List var3, Predicate var4) {
      int var5 = УХ.floor((var2.minY - 2.0) / 16.0);
      int var6 = УХ.floor((var2.maxY + 2.0) / 16.0);
      var5 = УХ.clamp(var5, 0, this.entityLists.length - 1);
      var6 = УХ.clamp(var6, 0, this.entityLists.length - 1);

      for (int var7 = var5; var7 <= var6; var7++) {
         for (ЪЮ var9 : this.entityLists[var7].getByClass(var1)) {
            if (var9.getBoundingBox().intersects(var2) && (var4 == null || var4.test(var9))) {
               var3.add(var9);
            }
         }
      }
   }

   @Override
   public void func_230343_a_(Гь var1, long var2) {
      this.structureReferences.computeIfAbsent(var1, var0 -> new LongOpenHashSet()).add(var2);
   }

   public void getEntitiesWithinAABBForEntity(ЪЮ var1, эл var2, List var3, Predicate var4) {
      int var5 = УХ.floor((var2.minY - 2.0) / 16.0);
      int var6 = УХ.floor((var2.maxY + 2.0) / 16.0);
      var5 = УХ.clamp(var5, 0, this.entityLists.length - 1);
      var6 = УХ.clamp(var6, 0, this.entityLists.length - 1);

      for (int var7 = var5; var7 <= var6; var7++) {
         19 var8 = this.entityLists[var7];
         List var9 = var8.func_241289_a_();
         int var10 = var9.size();

         for (int var11 = 0; var11 < var10; var11++) {
            ЪЮ var12 = (ЪЮ)var9.get(var11);
            if (var12.getBoundingBox().intersects(var2) && var12 != var1) {
               if (var4 == null || var4.test(var12)) {
                  var3.add(var12);
               }

               if (var12 instanceof БЬ) {
                  for (_е var16 : ((БЬ)var12).getDragonParts()) {
                     if (var16 != var1 && var16.getBoundingBox().intersects(var2) && (var4 == null || var4.test(var16))) {
                        var3.add(var16);
                     }
                  }
               }
            }
         }
      }
   }

   public boolean isEmpty() {
      return false;
   }

   public void removeEntityAtIndex(ЪЮ var1, int var2) {
      if (var2 < 0) {
         var2 = 0;
      }

      if (var2 >= this.entityLists.length) {
         var2 = this.entityLists.length - 1;
      }

      this.entityLists[var2].remove(var1);
   }

   @Override
   public void setInhabitedTime(long var1) {
      this.inhabitedTime = var1;
   }

   @Override
   public boolean isModified() {
      return this.dirty || this.hasEntities && this.world.getGameTime() != this.lastSaveTime;
   }

   @Override
   public Map getStructureStarts() {
      return this.structureStarts;
   }

   @Override
   public Сй getFluidState(цМ var1) {
      return this.getFluidState(var1.getX(), var1.getY(), var1.getZ());
   }

   @Override
   public int getTopBlockY(必Ч$西 var1, int var2, int var3) {
      return ((必Ч)this.heightMap.get(var1)).getHeight(var2 & 15, var3 & 15) - 1;
   }

   @Override
   public ев getTileEntity(цМ var1) {
      return this.getTileEntity(var1, Пх$西.CHECK);
   }

   @Override
   public void removeTileEntity(цМ var1) {
      if (this.loaded || this.world.isRemote()) {
         ев var2 = (ев)this.tileEntities.remove(var1);
         if (var2 != null) {
            var2.remove();
         }
      }
   }

   public Сй getFluidState(int var1, int var2, int var3) {
      if (var2 >= 0 && var2 >> 4 < this.sections.length) {
         кН var4 = this.sections[var2 >> 4];
         if (!кН.isEmpty(var4)) {
            return var4.getFluidState(var1 & 15, var2 & 15, var3 & 15);
         }
      }

      return яЙ.EMPTY.getDefaultState();
   }

   @Override
   public ЛЛ getTileEntityNBT(цМ var1) {
      ев var2 = this.getTileEntity(var1);
      if (var2 != null && !var2.isRemoved()) {
         ЛЛ var4 = var2.write(new ЛЛ());
         var4.putBoolean("keepPacked", false);
         return var4;
      } else {
         ЛЛ var3 = (ЛЛ)this.deferredTileEntities.get(var1);
         if (var3 != null) {
            var3 = var3.copy();
            var3.putBoolean("keepPacked", true);
         }

         return var3;
      }
   }
}
