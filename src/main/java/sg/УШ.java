package sg;

import com.google.common.base.Charsets;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.glfw.GLFWErrorCallbackI;
import org.lwjgl.glfw.GLFWKeyCallbackI;
import org.lwjgl.system.CallbackI;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.Pointer;
import org.lwjgl.system.CallbackI.V;

public class УШ implements Pointer, CallbackI, V, GLFWKeyCallbackI {
   ByteBuffer buffer = BufferUtils.createByteBuffer(8192);

   public void setClipboardString(long var1, String var3) {
      byte[] var4 = var3.getBytes(Charsets.UTF_8);
      int var5 = var4.length + 1;
      if (var5 < this.buffer.capacity()) {
         copyToClipboard(var1, this.buffer, var4);
      } else {
         ByteBuffer var6 = MemoryUtil.memAlloc(var5);
         copyToClipboard(var1, var6, var4);
         MemoryUtil.memFree(var6);
      }
   }

   private static void copyToClipboard(long var0, ByteBuffer var2, byte[] var3) {
      ((Buffer)var2).clear();
      var2.put(var3);
      var2.put((byte)0);
      ((Buffer)var2).flip();
      GLFW.glfwSetClipboardString(var0, var2);
   }

   public String getClipboardString(long var1, GLFWErrorCallbackI var3) {
      GLFWErrorCallback var4 = GLFW.glfwSetErrorCallback(var3);
      String var5 = GLFW.glfwGetClipboardString(var1);
      var5 = var5 != null ? Я.func_238338_a_(var5) : "";
      GLFWErrorCallback var6 = GLFW.glfwSetErrorCallback(var4);
      if (var6 != null) {
         var6.free();
      }

      return var5;
   }
}
