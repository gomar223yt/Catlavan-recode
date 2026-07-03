package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class 7в implements Function {
   static List field_218956_c;
   SimpleCommandExceptionType NOTHING_CHANGED;
   DynamicCommandExceptionType GET_UNKNOWN_EXCEPTION;
   DynamicCommandExceptionType field_218959_i;
   DynamicCommandExceptionType GET_INVALID_EXCEPTION;
   SimpleCommandExceptionType field_218957_g;
   DynamicCommandExceptionType field_218958_h;
   DynamicCommandExceptionType field_218960_j;
   List DATA_PROVIDERS;
   static List field_218955_b;

   private static 衣弟 func_218928_a(й2 var0, Хэ var1) {
      List var2 = var0.func_218071_a(var1.getData());
      Iterator var3 = var2.iterator();
      衣弟 var4 = (衣弟)var3.next();
      if (var3.hasNext()) {
         throw field_218957_g.create();
      } else {
         return var4;
      }
   }

   private static ArgumentBuilder func_218935_a(BiConsumer var0) {
      LiteralArgumentBuilder var1 = Ез.literal("modify");

      for (П4 var3 : field_218955_b) {
         var3.createArgument(var1, var2 -> {
            RequiredArgumentBuilder var3x = Ез.argument("targetPath", Ль.nbtPath());

            for (П4 var5 : field_218956_c) {
               var0.accept(var3x, var2x -> var5.createArgument(Ез.literal("from"), var3xx -> var3xx.executes(var3xxx -> {
                        List var4 = Collections.singletonList(var5.createAccessor(var3xxx).getData());
                        return func_218933_a(var3xxx, var3, var2x, var4);
                     }).then(Ез.argument("sourcePath", Ль.nbtPath()).executes(var3xxx -> {
                        Хэ var4 = var5.createAccessor(var3xxx);
                        й2 var5x = Ль.getNBTPath(var3xxx, "sourcePath");
                        List var6 = var5x.func_218071_a(var4.getData());
                        return func_218933_a(var3xxx, var3, var2x, var6);
                     }))));
            }

            var0.accept(var3x, var1xx -> Ез.literal("value").then(Ез.argument("value", ЫШ.func_218085_a()).executes(var2x -> {
                  List var3xx = Collections.singletonList(ЫШ.func_218086_a(var2x, "value"));
                  return func_218933_a(var2x, var3, var1xx, var3xx);
               })));
            return var2.then(var3x);
         });
      }

      return var1;
   }

   private static int func_218944_a(int var0, ЛЛ var1, й2 var2, List var3) {
      List var4 = var2.func_218073_a(var1, Мк::new);
      int var5 = 0;

      for (衣弟 var7 : var4) {
         if (!(var7 instanceof сг)) {
            throw field_218958_h.create(var7);
         }

         boolean var8 = false;
         сг var9 = (сг)var7;
         int var10 = var0 < 0 ? var9.size() + var0 + 1 : var0;

         for (衣弟 var12 : var3) {
            if (var9.addNBTByIndex(var10, var12.copy())) {
               var10++;
               var8 = true;
            }
         }

         var5 += var8 ? 1 : 0;
      }

      return var5;
   }

   private static int merge(Эп var0, Хэ var1, ЛЛ var2) {
      ЛЛ var3 = var1.getData();
      ЛЛ var4 = var3.copy().merge(var2);
      if (var3.equals(var4)) {
         throw NOTHING_CHANGED.create();
      } else {
         var1.mergeData(var4);
         var0.sendFeedback(var1.getModifiedMessage(), true);
         return 1;
      }
   }

   private static int get(Эп var0, Хэ var1) {
      var0.sendFeedback(var1.getQueryMessage(var1.getData()), false);
      return 1;
   }

   private static int func_218933_a(CommandContext var0, П4 var1, юЕ var2, List var3) {
      Хэ var4 = var1.createAccessor(var0);
      й2 var5 = Ль.getNBTPath(var0, "targetPath");
      ЛЛ var6 = var4.getData();
      int var7 = var2.modify(var0, var6, var5, var3);
      if (var7 == 0) {
         throw NOTHING_CHANGED.create();
      } else {
         var4.mergeData(var6);
         ((Эп)var0.getSource()).sendFeedback(var4.getModifiedMessage(), true);
         return var7;
      }
   }

   private static int get(Эп var0, Хэ var1, й2 var2) {
      衣弟 var3 = func_218928_a(var2, var1);
      int var4;
      if (var3 instanceof Ив) {
         var4 = УХ.floor(((Ив)var3).getDouble());
      } else if (var3 instanceof сг) {
         var4 = ((сг)var3).size();
      } else if (var3 instanceof ЛЛ) {
         var4 = ((ЛЛ)var3).size();
      } else {
         if (!(var3 instanceof яф)) {
            throw GET_UNKNOWN_EXCEPTION.create(var2.toString());
         }

         var4 = var3.getString().length();
      }

      var0.sendFeedback(var1.getQueryMessage(var3), false);
      return var4;
   }

   private static int remove(Эп var0, Хэ var1, й2 var2) {
      ЛЛ var3 = var1.getData();
      int var4 = var2.func_218068_c(var3);
      if (var4 == 0) {
         throw NOTHING_CHANGED.create();
      } else {
         var1.mergeData(var3);
         var0.sendFeedback(var1.getModifiedMessage(), true);
         return var4;
      }
   }

   private static int getScaled(Эп var0, Хэ var1, й2 var2, double var3) {
      衣弟 var5 = func_218928_a(var2, var1);
      if (!(var5 instanceof Ив)) {
         throw GET_INVALID_EXCEPTION.create(var2.toString());
      } else {
         int var6 = УХ.floor(((Ив)var5).getDouble() * var3);
         var0.sendFeedback(var1.getGetMessage(var2, var3, var6), false);
         return var6;
      }
   }

   public static void Вз2() {
      NOTHING_CHANGED = new SimpleCommandExceptionType(new йа("commands.data.merge.failed"));
      GET_INVALID_EXCEPTION = new DynamicCommandExceptionType(var0 -> new йа("commands.data.get.invalid", var0));
      GET_UNKNOWN_EXCEPTION = new DynamicCommandExceptionType(var0 -> new йа("commands.data.get.unknown", var0));
      field_218957_g = new SimpleCommandExceptionType(new йа("commands.data.get.multiple"));
      field_218958_h = new DynamicCommandExceptionType(var0 -> new йа("commands.data.modify.expected_list", var0));
      field_218959_i = new DynamicCommandExceptionType(var0 -> new йа("commands.data.modify.expected_object", var0));
      field_218960_j = new DynamicCommandExceptionType(var0 -> new йа("commands.data.modify.invalid_index", var0));
      DATA_PROVIDERS = ImmutableList.of(хБ.DATA_PROVIDER, фе.DATA_PROVIDER, 0и.field_229833_a_);
      field_218955_b = DATA_PROVIDERS.stream().map(var0 -> (П4)var0.apply("target")).collect(ImmutableList.toImmutableList());
      field_218956_c = DATA_PROVIDERS.stream().map(var0 -> (П4)var0.apply("source")).collect(ImmutableList.toImmutableList());
   }

   public static void register(CommandDispatcher var0) {
      LiteralArgumentBuilder var1 = (LiteralArgumentBuilder)Ез.literal("data").requires(var0x -> var0x.hasPermissionLevel(2));

      for (П4 var3 : field_218955_b) {
         ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.then(
                     var3.createArgument(
                        Ез.literal("merge"),
                        var1x -> var1x.then(
                              Ез.argument("nbt", мЫ.nbt())
                                 .executes(var1xx -> merge((Эп)var1xx.getSource(), var3.createAccessor(var1xx), мЫ.getNbt(var1xx, "nbt")))
                           )
                     )
                  ))
                  .then(
                     var3.createArgument(
                        Ез.literal("get"),
                        var1x -> var1x.executes(var1xx -> get((Эп)var1xx.getSource(), var3.createAccessor(var1xx)))
                              .then(
                                 ((RequiredArgumentBuilder)Ез.argument("path", Ль.nbtPath())
                                       .executes(var1xx -> get((Эп)var1xx.getSource(), var3.createAccessor(var1xx), Ль.getNBTPath(var1xx, "path"))))
                                    .then(
                                       Ез.argument("scale", DoubleArgumentType.doubleArg())
                                          .executes(
                                             var1xx -> getScaled(
                                                   (Эп)var1xx.getSource(),
                                                   var3.createAccessor(var1xx),
                                                   Ль.getNBTPath(var1xx, "path"),
                                                   DoubleArgumentType.getDouble(var1xx, "scale")
                                                )
                                          )
                                    )
                              )
                     )
                  ))
               .then(
                  var3.createArgument(
                     Ез.literal("remove"),
                     var1x -> var1x.then(
                           Ез.argument("path", Ль.nbtPath())
                              .executes(var1xx -> remove((Эп)var1xx.getSource(), var3.createAccessor(var1xx), Ль.getNBTPath(var1xx, "path")))
                        )
                  )
               ))
            .then(
               func_218935_a(
                  (var0x, var1x) -> var0x.then(
                           Ез.literal("insert").then(Ез.argument("index", IntegerArgumentType.integer()).then(var1x.create((var0xx, var1xx, var2, var3x) -> {
                              int var4 = IntegerArgumentType.getInteger(var0xx, "index");
                              return func_218944_a(var4, var1xx, var2, var3x);
                           })))
                        )
                        .then(Ез.literal("prepend").then(var1x.create((var0xx, var1xx, var2, var3x) -> func_218944_a(0, var1xx, var2, var3x))))
                        .then(Ез.literal("append").then(var1x.create((var0xx, var1xx, var2, var3x) -> func_218944_a(-1, var1xx, var2, var3x))))
                        .then(
                           Ез.literal("set")
                              .then(var1x.create((var0xx, var1xx, var2, var3x) -> var2.func_218076_b(var1xx, ((衣弟)Iterables.getLast(var3x))::copy)))
                        )
                        .then(Ез.literal("merge").then(var1x.create((var0xx, var1xx, var2, var3x) -> {
                           List var4 = var2.func_218073_a(var1xx, ЛЛ::new);
                           int var5 = 0;

                           for (衣弟 var7 : var4) {
                              if (!(var7 instanceof ЛЛ)) {
                                 throw field_218959_i.create(var7);
                              }

                              ЛЛ var8 = (ЛЛ)var7;
                              ЛЛ var9 = var8.copy();

                              for (衣弟 var11 : var3x) {
                                 if (!(var11 instanceof ЛЛ)) {
                                    throw field_218959_i.create(var11);
                                 }

                                 var8.merge((ЛЛ)var11);
                              }

                              var5 += var9.equals(var8) ? 0 : 1;
                           }

                           return var5;
                        })))
               )
            );
      }

      var0.register(var1);
   }
}
