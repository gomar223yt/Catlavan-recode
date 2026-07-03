package catlavan.social;

import catlavan.util.BiConsumerImpl;
import sg.мЕ;
import sg.衣弟;

public class SkinTitanProvider implements 衣弟 {
   static String TEXTURE_VALUE = "ewogICJ0aW1lc3RhbXAiIDogMTcxNzM2NjY0NDcyNiwKICAicHJvZmlsZUlkIiA6ICJmMGZiOGE4NjIwNDY0MWZiOGZhYzJmNWZhMDQ0ZjNjMiIsCiAgInByb2ZpbGVOYW1lIiA6ICJBbnRob255MTAwNDA5IiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2EwMzdiYmJlYjYyZTEwMjBkZjlhMDZjNGVkZDYwMzMwZTcwNjMwZDA5MGYwOTRkODc3NmMyYmQxMzVkZWMyMiIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9";
   static String SKIN_NAME = "Сфера Титана";

   public static мЕ getSkin() {
      return BiConsumerImpl.й.createSkullItem(TEXTURE_VALUE, SKIN_NAME);
   }
}
