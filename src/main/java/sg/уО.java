package sg;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Collectors;

public abstract class уО implements Function {
   _诶 projection;
   Codec field_236847_e_;

   protected уО(_诶 var1) {
      this.projection = var1;
   }

   public уО setPlacementBehaviour(_诶 var1) {
      this.projection = var1;
      return this;
   }

   public static Function func_242851_a(String var0, ао var1) {
      return var2 -> new OЬ(Either.left(new до(var0)), () -> var1, var2);
   }

   public void handleDataMarker(西Б var1, 9П$И var2, цМ var3, Х9 var4, Random var5, сЮ var6) {
   }

   protected static RecordCodecBuilder func_236848_d_() {
      return _诶.field_236858_c_.fieldOf("projection").forGetter(уО::getPlacementBehaviour);
   }

   public abstract boolean func_230378_a_(ЗД var1, Яу var2, 0Т var3, Га var4, цМ var5, цМ var6, Х9 var7, сЮ var8, Random var9, boolean var10);

   public abstract List getJigsawBlocks(ЗД var1, цМ var2, Х9 var3, Random var4);

   public static Function func_242859_b(String var0) {
      return var1 -> new 1з(Either.left(new до(var0)), () -> и弟.field_244101_a, var1);
   }

   public static Function func_242864_g() {
      return var0 -> РЧ.INSTANCE;
   }

   public static Function func_242845_a(ьу var0) {
      return var1 -> new 诶5(() -> var0, var1);
   }

   public static Function func_242849_a(String var0) {
      return var1 -> new OЬ(Either.left(new до(var0)), () -> и弟.field_244101_a, var1);
   }

   public int getGroundLevelDelta() {
      return 1;
   }

   public abstract сЮ getBoundingBox(ЗД var1, цМ var2, Х9 var3);

   public abstract Дй getType();

   public _诶 getPlacementBehaviour() {
      _诶 var1 = this.projection;
      if (var1 == null) {
         throw new IllegalStateException();
      } else {
         return var1;
      }
   }

   public static Function func_242861_b(String var0, ао var1) {
      return var2 -> new 1з(Either.left(new до(var0)), () -> var1, var2);
   }

   public static Function func_242853_a(List var0) {
      return var1 -> new гт(var0.stream().map(var1x -> (уО)var1x.apply(var1)).collect(Collectors.toList()), var1);
   }

   public static void Ъ4() {
      field_236847_e_ = 2У.STRUCTURE_POOL_ELEMENT.dispatch("element_type", уО::getType, Дй::codec);
   }
}
