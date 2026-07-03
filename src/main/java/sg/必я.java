package sg;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.lang.constant.Constable;
import java.util.function.BiFunction;
import org.lwjgl.glfw.GLFW;

public enum 必я implements Constable, Comparable {
   必я[] $VALUES;
   Int2ObjectMap inputs = new Int2ObjectOpenHashMap();
   String name;
   BiFunction field_237522_f_;
   必я MOUSE;
   必я KEYSYM;
   必я SCANCODE;

   private static void registerInput(必я var0, String var1, int var2) {
      ЭП var3 = new ЭП(var1, var0, var2);
      var0.inputs.put(var2, var3);
   }

   private 必я(String var3, BiFunction var4) {
      this.name = var3;
      this.field_237522_f_ = var4;
   }

   public ЭП getOrMakeInput(int var1) {
      return (ЭП)this.inputs.computeIfAbsent(var1, var1x -> {
         int var2 = var1x;
         if (this == MOUSE) {
            var2 = var1x + 1;
         }

         String var3 = this.name + "." + var2;
         return new ЭП(var3, this, var1x);
      });
   }

   public static void ггЬ() {
      KEYSYM = new 必я("key.keyboard", (var0, var1) -> {
         String var2 = GLFW.glfwGetKeyName(var0, -1);
         return (щЖ)(var2 != null ? new аЖ(var2) : new йа(var1));
      });
      SCANCODE = new 必я("scancode", (var0, var1) -> {
         String var2 = GLFW.glfwGetKeyName(-1, var0);
         return (щЖ)(var2 != null ? new аЖ(var2) : new йа(var1));
      });
      MOUSE = new 必я("key.mouse", (var0, var1) -> ЖЦ.getInstance().func_230506_b_(var1) ? new йа(var1) : new йа("key.mouse", var0 + 1));
      $VALUES = $values();
      registerInput(KEYSYM, "key.keyboard.unknown", -1);
      registerInput(MOUSE, "key.mouse.left", 0);
      registerInput(MOUSE, "key.mouse.right", 1);
      registerInput(MOUSE, "key.mouse.middle", 2);
      registerInput(MOUSE, "key.mouse.4", 3);
      registerInput(MOUSE, "key.mouse.5", 4);
      registerInput(MOUSE, "key.mouse.6", 5);
      registerInput(MOUSE, "key.mouse.7", 6);
      registerInput(MOUSE, "key.mouse.8", 7);
      registerInput(KEYSYM, "key.keyboard.0", 48);
      registerInput(KEYSYM, "key.keyboard.1", 49);
      registerInput(KEYSYM, "key.keyboard.2", 50);
      registerInput(KEYSYM, "key.keyboard.3", 51);
      registerInput(KEYSYM, "key.keyboard.4", 52);
      registerInput(KEYSYM, "key.keyboard.5", 53);
      registerInput(KEYSYM, "key.keyboard.6", 54);
      registerInput(KEYSYM, "key.keyboard.7", 55);
      registerInput(KEYSYM, "key.keyboard.8", 56);
      registerInput(KEYSYM, "key.keyboard.9", 57);
      registerInput(KEYSYM, "key.keyboard.a", 65);
      registerInput(KEYSYM, "key.keyboard.b", 66);
      registerInput(KEYSYM, "key.keyboard.c", 67);
      registerInput(KEYSYM, "key.keyboard.d", 68);
      registerInput(KEYSYM, "key.keyboard.e", 69);
      registerInput(KEYSYM, "key.keyboard.f", 70);
      registerInput(KEYSYM, "key.keyboard.g", 71);
      registerInput(KEYSYM, "key.keyboard.h", 72);
      registerInput(KEYSYM, "key.keyboard.i", 73);
      registerInput(KEYSYM, "key.keyboard.j", 74);
      registerInput(KEYSYM, "key.keyboard.k", 75);
      registerInput(KEYSYM, "key.keyboard.l", 76);
      registerInput(KEYSYM, "key.keyboard.m", 77);
      registerInput(KEYSYM, "key.keyboard.n", 78);
      registerInput(KEYSYM, "key.keyboard.o", 79);
      registerInput(KEYSYM, "key.keyboard.p", 80);
      registerInput(KEYSYM, "key.keyboard.q", 81);
      registerInput(KEYSYM, "key.keyboard.r", 82);
      registerInput(KEYSYM, "key.keyboard.s", 83);
      registerInput(KEYSYM, "key.keyboard.t", 84);
      registerInput(KEYSYM, "key.keyboard.u", 85);
      registerInput(KEYSYM, "key.keyboard.v", 86);
      registerInput(KEYSYM, "key.keyboard.w", 87);
      registerInput(KEYSYM, "key.keyboard.x", 88);
      registerInput(KEYSYM, "key.keyboard.y", 89);
      registerInput(KEYSYM, "key.keyboard.z", 90);
      registerInput(KEYSYM, "key.keyboard.f1", 290);
      registerInput(KEYSYM, "key.keyboard.f2", 291);
      registerInput(KEYSYM, "key.keyboard.f3", 292);
      registerInput(KEYSYM, "key.keyboard.f4", 293);
      registerInput(KEYSYM, "key.keyboard.f5", 294);
      registerInput(KEYSYM, "key.keyboard.f6", 295);
      registerInput(KEYSYM, "key.keyboard.f7", 296);
      registerInput(KEYSYM, "key.keyboard.f8", 297);
      registerInput(KEYSYM, "key.keyboard.f9", 298);
      registerInput(KEYSYM, "key.keyboard.f10", 299);
      registerInput(KEYSYM, "key.keyboard.f11", 300);
      registerInput(KEYSYM, "key.keyboard.f12", 301);
      registerInput(KEYSYM, "key.keyboard.f13", 302);
      registerInput(KEYSYM, "key.keyboard.f14", 303);
      registerInput(KEYSYM, "key.keyboard.f15", 304);
      registerInput(KEYSYM, "key.keyboard.f16", 305);
      registerInput(KEYSYM, "key.keyboard.f17", 306);
      registerInput(KEYSYM, "key.keyboard.f18", 307);
      registerInput(KEYSYM, "key.keyboard.f19", 308);
      registerInput(KEYSYM, "key.keyboard.f20", 309);
      registerInput(KEYSYM, "key.keyboard.f21", 310);
      registerInput(KEYSYM, "key.keyboard.f22", 311);
      registerInput(KEYSYM, "key.keyboard.f23", 312);
      registerInput(KEYSYM, "key.keyboard.f24", 313);
      registerInput(KEYSYM, "key.keyboard.f25", 314);
      registerInput(KEYSYM, "key.keyboard.num.lock", 282);
      registerInput(KEYSYM, "key.keyboard.keypad.0", 320);
      registerInput(KEYSYM, "key.keyboard.keypad.1", 321);
      registerInput(KEYSYM, "key.keyboard.keypad.2", 322);
      registerInput(KEYSYM, "key.keyboard.keypad.3", 323);
      registerInput(KEYSYM, "key.keyboard.keypad.4", 324);
      registerInput(KEYSYM, "key.keyboard.keypad.5", 325);
      registerInput(KEYSYM, "key.keyboard.keypad.6", 326);
      registerInput(KEYSYM, "key.keyboard.keypad.7", 327);
      registerInput(KEYSYM, "key.keyboard.keypad.8", 328);
      registerInput(KEYSYM, "key.keyboard.keypad.9", 329);
      registerInput(KEYSYM, "key.keyboard.keypad.add", 334);
      registerInput(KEYSYM, "key.keyboard.keypad.decimal", 330);
      registerInput(KEYSYM, "key.keyboard.keypad.enter", 335);
      registerInput(KEYSYM, "key.keyboard.keypad.equal", 336);
      registerInput(KEYSYM, "key.keyboard.keypad.multiply", 332);
      registerInput(KEYSYM, "key.keyboard.keypad.divide", 331);
      registerInput(KEYSYM, "key.keyboard.keypad.subtract", 333);
      registerInput(KEYSYM, "key.keyboard.down", 264);
      registerInput(KEYSYM, "key.keyboard.left", 263);
      registerInput(KEYSYM, "key.keyboard.right", 262);
      registerInput(KEYSYM, "key.keyboard.up", 265);
      registerInput(KEYSYM, "key.keyboard.apostrophe", 39);
      registerInput(KEYSYM, "key.keyboard.backslash", 92);
      registerInput(KEYSYM, "key.keyboard.comma", 44);
      registerInput(KEYSYM, "key.keyboard.equal", 61);
      registerInput(KEYSYM, "key.keyboard.grave.accent", 96);
      registerInput(KEYSYM, "key.keyboard.left.bracket", 91);
      registerInput(KEYSYM, "key.keyboard.minus", 45);
      registerInput(KEYSYM, "key.keyboard.period", 46);
      registerInput(KEYSYM, "key.keyboard.right.bracket", 93);
      registerInput(KEYSYM, "key.keyboard.semicolon", 59);
      registerInput(KEYSYM, "key.keyboard.slash", 47);
      registerInput(KEYSYM, "key.keyboard.space", 32);
      registerInput(KEYSYM, "key.keyboard.tab", 258);
      registerInput(KEYSYM, "key.keyboard.left.alt", 342);
      registerInput(KEYSYM, "key.keyboard.left.control", 341);
      registerInput(KEYSYM, "key.keyboard.left.shift", 340);
      registerInput(KEYSYM, "key.keyboard.left.win", 343);
      registerInput(KEYSYM, "key.keyboard.right.alt", 346);
      registerInput(KEYSYM, "key.keyboard.right.control", 345);
      registerInput(KEYSYM, "key.keyboard.right.shift", 344);
      registerInput(KEYSYM, "key.keyboard.right.win", 347);
      registerInput(KEYSYM, "key.keyboard.enter", 257);
      registerInput(KEYSYM, "key.keyboard.escape", 256);
      registerInput(KEYSYM, "key.keyboard.backspace", 259);
      registerInput(KEYSYM, "key.keyboard.delete", 261);
      registerInput(KEYSYM, "key.keyboard.end", 269);
      registerInput(KEYSYM, "key.keyboard.home", 268);
      registerInput(KEYSYM, "key.keyboard.insert", 260);
      registerInput(KEYSYM, "key.keyboard.page.down", 267);
      registerInput(KEYSYM, "key.keyboard.page.up", 266);
      registerInput(KEYSYM, "key.keyboard.caps.lock", 280);
      registerInput(KEYSYM, "key.keyboard.pause", 284);
      registerInput(KEYSYM, "key.keyboard.scroll.lock", 281);
      registerInput(KEYSYM, "key.keyboard.menu", 348);
      registerInput(KEYSYM, "key.keyboard.print.screen", 283);
      registerInput(KEYSYM, "key.keyboard.world.1", 161);
      registerInput(KEYSYM, "key.keyboard.world.2", 162);
   }
}
