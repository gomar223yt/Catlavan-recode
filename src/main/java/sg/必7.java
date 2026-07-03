package sg;

import com.google.gson.GsonBuilder;

public class 必7 implements ь5 {
   public static GsonBuilder func_237388_c_() {
      return func_237387_b_().registerTypeAdapter(вЖ.class, new вЖ$西()).registerTypeAdapter(ЬО.class, new ЬО$ф());
   }

   public static GsonBuilder func_237386_a_() {
      return new GsonBuilder()
         .registerTypeAdapter(_С.class, new _С$西())
         .registerTypeAdapter(О6.class, new М6())
         .registerTypeAdapter(М8.class, new А7())
         .registerTypeHierarchyAdapter(_Ъ.class, АТ.func_237474_a_())
         .registerTypeHierarchyAdapter(9O$西.class, new 9O$ф());
   }

   public static GsonBuilder func_237387_b_() {
      return func_237386_a_()
         .registerTypeAdapter(2а.class, new Ук())
         .registerTypeHierarchyAdapter(пЯ.class, йы.func_237418_a_())
         .registerTypeHierarchyAdapter(Р西.class, Жй.func_237450_a_());
   }
}
