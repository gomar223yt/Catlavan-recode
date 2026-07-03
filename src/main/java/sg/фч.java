package sg;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class фч implements Function {
   Map builders = Аж.getBlockRenderTypes().stream().collect(Collectors.toMap(var0 -> (Аж)var0, var0 -> new ЖБ(var0.getBufferSize())));

   public void resetBuilders() {
      this.builders.values().forEach(ЖБ::reset);
   }

   public void discardBuilders() {
      this.builders.values().forEach(ЖБ::discard);
   }

   public ЖБ getBuilder(Аж var1) {
      return (ЖБ)this.builders.get(var1);
   }
}
