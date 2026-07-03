package sg;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMaps;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import sg.уЮ.西;

public abstract class уЮ extends цз {
   иш cachedLightData;
   иш uncachedLightData;
   LongSet activeLightSections = new LongOpenHashSet();
   LongSet addedEmptySections = new LongOpenHashSet();
   LongSet addedActiveLightSections = new LongOpenHashSet();
   LongSet dirtyCachedSections = new LongOpenHashSet();
   LongSet changedLightPositions = new LongOpenHashSet();
   Long2ObjectMap newArrays = Long2ObjectMaps.synchronize(new Long2ObjectOpenHashMap());
   LongSet field_241536_n_ = new LongOpenHashSet();
   LongSet chunksToRetain = new LongOpenHashSet();
   LongSet noLightSections = new LongOpenHashSet();
   ЮЦ type;
   й弟 chunkProvider;
   1Ъ EMPTY_ARRAY;
   弟l[] DIRECTIONS;
   boolean hasSectionsToUpdate;

   protected 1Ъ getArray(long var1, boolean var3) {
      return this.getArray(var3 ? this.cachedLightData : this.uncachedLightData, var1);
   }

   protected abstract int getLightOrDefault(long var1);

   protected уЮ(ЮЦ var1, й弟 var2, иш var3) {
      super(3, 16, 256);
      this.type = var1;
      this.chunkProvider = var2;
      this.cachedLightData = var3;
      this.uncachedLightData = var3.copy();
      this.uncachedLightData.disableCaching();
   }

   public static void вШ() {
      EMPTY_ARRAY = new 1Ъ();
      DIRECTIONS = 弟l.values();
   }

   protected void setColumnEnabled(long var1, boolean var3) {
   }

   protected boolean hasSection(long var1) {
      return this.getArray(var1, true) != null;
   }

   protected void removeSection(long var1) {
   }

   protected void setLight(long var1, int var3) {
      long var4 = Гд.worldToSection(var1);
      if (this.dirtyCachedSections.add(var4)) {
         this.cachedLightData.copyArray(var4);
      }

      1Ъ var6 = this.getArray(var4, true);
      var6.set(Гд.mask(цМ.unpackX(var1)), Гд.mask(цМ.unpackY(var1)), Гд.mask(цМ.unpackZ(var1)), var3);

      for (int var7 = -1; var7 <= 1; var7++) {
         for (int var8 = -1; var8 <= 1; var8++) {
            for (int var9 = -1; var9 <= 1; var9++) {
               this.changedLightPositions.add(Гд.worldToSection(цМ.offset(var1, var8, var9, var7)));
            }
         }
      }
   }

   public 1Ъ getArray(long var1) {
      1Ъ var3 = (1Ъ)this.newArrays.get(var1);
      return var3 != null ? var3 : this.getArray(var1, false);
   }

   protected void processAllLevelUpdates() {
      if (this.needsUpdate()) {
         this.processUpdates(Integer.MAX_VALUE);
      }
   }

   protected int getLight(long var1) {
      long var3 = Гд.worldToSection(var1);
      1Ъ var5 = this.getArray(var3, true);
      return var5.get(Гд.mask(цМ.unpackX(var1)), Гд.mask(цМ.unpackY(var1)), Гд.mask(цМ.unpackZ(var1)));
   }

   @Override
   protected void setLevel(long var1, int var3) {
      int var4 = this.getLevel(var1);
      if (var4 != 0 && var3 == 0) {
         this.activeLightSections.add(var1);
         this.addedActiveLightSections.remove(var1);
      }

      if (var4 == 0 && var3 != 0) {
         this.activeLightSections.remove(var1);
         this.addedEmptySections.remove(var1);
      }

      if (var4 >= 2 && var3 != 2) {
         if (this.noLightSections.contains(var1)) {
            this.noLightSections.remove(var1);
         } else {
            this.cachedLightData.setArray(var1, this.getOrCreateArray(var1));
            this.dirtyCachedSections.add(var1);
            this.addSection(var1);

            for (int var5 = -1; var5 <= 1; var5++) {
               for (int var6 = -1; var6 <= 1; var6++) {
                  for (int var7 = -1; var7 <= 1; var7++) {
                     this.changedLightPositions.add(Гд.worldToSection(цМ.offset(var1, var6, var7, var5)));
                  }
               }
            }
         }
      }

      if (var4 != 2 && var3 >= 2) {
         this.noLightSections.add(var1);
      }

      this.hasSectionsToUpdate = !this.noLightSections.isEmpty();
   }

