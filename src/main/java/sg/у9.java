package sg;

import com.google.common.collect.Lists;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.List;
import org.lwjgl.BufferUtils;

class у9 implements Runnable {
   ByteBuffer currentBuffer;
   List storedBuffers = Lists.newArrayList();
   int filledBytes;
   int bufferCapacity;

   public void appendOggAudioBytes(float var1) {
      if (this.currentBuffer.remaining() == 0) {
         ((Buffer)this.currentBuffer).flip();
         this.storedBuffers.add(this.currentBuffer);
         this.createBuffer();
      }

      int var2 = УХ.clamp((int)(var1 * 32767.5F - 0.5F), -32768, 32767);
      this.currentBuffer.putShort((short)var2);
      this.filledBytes += 2;
   }

   public у9(int var1) {
      this.bufferCapacity = var1 + 1 & -2;
      this.createBuffer();
   }

   private void createBuffer() {
      this.currentBuffer = BufferUtils.createByteBuffer(this.bufferCapacity);
   }

   public ByteBuffer mergeBuffers() {
      ((Buffer)this.currentBuffer).flip();
      if (this.storedBuffers.isEmpty()) {
         return this.currentBuffer;
      } else {
         ByteBuffer var1 = BufferUtils.createByteBuffer(this.filledBytes);
         this.storedBuffers.forEach(var1::put);
         var1.put(this.currentBuffer);
         ((Buffer)var1).flip();
         return var1;
      }
   }
}
