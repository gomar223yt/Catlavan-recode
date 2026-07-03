package sg;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.function.BiFunction;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWCharModsCallbackI;
import org.lwjgl.glfw.GLFWCursorPosCallbackI;
import org.lwjgl.glfw.GLFWDropCallbackI;
import org.lwjgl.glfw.GLFWKeyCallbackI;
import org.lwjgl.glfw.GLFWMouseButtonCallbackI;
import org.lwjgl.glfw.GLFWScrollCallbackI;

public class Я4 implements BiFunction {
   static MethodHandle GLFW_RAW_MOUSE_SUPPORTED;
   int GLFW_RAW_MOUSE;
   ЭП INPUT_INVALID;

   public static boolean isKeyDown(long var0, int var2) {
      return GLFW.glfwGetKey(var0, var2) == 1;
   }

   public static ЭП getInputByCode(int var0, int var1) {
      return var0 == -1 ? 必я.SCANCODE.getOrMakeInput(var1) : 必я.KEYSYM.getOrMakeInput(var0);
   }

   public static boolean func_224790_a() {
      return GLFW_RAW_MOUSE_SUPPORTED != null && (boolean)GLFW_RAW_MOUSE_SUPPORTED.invokeExact();
   }

   public static void setMouseCallbacks(long var0, GLFWCursorPosCallbackI var2, GLFWMouseButtonCallbackI var3, GLFWScrollCallbackI var4, GLFWDropCallbackI var5) {
      GLFW.glfwSetCursorPosCallback(var0, var2);
      GLFW.glfwSetMouseButtonCallback(var0, var3);
      GLFW.glfwSetScrollCallback(var0, var4);
      GLFW.glfwSetDropCallback(var0, var5);
   }

   public static void setCursorPosAndMode(long var0, int var2, double var3, double var5) {
      GLFW.glfwSetCursorPos(var0, var3, var5);
      GLFW.glfwSetInputMode(var0, 208897, var2);
   }

   public static ЭП getInputByName(String var0) {
      if (ЭП.REGISTRY.containsKey(var0)) {
         return (ЭП)ЭП.REGISTRY.get(var0);
      } else {
         for (必я var4 : 必я.values()) {
            if (var0.startsWith(var4.name)) {
               String var5 = var0.substring(var4.name.length() + 1);
               return var4.getOrMakeInput(Integer.parseInt(var5));
            }
         }

         throw new IllegalArgumentException("Unknown key name: " + var0);
      }
   }

   public static void setKeyCallbacks(long var0, GLFWKeyCallbackI var2, GLFWCharModsCallbackI var3) {
      GLFW.glfwSetKeyCallback(var0, var2);
      GLFW.glfwSetCharModsCallback(var0, var3);
   }

   public static void setRawMouseInput(long var0, boolean var2) {
      if (func_224790_a()) {
         GLFW.glfwSetInputMode(var0, GLFW_RAW_MOUSE, var2 ? 1 : 0);
      }
   }

   public static void ът() {
      Lookup var0 = MethodHandles.lookup();
      MethodType var1 = MethodType.methodType(boolean.class);
      Object var2 = null;
      int var3 = 0;
      var2 = var0.findStatic(GLFW.class, "glfwRawMouseMotionSupported", var1);
      MethodHandle var4 = var0.findStaticGetter(GLFW.class, "GLFW_RAW_MOUSE_MOTION", int.class);
      var3 = (int)var4.invokeExact();
      GLFW_RAW_MOUSE_SUPPORTED = (MethodHandle)var2;
      GLFW_RAW_MOUSE = var3;
      INPUT_INVALID = 必я.KEYSYM.getOrMakeInput(-1);
   }
}
