package sg;

import com.google.common.collect.ImmutableSet;
import java.util.function.Supplier;

public class СХ implements Supplier {
   СХ NONE;
   СХ ARMORER;
   СХ BUTCHER;
   СХ CARTOGRAPHER;
   СХ CLERIC;
   СХ FARMER;
   СХ FISHERMAN;
   СХ FLETCHER;
   СХ LEATHERWORKER;
   СХ LIBRARIAN;
   СХ MASON;
   СХ NITWIT;
   СХ SHEPHERD;
   СХ TOOLSMITH;
   СХ WEAPONSMITH;
   бВ sound;
   ImmutableSet relatedWorldBlocks;
   String name;
   Гш pointOfInterest;
   ImmutableSet specificItems;

   public static void мзю() {
      NONE = register("none", Гш.UNEMPLOYED, (бВ)null);
      ARMORER = register("armorer", Гш.ARMORER, фы.ENTITY_VILLAGER_WORK_ARMORER);
      BUTCHER = register("butcher", Гш.BUTCHER, фы.ENTITY_VILLAGER_WORK_BUTCHER);
      CARTOGRAPHER = register("cartographer", Гш.CARTOGRAPHER, фы.ENTITY_VILLAGER_WORK_CARTOGRAPHER);
      CLERIC = register("cleric", Гш.CLERIC, фы.ENTITY_VILLAGER_WORK_CLERIC);
      FARMER = register(
         "farmer",
         Гш.FARMER,
         ImmutableSet.of(оТ.WHEAT, оТ.WHEAT_SEEDS, оТ.BEETROOT_SEEDS, оТ.BONE_MEAL),
         ImmutableSet.of(Рщ.FARMLAND),
         фы.ENTITY_VILLAGER_WORK_FARMER
      );
      FISHERMAN = register("fisherman", Гш.FISHERMAN, фы.ENTITY_VILLAGER_WORK_FISHERMAN);
      FLETCHER = register("fletcher", Гш.FLETCHER, фы.ENTITY_VILLAGER_WORK_FLETCHER);
      LEATHERWORKER = register("leatherworker", Гш.LEATHERWORKER, фы.ENTITY_VILLAGER_WORK_LEATHERWORKER);
      LIBRARIAN = register("librarian", Гш.LIBRARIAN, фы.ENTITY_VILLAGER_WORK_LIBRARIAN);
      MASON = register("mason", Гш.MASON, фы.ENTITY_VILLAGER_WORK_MASON);
      NITWIT = register("nitwit", Гш.NITWIT, (бВ)null);
      SHEPHERD = register("shepherd", Гш.SHEPHERD, фы.ENTITY_VILLAGER_WORK_SHEPHERD);
      TOOLSMITH = register("toolsmith", Гш.TOOLSMITH, фы.ENTITY_VILLAGER_WORK_TOOLSMITH);
      WEAPONSMITH = register("weaponsmith", Гш.WEAPONSMITH, фы.ENTITY_VILLAGER_WORK_WEAPONSMITH);
   }

   static СХ register(String var0, Гш var1, ImmutableSet var2, ImmutableSet var3, бВ var4) {
      return (СХ)2У.register(2У.VILLAGER_PROFESSION, new до(var0), new СХ(var0, var1, var2, var3, var4));
   }

   public бВ getSound() {
      return this.sound;
   }

   public ImmutableSet getRelatedWorldBlocks() {
      return this.relatedWorldBlocks;
   }

   private СХ(String var1, Гш var2, ImmutableSet var3, ImmutableSet var4, бВ var5) {
      this.name = var1;
      this.pointOfInterest = var2;
      this.specificItems = var3;
      this.relatedWorldBlocks = var4;
      this.sound = var5;
   }

   public ImmutableSet getSpecificItems() {
      return this.specificItems;
   }

   static СХ register(String var0, Гш var1, бВ var2) {
      return register(var0, var1, ImmutableSet.of(), ImmutableSet.of(), var2);
   }

   @Override
   public String toString() {
      return this.name;
   }

   public Гш getPointOfInterest() {
      return this.pointOfInterest;
   }
}
