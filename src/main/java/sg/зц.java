package sg;

import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.function.BiFunction;

public class зц extends Кя implements BiFunction, щй, Р西 {
   List field_215924_a;

   private зц(_Ъ[] var1, List var2) {
      super(var1);
      this.field_215924_a = ImmutableList.copyOf(var2);
   }

   public мЕ doApply(мЕ var1, 9O var2) {
      if (var1.isEmpty()) {
         return var1;
      } else {
         нп var3 = нп.create();
         this.field_215924_a.forEach(var2x -> var2x.expand(var2, var2xx -> var2xx.func_216188_a(ЬО.capStackSizes(var3::add), var2)));
         ЛЛ var4 = new ЛЛ();
         ХН.saveAllItems(var4, var3);
         ЛЛ var5 = var1.getOrCreateTag();
         var5.put("BlockEntityTag", var4.merge(var5.getCompound("BlockEntityTag")));
         return var1;
      }
   }

   @Override
   public ъш getFunctionType() {
      return Жй.SET_CONTENTS;
   }

   public static яг builderIn() {
      return new яг();
   }

   @Override
   public void func_225580_a_(ъЫ var1) {
      super.func_225580_a_(var1);

      for (int var2 = 0; var2 < this.field_215924_a.size(); var2++) {
         ((пЯ)this.field_215924_a.get(var2)).func_225579_a_(var1.func_227534_b_(".entry[" + var2 + "]"));
      }
   }
}
