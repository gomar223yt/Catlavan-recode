package sg;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.util.Arrays;

public class 5л extends уЮ {
   иш cachedLightData;
   boolean hasPendingUpdates;
   LongSet pendingAdditions;
   LongSet pendingRemovals;
   static 弟l[] field_215554_k;
   LongSet sectionsWithLight = new LongOpenHashSet();
   LongSet enabledColumns;
   иш uncachedLightData;
   Long2ObjectMap newArrays;
   LongSet dirtyCachedSections;

   protected boolean isAboveBottom(int var1) {
      return var1 >= ((Ы必)this.cachedLightData).minY;
   }

   @Override
   protected boolean hasSectionsToUpdate() {
      return super.hasSectionsToUpdate() || this.hasPendingUpdates;
   }

   protected boolean isAboveWorld(long var1) {
      long var3 = Гд.toSectionColumnPos(var1);
      int var5 = ((Ы必)this.cachedLightData).surfaceSections.get(var3);
      return var5 == ((Ы必)this.cachedLightData).minY || Гд.extractY(var1) >= var5;
   }

   private void updateHasPendingUpdates() {
      this.hasPendingUpdates = !this.pendingAdditions.isEmpty() || !this.pendingRemovals.isEmpty();
   }

   public static void ббч() {
      field_215554_k = new 弟l[]{弟l.NORTH, 弟l.SOUTH, 弟l.WEST, 弟l.EAST};
   }

   protected _л/* $VF was: 5л*/(й弟 var1) {
      super(ЮЦ.SKY, var1, new Ы必(new Long2ObjectOpenHashMap(), new Long2IntOpenHashMap(), Integer.MAX_VALUE));
      this.pendingAdditions = new LongOpenHashSet();
      this.pendingRemovals = new LongOpenHashSet();
      this.enabledColumns = new LongOpenHashSet();
   }

   @Override
   protected void addSection(long var1) {
      int var3 = Гд.extractY(var1);
      if (((Ы必)this.cachedLightData).minY > var3) {
         ((Ы必)this.cachedLightData).minY = var3;
         ((Ы必)this.cachedLightData).surfaceSections.defaultReturnValue(((Ы必)this.cachedLightData).minY);
      }

      long var4 = Гд.toSectionColumnPos(var1);
      int var6 = ((Ы必)this.cachedLightData).surfaceSections.get(var4);
      if (var6 < var3 + 1) {
         ((Ы必)this.cachedLightData).surfaceSections.put(var4, var3 + 1);
         if (this.enabledColumns.contains(var4)) {
            this.scheduleFullUpdate(var1);
            if (var6 > ((Ы必)this.cachedLightData).minY) {
               long var7 = Гд.asLong(Гд.extractX(var1), var6 - 1, Гд.extractZ(var1));
               this.scheduleSurfaceUpdate(var7);
            }

            this.updateHasPendingUpdates();
         }
      }
   }

   protected boolean func_215551_l(long var1) {
      int var3 = цМ.unpackY(var1);
      if ((var3 & 15) != 15) {
         return false;
      } else {
         long var4 = Гд.worldToSection(var1);
         long var6 = Гд.toSectionColumnPos(var4);
         if (!this.enabledColumns.contains(var6)) {
            return false;
         } else {
            int var8 = ((Ы必)this.cachedLightData).surfaceSections.get(var6);
            return Гд.toWorld(var8) == var3 + 16;
         }
      }
   }

   @Override
   protected void removeSection(long var1) {
      long var3 = Гд.toSectionColumnPos(var1);
      boolean var5 = this.enabledColumns.contains(var3);
      if (var5) {
         this.scheduleSurfaceUpdate(var1);
      }

      int var6 = Гд.extractY(var1);
      if (((Ы必)this.cachedLightData).surfaceSections.get(var3) == var6 + 1) {
         long var7;
         for (var7 = var1; !this.hasSection(var7) && this.isAboveBottom(var6); var7 = Гд.withOffset(var7, 弟l.DOWN)) {
            var6--;
         }

         if (this.hasSection(var7)) {
            ((Ы必)this.cachedLightData).surfaceSections.put(var3, var6 + 1);
            if (var5) {
               this.scheduleFullUpdate(var7);
            }
         } else {
            ((Ы必)this.cachedLightData).surfaceSections.remove(var3);
         }
      }

      if (var5) {
         this.updateHasPendingUpdates();
      }
   }

