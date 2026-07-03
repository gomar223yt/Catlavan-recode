package sg;

import java.nio.ByteBuffer;
import java.util.function.IntFunction;

public class 6Д implements IntFunction {
   ByteBuffer stateByteBuffer;
   К衣 stateVertexFormat;
   Фн[] stateQuadSprites;

   private _Д/* $VF was: 6Д*/(ByteBuffer var1, К衣 var2) {
      this.stateByteBuffer = var1;
      this.stateVertexFormat = var2;
   }

   public _Д/* $VF was: 6Д*/(ByteBuffer var1, К衣 var2, Фн[] var3) {
      this(var1, var2);
      this.stateQuadSprites = var3;
   }
}
