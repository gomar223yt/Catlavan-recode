package sg;

import com.google.common.collect.Sets;
import java.util.Set;

class 弟ч implements уу {
   Set activeSoundSources = Sets.newIdentityHashSet();
   int maxSoundSources;

   @Override
   public void unload() {
      this.activeSoundSources.forEach(ЮО::close);
      this.activeSoundSources.clear();
   }

   @Override
   public boolean freeSource(ЮО var1) {
      if (!this.activeSoundSources.remove(var1)) {
         return false;
      } else {
         var1.close();
         return true;
      }
   }

   public 弟ч(int var1) {
      this.maxSoundSources = var1;
   }

   @Override
   public int getActiveSoundSourceCount() {
      return this.activeSoundSources.size();
   }

   @Override
   public int getMaxSoundSources() {
      return this.maxSoundSources;
   }

   @Override
   public ЮО getSource() {
      if (this.activeSoundSources.size() >= this.maxSoundSources) {
         Йа.LOGGER.warn("Maximum sound pool size {} reached", this.maxSoundSources);
         return null;
      } else {
         ЮО var1 = ЮО.allocateNewSource();
         if (var1 != null) {
            this.activeSoundSources.add(var1);
         }

         return var1;
      }
   }
}
