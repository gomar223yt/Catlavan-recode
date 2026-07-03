package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.longs.Long2IntFunction;
import it.unimi.dsi.fastutil.shorts.Short2ObjectMap;
import it.unimi.dsi.fastutil.shorts.Short2ObjectOpenHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.LongToIntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.util.Supplier;

public class вС implements Function, it.unimi.dsi.fastutil.Function, LongToIntFunction, Long2IntFunction {
   Short2ObjectMap records = new Short2ObjectOpenHashMap();
   static Logger LOGGER;
   Map byType = Maps.newHashMap();
   Runnable onChange;
   boolean valid;

   public void remove(цМ var1) {
      2ш var2 = (2ш)this.records.remove(Гд.toRelativeOffset(var1));
      if (var2 == null) {
         LOGGER.error("POI data mismatch: never registered at " + var1);
      } else {
         ((Set)this.byType.get(var2.getType())).remove(var2);
         LOGGER.debug("Removed POI of type {} @ {}", new Supplier[]{var2::getType, var2::getPos});
         this.onChange.run();
      }
   }

   private void clear() {
      this.records.clear();
      this.byType.clear();
   }

   public boolean exists(цМ var1, Predicate var2) {
      short var3 = Гд.toRelativeOffset(var1);
      2ш var4 = (2ш)this.records.get(var3);
      return var4 != null && var2.test(var4.getType());
   }

   public Optional getType(цМ var1) {
      short var2 = Гд.toRelativeOffset(var1);
      2ш var3 = (2ш)this.records.get(var2);
      return var3 != null ? Optional.of(var3.getType()) : Optional.empty();
   }

   boolean isValid() {
      return this.valid;
   }

   public static void м3() {
      LOGGER = LogManager.getLogger();
   }

   public вС(Runnable var1) {
      this(var1, true, ImmutableList.of());
   }

   public static Codec func_234158_a_(Runnable var0) {
      return RecordCodecBuilder.create(
            var1 -> var1.group(
                     RecordCodecBuilder.point(var0),
                     Codec.BOOL.optionalFieldOf("Valid", false).forGetter(var0xx -> var0xx.valid),
                     2ш.func_234150_a_(var0).listOf().fieldOf("Records").forGetter(var0xx -> ImmutableList.copyOf(var0xx.records.values()))
                  )
                  .apply(var1, вС::new)
         )
         .orElseGet(诶У.func_240982_a_("Failed to read POI section: ", LOGGER::error), () -> new вС(var0, false, ImmutableList.of()));
   }

   private boolean add(2ш var1) {
      цМ var2 = var1.getPos();
      Гш var3 = var1.getType();
      short var4 = Гд.toRelativeOffset(var2);
      2ш var5 = (2ш)this.records.get(var4);
      if (var5 != null) {
         if (var3.equals(var5.getType())) {
            return false;
         }

         String var6 = "POI data mismatch: already registered at " + var2;
         if (Тщ.developmentMode) {
            throw (IllegalStateException)诶У.pauseDevMode(new IllegalStateException(var6));
         }

         LOGGER.error(var6);
      }

      this.records.put(var4, var1);
      this.byType.computeIfAbsent(var3, var0 -> Sets.newHashSet()).add(var1);
      return true;
   }

   public Stream getRecords(Predicate var1, М1$ф var2) {
      return this.byType
         .entrySet()
         .stream()
         .filter(var1x -> var1.test((Гш)var1x.getKey()))
         .flatMap(var0 -> ((Set)var0.getValue()).stream())
         .filter(var2.getTest());
   }

   public void refresh(Consumer var1) {
      if (!this.valid) {
         Short2ObjectOpenHashMap var2 = new Short2ObjectOpenHashMap(this.records);
         this.clear();
         var1.accept((var2x, var3) -> {
            short var4 = Гд.toRelativeOffset(var2x);
            2ш var5 = (2ш)var2.computeIfAbsent(var4, var3x -> new 2ш(var2x, var3, this.onChange));
            this.add(var5);
         });
         this.valid = true;
         this.onChange.run();
      }
   }

   private вС(Runnable var1, boolean var2, List var3) {
      this.onChange = var1;
      this.valid = var2;
      var3.forEach(this::add);
   }

   public boolean release(цМ var1) {
      2ш var2 = (2ш)this.records.get(Гд.toRelativeOffset(var1));
      if (var2 == null) {
         throw (IllegalStateException)诶У.pauseDevMode(new IllegalStateException("POI never registered at " + var1));
      } else {
         boolean var3 = var2.release();
         this.onChange.run();
         return var3;
      }
   }

   public void add(цМ var1, Гш var2) {
      if (this.add(new 2ш(var1, var2, this.onChange))) {
         LOGGER.debug("Added POI of type {} @ {}", new Supplier[]{() -> var2, () -> var1});
         this.onChange.run();
      }
   }
}
