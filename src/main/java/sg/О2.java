package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.UUID;

public class О2 implements SuggestionProvider {
   Dynamic3CommandExceptionType field_240999_d_;
   Dynamic3CommandExceptionType field_241000_e_;
   DynamicCommandExceptionType field_240997_b_;
   static SuggestionProvider field_240996_a_;
   Dynamic2CommandExceptionType field_240998_c_;

   private static int func_241019_c_(Эп var0, ЪЮ var1, Фч var2, double var3) {
      func_241002_a_(var1, var2).setBaseValue(var3);
      var0.sendFeedback(new йа("commands.attribute.base_value.set.success", new йа(var2.getAttributeName()), var1.getName(), var3), false);
      return 1;
   }

   private static int func_241008_a_(Эп var0, ЪЮ var1, Фч var2, UUID var3) {
      лр var4 = func_241002_a_(var1, var2);
      if (var4.removePersistentModifier(var3)) {
         var0.sendFeedback(new йа("commands.attribute.modifier.remove.success", var3, new йа(var2.getAttributeName()), var1.getName()), false);
         return 1;
      } else {
         throw field_240999_d_.create(var1.getName(), new йа(var2.getAttributeName()), var3);
      }
   }

   private static int func_241010_a_(Эп var0, ЪЮ var1, Фч var2, UUID var3, String var4, double var5, ЭШ$西 var7) {
      лр var8 = func_241002_a_(var1, var2);
      ЭШ var9 = new ЭШ(var3, var4, var5, var7);
      if (var8.hasModifier(var9)) {
         throw field_241000_e_.create(var1.getName(), new йа(var2.getAttributeName()), var3);
      } else {
         var8.applyPersistentModifier(var9);
         var0.sendFeedback(new йа("commands.attribute.modifier.add.success", var3, new йа(var2.getAttributeName()), var1.getName()), false);
         return 1;
      }
   }

   private static int func_241007_a_(Эп var0, ЪЮ var1, Фч var2, double var3) {
      ск var5 = func_241014_b_(var1, var2);
      double var6 = var5.getAttributeValue(var2);
      var0.sendFeedback(new йа("commands.attribute.value.get.success", new йа(var2.getAttributeName()), var1.getName(), var6), false);
      return (int)(var6 * var3);
   }

   private static ск func_241001_a_(ЪЮ var0) {
      if (!(var0 instanceof ск)) {
         throw field_240997_b_.create(var0.getName());
      } else {
         return (ск)var0;
      }
   }

   private static int func_241009_a_(Эп var0, ЪЮ var1, Фч var2, UUID var3, double var4) {
      ск var6 = func_241014_b_(var1, var2);
      诶6 var7 = var6.getAttributeManager();
      if (!var7.hasModifier(var2, var3)) {
         throw field_240999_d_.create(var1.getName(), new йа(var2.getAttributeName()), var3);
      } else {
         double var8 = var7.getModifierValue(var2, var3);
         var0.sendFeedback(new йа("commands.attribute.modifier.value.get.success", var3, new йа(var2.getAttributeName()), var1.getName(), var8), false);
         return (int)(var8 * var4);
      }
   }

   public static void К必() {
      field_240996_a_ = (var0, var1) -> Фя.suggestIterable(2У.ATTRIBUTE.keySet(), var1);
      field_240997_b_ = new DynamicCommandExceptionType(var0 -> new йа("commands.attribute.failed.entity", var0));
      field_240998_c_ = new Dynamic2CommandExceptionType((var0, var1) -> new йа("commands.attribute.failed.no_attribute", var0, var1));
      field_240999_d_ = new Dynamic3CommandExceptionType((var0, var1, var2) -> new йа("commands.attribute.failed.no_modifier", var1, var0, var2));
      field_241000_e_ = new Dynamic3CommandExceptionType((var0, var1, var2) -> new йа("commands.attribute.failed.modifier_already_present", var2, var1, var0));
   }

   private static ск func_241014_b_(ЪЮ var0, Фч var1) {
      ск var2 = func_241001_a_(var0);
      if (!var2.getAttributeManager().hasAttributeInstance(var1)) {
         throw field_240998_c_.create(var0.getName(), new йа(var1.getAttributeName()));
      } else {
         return var2;
      }
   }

   private static лр func_241002_a_(ЪЮ var0, Фч var1) {
      лр var2 = func_241001_a_(var0).getAttributeManager().createInstanceIfAbsent(var1);
      if (var2 == null) {
         throw field_240998_c_.create(var0.getName(), new йа(var1.getAttributeName()));
      } else {
         return var2;
      }
   }

