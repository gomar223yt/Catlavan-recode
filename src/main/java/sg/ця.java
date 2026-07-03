package sg;

import com.google.common.collect.Sets;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Collection;
import java.util.HashSet;
import java.util.function.Predicate;

public class ця implements Predicate {
   SimpleCommandExceptionType ADD_FAILED;
   SimpleCommandExceptionType REMOVE_FAILED;

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("tag").requires(var0x -> var0x.hasPermissionLevel(2)))
            .then(
               ((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument("targets", 弟O.entities())
                        .then(
                           Ез.literal("add")
                              .then(
                                 Ез.argument("name", StringArgumentType.word())
                                    .executes(
                                       var0x -> addTag((Эп)var0x.getSource(), 弟O.getEntities(var0x, "targets"), StringArgumentType.getString(var0x, "name"))
                                    )
                              )
                        ))
                     .then(
                        Ез.literal("remove")
                           .then(
                              Ез.argument("name", StringArgumentType.word())
                                 .suggests((var0x, var1) -> Фя.suggest(getAllTags(弟O.getEntities(var0x, "targets")), var1))
                                 .executes(
                                    var0x -> removeTag((Эп)var0x.getSource(), 弟O.getEntities(var0x, "targets"), StringArgumentType.getString(var0x, "name"))
                                 )
                           )
                     ))
                  .then(Ез.literal("list").executes(var0x -> listTags((Эп)var0x.getSource(), 弟O.getEntities(var0x, "targets"))))
            )
      );
   }

   private static int listTags(Эп var0, Collection var1) {
      HashSet var2 = Sets.newHashSet();

      for (ЪЮ var4 : var1) {
         var2.addAll(var4.getTags());
      }

      if (var1.size() == 1) {
         ЪЮ var5 = (ЪЮ)var1.iterator().next();
         if (var2.isEmpty()) {
            var0.sendFeedback(new йа("commands.tag.list.single.empty", var5.getDisplayName()), false);
         } else {
            var0.sendFeedback(new йа("commands.tag.list.single.success", var5.getDisplayName(), var2.size(), ЯЦ.makeGreenSortedList(var2)), false);
         }
      } else if (var2.isEmpty()) {
         var0.sendFeedback(new йа("commands.tag.list.multiple.empty", var1.size()), false);
      } else {
         var0.sendFeedback(new йа("commands.tag.list.multiple.success", var1.size(), var2.size(), ЯЦ.makeGreenSortedList(var2)), false);
      }

      return var2.size();
   }

   public static void Ьа() {
      ADD_FAILED = new SimpleCommandExceptionType(new йа("commands.tag.add.failed"));
      REMOVE_FAILED = new SimpleCommandExceptionType(new йа("commands.tag.remove.failed"));
   }

   private static Collection getAllTags(Collection var0) {
      HashSet var1 = Sets.newHashSet();

      for (ЪЮ var3 : var0) {
         var1.addAll(var3.getTags());
      }

      return var1;
   }

   private static int addTag(Эп var0, Collection var1, String var2) {
      int var3 = 0;

      for (ЪЮ var5 : var1) {
         if (var5.addTag(var2)) {
            var3++;
         }
      }

      if (var3 == 0) {
         throw ADD_FAILED.create();
      } else {
         if (var1.size() == 1) {
            var0.sendFeedback(new йа("commands.tag.add.success.single", var2, ((ЪЮ)var1.iterator().next()).getDisplayName()), true);
         } else {
            var0.sendFeedback(new йа("commands.tag.add.success.multiple", var2, var1.size()), true);
         }

         return var3;
      }
   }

   private static int removeTag(Эп var0, Collection var1, String var2) {
      int var3 = 0;

      for (ЪЮ var5 : var1) {
         if (var5.removeTag(var2)) {
            var3++;
         }
      }

      if (var3 == 0) {
         throw REMOVE_FAILED.create();
      } else {
         if (var1.size() == 1) {
            var0.sendFeedback(new йа("commands.tag.remove.success.single", var2, ((ЪЮ)var1.iterator().next()).getDisplayName()), true);
         } else {
            var0.sendFeedback(new йа("commands.tag.remove.success.multiple", var2, var1.size()), true);
         }

         return var3;
      }
   }
}
