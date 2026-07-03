package sg;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ДК implements Predicate {
   List entries = Lists.newArrayList();
   С8 schedule;

   public ДК(С8 var1) {
      this.schedule = var1;
   }

   public ДК add(int var1, 必б var2) {
      this.entries.add(new кЩ(var1, var2));
      return this;
   }

   public С8 build() {
      this.entries.stream().map(кЩ::getActivity).collect(Collectors.toSet()).forEach(this.schedule::createDutiesFor);
      this.entries.forEach(var1 -> {
         必б var2 = var1.getActivity();
         this.schedule.getAllDutiesExcept(var2).forEach(var1x -> var1x.addDutyTime(var1.getDuration(), 0.0F));
         this.schedule.getDutiesFor(var2).addDutyTime(var1.getDuration(), 1.0F);
      });
      return this.schedule;
   }
}
