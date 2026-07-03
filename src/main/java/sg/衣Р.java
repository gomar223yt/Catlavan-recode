package sg;

import java.lang.constant.Constable;
import java.util.function.Function;

public enum 衣Р implements Constable, Comparable {
   static 衣Р[] $VALUES = new 衣Р[]{衣Р.THIS, 衣Р.KILLER, 衣Р.KILLER_PLAYER, 衣Р.BLOCK_ENTITY};
   String sourceName;
   Юй lootParam;
   Function field_216226_g;
   衣Р THIS;
   衣Р KILLER;
   衣Р KILLER_PLAYER;
   衣Р BLOCK_ENTITY;

   private 衣Р(String var3, Юй var4, Function var5) {
      this.sourceName = var3;
      this.lootParam = var4;
      this.field_216226_g = var2x -> {
         Object var3x = var2x.get(var4);
         return var3x != null ? (衣弟)var5.apply(var3x) : null;
      };
   }

   public static 衣Р getByName(String var0) {
      for (衣Р var4 : values()) {
         if (var4.sourceName.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException("Invalid tag source " + var0);
   }

   public static void сЯИ() {
      THIS = new 衣Р("this", 西т.THIS_ENTITY, 6г.field_215889_d);
      KILLER = new 衣Р("killer", 西т.KILLER_ENTITY, 6г.field_215889_d);
      KILLER_PLAYER = new 衣Р("killer_player", 西т.LAST_DAMAGE_PLAYER, 6г.field_215889_d);
      BLOCK_ENTITY = new 衣Р("block_entity", 西т.BLOCK_ENTITY, 6г.field_215890_e);
      $VALUES = $values();
   }
}
