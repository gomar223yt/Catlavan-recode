package sg;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Supplier;

public class 诶5 extends уО implements Function {
   Supplier configuredFeature;
   Codec field_236816_a_;
   ЛЛ nbt;

   @Override
   public Дй getType() {
      return Дй.FEATURE_POOL_ELEMENT;
   }

   public static void АгГ() {
      field_236816_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(ьу.field_236264_b_.fieldOf("feature").forGetter(var0x -> var0x.configuredFeature), func_236848_d_()).apply(var0, 诶5::new)
      );
   }

   @Override
   public сЮ getBoundingBox(ЗД var1, цМ var2, Х9 var3) {
      цМ var4 = this.getSize(var1, var3);
      return new сЮ(var2.getX(), var2.getY(), var2.getZ(), var2.getX() + var4.getX(), var2.getY() + var4.getY(), var2.getZ() + var4.getZ());
   }

   public цМ getSize(ЗД var1, Х9 var2) {
      return цМ.ZERO;
   }

   @Override
   public List getJigsawBlocks(ЗД var1, цМ var2, Х9 var3, Random var4) {
      ArrayList var5 = Lists.newArrayList();
      var5.add(new 9П$И(var2, (йщ)Рщ.JIGSAW.getDefaultState().with(т衣.ORIENTATION, Еъ.func_239641_a_(弟l.DOWN, 弟l.SOUTH)), this.nbt));
      return var5;
   }

   protected 诶5(Supplier var1, _诶 var2) {
      super(var2);
      this.configuredFeature = var1;
      this.nbt = this.writeNBT();
   }

   @Override
   public String toString() {
      return "Feature[" + 2У.FEATURE.getKey(((ьу)this.configuredFeature.get()).func_242766_b()) + "]";
   }

   private ЛЛ writeNBT() {
      ЛЛ var1 = new ЛЛ();
      var1.putString("name", "minecraft:bottom");
      var1.putString("final_state", "minecraft:air");
      var1.putString("pool", "minecraft:empty");
      var1.putString("target", "minecraft:empty");
      var1.putString("joint", щЪ.ROLLABLE.getString());
      return var1;
   }

   @Override
   public boolean func_230378_a_(ЗД var1, Яу var2, 0Т var3, Га var4, цМ var5, цМ var6, Х9 var7, сЮ var8, Random var9, boolean var10) {
      return ((ьу)this.configuredFeature.get()).func_242765_a(var2, var4, var9, var5);
   }
}
