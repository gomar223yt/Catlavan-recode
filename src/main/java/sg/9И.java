package sg;

import java.nio.ByteBuffer;
import java.util.OptionalInt;
import javax.sound.sampled.AudioFormat;
import org.lwjgl.openal.AL10;

public class 9И implements Runnable {
   boolean hasBuffer;
   int buffer;
   ByteBuffer inputBuffer;
   AudioFormat audioFormat;

   public void deleteBuffer() {
      if (this.hasBuffer) {
         AL10.alDeleteBuffers(new int[]{this.buffer});
         if (Ью.checkALError("Deleting stream buffers")) {
            return;
         }
      }

      this.hasBuffer = false;
   }

   OptionalInt getBuffer() {
      if (!this.hasBuffer) {
         if (this.inputBuffer == null) {
            return OptionalInt.empty();
         }

         int var1 = Ью.getFormat(this.audioFormat);
         int[] var2 = new int[1];
         AL10.alGenBuffers(var2);
         if (Ью.checkALError("Creating buffer")) {
            return OptionalInt.empty();
         }

         AL10.alBufferData(var2[0], var1, this.inputBuffer, (int)this.audioFormat.getSampleRate());
         if (Ью.checkALError("Assigning buffer data")) {
            return OptionalInt.empty();
         }

         this.buffer = var2[0];
         this.hasBuffer = true;
         this.inputBuffer = null;
      }

      return OptionalInt.of(this.buffer);
   }

   public _И/* $VF was: 9И*/(ByteBuffer var1, AudioFormat var2) {
      this.inputBuffer = var1;
      this.audioFormat = var2;
   }

   public OptionalInt getUntrackedBuffer() {
      OptionalInt var1 = this.getBuffer();
      this.hasBuffer = false;
      return var1;
   }
}
