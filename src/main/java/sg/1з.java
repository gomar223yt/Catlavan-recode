package sg;

import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Supplier;

public class 1з extends уО implements Function {
   Either field_236839_c_;
   static Codec field_236837_a_;
   Supplier processors;
   Codec field_236838_b_;

   public List getDataMarkers(ЗД var1, цМ var2, Х9 var3, boolean var4) {
      9П var5 = this.func_236843_a_(var1);
      List var6 = var5.func_215386_a(var2, new КФ().setRotation(var3), Рщ.STRUCTURE_BLOCK, var4);
      ArrayList var7 = Lists.newArrayList();

      for (9П$И var9 : var6) {
         if (var9.nbt != null) {
            弟Г var10 = 弟Г.valueOf(var9.nbt.getString("mode"));
            if (var10 == 弟Г.DATA) {
               var7.add(var9);
            }
         }
      }

      return var7;
   }

   private static DataResult func_236840_a_(Either var0, DynamicOps var1, Object var2) {
      Optional var3 = var0.left();
      return !var3.isPresent() ? DataResult.error("Can not serialize a runtime pool element") : до.CODEC.encode((до)var3.get(), var1, var2);
   }

   protected static RecordCodecBuilder func_236844_b_() {
      return ИФ.field_242922_m.fieldOf("processors").forGetter(var0 -> var0.processors);
   }

   private 9П func_236843_a_(ЗД var1) {
      return (9П)this.field_236839_c_.map(var1::getTemplateDefaulted, Function.identity());
   }

   protected static RecordCodecBuilder func_236846_c_() {
      return field_236837_a_.fieldOf("location").forGetter(var0 -> var0.field_236839_c_);
   }

   protected КФ func_230379_a_(Х9 var1, сЮ var2, boolean var3) {
      КФ var4 = new КФ();
      var4.setBoundingBox(var2);
      var4.setRotation(var1);
      var4.func_215223_c(true);
      var4.setIgnoreEntities(false);
      var4.addProcessor(яр.STRUCTURE_BLOCK);
      var4.func_237133_d_(true);
      if (!var3) {
         var4.addProcessor(цт.INSTANCE);
      }

      ((ао)this.processors.get()).func_242919_a().forEach(var4::addProcessor);
      this.getPlacementBehaviour().getStructureProcessors().forEach(var4::addProcessor);
      return var4;
   }

   @Override
   public Дй getType() {
      return Дй.SINGLE_POOL_ELEMENT;
   }

   @Override
   public String toString() {
      return "Single[" + this.field_236839_c_ + "]";
   }

   @Override
   public boolean func_230378_a_(ЗД var1, Яу var2, 0Т var3, Га var4, цМ var5, цМ var6, Х9 var7, сЮ var8, Random var9, boolean var10) {
      9П var11 = this.func_236843_a_(var1);
      КФ var12 = this.func_230379_a_(var7, var8, var10);
      if (!var11.func_237146_a_(var2, var5, var6, var12, var9, 18)) {
         return false;
      } else {
         for (9П$И var14 : 9П.func_237145_a_(var2, var5, var6, var12, this.getDataMarkers(var1, var5, var7, false))) {
            this.handleDataMarker(var2, var14, var5, var7, var9, var8);
         }

         return true;
      }
   }

   public _з/* $VF was: 1з*/(9П var1) {
      this(Either.right(var1), () -> и弟.field_244101_a, _诶.RIGID);
   }

   @Override
   public List getJigsawBlocks(ЗД var1, цМ var2, Х9 var3, Random var4) {
      9П var5 = this.func_236843_a_(var1);
      List var6 = var5.func_215386_a(var2, new КФ().setRotation(var3), Рщ.JIGSAW, true);
      Collections.shuffle(var6, var4);
      return var6;
   }

   protected _з/* $VF was: 1з*/(Either var1, Supplier var2, _诶 var3) {
      super(var3);
      this.field_236839_c_ = var1;
      this.processors = var2;
   }

   public static void жЕ() {
      field_236837_a_ = Codec.of(1з::func_236840_a_, до.CODEC.map(Either::left));
      field_236838_b_ = RecordCodecBuilder.create(var0 -> var0.group(func_236846_c_(), func_236844_b_(), func_236848_d_()).apply(var0, 1з::new));
   }

   @Override
   public сЮ getBoundingBox(ЗД var1, цМ var2, Х9 var3) {
      9П var4 = this.func_236843_a_(var1);
      return var4.getMutableBoundingBox(new КФ().setRotation(var3), var2);
   }
}