   @Override
   protected int getLightOrDefault(long var1) {
      long var3 = Гд.worldToSection(var1);
      int var5 = Гд.extractY(var3);
      Ы必 var6 = (Ы必)this.uncachedLightData;
      int var7 = var6.surfaceSections.get(Гд.toSectionColumnPos(var3));
      if (var7 != var6.minY && var5 < var7) {
         1Ъ var8 = this.getArray(var6, var3);
         if (var8 == null) {
            for (var1 = цМ.atSectionBottomY(var1); var8 == null; var8 = this.getArray(var6, var3)) {
               var3 = Гд.withOffset(var3, 弟l.UP);
               if (++var5 >= var7) {
                  return 15;
               }

               var1 = цМ.offset(var1, 0, 16, 0);
            }
         }

         return var8.get(Гд.mask(цМ.unpackX(var1)), Гд.mask(цМ.unpackY(var1)), Гд.mask(цМ.unpackZ(var1)));
      } else {
         return 15;
      }
   }

   @Override
   protected 1Ъ getOrCreateArray(long var1) {
      1Ъ var3 = (1Ъ)this.newArrays.get(var1);
      if (var3 != null) {
         return var3;
      } else {
         long var4 = Гд.withOffset(var1, 弟l.UP);
         int var6 = ((Ы必)this.cachedLightData).surfaceSections.get(Гд.toSectionColumnPos(var1));
         if (var6 != ((Ы必)this.cachedLightData).minY && Гд.extractY(var4) < var6) {
            1Ъ var7;
            while ((var7 = this.getArray(var4, true)) == null) {
               var4 = Гд.withOffset(var4, 弟l.UP);
            }

            return new 1Ъ(new ВФ(var7, 0).getData());
         } else {
            return new 1Ъ();
         }
      }
   }

   private void scheduleSurfaceUpdate(long var1) {
      this.pendingRemovals.add(var1);
      this.pendingAdditions.remove(var1);
   }

   protected boolean isSectionEnabled(long var1) {
      long var3 = Гд.toSectionColumnPos(var1);
      return this.enabledColumns.contains(var3);
   }

   private void scheduleFullUpdate(long var1) {
      this.pendingAdditions.add(var1);
      this.pendingRemovals.remove(var1);
   }

