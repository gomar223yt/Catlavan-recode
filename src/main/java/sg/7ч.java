package sg;

import java.util.List;
import java.util.function.Function;

public final class 7ч implements Function {
   static зю tagCollection;
   еъ$ы SKELETONS;
   еъ$ы RAIDERS;
   еъ$ы BEEHIVE_INHABITORS;
   еъ$ы ARROWS;
   еъ$ы IMPACT_PROJECTILES;

   public static void lЛ() {
      tagCollection = Щу.create(new до("entity_type"), ца::getEntityTypeTags);
      SKELETONS = getTagById("skeletons");
      RAIDERS = getTagById("raiders");
      BEEHIVE_INHABITORS = getTagById("beehive_inhabitors");
      ARROWS = getTagById("arrows");
      IMPACT_PROJECTILES = getTagById("impact_projectiles");
   }

   private static еъ$ы getTagById(String var0) {
      return tagCollection.createTag(var0);
   }

   public static List getAllTags() {
      return tagCollection.getTags();
   }

   public static Яе getCollection() {
      return tagCollection.getCollection();
   }
}
