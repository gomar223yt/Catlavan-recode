package sg;

import com.mojang.brigadier.StringReader;

class вб implements Х5$西 {
   public ПЭ read(уI var1, 6д var2) {
      return new ПЭ(var2.readFloat(), var2.readFloat(), var2.readFloat(), var2.readFloat());
   }

   public ПЭ deserialize(уI var1, StringReader var2) {
      var2.expect(' ');
      float var3 = (float)var2.readDouble();
      var2.expect(' ');
      float var4 = (float)var2.readDouble();
      var2.expect(' ');
      float var5 = (float)var2.readDouble();
      var2.expect(' ');
      float var6 = (float)var2.readDouble();
      return new ПЭ(var3, var4, var5, var6);
   }
}
