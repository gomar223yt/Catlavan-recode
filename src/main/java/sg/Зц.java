package sg;

import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;

public interface Зц extends Runnable {
   void onSkinTextureAvailable(Type var1, до var2, MinecraftProfileTexture var3);
}
