package catlavan.util;

import java.util.Collection;
import java.util.List;
import java.util.SequencedCollection;
import sg.мЕ;
import sg.衣弟;

public class SphereAndromedaSkinPreset implements Iterable, Collection, SequencedCollection, List, 衣弟 {
   static String SKIN_TEXTURE_VALUE = "ewogICJ0aW1lc3RhbXAiIDogMTcxNzM2NTEwODQzNywKICAicHJvZmlsZUlkIiA6ICIzMjNiYjlkYzkwZWU0Nzk5YjUxYzE3NjRmZDRhNjI3OSIsCiAgInByb2ZpbGVOYW1lIiA6ICJOcGllIiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzQ0ZmZlM2YzNThmMjA5YmFkOGZmZjRkYzQ4MjQ1ZDliYWYwYTAzMWIzYzFlZTZiNzU4NDYwYTMzOWIxNTE5ZTIiLAogICAgICAibWV0YWRhdGEiIDogewogICAgICAgICJtb2RlbCIgOiAic2xpbSIKICAgICAgfQogICAgfQogIH0KfQ==\n";
   static String SKIN_DISPLAY_NAME = "Сфера Андромеды";

   public static мЕ createPlayerListEntry() {
      return BiConsumerImpl.й.createSkullItem(SKIN_TEXTURE_VALUE, SKIN_DISPLAY_NAME);
   }
}
