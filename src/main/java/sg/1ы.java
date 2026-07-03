package sg;

import java.util.function.Function;

public class 1ы implements Function {
   Бэ MAIN_MENU_MUSIC;
   Бэ CREATIVE_MODE_MUSIC;
   Бэ CREDITS_MUSIC;
   Бэ DRAGON_FIGHT_MUSIC;
   Бэ END_MUSIC;
   Бэ UNDER_WATER_MUSIC;
   Бэ WORLD_MUSIC;

   public static Бэ getDefaultBackgroundMusicSelector(бВ var0) {
      return new Бэ(var0, 12000, 24000, false);
   }

   public static void ХР() {
      MAIN_MENU_MUSIC = new Бэ(фы.MUSIC_MENU, 20, 600, true);
      CREATIVE_MODE_MUSIC = new Бэ(фы.MUSIC_CREATIVE, 12000, 24000, false);
      CREDITS_MUSIC = new Бэ(фы.MUSIC_CREDITS, 0, 0, true);
      DRAGON_FIGHT_MUSIC = new Бэ(фы.MUSIC_DRAGON, 0, 0, true);
      END_MUSIC = new Бэ(фы.MUSIC_END, 6000, 24000, true);
      UNDER_WATER_MUSIC = getDefaultBackgroundMusicSelector(фы.MUSIC_UNDER_WATER);
      WORLD_MUSIC = getDefaultBackgroundMusicSelector(фы.MUSIC_GAME);
   }
}
