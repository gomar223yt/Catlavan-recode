package sg;

import com.google.common.collect.Maps;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.shorts.ShortList;
import it.unimi.dsi.fastutil.shorts.ShortListIterator;
import java.util.Arrays;
import java.util.BitSet;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.function.Predicate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Ещ implements Predicate {
   Logger LOGGER;

   public static ЛЛ write(Oм var0, чы var1) {
      ъС var2 = var1.getPos();
      ЛЛ var3 = new ЛЛ();
      ЛЛ var4 = new ЛЛ();
      var3.putInt("DataVersion", Тщ.getVersion().getWorldVersion());
      var3.put("Level", var4);
      var4.putInt("xPos", var2.x);
      var4.putInt("zPos", var2.z);
      var4.putLong("LastUpdate", var0.getGameTime());
      var4.putLong("InhabitedTime", var1.getInhabitedTime());
      var4.putString("Status", var1.getStatus().getName());
      Х1 var5 = var1.getUpgradeData();
      if (!var5.isEmpty()) {
         var4.put("UpgradeData", var5.write());
      }

      кН[] var6 = var1.getSections();
      Мк var7 = new Мк();
      ъ_ var8 = var0.getChunkProvider().getLightManager();
      boolean var9 = var1.hasLight();

      for (int var10 = -1; var10 < 17; var10++) {
         int var11 = var10;
         кН var12 = Arrays.stream(var6).filter(var1x -> var1x != null && var1x.getYLocation() >> 4 == var11).findFirst().orElse(Пх.EMPTY_SECTION);
         1Ъ var13 = var8.getLightEngine(ЮЦ.BLOCK).getData(Гд.from(var2, var11));
         1Ъ var14 = var8.getLightEngine(ЮЦ.SKY).getData(Гд.from(var2, var11));
         if (var12 != Пх.EMPTY_SECTION || var13 != null || var14 != null) {
            ЛЛ var15 = new ЛЛ();
            var15.putByte("Y", (byte)(var11 & 0xFF));
            if (var12 != Пх.EMPTY_SECTION) {
               var12.getData().writeChunkPalette(var15, "Palette", "BlockStates");
            }

            if (var13 != null && !var13.isEmpty()) {
               var15.putByteArray("BlockLight", var13.getData());
            }

            if (var14 != null && !var14.isEmpty()) {
               var15.putByteArray("SkyLight", var14.getData());
            }

            var7.add(var15);
         }
      }

      var4.put("Sections", var7);
      if (var9) {
         var4.putBoolean("isLightOn", true);
      }

      4К var20 = var1.getBiomes();
      if (var20 != null) {
         var4.putIntArray("Biomes", var20.getBiomeIds());
      }

      Мк var21 = new Мк();

      for (цМ var24 : var1.getTileEntitiesPos()) {
         ЛЛ var28 = var1.getTileEntityNBT(var24);
         if (var28 != null) {
            var21.add(var28);
         }
      }

      var4.put("TileEntities", var21);
      Мк var23 = new Мк();
      if (var1.getStatus().getType() == РМ$Л.LEVELCHUNK) {
         Пх var25 = (Пх)var1;
         var25.setHasEntities(false);

         for (int var29 = 0; var29 < var25.getEntityLists().length; var29++) {
            for (ЪЮ var16 : var25.getEntityLists()[var29]) {
               ЛЛ var17 = new ЛЛ();
               if (var16.writeUnlessPassenger(var17)) {
                  var25.setHasEntities(true);
                  var23.add(var17);
               }
            }
         }
      } else {
         ьI var26 = (ьI)var1;
         var23.addAll(var26.getEntities());
         var4.put("Lights", toNbt(var26.getPackedLightPositions()));
         ЛЛ var30 = new ЛЛ();

         for (Ъ5$西 var18 : Ъ5$西.values()) {
            BitSet var19 = var26.getCarvingMask(var18);
            if (var19 != null) {
               var30.putByteArray(var18.toString(), var19.toByteArray());
            }
         }

         var4.put("CarvingMasks", var30);
      }

      var4.put("Entities", var23);
      еЦ var27 = var1.getBlocksToBeTicked();
      if (var27 instanceof 4Х) {
         var4.put("ToBeTicked", ((4Х)var27).write());
      } else if (var27 instanceof ЧР) {
         var4.put("TileTicks", ((ЧР)var27).func_234857_b_());
      } else {
         var4.put("TileTicks", var0.getPendingBlockTicks().func_219503_a(var2));
      }

      еЦ var31 = var1.getFluidsToBeTicked();
      if (var31 instanceof 4Х) {
         var4.put("LiquidsToBeTicked", ((4Х)var31).write());
      } else if (var31 instanceof ЧР) {
         var4.put("LiquidTicks", ((ЧР)var31).func_234857_b_());
      } else {
         var4.put("LiquidTicks", var0.getPendingFluidTicks().func_219503_a(var2));
      }

      var4.put("PostProcessing", toNbt(var1.getPackedPositions()));
      ЛЛ var34 = new ЛЛ();

      for (Entry var38 : var1.getHeightmaps()) {
         if (var1.getStatus().getHeightMaps().contains(var38.getKey())) {
            var34.put(((必Ч$西)var38.getKey()).getId(), new 7н(((必Ч)var38.getValue()).getDataArray()));
         }
      }

      var4.put("Heightmaps", var34);
      var4.put("Structures", writeStructures(var2, var1.getStructureStarts(), var1.getStructureReferences()));
      return var3;
   }

   private static void readEntities(ЛЛ var0, Пх var1) {
      Мк var2 = var0.getList("Entities", 10);
      Вг var3 = var1.getWorld();

      for (int var4 = 0; var4 < var2.size(); var4++) {
         ЛЛ var5 = var2.getCompound(var4);
         1Х.loadEntityAndExecute(var5, var3, var1x -> {
            var1.addEntity(var1x);
            return var1x;
         });
         var1.setHasEntities(true);
      }

      Мк var10 = var0.getList("TileEntities", 10);

      for (int var11 = 0; var11 < var10.size(); var11++) {
         ЛЛ var6 = var10.getCompound(var11);
         boolean var7 = var6.getBoolean("keepPacked");
         if (var7) {
            var1.addTileEntity(var6);
         } else {
            цМ var8 = new цМ(var6.getInt("x"), var6.getInt("y"), var6.getInt("z"));
            ев var9 = ев.readTileEntity(var1.getBlockState(var8), var6);
            if (var9 != null) {
               var1.addTileEntity(var9);
            }
         }
      }
   }

   public static ьI read(Oм var0, ЗД var1, М1 var2, ъС var3, ЛЛ var4) {
      Га var5 = var0.getChunkProvider().getChunkGenerator();
      Чщ var6 = var5.getBiomeProvider();
      ЛЛ var7 = var4.getCompound("Level");
      ъС var8 = new ъС(var7.getInt("xPos"), var7.getInt("zPos"));
      if (!Objects.equals(var3, var8)) {
         LOGGER.error("Chunk file at {} is in the wrong location; relocating. (Expected {}, got {})", var3, var3, var8);
      }

      4К var9 = new 4К(var0.func_241828_r().getRegistry(2У.BIOME_KEY), var3, var6, var7.contains("Biomes", 11) ? var7.getIntArray("Biomes") : null);
      Х1 var10 = var7.contains("UpgradeData", 10) ? new Х1(var7.getCompound("UpgradeData")) : Х1.EMPTY;
      4Х var11 = new 4Х(var0x -> var0x == null || var0x.getDefaultState().isAir(), var3, var7.getList("ToBeTicked", 9));
      4Х var12 = new 4Х(var0x -> var0x == null || var0x == яЙ.EMPTY, var3, var7.getList("LiquidsToBeTicked", 9));
      boolean var13 = var7.getBoolean("isLightOn");
      Мк var14 = var7.getList("Sections", 10);
      byte var15 = 16;
      кН[] var16 = new кН[16];
      boolean var17 = var0.getDimensionType().hasSkyLight();
      л必 var18 = var0.getChunkProvider();
      20 var19 = var18.getLightManager();
      if (var13) {
         var19.retainData(var3, true);
      }

      for (int var20 = 0; var20 < var14.size(); var20++) {
         ЛЛ var21 = var14.getCompound(var20);
         byte var22 = var21.getByte("Y");
         if (var21.contains("Palette", 9) && var21.contains("BlockStates", 12)) {
            кН var23 = new кН(var22 << 4);
            var23.getData().readChunkPalette(var21.getList("Palette", 10), var21.getLongArray("BlockStates"));
            var23.recalculateRefCounts();
            if (!var23.isEmpty()) {
               var16[var22] = var23;
            }

            var2.checkConsistencyWithBlocks(var3, var23);
         }

         if (var13) {
            if (var21.contains("BlockLight", 7)) {
               var19.setData(ЮЦ.BLOCK, Гд.from(var3, var22), new 1Ъ(var21.getByteArray("BlockLight")), true);
            }

            if (var17 && var21.contains("SkyLight", 7)) {
               var19.setData(ЮЦ.SKY, Гд.from(var3, var22), new 1Ъ(var21.getByteArray("SkyLight")), true);
            }
         }
      }

      long var36 = var7.getLong("InhabitedTime");
      РМ$Л var37 = getChunkStatus(var4);
      Object var38;
      if (var37 == РМ$Л.LEVELCHUNK) {
         Object var24;
         if (var7.contains("TileTicks", 9)) {
            var24 = ЧР.create(var7.getList("TileTicks", 10), 2У.BLOCK::getKey, 2У.BLOCK::getOrDefault);
         } else {
            var24 = var11;
         }

         Object var25;
         if (var7.contains("LiquidTicks", 9)) {
            var25 = ЧР.create(var7.getList("LiquidTicks", 10), 2У.FLUID::getKey, 2У.FLUID::getOrDefault);
         } else {
            var25 = var12;
         }

         var38 = new Пх(var0.getWorld(), var3, var9, var10, (еЦ)var24, (еЦ)var25, var36, var16, var1x -> readEntities(var7, var1x));
      } else {
         ьI var39 = new ьI(var3, var10, var16, var11, var12);
         var39.setBiomes(var9);
         var38 = var39;
         var39.setInhabitedTime(var36);
         var39.setStatus(РМ.byName(var7.getString("Status")));
         if (var39.getStatus().isAtLeast(РМ.FEATURES)) {
            var39.setLightManager(var19);
         }

         if (!var13 && var39.getStatus().isAtLeast(РМ.LIGHT)) {
            for (цМ var26 : цМ.getAllInBoxMutable(var3.getXStart(), 0, var3.getZStart(), var3.getXEnd(), 255, var3.getZEnd())) {
               if (((чы)var38).getBlockState(var26).getLightValue() != 0) {
                  var39.addLightPosition(var26);
               }
            }
         }
      }

      ((чы)var38).setLight(var13);
      ЛЛ var40 = var7.getCompound("Heightmaps");
      EnumSet var42 = EnumSet.noneOf(必Ч$西.class);

      for (必Ч$西 var27 : ((чы)var38).getStatus().getHeightMaps()) {
         String var28 = var27.getId();
         if (var40.contains(var28, 12)) {
            ((чы)var38).setHeightmap(var27, var40.getLongArray(var28));
         } else {
            var42.add(var27);
         }
      }

      必Ч.updateChunkHeightmaps((чы)var38, var42);
      ЛЛ var44 = var7.getCompound("Structures");
      ((чы)var38).setStructureStarts(func_235967_a_(var1, var44, var0.getSeed()));
      ((чы)var38).setStructureReferences(unpackStructureReferences(var3, var44));
      if (var7.getBoolean("shouldSave")) {
         ((чы)var38).setModified(true);
      }

      Мк var45 = var7.getList("PostProcessing", 9);

      for (int var46 = 0; var46 < var45.size(); var46++) {
         Мк var29 = var45.getList(var46);

         for (int var30 = 0; var30 < var29.size(); var30++) {
            ((чы)var38).addPackedPosition(var29.getShort(var30), var46);
         }
      }

      if (var37 == РМ$Л.LEVELCHUNK) {
         return new нС((Пх)var38);
      } else {
         ьI var47 = (ьI)var38;
         Мк var48 = var7.getList("Entities", 10);

         for (int var49 = 0; var49 < var48.size(); var49++) {
            var47.addEntity(var48.getCompound(var49));
         }

         Мк var50 = var7.getList("TileEntities", 10);

         for (int var31 = 0; var31 < var50.size(); var31++) {
            ЛЛ var32 = var50.getCompound(var31);
            ((чы)var38).addTileEntity(var32);
         }

         Мк var51 = var7.getList("Lights", 9);

         for (int var52 = 0; var52 < var51.size(); var52++) {
            Мк var33 = var51.getList(var52);

            for (int var34 = 0; var34 < var33.size(); var34++) {
               var47.addLightValue(var33.getShort(var34), var52);
            }
         }

         ЛЛ var53 = var7.getCompound("CarvingMasks");

         for (String var55 : var53.keySet()) {
            Ъ5$西 var35 = Ъ5$西.valueOf(var55);
            var47.setCarvingMask(var35, BitSet.valueOf(var53.getByteArray(var55)));
         }

         return var47;
      }
   }

   public static РМ$Л getChunkStatus(ЛЛ var0) {
      if (var0 != null) {
         РМ var1 = РМ.byName(var0.getCompound("Level").getString("Status"));
         if (var1 != null) {
            return var1.getType();
         }
      }

      return РМ$Л.PROTOCHUNK;
   }

   private static Map unpackStructureReferences(ъС var0, ЛЛ var1) {
      HashMap var2 = Maps.newHashMap();
      ЛЛ var3 = var1.getCompound("References");

      for (String var5 : var3.keySet()) {
         var2.put((Гь)Гь.field_236365_a_.get(var5.toLowerCase(Locale.ROOT)), new LongOpenHashSet(Arrays.stream(var3.getLongArray(var5)).filter(var2x -> {
            ъС var4 = new ъС(var2x);
            if (var4.getChessboardDistance(var0) > 8) {
               LOGGER.warn("Found invalid structure reference [ {} @ {} ] for chunk {}.", var5, var4, var0);
               return false;
            } else {
               return true;
            }
         }).toArray()));
      }

      return var2;
   }

   public static void l弟() {
      LOGGER = LogManager.getLogger();
   }

   private static Map func_235967_a_(ЗД var0, ЛЛ var1, long var2) {
      HashMap var4 = Maps.newHashMap();
      ЛЛ var5 = var1.getCompound("Starts");

      for (String var7 : var5.keySet()) {
         String var8 = var7.toLowerCase(Locale.ROOT);
         Гь var9 = (Гь)Гь.field_236365_a_.get(var8);
         if (var9 == null) {
            LOGGER.error("Unknown structure start: {}", var8);
         } else {
            衣д var10 = Гь.func_236393_a_(var0, var5.getCompound(var7), var2);
            if (var10 != null) {
               var4.put(var9, var10);
            }
         }
      }

      return var4;
   }

   private static ЛЛ writeStructures(ъС var0, Map var1, Map var2) {
      ЛЛ var3 = new ЛЛ();
      ЛЛ var4 = new ЛЛ();

      for (Entry var6 : var1.entrySet()) {
         var4.put(((Гь)var6.getKey()).getStructureName(), ((衣д)var6.getValue()).write(var0.x, var0.z));
      }

      var3.put("Starts", var4);
      ЛЛ var8 = new ЛЛ();

      for (Entry var7 : var2.entrySet()) {
         var8.put(((Гь)var7.getKey()).getStructureName(), new 7н((LongSet)var7.getValue()));
      }

      var3.put("References", var8);
      return var3;
   }

   public static Мк toNbt(ShortList[] var0) {
      Мк var1 = new Мк();

      for (ShortList var5 : var0) {
         Мк var6 = new Мк();
         if (var5 != null) {
            ShortListIterator var7 = var5.iterator();

            while (var7.hasNext()) {
               Short var8 = (Short)var7.next();
               var6.add(Эж.valueOf(var8));
            }
         }

         var1.add(var6);
      }

      return var1;
   }
}
