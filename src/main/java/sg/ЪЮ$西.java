package sg;

import java.util.function.Function;

// $VF: synthetic class
class ЪЮ$西 implements Function {
   int[] $SwitchMap$net$minecraft$util$Mirror;
   int[] $SwitchMap$net$minecraft$util$Rotation;

   public static void к2ш() {
      $SwitchMap$net$minecraft$util$Mirror = new int[СЮ.values().length];
      $SwitchMap$net$minecraft$util$Mirror[СЮ.LEFT_RIGHT.ordinal()] = 1;
      $SwitchMap$net$minecraft$util$Mirror[СЮ.FRONT_BACK.ordinal()] = 2;
      $SwitchMap$net$minecraft$util$Rotation = new int[Х9.values().length];
      $SwitchMap$net$minecraft$util$Rotation[Х9.CLOCKWISE_180.ordinal()] = 1;
      $SwitchMap$net$minecraft$util$Rotation[Х9.COUNTERCLOCKWISE_90.ordinal()] = 2;
      $SwitchMap$net$minecraft$util$Rotation[Х9.CLOCKWISE_90.ordinal()] = 3;
   }
}
