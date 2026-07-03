package sg;

import com.mojang.datafixers.DataFixer;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class М1 extends 诶Д implements AutoCloseable {
   М1$西 distanceTracker;
   LongSet loadedChunks = new LongOpenHashSet();

   public Optional take(Predicate var1, Predicate var2, цМ var3, int var4) {
      return this.func_219146_b(var1, var3, var4, М1$ф.HAS_SPACE).filter(var1x -> var2.test(var1x.getPos())).findFirst().map(var0 -> {
         var0.claim();
         return var0.getPos();
      });
   }

   @Override
   protected void onSectionLoad(long var1) {
      this.distanceTracker.updateSourceLevel(var1, this.distanceTracker.getSourceLevel(var1), false);
   }

   private boolean isVillageCenter(long var1) {
      Optional var3 = this.func_219106_c(var1);
      return var3 == null ? false : var3.<Boolean>map(var0 -> var0.getRecords(Гш.MATCH_ANY, М1$ф.IS_OCCUPIED).count() > 0L).orElse(false);
   }

   public Optional find(Predicate var1, Predicate var2, цМ var3, int var4, М1$ф var5) {
      return this.findAll(var1, var2, var3, var4, var5).findFirst();
   }

   public void add(цМ var1, Гш var2) {
      ((вС)this.func_235995_e_(Гд.from(var1).asLong())).add(var1, var2);
   }

   public Optional getRandom(Predicate var1, Predicate var2, М1$ф var3, цМ var4, int var5, Random var6) {
      List var7 = this.func_219146_b(var1, var4, var5, var3).collect(Collectors.toList());
      Collections.shuffle(var7, var6);
      return var7.stream().filter(var1x -> var2.test(var1x.getPos())).findFirst().map(2ш::getPos);
   }

   public Stream func_219146_b(Predicate var1, цМ var2, int var3, М1$ф var4) {
      int var5 = var3 * var3;
      return this.getInSquare(var1, var2, var3, var4).filter(var2x -> var2x.getPos().distanceSq(var2) <= (double)var5);
   }

   public Optional func_234148_d_(Predicate var1, цМ var2, int var3, М1$ф var4) {
      return this.func_219146_b(var1, var2, var3, var4).map(2ш::getPos).min(Comparator.comparingDouble(var1x -> var1x.distanceSq(var2)));
   }

   @Override
   public void tick(BooleanSupplier var1) {
      super.tick(var1);
      this.distanceTracker.runAllUpdates();
   }

   public М1(File var1, DataFixer var2, boolean var3) {
      super(var1, вС::func_234158_a_, вС::new, var2, пС.POI_CHUNK, var3);
      this.distanceTracker = new М1$西(this);
   }

   public void remove(цМ var1) {
      ((вС)this.func_235995_e_(Гд.from(var1).asLong())).remove(var1);
   }

   public Stream getInChunk(Predicate var1, ъС var2, М1$ф var3) {
      return IntStream.range(0, 16)
         .boxed()
         .map(var2x -> this.func_219113_d(Гд.from(var2, var2x).asLong()))
         .filter(Optional::isPresent)
         .flatMap(var2x -> ((вС)var2x.get()).getRecords(var1, var3));
   }

   public long getCountInRange(Predicate var1, цМ var2, int var3, М1$ф var4) {
      return this.func_219146_b(var1, var2, var3, var4).count();
   }

   @Override
   protected void markDirty(long var1) {
      super.markDirty(var1);
      this.distanceTracker.updateSourceLevel(var1, this.distanceTracker.getSourceLevel(var1), false);
   }

   private static boolean hasAnyPOI(кН var0) {
      return var0.isValidPOIState(Гш.BLOCKS_OF_INTEREST::contains);
   }

   public Stream getInSquare(Predicate var1, цМ var2, int var3, М1$ф var4) {
      int var5 = Math.floorDiv(var3, 16) + 1;
      return ъС.getAllInBox(new ъС(var2), var5).flatMap(var3x -> this.getInChunk(var1, var3x, var4)).filter(var2x -> {
         цМ var3x = var2x.getPos();
         return Math.abs(var3x.getX() - var2.getX()) <= var3 && Math.abs(var3x.getZ() - var2.getZ()) <= var3;
      });
   }

   public boolean hasTypeAtPosition(Гш var1, цМ var2) {
      Optional var3 = ((вС)this.func_235995_e_(Гд.from(var2).asLong())).getType(var2);
      return var3.isPresent() && ((Гш)var3.get()).equals(var1);
   }

   public void ensureLoadedAndValid(да var1, цМ var2, int var3) {
      Гд.func_229421_b_(new ъС(var2), Math.floorDiv(var3, 16))
         .map(var1x -> Pair.of(var1x, this.func_219113_d(var1x.asLong())))
         .filter(var0 -> !((Optional)var0.getSecond()).map(вС::isValid).orElse(false))
         .map(var0 -> ((Гд)var0.getFirst()).asChunkPos())
         .filter(var1x -> this.loadedChunks.add(var1x.asLong()))
         .forEach(var1x -> var1.getChunk(var1x.x, var1x.z, РМ.EMPTY));
   }

   private void updateFromSelection(кН var1, Гд var2, BiConsumer var3) {
      var2.allBlocksWithin().forEach(var2x -> {
         йщ var3x = var1.getBlockState(Гд.mask(var2x.getX()), Гд.mask(var2x.getY()), Гд.mask(var2x.getZ()));
         Гш.forState(var3x).ifPresent(var2xx -> var3.accept(var2x, var2xx));
      });
   }

   public boolean release(цМ var1) {
      return ((вС)this.func_235995_e_(Гд.from(var1).asLong())).release(var1);
   }

   public void checkConsistencyWithBlocks(ъС var1, кН var2) {
      Гд var3 = Гд.from(var1, var2.getYLocation() >> 4);
      诶У.acceptOrElse(this.func_219113_d(var3.asLong()), var3x -> var3x.refresh(var3xx -> {
            if (hasAnyPOI(var2)) {
               this.updateFromSelection(var2, var3, var3xx);
            }
         }), () -> {
         if (hasAnyPOI(var2)) {
            вС var3x = (вС)this.func_235995_e_(var3.asLong());
            this.updateFromSelection(var2, var3, var3x::add);
         }
      });
   }

   public Stream findAll(Predicate var1, Predicate var2, цМ var3, int var4, М1$ф var5) {
      return this.func_219146_b(var1, var3, var4, var5).map(2ш::getPos).filter(var2);
   }

   public boolean exists(цМ var1, Predicate var2) {
      return this.func_219113_d(Гд.from(var1).asLong()).map(var2x -> var2x.exists(var1, var2)).orElse(false);
   }

   public Stream func_242324_b(Predicate var1, Predicate var2, цМ var3, int var4, М1$ф var5) {
      return this.findAll(var1, var2, var3, var4, var5).sorted(Comparator.comparingDouble(var1x -> var1x.distanceSq(var3)));
   }

   public int sectionsToVillage(Гд var1) {
      this.distanceTracker.runAllUpdates();
      return this.distanceTracker.getLevel(var1.asLong());
   }

   public Optional getType(цМ var1) {
      вС var2 = (вС)this.func_235995_e_(Гд.from(var1).asLong());
      return var2.getType(var1);
   }
}
