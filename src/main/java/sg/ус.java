package sg;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;

public class ус implements Supplier {
   Codec field_236875_f_;
   ус TRUNK_VINE;
   ус LEAVE_VINE;
   ус COCOA;
   ус BEEHIVE;
   ус ALTER_GROUND;

   private static ус register(String var0, Codec var1) {
      return (ус)2У.register(2У.TREE_DECORATOR_TYPE, var0, new ус(var1));
   }

   private ус(Codec var1) {
      this.field_236875_f_ = var1;
   }

   public Codec func_236876_a_() {
      return this.field_236875_f_;
   }

   public static void щА() {
      TRUNK_VINE = register("trunk_vine", 弟ю.field_236878_a_);
      LEAVE_VINE = register("leave_vine", иЭ.field_236870_a_);
      COCOA = register("cocoa", ЩГ.field_236866_a_);
      BEEHIVE = register("beehive", ЪЕ.field_236863_a_);
      ALTER_GROUND = register("alter_ground", Ию.field_236859_a_);
   }
}
