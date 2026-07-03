package sg;

import com.google.gson.JsonObject;
import com.mojang.bridge.game.GameVersion;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.UUID;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 弟ф implements GameVersion {
   String id;
   String name;
   String releaseTarget;
   boolean stable;
   int worldVersion;
   int protocolVersion;
   int packVersion;
   Date buildTime;
   Logger LOGGER;
   GameVersion GAME_VERSION;

   private 弟ф(JsonObject var1) {
      this.id = 必Ь.getString(var1, "id");
      this.name = 必Ь.getString(var1, "name");
      this.releaseTarget = 必Ь.getString(var1, "release_target");
      this.stable = 必Ь.getBoolean(var1, "stable");
      this.worldVersion = 必Ь.getInt(var1, "world_version");
      this.protocolVersion = 必Ь.getInt(var1, "protocol_version");
      this.packVersion = 必Ь.getInt(var1, "pack_version");
      this.buildTime = Date.from(ZonedDateTime.parse(必Ь.getString(var1, "build_time")).toInstant());
   }

   public Date getBuildTime() {
      return this.buildTime;
   }

   public static GameVersion load() {
      InputStream var0 = 弟ф.class.getResourceAsStream("/version.json");
      if (var0 == null) {
         LOGGER.warn("Missing version information!");
         GameVersion var5 = GAME_VERSION;
         if (var0 != null) {
            var0.close();
         }

         return var5;
      } else {
         InputStreamReader var2 = new InputStreamReader(var0);
         弟ф var1 = new 弟ф(必Ь.fromJson(var2));
         var2.close();
         if (var0 != null) {
            var0.close();
         }

         return var1;
      }
   }

   public String getId() {
      return this.id;
   }

   public int getWorldVersion() {
      return this.worldVersion;
   }

   public int getPackVersion() {
      return this.packVersion;
   }

   public static void КАю() {
      LOGGER = LogManager.getLogger();
      GAME_VERSION = new 弟ф();
   }

   public int getProtocolVersion() {
      return this.protocolVersion;
   }

   public String getReleaseTarget() {
      return this.releaseTarget;
   }

   public String getName() {
      return this.name;
   }

   private 弟ф() {
      this.id = UUID.randomUUID().toString().replaceAll("-", "");
      this.name = "1.16.5";
      this.stable = true;
      this.worldVersion = 2586;
      this.protocolVersion = Тщ.func_244709_b();
      this.packVersion = 6;
      this.buildTime = new Date();
      this.releaseTarget = "1.16.5";
   }

   public boolean isStable() {
      return this.stable;
   }
}
