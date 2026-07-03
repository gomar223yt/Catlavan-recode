package sg;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.IntBuffer;
import java.nio.channels.Channels;
import java.util.function.Function;
import org.lwjgl.stb.STBIEOFCallback;
import org.lwjgl.stb.STBIIOCallbacks;
import org.lwjgl.stb.STBIReadCallback;
import org.lwjgl.stb.STBISkipCallback;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;

public class Ян implements Function {
   static Object STATIC_MONITOR;
   int width;
   int height;

   private static ет func_195695_a(InputStream var0) {
      return (ет)(var0 instanceof FileInputStream ? new жШ(((FileInputStream)var0).getChannel()) : new ЛЧ(Channels.newChannel(var0)));
   }

   public static void Ик() {
      STATIC_MONITOR = new Object();
   }

   @Override
   public String toString() {
      return this.width + " x " + this.height;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Ян(String var1, InputStream var2) {
      Object var3 = STATIC_MONITOR;
      synchronized (STATIC_MONITOR){} // $VF: monitorenter 
      MemoryStack var4 = MemoryStack.stackPush();
      ет var5 = func_195695_a(var2);
      STBIReadCallback var6 = STBIReadCallback.create(var5::func_195682_a);
      STBISkipCallback var7 = STBISkipCallback.create(var5::func_195686_a);
      STBIEOFCallback var8 = STBIEOFCallback.create(var5::func_195685_a);
      STBIIOCallbacks var9 = STBIIOCallbacks.mallocStack(var4);
      var9.read(var6);
      var9.skip(var7);
      var9.eof(var8);
      IntBuffer var10 = var4.mallocInt(1);
      IntBuffer var11 = var4.mallocInt(1);
      IntBuffer var12 = var4.mallocInt(1);
      if (!STBImage.stbi_info_from_callbacks(var9, 0L, var10, var11, var12)) {
         throw new IOException("Could not read info from the PNG file " + var1 + " " + STBImage.stbi_failure_reason());
      } else {
         this.width = var10.get(0);
         this.height = var11.get(0);
         if (var8 != null) {
            var8.close();
         }

         if (var7 != null) {
            var7.close();
         }

         if (var6 != null) {
            var6.close();
         }

         if (var5 != null) {
            var5.close();
         }

         if (var4 != null) {
            var4.close();
         }

         // $VF: monitorexit
      }
   }
}
