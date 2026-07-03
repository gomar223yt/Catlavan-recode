package sg;

import java.util.function.Predicate;

public class ОЩ implements Predicate, щй, _Ъ {
   до catType;
   эя location;
   Ь弟 equipment;
   String team;
   иЩ target;
   ды type = ды.ANY;
   щ4 distance = щ4.ANY;
   О西 effects;
   дО nbt;
   ФЮ flags;
   Цг player;
   Чы fishing;
   иЩ mount;

   public ОЩ catTypeOrNull(до var1) {
      this.catType = var1;
      return this;
   }

   public ОЩ location(эя var1) {
      this.location = var1;
      return this;
   }

   public ОЩ equipment(Ь弟 var1) {
      this.equipment = var1;
      return this;
   }

   public ОЩ team(String var1) {
      this.team = var1;
      return this;
   }

   public ОЩ target(иЩ var1) {
      this.target = var1;
      return this;
   }

   public ОЩ() {
      this.location = эя.ANY;
      this.effects = О西.ANY;
      this.nbt = дО.ANY;
      this.flags = ФЮ.ALWAYS_TRUE;
      this.equipment = Ь弟.ANY;
      this.player = Цг.ANY;
      this.fishing = Чы.field_234635_a_;
      this.mount = иЩ.ANY;
      this.target = иЩ.ANY;
   }

   public ОЩ nbt(дО var1) {
      this.nbt = var1;
      return this;
   }

   public ОЩ mount(иЩ var1) {
      this.mount = var1;
      return this;
   }

   public ОЩ type(ды var1) {
      this.type = var1;
      return this;
   }

   public static ОЩ create() {
      return new ОЩ();
   }

   public ОЩ effects(О西 var1) {
      this.effects = var1;
      return this;
   }

   public ОЩ player(Цг var1) {
      this.player = var1;
      return this;
   }

   public ОЩ distance(щ4 var1) {
      this.distance = var1;
      return this;
   }

   public ОЩ catType(до var1) {
      this.catType = var1;
      return this;
   }

   public ОЩ type(еъ var1) {
      this.type = ды.fromTag(var1);
      return this;
   }

   public ОЩ flags(ФЮ var1) {
      this.flags = var1;
      return this;
   }

   public ОЩ type(1Х var1) {
      this.type = ды.fromType(var1);
      return this;
   }

   public ОЩ fishing(Чы var1) {
      this.fishing = var1;
      return this;
   }

   public иЩ build() {
      return new иЩ(
         this.type,
         this.distance,
         this.location,
         this.effects,
         this.nbt,
         this.flags,
         this.equipment,
         this.player,
         this.fishing,
         this.mount,
         this.target,
         this.team,
         this.catType
      );
   }
}
