package sg;

import com.google.common.primitives.Doubles;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collections;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;

public class Ал implements АЪ {
   Double y;
   BiFunction suggestionHandler;
   StringReader reader;
   boolean hasAdvancements;
   ю6 xRotation;
   Double dz;
   Double x;
   boolean hasNameNotEquals;
   boolean hasNameEquals;
   boolean typeInverse;
   boolean isLimited;
   UUID uuid;
   boolean includeNonPlayers;
   static SimpleCommandExceptionType INVALID_ENTITY_NAME_OR_UUID;
   String username;
   int limit;
   DynamicCommandExceptionType UNKNOWN_SELECTOR_TYPE;
   SimpleCommandExceptionType SELECTOR_NOT_ALLOWED;
   SimpleCommandExceptionType SELECTOR_TYPE_MISSING;
   SimpleCommandExceptionType EXPECTED_END_OF_OPTIONS;
   DynamicCommandExceptionType EXPECTED_VALUE_FOR_OPTION;
   static BiConsumer ARBITRARY;
   BiConsumer NEAREST;
   BiConsumer FURTHEST;
   BiConsumer RANDOM;
   static BiFunction SUGGEST_NONE;
   boolean hasGamemodeEquals;
   Double z;
   1Х type;
   int cursorStart;
   Double dx;
   ю6 yRotation;
   Double dy;
   еу level;
   ЯЫ distance = ЯЫ.UNBOUNDED;
   boolean currentWorldOnly;
   Predicate filter;
   BiConsumer sorter;
   boolean self;
   boolean checkPermission;
   boolean hasTeamEquals;
   boolean hasTeamNotEquals;
   boolean hasPermission;
   boolean isSorted;
   boolean hasGamemodeNotEquals;
   boolean hasScores;

   public void setY(double var1) {
      this.y = var1;
   }

   public CompletableFuture fillSuggestions(SuggestionsBuilder var1, Consumer var2) {
      return (CompletableFuture)this.suggestionHandler.apply(var1.createOffset(this.reader.getCursor()), var2);
   }

   public boolean hasAdvancements() {
      return this.hasAdvancements;
   }

   public void setXRotation(ю6 var1) {
      this.xRotation = var1;
   }

   public void setDz(double var1) {
      this.dz = var1;
   }

   private CompletableFuture suggestCommaOrEnd(SuggestionsBuilder var1, Consumer var2) {
      var1.suggest(String.valueOf(','));
      var1.suggest(String.valueOf(']'));
      return var1.buildFuture();
   }

   private CompletableFuture suggestOpenBracket(SuggestionsBuilder var1, Consumer var2) {
      var1.suggest(String.valueOf('['));
      return var1.buildFuture();
   }

   public void setX(double var1) {
      this.x = var1;
   }

   public void setHasNameNotEquals(boolean var1) {
      this.hasNameNotEquals = var1;
   }

   public boolean shouldInvertValue() {
      this.reader.skipWhitespace();
      if (this.reader.canRead() && this.reader.peek() == '!') {
         this.reader.skip();
         this.reader.skipWhitespace();
         return true;
      } else {
         return false;
      }
   }

   public void setHasNameEquals(boolean var1) {
      this.hasNameEquals = var1;
   }

   public void setSuggestionHandler(BiFunction var1) {
      this.suggestionHandler = var1;
   }

   public boolean isTypeLimitedInversely() {
      return this.typeInverse;
   }

   public StringReader getReader() {
      return this.reader;
   }

   private Predicate createRotationPredicate(ю6 var1, ToDoubleFunction var2) {
      double var3 = (double)УХ.wrapDegrees(var1.getMin() == null ? 0.0F : var1.getMin());
      double var5 = (double)УХ.wrapDegrees(var1.getMax() == null ? 359.0F : var1.getMax());
      return var5x -> {
         double var6 = УХ.wrapDegrees(var2.applyAsDouble(var5x));
         return var3 > var5 ? var6 >= var3 || var6 <= var5 : var6 >= var3 && var6 <= var5;
      };
   }

   public void setLimited(boolean var1) {
      this.isLimited = var1;
   }

   protected void parseSingleEntity() {
      if (this.reader.canRead()) {
         this.suggestionHandler = this::suggestName;
      }

      int var1 = this.reader.getCursor();
      String var2 = this.reader.readString();
      this.uuid = UUID.fromString(var2);
      this.includeNonPlayers = true;
      this.limit = 1;
   }

