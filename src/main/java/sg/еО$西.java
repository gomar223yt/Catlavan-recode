package sg;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.Flushable;
import java.nio.ByteBuffer;

class еО$西 extends ByteArrayOutputStream implements AutoCloseable, Closeable, Flushable {
   еО this$0;
   ъС pos;
   byte[] buf;
   int count;

   public еО$西(еО var1, ъС var2) {
      this.this$0 = var1;
      super(8096);
      super.write(0);
      super.write(0);
      super.write(0);
      super.write(0);
      super.write(var1.field_227125_e_.func_227165_a_());
      this.pos = var2;
   }

   @Override
   public void close() {
      ByteBuffer var1 = ByteBuffer.wrap(this.buf, 0, this.count);
      var1.putInt(0, this.count - 5 + 1);
      this.this$0.func_227135_a_(this.pos, var1);
   }
}
