package sg;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.lang.constant.Constable;

public enum Еъ implements Constable, Comparable, НO {
   static Еъ[] $VALUES = new Еъ[]{
      Еъ.DOWN_EAST,
      Еъ.DOWN_NORTH,
      Еъ.DOWN_SOUTH,
      Еъ.DOWN_WEST,
      Еъ.UP_EAST,
      Еъ.UP_NORTH,
      Еъ.UP_SOUTH,
      Еъ.UP_WEST,
      Еъ.WEST_UP,
      Еъ.EAST_UP,
      Еъ.NORTH_UP,
      Еъ.SOUTH_UP
   };
   String field_239638_n_;
   弟l field_239640_p_;
   弟l field_239639_o_;
   static Int2ObjectMap field_239637_m_;
   Еъ DOWN_EAST;
   Еъ DOWN_NORTH;
   Еъ DOWN_SOUTH;
   Еъ DOWN_WEST;
   Еъ UP_EAST;
   Еъ UP_NORTH;
   Еъ UP_SOUTH;
   Еъ UP_WEST;
   Еъ WEST_UP;
   Еъ EAST_UP;
   Еъ NORTH_UP;
   Еъ SOUTH_UP;

   private static int func_239643_b_(弟l var0, 弟l var1) {
      return var0.ordinal() << 3 | var1.ordinal();
   }

   private Еъ(String var3, 弟l var4, 弟l var5) {
      this.field_239638_n_ = var3;
      this.field_239640_p_ = var4;
      this.field_239639_o_ = var5;
   }

   @Override
   public String getString() {
      return this.field_239638_n_;
   }

   public static Еъ func_239641_a_(弟l var0, 弟l var1) {
      int var2 = func_239643_b_(var1, var0);
      return (Еъ)field_239637_m_.get(var2);
   }

   public 弟l func_239642_b_() {
      return this.field_239640_p_;
   }

   public 弟l func_239644_c_() {
      return this.field_239639_o_;
   }

   public static void Цв() {
      DOWN_EAST = new Еъ("down_east", 弟l.DOWN, 弟l.EAST);
      DOWN_NORTH = new Еъ("down_north", 弟l.DOWN, 弟l.NORTH);
      DOWN_SOUTH = new Еъ("down_south", 弟l.DOWN, 弟l.SOUTH);
      DOWN_WEST = new Еъ("down_west", 弟l.DOWN, 弟l.WEST);
      UP_EAST = new Еъ("up_east", 弟l.UP, 弟l.EAST);
      UP_NORTH = new Еъ("up_north", 弟l.UP, 弟l.NORTH);
      UP_SOUTH = new Еъ("up_south", 弟l.UP, 弟l.SOUTH);
      UP_WEST = new Еъ("up_west", 弟l.UP, 弟l.WEST);
      WEST_UP = new Еъ("west_up", 弟l.WEST, 弟l.UP);
      EAST_UP = new Еъ("east_up", 弟l.EAST, 弟l.UP);
      NORTH_UP = new Еъ("north_up", 弟l.NORTH, 弟l.UP);
      SOUTH_UP = new Еъ("south_up", 弟l.SOUTH, 弟l.UP);
      $VALUES = $values();
      field_239637_m_ = new Int2ObjectOpenHashMap(values().length);

      for (Еъ var3 : values()) {
         field_239637_m_.put(func_239643_b_(var3.field_239639_o_, var3.field_239640_p_), var3);
      }
   }
}