   public static void ППЧ() {
      INVALID_ENTITY_NAME_OR_UUID = new SimpleCommandExceptionType(new йа("argument.entity.invalid"));
      UNKNOWN_SELECTOR_TYPE = new DynamicCommandExceptionType(var0 -> new йа("argument.entity.selector.unknown", var0));
      SELECTOR_NOT_ALLOWED = new SimpleCommandExceptionType(new йа("argument.entity.selector.not_allowed"));
      SELECTOR_TYPE_MISSING = new SimpleCommandExceptionType(new йа("argument.entity.selector.missing"));
      EXPECTED_END_OF_OPTIONS = new SimpleCommandExceptionType(new йа("argument.entity.options.unterminated"));
      EXPECTED_VALUE_FOR_OPTION = new DynamicCommandExceptionType(var0 -> new йа("argument.entity.options.valueless", var0));
      ARBITRARY = (var0, var1) -> {
      };
      NEAREST = (var0, var1) -> var1.sort((var1x, var2) -> Doubles.compare(var1x.getDistanceSq(var0), var2.getDistanceSq(var0)));
      FURTHEST = (var0, var1) -> var1.sort((var1x, var2) -> Doubles.compare(var2.getDistanceSq(var0), var1x.getDistanceSq(var0)));
      RANDOM = (var0, var1) -> Collections.shuffle(var1);
      SUGGEST_NONE = (var0, var1) -> var0.buildFuture();
   }

   public void setHasGamemodeEquals(boolean var1) {
      this.hasGamemodeEquals = var1;
   }

   public void func_218114_a(1Х var1) {
      this.type = var1;
   }

   private CompletableFuture suggestName(SuggestionsBuilder var1, Consumer var2) {
      SuggestionsBuilder var3 = var1.createOffset(this.cursorStart);
      var2.accept(var3);
      return var1.add(var3).buildFuture();
   }

   public void setDx(double var1) {
      this.dx = var1;
   }

   private static void fillSelectorSuggestions(SuggestionsBuilder var0) {
      var0.suggest("@p", new йа("argument.entity.selector.nearestPlayer"));
      var0.suggest("@a", new йа("argument.entity.selector.allPlayers"));
      var0.suggest("@r", new йа("argument.entity.selector.randomPlayer"));
      var0.suggest("@s", new йа("argument.entity.selector.self"));
      var0.suggest("@e", new йа("argument.entity.selector.allEntities"));
   }

   public void setYRotation(ю6 var1) {
      this.yRotation = var1;
   }

   public void setDy(double var1) {
      this.dy = var1;
   }

   private CompletableFuture suggestOptionsOrEnd(SuggestionsBuilder var1, Consumer var2) {
      var1.suggest(String.valueOf(']'));
      8з.suggestOptions(this, var1);
      return var1.buildFuture();
   }

   public O必 build() {
      эл var1;
      if (this.dx == null && this.dy == null && this.dz == null) {
         if (this.distance.getMax() != null) {
            float var2 = (Float)this.distance.getMax();
            var1 = new эл((double)(-var2), (double)(-var2), (double)(-var2), (double)(var2 + 1.0F), (double)(var2 + 1.0F), (double)(var2 + 1.0F));
         } else {
            var1 = null;
         }
      } else {
         var1 = this.createAABB(this.dx == null ? 0.0 : this.dx, this.dy == null ? 0.0 : this.dy, this.dz == null ? 0.0 : this.dz);
      }

      Function var3;
      if (this.x == null && this.y == null && this.z == null) {
         var3 = var0 -> var0;
      } else {
         var3 = var1x -> new Ды(this.x == null ? var1x.x : this.x, this.y == null ? var1x.y : this.y, this.z == null ? var1x.z : this.z);
      }

      return new O必(
         this.limit,
         this.includeNonPlayers,
         this.currentWorldOnly,
         this.filter,
         this.distance,
         var3,
         var1,
         this.sorter,
         this.self,
         this.username,
         this.uuid,
         this.type,
         this.checkPermission
      );
   }

   public ю6 getYRotation() {
      return this.yRotation;
   }

   public Double getDz() {
      return this.dz;
   }

   public void setCurrentWorldOnly() {
      this.currentWorldOnly = true;
   }

