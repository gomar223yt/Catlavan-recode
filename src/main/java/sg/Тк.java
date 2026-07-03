package sg;

import java.lang.constant.Constable;

public enum Тк implements Constable, Comparable, 6ш {
   Тк[] $VALUES;
   6ш provider;
   Тк COLLIDER;
   Тк OUTLINE;
   Тк VISUAL;

   private Тк(6ш var3) {
      this.provider = var3;
   }

   @Override
   public 9Ы get(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return this.provider.get(var1, var2, var3, var4);
   }

   public static void ТБ() {
      COLLIDER = new Тк(щя$И::getCollisionShape);
      OUTLINE = new Тк(щя$И::getShape);
      VISUAL = new Тк(щя$И::getRaytraceShape);
      $VALUES = $values();
   }
}
