package sg;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntComparators;
import it.unimi.dsi.fastutil.ints.IntList;
import java.util.Arrays;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public final class Чш implements Predicate {
   Ш1[] acceptedItems;
   Чш EMPTY;
   мЕ[] matchingStacks;
   IntList matchingStacksPacked;

   private static Чш fromItemListStream(Stream var0) {
      Чш var1 = new Чш(var0);
      return var1.acceptedItems.length == 0 ? EMPTY : var1;
   }

   public static Чш fromStacks(Stream var0) {
      return fromItemListStream(var0.filter(var0x -> !var0x.isEmpty()).map(var0x -> new п4(var0x)));
   }

   private void determineMatchingStacks() {
      if (this.matchingStacks == null) {
         this.matchingStacks = Arrays.stream(this.acceptedItems).flatMap(var0 -> var0.getStacks().stream()).distinct().toArray(мЕ[]::new);
      }
   }

   public boolean test(мЕ var1) {
      if (var1 == null) {
         return false;
      } else {
         this.determineMatchingStacks();
         if (this.matchingStacks.length == 0) {
            return var1.isEmpty();
         } else {
            for (мЕ var5 : this.matchingStacks) {
               if (var5.getItem() == var1.getItem()) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   public JsonElement serialize() {
      if (this.acceptedItems.length == 1) {
         return this.acceptedItems[0].serialize();
      } else {
         JsonArray var1 = new JsonArray();

         for (Ш1 var5 : this.acceptedItems) {
            var1.add(var5.serialize());
         }

         return var1;
      }
   }

   public static Чш fromStacks(мЕ... var0) {
      return fromStacks(Arrays.stream(var0));
   }

   public static Чш fromTag(еъ var0) {
      return fromItemListStream(Stream.of(new 1л(var0)));
   }

   private static Ш1 deserializeItemList(JsonObject var0) {
      if (var0.has("item") && var0.has("tag")) {
         throw new JsonParseException("An ingredient entry is either a tag or an item, not both");
      } else if (var0.has("item")) {
         до var3 = new до(必Ь.getString(var0, "item"));
         ф9 var4 = (ф9)2У.ITEM.getOptional(var3).orElseThrow(() -> new JsonSyntaxException("Unknown item '" + var3 + "'"));
         return new п4(new мЕ(var4));
      } else if (var0.has("tag")) {
         до var1 = new до(必Ь.getString(var0, "tag"));
         еъ var2 = зж.getManager().getItemTags().get(var1);
         if (var2 == null) {
            throw new JsonSyntaxException("Unknown item tag '" + var1 + "'");
         } else {
            return new 1л(var2);
         }
      } else {
         throw new JsonParseException("An ingredient entry needs either a tag or an item");
      }
   }

   public static Чш read(6д var0) {
      int var1 = var0.readVarInt();
      return fromItemListStream(Stream.<п4>generate(() -> new п4(var0.readItemStack())).limit((long)var1));
   }

   private Чш(Stream var1) {
      this.acceptedItems = var1.toArray(Ш1[]::new);
   }

   public мЕ[] getMatchingStacks() {
      this.determineMatchingStacks();
      return this.matchingStacks;
   }

   public IntList getValidItemStacksPacked() {
      if (this.matchingStacksPacked == null) {
         this.determineMatchingStacks();
         this.matchingStacksPacked = new IntArrayList(this.matchingStacks.length);

         for (мЕ var4 : this.matchingStacks) {
            this.matchingStacksPacked.add(Ж7.pack(var4));
         }

         this.matchingStacksPacked.sort(IntComparators.NATURAL_COMPARATOR);
      }

      return this.matchingStacksPacked;
   }

   public boolean hasNoMatchingItems() {
      return this.acceptedItems.length == 0
         && (this.matchingStacks == null || this.matchingStacks.length == 0)
         && (this.matchingStacksPacked == null || this.matchingStacksPacked.isEmpty());
   }

   public static Чш deserialize(JsonElement var0) {
      if (var0 == null || var0.isJsonNull()) {
         throw new JsonSyntaxException("Item cannot be null");
      } else if (var0.isJsonObject()) {
         return fromItemListStream(Stream.of(deserializeItemList(var0.getAsJsonObject())));
      } else if (var0.isJsonArray()) {
         JsonArray var1 = var0.getAsJsonArray();
         if (var1.size() == 0) {
            throw new JsonSyntaxException("Item array cannot be empty, at least one item must be defined");
         } else {
            return fromItemListStream(
               StreamSupport.<JsonElement>stream(var1.spliterator(), false).map(var0x -> deserializeItemList(必Ь.getJsonObject(var0x, "item")))
            );
         }
      } else {
         throw new JsonSyntaxException("Expected item to be object or array of objects");
      }
   }

   public void write(6д var1) {
      this.determineMatchingStacks();
      var1.writeVarInt(this.matchingStacks.length);

      for (int var2 = 0; var2 < this.matchingStacks.length; var2++) {
         var1.writeItemStack(this.matchingStacks[var2]);
      }
   }

   public static void ДЧ() {
      EMPTY = new Чш(Stream.empty());
   }

   public static Чш fromItems(Ж弟... var0) {
      return fromStacks(Arrays.stream(var0).map(мЕ::new));
   }
}
