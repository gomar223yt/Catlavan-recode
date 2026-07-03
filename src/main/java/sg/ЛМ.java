package sg;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;

class ЛМ implements Iю {
   LiteralArgumentBuilder val$literalargumentbuilder;

   ЛМ(LiteralArgumentBuilder var1) {
      this.val$literalargumentbuilder = var1;
      super();
   }

   @Override
   public void visit(хм var1, Эю var2) {
      this.val$literalargumentbuilder
         .then(
            ((LiteralArgumentBuilder)Ез.literal(var1.getName()).executes(var1x -> ж衣.func_223486_b((Эп)var1x.getSource(), var1)))
               .then(var2.createArgument("value").executes(var1x -> ж衣.func_223485_b(var1x, var1)))
         );
   }
}
