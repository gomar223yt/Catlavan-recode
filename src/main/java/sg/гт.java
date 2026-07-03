package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Collectors;

public class гт extends уО implements Function {
   List elements;
   Codec field_236834_a_;

   @Override
   public уО setPlacementBehaviour(_诶 var1) {
      super.setPlacementBehaviour(var1);
      this.setProjectionOnEachElement(var1);
      return this;
   }

   public гт(List var1, _诶 var2) {
      super(var2);
      if (var1.isEmpty()) {
         throw new IllegalArgumentException("Elements are empty");
      } else {
         this.elements = var1;
         this.setProjectionOnEachElement(var2);
      }
   }

   @Override
   public boolean func_230378_a_(ЗД var1, Яу var2, 0Т var3, Га var4, цМ var5, цМ var6, Х9 var7, сЮ var8, Random var9, boolean var10) {
      for (уО var12 : this.elements) {
         if (!var12.func_230378_a_(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10)) {
            return false;
         }
      }

      return true;
   }

   private void setProjectionOnEachElement(_诶 var1) {
      this.elements.forEach(var1x -> var1x.setPlacementBehaviour(var1));
   }

   @Override
   public String toString() {
      return "List[" + this.elements.stream().map(Object::toString).collect(Collectors.joining(", ")) + "]";
   }

   @Override
   public сЮ getBoundingBox(ЗД var1, цМ var2, Х9 var3) {
      сЮ var4 = сЮ.getNewBoundingBox();

      for (уО var6 : this.elements) {
         сЮ var7 = var6.getBoundingBox(var1, var2, var3);
         var4.expandTo(var7);
      }

      return var4;
   }

   public static void мП() {
      field_236834_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(уО.field_236847_e_.listOf().fieldOf("elements").forGetter(var0x -> var0x.elements), func_236848_d_()).apply(var0, гт::new)
      );
   }

   @Override
   public Дй getType() {
      return Дй.LIST_POOL_ELEMENT;
   }

   @Override
   public List getJigsawBlocks(ЗД var1, цМ var2, Х9 var3, Random var4) {
      return ((уО)this.elements.get(0)).getJigsawBlocks(var1, var2, var3, var4);
   }
}
