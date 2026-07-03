package sg;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import org.apache.commons.lang3.StringUtils;

public class въ extends 2Ъ implements Ж弟 {
   public въ(Лм var1, Лм var2, ф9$西 var3) {
      super(var1, var2, var3);
   }

   @Override
   public щЖ getDisplayName(мЕ var1) {
      if (var1.getItem() == оТ.PLAYER_HEAD && var1.hasTag()) {
         String var2 = null;
         ЛЛ var3 = var1.getTag();
         if (var3.contains("SkullOwner", 8)) {
            var2 = var3.getString("SkullOwner");
         } else if (var3.contains("SkullOwner", 10)) {
            ЛЛ var4 = var3.getCompound("SkullOwner");
            if (var4.contains("Name", 8)) {
               var2 = var4.getString("Name");
            }
         }

         if (var2 != null) {
            return new йа(this.getTranslationKey() + ".named", var2);
         }
      }

      return super.getDisplayName(var1);
   }

   @Override
   public boolean updateItemStackNBT(ЛЛ var1) {
      super.updateItemStackNBT(var1);
      if (var1.contains("SkullOwner", 8) && !StringUtils.isBlank(var1.getString("SkullOwner"))) {
         GameProfile var2 = new GameProfile((UUID)null, var1.getString("SkullOwner"));
         var2 = дп.updateGameProfile(var2);
         var1.put("SkullOwner", ЦР.writeGameProfile(new ЛЛ(), var2));
         return true;
      } else {
         return false;
      }
   }
}