   @Override
   protected void updateSections(АЩ var1, boolean var2, boolean var3) {
      super.updateSections(var1, var2, var3);
      if (var2) {
         if (!this.pendingAdditions.isEmpty()) {
            LongIterator var4 = this.pendingAdditions.iterator();

            while (var4.hasNext()) {
               long var5 = (Long)var4.next();
               int var7 = this.getLevel(var5);
               if (var7 != 2 && !this.pendingRemovals.contains(var5) && this.sectionsWithLight.add(var5)) {
                  if (var7 == 1) {
                     this.cancelSectionUpdates(var1, var5);
                     if (this.dirtyCachedSections.add(var5)) {
                        ((Ы必)this.cachedLightData).copyArray(var5);
                     }

                     Arrays.fill(this.getArray(var5, true).getData(), (byte)-1);
                     int var26 = Гд.toWorld(Гд.extractX(var5));
                     int var28 = Гд.toWorld(Гд.extractY(var5));
                     int var30 = Гд.toWorld(Гд.extractZ(var5));

                     for (弟l var14 : field_215554_k) {
                        long var15 = Гд.withOffset(var5, var14);
                        if ((this.pendingRemovals.contains(var15) || !this.sectionsWithLight.contains(var15) && !this.pendingAdditions.contains(var15))
                           && this.hasSection(var15)) {
                           for (int var17 = 0; var17 < 16; var17++) {
                              for (int var18 = 0; var18 < 16; var18++) {
                                 long var19;
                                 long var21;
                                 switch (дЦ.$SwitchMap$net$minecraft$util$Direction[var14.ordinal()]) {
                                    case 1:
                                       var19 = цМ.pack(var26 + var17, var28 + var18, var30);
                                       var21 = цМ.pack(var26 + var17, var28 + var18, var30 - 1);
                                       break;
                                    case 2:
                                       var19 = цМ.pack(var26 + var17, var28 + var18, var30 + 16 - 1);
                                       var21 = цМ.pack(var26 + var17, var28 + var18, var30 + 16);
                                       break;
                                    case 3:
                                       var19 = цМ.pack(var26, var28 + var17, var30 + var18);
                                       var21 = цМ.pack(var26 - 1, var28 + var17, var30 + var18);
                                       break;
                                    default:
                                       var19 = цМ.pack(var26 + 16 - 1, var28 + var17, var30 + var18);
                                       var21 = цМ.pack(var26 + 16, var28 + var17, var30 + var18);
                                 }

                                 var1.scheduleUpdate(var19, var21, var1.getEdgeLevel(var19, var21, 0), true);
                              }
                           }
                        }
                     }

                     for (int var31 = 0; var31 < 16; var31++) {
                        for (int var32 = 0; var32 < 16; var32++) {
                           long var33 = цМ.pack(Гд.toWorld(Гд.extractX(var5)) + var31, Гд.toWorld(Гд.extractY(var5)), Гд.toWorld(Гд.extractZ(var5)) + var32);
                           long var34 = цМ.pack(Гд.toWorld(Гд.extractX(var5)) + var31, Гд.toWorld(Гд.extractY(var5)) - 1, Гд.toWorld(Гд.extractZ(var5)) + var32);
                           var1.scheduleUpdate(var33, var34, var1.getEdgeLevel(var33, var34, 0), true);
                        }
                     }
                  } else {
                     for (int var8 = 0; var8 < 16; var8++) {
                        for (int var9 = 0; var9 < 16; var9++) {
                           long var10 = цМ.pack(
                              Гд.toWorld(Гд.extractX(var5)) + var8, Гд.toWorld(Гд.extractY(var5)) + 16 - 1, Гд.toWorld(Гд.extractZ(var5)) + var9
                           );
                           var1.scheduleUpdate(Long.MAX_VALUE, var10, 0, true);
                        }
                     }
                  }
               }
            }
         }

         this.pendingAdditions.clear();
         if (!this.pendingRemovals.isEmpty()) {
            LongIterator var23 = this.pendingRemovals.iterator();

            while (var23.hasNext()) {
               long var24 = (Long)var23.next();
               if (this.sectionsWithLight.remove(var24) && this.hasSection(var24)) {
                  for (int var25 = 0; var25 < 16; var25++) {
                     for (int var27 = 0; var27 < 16; var27++) {
                        long var29 = цМ.pack(
                           Гд.toWorld(Гд.extractX(var24)) + var25, Гд.toWorld(Гд.extractY(var24)) + 16 - 1, Гд.toWorld(Гд.extractZ(var24)) + var27
                        );
                        var1.scheduleUpdate(Long.MAX_VALUE, var29, 15, false);
                     }
                  }
               }
            }
         }

         this.pendingRemovals.clear();
         this.hasPendingUpdates = false;
      }
   }

   @Override
   protected void setColumnEnabled(long var1, boolean var3) {
      this.processAllLevelUpdates();
      if (var3 && this.enabledColumns.add(var1)) {
         int var4 = ((Ы必)this.cachedLightData).surfaceSections.get(var1);
         if (var4 != ((Ы必)this.cachedLightData).minY) {
            long var5 = Гд.asLong(Гд.extractX(var1), var4 - 1, Гд.extractZ(var1));
            this.scheduleFullUpdate(var5);
            this.updateHasPendingUpdates();
         }
      } else if (!var3) {
         this.enabledColumns.remove(var1);
      }
   }
}
