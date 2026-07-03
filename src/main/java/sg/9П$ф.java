package sg;

import java.util.function.Function;

// $VF: synthetic class
class 9П$ф implements Function {
   int[] $SwitchMap$net$minecraft$util$Mirror;
   int[] $SwitchMap$net$minecraft$util$Rotation;

   public static void иЦ() {
      $SwitchMap$net$minecraft$util$Mirror = new int[СЮ.values().length];
      $SwitchMap$net$minecraft$util$Mirror[СЮ.LEFT_RIGHT.ordinal()] = 1;
      $SwitchMap$net$minecraft$util$Mirror[СЮ.FRONT_BACK.ordinal()] = 2;
      $SwitchMap$net$minecraft$util$Mirror[СЮ.NONE.ordinal()] = 3;
      $SwitchMap$net$minecraft$util$Rotation = new int[Х9.values().length];
      $SwitchMap$net$minecraft$util$Rotation[Х9.COUNTERCLOCKWISE_90.ordinal()] = 1;
      $SwitchMap$net$minecraft$util$Rotation[Х9.CLOCKWISE_90.ordinal()] = 2;
      $SwitchMap$net$minecraft$util$Rotation[Х9.CLOCKWISE_180.ordinal()] = 3;
      $SwitchMap$net$minecraft$util$Rotation[Х9.NONE.ordinal()] = 4;
   }
}
