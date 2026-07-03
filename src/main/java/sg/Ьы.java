package sg;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.function.Function;

public class Ьы implements Function {
   boolean isReplaceable;
   Set blacklist;
   int ySpread;
   boolean requiresWater;
   Set whitelist = ImmutableSet.of();
   я9 stateProvider;
   7Ц blockPlacer;
   int tryCount;
   int xSpread;
   int zSpread;
   boolean field_227312_j_;

   public Ьы replaceable() {
      this.isReplaceable = true;
      return this;
   }

   public Ьы blacklist(Set var1) {
      this.blacklist = var1;
      return this;
   }

   public Ьы ySpread(int var1) {
      this.ySpread = var1;
      return this;
   }

   public Ьы requiresWater() {
      this.requiresWater = true;
      return this;
   }

   public Ьы whitelist(Set var1) {
      this.whitelist = var1;
      return this;
   }

   public Й诶 build() {
      return new Й诶(
         this.stateProvider,
         this.blockPlacer,
         this.whitelist,
         this.blacklist,
         this.tryCount,
         this.xSpread,
         this.ySpread,
         this.zSpread,
         this.isReplaceable,
         this.field_227312_j_,
         this.requiresWater
      );
   }

   public Ьы func_227317_b_() {
      this.field_227312_j_ = false;
      return this;
   }

   public Ьы xSpread(int var1) {
      this.xSpread = var1;
      return this;
   }

   public Ьы tries(int var1) {
      this.tryCount = var1;
      return this;
   }

   public Ьы(я9 var1, 7Ц var2) {
      this.blacklist = ImmutableSet.of();
      this.tryCount = 64;
      this.xSpread = 7;
      this.ySpread = 3;
      this.zSpread = 7;
      this.field_227312_j_ = true;
      this.requiresWater = false;
      this.stateProvider = var1;
      this.blockPlacer = var2;
   }

   public Ьы zSpread(int var1) {
      this.zSpread = var1;
      return this;
   }
}