   private эл createAABB(double var1, double var3, double var5) {
      boolean var7 = var1 < 0.0;
      boolean var8 = var3 < 0.0;
      boolean var9 = var5 < 0.0;
      double var10 = var7 ? var1 : 0.0;
      double var12 = var8 ? var3 : 0.0;
      double var14 = var9 ? var5 : 0.0;
      double var16 = (var7 ? 0.0 : var1) + 1.0;
      double var18 = (var8 ? 0.0 : var3) + 1.0;
      double var20 = (var9 ? 0.0 : var5) + 1.0;
      return new эл(var10, var12, var14, var16, var18, var20);
   }

   public boolean hasNameNotEquals() {
      return this.hasNameNotEquals;
   }

   public еу getLevel() {
      return this.level;
   }

   public void setHasAdvancements(boolean var1) {
      this.hasAdvancements = var1;
   }

   public boolean hasTeamEquals() {
      return this.hasTeamEquals;
   }

   public ЯЫ getDistance() {
      return this.distance;
   }

   public void setHasTeamNotEquals(boolean var1) {
      this.hasTeamNotEquals = var1;
   }

   public O必 parse() {
      this.cursorStart = this.reader.getCursor();
      this.suggestionHandler = this::suggestNameOrSelector;
      if (this.reader.canRead() && this.reader.peek() == '@') {
         if (!this.hasPermission) {
            throw SELECTOR_NOT_ALLOWED.createWithContext(this.reader);
         }

         this.reader.skip();
         this.parseSelector();
      } else {
         this.parseSingleEntity();
      }

      this.updateFilter();
      return this.build();
   }

   protected void parseArguments() {
      this.suggestionHandler = this::suggestOptions;
      this.reader.skipWhitespace();

      while (this.reader.canRead() && this.reader.peek() != ']') {
         this.reader.skipWhitespace();
         int var1 = this.reader.getCursor();
         String var2 = this.reader.readString();
         АЪ var3 = 8з.get(this, var2, var1);
         this.reader.skipWhitespace();
         if (!this.reader.canRead() || this.reader.peek() != '=') {
            this.reader.setCursor(var1);
            throw EXPECTED_VALUE_FOR_OPTION.createWithContext(this.reader, var2);
         }

         this.reader.skip();
         this.reader.skipWhitespace();
         this.suggestionHandler = SUGGEST_NONE;
         var3.handle(this);
         this.reader.skipWhitespace();
         this.suggestionHandler = this::suggestCommaOrEnd;
         if (this.reader.canRead()) {
            if (this.reader.peek() != ',') {
               if (this.reader.peek() != ']') {
                  throw EXPECTED_END_OF_OPTIONS.createWithContext(this.reader);
               }
               break;
            }

            this.reader.skip();
            this.suggestionHandler = this::suggestOptions;
         }
      }

      if (this.reader.canRead()) {
         this.reader.skip();
         this.suggestionHandler = SUGGEST_NONE;
      } else {
         throw EXPECTED_END_OF_OPTIONS.createWithContext(this.reader);
      }
   }

   public Double getX() {
      return this.x;
   }

   public boolean isSorted() {
      return this.isSorted;
   }

   public void setIncludeNonPlayers(boolean var1) {
      this.includeNonPlayers = var1;
   }

   public Double getZ() {
      return this.z;
   }

   public void setHasGamemodeNotEquals(boolean var1) {
      this.hasGamemodeNotEquals = var1;
   }

   public boolean hasGamemodeNotEquals() {
      return this.hasGamemodeNotEquals;
   }

   private CompletableFuture suggestNameOrSelector(SuggestionsBuilder var1, Consumer var2) {
      var2.accept(var1);
      if (this.hasPermission) {
         fillSelectorSuggestions(var1);
      }

      return var1.buildFuture();
   }

   public Double getDy() {
      return this.dy;
   }

   public Double getY() {
      return this.y;
   }

   public boolean isCurrentEntity() {
      return this.self;
   }

   public void addFilter(Predicate var1) {
      this.filter = this.filter.and(var1);
   }

   public Double getDx() {
      return this.dx;
   }

