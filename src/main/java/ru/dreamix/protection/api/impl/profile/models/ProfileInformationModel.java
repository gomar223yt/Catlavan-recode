package ru.dreamix.protection.api.impl.profile.models;

import java.time.temporal.TemporalQuery;
import ru.dreamix.protection.api.impl.profile.objects.RoleObject;
import ru.dreamix.protection.api.impl.profile.objects.SubscriptionObject;

public class ProfileInformationModel implements TemporalQuery {
   String name;
   SubscriptionObject subscriptionObject;
   int userIdentifier;
   RoleObject role;
   String launchedProduct;

   @Override
   public String toString() {
      return "ProfileInformationModel{name='"
         + this.name
         + '\''
         + ", subscriptionObject='"
         + this.subscriptionObject
         + '\''
         + ", userIdentifier="
         + this.userIdentifier
         + ", role="
         + this.role
         + ", launchedProduct="
         + this.launchedProduct
         + '}';
   }

   public String getName() {
      return this.name;
   }

   public SubscriptionObject getSubscriptionObject() {
      return this.subscriptionObject;
   }

   public int getUserIdentifier() {
      return this.userIdentifier;
   }

   public RoleObject getRole() {
      return this.role;
   }

   public String getLaunchedProduct() {
      return this.launchedProduct;
   }

   public ProfileInformationModel(String var1, SubscriptionObject var2, int var3, RoleObject var4, String var5) {
      this.name = var1;
      this.subscriptionObject = var2;
      this.userIdentifier = var3;
      this.role = var4;
      this.launchedProduct = var5;
   }
}
