package sg;

import com.google.common.collect.Maps;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class 8з implements Function {
   static Map REGISTRY;
   DynamicCommandExceptionType UNKNOWN_ENTITY_OPTION;
   DynamicCommandExceptionType INAPPLICABLE_ENTITY_OPTION;
   SimpleCommandExceptionType NEGATIVE_DISTANCE;
   SimpleCommandExceptionType NEGATIVE_LEVEL;
   SimpleCommandExceptionType NONPOSITIVE_LIMIT;
   DynamicCommandExceptionType INVALID_SORT;
   DynamicCommandExceptionType INVALID_GAME_MODE;
   static DynamicCommandExceptionType INVALID_ENTITY_TYPE;

   public static void д9э() {
      REGISTRY = Maps.newHashMap();
      UNKNOWN_ENTITY_OPTION = new DynamicCommandExceptionType(var0 -> new йа("argument.entity.options.unknown", var0));
      INAPPLICABLE_ENTITY_OPTION = new DynamicCommandExceptionType(var0 -> new йа("argument.entity.options.inapplicable", var0));
      NEGATIVE_DISTANCE = new SimpleCommandExceptionType(new йа("argument.entity.options.distance.negative"));
      NEGATIVE_LEVEL = new SimpleCommandExceptionType(new йа("argument.entity.options.level.negative"));
      NONPOSITIVE_LIMIT = new SimpleCommandExceptionType(new йа("argument.entity.options.limit.toosmall"));
      INVALID_SORT = new DynamicCommandExceptionType(var0 -> new йа("argument.entity.options.sort.irreversible", var0));
      INVALID_GAME_MODE = new DynamicCommandExceptionType(var0 -> new йа("argument.entity.options.mode.invalid", var0));
      INVALID_ENTITY_TYPE = new DynamicCommandExceptionType(var0 -> new йа("argument.entity.options.type.invalid", var0));
   }

   public static АЪ get(Ал var0, String var1, int var2) {
      жВ var3 = (жВ)REGISTRY.get(var1);
      if (var3 != null) {
         if (var3.canHandle.test(var0)) {
            return var3.handler;
         } else {
            throw INAPPLICABLE_ENTITY_OPTION.createWithContext(var0.getReader(), var1);
         }
      } else {
         var0.getReader().setCursor(var2);
         throw UNKNOWN_ENTITY_OPTION.createWithContext(var0.getReader(), var1);
      }
   }

   private static void register(String var0, АЪ var1, Predicate var2, щЖ var3) {
      REGISTRY.put(var0, new жВ(var1, var2, var3));
   }

   public static void registerOptions() {
      if (REGISTRY.isEmpty()) {
         register("name", var0 -> {
            int var1 = var0.getReader().getCursor();
            boolean var2 = var0.shouldInvertValue();
            String var3 = var0.getReader().readString();
            if (var0.hasNameNotEquals() && !var2) {
               var0.getReader().setCursor(var1);
               throw INAPPLICABLE_ENTITY_OPTION.createWithContext(var0.getReader(), "name");
            } else {
               if (var2) {
                  var0.setHasNameNotEquals(true);
               } else {
                  var0.setHasNameEquals(true);
               }

               var0.addFilter(var2x -> var2x.getName().getString().equals(var3) != var2);
            }
         }, var0 -> !var0.hasNameEquals(), new йа("argument.entity.options.name.description"));
         register("distance", var0 -> {
            int var1 = var0.getReader().getCursor();
            ЯЫ var2 = ЯЫ.fromReader(var0.getReader());
            if (var2.getMin() != null && (Float)var2.getMin() < 0.0F || var2.getMax() != null && (Float)var2.getMax() < 0.0F) {
               var0.getReader().setCursor(var1);
               throw NEGATIVE_DISTANCE.createWithContext(var0.getReader());
            } else {
               var0.setDistance(var2);
               var0.setCurrentWorldOnly();
            }
         }, var0 -> var0.getDistance().isUnbounded(), new йа("argument.entity.options.distance.description"));
         register("level", var0 -> {
            int var1 = var0.getReader().getCursor();
            еу var2 = еу.fromReader(var0.getReader());
            if (var2.getMin() != null && (Integer)var2.getMin() < 0 || var2.getMax() != null && (Integer)var2.getMax() < 0) {
               var0.getReader().setCursor(var1);
               throw NEGATIVE_LEVEL.createWithContext(var0.getReader());
            } else {
               var0.setLevel(var2);
               var0.setIncludeNonPlayers(false);
            }
         }, var0 -> var0.getLevel().isUnbounded(), new йа("argument.entity.options.level.description"));
         register("x", var0 -> {
            var0.setCurrentWorldOnly();
            var0.setX(var0.getReader().readDouble());
         }, var0 -> var0.getX() == null, new йа("argument.entity.options.x.description"));
         register("y", var0 -> {
            var0.setCurrentWorldOnly();
            var0.setY(var0.getReader().readDouble());
         }, var0 -> var0.getY() == null, new йа("argument.entity.options.y.description"));
         register("z", var0 -> {
            var0.setCurrentWorldOnly();
            var0.setZ(var0.getReader().readDouble());
         }, var0 -> var0.getZ() == null, new йа("argument.entity.options.z.description"));
         register("dx", var0 -> {
            var0.setCurrentWorldOnly();
            var0.setDx(var0.getReader().readDouble());
         }, var0 -> var0.getDx() == null, new йа("argument.entity.options.dx.description"));
         register("dy", var0 -> {
            var0.setCurrentWorldOnly();
            var0.setDy(var0.getReader().readDouble());
         }, var0 -> var0.getDy() == null, new йа("argument.entity.options.dy.description"));
         register("dz", var0 -> {
            var0.setCurrentWorldOnly();
            var0.setDz(var0.getReader().readDouble());
         }, var0 -> var0.getDz() == null, new йа("argument.entity.options.dz.description"));
         register(
            "x_rotation",
            var0 -> var0.setXRotation(ю6.fromReader(var0.getReader(), true, УХ::wrapDegrees)),
            var0 -> var0.getXRotation() == ю6.UNBOUNDED,
            new йа("argument.entity.options.x_rotation.description")
         );
         register(
            "y_rotation",
            var0 -> var0.setYRotation(ю6.fromReader(var0.getReader(), true, УХ::wrapDegrees)),
            var0 -> var0.getYRotation() == ю6.UNBOUNDED,
            new йа("argument.entity.options.y_rotation.description")
         );
         register("limit", var0 -> {
            int var1 = var0.getReader().getCursor();
            int var2 = var0.getReader().readInt();
            if (var2 < 1) {
               var0.getReader().setCursor(var1);
               throw NONPOSITIVE_LIMIT.createWithContext(var0.getReader());
            } else {
               var0.setLimit(var2);
               var0.setLimited(true);
            }
         }, var0 -> !var0.isCurrentEntity() && !var0.isLimited(), new йа("argument.entity.options.limit.description"));
         register("sort", var0 -> {
            int var1 = var0.getReader().getCursor();
            String var2 = var0.getReader().readUnquotedString();
            var0.setSuggestionHandler((var0x, var1x) -> Фя.suggest(Arrays.asList("nearest", "furthest", "random", "arbitrary"), var0x));
            BiConsumer var4;
            switch (var2) {
               case "nearest":
                  var4 = Ал.NEAREST;
                  break;
               case "furthest":
                  var4 = Ал.FURTHEST;
                  break;
               case "random":
                  var4 = Ал.RANDOM;
                  break;
               case "arbitrary":
                  var4 = Ал.ARBITRARY;
                  break;
               default:
                  var0.getReader().setCursor(var1);
                  throw INVALID_SORT.createWithContext(var0.getReader(), var2);
            }

            var0.setSorter(var4);
            var0.setSorted(true);
         }, var0 -> !var0.isCurrentEntity() && !var0.isSorted(), new йа("argument.entity.options.sort.description"));
         register("gamemode", var0 -> {
            var0.setSuggestionHandler((var1x, var2x) -> {
               String var3x = var1x.getRemaining().toLowerCase(Locale.ROOT);
               boolean var4x = !var0.hasGamemodeNotEquals();
               boolean var5 = true;
               if (!var3x.isEmpty()) {
                  if (var3x.charAt(0) == '!') {
                     var4x = false;
                     var3x = var3x.substring(1);
                  } else {
                     var5 = false;
                  }
               }

               for (ТШ var9 : ТШ.values()) {
                  if (var9 != ТШ.NOT_SET && var9.getName().toLowerCase(Locale.ROOT).startsWith(var3x)) {
                     if (var5) {
                        var1x.suggest("!" + var9.getName());
                     }

                     if (var4x) {
                        var1x.suggest(var9.getName());
                     }
                  }
               }

               return var1x.buildFuture();
            });
            int var1 = var0.getReader().getCursor();
            boolean var2 = var0.shouldInvertValue();
            if (var0.hasGamemodeNotEquals() && !var2) {
               var0.getReader().setCursor(var1);
               throw INAPPLICABLE_ENTITY_OPTION.createWithContext(var0.getReader(), "gamemode");
            } else {
               String var3 = var0.getReader().readUnquotedString();
               ТШ var4 = ТШ.parseGameTypeWithDefault(var3, ТШ.NOT_SET);
               if (var4 == ТШ.NOT_SET) {
                  var0.getReader().setCursor(var1);
                  throw INVALID_GAME_MODE.createWithContext(var0.getReader(), var3);
               } else {
                  var0.setIncludeNonPlayers(false);
                  var0.addFilter(var2x -> {
                     if (!(var2x instanceof ГЕ)) {
                        return false;
                     } else {
                        ТШ var3x = ((ГЕ)var2x).interactionManager.getGameType();
                        return var2 ? var3x != var4 : var3x == var4;
                     }
                  });
                  if (var2) {
                     var0.setHasGamemodeNotEquals(true);
                  } else {
                     var0.setHasGamemodeEquals(true);
                  }
               }
            }
         }, var0 -> !var0.hasGamemodeEquals(), new йа("argument.entity.options.gamemode.description"));
         register("team", var0 -> {
            boolean var1 = var0.shouldInvertValue();
            String var2 = var0.getReader().readUnquotedString();
            var0.addFilter(var2x -> {
               if (!(var2x instanceof ск)) {
                  return false;
               } else {
                  ъА var3 = var2x.getTeam();
                  String var4 = var3 == null ? "" : var3.getName();
                  return var4.equals(var2) != var1;
               }
            });
            if (var1) {
               var0.setHasTeamNotEquals(true);
            } else {
               var0.setHasTeamEquals(true);
            }
         }, var0 -> !var0.hasTeamEquals(), new йа("argument.entity.options.team.description"));
         register("type", var0 -> {
            var0.setSuggestionHandler((var1x, var2x) -> {
               Фя.suggestIterable(2У.ENTITY_TYPE.keySet(), var1x, String.valueOf('!'));
               Фя.suggestIterable(7ч.getCollection().getRegisteredTags(), var1x, "!#");
               if (!var0.isTypeLimitedInversely()) {
                  Фя.suggestIterable(2У.ENTITY_TYPE.keySet(), var1x);
                  Фя.suggestIterable(7ч.getCollection().getRegisteredTags(), var1x, String.valueOf('#'));
               }

               return var1x.buildFuture();
            });
            int var1 = var0.getReader().getCursor();
            boolean var2 = var0.shouldInvertValue();
            if (var0.isTypeLimitedInversely() && !var2) {
               var0.getReader().setCursor(var1);
               throw INAPPLICABLE_ENTITY_OPTION.createWithContext(var0.getReader(), "type");
            } else {
               if (var2) {
                  var0.setTypeLimitedInversely();
               }

               if (var0.func_218115_f()) {
                  до var3 = до.read(var0.getReader());
                  var0.addFilter(var2x -> var2x.getServer().func_244266_aF().getEntityTypeTags().getTagByID(var3).contains(var2x.getType()) != var2);
               } else {
                  до var5 = до.read(var0.getReader());
                  1Х var4 = (1Х)2У.ENTITY_TYPE.getOptional(var5).orElseThrow(() -> {
                     var0.getReader().setCursor(var1);
                     return INVALID_ENTITY_TYPE.createWithContext(var0.getReader(), var5.toString());
                  });
                  if (Objects.equals(1Х.PLAYER, var4) && !var2) {
                     var0.setIncludeNonPlayers(false);
                  }

                  var0.addFilter(var2x -> Objects.equals(var4, var2x.getType()) != var2);
                  if (!var2) {
                     var0.func_218114_a(var4);
                  }
               }
            }
         }, var0 -> !var0.isTypeLimited(), new йа("argument.entity.options.type.description"));
         register("tag", var0 -> {
            boolean var1 = var0.shouldInvertValue();
            String var2 = var0.getReader().readUnquotedString();
            var0.addFilter(var2x -> "".equals(var2) ? var2x.getTags().isEmpty() != var1 : var2x.getTags().contains(var2) != var1);
         }, var0 -> true, new йа("argument.entity.options.tag.description"));
         register("nbt", var0 -> {
            boolean var1 = var0.shouldInvertValue();
            ЛЛ var2 = new 1г(var0.getReader()).readStruct();
            var0.addFilter(var2x -> {
               ЛЛ var3 = var2x.writeWithoutTypeId(new ЛЛ());
               if (var2x instanceof ГЕ) {
                  мЕ var4 = ((ГЕ)var2x).inventory.getCurrentItem();
                  if (!var4.isEmpty()) {
                     var3.put("SelectedItem", var4.write(new ЛЛ()));
                  }
               }

               return ЦР.areNBTEquals(var2, var3, true) != var1;
            });
         }, var0 -> true, new йа("argument.entity.options.nbt.description"));
         register("scores", var0 -> {
            StringReader var1 = var0.getReader();
            HashMap var2 = Maps.newHashMap();
            var1.expect('{');
            var1.skipWhitespace();

            while (var1.canRead() && var1.peek() != '}') {
               var1.skipWhitespace();
               String var3 = var1.readUnquotedString();
               var1.skipWhitespace();
               var1.expect('=');
               var1.skipWhitespace();
               еу var4 = еу.fromReader(var1);
               var2.put(var3, var4);
               var1.skipWhitespace();
               if (var1.canRead() && var1.peek() == ',') {
                  var1.skip();
               }
            }

            var1.expect('}');
            if (!var2.isEmpty()) {
               var0.addFilter(var1x -> {
                  lп var2x = var1x.getServer().getScoreboard();
                  String var3x = var1x.getScoreboardName();

                  for (Entry var5 : var2.entrySet()) {
                     зI var6 = var2x.getObjective((String)var5.getKey());
                     if (var6 == null) {
                        return false;
                     }

                     if (!var2x.entityHasObjective(var3x, var6)) {
                        return false;
                     }

                     Пе var7 = var2x.getOrCreateScore(var3x, var6);
                     int var8 = var7.getScorePoints();
                     if (!((еу)var5.getValue()).test(var8)) {
                        return false;
                     }
                  }

                  return true;
               });
            }

            var0.setHasScores(true);
         }, var0 -> !var0.hasScores(), new йа("argument.entity.options.scores.description"));
         register("advancements", var0 -> {
            StringReader var1 = var0.getReader();
            HashMap var2 = Maps.newHashMap();
            var1.expect('{');
            var1.skipWhitespace();

            while (var1.canRead() && var1.peek() != '}') {
               var1.skipWhitespace();
               до var3 = до.read(var1);
               var1.skipWhitespace();
               var1.expect('=');
               var1.skipWhitespace();
               if (var1.canRead() && var1.peek() == '{') {
                  HashMap var7 = Maps.newHashMap();
                  var1.skipWhitespace();
                  var1.expect('{');
                  var1.skipWhitespace();

                  while (var1.canRead() && var1.peek() != '}') {
                     var1.skipWhitespace();
                     String var5 = var1.readUnquotedString();
                     var1.skipWhitespace();
                     var1.expect('=');
                     var1.skipWhitespace();
                     boolean var6 = var1.readBoolean();
                     var7.put(var5, var1x -> var1x.isObtained() == var6);
                     var1.skipWhitespace();
                     if (var1.canRead() && var1.peek() == ',') {
                        var1.skip();
                     }
                  }

                  var1.skipWhitespace();
                  var1.expect('}');
                  var1.skipWhitespace();
                  var2.put(var3, var1x -> {
                     for (Entry var3x : var7.entrySet()) {
                        вЭ var4x = var1x.getCriterionProgress((String)var3x.getKey());
                        if (var4x == null || !((Predicate)var3x.getValue()).test(var4x)) {
                           return false;
                        }
                     }

                     return true;
                  });
               } else {
                  boolean var4 = var1.readBoolean();
                  var2.put(var3, var1x -> var1x.isDone() == var4);
               }

               var1.skipWhitespace();
               if (var1.canRead() && var1.peek() == ',') {
                  var1.skip();
               }
            }

            var1.expect('}');
            if (!var2.isEmpty()) {
               var0.addFilter(var1x -> {
                  if (!(var1x instanceof ГЕ)) {
                     return false;
                  } else {
                     ГЕ var2x = (ГЕ)var1x;
                     йл var3x = var2x.getAdvancements();
                     3В var4x = var2x.getServer().getAdvancementManager();

                     for (Entry var6x : var2.entrySet()) {
                        6а var7x = var4x.getAdvancement((до)var6x.getKey());
                        if (var7x == null || !((Predicate)var6x.getValue()).test(var3x.getProgress(var7x))) {
                           return false;
                        }
                     }

                     return true;
                  }
               });
               var0.setIncludeNonPlayers(false);
            }

            var0.setHasAdvancements(true);
         }, var0 -> !var0.hasAdvancements(), new йа("argument.entity.options.advancements.description"));
         register("predicate", var0 -> {
            boolean var1 = var0.shouldInvertValue();
            до var2 = до.read(var0.getReader());
            var0.addFilter(var2x -> {
               if (!(var2x.world instanceof Oм)) {
                  return false;
               } else {
                  Oм var3 = (Oм)var2x.world;
                  _Ъ var4 = var3.getServer().func_229736_aP_().func_227517_a_(var2);
                  if (var4 == null) {
                     return false;
                  } else {
                     9O var5 = new 9O$ж(var3).withParameter(西т.THIS_ENTITY, var2x).withParameter(西т.field_237457_g_, var2x.getPositionVec()).build(0у.SELECTOR);
                     return var1 ^ var4.test(var5);
                  }
               }
            });
         }, var0 -> true, new йа("argument.entity.options.predicate.description"));
      }
   }

   public static void suggestOptions(Ал var0, SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);

      for (Entry var4 : REGISTRY.entrySet()) {
         if (((жВ)var4.getValue()).canHandle.test(var0) && ((String)var4.getKey()).toLowerCase(Locale.ROOT).startsWith(var2)) {
            var1.suggest((String)var4.getKey() + "=", ((жВ)var4.getValue()).tooltip);
         }
      }
   }
}
