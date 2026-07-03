package sg;

import com.google.common.collect.Maps;
import java.lang.constant.Constable;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class 9П$Л implements Constable, Comparable {
   List field_237155_a_;
   Map field_237156_b_ = Maps.newHashMap();

   public List func_237157_a_() {
      return this.field_237155_a_;
   }

   public List func_237158_a_(Лм var1) {
      return this.field_237156_b_
         .computeIfAbsent(var1, var1x -> this.field_237155_a_.stream().filter(var1xx -> var1xx.state.isIn(var1x)).collect(Collectors.toList()));
   }

   private _П$Л/* $VF was: 9П$Л*/(List var1) {
      this.field_237155_a_ = var1;
   }
}
