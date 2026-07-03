package sg;

import java.util.function.Consumer;

public class Чю implements Ц2 {
   е9 field_195738_a = new е9("minecraft");

   @Override
   public void findPacks(Consumer var1, эд$ф var2) {
      эд var3 = эд.createResourcePack("vanilla", false, () -> this.field_195738_a, var2, эд$西.BOTTOM, л8.BUILTIN);
      if (var3 != null) {
         var1.accept(var3);
      }
   }
}
