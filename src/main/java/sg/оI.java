package sg;

import java.util.List;
import java.util.function.Function;

public final class оI implements Function {
   static зю collection;
   еъ$ы WATER;
   еъ$ы LAVA;

   public static List getAllTags() {
      return collection.getTags();
   }

   private static еъ$ы makeWrapperTag(String var0) {
      return collection.createTag(var0);
   }

   public static void _Ат/* $VF was: 4Ат*/() {
      collection = Щу.create(new до("fluid"), ца::getFluidTags);
      WATER = makeWrapperTag("water");
      LAVA = makeWrapperTag("lava");
   }
}
