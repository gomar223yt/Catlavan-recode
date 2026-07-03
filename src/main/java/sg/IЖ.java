package sg;

import java.util.function.Predicate;

// $VF: synthetic class
class IЖ implements Predicate {
   int[] $SwitchMap$net$minecraft$scoreboard$ServerScoreboard$Action;
   int[] $SwitchMap$net$minecraft$network$play$server$SPlayerListItemPacket$Action;
   int[] $SwitchMap$net$minecraft$network$play$server$STitlePacket$Type;
   int[] $SwitchMap$net$minecraft$network$play$server$SRecipeBookPacket$State;

   public static void кЮ() {
      $SwitchMap$net$minecraft$scoreboard$ServerScoreboard$Action = new int[lп$西.values().length];
      $SwitchMap$net$minecraft$scoreboard$ServerScoreboard$Action[lп$西.CHANGE.ordinal()] = 1;
      $SwitchMap$net$minecraft$scoreboard$ServerScoreboard$Action[lп$西.REMOVE.ordinal()] = 2;
      $SwitchMap$net$minecraft$network$play$server$SPlayerListItemPacket$Action = new int[ЬС.values().length];
      $SwitchMap$net$minecraft$network$play$server$SPlayerListItemPacket$Action[ЬС.ADD_PLAYER.ordinal()] = 1;
      $SwitchMap$net$minecraft$network$play$server$SPlayerListItemPacket$Action[ЬС.UPDATE_GAME_MODE.ordinal()] = 2;
      $SwitchMap$net$minecraft$network$play$server$SPlayerListItemPacket$Action[ЬС.UPDATE_LATENCY.ordinal()] = 3;
      $SwitchMap$net$minecraft$network$play$server$SPlayerListItemPacket$Action[ЬС.UPDATE_DISPLAY_NAME.ordinal()] = 4;
      $SwitchMap$net$minecraft$network$play$server$STitlePacket$Type = new int[2Ю.values().length];
      $SwitchMap$net$minecraft$network$play$server$STitlePacket$Type[2Ю.TITLE.ordinal()] = 1;
      $SwitchMap$net$minecraft$network$play$server$STitlePacket$Type[2Ю.SUBTITLE.ordinal()] = 2;
      $SwitchMap$net$minecraft$network$play$server$STitlePacket$Type[2Ю.ACTIONBAR.ordinal()] = 3;
      $SwitchMap$net$minecraft$network$play$server$STitlePacket$Type[2Ю.RESET.ordinal()] = 4;
      $SwitchMap$net$minecraft$network$play$server$SRecipeBookPacket$State = new int[ке.values().length];
      $SwitchMap$net$minecraft$network$play$server$SRecipeBookPacket$State[ке.REMOVE.ordinal()] = 1;
      $SwitchMap$net$minecraft$network$play$server$SRecipeBookPacket$State[ке.INIT.ordinal()] = 2;
      $SwitchMap$net$minecraft$network$play$server$SRecipeBookPacket$State[ке.ADD.ordinal()] = 3;
   }
}
