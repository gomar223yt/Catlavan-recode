package sg;

import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import java.util.Set;
import java.util.stream.Stream;

public class ЗЪ implements Ж弟 {
   String name;
   static Set VALUES;
   ЗЪ OAK;
   ЗЪ SPRUCE;
   ЗЪ BIRCH;
   ЗЪ ACACIA;
   ЗЪ JUNGLE;
   ЗЪ DARK_OAK;
   ЗЪ CRIMSON;
   ЗЪ WARPED;

   protected ЗЪ(String var1) {
      this.name = var1;
   }

   public static void Пк() {
      VALUES = new ObjectArraySet();
      OAK = register(new ЗЪ("oak"));
      SPRUCE = register(new ЗЪ("spruce"));
      BIRCH = register(new ЗЪ("birch"));
      ACACIA = register(new ЗЪ("acacia"));
      JUNGLE = register(new ЗЪ("jungle"));
      DARK_OAK = register(new ЗЪ("dark_oak"));
      CRIMSON = register(new ЗЪ("crimson"));
      WARPED = register(new ЗЪ("warped"));
   }

   public String getName() {
      return this.name;
   }

   public static Stream getValues() {
      return VALUES.stream();
   }

   private static ЗЪ register(ЗЪ var0) {
      VALUES.add(var0);
      return var0;
   }
}
