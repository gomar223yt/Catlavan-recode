package sg;

import com.google.common.collect.BiMap;
import java.util.Map;

class Яе$西 implements Яе {
   BiMap val$bimap;
   еъ emptyTag;

   @Override
   public еъ getTagByID(до var1) {
      return (еъ)this.val$bimap.getOrDefault(var1, this.emptyTag);
   }

   Яе$西(BiMap var1) {
      this.val$bimap = var1;
      super();
      this.emptyTag = дМ.getEmptyTag();
   }

   @Override
   public до getDirectIdFromTag(еъ var1) {
      return var1 instanceof еъ$ы ? ((еъ$ы)var1).getName() : (до)this.val$bimap.inverse().get(var1);
   }

   @Override
   public Map getIDTagMap() {
      return this.val$bimap;
   }
}
