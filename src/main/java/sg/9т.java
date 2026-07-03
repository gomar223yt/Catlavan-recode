package sg;

import java.util.function.Supplier;

public class 9т implements Supplier {
   9т KEBAB;
   9т AZTEC;
   9т ALBAN;
   9т AZTEC2;
   9т BOMB;
   9т PLANT;
   9т WASTELAND;
   9т POOL;
   9т COURBET;
   9т SEA;
   9т SUNSET;
   9т CREEBET;
   9т WANDERER;
   9т GRAHAM;
   9т MATCH;
   9т BUST;
   9т STAGE;
   9т VOID;
   9т SKULL_AND_ROSES;
   9т WITHER;
   9т FIGHTERS;
   9т POINTER;
   9т PIGSCENE;
   9т BURNING_SKULL;
   9т SKELETON;
   9т DONKEY_KONG;
   int width;
   int height;

   public static void ъ衣() {
      KEBAB = register("kebab", 16, 16);
      AZTEC = register("aztec", 16, 16);
      ALBAN = register("alban", 16, 16);
      AZTEC2 = register("aztec2", 16, 16);
      BOMB = register("bomb", 16, 16);
      PLANT = register("plant", 16, 16);
      WASTELAND = register("wasteland", 16, 16);
      POOL = register("pool", 32, 16);
      COURBET = register("courbet", 32, 16);
      SEA = register("sea", 32, 16);
      SUNSET = register("sunset", 32, 16);
      CREEBET = register("creebet", 32, 16);
      WANDERER = register("wanderer", 16, 32);
      GRAHAM = register("graham", 16, 32);
      MATCH = register("match", 32, 32);
      BUST = register("bust", 32, 32);
      STAGE = register("stage", 32, 32);
      VOID = register("void", 32, 32);
      SKULL_AND_ROSES = register("skull_and_roses", 32, 32);
      WITHER = register("wither", 32, 32);
      FIGHTERS = register("fighters", 64, 32);
      POINTER = register("pointer", 64, 64);
      PIGSCENE = register("pigscene", 64, 64);
      BURNING_SKULL = register("burning_skull", 64, 64);
      SKELETON = register("skeleton", 64, 48);
      DONKEY_KONG = register("donkey_kong", 64, 48);
   }

   public _т/* $VF was: 9т*/(int var1, int var2) {
      this.width = var1;
      this.height = var2;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   private static 9т register(String var0, int var1, int var2) {
      return (9т)2У.register(2У.MOTIVE, var0, new 9т(var1, var2));
   }
}
