package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum _诶 implements Constable, Comparable, НO {
   _诶[] $VALUES;
   String name;
   ImmutableList structureProcessors;
   static Map BEHAVIOURS;
   _诶 TERRAIN_MATCHING;
   _诶 RIGID;
   Codec field_236858_c_;

   private _诶(String var3, ImmutableList var4) {
      this.name = var3;
      this.structureProcessors = var4;
   }

   public String getName() {
      return this.name;
   }

   public static _诶 getBehaviour(String var0) {
      return (_诶)BEHAVIOURS.get(var0);
   }

   public ImmutableList getStructureProcessors() {
      return this.structureProcessors;
   }

   @Override
   public String getString() {
      return this.name;
   }

   public static void Ын() {
      TERRAIN_MATCHING = new _诶("terrain_matching", ImmutableList.of(new д2(必Ч$西.WORLD_SURFACE_WG, -1)));
      RIGID = new _诶("rigid", ImmutableList.of());
      $VALUES = $values();
      field_236858_c_ = НO.createEnumCodec(_诶::values, _诶::getBehaviour);
      BEHAVIOURS = Arrays.stream(values()).collect(Collectors.toMap(_诶::getName, var0 -> (_诶)var0));
   }
}
