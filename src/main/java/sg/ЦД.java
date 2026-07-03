package sg;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.Predicate;
import org.apache.commons.lang3.tuple.Pair;

public class ЦД implements Ш必, УI {
   Map bitSetCache = new Object2ObjectOpenCustomHashMap(诶У.identityHashStrategy());
   List selectors;
   boolean ambientOcclusion;
   boolean gui3D;
   Фн particleTexture;
   кУ cameraTransforms;
   boolean isSideLit;
   бм overrides;

   @Override
   public List getQuads(йщ var1, 弟l var2, Random var3) {
      if (var1 == null) {
         return Collections.emptyList();
      } else {
         BitSet var4 = (BitSet)this.bitSetCache.get(var1);
         if (var4 == null) {
            var4 = new BitSet();

            for (int var5 = 0; var5 < this.selectors.size(); var5++) {
               Pair var6 = (Pair)this.selectors.get(var5);
               if (((Predicate)var6.getLeft()).test(var1)) {
                  var4.set(var5);
               }
            }

            this.bitSetCache.put(var1, var4);
         }

         ArrayList var9 = Lists.newArrayList();
         long var10 = var3.nextLong();

         for (int var8 = 0; var8 < var4.length(); var8++) {
            if (var4.get(var8)) {
               var9.addAll(((УI)((Pair)this.selectors.get(var8)).getRight()).getQuads(var1, var2, new Random(var10)));
            }
         }

         return var9;
      }
   }

   @Override
   public boolean isAmbientOcclusion() {
      return this.ambientOcclusion;
   }

   @Override
   public boolean isBuiltInRenderer() {
      return false;
   }

   @Override
   public boolean isGui3d() {
      return this.gui3D;
   }

   @Override
   public Фн getParticleTexture() {
      return this.particleTexture;
   }

   @Override
   public кУ getItemCameraTransforms() {
      return this.cameraTransforms;
   }

   public ЦД(List var1) {
      this.selectors = var1;
      УI var2 = (УI)((Pair)var1.iterator().next()).getRight();
      this.ambientOcclusion = var2.isAmbientOcclusion();
      this.gui3D = var2.isGui3d();
      this.isSideLit = var2.isSideLit();
      this.particleTexture = var2.getParticleTexture();
      this.cameraTransforms = var2.getItemCameraTransforms();
      this.overrides = var2.getOverrides();
   }

   @Override
   public boolean isSideLit() {
      return this.isSideLit;
   }

   @Override
   public бм getOverrides() {
      return this.overrides;
   }
}
