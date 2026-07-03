package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.shorts.ShortList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ьI implements эж, O0, чы {
   РМ status;
   Map heightmaps = Maps.newEnumMap(必Ч$西.class);
   Map deferredTileEntities;
   4Х pendingBlockTicks;
   Map structureStartMap;
   Map structureReferenceMap;
   boolean modified;
   Map tileEntities;
   boolean hasLight;
   20 lightManager;
   Map carvingMasks;
   long inhabitedTime;
   кН[] sections;
   List lightPositions;
   List entities;
   ShortList[] packedPositions;
   4К biomes;
   4Х pendingFluidTicks;
   ъС pos;
   Logger LOGGER;
   Х1 upgradeData;

   public void setStatus(РМ var1) {
      this.status = var1;
      this.setModified(true);
   }

   @Override
   public int getTopBlockY(必Ч$西 var1, int var2, int var3) {
      必Ч var4 = (必Ч)this.heightmaps.get(var1);
      if (var4 == null) {
         必Ч.updateChunkHeightmaps(this, EnumSet.of(var1));
         var4 = (必Ч)this.heightmaps.get(var1);
      }

      return var4.getHeight(var2 & 15, var3 & 15) - 1;
   }

   public Map getDeferredTileEntities() {
      return Collections.unmodifiableMap(this.deferredTileEntities);
   }

   public 4Х getBlocksToBeTicked() {
      return this.pendingBlockTicks;
   }

   @Override
   public 衣д func_230342_a_(Гь var1) {
      return (衣д)this.structureStartMap.get(var1);
   }

   @Override
   public void func_230343_a_(Гь var1, long var2) {
      this.structureReferenceMap.computeIfAbsent(var1, var0 -> new LongOpenHashSet()).add(var2);
      this.modified = true;
   }

   @Override
   public void setStructureStarts(Map var1) {
      this.structureStartMap.clear();
      this.structureStartMap.putAll(var1);
      this.modified = true;
   }

   @Override
   public void setLastSaveTime(long var1) {
   }

   @Override
   public Set getTileEntitiesPos() {
      HashSet var1 = Sets.newHashSet(this.deferredTileEntities.keySet());
      var1.addAll(this.tileEntities.keySet());
      return var1;
   }

   @Override
   public void setHeightmap(必Ч$西 var1, long[] var2) {
      this.getHeightmap(var1).setDataArray(var2);
   }

   @Override
   public boolean hasLight() {
      return this.hasLight;
   }

   @Override
   public LongSet func_230346_b_(Гь var1) {
      return this.structureReferenceMap.computeIfAbsent(var1, var0 -> new LongOpenHashSet());
   }

   public Map getTileEntities() {
      return this.tileEntities;
   }

   @Override
   public void func_230344_a_(Гь var1, 衣д var2) {
      this.structureStartMap.put(var1, var2);
      this.modified = true;
   }

   public void setLightManager(20 var1) {
      this.lightManager = var1;
   }

   public BitSet getOrAddCarvingMask(Ъ5$西 var1) {
      return this.carvingMasks.computeIfAbsent(var1, var0 -> new BitSet(65536));
   }

   @Override
   public void setStructureReferences(Map var1) {
      this.structureReferenceMap.clear();
      this.structureReferenceMap.putAll(var1);
      this.modified = true;
   }

   @Override
   public long getInhabitedTime() {
      return this.inhabitedTime;
   }

   @Override
   public йщ setBlockState(цМ var1, йщ var2, boolean var3) {
      int var4 = var1.getX();
      int var5 = var1.getY();
      int var6 = var1.getZ();
      if (var5 >= 0 && var5 < 256) {
         if (this.sections[var5 >> 4] == Пх.EMPTY_SECTION && var2.isIn(Рщ.AIR)) {
            return var2;
         } else {
            if (var2.getLightValue() > 0) {
               this.lightPositions.add(new цМ((var4 & 15) + this.getPos().getXStart(), var5, (var6 & 15) + this.getPos().getZStart()));
            }

            кН var7 = this.getSection(var5 >> 4);
            йщ var8 = var7.setBlockState(var4 & 15, var5 & 15, var6 & 15, var2);
            if (this.status.isAtLeast(РМ.FEATURES)
               && var2 != var8
               && (
                  var2.getOpacity(this, var1) != var8.getOpacity(this, var1)
                     || var2.getLightValue() != var8.getLightValue()
                     || var2.isTransparent()
                     || var8.isTransparent()
               )) {
               20 var9 = this.getWorldLightManager();
               var9.checkBlock(var1);
            }

            EnumSet var14 = this.getStatus().getHeightMaps();
            EnumSet var10 = null;

            for (必Ч$西 var12 : var14) {
               必Ч var13 = (必Ч)this.heightmaps.get(var12);
               if (var13 == null) {
                  if (var10 == null) {
                     var10 = EnumSet.noneOf(必Ч$西.class);
                  }

                  var10.add(var12);
               }
            }

            if (var10 != null) {
               必Ч.updateChunkHeightmaps(this, var10);
            }

            for (必Ч$西 var16 : var14) {
               ((必Ч)this.heightmaps.get(var16)).update(var4 & 15, var5, var6 & 15, var2);
            }

            return var8;
         }
      } else {
         return Рщ.VOID_AIR.getDefaultState();
      }
   }

   @Override
   public ЛЛ getTileEntityNBT(цМ var1) {
      ев var2 = this.getTileEntity(var1);
      return var2 != null ? var2.write(new ЛЛ()) : (ЛЛ)this.deferredTileEntities.get(var1);
   }

   public void addLightPosition(цМ var1) {
      this.lightPositions.add(var1.toImmutable());
   }

   public ShortList[] getPackedLightPositions() {
      ShortList[] var1 = new ShortList[16];

      for (цМ var3 : this.lightPositions) {
         чы.getList(var1, var3.getY() >> 4).add(packToLocal(var3));
      }

      return var1;
   }

   @Override
   public void addTileEntity(цМ var1, ев var2) {
      var2.setPos(var1);
      this.tileEntities.put(var1, var2);
   }

   @Override
   public Map getStructureStarts() {
      return Collections.unmodifiableMap(this.structureStartMap);
   }

   @Override
   public ев getTileEntity(цМ var1) {
      return (ев)this.tileEntities.get(var1);
   }

   public static short packToLocal(цМ var0) {
      int var1 = var0.getX();
      int var2 = var0.getY();
      int var3 = var0.getZ();
      int var4 = var1 & 15;
      int var5 = var2 & 15;
      int var6 = var3 & 15;
      return (short)(var4 | var5 << 4 | var6 << 8);
   }

   public 20 getWorldLightManager() {
      return this.lightManager;
   }

   public void addEntity(ЛЛ var1) {
      this.entities.add(var1);
   }

   @Override
   public void addPackedPosition(short var1, int var2) {
      чы.getList(this.packedPositions, var2).add(var1);
   }

   public List getEntities() {
      return this.entities;
   }

   @Override
   public 4К getBiomes() {
      return this.biomes;
   }

   public 4Х getFluidsToBeTicked() {
      return this.pendingFluidTicks;
   }

   public ьI(ъС var1, Х1 var2) {
      this(var1, var2, (кН[])null, new 4Х(var0 -> var0 == null || var0.getDefaultState().isAir(), var1), new 4Х(var0 -> var0 == null || var0 == яЙ.EMPTY, var1));
   }

   @Override
   public void addEntity(ЪЮ var1) {
      if (!var1.isPassenger()) {
         ЛЛ var2 = new ЛЛ();
         var1.writeUnlessPassenger(var2);
         this.addEntity(var2);
      }
   }

   public void addLightValue(short var1, int var2) {
      this.addLightPosition(unpackToWorld(var1, var2, this.pos));
   }

   public static цМ unpackToWorld(short var0, int var1, ъС var2) {
      int var3 = (var0 & 15) + (var2.x << 4);
      int var4 = (var0 >>> 4 & 15) + (var1 << 4);
      int var5 = (var0 >>> 8 & 15) + (var2.z << 4);
      return new цМ(var3, var4, var5);
   }

   @Override
   public void markBlockForPostprocessing(цМ var1) {
      if (!Вг.isOutsideBuildHeight(var1)) {
         чы.getList(this.packedPositions, var1.getY() >> 4).add(packToLocal(var1));
      }
   }

   @Override
   public boolean isModified() {
      return this.modified;
   }

   @Override
   public Collection getHeightmaps() {
      return Collections.unmodifiableSet(this.heightmaps.entrySet());
   }

   @Override
   public Сй getFluidState(цМ var1) {
      int var2 = var1.getY();
      if (Вг.isYOutOfBounds(var2)) {
         return яЙ.EMPTY.getDefaultState();
      } else {
         кН var3 = this.getSections()[var2 >> 4];
         return кН.isEmpty(var3) ? яЙ.EMPTY.getDefaultState() : var3.getFluidState(var1.getX() & 15, var2 & 15, var1.getZ() & 15);
      }
   }

   public void setBiomes(4К var1) {
      this.biomes = var1;
   }

   public static void Уш() {
      LOGGER = LogManager.getLogger();
   }

   @Override
   public йщ getBlockState(цМ var1) {
      int var2 = var1.getY();
      if (Вг.isYOutOfBounds(var2)) {
         return Рщ.VOID_AIR.getDefaultState();
      } else {
         кН var3 = this.getSections()[var2 >> 4];
         return кН.isEmpty(var3) ? Рщ.AIR.getDefaultState() : var3.getBlockState(var1.getX() & 15, var2 & 15, var1.getZ() & 15);
      }
   }

   @Override
   public ЛЛ getDeferredTileEntity(цМ var1) {
      return (ЛЛ)this.deferredTileEntities.get(var1);
   }

   @Override
   public void addTileEntity(ЛЛ var1) {
      this.deferredTileEntities.put(new цМ(var1.getInt("x"), var1.getInt("y"), var1.getInt("z")), var1);
   }

   @Override
   public Х1 getUpgradeData() {
      return this.upgradeData;
   }

   @Override
   public ShortList[] getPackedPositions() {
      return this.packedPositions;
   }

   public ьI(ъС var1, Х1 var2, кН[] var3, 4Х var4, 4Х var5) {
      this.status = РМ.EMPTY;
      this.tileEntities = Maps.newHashMap();
      this.deferredTileEntities = Maps.newHashMap();
      this.sections = new кН[16];
      this.entities = Lists.newArrayList();
      this.lightPositions = Lists.newArrayList();
      this.packedPositions = new ShortList[16];
      this.structureStartMap = Maps.newHashMap();
      this.structureReferenceMap = Maps.newHashMap();
      this.carvingMasks = new Object2ObjectArrayMap();
      this.pos = var1;
      this.upgradeData = var2;
      this.pendingBlockTicks = var4;
      this.pendingFluidTicks = var5;
      if (var3 != null) {
         if (this.sections.length == var3.length) {
            System.arraycopy(var3, 0, this.sections, 0, this.sections.length);
         } else {
            LOGGER.warn("Could not set level chunk sections, array length is {} instead of {}", var3.length, this.sections.length);
         }
      }
   }

   @Override
   public кН[] getSections() {
      return this.sections;
   }

   public BitSet getCarvingMask(Ъ5$西 var1) {
      return (BitSet)this.carvingMasks.get(var1);
   }

   @Override
   public ъС getPos() {
      return this.pos;
   }

   @Override
   public void setLight(boolean var1) {
      this.hasLight = var1;
      this.setModified(true);
   }

   @Override
   public void setInhabitedTime(long var1) {
      this.inhabitedTime = var1;
   }

   @Override
   public РМ getStatus() {
      return this.status;
   }

   @Override
   public void setModified(boolean var1) {
      this.modified = var1;
   }

   @Override
   public Stream getLightSources() {
      return this.lightPositions.stream();
   }

   public void setCarvingMask(Ъ5$西 var1, BitSet var2) {
      this.carvingMasks.put(var1, var2);
   }

   @Override
   public Map getStructureReferences() {
      return Collections.unmodifiableMap(this.structureReferenceMap);
   }

   @Override
   public void removeTileEntity(цМ var1) {
      this.tileEntities.remove(var1);
      this.deferredTileEntities.remove(var1);
   }

   @Override
   public 必Ч getHeightmap(必Ч$西 var1) {
      return this.heightmaps.computeIfAbsent(var1, var1x -> new 必Ч(this, var1x));
   }

   public кН getSection(int var1) {
      if (this.sections[var1] == Пх.EMPTY_SECTION) {
         this.sections[var1] = new кН(var1 << 4);
      }

      return this.sections[var1];
   }
}
