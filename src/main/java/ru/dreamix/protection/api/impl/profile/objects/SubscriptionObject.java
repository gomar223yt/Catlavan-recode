package ru.dreamix.protection.api.impl.profile.objects;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalQuery;

public class SubscriptionObject implements TemporalQuery {
   String stringTill;
   long unixTimeStampTill;

   public SubscriptionObject(String var1) {
      this.stringTill = var1;
      this.unixTimeStampTill = LocalDate.parse(var1, DateTimeFormatter.ofPattern("dd.MM.yyyy")).atStartOfDay(ZoneId.systemDefault()).toEpochSecond();
   }

   @Override
   public String toString() {
      return "SubscriptionObject{stringTill='" + this.stringTill + '\'' + ", unixTimeStampTill=" + this.unixTimeStampTill + '}';
   }

   public String getStringTill() {
      return this.stringTill;
   }

   public long getUnixTimeStampTill() {
      return this.unixTimeStampTill;
   }
}
