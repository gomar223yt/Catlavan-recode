package catlavan.network;

import catlavan.util.VideoCaptureBuilder;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import sg.Тщ;
import sg.Ща;
import sg.щЖ;
import sg.西ж;

public class ViaVersionConfig implements Predicate {
   static ViaVersionConfig INSTANCE;
   File configFile = new File(西ж.getInstance().gameDir, "\\catlavan\\viaversion.json");
   Ща versionTextField;
   List protocolVersions;
   static int currentProtocolVersion = 754;

   public static void init() {
      INSTANCE = new ViaVersionConfig();
   }

   public File getConfigFile() {
      return this.configFile;
   }

   public Ща getVersionTextField() {
      return this.versionTextField;
   }

   public List getProtocolVersions() {
      return this.protocolVersions;
   }

   public static void refreshCurrentVersion() {
      currentProtocolVersion = Тщ.getVersion().getProtocolVersion();
   }

   public ViaVersionConfig() {
      List var1 = ProtocolVersion.getProtocols()
         .stream()
         .filter(var0 -> var0.getVersion() == 47 || var0.getVersion() >= 107)
         .sorted((var0, var1x) -> Integer.compare(var1x.getVersion(), var0.getVersion()))
         .toList();
      this.protocolVersions = new ArrayList(var1.size() + 1);
      this.protocolVersions.addAll(var1);
      VideoCaptureBuilder.create().withFile(this.configFile).withQuality(754).build();
      this.versionTextField = new Ща(
         西ж.getInstance().fontRenderer, 5, 5, 100, 20, щЖ.getTextComponentOrEmpty(ProtocolVersion.getProtocol(currentProtocolVersion).getName())
      );
   }
}
