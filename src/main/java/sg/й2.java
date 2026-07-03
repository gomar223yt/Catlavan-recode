package sg;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

public class й2 implements юЕ {
   р4[] nodes;
   String rawText;
   Object2IntMap field_218078_b;

   public List func_218071_a(衣弟 var1) {
      List var2 = Collections.singletonList(var1);

      for (р4 var6 : this.nodes) {
         var2 = var6.func_218056_a(var2);
         if (var2.isEmpty()) {
            throw this.createNothingFoundException(var6);
         }
      }

      return var2;
   }

   public List func_218073_a(衣弟 var1, Supplier var2) {
      List var3 = this.func_218072_d(var1);
      р4 var4 = this.nodes[this.nodes.length - 1];
      return var4.func_218052_a(var3, var2);
   }

   private List func_218072_d(衣弟 var1) {
      List var2 = Collections.singletonList(var1);

      for (int var3 = 0; var3 < this.nodes.length - 1; var3++) {
         р4 var4 = this.nodes[var3];
         int var5 = var3 + 1;
         var2 = var4.func_218052_a(var2, this.nodes[var5]::createEmptyElement);
         if (var2.isEmpty()) {
            throw this.createNothingFoundException(var4);
         }
      }

      return var2;
   }

   public й2(String var1, р4[] var2, Object2IntMap var3) {
      this.rawText = var1;
      this.nodes = var2;
      this.field_218078_b = var3;
   }

   private static int reduceToInt(List var0, Function var1) {
      return var0.stream().<Integer>map(var1).reduce(0, (var0x, var1x) -> var0x + var1x);
   }

   public int func_218068_c(衣弟 var1) {
      List var2 = Collections.singletonList(var1);

      for (int var3 = 0; var3 < this.nodes.length - 1; var3++) {
         var2 = this.nodes[var3].func_218056_a(var2);
      }

      р4 var4 = this.nodes[this.nodes.length - 1];
      return reduceToInt(var2, var4::func_218053_a);
   }

   @Override
   public String toString() {
      return this.rawText;
   }

   public int func_218076_b(衣弟 var1, Supplier var2) {
      List var3 = this.func_218072_d(var1);
      р4 var4 = this.nodes[this.nodes.length - 1];
      return reduceToInt(var3, var2x -> var4.func_218051_a(var2x, var2));
   }

   private CommandSyntaxException createNothingFoundException(р4 var1) {
      int var2 = this.field_218078_b.getInt(var1);
      return Ль.NOTHING_FOUND.create(this.rawText.substring(0, var2));
   }

   public int func_218069_b(衣弟 var1) {
      List var2 = Collections.singletonList(var1);

      for (р4 var6 : this.nodes) {
         var2 = var6.func_218056_a(var2);
         if (var2.isEmpty()) {
            return 0;
         }
      }

      return var2.size();
   }
}
