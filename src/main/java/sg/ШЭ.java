package sg;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import org.lwjgl.stb.STBIWriteCallback;
import org.lwjgl.stb.STBIWriteCallbackI;
import org.lwjgl.system.CallbackI;
import org.lwjgl.system.NativeResource;
import org.lwjgl.system.Pointer;
import org.lwjgl.system.CallbackI.V;

class ШЭ extends STBIWriteCallback implements AutoCloseable, Pointer, NativeResource, CallbackI, V, STBIWriteCallbackI {
   WritableByteChannel channel;
   IOException exception;

   private ШЭ(WritableByteChannel var1) {
      this.channel = var1;
   }

   public void propagateException() {
      if (this.exception != null) {
         throw this.exception;
      }
   }

   public void invoke(long var1, long var3, int var5) {
      ByteBuffer var6 = getData(var3, var5);
      this.channel.write(var6);
   }
}
