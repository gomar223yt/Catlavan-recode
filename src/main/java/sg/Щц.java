package sg;

import com.google.common.cache.CacheLoader;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.properties.Property;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;

class Щц extends CacheLoader implements Consumer {
   MinecraftSessionService val$sessionService;

   public Map load(String var1) {
      GameProfile var2 = new GameProfile((UUID)null, "dummy_mcdummyface");
      var2.getProperties().put("textures", new Property("textures", var1, ""));
      return this.val$sessionService.getTextures(var2, false);
   }

   Щц(пь var1, MinecraftSessionService var2) {
      this.val$sessionService = var2;
      super();
   }
}
