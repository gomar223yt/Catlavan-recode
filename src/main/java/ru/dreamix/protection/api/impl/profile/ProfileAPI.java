package ru.dreamix.protection.api.impl.profile;

import ru.dreamix.protection.api.IApi;
import ru.dreamix.protection.api.bridge.ProfileNativeBridge;
import ru.dreamix.protection.api.exceptions.ApiException;
import ru.dreamix.protection.api.impl.profile.models.ProfileInformationModel;
import ru.dreamix.protection.api.impl.profile.objects.RoleObject;
import ru.dreamix.protection.api.impl.profile.objects.SubscriptionObject;

public class ProfileAPI implements IApi {
   static ProfileAPI allocatedProfile;
   ProfileInformationModel profileInformationModel;

   private static ProfileAPI createNativeProfile() {
      return new ProfileAPI(
         new ProfileInformationModel(
            ProfileNativeBridge.getUsername(),
            new SubscriptionObject(ProfileNativeBridge.getSubscriptionTill()),
            ProfileNativeBridge.getUserIdentifier(),
            ProfileNativeBridge.getRole(),
            ProfileNativeBridge.getLaunchedProduct()
         )
      );
   }

   public static ProfileAPI get() {
      if (allocatedProfile == null) {
         throw new ApiException("profile not allocated.");
      } else {
         return allocatedProfile;
      }
   }

   public static ProfileAPI createWithProduct(String var0, int var1, RoleObject var2, String var3) {
      if (allocatedProfile != null) {
         throw new ApiException("twice allocate");
      } else {
         return allocatedProfile = createNativeProfile();
      }
   }

   public static ProfileAPI create(String var0, int var1, RoleObject var2) {
      if (allocatedProfile != null) {
         throw new ApiException("twice allocate");
      } else {
         return allocatedProfile = createNativeProfile();
      }
   }

   public ProfileInformationModel getModel() {
      return this.profileInformationModel;
   }

   public ProfileAPI(ProfileInformationModel var1) {
      this.profileInformationModel = var1;
   }
}
