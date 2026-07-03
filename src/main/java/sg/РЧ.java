package sg;

import com.mojang.serialization.Codec;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.function.Function;

public class РЧ extends уО implements Function {
   static РЧ INSTANCE;
   Codec field_236814_a_;

   @Override
   public List getJigsawBlocks(ЗД var1, цМ var2, Х9 var3, Random var4) {
      return Collections.emptyList();
   }

   @Override
   public String toString() {
      return "Empty";
   }

   public static void дФ() {
      INSTANCE = new РЧ();
      field_236814_a_ = Codec.unit(() -> INSTANCE);
   }

   @Override
   public boolean func_230378_a_(ЗД var1, Яу var2, 0Т var3, Га var4, цМ var5, цМ var6, Х9 var7, сЮ var8, Random var9, boolean var10) {
      return true;
   }

   @Override
   public сЮ getBoundingBox(ЗД var1, цМ var2, Х9 var3) {
      return сЮ.getNewBoundingBox();
   }

   private РЧ() {
      super(_诶.TERRAIN_MATCHING);
   }

   @Override
   public Дй getType() {
      return Дй.EMPTY_POOL_ELEMENT;
   }
}
