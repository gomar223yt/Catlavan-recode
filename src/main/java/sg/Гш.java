package sg;

import com.google.common.base.Suppliers;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Гш implements Supplier {
   String name;
   Set blockStates;
   int maxFreeTickets;
   Predicate predicate;
   int validRange;
   static Map POIT_BY_BLOCKSTATE;
   static Supplier WORKSTATIONS;
   Predicate ANY_VILLAGER_WORKSTATION;
   Predicate MATCH_ANY;
   Set BED_HEADS;
   Гш UNEMPLOYED;
   Гш ARMORER;
   Гш BUTCHER;
   Гш CARTOGRAPHER;
   Гш CLERIC;
   Гш FARMER;
   Гш FISHERMAN;
   Гш FLETCHER;
   Гш LEATHERWORKER;
   Гш LIBRARIAN;
   Гш MASON;
   Гш NITWIT;
   Гш SHEPHERD;
   Гш TOOLSMITH;
   Гш WEAPONSMITH;
   Гш HOME;
   Гш MEETING;
   Гш BEEHIVE;
   Гш BEE_NEST;
   Гш NETHER_PORTAL;
   Гш LODESTONE;
   Set BLOCKS_OF_INTEREST;

   private Гш(String var1, Set var2, int var3, Predicate var4, int var5) {
      this.name = var1;
      this.blockStates = ImmutableSet.copyOf(var2);
      this.maxFreeTickets = var3;
      this.predicate = var4;
      this.validRange = var5;
   }

   private Гш(String var1, Set var2, int var3, int var4) {
      this.name = var1;
      this.blockStates = ImmutableSet.copyOf(var2);
      this.maxFreeTickets = var3;
      this.predicate = var1x -> var1x == this;
      this.validRange = var4;
   }

   private static Set getAllStates(Лм var0) {
      return ImmutableSet.copyOf(var0.getStateContainer().getValidStates());
   }

   private static Гш register(String var0, Set var1, int var2, Predicate var3, int var4) {
      return registerBlockStates((Гш)2У.register(2У.POINT_OF_INTEREST_TYPE, new до(var0), new Гш(var0, var1, var2, var3, var4)));
   }

   private static Гш register(String var0, Set var1, int var2, int var3) {
      return registerBlockStates((Гш)2У.register(2У.POINT_OF_INTEREST_TYPE, new до(var0), new Гш(var0, var1, var2, var3)));
   }

   public Predicate getPredicate() {
      return this.predicate;
   }

   public static Optional forState(йщ var0) {
      return Optional.ofNullable((Гш)POIT_BY_BLOCKSTATE.get(var0));
   }

   public int getMaxFreeTickets() {
      return this.maxFreeTickets;
   }

   @Override
   public String toString() {
      return this.name;
   }

   public static void еБ() {
      WORKSTATIONS = Suppliers.memoize(() -> 2У.VILLAGER_PROFESSION.stream().map(СХ::getPointOfInterest).collect(Collectors.toSet()));
      ANY_VILLAGER_WORKSTATION = var0 -> ((Set)WORKSTATIONS.get()).contains(var0);
      MATCH_ANY = var0 -> true;
      BED_HEADS = ImmutableList.of(
            Рщ.RED_BED,
            Рщ.BLACK_BED,
            Рщ.BLUE_BED,
            Рщ.BROWN_BED,
            Рщ.CYAN_BED,
            Рщ.GRAY_BED,
            Рщ.GREEN_BED,
            Рщ.LIGHT_BLUE_BED,
            Рщ.LIGHT_GRAY_BED,
            Рщ.LIME_BED,
            Рщ.MAGENTA_BED,
            Рщ.ORANGE_BED,
            new Лм[]{Рщ.PINK_BED, Рщ.PURPLE_BED, Рщ.WHITE_BED, Рщ.YELLOW_BED}
         )
         .stream()
         .flatMap(var0 -> var0.getStateContainer().getValidStates().stream())
         .filter(var0 -> var0.get(КI.PART) == РИ.HEAD)
         .collect(ImmutableSet.toImmutableSet());
      POIT_BY_BLOCKSTATE = Maps.newHashMap();
      UNEMPLOYED = register("unemployed", ImmutableSet.of(), 1, ANY_VILLAGER_WORKSTATION, 1);
      ARMORER = register("armorer", getAllStates(Рщ.BLAST_FURNACE), 1, 1);
      BUTCHER = register("butcher", getAllStates(Рщ.SMOKER), 1, 1);
      CARTOGRAPHER = register("cartographer", getAllStates(Рщ.CARTOGRAPHY_TABLE), 1, 1);
      CLERIC = register("cleric", getAllStates(Рщ.BREWING_STAND), 1, 1);
      FARMER = register("farmer", getAllStates(Рщ.COMPOSTER), 1, 1);
      FISHERMAN = register("fisherman", getAllStates(Рщ.BARREL), 1, 1);
      FLETCHER = register("fletcher", getAllStates(Рщ.FLETCHING_TABLE), 1, 1);
      LEATHERWORKER = register("leatherworker", getAllStates(Рщ.CAULDRON), 1, 1);
      LIBRARIAN = register("librarian", getAllStates(Рщ.LECTERN), 1, 1);
      MASON = register("mason", getAllStates(Рщ.STONECUTTER), 1, 1);
      NITWIT = register("nitwit", ImmutableSet.of(), 1, 1);
      SHEPHERD = register("shepherd", getAllStates(Рщ.LOOM), 1, 1);
      TOOLSMITH = register("toolsmith", getAllStates(Рщ.SMITHING_TABLE), 1, 1);
      WEAPONSMITH = register("weaponsmith", getAllStates(Рщ.GRINDSTONE), 1, 1);
      HOME = register("home", BED_HEADS, 1, 1);
      MEETING = register("meeting", getAllStates(Рщ.BELL), 32, 6);
      BEEHIVE = register("beehive", getAllStates(Рщ.BEEHIVE), 0, 1);
      BEE_NEST = register("bee_nest", getAllStates(Рщ.BEE_NEST), 0, 1);
      NETHER_PORTAL = register("nether_portal", getAllStates(Рщ.NETHER_PORTAL), 0, 1);
      LODESTONE = register("lodestone", getAllStates(Рщ.LODESTONE), 0, 1);
      BLOCKS_OF_INTEREST = new ObjectOpenHashSet(POIT_BY_BLOCKSTATE.keySet());
   }

   public int getValidRange() {
      return this.validRange;
   }

   private static Гш registerBlockStates(Гш var0) {
      var0.blockStates.forEach(var1 -> {
         Гш var2 = POIT_BY_BLOCKSTATE.put(var1, var0);
         if (var2 != null) {
            throw (IllegalStateException)诶У.pauseDevMode(new IllegalStateException(String.format("%s is defined in too many tags", var1)));
         }
      });
      return var0;
   }
}