   protected void cancelSectionUpdates(АЩ var1, long var2) {
      if (var1.func_227467_c_() < 8192) {
         var1.func_227465_a_(var2x -> Гд.worldToSection(var2x) == var2);
      } else {
         int var4 = Гд.toWorld(Гд.extractX(var2));
         int var5 = Гд.toWorld(Гд.extractY(var2));
         int var6 = Гд.toWorld(Гд.extractZ(var2));

         for (int var7 = 0; var7 < 16; var7++) {
            for (int var8 = 0; var8 < 16; var8++) {
               for (int var9 = 0; var9 < 16; var9++) {
                  long var10 = цМ.pack(var4 + var7, var5 + var8, var6 + var9);
                  var1.cancelUpdate(var10);
               }
            }
         }
      }
   }

   protected void updateAndNotify() {
      if (!this.dirtyCachedSections.isEmpty()) {
         иш var1 = this.cachedLightData.copy();
         var1.disableCaching();
         this.uncachedLightData = var1;
         this.dirtyCachedSections.clear();
      }

      if (!this.changedLightPositions.isEmpty()) {
         LongIterator var4 = this.changedLightPositions.iterator();

         while (var4.hasNext()) {
            long var2 = var4.nextLong();
            this.chunkProvider.markLightChanged(this.type, Гд.from(var2));
         }

         this.changedLightPositions.clear();
      }
   }

   protected 1Ъ getArray(иш var1, long var2) {
      return var1.getArray(var2);
   }

   @Override
   protected int getLevel(long var1) {
      if (var1 == Long.MAX_VALUE) {
         return 2;
      } else if (this.activeLightSections.contains(var1)) {
         return 0;
      } else {
         return !this.noLightSections.contains(var1) && this.cachedLightData.hasArray(var1) ? 1 : 2;
      }
   }

   @Override
   protected int getSourceLevel(long var1) {
      if (this.addedEmptySections.contains(var1)) {
         return 2;
      } else {
         return !this.activeLightSections.contains(var1) && !this.addedActiveLightSections.contains(var1) ? 2 : 0;
      }
   }

   protected void updateSectionStatus(long var1, boolean var3) {
      boolean var4 = this.activeLightSections.contains(var1);
      if (!var4 && !var3) {
         this.addedActiveLightSections.add(var1);
         this.scheduleUpdate(Long.MAX_VALUE, var1, 0, true);
      }

      if (var4 && var3) {
         this.addedEmptySections.add(var1);
         this.scheduleUpdate(Long.MAX_VALUE, var1, 2, false);
      }
   }

   protected boolean hasSectionsToUpdate() {
      return this.hasSectionsToUpdate;
   }

   protected 1Ъ getOrCreateArray(long var1) {
      1Ъ var3 = (1Ъ)this.newArrays.get(var1);
      return var3 != null ? var3 : new 1Ъ();
   }

