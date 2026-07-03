package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import java.util.function.Function;

public class 09 implements Function {
   8Й field_244088_a;

   public static void ы6() {
      field_244088_a = ЪЩ.func_244094_a(
         new 8Й(
            new до("pillager_outpost/base_plates"), new до("empty"), ImmutableList.of(Pair.of(уО.func_242849_a("pillager_outpost/base_plate"), 1)), _诶.RIGID
         )
      );
      ЪЩ.func_244094_a(
         new 8Й(
            new до("pillager_outpost/towers"),
            new до("empty"),
            ImmutableList.of(
               Pair.of(
                  уО.func_242853_a(
                     ImmutableList.of(
                        уО.func_242849_a("pillager_outpost/watchtower"), уО.func_242851_a("pillager_outpost/watchtower_overgrown", и弟.field_244118_r)
                     )
                  ),
                  1
               )
            ),
            _诶.RIGID
         )
      );
      ЪЩ.func_244094_a(
         new 8Й(
            new до("pillager_outpost/feature_plates"),
            new до("empty"),
            ImmutableList.of(Pair.of(уО.func_242849_a("pillager_outpost/feature_plate"), 1)),
            _诶.TERRAIN_MATCHING
         )
      );
      ЪЩ.func_244094_a(
         new 8Й(
            new до("pillager_outpost/features"),
            new до("empty"),
            ImmutableList.of(
               Pair.of(уО.func_242849_a("pillager_outpost/feature_cage1"), 1),
               Pair.of(уО.func_242849_a("pillager_outpost/feature_cage2"), 1),
               Pair.of(уО.func_242849_a("pillager_outpost/feature_logs"), 1),
               Pair.of(уО.func_242849_a("pillager_outpost/feature_tent1"), 1),
               Pair.of(уО.func_242849_a("pillager_outpost/feature_tent2"), 1),
               Pair.of(уО.func_242849_a("pillager_outpost/feature_targets"), 1),
               Pair.of(уО.func_242864_g(), 6)
            ),
            _诶.RIGID
         )
      );
   }

   public static void func_244089_a() {
   }
}
