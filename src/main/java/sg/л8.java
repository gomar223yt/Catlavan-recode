package sg;

public interface л8 extends AutoCloseable {
   л8 PLAIN;
   л8 BUILTIN;
   л8 WORLD;
   л8 SERVER;

   static л8 func_232629_a_() {
      return var0 -> var0;
   }

   static void Тя() {
      PLAIN = func_232629_a_();
      BUILTIN = create("pack.source.builtin");
      WORLD = create("pack.source.world");
      SERVER = create("pack.source.server");
   }

   static л8 create(String var0) {
      йа var1 = new йа(var0);
      return var1x -> // $VF: Couldn't be decompiled;
   }

   щЖ decorate(щЖ var1);
}
