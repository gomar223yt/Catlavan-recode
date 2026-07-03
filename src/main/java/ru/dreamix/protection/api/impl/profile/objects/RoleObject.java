package ru.dreamix.protection.api.impl.profile.objects;

import java.lang.constant.Constable;

public enum RoleObject implements Constable, Comparable {
   RoleObject[] $VALUES;
   String translatedName;
   int priority;
   RoleObject DEFAULT;
   RoleObject BETA;
   RoleObject YOUTUBE;
   RoleObject ADMIN;

   @Override
   public String toString() {
      return this.translatedName;
   }

   public boolean priorityHigherOrEquals(RoleObject var1) {
      return this.priority >= var1.priority;
   }

   private RoleObject(String var3, int var4) {
      this.translatedName = var3;
      this.priority = var4;
   }
}