   private static int func_241016_b_(Эп var0, ЪЮ var1, Фч var2, double var3) {
      ск var5 = func_241014_b_(var1, var2);
      double var6 = var5.getBaseAttributeValue(var2);
      var0.sendFeedback(new йа("commands.attribute.base_value.get.success", new йа(var2.getAttributeName()), var1.getName(), var6), false);
      return (int)(var6 * var3);
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("attribute").requires(var0x -> var0x.hasPermissionLevel(2)))
            .then(
               Ез.argument("target", 弟O.entity())
                  .then(
                     ((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument("attribute", ЖВ.resourceLocation())
                              .suggests(field_240996_a_)
                              .then(
                                 ((LiteralArgumentBuilder)Ез.literal("get")
                                       .executes(
                                          var0x -> func_241007_a_(
                                                (Эп)var0x.getSource(), 弟O.getEntity(var0x, "target"), ЖВ.func_239094_d_(var0x, "attribute"), 1.0
                                             )
                                       ))
                                    .then(
                                       Ез.argument("scale", DoubleArgumentType.doubleArg())
                                          .executes(
                                             var0x -> func_241007_a_(
                                                   (Эп)var0x.getSource(),
                                                   弟O.getEntity(var0x, "target"),
                                                   ЖВ.func_239094_d_(var0x, "attribute"),
                                                   DoubleArgumentType.getDouble(var0x, "scale")
                                                )
                                          )
                                    )
                              ))
                           .then(
                              ((LiteralArgumentBuilder)Ез.literal("base")
                                    .then(
                                       Ез.literal("set")
                                          .then(
                                             Ез.argument("value", DoubleArgumentType.doubleArg())
                                                .executes(
                                                   var0x -> func_241019_c_(
                                                         (Эп)var0x.getSource(),
                                                         弟O.getEntity(var0x, "target"),
                                                         ЖВ.func_239094_d_(var0x, "attribute"),
                                                         DoubleArgumentType.getDouble(var0x, "value")
                                                      )
                                                )
                                          )
                                    ))
                                 .then(
                                    ((LiteralArgumentBuilder)Ез.literal("get")
                                          .executes(
                                             var0x -> func_241016_b_(
                                                   (Эп)var0x.getSource(), 弟O.getEntity(var0x, "target"), ЖВ.func_239094_d_(var0x, "attribute"), 1.0
                                                )
                                          ))
                                       .then(
                                          Ез.argument("scale", DoubleArgumentType.doubleArg())
                                             .executes(
                                                var0x -> func_241016_b_(
                                                      (Эп)var0x.getSource(),
                                                      弟O.getEntity(var0x, "target"),
                                                      ЖВ.func_239094_d_(var0x, "attribute"),
                                                      DoubleArgumentType.getDouble(var0x, "scale")
                                                   )
                                             )
                                       )
                                 )
                           ))
                        .then(
                           ((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("modifier")
                                    .then(
                                       Ез.literal("add")
                                          .then(
                                             Ез.argument("uuid", Гц.func_239194_a_())
                                                .then(
                                                   Ез.argument("name", StringArgumentType.string())
                                                      .then(
                                                         ((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument(
                                                                     "value", DoubleArgumentType.doubleArg()
                                                                  )
                                                                  .then(
                                                                     Ез.literal("add")
                                                                        .executes(
                                                                           var0x -> func_241010_a_(
                                                                                 (Эп)var0x.getSource(),
                                                                                 弟O.getEntity(var0x, "target"),
                                                                                 ЖВ.func_239094_d_(var0x, "attribute"),
                                                                                 Гц.func_239195_a_(var0x, "uuid"),
                                                                                 StringArgumentType.getString(var0x, "name"),
                                                                                 DoubleArgumentType.getDouble(var0x, "value"),
                                                                                 ЭШ$西.ADDITION
                                                                              )
                                                                        )
                                                                  ))
                                                               .then(
                                                                  Ез.literal("multiply")
                                                                     .executes(
                                                                        var0x -> func_241010_a_(
                                                                              (Эп)var0x.getSource(),
                                                                              弟O.getEntity(var0x, "target"),
                                                                              ЖВ.func_239094_d_(var0x, "attribute"),
                                                                              Гц.func_239195_a_(var0x, "uuid"),
                                                                              StringArgumentType.getString(var0x, "name"),
                                                                              DoubleArgumentType.getDouble(var0x, "value"),
                                                                              ЭШ$西.MULTIPLY_TOTAL
                                                                           )
                                                                     )
                                                               ))
                                                            .then(
                                                               Ез.literal("multiply_base")
                                                                  .executes(
                                                                     var0x -> func_241010_a_(
                                                                           (Эп)var0x.getSource(),
                                                                           弟O.getEntity(var0x, "target"),
                                                                           ЖВ.func_239094_d_(var0x, "attribute"),
                                                                           Гц.func_239195_a_(var0x, "uuid"),
                                                                           StringArgumentType.getString(var0x, "name"),
                                                                           DoubleArgumentType.getDouble(var0x, "value"),
                                                                           ЭШ$西.MULTIPLY_BASE
                                                                        )
                                                                  )
                                                            )
                                                      )
                                                )
                                          )
                                    ))
                                 .then(
                                    Ез.literal("remove")
                                       .then(
                                          Ез.argument("uuid", Гц.func_239194_a_())
                                             .executes(
                                                var0x -> func_241008_a_(
                                                      (Эп)var0x.getSource(),
                                                      弟O.getEntity(var0x, "target"),
                                                      ЖВ.func_239094_d_(var0x, "attribute"),
                                                      Гц.func_239195_a_(var0x, "uuid")
                                                   )
                                             )
                                       )
                                 ))
                              .then(
                                 Ез.literal("value")
                                    .then(
                                       Ез.literal("get")
                                          .then(
                                             ((RequiredArgumentBuilder)Ез.argument("uuid", Гц.func_239194_a_())
                                                   .executes(
                                                      var0x -> func_241009_a_(
                                                            (Эп)var0x.getSource(),
                                                            弟O.getEntity(var0x, "target"),
                                                            ЖВ.func_239094_d_(var0x, "attribute"),
                                                            Гц.func_239195_a_(var0x, "uuid"),
                                                            1.0
                                                         )
                                                   ))
                                                .then(
                                                   Ез.argument("scale", DoubleArgumentType.doubleArg())
                                                      .executes(
                                                         var0x -> func_241009_a_(
                                                               (Эп)var0x.getSource(),
                                                               弟O.getEntity(var0x, "target"),
                                                               ЖВ.func_239094_d_(var0x, "attribute"),
                                                               Гц.func_239195_a_(var0x, "uuid"),
                                                               DoubleArgumentType.getDouble(var0x, "scale")
                                                            )
                                                      )
                                                )
                                          )
                                    )
                              )
                        )
                  )
            )
      );
   }
}
