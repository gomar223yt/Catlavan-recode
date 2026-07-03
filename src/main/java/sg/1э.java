package sg;

import com.google.gson.JsonDeserializer;
import java.util.List;

public class 1э implements JsonDeserializer {
   String subtitle;
   boolean replaceExisting;
   List sounds;

   public String getSubtitle() {
      return this.subtitle;
   }

   public boolean canReplaceExisting() {
      return this.replaceExisting;
   }

   public List getSounds() {
      return this.sounds;
   }

   public _э/* $VF was: 1э*/(List var1, boolean var2, String var3) {
      this.sounds = var1;
      this.replaceExisting = var2;
      this.subtitle = var3;
   }
}
