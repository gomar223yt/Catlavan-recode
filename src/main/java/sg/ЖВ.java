package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import java.util.Arrays;
import java.util.Collection;

public class ЖВ implements ArgumentType {
   static Collection EXAMPLES;
   DynamicCommandExceptionType ADVANCEMENT_NOT_FOUND;
   DynamicCommandExceptionType RECIPE_NOT_FOUND;
   DynamicCommandExceptionType field_228258_d_;
   DynamicCommandExceptionType field_239090_e_;

   public static иЙ getRecipe(CommandContext var0, String var1) {
      фП var2 = ((Эп)var0.getSource()).getServer().getRecipeManager();
      до var3 = (до)var0.getArgument(var1, до.class);
      return (иЙ)var2.getRecipe(var3).orElseThrow(() -> RECIPE_NOT_FOUND.create(var3));
   }

   public static до getResourceLocation(CommandContext var0, String var1) {
      return (до)var0.getArgument(var1, до.class);
   }

   public static void _к/* $VF was: 2к*/() {
      EXAMPLES = Arrays.asList("foo", "foo:bar", "012");
      ADVANCEMENT_NOT_FOUND = new DynamicCommandExceptionType(var0 -> new йа("advancement.advancementNotFound", var0));
      RECIPE_NOT_FOUND = new DynamicCommandExceptionType(var0 -> new йа("recipe.notFound", var0));
      field_228258_d_ = new DynamicCommandExceptionType(var0 -> new йа("predicate.unknown", var0));
      field_239090_e_ = new DynamicCommandExceptionType(var0 -> new йа("attribute.unknown", var0));
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public static _Ъ func_228259_c_(CommandContext var0, String var1) {
      до var2 = (до)var0.getArgument(var1, до.class);
      Зl var3 = ((Эп)var0.getSource()).getServer().func_229736_aP_();
      _Ъ var4 = var3.func_227517_a_(var2);
      if (var4 == null) {
         throw field_228258_d_.create(var2);
      } else {
         return var4;
      }
   }

   public static Фч func_239094_d_(CommandContext var0, String var1) {
      до var2 = (до)var0.getArgument(var1, до.class);
      return (Фч)2У.ATTRIBUTE.getOptional(var2).orElseThrow(() -> field_239090_e_.create(var2));
   }

   public static ЖВ resourceLocation() {
      return new ЖВ();
   }

   public до parse(StringReader var1) {
      return до.read(var1);
   }

   public static 6а getAdvancement(CommandContext var0, String var1) {
      до var2 = (до)var0.getArgument(var1, до.class);
      6а var3 = ((Эп)var0.getSource()).getServer().getAdvancementManager().getAdvancement(var2);
      if (var3 == null) {
         throw ADVANCEMENT_NOT_FOUND.create(var2);
      } else {
         return var3;
      }
   }
}
