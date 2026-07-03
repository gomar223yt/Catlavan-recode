package sg;

import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import javax.sound.sampled.AudioFormat;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.openal.AL10;

public class ЮО implements Consumer {
   AtomicBoolean playing = new AtomicBoolean(true);
   int id;
   int defaultByteBufferCapacity = 16384;
   Ч4 audioStream;
   Logger LOGGER;

   public void stop() {
      if (this.playing.get()) {
         AL10.alSourceStop(this.id);
         Ью.checkALError("Stop");
      }
   }

   public void resume() {
      if (this.getState() == 4115) {
         AL10.alSourcePlay(this.id);
      }
   }

   private int getState() {
      return !this.playing.get() ? 4116 : AL10.alGetSourcei(this.id, 4112);
   }

   public void pause() {
      if (this.getState() == 4114) {
         AL10.alSourcePause(this.id);
      }
   }

   public void setNoAttenuation() {
      AL10.alSourcei(this.id, 53248, 0);
   }

   public void play() {
      AL10.alSourcePlay(this.id);
   }

   private static int getSampleSize(AudioFormat var0, int var1) {
      return (int)((float)(var1 * var0.getSampleSizeInBits()) / 8.0F * (float)var0.getChannels() * var0.getSampleRate());
   }

   public void updateSource(Ды var1) {
      AL10.alSourcefv(this.id, 4100, new float[]{(float)var1.x, (float)var1.y, (float)var1.z});
   }

   public void setPitch(float var1) {
      AL10.alSourcef(this.id, 4099, var1);
   }

   public void setGain(float var1) {
      AL10.alSourcef(this.id, 4106, var1);
   }

   public void setRelative(boolean var1) {
      AL10.alSourcei(this.id, 514, var1 ? 1 : 0);
   }

   public void setLinearAttenuation(float var1) {
      AL10.alSourcei(this.id, 53248, 53251);
      AL10.alSourcef(this.id, 4131, var1);
      AL10.alSourcef(this.id, 4129, 1.0F);
      AL10.alSourcef(this.id, 4128, 0.0F);
   }

   static ЮО allocateNewSource() {
      int[] var0 = new int[1];
      AL10.alGenSources(var0);
      return Ью.checkALError("Allocate new source") ? null : new ЮО(var0[0]);
   }

   private ЮО(int var1) {
      this.id = var1;
   }

   public void tick() {
      if (this.audioStream != null) {
         int var1 = this.removeProcessedBuffers();
         this.readFromStream(var1);
      }
   }

   public void bindBuffer(9И var1) {
      var1.getBuffer().ifPresent(var1x -> AL10.alSourcei(this.id, 4105, var1x));
   }

   private int removeProcessedBuffers() {
      int var1 = AL10.alGetSourcei(this.id, 4118);
      if (var1 > 0) {
         int[] var2 = new int[var1];
         AL10.alSourceUnqueueBuffers(this.id, var2);
         Ью.checkALError("Unqueue buffers");
         AL10.alDeleteBuffers(var2);
         Ью.checkALError("Remove processed buffers");
      }

      return var1;
   }

   private void readFromStream(int var1) {
      if (this.audioStream != null) {
         for (int var2 = 0; var2 < var1; var2++) {
            ByteBuffer var3 = this.audioStream.readOggSoundWithCapacity(this.defaultByteBufferCapacity);
            if (var3 != null) {
               new 9И(var3, this.audioStream.getAudioFormat()).getUntrackedBuffer().ifPresent(var1x -> AL10.alSourceQueueBuffers(this.id, new int[]{var1x}));
            }
         }
      }
   }

   public boolean isStopped() {
      return this.getState() == 4116;
   }

   public void setLooping(boolean var1) {
      AL10.alSourcei(this.id, 4103, var1 ? 1 : 0);
   }

   public static void _ЗЩ/* $VF was: 4ЗЩ*/() {
      LOGGER = LogManager.getLogger();
   }

   public void playStreamableSounds(Ч4 var1) {
      this.audioStream = var1;
      AudioFormat var2 = var1.getAudioFormat();
      this.defaultByteBufferCapacity = getSampleSize(var2, 1);
      this.readFromStream(4);
   }

   public void close() {
      if (this.playing.compareAndSet(true, false)) {
         AL10.alSourceStop(this.id);
         Ью.checkALError("Stop");
         if (this.audioStream != null) {
            this.audioStream.close();
            this.removeProcessedBuffers();
            this.audioStream = null;
         }

         AL10.alDeleteSources(new int[]{this.id});
         Ью.checkALError("Cleanup");
      }
   }
}
