package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.List;
import java.util.Set;

public class дМ implements еъ {
   Class contentsClassType;
   Set contents;
   ImmutableList immutableContents;

   @Override
   public boolean contains(Object var1) {
      return this.contentsClassType.isInstance(var1) && this.contents.contains(var1);
   }

   public static дМ getEmptyTag() {
      return new дМ(ImmutableSet.of(), Void.class);
   }

   protected дМ(Set var1, Class var2) {
      this.contentsClassType = var2;
      this.contents = var1;
      this.immutableContents = ImmutableList.copyOf(var1);
   }

   private static Class findCommonParentClass(Class var0, Class var1) {
      while (!var0.isAssignableFrom(var1)) {
         var0 = var0.getSuperclass();
      }

      return var0;
   }

   @Override
   public List getAllElements() {
      return this.immutableContents;
   }

   public static дМ getTagFromContents(Set var0) {
      return new дМ(var0, getContentsClass(var0));
   }

   private static Class getContentsClass(Set var0) {
      if (var0.isEmpty()) {
         return Void.class;
      } else {
         Class var1 = null;

         for (Object var3 : var0) {
            if (var1 == null) {
               var1 = var3.getClass();
            } else {
               var1 = findCommonParentClass(var1, var3.getClass());
            }
         }

         return var1;
      }
   }
}
