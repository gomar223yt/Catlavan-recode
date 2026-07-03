package sg;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.function.Function;

public interface П4 extends Function {
   Хэ createAccessor(CommandContext var1);

   ArgumentBuilder createArgument(ArgumentBuilder var1, Function var2);
}
