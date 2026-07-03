package sg;

import com.mojang.brigadier.StringReader;

class 必Ш implements Х5$西 {
   public ыП read(уI var1, 6д var2) {
      return new ыП(var1, (йщ)Лм.BLOCK_STATE_IDS.getByValue(var2.readVarInt()));
   }

   public ыП deserialize(уI var1, StringReader var2) {
      var2.expect(' ');
      return new ыП(var1, new Фг(var2, false).parse(false).getState());
   }
}