   protected void addSection(long var1) {
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void func_241538_b_(АЩ var1, long var2) {
      if (this.hasSection(var2)) {
         int var4 = Гд.toWorld(Гд.extractX(var2));
         int var5 = Гд.toWorld(Гд.extractY(var2));
         int var6 = Гд.toWorld(Гд.extractZ(var2));

         for (弟l var10 : DIRECTIONS) {
            long var11 = Гд.withOffset(var2, var10);
            if (!this.newArrays.containsKey(var11) && this.hasSection(var11)) {
               for (int var13 = 0; var13 < 16; var13++) {
                  for (int var14 = 0; var14 < 16; var14++) {
                     long var15;
                     long var17;
                     switch (西.$SwitchMap$net$minecraft$util$Direction[var10.ordinal()]) {
                        case 1:
                           var15 = цМ.pack(var4 + var14, var5, var6 + var13);
                           var17 = цМ.pack(var4 + var14, var5 - 1, var6 + var13);
                           break;
                        case 2:
                           var15 = цМ.pack(var4 + var14, var5 + 16 - 1, var6 + var13);
                           var17 = цМ.pack(var4 + var14, var5 + 16, var6 + var13);
                           break;
                        case 3:
                           var15 = цМ.pack(var4 + var13, var5 + var14, var6);
                           var17 = цМ.pack(var4 + var13, var5 + var14, var6 - 1);
                           break;
                        case 4:
                           var15 = цМ.pack(var4 + var13, var5 + var14, var6 + 16 - 1);
                           var17 = цМ.pack(var4 + var13, var5 + var14, var6 + 16);
                           break;
                        case 5:
                           var15 = цМ.pack(var4, var5 + var13, var6 + var14);
                           var17 = цМ.pack(var4 - 1, var5 + var13, var6 + var14);
                           break;
                        default:
                           var15 = цМ.pack(var4 + 16 - 1, var5 + var13, var6 + var14);
                           var17 = цМ.pack(var4 + 16, var5 + var13, var6 + var14);
                     }

                     var1.scheduleUpdate(var15, var17, var1.getEdgeLevel(var15, var17, var1.getLevel(var15)), false);
                     var1.scheduleUpdate(var17, var15, var1.getEdgeLevel(var17, var15, var1.getLevel(var17)), false);
                  }
               }
            }
         }
      }
   }

   public void retainChunkData(long var1, boolean var3) {
      if (var3) {
         this.chunksToRetain.add(var1);
      } else {
         this.chunksToRetain.remove(var1);
      }
   }

   protected void setData(long var1, 1Ъ var3, boolean var4) {
      if (var3 != null) {
         this.newArrays.put(var1, var3);
         if (!var4) {
            this.field_241536_n_.add(var1);
         }
      } else {
         this.newArrays.remove(var1);
      }
   }

   protected void updateSections(АЩ var1, boolean var2, boolean var3) {
      if (this.hasSectionsToUpdate() || !this.newArrays.isEmpty()) {
         LongIterator var4 = this.noLightSections.iterator();

         while (var4.hasNext()) {
            long var5 = (Long)var4.next();
            this.cancelSectionUpdates(var1, var5);
            1Ъ var7 = (1Ъ)this.newArrays.remove(var5);
            1Ъ var8 = this.cachedLightData.removeArray(var5);
            if (this.chunksToRetain.contains(Гд.toSectionColumnPos(var5))) {
               if (var7 != null) {
                  this.newArrays.put(var5, var7);
               } else if (var8 != null) {
                  this.newArrays.put(var5, var8);
               }
            }
         }

         this.cachedLightData.invalidateCaches();
         var4 = this.noLightSections.iterator();

         while (var4.hasNext()) {
            long var14 = (Long)var4.next();
            this.removeSection(var14);
         }

         this.noLightSections.clear();
         this.hasSectionsToUpdate = false;
         ObjectIterator var10 = this.newArrays.long2ObjectEntrySet().iterator();

         while (var10.hasNext()) {
            Entry var15 = (Entry)var10.next();
            long var6 = var15.getLongKey();
            if (this.hasSection(var6)) {
               1Ъ var20 = (1Ъ)var15.getValue();
               if (this.cachedLightData.getArray(var6) != var20) {
                  this.cancelSectionUpdates(var1, var6);
                  this.cachedLightData.setArray(var6, var20);
                  this.dirtyCachedSections.add(var6);
               }
            }
         }

         this.cachedLightData.invalidateCaches();
         if (!var3) {
            var4 = this.newArrays.keySet().iterator();

            while (var4.hasNext()) {
               long var17 = (Long)var4.next();
               this.func_241538_b_(var1, var17);
            }
         } else {
            var4 = this.field_241536_n_.iterator();

            while (var4.hasNext()) {
               long var16 = (Long)var4.next();
               this.func_241538_b_(var1, var16);
            }
         }

         this.field_241536_n_.clear();
         ObjectIterator var13 = this.newArrays.long2ObjectEntrySet().iterator();

         while (var13.hasNext()) {
            Entry var18 = (Entry)var13.next();
            long var19 = var18.getLongKey();
            if (this.hasSection(var19)) {
               var13.remove();
            }
         }
      }
   }
}
