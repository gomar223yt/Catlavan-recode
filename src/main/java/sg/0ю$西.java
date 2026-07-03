package sg;

import java.lang.constant.Constable;

// $VF: synthetic class
class 0ю$西 implements Constable, Comparable {
   int[] $SwitchMap$net$minecraft$network$play$client$CClientStatusPacket$State;
   int[] $SwitchMap$net$minecraft$network$play$client$CEntityActionPacket$Action;
   int[] $SwitchMap$net$minecraft$network$play$client$CPlayerDiggingPacket$Action;
   int[] $SwitchMap$net$minecraft$tileentity$CommandBlockTileEntity$Mode;

   public static void Йе() {
      $SwitchMap$net$minecraft$network$play$client$CClientStatusPacket$State = new int[з4.values().length];
      $SwitchMap$net$minecraft$network$play$client$CClientStatusPacket$State[з4.PERFORM_RESPAWN.ordinal()] = 1;
      $SwitchMap$net$minecraft$network$play$client$CClientStatusPacket$State[з4.REQUEST_STATS.ordinal()] = 2;
      $SwitchMap$net$minecraft$network$play$client$CEntityActionPacket$Action = new int[ЭВ.values().length];
      $SwitchMap$net$minecraft$network$play$client$CEntityActionPacket$Action[ЭВ.PRESS_SHIFT_KEY.ordinal()] = 1;
      $SwitchMap$net$minecraft$network$play$client$CEntityActionPacket$Action[ЭВ.RELEASE_SHIFT_KEY.ordinal()] = 2;
      $SwitchMap$net$minecraft$network$play$client$CEntityActionPacket$Action[ЭВ.START_SPRINTING.ordinal()] = 3;
      $SwitchMap$net$minecraft$network$play$client$CEntityActionPacket$Action[ЭВ.STOP_SPRINTING.ordinal()] = 4;
      $SwitchMap$net$minecraft$network$play$client$CEntityActionPacket$Action[ЭВ.STOP_SLEEPING.ordinal()] = 5;
      $SwitchMap$net$minecraft$network$play$client$CEntityActionPacket$Action[ЭВ.START_RIDING_JUMP.ordinal()] = 6;
      $SwitchMap$net$minecraft$network$play$client$CEntityActionPacket$Action[ЭВ.STOP_RIDING_JUMP.ordinal()] = 7;
      $SwitchMap$net$minecraft$network$play$client$CEntityActionPacket$Action[ЭВ.OPEN_INVENTORY.ordinal()] = 8;
      $SwitchMap$net$minecraft$network$play$client$CEntityActionPacket$Action[ЭВ.START_FALL_FLYING.ordinal()] = 9;
      $SwitchMap$net$minecraft$network$play$client$CPlayerDiggingPacket$Action = new int[必И.values().length];
      $SwitchMap$net$minecraft$network$play$client$CPlayerDiggingPacket$Action[必И.SWAP_ITEM_WITH_OFFHAND.ordinal()] = 1;
      $SwitchMap$net$minecraft$network$play$client$CPlayerDiggingPacket$Action[必И.DROP_ITEM.ordinal()] = 2;
      $SwitchMap$net$minecraft$network$play$client$CPlayerDiggingPacket$Action[必И.DROP_ALL_ITEMS.ordinal()] = 3;
      $SwitchMap$net$minecraft$network$play$client$CPlayerDiggingPacket$Action[必И.RELEASE_USE_ITEM.ordinal()] = 4;
      $SwitchMap$net$minecraft$network$play$client$CPlayerDiggingPacket$Action[必И.START_DESTROY_BLOCK.ordinal()] = 5;
      $SwitchMap$net$minecraft$network$play$client$CPlayerDiggingPacket$Action[必И.ABORT_DESTROY_BLOCK.ordinal()] = 6;
      $SwitchMap$net$minecraft$network$play$client$CPlayerDiggingPacket$Action[必И.STOP_DESTROY_BLOCK.ordinal()] = 7;
      $SwitchMap$net$minecraft$tileentity$CommandBlockTileEntity$Mode = new int[хж.values().length];
      $SwitchMap$net$minecraft$tileentity$CommandBlockTileEntity$Mode[хж.SEQUENCE.ordinal()] = 1;
      $SwitchMap$net$minecraft$tileentity$CommandBlockTileEntity$Mode[хж.AUTO.ordinal()] = 2;
      $SwitchMap$net$minecraft$tileentity$CommandBlockTileEntity$Mode[хж.REDSTONE.ordinal()] = 3;
   }
}
