package sg;

import java.lang.constant.Constable;

public enum 必И implements Constable, Comparable {
   static 必И[] $VALUES = new 必И[]{
      必И.START_DESTROY_BLOCK, 必И.ABORT_DESTROY_BLOCK, 必И.STOP_DESTROY_BLOCK, 必И.DROP_ALL_ITEMS, 必И.DROP_ITEM, 必И.RELEASE_USE_ITEM, 必И.SWAP_ITEM_WITH_OFFHAND
   };
   必И START_DESTROY_BLOCK;
   必И ABORT_DESTROY_BLOCK;
   必И STOP_DESTROY_BLOCK;
   必И DROP_ALL_ITEMS;
   必И DROP_ITEM;
   必И RELEASE_USE_ITEM;
   必И SWAP_ITEM_WITH_OFFHAND;

   public static void фЙ() {
      START_DESTROY_BLOCK = new 必И();
      ABORT_DESTROY_BLOCK = new 必И();
      STOP_DESTROY_BLOCK = new 必И();
      DROP_ALL_ITEMS = new 必И();
      DROP_ITEM = new 必И();
      RELEASE_USE_ITEM = new 必И();
      SWAP_ITEM_WITH_OFFHAND = new 必И();
      $VALUES = $values();
   }
}
