package sg;

import com.mojang.authlib.GameProfile;
import java.util.Date;
import java.util.function.Consumer;

class цШ$ф implements Consumer {
   GameProfile gameProfile;
   Date expirationDate;
   long field_242125_c;

   private цШ$ф(GameProfile var1, Date var2) {
      this.gameProfile = var1;
      this.expirationDate = var2;
   }

   public GameProfile getGameProfile() {
      return this.gameProfile;
   }

   public Date getExpirationDate() {
      return this.expirationDate;
   }

   public void func_242126_a(long var1) {
      this.field_242125_c = var1;
   }

   public long func_242128_c() {
      return this.field_242125_c;
   }
}