   private void updateFilter() {
      if (this.xRotation != ю6.UNBOUNDED) {
         this.filter = this.filter.and(this.createRotationPredicate(this.xRotation, var0 -> (double)var0.rotationPitch));
      }

      if (this.yRotation != ю6.UNBOUNDED) {
         this.filter = this.filter.and(this.createRotationPredicate(this.yRotation, var0 -> (double)var0.rotationYaw));
      }

      if (!this.level.isUnbounded()) {
         this.filter = this.filter.and(var1 -> !(var1 instanceof ГЕ) ? false : this.level.test(((ГЕ)var1).experienceLevel));
      }
   }

   public void setHasTeamEquals(boolean var1) {
      this.hasTeamEquals = var1;
   }

   public Ал(StringReader var1, boolean var2) {
      this.level = еу.UNBOUNDED;
      this.xRotation = ю6.UNBOUNDED;
      this.yRotation = ю6.UNBOUNDED;
      this.filter = var0 -> true;
      this.sorter = ARBITRARY;
      this.suggestionHandler = SUGGEST_NONE;
      this.reader = var1;
      this.hasPermission = var2;
   }

   public void setSorted(boolean var1) {
      this.isSorted = var1;
   }

   public boolean isLimited() {
      return this.isLimited;
   }

   private CompletableFuture suggestSelector(SuggestionsBuilder var1, Consumer var2) {
      SuggestionsBuilder var3 = var1.createOffset(var1.getStart() - 1);
      fillSelectorSuggestions(var3);
      var1.add(var3);
      return var1.buildFuture();
   }

   private CompletableFuture suggestOptions(SuggestionsBuilder var1, Consumer var2) {
      8з.suggestOptions(this, var1);
      return var1.buildFuture();
   }

   public void setHasScores(boolean var1) {
      this.hasScores = var1;
   }

   public void setSorter(BiConsumer var1) {
      this.sorter = var1;
   }

   public boolean isTypeLimited() {
      return this.type != null;
   }

   public boolean hasGamemodeEquals() {
      return this.hasGamemodeEquals;
   }

   public void setLimit(int var1) {
      this.limit = var1;
   }

   public void setTypeLimitedInversely() {
      this.typeInverse = true;
   }

   public boolean hasNameEquals() {
      return this.hasNameEquals;
   }

   protected void parseSelector() {
      this.checkPermission = true;
      this.suggestionHandler = this::suggestSelector;
      if (!this.reader.canRead()) {
         throw SELECTOR_TYPE_MISSING.createWithContext(this.reader);
      } else {
         int var1 = this.reader.getCursor();
         char var2 = this.reader.read();
         if (var2 == 'p') {
            this.limit = 1;
            this.includeNonPlayers = false;
            this.sorter = NEAREST;
            this.func_218114_a(1Х.PLAYER);
         } else if (var2 == 'a') {
            this.limit = Integer.MAX_VALUE;
            this.includeNonPlayers = false;
            this.sorter = ARBITRARY;
            this.func_218114_a(1Х.PLAYER);
         } else if (var2 == 'r') {
            this.limit = 1;
            this.includeNonPlayers = false;
            this.sorter = RANDOM;
            this.func_218114_a(1Х.PLAYER);
         } else if (var2 == 's') {
            this.limit = 1;
            this.includeNonPlayers = true;
            this.self = true;
         } else {
            if (var2 != 'e') {
               this.reader.setCursor(var1);
               throw UNKNOWN_SELECTOR_TYPE.createWithContext(this.reader, "@" + var2);
            }

            this.limit = Integer.MAX_VALUE;
            this.includeNonPlayers = true;
            this.sorter = ARBITRARY;
            this.filter = ЪЮ::isAlive;
         }

         this.suggestionHandler = this::suggestOpenBracket;
         if (this.reader.canRead() && this.reader.peek() == '[') {
            this.reader.skip();
            this.suggestionHandler = this::suggestOptionsOrEnd;
            this.parseArguments();
         }
      }
   }

   public void setDistance(ЯЫ var1) {
      this.distance = var1;
   }

   public boolean hasScores() {
      return this.hasScores;
   }

   public ю6 getXRotation() {
      return this.xRotation;
   }

   public Ал(StringReader var1) {
      this(var1, true);
   }

   public boolean func_218115_f() {
      this.reader.skipWhitespace();
      if (this.reader.canRead() && this.reader.peek() == '#') {
         this.reader.skip();
         this.reader.skipWhitespace();
         return true;
      } else {
         return false;
      }
   }

   public void setLevel(еу var1) {
      this.level = var1;
   }

   public void setZ(double var1) {
      this.z = var1;
   }
}
