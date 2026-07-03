package catlavan.network;

import catlavan.util.PlatformLoader;
import com.viaversion.viaversion.ViaManagerImpl;
import com.viaversion.viaversion.ViaManagerImpl.ViaManagerBuilder;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.protocol.ProtocolManagerImpl;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.logging.Logger;
import org.apache.logging.log4j.LogManager;
import sg.1Т;
import sg.Еу;
import sg.ЪД;
import sg.хС;
import sg.цГ;
import sg.ъl;

public class ViaVersionManager implements BooleanSupplier {
   LinkedList platformList;
   File dataFolder;
   int nativeProtocolVersion;
   BooleanSupplier forceVersionSupplier;
   Supplier customBuilderSupplier;
   Consumer onVersionChange;
   Consumer builderConsumer;
   Consumer platformConsumer;
   static ViaVersionManager INSTANCE;
   static Logger logger;
   static Map versionMap;
   цГ forcedVersion;
   цГ activeVersion;
   PlatformLoader viaVersionPlatform;
   PlatformLoader viaBackwardsPlatform;

   public ViaVersionManager(LinkedList var1, File var2, int var3, BooleanSupplier var4, Supplier var5, Consumer var6, Consumer var7, Consumer var8) {
      this.platformList = var1;
      this.dataFolder = new File(var2, "viaversion");
      this.nativeProtocolVersion = var3;
      this.forceVersionSupplier = var4;
      this.customBuilderSupplier = var5;
      this.onVersionChange = var6;
      this.builderConsumer = var7;
      this.platformConsumer = var8;
      INSTANCE = this;
      this.method6968();
   }

   public static ViaVersionManager getInstance() {
      return INSTANCE;
   }

   public void method6968() {
      for (PlatformLoader var2 : this.platformList) {
         var2.runPostLoad();
      }

      for (ProtocolVersion var6 : PlatformLoader.loadedPlatforms) {
         versionMap.put(var6, new цГ(var6.getVersion(), var6.getName(), PlatformLoader.loadedPlatforms.indexOf(var6)));
      }

      this.activeVersion = this.forcedVersion = getVersionByProtocol(ProtocolVersion.getProtocol(this.nativeProtocolVersion));
      Еу var5 = new Еу(logger);
      ViaManagerBuilder var7 = ViaManagerImpl.builder().platform(var5).loader(new ЪД()).injector(new 1Т());
      if (this.builderConsumer != null) {
         this.builderConsumer.accept(var7);
      }

      Via.init(var7.build());
      ViaManagerImpl var3 = (ViaManagerImpl)Via.getManager();
      var3.addEnableListener(() -> {
         for (PlatformLoader var2x : this.platformList) {
            var2x.load(logger);
         }
      });
      var3.init();
      var3.onServerLoaded();
      var3.getProtocolManager().setMaxProtocolPathSize(Integer.MAX_VALUE);
      var3.getProtocolManager().setMaxPathDeltaIncrease(-1);
      ((ProtocolManagerImpl)var3.getProtocolManager()).refreshVersions();
   }

   public int getNativeVersion() {
      return this.nativeProtocolVersion;
   }

   public цГ getActiveVersion() {
      return this.forceVersionSupplier != null && this.forceVersionSupplier.getAsBoolean() ? this.forcedVersion : this.activeVersion;
   }

   public Supplier getCustomBuilderSupplier() {
      return this.customBuilderSupplier;
   }

   public static цГ getVersionByIndex(int var0) {
      return versionMap.values().stream().filter(var1 -> var1.getVersion() == var0).findFirst().orElse(null);
   }

   public List getPlatformList() {
      return this.platformList;
   }

   public void setActiveVersion(цГ var1) {
      this.activeVersion = var1;
      if (this.platformConsumer != null) {
         this.platformConsumer.accept(this.activeVersion);
      }
   }

   public static List getVersionKeys() {
      return new LinkedList(versionMap.keySet());
   }

   public static boolean method8561(String var0) {
      Class.forName(var0);
      return true;
   }

   public static void staticInit() {
      logger = new ъl(LogManager.getLogger("ViaVersion"));
      viaVersionPlatform = new PlatformLoader("ViaVersion", () -> true, () -> {
      }, var0 -> var0.addAll(Еу.createVersionList()));
      viaBackwardsPlatform = new PlatformLoader(
         "ViaBackwards", () -> method8561("com.viaversion.viabackwards.api.ViaBackwardsPlatform"), () -> new хС(Via.getManager().getPlatform().getDataFolder())
      );
      versionMap = new LinkedHashMap();
   }

   public File getDataFolder() {
      return this.dataFolder;
   }

   public static цГ getVersionByProtocol(ProtocolVersion var0) {
      return (цГ)versionMap.get(var0);
   }

   public Consumer getVersionChangeConsumer() {
      return this.onVersionChange;
   }

   public void setActiveProtocol(ProtocolVersion var1) {
      this.setActiveVersion(getVersionByProtocol(var1));
   }
}
