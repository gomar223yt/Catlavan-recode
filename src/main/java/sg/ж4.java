package sg;

import java.util.function.Supplier;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.system.MemoryUtil;

public class ж4 implements Supplier {
   public static void crash() {
      MemoryUtil.memSet(0L, 0, 1L);
   }

   public static double getTime() {
      return GLFW.glfwGetTime();
   }
}
