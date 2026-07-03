package sg;

import com.google.common.collect.Maps;
import com.mojang.serialization.DynamicOps;
import java.io.BufferedOutputStream;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.zip.ZipOutputStream;

public class Б衣$西 implements AutoCloseable {
   Б衣 this$0;
   String saveName;
   Path saveDir;
   Map localPathCache;
   цф saveDirLockManager;

   public void updateSaveName(String var1) {
      this.validateSaveDirLock();
      File var2 = new File(this.this$0.savesDir.toFile(), this.saveName);
      if (var2.exists()) {
         File var3 = new File(var2, "level.dat");
         if (var3.exists()) {
            ЛЛ var4 = В1.readCompressed(var3);
            ЛЛ var5 = var4.getCompound("Data");
            var5.putString("LevelName", var1);
            В1.writeCompressed(var4, var3);
         }
      }
   }

   public File getIconFile() {
      this.validateSaveDirLock();
      return this.saveDir.resolve("icon.png").toFile();
   }

   public void deleteSave() {
      this.validateSaveDirLock();
      Path var1 = this.saveDir.resolve("session.lock");
      byte var2 = 1;
      if (var2 <= 5) {
         Б衣.LOGGER.info("Attempt {}...", Integer.valueOf(var2));
         Files.walkFileTree(this.saveDir, new sg.Б衣.ф(this, var1));
      }
   }

   public Б衣$西(Б衣 var1, String var2) {
      this.this$0 = var1;
      super();
      this.localPathCache = Maps.newHashMap();
      this.saveName = var2;
      this.saveDir = var1.savesDir.resolve(var2);
      this.saveDirLockManager = цф.func_232998_a_(this.saveDir);
   }

   public Path resolveFilePath(и1 var1) {
      return this.localPathCache.computeIfAbsent(var1, var1x -> this.saveDir.resolve(var1x.getFileName()));
   }

   @Override
   public void close() {
      this.saveDirLockManager.close();
   }

   public void saveLevel(п1 var1, ьа var2, ЛЛ var3) {
      File var4 = this.saveDir.toFile();
      ЛЛ var5 = var2.serialize(var1, var3);
      ЛЛ var6 = new ЛЛ();
      var6.put("Data", var5);
      File var7 = File.createTempFile("level", ".dat", var4);
      В1.writeCompressed(var6, var7);
      File var8 = new File(var4, "level.dat_old");
      File var9 = new File(var4, "level.dat");
      诶У.backupThenUpdate(var9, var7, var8);
   }

   public File getDimensionFolder(мд var1) {
      return ИУ.getDimensionFolder(var1, this.saveDir.toFile());
   }

   public Ле readWorldSummary() {
      this.validateSaveDirLock();
      return (Ле)this.this$0.readFromLevelData(this.saveDir.toFile(), this.this$0.readWorldSummary(this.saveDir.toFile(), false));
   }

   public ьа readServerConfiguration(DynamicOps var1, мц var2) {
      this.validateSaveDirLock();
      return (ьа)this.this$0.readFromLevelData(this.saveDir.toFile(), Б衣.readServerWorldInfo(var1, var2));
   }

   public boolean convertRegions(гН var1) {
      this.validateSaveDirLock();
      return 8ь.convertRegions(this, var1);
   }

   public мц readDatapackCodec() {
      this.validateSaveDirLock();
      return (мц)this.this$0.readFromLevelData(this.saveDir.toFile(), (var0, var1) -> Б衣.readWorldDatapackCodec(var0, var1));
   }

   public long createBackup() {
      this.validateSaveDirLock();
      String var1 = LocalDateTime.now().format(Б衣.BACKUP_DATE_FORMAT) + "_" + this.saveName;
      Path var2 = this.this$0.getBackupsFolder();
      Files.createDirectories(Files.exists(var2) ? var2.toRealPath() : var2);
      Path var3 = var2.resolve(ЯП.findAvailableName(var2, var1, ".zip"));
      ZipOutputStream var4 = new ZipOutputStream(new BufferedOutputStream(Files.newOutputStream(var3)));
      Path var5 = Paths.get(this.saveName);
      Files.walkFileTree(this.saveDir, new sg.Б衣.Л(this, var5, var4));
      var4.close();
      return Files.size(var3);
   }

   public String getSaveName() {
      return this.saveName;
   }

   private void validateSaveDirLock() {
      if (!this.saveDirLockManager.func_232997_a_()) {
         throw new IllegalStateException("Lock is no longer valid");
      }
   }

   public М getPlayerDataManager() {
      this.validateSaveDirLock();
      return new М(this, this.this$0.dataFixer);
   }

   public boolean isSaveFormatOutdated() {
      Ле var1 = this.readWorldSummary();
      return var1 != null && var1.getVersionData().getStorageVersionID() != this.this$0.getStorageVersionId();
   }

   public void saveLevel(п1 var1, ьа var2) {
      this.saveLevel(var1, var2, (ЛЛ)null);
   }
}
