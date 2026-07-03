package sg;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.openal.AL;
import org.lwjgl.openal.AL10;
import org.lwjgl.openal.ALC;
import org.lwjgl.openal.ALC10;
import org.lwjgl.openal.ALCCapabilities;
import org.lwjgl.openal.ALCapabilities;
import org.lwjgl.system.MemoryStack;

public class Йа implements уу {
   static уу DUMMY_HANDLER;
   уу staticHandler;
   уу streamingHandler;
   Е诶 listener;
   long context;
   long device;
   static Logger LOGGER;

   public Йа() {
      this.staticHandler = DUMMY_HANDLER;
      this.streamingHandler = DUMMY_HANDLER;
      this.listener = new Е诶();
   }

   public String getDebugString() {
      return String.format(
         "Sounds: %d/%d + %d/%d",
         this.staticHandler.getActiveSoundSourceCount(),
         this.staticHandler.getMaxSoundSources(),
         this.streamingHandler.getActiveSoundSourceCount(),
         this.streamingHandler.getMaxSoundSources()
      );
   }

   @Override
   public void unload() {
      this.staticHandler.unload();
      this.streamingHandler.unload();
      ALC10.alcDestroyContext(this.context);
      if (this.device != 0L) {
         ALC10.alcCloseDevice(this.device);
      }
   }

   private int getMaxChannels() {
      MemoryStack var2 = MemoryStack.stackPush();
      int var3 = ALC10.alcGetInteger(this.device, 4098);
      if (Ью.checkALCError(this.device, "Get attributes size")) {
         throw new IllegalStateException("Failed to get OpenAL attributes");
      } else {
         IntBuffer var4 = var2.mallocInt(var3);
         ALC10.alcGetIntegerv(this.device, 4099, var4);
         if (Ью.checkALCError(this.device, "Get attributes")) {
            throw new IllegalStateException("Failed to get OpenAL attributes");
         } else {
            int var5 = 0;

            while (var5 < var3) {
               int var6 = var4.get(var5++);
               if (var6 == 0) {
                  byte var8 = 30;
                  if (var2 != null) {
                     var2.close();
                  }

                  return var8;
               }

               int var7 = var4.get(var5++);
               if (var6 == 4112) {
                  if (var2 != null) {
                     var2.close();
                  }

                  return var7;
               }
            }

            byte var10 = 30;
            if (var2 != null) {
               var2.close();
            }

            return var10;
         }
      }
   }

   public void init() {
      this.device = openDevice();
      ALCCapabilities var1 = ALC.createCapabilities(this.device);
      if (Ью.checkALCError(this.device, "Get capabilities")) {
         throw new IllegalStateException("Failed to get OpenAL capabilities");
      } else if (!var1.OpenALC11) {
         throw new IllegalStateException("OpenAL 1.1 not supported");
      } else {
         this.context = ALC10.alcCreateContext(this.device, (IntBuffer)null);
         ALC10.alcMakeContextCurrent(this.context);
         int var2 = this.getMaxChannels();
         int var3 = УХ.clamp((int)УХ.sqrt((float)var2), 2, 8);
         int var4 = УХ.clamp(var2 - var3, 8, 255);
         this.staticHandler = new 弟ч(var4);
         this.streamingHandler = new 弟ч(var3);
         ALCapabilities var5 = AL.createCapabilities(var1);
         Ью.checkALError("Initialization");
         if (!var5.AL_EXT_source_distance_model) {
            throw new IllegalStateException("AL_EXT_source_distance_model is not supported");
         } else {
            AL10.alEnable(512);
            if (!var5.AL_EXT_LINEAR_DISTANCE) {
               throw new IllegalStateException("AL_EXT_LINEAR_DISTANCE is not supported");
            } else {
               Ью.checkALError("Enable per-source distance models");
               LOGGER.info("OpenAL initialized.");
            }
         }
      }
   }

   public static void ЛЙ() {
      LOGGER = LogManager.getLogger();
      DUMMY_HANDLER = new ЗГ();
   }

   public void release(ЮО var1) {
      if (!this.staticHandler.freeSource(var1) && !this.streamingHandler.freeSource(var1)) {
         throw new IllegalStateException("Tried to release unknown channel");
      }
   }

   private static long openDevice() {
      for (int var0 = 0; var0 < 3; var0++) {
         long var1 = ALC10.alcOpenDevice((ByteBuffer)null);
         if (var1 != 0L && !Ью.checkALCError(var1, "Open device")) {
            return var1;
         }
      }

      throw new IllegalStateException("Failed to open OpenAL device");
   }

   public ЮО getSource(ЭХ var1) {
      return (var1 == ЭХ.STREAMING ? this.streamingHandler : this.staticHandler).getSource();
   }

   public Е诶 getListener() {
      return this.listener;
   }
}
