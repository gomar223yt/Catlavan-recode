package sg;

import java.io.EOFException;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import org.lwjgl.system.MemoryUtil;

class ЛЧ extends ет implements AutoCloseable {
   long field_195690_c = MemoryUtil.nmemAlloc(128L);
   ReadableByteChannel channel;
   int field_195693_f;
   int field_195692_e;
   int field_195691_d = 128;

   @Override
   public void close() {
      MemoryUtil.nmemFree(this.field_195690_c);
      this.channel.close();
   }

   @Override
   public int func_195683_b(long var1, int var3) {
      this.func_195688_b(var3);
      if (var3 + this.field_195693_f > this.field_195692_e) {
         var3 = this.field_195692_e - this.field_195693_f;
      }

      MemoryUtil.memCopy(this.field_195690_c + (long)this.field_195693_f, var1, (long)var3);
      this.field_195693_f += var3;
      return var3;
   }

   private ЛЧ(ReadableByteChannel var1) {
      this.channel = var1;
   }

   @Override
   public void func_195684_a(int var1) {
      if (var1 > 0) {
         this.func_195688_b(var1);
         if (var1 + this.field_195693_f > this.field_195692_e) {
            throw new EOFException("Can't skip past the EOF.");
         }
      }

      if (this.field_195693_f + var1 < 0) {
         throw new IOException("Can't seek before the beginning: " + (this.field_195693_f + var1));
      } else {
         this.field_195693_f += var1;
      }
   }

   private void func_195688_b(int var1) {
      ByteBuffer var2 = MemoryUtil.memByteBuffer(this.field_195690_c, this.field_195691_d);
      if (var1 + this.field_195693_f > this.field_195691_d) {
         this.field_195691_d = var1 + this.field_195693_f;
         var2 = MemoryUtil.memRealloc(var2, this.field_195691_d);
         this.field_195690_c = MemoryUtil.memAddress(var2);
      }

      ((Buffer)var2).position(this.field_195692_e);

      while (var1 + this.field_195693_f > this.field_195692_e) {
         int var3 = this.channel.read(var2);
         if (var3 == -1) {
            this.field_195692_e = var2.position();
            break;
         }

         this.field_195692_e = var2.position();
      }
   }
}
