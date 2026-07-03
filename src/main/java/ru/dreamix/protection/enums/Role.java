package ru.dreamix.protection.enums;

import java.lang.constant.Constable;

public enum Role implements Constable, Comparable {
   Role DEFAULT;
   Role BETA;
   Role YOUTUBE;
   Role ADMIN;
   Role[] $VALUES;
   String translatedName;

   private Role(String var3) {
      this.translatedName = var3;
   }

   public String getName() {
      return this.translatedName;
   }
}
