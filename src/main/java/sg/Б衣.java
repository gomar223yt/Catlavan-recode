package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.UnmodifiableIterator;
import com.mojang.datafixers.DataFixer;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Lifecycle;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.SignStyle;
import java.time.temporal.ChronoField;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BiFunction;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Б衣 implements Ц2 {
   Path backupsDir;
   Path savesDir;
   Logger LOGGER;
   DataFixer dataFixer;
   ImmutableList WORLD_GEN_SETTING_STRINGS;
   DateTimeFormatter BACKUP_DATE_FORMAT;

   public Path getBackupsFolder() {
      return this.backupsDir;
   }

   private BiFunction readWorldSummary(File var1, boolean var2) {
      return (var3, var4) -> {
         ЛЛ var5 = В1.readCompressed(var3);
         ЛЛ var6 = var5.getCompound("Data");
         var6.remove("Player");
         int var7 = var6.contains("DataVersion", 99) ? var6.getInt("DataVersion") : -1;
         Dynamic var8 = var4.update(пС.LEVEL.getTypeReference(), new Dynamic(аб.INSTANCE, var6), var7, Тщ.getVersion().getWorldVersion());
         ХЩ var9 = ХЩ.getVersionData(var8);
         int var10 = var9.getStorageVersionID();
         if (var10 != 19132 && var10 != 19133) {
            return null;
         } else {
            boolean var11 = var10 != this.getStorageVersionId();
            File var12 = new File(var1, "icon.png");
            мц var13 = var8.get("DataPacks").result().map(Б衣::decodeDatapackCodec).orElse(мц.VANILLA_CODEC);
            ап var14 = ап.decodeWorldSettings(var8, var13);
            return new Ле(var14, var9, var1.getName(), var11, var2, var12);
         }
      };
   }

   public Path getSavesDir() {
      return this.savesDir;
   }

   public boolean canLoadWorld(String var1) {
      return Files.isDirectory(this.savesDir.resolve(var1));
   }

   public List getSaveList() {
      if (!Files.isDirectory(this.savesDir)) {
         throw new РЬ(new йа("selectWorld.load_folder_access").getString());
      } else {
         ArrayList var1 = Lists.newArrayList();
         File[] var2 = this.savesDir.toFile().listFiles();

         for (File var6 : var2) {
            if (var6.isDirectory()) {
               boolean var7 = цф.func_232999_b_(var6.toPath());
               Ле var8 = (Ле)this.readFromLevelData(var6, this.readWorldSummary(var6, var7));
               if (var8 != null) {
                  var1.add(var8);
               }
            }
         }

         return var1;
      }
   }

   private Object readFromLevelData(File var1, BiFunction var2) {
      if (!var1.exists()) {
         return null;
      } else {
         File var3 = new File(var1, "level.dat");
         if (var3.exists()) {
            Object var4 = var2.apply(var3, this.dataFixer);
            if (var4 != null) {
               return var4;
            }
         }

         var3 = new File(var1, "level.dat_old");
         return var3.exists() ? var2.apply(var3, this.dataFixer) : null;
      }
   }

   private int getStorageVersionId() {
      return 19133;
   }

   public Б衣$西 getLevelSave(String var1) {
      return new Б衣$西(this, var1);
   }

   private static Pair getSettingLifecyclePair(Dynamic var0, DataFixer var1, int var2) {
      Dynamic var3 = var0.get("WorldGenSettings").orElseEmptyMap();
      UnmodifiableIterator var4 = WORLD_GEN_SETTING_STRINGS.iterator();

      while (var4.hasNext()) {
         String var5 = (String)var4.next();
         Optional var6 = var0.get(var5).result();
         if (var6.isPresent()) {
            var3 = var3.set(var5, (Dynamic)var6.get());
         }
      }

      Dynamic var7 = var1.update(7з.WORLD_GEN_SETTINGS, var3, var2, Тщ.getVersion().getWorldVersion());
      DataResult var8 = И2.field_236201_a_.parse(var7);
      return Pair.of(
         var8.resultOrPartial(诶У.func_240982_a_("WorldGenSettings: ", LOGGER::error))
            .orElseGet(
               () -> {
                  2У var1x = (2У)ьЗ.getLookUpCodec(2У.DIMENSION_TYPE_KEY)
                     .codec()
                     .parse(var7)
                     .resultOrPartial(诶У.func_240982_a_("Dimension type registry: ", LOGGER::error))
                     .orElseThrow(() -> new IllegalStateException("Failed to get dimension registry"));
                  2У var2x = (2У)ьЗ.getLookUpCodec(2У.BIOME_KEY)
                     .codec()
                     .parse(var7)
                     .resultOrPartial(诶У.func_240982_a_("Biome registry: ", LOGGER::error))
                     .orElseThrow(() -> new IllegalStateException("Failed to get biome registry"));
                  2У var3x = (2У)ьЗ.getLookUpCodec(2У.NOISE_SETTINGS_KEY)
                     .codec()
                     .parse(var7)
                     .resultOrPartial(诶У.func_240982_a_("Noise settings registry: ", LOGGER::error))
                     .orElseThrow(() -> new IllegalStateException("Failed to get noise settings registry"));
                  return И2.func_242751_a(var1x, var2x, var3x);
               }
            ),
         var8.lifecycle()
      );
   }

   public boolean isNewLevelIdAcceptable(String var1) {
      Path var2 = this.savesDir.resolve(var1);
      Files.createDirectory(var2);
      Files.deleteIfExists(var2);
      return true;
   }

   public Б衣(Path var1, Path var2, DataFixer var3) {
      this.dataFixer = var3;
      Files.createDirectories(Files.exists(var1) ? var1.toRealPath() : var1);
      this.savesDir = var1;
      this.backupsDir = var2;
   }

   private static мц readWorldDatapackCodec(File var0, DataFixer var1) {
      ЛЛ var2 = В1.readCompressed(var0);
      ЛЛ var3 = var2.getCompound("Data");
      var3.remove("Player");
      int var4 = var3.contains("DataVersion", 99) ? var3.getInt("DataVersion") : -1;
      Dynamic var5 = var1.update(пС.LEVEL.getTypeReference(), new Dynamic(аб.INSTANCE, var3), var4, Тщ.getVersion().getWorldVersion());
      return var5.get("DataPacks").result().map(Б衣::decodeDatapackCodec).orElse(мц.VANILLA_CODEC);
   }

   public static void д2() {
      LOGGER = LogManager.getLogger();
      BACKUP_DATE_FORMAT = new DateTimeFormatterBuilder()
         .appendValue(ChronoField.YEAR, 4, 10, SignStyle.EXCEEDS_PAD)
         .appendLiteral('-')
         .appendValue(ChronoField.MONTH_OF_YEAR, 2)
         .appendLiteral('-')
         .appendValue(ChronoField.DAY_OF_MONTH, 2)
         .appendLiteral('_')
         .appendValue(ChronoField.HOUR_OF_DAY, 2)
         .appendLiteral('-')
         .appendValue(ChronoField.MINUTE_OF_HOUR, 2)
         .appendLiteral('-')
         .appendValue(ChronoField.SECOND_OF_MINUTE, 2)
         .toFormatter();
      WORLD_GEN_SETTING_STRINGS = ImmutableList.of(
         "RandomSeed", "generatorName", "generatorOptions", "generatorVersion", "legacy_custom_options", "MapFeatures", "BonusChest"
      );
   }

   private static мц decodeDatapackCodec(Dynamic var0) {
      return мц.CODEC.parse(var0).resultOrPartial(LOGGER::error).orElse(мц.VANILLA_CODEC);
   }

   private static BiFunction readServerWorldInfo(DynamicOps var0, мц var1) {
      return (var2, var3) -> {
         ЛЛ var4 = В1.readCompressed(var2);
         ЛЛ var5 = var4.getCompound("Data");
         ЛЛ var6 = var5.contains("Player", 10) ? var5.getCompound("Player") : null;
         var5.remove("Player");
         int var7 = var5.contains("DataVersion", 99) ? var5.getInt("DataVersion") : -1;
         Dynamic var8 = var3.update(пС.LEVEL.getTypeReference(), new Dynamic(var0, var5), var7, Тщ.getVersion().getWorldVersion());
         Pair var9 = getSettingLifecyclePair(var8, var3, var7);
         ХЩ var10 = ХЩ.getVersionData(var8);
         ап var11 = ап.decodeWorldSettings(var8, var1);
         return а8.decodeWorldInfo(var8, var3, var7, var6, var11, var10, (И2)var9.getFirst(), (Lifecycle)var9.getSecond());
      };
   }

   public static Б衣 create(Path var0) {
      return new Б衣(var0, var0.resolve("../backups"), ЙО.getDataFixer());
   }
}
