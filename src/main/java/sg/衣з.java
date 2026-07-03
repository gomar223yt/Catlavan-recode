package sg;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Future;

// $VF: synthetic class
class 衣з implements Future, ListenableFuture {
   int[] $SwitchMap$net$minecraft$pathfinding$PathType;
   int[] $SwitchMap$net$minecraft$util$Direction;

   public static void ых() {
      $SwitchMap$net$minecraft$pathfinding$PathType = new int[Бо.values().length];
      $SwitchMap$net$minecraft$pathfinding$PathType[Бо.LAND.ordinal()] = 1;
      $SwitchMap$net$minecraft$pathfinding$PathType[Бо.WATER.ordinal()] = 2;
      $SwitchMap$net$minecraft$pathfinding$PathType[Бо.AIR.ordinal()] = 3;
      $SwitchMap$net$minecraft$util$Direction = new int[弟l.values().length];
      $SwitchMap$net$minecraft$util$Direction[弟l.NORTH.ordinal()] = 1;
      $SwitchMap$net$minecraft$util$Direction[弟l.SOUTH.ordinal()] = 2;
      $SwitchMap$net$minecraft$util$Direction[弟l.WEST.ordinal()] = 3;
      $SwitchMap$net$minecraft$util$Direction[弟l.EAST.ordinal()] = 4;
   }
}
