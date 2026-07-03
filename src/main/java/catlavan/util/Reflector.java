package catlavan.util;

import catlavan.gui.clickgui.MainMenuScreen;
import catlavan.manager.KeybindListenerList;
import catlavan.render.MatrixStack;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.Encoder;
import com.mojang.serialization.codecs.PrimitiveCodec;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sg.1O;
import sg.1Х;
import sg.1Ь;
import sg.2е;
import sg.32;
import sg.3Н;
import sg.3Х;
import sg.4Р;
import sg.5я;
import sg.66;
import sg.6Я;
import sg.7У;
import sg.7Х;
import sg.85;
import sg.8O;
import sg.8Ф;
import sg.8ц;
import sg.O0;
import sg.OБ;
import sg.OН;
import sg.Oм;
import sg.Oэ;
import sg.АЖ;
import sg.Ае;
import sg.Аж;
import sg.БТ;
import sg.Бъ;
import sg.Б弟;
import sg.В8;
import sg.Вг;
import sg.ГЕ;
import sg.Ж诶;
import sg.Ил;
import sg.Ищ;
import sg.КЫ;
import sg.ЛЛ;
import sg.ЛП;
import sg.Мю;
import sg.НЙ;
import sg.Н弟;
import sg.ОВ;
import sg.П_;
import sg.Пт;
import sg.П诶;
import sg.СМ;
import sg.СЧ;
import sg.СШ;
import sg.Сй;
import sg.ТХ;
import sg.ТЯ;
import sg.Тб;
import sg.Тю;
import sg.УД;
import sg.УЧ;
import sg.Ум;
import sg.Ф8;
import sg.ФК;
import sg.Фб;
import sg.Фз;
import sg.Фы;
import sg.Х7;
import sg.ХO;
import sg.ХИ;
import sg.Хц;
import sg.ЦБ;
import sg.Цз;
import sg.Цт;
import sg.ЧА;
import sg.Ш6;
import sg.Ш7;
import sg.Щ;
import sg.Щ8;
import sg.Щъ;
import sg.Ъ2;
import sg.ЪЮ;
import sg.ЫК;
import sg.Ыю;
import sg.ЬМ;
import sg.ЭЛ;
import sg.ЭЩ;
import sg.Эх;
import sg.Юк;
import sg.Яд;
import sg.аД;
import sg.бв;
import sg.бщ;
import sg.гС;
import sg.ге;
import sg.гы;
import sg.гь;
import sg.да;
import sg.до;
import sg.дс;
import sg.з必;
import sg.иЖ;
import sg.иК;
import sg.иъ;
import sg.йо;
import sg.йщ;
import sg.кг;
import sg.лу;
import sg.мЕ;
import sg.мн;
import sg.нр;
import sg.оЕ;
import sg.оь;
import sg.пн;
import sg.рР;
import sg.рн;
import sg.рщ;
import sg.ск;
import sg.уl;
import sg.уД;
import sg.цМ;
import sg.цб;
import sg.ци;
import sg.чи;
import sg.чщ;
import sg.чы;
import sg.ч诶;
import sg.щЖ;
import sg.ъС;
import sg.ыЯ;
import sg.ь6;
import sg.юс;
import sg.я_;
import sg.яЕ;
import sg.弟_;
import sg.弟З;
import sg.弟Р;
import sg.必п;
import sg.衣ц;
import sg.西_;
import sg.西Б;
import sg.西ж;
import sg.西弟;
import sg.诶Н;

public class Reflector implements Encoder, Decoder, Codec, PrimitiveCodec {
   Logger LOGGER;
   boolean isForgeLoaded;
   ReflectClass betterFoliageClientClass;
   ReflectClass brandingControlClass;
   лу brandingGetBrandings;
   лу brandingForEachLine;
   лу brandingForEachAboveCopyrightLine;
   ReflectClass iCapabilityProviderClass;
   ReflectClass capabilityProviderClass;
   лу capabilityGatherCapabilities;
   ReflectClass clientModLoaderClass;
   лу clientModLoaderIsLoading;
   лу clientModLoaderRenderProgressText;
   ReflectClass chunkDataEventSaveClass;
   ReflectorConstructor chunkDataEventSaveCtor;
   ReflectClass chunkEventLoadClass;
   ReflectorConstructor chunkEventLoadCtor;
   ReflectClass chunkEventUnloadClass;
   ReflectorConstructor chunkEventUnloadCtor;
   ReflectClass clientHooksClass;
   лу clientHooksTrackBrokenTexture;
   лу clientHooksTrackMissingTexture;
   ReflectClass crashReportExtenderClass;
   лу crashReportEnhance;
   лу crashReportAddHeader;
   лу crashReportGenerateStackTraceThrowable;
   лу crashReportGenerateStackTraceElements;
   ReflectClass guiDrawScreenEventPreClass;
   ReflectorConstructor guiDrawScreenEventPreCtor;
   ReflectClass field_Lsg;
   ReflectorConstructor guiDrawScreenEventPostCtor;
   ReflectClass guiDrawScreenEventPostClass;
   Мю earlyProgressVisualizationInstance;
   лу earlyProgressHandOffWindow;
   ReflectClass entityLeaveWorldEventClass;
   ReflectorConstructor entityLeaveWorldEventCtor;
   ReflectClass cameraSetupEventClass;
   лу cameraSetupGetYaw;
   лу cameraSetupGetPitch;
   лу cameraSetupGetRoll;
   ReflectClass fogColorsEventClass;
   ReflectorConstructor fogColorsEventCtor;
   лу field_Lsg2;
   лу fogColorsGetRed;
   лу fogColorsGetGreen;
   ReflectClass field_Lsg3;
   ReflectorConstructor renderFogEventCtor;
   ReflectClass renderFogEventClass;
   ReflectorConstructor entityJoinWorldEventCtor;
   ReflectClass field_Lsg4;
   лу fogColorsGetBlue;
   лу eventBusPost;
   ReflectClass entityJoinWorldEventClass;
   лу field_Lsg5;
   ReflectClass field_Lsg6;
   Мю eventResultDeny;
   Мю eventResultAllow;
   Мю eventResultDefault;
   ReflectClass iForgeBlockClass;
   лу iForgeBlockGetTags;
   ReflectClass forgeBlockModelRendererClass;
   ReflectorConstructor forgeBlockModelRendererCtor;
   ReflectClass renderTypeClass;
   лу field_Lsg7;
   ReflectClass field_Lsg8;
   лу renderTypeGetTexture;
   лу field_Lsg9;
   лу iForgeBlockStateAddDestroyEffects;
   лу iForgeBlockStateAddHitEffects;
   лу iForgeBlockStateGetLightValue;
   лу field_Lsg10;
   лу iForgeBlockStateGetSoundType;
   лу iForgeBlockStateGetStateAtViewpoint;
   ReflectClass iForgeBlockStateClass;
   лу iForgeBlockStateHasTileEntity;
   ReflectClass iForgeFluidClass;
   лу iForgeBlockStateIsAir;
   лу iForgeBlockStateShouldDisplayFluidOverlay;
   лу field_Lsg11;
   лу iForgeFluidGetAttributes;
   лу iForgeEntityCanUpdate;
   лу iForgeEntityGetParts;
   ReflectClass iForgeEntityClass;
   лу iForgeEntityIsMultipartEntity;
   ReflectClass fluidAttributesClass;
   лу field_Lsg12;
   ReflectClass iForgeItemTagClass;
   лу iForgeEntityOnAddedToWorld;
   лу iForgeEntityOnRemovedFromWorld;
   лу field_Lsg13;
   лу field_Lsg14;
   лу iForgeEntityShouldRiderSit;
   лу fluidAttributesGetColor;
   лу itemGetTags;
   лу forgeEventFactoryCanEntityDespawn;
   ReflectClass field_Lsg15;
   лу field_Lsg16;
   ReflectClass forgeEventFactoryClass;
   лу forgeEventFactoryFireChunkWatch;
   лу forgeEventFactoryGetMaxSpawnPackSize;
   лу forgeEventFactoryGetMobGriefingEvent;
   лу forgeEventFactoryOnPlaySoundAtEntity;
   лу forgeEventFactoryRenderBlockOverlay;
   лу forgeEventFactoryRenderFireOverlay;
   лу forgeEventFactoryRenderWaterOverlay;
   лу enchantedItemGetTags;
   лу forgeHooksOnDifficultyChange;
   ReflectClass forgeHooksClass;
   лу forgeHooksOnLivingAttack;
   лу forgeHooksOnLivingDeath;
   лу forgeHooksOnLivingDrops;
   лу forgeHooksOnLivingFall;
   лу forgeHooksOnLivingHurt;
   лу forgeHooksOnLivingJump;
   лу forgeHooksOnLivingSetAttackTarget;
   лу forgeHooksOnLivingUpdate;
   лу forgeHooksClientBossBarRenderPre;
   лу forgeHooksClientBossBarRenderPost;
   лу forgeHooksClientDispatchRenderLast;
   лу forgeHooksClientDrawItemLayered;
   лу forgeHooksClientDrawScreen;
   лу forgeHooksClientFillNormal;
   лу forgeHooksClientFireKeyInput;
   лу forgeHooksClientHandleCameraTransforms;
   лу forgeHooksClientHandlePerspective;
   лу forgeHooksClientGatherFluidTextures;
   лу forgeHooksClientGetArmorModel;
   лу forgeHooksClientGetArmorTexture;
   лу forgeHooksClientGetFluidSprites;
   лу forgeHooksClientGetFogDensity;
   лу forgeHooksClientGetFOVModifier;
   лу forgeHooksClientGetOffsetFOV;
   лу forgeHooksClientIsNameplateInRenderDistance;
   лу forgeHooksClientLoadEntityShader;
   лу forgeHooksClientOnCameraSetup;
   лу forgeHooksClientOnDrawBlockHighlight;
   лу forgeHooksClientOnFogRender;
   лу forgeHooksClientOnGuiCharTypedPre;
   лу forgeHooksClientOnGuiCharTypedPost;
   лу forgeHooksClientOnGuiKeyPressedPre;
   лу forgeHooksClientOnGuiKeyPressedPost;
   лу forgeHooksClientOnGuiKeyReleasedPre;
   ReflectClass forgeHooksClientClass;
   Мю forgeConfigClientField;
   ReflectClass forgeConfigClass;
   Мю forgeLightPipelineEnabledField;
   Мю useCombinedDepthStencilAttachmentField;
   ReflectClass field_Lsg17;
   Мю forgeConfigSpecChildConfigField;
   ReflectClass forgeConfigClientClass;
   Мю configValueDefaultSupplierField;
   Мю configValueSpecField;
   лу configValueGet;
   ReflectClass forgeConfigSpecClass;
   лу chunkGetWorldForge;
   ReflectClass field_Lsg18;
   лу iForgeItemGetDurabilityForDisplay;
   лу iForgeItemGetEquipmentSlot;
   лу iForgeItemGetFontRenderer;
   лу iForgeItemGetItemStackTileEntityRenderer;
   лу iForgeItemGetRGBDurabilityForDisplay;
   лу iForgeItemIsDamageable;
   лу iForgeItemIsShield;
   лу iForgeItemOnEntitySwing;
   лу iForgeItemShouldCauseReequipAnimation;
   лу iForgeItemShowDurabilityBar;
   ReflectClass field_Lsg19;
   лу iForgeItemStackCanDisableShield;
   лу iForgeItemStackGetEquipmentSlot;
   лу iForgeItemStackGetShareTag;
   лу iForgeItemStackGetHighlightTip;
   лу iForgeItemStackIsShield;
   лу iForgeItemStackReadShareTag;
   ReflectClass optionalItemClass;
   лу optionalItemCreateOptional;
   ReflectClass forgeI18nClass;
   лу forgeI18nLoadLanguageData;
   ReflectClass keyBindingClass;
   лу keyBindingSetKeyConflictContext;
   лу keyBindingSetKeyModifierAndCode;
   лу keyBindingGetKeyModifier;
   ReflectClass iForgeEffectInstanceClass;
   лу iForgeEffectInstanceIsCurativeItem;
   лу iForgeEffectInstanceShouldRenderHUD;
   лу iForgeEffectInstanceRenderHUDEffect;
   ReflectClass field_Lsg20;
   лу forgeRegistryEntryGetRegistryName;
   ReflectClass forgeRegistryEntryClass;
   лу blockCanRenderInLayerBlockState;
   лу blockCanRenderInLayerItemStack;
   ReflectClass tickableBlockClass;
   ReflectorConstructor blockEntityCtor;
   лу iForgeBlockStateShouldDisplayFluidOverlay2;
   ReflectClass keyConflictContextClass;
   лу iForgeBlockStateGetIsAir;
   Мю keyConflictContextInGameField;
   ReflectClass keyModifierClass;
   лу keyModifierValueFromString;
   лу iForgeEntityIsMultipartEntity2;
   лу iForgeEntityGetParts2;
   лу iForgeEntityOnAddedToWorld2;
   ReflectClass iRenderHandlerClass;
   лу iRenderHandlerRender;
   ReflectClass itemModelMesherForgeClass;
   ReflectorConstructor itemModelMesherForgeCtor;
   ReflectClass keyConflictContextEnum;
   Мю keyConflictContextInGameValue;
   ReflectClass keyModifierEnumClass;
   лу keyModifierValueFromString2;
   Мю keyModifierNoneField;
   ReflectClass launchClass;
   Мю launchBlackboard;
   ReflectClass lightUtilClass;
   Мю lightUtilItemConsumer;
   Мю lightUtilTessellator;
   лу lightUtilPutBakedQuad;
   ReflectClass loaderClass;
   лу loaderGetActiveModList;
   лу loaderInstance;
   ReflectClass minecraftForgeClass;
   Мю field_Lsg21;
   ReflectClass minecraftForgeClientClass;
   лу minecraftForgeClientGetImageLayer;
   ReflectClass modContainerClass;
   лу modContainerGetModId;
   ReflectClass modelLoaderRegistryClass;
   лу modelLoaderRegistryOnModelLoadingStart;
   ReflectClass modListScreenClass;
   ReflectorConstructor modListScreenCtor;
   ReflectClass notificationModUpdateScreenClass;
   лу notificationModUpdateScreenInit;
   ReflectClass partEntityClass;
   ReflectClass playSoundAtEntityEventClass;
   лу playSoundAtEntityEventGetSound;
   лу playSoundAtEntityEventGetCategory;
   лу playSoundAtEntityEventGetVolume;
   ReflectClass overlayTypeClass;
   Мю overlayTypeBlockField;
   ReflectClass renderingRegistryClass;
   лу renderingRegistryLoadEntityRenderers;
   ReflectClass renderGameOverlayBossInfoClass;
   лу renderGameOverlayBossInfoGetIncrement;
   ReflectClass renderItemInFrameEventClass;
   ReflectorConstructor renderItemInFrameEventCtor;
   ReflectClass renderLivingEventPreClass;
   ReflectorConstructor renderLivingEventPreCtor;
   ReflectClass renderLivingEventPostClass;
   ReflectorConstructor renderLivingEventPostCtor;
   ReflectClass renderNameplateEventClass;
   ReflectorConstructor field_Lsg22;
   лу renderNameplateEventGetContent;
   ReflectClass screenshotEventClass;
   лу screenshotEventGetCancelMessage;
   лу screenshotEventGetScreenshotFile;
   лу screenshotEventGetResultMessage;
   ReflectClass serverLifecycleHooksClass;
   лу serverLifecycleHooksHandleAboutToStart;
   лу serverLifecycleHooksHandleStarting;
   ReflectClass worldEventLoadClass;
   ReflectorConstructor worldEventLoadCtor;
   boolean isVanillaLoaded;
   ReflectClass abstractClientPlayerClass;
   Мю abstractClientPlayerSkinLocationField;
   ReflectClass iInventoryClass;
   Мю iInventorySlotField;
   ReflectClass playerInventoryClass;
   Мю playerInventorySelectedField;
   ReflectClass mainMenuScreenClass;
   Мю field_Lsg23;
   ReflectClass languageManagerClass;
   Мю mainMenuScreenTitleField;
   ReflectClass profilerClass;
   Мю field_Lsg24;
   ReflectClass gameRendererClass;
   Мю languageManagerLanguagesField;
   ReflectClass screenClass;
   Мю field_Lsg25;
   ReflectClass worldRendererClass;
   Мю gameRendererFramebufferField;
   Мю gameRendererScreenField;
   ReflectClass biomeClass;
   Мю worldRendererChunkInfoList;
   ReflectClass minecraftClass;
   ReflectArrayField minecraftDataWatcherEnumGroup;
   ReflectClass renderChunkClass;
   ReflectArrayField renderChunkCompiledChunkEnumGroup;
   ReflectClass chunkRenderTypeSetClass;
   ReflectArrayField chunkRenderTypeSetEnumGroup;
   ReflectClass visGraphClass;
   Мю field_Lsg26;
   Мю biomeRainfallField;
   ReflectClass chunkRenderWorkerClass;
   ReflectArrayField chunkRenderWorkerEnumGroup;
   ReflectClass vertexBufferClass;
   ReflectArrayField vertexBufferEnumGroup;
   Мю biomeTemperatureField;
   ReflectClass renderChunkCompiledClass;
   ReflectArrayField renderChunkCompiledEnumGroup;
   ReflectClass blockRenderLayerClass;
   ReflectArrayField blockRenderLayerEnumGroup;
   ReflectClass entityRendererClass;
   ReflectArrayField entityRendererEnumGroup;
   ReflectClass modelRendererClass;
   ReflectArrayField modelRendererEnumGroup;
   ReflectClass iEntityClass;
   ReflectArrayField iEntityEnumGroup;
   ReflectClass renderChunkDispatcherClass;
   Мю fluidAttributesColorField;
   ReflectClass bufferBuilderClass;
   ReflectArrayField bufferBuilderEnumGroup;
   ReflectClass levelRendererClass;
   Мю lightUtilItemConsumer2;
   Мю lightUtilTessellator2;
   Мю field_Lsg27;
   Мю lightUtilItemConsumer3;
   ReflectClass renderTargetClass;
   Мю lightUtil2ItemConsumer;
   Мю lightUtil2Tessellator;
   ReflectClass chunkBuilderClass;
   ReflectArrayField chunkBuilderEnumGroup;
   ReflectClass entitySpellBaseClass;
   ReflectArrayField entitySpellEnumGroup;
   ReflectClass itemRendererClass;
   ReflectArrayField itemRendererEnumGroup;
   ReflectClass worldBorderClass;
   ReflectArrayField worldBorderEnumGroup;
   ReflectClass endCrystalRendererClass;
   ReflectArrayField endCrystalRendererEnumGroup;
   ReflectClass chunkProviderClass;
   Мю forgeConfigSpecValueField;
   ReflectClass playerTabListClass;
   Мю field_Lsg28;
   ReflectClass abstractContainerScreenClass;
   ReflectArrayField field_Lsg29;
   ReflectClass chunkSectionClass;
   Мю renderChunkDispatcherRegionsField;
   ReflectClass renderChunkRegionClass;
   Мю chunkProviderLoadedChunksField;
   ReflectClass inventoryScreenClass;
   Мю field_Lsg30;
   Мю field_Lsg31;
   ReflectClass creativeInventoryScreenClass;
   ReflectArrayField creativeInventoryScreenEnumGroup;
   ReflectClass renderChunkTypeClass;
   ReflectArrayField renderChunkTypeEnumGroup;
   ReflectClass sectionFaceClass;
   ReflectArrayField sectionFaceEnumGroup;
   ReflectClass frustumClass;
   ReflectArrayField frustumEnumGroup;
   ReflectClass modelPartClass;
   ReflectArrayField field_Lsg32;
   ReflectClass modelPart2Class;
   ReflectArrayField modelPartEnumGroup;
   ReflectClass entityDataManagerClass;
   ReflectArrayField field_Lsg33;
   ReflectClass overlayTextureClass;
   ReflectArrayField overlayTextureEnumGroup;
   ReflectClass renderStateShardClass;
   ReflectArrayField field_Lsg34;
   ReflectClass resourceLocationClass;
   ReflectArrayField resourceLocationEnumGroup;
   ReflectClass blockEntityRenderDispatcherClass;
   ReflectArrayField blockEntityRenderDispatcherEnumGroup;
   ReflectClass multiLayerModelClass;
   Мю multiLayerModelEntityDataField;
   ReflectClass blockStateModelClass;
   ReflectArrayField blockStateModelEnumGroup;
   ReflectClass smoothLightingPipelineClass;
   Мю smoothLightingPipelineEntityDataField;
   ReflectClass shaderClass;
   Мю shaderEntityDataField;
   Мю shaderEntityData2Field;
   ReflectClass biomeGenerationSettingsClass;
   ReflectArrayField field_Lsg35;
   ReflectClass fixedMaterialProviderClass;
   ReflectArrayField fixedMaterialProviderEnumGroup;
   ReflectClass multiPlayerGameModeClass;
   ReflectArrayField multiPlayerGameModeEnumGroup;
   ReflectClass textureAtlasSpriteClass;
   Мю field_Lsg36;
   Мю textureAtlasSpriteEntityData1;
   ReflectClass soundSystemClass;
   ReflectArrayField soundSystemEnumGroup;
   ReflectClass particleEngineClass;
   Мю particleEngineProvidersField;
   ReflectClass levelChunkClass;
   ReflectArrayField levelChunkEnumGroup;
   ReflectClass particleClass;
   ReflectArrayField particleEnumGroup;
   ReflectClass abstractArrowClass;
   Мю abstractArrowEntityDataField;
   ReflectClass clientChunkProviderClass;
   Мю entityAbstractArrowField;
   Мю entityAbstractArrowField2;
   ReflectClass clientEntityClass;
   ReflectArrayField field_Lsg37;
   ReflectClass clientEntityClass2;
   Мю abstractClientPlayerUrlField;
   ReflectClass abstractClientPlayerClass2;
   Мю abstractClientPlayerTextureLocField;
   Мю abstractClientPlayerSkinTypeField;
   ReflectClass optiFineResourceManagerClass;
   ReflectArrayField optiFineResourceManagerEnumGroup;
   ReflectClass chunkRenderClass;
   лу optiFineGetResourceStream;
   ReflectClass resourcePackManagerClass;
   Мю resourcePackManagerPacksField;
   ReflectClass sortedArraySetClass;
   Мю sortedArraySetEntityField;
   ReflectClass minecraftClass2;
   Мю minecraftServerField;
   ReflectClass chunkMapClass;
   Мю chunkMapUpdatingChunkField;
   Мю chunkMapPendingUnloadsField;
   Мю chunkMapTrackedEntitiesField;
   ReflectClass serverLevelClass;
   Мю serverLevelEntityStorageField;
   ReflectClass levelClass;
   Мю levelEntityStorageField;
   ReflectClass levelRendererClass2;
   Мю levelRendererFrustumField;
   ReflectClass persistentEntitySectionManagerClass;
   Мю minecraftKeymappingField;
   Мю persistentEntitySectionManagerPendingField;
   ReflectClass entitySectionStorageClass;
   Мю entitySectionStorageSectionsField;
   ReflectClass longToObjectHashMapClass;
   ReflectArrayField longToObjectHashMapEnumGroup;
   ReflectClass entitySectionClass;
   Мю entitySectionStorageField;
   Мю entitySectionClassifyField;
   Мю entitySectionStorageAllField;
   ReflectClass layeredDrainableClass;
   Мю layeredDrainableField;
   ReflectClass packRepositoryClass;
   Мю packRepositoryPacksField;
   ReflectClass tickingTracker2Class;
   ReflectArrayField tickingTracker2EnumGroup;
   ReflectClass gameRendererClass2;
   ReflectArrayField gameRendererEnumGroup;
   ReflectClass clientChunkCacheClass;
   Мю clientChunkCacheStorageField;
   ReflectClass minecraftForgeEventBusClass;
   Мю clientChunkCacheStorageField2;
   ReflectClass forgeMinecraftEventBusClass;
   Мю forgeMinecraftEventBusFreeField;
   ReflectClass levelEntityStorageClass;
   Мю levelEntityStorageChunksField;
   ReflectClass tagContainerClass;
   Мю tagContainerTagsField;

   public static boolean classArraysEqual(Class[] var0, Class[] var1) {
      if (var0.length != var1.length) {
         return false;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            Class var3 = var0[var2];
            Class var4 = var1[var2];
            if (var3 != var4) {
               return false;
            }
         }

         return true;
      }
   }

   public static long getFieldLong(Object var0, Мю var1, long var2) {
      Field var4 = var1.1();
      return var4 == null ? var2 : var4.getLong(var0);
   }

   public static Object invokeStaticObject(лу var0, Object... var1) {
      Method var2 = var0.7();
      return var2 == null ? null : var2.invoke(null, var1);
   }

   public static int invokeInt(Object var0, лу var1, Object... var2) {
      Method var3 = var1.7();
      if (var3 == null) {
         return 0;
      } else {
         Integer var4 = (Integer)var3.invoke(var0, var2);
         return var4;
      }
   }

   public static Object getEnumGroupField(ReflectArrayField var0, int var1) {
      Мю var2 = var0.getFieldAccessor(var1);
      return var2 == null ? null : getStaticField(var2);
   }

   public static String invokeStaticString(лу var0, Object... var1) {
      Method var2 = var0.7();
      return var2 == null ? null : (String)var2.invoke(null, var1);
   }

   public static boolean setStaticField(Мю var0, Object var1) {
      return setField(null, var0, var1);
   }

   public static Object getField(Object var0, Мю var1) {
      Field var2 = var1.1();
      return var2 == null ? null : var2.get(var0);
   }

   public static Object invokeObject(Object var0, лу var1, Object... var2) {
      Method var3 = var1.7();
      return var3 == null ? null : var3.invoke(var0, var2);
   }

   public static int getStaticFieldIntDefault(Мю var0, int var1) {
      return getFieldIntDefault(null, var0, var1);
   }

   public static Object getStaticField(Мю var0) {
      return getField(null, var0);
   }

   public static boolean invokeBoolean(Object var0, лу var1, Object... var2) {
      Method var3 = var1.7();
      if (var3 == null) {
         return false;
      } else {
         Boolean var4 = (Boolean)var3.invoke(var0, var2);
         return var4;
      }
   }

   private static Object[] getParamTypes(Object[] var0) {
      if (var0 == null) {
         return new Class[0];
      } else {
         Class[] var1 = new Class[var0.length];

         for (int var2 = 0; var2 < var1.length; var2++) {
            Object var3 = var0[var2];
            if (var3 != null) {
               var1[var2] = var3.getClass();
            }
         }

         return var1;
      }
   }

   public static long invokeLong(Object var0, лу var1, Object... var2) {
      Method var3 = var1.7();
      if (var3 == null) {
         return 0L;
      } else {
         Long var4 = (Long)var3.invoke(var0, var2);
         return var4;
      }
   }

   public static boolean invokeStaticBoolean(лу var0, Object... var1) {
      Method var2 = var0.7();
      if (var2 == null) {
         return false;
      } else {
         Boolean var3 = (Boolean)var2.invoke(null, var1);
         return var3;
      }
   }

   public static float getFieldFloatDefault(Object var0, Мю var1, float var2) {
      Field var3 = var1.1();
      return var3 == null ? var2 : var3.getFloat(var0);
   }

   public static boolean setEnumGroupField(Object var0, ReflectArrayField var1, int var2, Object var3) {
      Мю var4 = var1.getFieldAccessor(var2);
      if (var4 == null) {
         return false;
      } else {
         setField(var0, var4, var3);
         return true;
      }
   }

   public static void init() {
      LOGGER = LogManager.getLogger();
      isForgeLoaded = checkAvailability("*** Reflector Forge ***");
      betterFoliageClientClass = new ReflectClass("mods.betterfoliage.client.BetterFoliageClient");
      brandingControlClass = new ReflectClass("net.minecraftforge.fml.BrandingControl");
      brandingGetBrandings = new лу(brandingControlClass, "getBrandings");
      brandingForEachLine = new лу(brandingControlClass, "forEachLine");
      brandingForEachAboveCopyrightLine = new лу(brandingControlClass, "forEachAboveCopyrightLine");
      iCapabilityProviderClass = new ReflectClass("net.minecraftforge.common.capabilities.ICapabilityProvider");
      capabilityProviderClass = new ReflectClass("net.minecraftforge.common.capabilities.CapabilityProvider");
      capabilityGatherCapabilities = new лу(capabilityProviderClass, "gatherCapabilities", new Class[0]);
      clientModLoaderClass = new ReflectClass("net.minecraftforge.fml.client.ClientModLoader");
      clientModLoaderIsLoading = new лу(clientModLoaderClass, "isLoading");
      clientModLoaderRenderProgressText = new лу(clientModLoaderClass, "renderProgressText");
      chunkDataEventSaveClass = new ReflectClass("net.minecraftforge.event.world.ChunkDataEvent$Save");
      chunkDataEventSaveCtor = new ReflectorConstructor(chunkDataEventSaveClass, new Class[]{чы.class, 西Б.class, ЛЛ.class});
      chunkEventLoadClass = new ReflectClass("net.minecraftforge.event.world.ChunkEvent$Load");
      chunkEventLoadCtor = new ReflectorConstructor(chunkEventLoadClass, new Class[]{чы.class});
      chunkEventUnloadClass = new ReflectClass("net.minecraftforge.event.world.ChunkEvent$Unload");
      chunkEventUnloadCtor = new ReflectorConstructor(chunkEventUnloadClass, new Class[]{чы.class});
      clientHooksClass = new ReflectClass("net.minecraftforge.fml.client.ClientHooks");
      clientHooksTrackBrokenTexture = new лу(clientHooksClass, "trackBrokenTexture");
      clientHooksTrackMissingTexture = new лу(clientHooksClass, "trackMissingTexture");
      crashReportExtenderClass = new ReflectClass("net.minecraftforge.fml.CrashReportExtender");
      crashReportEnhance = new лу(crashReportExtenderClass, "enhanceCrashReport");
      crashReportAddHeader = new лу(crashReportExtenderClass, "addCrashReportHeader");
      crashReportGenerateStackTraceThrowable = new лу(crashReportExtenderClass, "generateEnhancedStackTrace", new Class[]{Throwable.class});
      crashReportGenerateStackTraceElements = new лу(crashReportExtenderClass, "generateEnhancedStackTrace", new Class[]{StackTraceElement[].class});
      guiDrawScreenEventPreClass = new ReflectClass("net.minecraftforge.client.event.GuiScreenEvent$DrawScreenEvent$Pre");
      guiDrawScreenEventPreCtor = new ReflectorConstructor(
         guiDrawScreenEventPreClass, new Class[]{мн.class, MatrixStack.class, int.class, int.class, float.class}
      );
      field_Lsg = new ReflectClass("net.minecraftforge.client.event.GuiScreenEvent$DrawScreenEvent$Post");
      guiDrawScreenEventPostCtor = new ReflectorConstructor(field_Lsg, new Class[]{мн.class, MatrixStack.class, int.class, int.class, float.class});
      guiDrawScreenEventPostClass = new ReflectClass("net.minecraftforge.fml.loading.progress.EarlyProgressVisualization");
      earlyProgressVisualizationInstance = new Мю(guiDrawScreenEventPostClass, "INSTANCE");
      earlyProgressHandOffWindow = new лу(guiDrawScreenEventPostClass, "handOffWindow");
      entityLeaveWorldEventClass = new ReflectClass("net.minecraftforge.event.entity.EntityLeaveWorldEvent");
      entityLeaveWorldEventCtor = new ReflectorConstructor(entityLeaveWorldEventClass, new Class[]{ЪЮ.class, Вг.class});
      cameraSetupEventClass = new ReflectClass("net.minecraftforge.client.event.EntityViewRenderEvent$CameraSetup");
      cameraSetupGetYaw = new лу(cameraSetupEventClass, "getYaw");
      cameraSetupGetPitch = new лу(cameraSetupEventClass, "getPitch");
      cameraSetupGetRoll = new лу(cameraSetupEventClass, "getRoll");
      fogColorsEventClass = new ReflectClass("net.minecraftforge.client.event.EntityViewRenderEvent$FogColors");
      fogColorsEventCtor = new ReflectorConstructor(fogColorsEventClass, new Class[]{П诶.class, float.class, float.class, float.class, float.class});
      field_Lsg2 = new лу(fogColorsEventClass, "getRed");
      fogColorsGetRed = new лу(fogColorsEventClass, "getGreen");
      fogColorsGetGreen = new лу(fogColorsEventClass, "getBlue");
      field_Lsg3 = new ReflectClass("net.minecraftforge.client.event.EntityViewRenderEvent$RenderFogEvent");
      renderFogEventCtor = new ReflectorConstructor(field_Lsg3, new Class[]{СЧ.class, П诶.class, float.class, float.class});
      renderFogEventClass = new ReflectClass("net.minecraftforge.event.entity.EntityJoinWorldEvent");
      entityJoinWorldEventCtor = new ReflectorConstructor(renderFogEventClass, new Class[]{ЪЮ.class, Вг.class});
      field_Lsg4 = new ReflectClass("net.minecraftforge.eventbus.api.Event");
      fogColorsGetBlue = new лу(field_Lsg4, "isCanceled");
      eventBusPost = new лу(field_Lsg4, "getResult");
      entityJoinWorldEventClass = new ReflectClass("net.minecraftforge.eventbus.api.IEventBus");
      field_Lsg5 = new лу(entityJoinWorldEventClass, "post", new Class[]{5я.class});
      field_Lsg6 = new ReflectClass("net.minecraftforge.eventbus.api.Event$Result");
      eventResultDeny = new Мю(field_Lsg6, "DENY");
      eventResultAllow = new Мю(field_Lsg6, "ALLOW");
      eventResultDefault = new Мю(field_Lsg6, "DEFAULT");
      iForgeBlockClass = new ReflectClass("net.minecraftforge.common.extensions.IForgeBlock");
      iForgeBlockGetTags = new лу(iForgeBlockClass, "getTags");
      forgeBlockModelRendererClass = new ReflectClass("net.minecraftforge.client.model.pipeline.ForgeBlockModelRenderer");
      forgeBlockModelRendererCtor = new ReflectorConstructor(forgeBlockModelRendererClass, new Class[]{Цт.class});
      renderTypeClass = new ReflectClass(32.class);
      field_Lsg7 = new лу(renderTypeClass, "getTexture", new Class[]{йщ.class, Вг.class, цМ.class});
      field_Lsg8 = new ReflectClass("net.minecraftforge.common.extensions.IForgeBlockState");
      renderTypeGetTexture = new лу(field_Lsg8, "addDestroyEffects");
      field_Lsg9 = new лу(field_Lsg8, "addHitEffects");
      iForgeBlockStateAddDestroyEffects = new лу(field_Lsg8, "getLightValue", new Class[]{O0.class, цМ.class});
      iForgeBlockStateAddHitEffects = new лу(field_Lsg8, "getSoundType", new Class[]{да.class, цМ.class, ЪЮ.class});
      iForgeBlockStateGetLightValue = new лу(field_Lsg8, "getStateAtViewpoint");
      field_Lsg10 = new лу(field_Lsg8, "hasTileEntity");
      iForgeBlockStateGetSoundType = new лу(field_Lsg8, "isAir", new Class[]{O0.class, цМ.class});
      iForgeBlockStateGetStateAtViewpoint = new лу(field_Lsg8, "shouldDisplayFluidOverlay");
      iForgeBlockStateClass = new ReflectClass("net.minecraftforge.common.extensions.IForgeFluid");
      iForgeBlockStateHasTileEntity = new лу(iForgeBlockStateClass, "getAttributes");
      iForgeFluidClass = new ReflectClass("net.minecraftforge.common.extensions.IForgeEntity");
      iForgeBlockStateIsAir = new лу(iForgeFluidClass, "canUpdate", new Class[0]);
      iForgeBlockStateShouldDisplayFluidOverlay = new лу(iForgeFluidClass, "getParts");
      field_Lsg11 = new лу(iForgeFluidClass, "isMultipartEntity");
      iForgeFluidGetAttributes = new лу(iForgeFluidClass, "onAddedToWorld");
      iForgeEntityCanUpdate = new лу(iForgeFluidClass, "onRemovedFromWorld");
      iForgeEntityGetParts = new лу(iForgeFluidClass, "shouldRiderSit");
      iForgeEntityClass = new ReflectClass("net.minecraftforge.fluids.FluidAttributes");
      iForgeEntityIsMultipartEntity = new лу(iForgeEntityClass, "getColor", new Class[]{В8.class, цМ.class});
      fluidAttributesClass = new ReflectClass(1Х.class);
      field_Lsg12 = new лу(fluidAttributesClass, "getTags");
      iForgeItemTagClass = new ReflectClass("net.minecraftforge.event.ForgeEventFactory");
      iForgeEntityOnAddedToWorld = new лу(iForgeItemTagClass, "canEntityDespawn");
      iForgeEntityOnRemovedFromWorld = new лу(iForgeItemTagClass, "fireChunkWatch", new Class[]{boolean.class, boolean.class, ГЕ.class, ъС.class, Oм.class});
      field_Lsg13 = new лу(iForgeItemTagClass, "getMaxSpawnPackSize");
      field_Lsg14 = new лу(iForgeItemTagClass, "getMobGriefingEvent");
      iForgeEntityShouldRiderSit = new лу(iForgeItemTagClass, "onPlaySoundAtEntity");
      fluidAttributesGetColor = new лу(iForgeItemTagClass, "renderBlockOverlay");
      itemGetTags = new лу(iForgeItemTagClass, "renderFireOverlay");
      forgeEventFactoryCanEntityDespawn = new лу(iForgeItemTagClass, "renderWaterOverlay");
      field_Lsg15 = new ReflectClass(Хц.class);
      field_Lsg16 = new лу(field_Lsg15, "getTags");
      forgeEventFactoryClass = new ReflectClass("net.minecraftforge.common.ForgeHooks");
      forgeEventFactoryFireChunkWatch = new лу(forgeEventFactoryClass, "onDifficultyChange");
      forgeEventFactoryGetMaxSpawnPackSize = new лу(forgeEventFactoryClass, "onLivingAttack");
      forgeEventFactoryGetMobGriefingEvent = new лу(forgeEventFactoryClass, "onLivingDeath");
      forgeEventFactoryOnPlaySoundAtEntity = new лу(forgeEventFactoryClass, "onLivingDrops");
      forgeEventFactoryRenderBlockOverlay = new лу(forgeEventFactoryClass, "onLivingFall");
      forgeEventFactoryRenderFireOverlay = new лу(forgeEventFactoryClass, "onLivingHurt");
      forgeEventFactoryRenderWaterOverlay = new лу(forgeEventFactoryClass, "onLivingJump");
      enchantedItemGetTags = new лу(forgeEventFactoryClass, "onLivingSetAttackTarget");
      forgeHooksOnDifficultyChange = new лу(forgeEventFactoryClass, "onLivingUpdate");
      forgeHooksClass = new ReflectClass("net.minecraftforge.client.ForgeHooksClient");
      forgeHooksOnLivingAttack = new лу(forgeHooksClass, "bossBarRenderPre");
      forgeHooksOnLivingDeath = new лу(forgeHooksClass, "bossBarRenderPost");
      forgeHooksOnLivingDrops = new лу(forgeHooksClass, "dispatchRenderLast", new Class[]{Б弟.class, MatrixStack.class, float.class, Ф8.class, long.class});
      forgeHooksOnLivingFall = new лу(forgeHooksClass, "drawItemLayered");
      forgeHooksOnLivingHurt = new лу(forgeHooksClass, "drawScreen");
      forgeHooksOnLivingJump = new лу(forgeHooksClass, "fillNormal");
      forgeHooksOnLivingSetAttackTarget = new лу(forgeHooksClass, "fireKeyInput");
      forgeHooksOnLivingUpdate = new лу(forgeHooksClass, "handleCameraTransforms");
      forgeHooksClientBossBarRenderPre = new лу(forgeHooksClass, "handlePerspective");
      forgeHooksClientBossBarRenderPost = new лу(forgeHooksClass, "gatherFluidTextures");
      forgeHooksClientDispatchRenderLast = new лу(forgeHooksClass, "getArmorModel");
      forgeHooksClientDrawItemLayered = new лу(forgeHooksClass, "getArmorTexture");
      forgeHooksClientDrawScreen = new лу(forgeHooksClass, "getFluidSprites");
      forgeHooksClientFillNormal = new лу(forgeHooksClass, "getFogDensity");
      forgeHooksClientFireKeyInput = new лу(forgeHooksClass, "getFOVModifier");
      forgeHooksClientHandleCameraTransforms = new лу(forgeHooksClass, "getOffsetFOV");
      forgeHooksClientHandlePerspective = new лу(forgeHooksClass, "isNameplateInRenderDistance");
      forgeHooksClientGatherFluidTextures = new лу(forgeHooksClass, "loadEntityShader");
      forgeHooksClientGetArmorModel = new лу(forgeHooksClass, "onCameraSetup");
      forgeHooksClientGetArmorTexture = new лу(forgeHooksClass, "onDrawBlockHighlight");
      forgeHooksClientGetFluidSprites = new лу(forgeHooksClass, "onFogRender");
      forgeHooksClientGetFogDensity = new лу(forgeHooksClass, "onGuiCharTypedPre");
      forgeHooksClientGetFOVModifier = new лу(forgeHooksClass, "onGuiCharTypedPost");
      forgeHooksClientGetOffsetFOV = new лу(forgeHooksClass, "onGuiKeyPressedPre");
      forgeHooksClientIsNameplateInRenderDistance = new лу(forgeHooksClass, "onGuiKeyPressedPost");
      forgeHooksClientLoadEntityShader = new лу(forgeHooksClass, "onGuiKeyReleasedPre");
      forgeHooksClientOnCameraSetup = new лу(forgeHooksClass, "onGuiKeyReleasedPost");
      forgeHooksClientOnDrawBlockHighlight = new лу(forgeHooksClass, "onScreenshot");
      forgeHooksClientOnFogRender = new лу(forgeHooksClass, "onTextureStitchedPre");
      forgeHooksClientOnGuiCharTypedPre = new лу(forgeHooksClass, "onTextureStitchedPost");
      forgeHooksClientOnGuiCharTypedPost = new лу(
         forgeHooksClass, "renderMainMenu", new Class[]{MainMenuScreen.class, MatrixStack.class, бщ.class, int.class, int.class, int.class}
      );
      forgeHooksClientOnGuiKeyPressedPre = new лу(forgeHooksClass, "renderSpecificFirstPersonHand");
      forgeHooksClientOnGuiKeyPressedPost = new лу(forgeHooksClass, "setRenderLayer");
      forgeHooksClientOnGuiKeyReleasedPre = new лу(forgeHooksClass, "shouldCauseReequipAnimation");
      forgeHooksClientClass = new ReflectClass("net.minecraftforge.common.ForgeConfig");
      forgeConfigClientField = new Мю(forgeHooksClientClass, "CLIENT");
      forgeConfigClass = new ReflectClass("net.minecraftforge.common.ForgeConfig$Client");
      forgeLightPipelineEnabledField = new Мю(forgeConfigClass, "forgeLightPipelineEnabled");
      useCombinedDepthStencilAttachmentField = new Мю(forgeConfigClass, "useCombinedDepthStencilAttachment");
      field_Lsg17 = new ReflectClass("net.minecraftforge.common.ForgeConfigSpec");
      forgeConfigSpecChildConfigField = new Мю(field_Lsg17, "childConfig");
      forgeConfigClientClass = new ReflectClass("net.minecraftforge.common.ForgeConfigSpec$ConfigValue");
      configValueDefaultSupplierField = new Мю(forgeConfigClientClass, "defaultSupplier");
      configValueSpecField = new Мю(forgeConfigClientClass, "spec");
      configValueGet = new лу(forgeConfigClientClass, "get");
      forgeConfigSpecClass = new ReflectClass(чы.class);
      chunkGetWorldForge = new лу(forgeConfigSpecClass, "getWorldForge");
      field_Lsg18 = new ReflectClass("net.minecraftforge.common.extensions.IForgeItem");
      iForgeItemGetDurabilityForDisplay = new лу(field_Lsg18, "getDurabilityForDisplay");
      iForgeItemGetEquipmentSlot = new лу(field_Lsg18, "getEquipmentSlot");
      iForgeItemGetFontRenderer = new лу(field_Lsg18, "getFontRenderer");
      iForgeItemGetItemStackTileEntityRenderer = new лу(field_Lsg18, "getItemStackTileEntityRenderer");
      iForgeItemGetRGBDurabilityForDisplay = new лу(field_Lsg18, "getRGBDurabilityForDisplay");
      iForgeItemIsDamageable = new лу(field_Lsg18, "isDamageable", new Class[]{мЕ.class});
      iForgeItemIsShield = new лу(field_Lsg18, "isShield");
      iForgeItemOnEntitySwing = new лу(field_Lsg18, "onEntitySwing");
      iForgeItemShouldCauseReequipAnimation = new лу(field_Lsg18, "shouldCauseReequipAnimation");
      iForgeItemShowDurabilityBar = new лу(field_Lsg18, "showDurabilityBar");
      field_Lsg19 = new ReflectClass("net.minecraftforge.common.extensions.IForgeItemStack");
      iForgeItemStackCanDisableShield = new лу(field_Lsg19, "canDisableShield");
      iForgeItemStackGetEquipmentSlot = new лу(field_Lsg19, "getEquipmentSlot");
      iForgeItemStackGetShareTag = new лу(field_Lsg19, "getShareTag");
      iForgeItemStackGetHighlightTip = new лу(field_Lsg19, "getHighlightTip");
      iForgeItemStackIsShield = new лу(field_Lsg19, "isShield");
      iForgeItemStackReadShareTag = new лу(field_Lsg19, "readShareTag");
      optionalItemClass = new ReflectClass(П_.class);
      optionalItemCreateOptional = optionalItemClass.getMethod("createOptional", new Class[]{до.class});
      forgeI18nClass = new ReflectClass("net.minecraftforge.fml.ForgeI18n");
      forgeI18nLoadLanguageData = new лу(forgeI18nClass, "loadLanguageData");
      keyBindingClass = new ReflectClass(иЖ.class);
      keyBindingSetKeyConflictContext = new лу(keyBindingClass, "setKeyConflictContext");
      keyBindingSetKeyModifierAndCode = new лу(keyBindingClass, "setKeyModifierAndCode");
      keyBindingGetKeyModifier = new лу(keyBindingClass, "getKeyModifier");
      iForgeEffectInstanceClass = new ReflectClass("net.minecraftforge.common.extensions.IForgeEffectInstance");
      iForgeEffectInstanceIsCurativeItem = new лу(iForgeEffectInstanceClass, "isCurativeItem");
      iForgeEffectInstanceShouldRenderHUD = new лу(iForgeEffectInstanceClass, "shouldRenderHUD");
      iForgeEffectInstanceRenderHUDEffect = iForgeEffectInstanceClass.getMethodByName("renderHUDEffect");
      field_Lsg20 = new ReflectClass("net.minecraftforge.registries.ForgeRegistryEntry");
      forgeRegistryEntryGetRegistryName = new лу(field_Lsg20, "getRegistryName");
      forgeRegistryEntryClass = new ReflectClass(2е.class);
      blockCanRenderInLayerBlockState = new лу(forgeRegistryEntryClass, "canRenderInLayer", new Class[]{йщ.class, Аж.class});
      blockCanRenderInLayerItemStack = new лу(forgeRegistryEntryClass, "canRenderInLayer", new Class[]{Сй.class, Аж.class});
      tickableBlockClass = new ReflectClass(85.class);
      blockEntityCtor = tickableBlockClass.getConstructor(new Class[]{бв.class, int.class, Object.class, boolean.class});
      iForgeBlockStateShouldDisplayFluidOverlay2 = tickableBlockClass.getMethodByName("isForceTicks");
      keyConflictContextClass = new ReflectClass("net.minecraftforge.common.extensions.IForgeTileEntity");
      iForgeBlockStateGetIsAir = new лу(keyConflictContextClass, "getRenderBoundingBox");
      keyConflictContextInGameField = new Мю(
         new ReflectiveFieldFinder(Вг.class, new Class[]{List.class}, Set.class, new Class[]{Thread.class}, "World.tileEntitiesToBeRemoved")
      );
      keyModifierClass = new ReflectClass(гС.class);
      keyModifierValueFromString = keyModifierClass.getMethodByName("getCloudRenderHandler");
      iForgeEntityIsMultipartEntity2 = keyModifierClass.getMethodByName("getSkyRenderHandler");
      iForgeEntityGetParts2 = keyModifierClass.getMethodByName("getWeatherParticleRenderHandler");
      iForgeEntityOnAddedToWorld2 = keyModifierClass.getMethodByName("getWeatherRenderHandler");
      iRenderHandlerClass = new ReflectClass("net.minecraftforge.client.IRenderHandler");
      iRenderHandlerRender = new лу(iRenderHandlerClass, "render");
      itemModelMesherForgeClass = new ReflectClass("net.minecraftforge.client.ItemModelMesherForge");
      itemModelMesherForgeCtor = new ReflectorConstructor(itemModelMesherForgeClass, new Class[]{3Х.class});
      keyConflictContextEnum = new ReflectClass("net.minecraftforge.client.settings.KeyConflictContext");
      keyConflictContextInGameValue = new Мю(keyConflictContextEnum, "IN_GAME");
      keyModifierEnumClass = new ReflectClass("net.minecraftforge.client.settings.KeyModifier");
      keyModifierValueFromString2 = new лу(keyModifierEnumClass, "valueFromString");
      keyModifierNoneField = new Мю(keyModifierEnumClass, "NONE");
      launchClass = new ReflectClass("net.minecraft.launchwrapper.Launch");
      launchBlackboard = new Мю(launchClass, "blackboard");
      lightUtilClass = new ReflectClass("net.minecraftforge.client.model.pipeline.LightUtil");
      lightUtilItemConsumer = new Мю(lightUtilClass, "itemConsumer");
      lightUtilTessellator = new Мю(lightUtilClass, "tessellator");
      lightUtilPutBakedQuad = new лу(lightUtilClass, "putBakedQuad");
      loaderClass = new ReflectClass("net.minecraftforge.fml.common.Loader");
      loaderGetActiveModList = new лу(loaderClass, "getActiveModList");
      loaderInstance = new лу(loaderClass, "instance");
      minecraftForgeClass = new ReflectClass("net.minecraftforge.common.MinecraftForge");
      field_Lsg21 = new Мю(minecraftForgeClass, "EVENT_BUS");
      minecraftForgeClientClass = new ReflectClass("net.minecraftforge.client.MinecraftForgeClient");
      minecraftForgeClientGetImageLayer = new лу(minecraftForgeClientClass, "getImageLayer");
      modContainerClass = new ReflectClass("net.minecraftforge.fml.common.ModContainer");
      modContainerGetModId = new лу(modContainerClass, "getModId");
      modelLoaderRegistryClass = new ReflectClass("net.minecraftforge.client.model.ModelLoaderRegistry");
      modelLoaderRegistryOnModelLoadingStart = modelLoaderRegistryClass.getMethodByName("onModelLoadingStart");
      modListScreenClass = new ReflectClass("net.minecraftforge.fml.client.gui.screen.ModListScreen");
      modListScreenCtor = new ReflectorConstructor(modListScreenClass, new Class[]{мн.class});
      notificationModUpdateScreenClass = new ReflectClass("net.minecraftforge.client.gui.NotificationModUpdateScreen");
      notificationModUpdateScreenInit = new лу(notificationModUpdateScreenClass, "init", new Class[]{MainMenuScreen.class, 西弟.class});
      partEntityClass = new ReflectClass("net.minecraftforge.entity.PartEntity");
      playSoundAtEntityEventClass = new ReflectClass("net.minecraftforge.event.entity.PlaySoundAtEntityEvent");
      playSoundAtEntityEventGetSound = new лу(playSoundAtEntityEventClass, "getSound");
      playSoundAtEntityEventGetCategory = new лу(playSoundAtEntityEventClass, "getCategory");
      playSoundAtEntityEventGetVolume = new лу(playSoundAtEntityEventClass, "getVolume");
      overlayTypeClass = new ReflectClass("net.minecraftforge.client.event.RenderBlockOverlayEvent$OverlayType");
      overlayTypeBlockField = new Мю(overlayTypeClass, "BLOCK");
      renderingRegistryClass = new ReflectClass("net.minecraftforge.fml.client.registry.RenderingRegistry");
      renderingRegistryLoadEntityRenderers = new лу(renderingRegistryClass, "loadEntityRenderers", new Class[]{西_.class});
      renderGameOverlayBossInfoClass = new ReflectClass("net.minecraftforge.client.event.RenderGameOverlayEvent$BossInfo");
      renderGameOverlayBossInfoGetIncrement = renderGameOverlayBossInfoClass.getMethodByName("getIncrement");
      renderItemInFrameEventClass = new ReflectClass("net.minecraftforge.client.event.RenderItemInFrameEvent");
      renderItemInFrameEventCtor = new ReflectorConstructor(
         renderItemInFrameEventClass, new Class[]{必п.class, 弟Р.class, MatrixStack.class, ЫК.class, int.class}
      );
      renderLivingEventPreClass = new ReflectClass("net.minecraftforge.client.event.RenderLivingEvent$Pre");
      renderLivingEventPreCtor = new ReflectorConstructor(
         renderLivingEventPreClass, new Class[]{ск.class, ци.class, float.class, MatrixStack.class, ЫК.class, int.class}
      );
      renderLivingEventPostClass = new ReflectClass("net.minecraftforge.client.event.RenderLivingEvent$Post");
      renderLivingEventPostCtor = new ReflectorConstructor(
         renderLivingEventPostClass, new Class[]{ск.class, ци.class, float.class, MatrixStack.class, ЫК.class, int.class}
      );
      renderNameplateEventClass = new ReflectClass("net.minecraftforge.client.event.RenderNameplateEvent");
      field_Lsg22 = new ReflectorConstructor(
         renderNameplateEventClass, new Class[]{ЪЮ.class, щЖ.class, рщ.class, MatrixStack.class, ЫК.class, int.class, float.class}
      );
      renderNameplateEventGetContent = new лу(renderNameplateEventClass, "getContent");
      screenshotEventClass = new ReflectClass("net.minecraftforge.client.event.ScreenshotEvent");
      screenshotEventGetCancelMessage = new лу(screenshotEventClass, "getCancelMessage");
      screenshotEventGetScreenshotFile = new лу(screenshotEventClass, "getScreenshotFile");
      screenshotEventGetResultMessage = new лу(screenshotEventClass, "getResultMessage");
      serverLifecycleHooksClass = new ReflectClass("net.minecraftforge.fml.server.ServerLifecycleHooks");
      serverLifecycleHooksHandleAboutToStart = new лу(serverLifecycleHooksClass, "handleServerAboutToStart");
      serverLifecycleHooksHandleStarting = new лу(serverLifecycleHooksClass, "handleServerStarting");
      worldEventLoadClass = new ReflectClass("net.minecraftforge.event.world.WorldEvent$Load");
      worldEventLoadCtor = new ReflectorConstructor(worldEventLoadClass, new Class[]{西Б.class});
      isVanillaLoaded = checkAvailability("*** Reflector Vanilla ***");
      abstractClientPlayerClass = new ReflectClass(нр.class);
      abstractClientPlayerSkinLocationField = new Мю(abstractClientPlayerClass, чщ.class);
      iInventoryClass = new ReflectClass(Щъ.class);
      iInventorySlotField = new Мю(iInventoryClass, Бъ.class);
      playerInventoryClass = new ReflectClass(УЧ.class);
      playerInventorySelectedField = new Мю(playerInventoryClass, УД.class);
      mainMenuScreenClass = new ReflectClass(MainMenuScreen.class);
      field_Lsg23 = new Мю(mainMenuScreenClass, String.class);
      languageManagerClass = new ReflectClass(ь6.class);
      mainMenuScreenTitleField = new Мю(languageManagerClass, Map.class);
      profilerClass = new ReflectClass(Ыю.class);
      field_Lsg24 = new Мю(profilerClass, Ж诶.class);
      gameRendererClass = new ReflectClass(чи.class);
      languageManagerLanguagesField = new Мю(gameRendererClass, Ж诶.class);
      screenClass = new ReflectClass(1O.class);
      field_Lsg25 = new Мю(screenClass, гь.class);
      worldRendererClass = new ReflectClass(西ж.class);
      gameRendererFramebufferField = new Мю(new ReflectiveFieldFinder(西ж.class, new Class[]{НЙ.class}, int.class, new Class[]{String.class}, "debugFPS"));
      gameRendererScreenField = new Мю(worldRendererClass, Щ.class);
      biomeClass = new ReflectClass(Ил.class);
      worldRendererChunkInfoList = new Мю(biomeClass, ЭЩ.class);
      minecraftClass = new ReflectClass(7Х.class);
      minecraftDataWatcherEnumGroup = new ReflectArrayField(minecraftClass, ЭЩ.class, 4);
      renderChunkClass = new ReflectClass(ТХ.class);
      renderChunkCompiledChunkEnumGroup = new ReflectArrayField(renderChunkClass, ЭЩ.class, 6);
      chunkRenderTypeSetClass = new ReflectClass(ЬМ.class);
      chunkRenderTypeSetEnumGroup = new ReflectArrayField(chunkRenderTypeSetClass, ЭЩ.class, 10);
      visGraphClass = new ReflectClass(Х7.class);
      field_Lsg26 = new Мю(visGraphClass, ЭЩ.class);
      biomeRainfallField = new Мю(visGraphClass, ЭЩ[].class);
      chunkRenderWorkerClass = new ReflectClass(рн.class);
      chunkRenderWorkerEnumGroup = new ReflectArrayField(chunkRenderWorkerClass, ЭЩ.class, 9);
      vertexBufferClass = new ReflectClass(УД.class);
      vertexBufferEnumGroup = new ReflectArrayField(vertexBufferClass, ЭЩ.class, 7);
      biomeTemperatureField = new Мю(vertexBufferClass, List.class);
      renderChunkCompiledClass = new ReflectClass(оЕ.class);
      renderChunkCompiledEnumGroup = new ReflectArrayField(renderChunkCompiledClass, ЭЩ.class, 8);
      blockRenderLayerClass = new ReflectClass(Тю.class);
      blockRenderLayerEnumGroup = new ReflectArrayField(blockRenderLayerClass, ЭЩ.class, 7);
      entityRendererClass = new ReflectClass(Фб.class);
      entityRendererEnumGroup = new ReflectArrayField(entityRendererClass, ЭЩ.class, 7);
      modelRendererClass = new ReflectClass(Бъ.class);
      modelRendererEnumGroup = new ReflectArrayField(modelRendererClass, ЭЩ.class, 20);
      iEntityClass = new ReflectClass(иъ.class);
      iEntityEnumGroup = new ReflectArrayField(iEntityClass, ЭЩ.class, 3);
      renderChunkDispatcherClass = new ReflectClass(Ае.class);
      fluidAttributesColorField = new Мю(renderChunkDispatcherClass, ЭЩ[].class);
      bufferBuilderClass = new ReflectClass(рР.class);
      bufferBuilderEnumGroup = new ReflectArrayField(bufferBuilderClass, ЭЩ.class, 3);
      levelRendererClass = new ReflectClass(Ш7.class);
      lightUtilItemConsumer2 = new Мю(levelRendererClass, ЭЩ.class, 0);
      lightUtilTessellator2 = new Мю(levelRendererClass, ЭЩ.class, 1);
      field_Lsg27 = new Мю(levelRendererClass, ЭЩ[].class, 0);
      lightUtilItemConsumer3 = new Мю(levelRendererClass, ЭЩ[].class, 1);
      renderTargetClass = new ReflectClass(ХИ.class);
      lightUtil2ItemConsumer = new Мю(renderTargetClass, ЭЩ.class, 0);
      lightUtil2Tessellator = new Мю(renderTargetClass, ЭЩ.class, 1);
      chunkBuilderClass = new ReflectClass(ФК.class);
      chunkBuilderEnumGroup = new ReflectArrayField(chunkBuilderClass, ЭЩ.class, 11);
      entitySpellBaseClass = new ReflectClass(8O.class);
      entitySpellEnumGroup = new ReflectArrayField(entitySpellBaseClass, ЭЩ.class, 2);
      itemRendererClass = new ReflectClass(я_.class);
      itemRendererEnumGroup = new ReflectArrayField(itemRendererClass, ЭЩ.class, 8);
      worldBorderClass = new ReflectClass(Юк.class);
      worldBorderEnumGroup = new ReflectArrayField(worldBorderClass, ЭЩ.class, 6);
      endCrystalRendererClass = new ReflectClass(OБ.class);
      endCrystalRendererEnumGroup = new ReflectArrayField(endCrystalRendererClass, ЭЩ.class, 10);
      chunkProviderClass = new ReflectClass(8Ф.class);
      forgeConfigSpecValueField = new Мю(chunkProviderClass, ЭЩ.class);
      playerTabListClass = new ReflectClass(пн.class);
      field_Lsg28 = new Мю(playerTabListClass, 8Ф.class);
      abstractContainerScreenClass = new ReflectClass(гь.class);
      field_Lsg29 = new ReflectArrayField(abstractContainerScreenClass, ЭЩ.class, 8);
      chunkSectionClass = new ReflectClass(6Я.class);
      renderChunkDispatcherRegionsField = new Мю(chunkSectionClass, ЭЩ.class);
      renderChunkRegionClass = new ReflectClass(юс.class);
      chunkProviderLoadedChunksField = new Мю(renderChunkRegionClass, ЭЩ[].class);
      inventoryScreenClass = new ReflectClass(Тб.class);
      field_Lsg30 = new Мю(inventoryScreenClass, ЭЩ.class);
      field_Lsg31 = new Мю(inventoryScreenClass, ЭЩ[].class);
      creativeInventoryScreenClass = new ReflectClass(衣ц.class);
      creativeInventoryScreenEnumGroup = new ReflectArrayField(creativeInventoryScreenClass, ЭЩ.class, 8);
      renderChunkTypeClass = new ReflectClass(ТЯ.class);
      renderChunkTypeEnumGroup = new ReflectArrayField(renderChunkTypeClass, ЭЩ.class, 7);
      sectionFaceClass = new ReflectClass(дс.class);
      sectionFaceEnumGroup = new ReflectArrayField(sectionFaceClass, ЭЩ.class, 11);
      frustumClass = new ReflectClass(Эх.class);
      frustumEnumGroup = new ReflectArrayField(frustumClass, ЭЩ.class, 13);
      modelPartClass = new ReflectClass(иК.class);
      field_Lsg32 = new ReflectArrayField(modelPartClass, ЭЩ.class, 11);
      modelPart2Class = new ReflectClass(Пт.class);
      modelPartEnumGroup = new ReflectArrayField(modelPart2Class, ЭЩ.class, 6);
      entityDataManagerClass = new ReflectClass(ЭЛ.class);
      field_Lsg33 = new ReflectArrayField(entityDataManagerClass, ЭЩ.class, 6);
      overlayTextureClass = new ReflectClass(诶Н.class);
      overlayTextureEnumGroup = new ReflectArrayField(overlayTextureClass, ЭЩ.class, 12);
      renderStateShardClass = new ReflectClass(Ъ2.class);
      field_Lsg34 = new ReflectArrayField(renderStateShardClass, ЭЩ.class, 8);
      resourceLocationClass = new ReflectClass(яЕ.class);
      resourceLocationEnumGroup = new ReflectArrayField(resourceLocationClass, ЭЩ.class, 5);
      blockEntityRenderDispatcherClass = new ReflectClass(ОВ.class);
      blockEntityRenderDispatcherEnumGroup = new ReflectArrayField(blockEntityRenderDispatcherClass, ЭЩ.class, 3);
      multiLayerModelClass = new ReflectClass(1Ь.class);
      multiLayerModelEntityDataField = new Мю(multiLayerModelClass, ЭЩ.class);
      blockStateModelClass = new ReflectClass(弟_.class);
      blockStateModelEnumGroup = new ReflectArrayField(blockStateModelClass, ЭЩ.class, 2);
      smoothLightingPipelineClass = new ReflectClass(гы.class);
      smoothLightingPipelineEntityDataField = new Мю(smoothLightingPipelineClass, ЭЩ.class);
      shaderClass = new ReflectClass(КЫ.class);
      shaderEntityDataField = new Мю(shaderClass, ЭЩ[].class, 0);
      shaderEntityData2Field = new Мю(shaderClass, ЭЩ[].class, 1);
      biomeGenerationSettingsClass = new ReflectClass(оь.class);
      field_Lsg35 = new ReflectArrayField(biomeGenerationSettingsClass, ЭЩ.class, 4);
      fixedMaterialProviderClass = new ReflectClass(уД.class);
      fixedMaterialProviderEnumGroup = new ReflectArrayField(fixedMaterialProviderClass, ЭЩ.class, 5);
      multiPlayerGameModeClass = new ReflectClass(OН.class);
      multiPlayerGameModeEnumGroup = new ReflectArrayField(multiPlayerGameModeClass, ЭЩ.class, 11);
      textureAtlasSpriteClass = new ReflectClass(ХO.class);
      field_Lsg36 = new Мю(textureAtlasSpriteClass, ЭЩ.class);
      textureAtlasSpriteEntityData1 = new Мю(textureAtlasSpriteClass, ЭЩ[].class);
      soundSystemClass = new ReflectClass(ч诶.class);
      soundSystemEnumGroup = new ReflectArrayField(soundSystemClass, ЭЩ.class, 9);
      particleEngineClass = new ReflectClass(ЦБ.class);
      particleEngineProvidersField = new Мю(particleEngineClass, ЭЩ.class);
      levelChunkClass = new ReflectClass(йо.class);
      levelChunkEnumGroup = new ReflectArrayField(levelChunkClass, ЭЩ.class, 5);
      particleClass = new ReflectClass(ЛП.class);
      particleEnumGroup = new ReflectArrayField(particleClass, ЭЩ.class, 6);
      abstractArrowClass = new ReflectClass(аД.class);
      abstractArrowEntityDataField = new Мю(abstractArrowClass, ЭЩ.class, 0);
      clientChunkProviderClass = new ReflectClass(弟З.class);
      entityAbstractArrowField = new Мю(clientChunkProviderClass, ЭЩ.class, 0);
      entityAbstractArrowField2 = new Мю(clientChunkProviderClass, ЭЩ.class, 1);
      clientEntityClass = new ReflectClass(Яд.class);
      field_Lsg37 = new ReflectArrayField(clientEntityClass, ЭЩ.class, 9);
      clientEntityClass2 = new ReflectClass(ыЯ.class);
      abstractClientPlayerUrlField = new Мю(clientEntityClass2, ЭЩ.class, 0);
      abstractClientPlayerClass2 = new ReflectClass(СШ.class);
      abstractClientPlayerTextureLocField = new Мю(abstractClientPlayerClass2, ЭЩ[].class, 0);
      abstractClientPlayerSkinTypeField = new Мю(abstractClientPlayerClass2, ЭЩ[].class, 1);
      optiFineResourceManagerClass = new ReflectClass(3Н.class);
      optiFineResourceManagerEnumGroup = new ReflectArrayField(optiFineResourceManagerClass, ЭЩ.class, 10);
      chunkRenderClass = OptiFineForgeCompat.getOptiFineResourceLocator();
      optiFineGetResourceStream = new лу(chunkRenderClass, "getOptiFineResourceStream");
      resourcePackManagerClass = new ReflectClass(4Р.class);
      resourcePackManagerPacksField = new Мю(resourcePackManagerClass, Фз.class);
      sortedArraySetClass = new ReflectClass(Oэ.class);
      sortedArraySetEntityField = new Мю(sortedArraySetClass, рР.class);
      minecraftClass2 = new ReflectClass(ЧА.class);
      minecraftServerField = new Мю(minecraftClass2, 6Я.class);
      chunkMapClass = new ReflectClass(Ш6.class);
      chunkMapUpdatingChunkField = new Мю(chunkMapClass, Пт.class);
      chunkMapPendingUnloadsField = new Мю(chunkMapClass, иК.class);
      chunkMapTrackedEntitiesField = new Мю(chunkMapClass, Эх.class);
      serverLevelClass = new ReflectClass(уl.class);
      serverLevelEntityStorageField = new Мю(serverLevelClass, Щ8.class);
      levelClass = new ReflectClass(7У.class);
      levelEntityStorageField = new Мю(levelClass, 1Ь.class);
      levelRendererClass2 = new ReflectClass(з必.class);
      levelRendererFrustumField = new Мю(levelRendererClass2, ЦБ.class);
      persistentEntitySectionManagerClass = new ReflectClass(Ум.class);
      minecraftKeymappingField = new Мю(persistentEntitySectionManagerClass, йо.class);
      persistentEntitySectionManagerPendingField = new Мю(persistentEntitySectionManagerClass, ЛП.class);
      entitySectionStorageClass = new ReflectClass(СМ.class);
      entitySectionStorageSectionsField = new Мю(entitySectionStorageClass, гы.class);
      longToObjectHashMapClass = new ReflectClass(8ц.class);
      longToObjectHashMapEnumGroup = new ReflectArrayField(longToObjectHashMapClass, ЭЩ.class, 3);
      entitySectionClass = new ReflectClass(кг.class);
      entitySectionStorageField = new Мю(entitySectionClass, ЭЩ.class, 0);
      entitySectionClassifyField = new Мю(entitySectionClass, ЭЩ.class, 1);
      entitySectionStorageAllField = new Мю(entitySectionClass, ЭЩ[].class);
      layeredDrainableClass = new ReflectClass(цб.class);
      layeredDrainableField = new Мю(layeredDrainableClass, ЭЩ.class);
      packRepositoryClass = new ReflectClass(Цз.class);
      packRepositoryPacksField = new Мю(packRepositoryClass, щЖ.class);
      tickingTracker2Class = new ReflectClass(Фы.class);
      tickingTracker2EnumGroup = new ReflectArrayField(tickingTracker2Class, ЭЩ.class, 9);
      gameRendererClass2 = new ReflectClass(Н弟.class);
      gameRendererEnumGroup = new ReflectArrayField(gameRendererClass2, ЭЩ.class, 4);
      clientChunkCacheClass = new ReflectClass(ге.class);
      clientChunkCacheStorageField = new Мю(clientChunkCacheClass, УД.class);
      minecraftForgeEventBusClass = new ReflectClass(66.class);
      clientChunkCacheStorageField2 = new Мю(minecraftForgeEventBusClass, УД.class);
      forgeMinecraftEventBusClass = new ReflectClass(АЖ.class);
      forgeMinecraftEventBusFreeField = new Мю(forgeMinecraftEventBusClass, ОВ.class);
      levelEntityStorageClass = new ReflectClass(Ищ.class);
      levelEntityStorageChunksField = new Мю(levelEntityStorageClass, 弟_.class);
      tagContainerClass = new ReflectClass(БТ.class);
      tagContainerTagsField = new Мю(tagContainerClass, Map.class, 0);
   }

   public static void invokeVoid(Object var0, лу var1, Object... var2) {
      if (var0 != null) {
         Method var3 = var1.7();
         if (var3 != null) {
            var3.invoke(var0, var2);
         }
      }
   }

   public static long invokeStaticLong(лу var0, Object... var1) {
      Method var2 = var0.7();
      if (var2 == null) {
         return 0L;
      } else {
         Long var3 = (Long)var2.invoke(null, var1);
         return var3;
      }
   }

   private static void logMethodInvocation(boolean var0, String var1, лу var2, Object[] var3) {
      String var4 = var2.7().getDeclaringClass().getName();
      String var5 = var2.7().getName();
      String var6 = "";
      if (var0) {
         var6 = " static";
      }

      OptiFineLogger.info(var1 + var6 + " " + var4 + "." + var5 + "(" + ArrayUtil.objectArrayToString(var3) + ")");
   }

   public static boolean getFieldBoolean(Object var0, Мю var1, boolean var2) {
      Field var3 = var1.1();
      return var3 == null ? var2 : var3.getBoolean(var0);
   }

   public static boolean setFieldInt(Object var0, Мю var1, int var2) {
      Field var3 = var1.1();
      if (var3 == null) {
         return false;
      } else {
         var3.setInt(var0, var2);
         return true;
      }
   }

   private static void logFieldAccess(boolean var0, String var1, Мю var2, Object var3) {
      String var4 = var2.1().getDeclaringClass().getName();
      String var5 = var2.1().getName();
      String var6 = "";
      if (var0) {
         var6 = " static";
      }

      OptiFineLogger.info(var1 + var6 + " " + var4 + "." + var5 + " => " + var3);
   }

   public static int invokeStaticInt(лу var0, Object... var1) {
      Method var2 = var0.7();
      if (var2 == null) {
         return 0;
      } else {
         Integer var3 = (Integer)var2.invoke(null, var1);
         return var3;
      }
   }

   public static boolean setField(Object var0, Мю var1, Object var2) {
      Field var3 = var1.1();
      if (var3 == null) {
         return false;
      } else {
         var3.set(var0, var2);
         return true;
      }
   }

   public static float invokeStaticFloat(лу var0, Object... var1) {
      Method var2 = var0.7();
      if (var2 == null) {
         return 0.0F;
      } else {
         Float var3 = (Float)var2.invoke(null, var1);
         return var3;
      }
   }

   private static void handleConstructorException(Throwable var0, ReflectorConstructor var1, Object[] var2) {
      if (var0 instanceof InvocationTargetException) {
         OptiFineLogger.error("", var0);
      } else {
         OptiFineLogger.warn("*** Exception outside of constructor ***");
         OptiFineLogger.warn("Constructor deactivated: " + var1.method5767());
         var1.invalidate();
         if (var0 instanceof IllegalArgumentException) {
            OptiFineLogger.warn("*** IllegalArgumentException ***");
            OptiFineLogger.warn("Constructor: " + var1.method5767());
            OptiFineLogger.warn("Parameter classes: " + ArrayUtil.objectArrayToString(getParamTypes(var2)));
            OptiFineLogger.warn("Parameters: " + ArrayUtil.objectArrayToString(var2));
         }

         OptiFineLogger.warn("", var0);
      }
   }

   private static void logMethodResult(boolean var0, String var1, лу var2, Object[] var3, Object var4) {
      String var5 = var2.7().getDeclaringClass().getName();
      String var6 = var2.7().getName();
      String var7 = "";
      if (var0) {
         var7 = " static";
      }

      OptiFineLogger.info(var1 + var7 + " " + var5 + "." + var6 + "(" + ArrayUtil.objectArrayToString(var3) + ") => " + var4);
   }

   public static double invokeDouble(Object var0, лу var1, Object... var2) {
      Method var3 = var1.7();
      if (var3 == null) {
         return 0.0;
      } else {
         Double var4 = (Double)var3.invoke(var0, var2);
         return var4;
      }
   }

   public static void invokeStaticVoid(лу var0, Object... var1) {
      Method var2 = var0.7();
      if (var2 != null) {
         var2.invoke(null, var1);
      }
   }

   public static boolean newInstanceBoolean(ReflectorConstructor var0, Object... var1) {
      Object var2 = newInstance(var0, var1);
      return var2 == null ? false : postForgeEvent(var2);
   }

   public static double invokeStaticDouble(лу var0, Object... var1) {
      Method var2 = var0.7();
      if (var2 == null) {
         return 0.0;
      } else {
         Double var3 = (Double)var2.invoke(null, var1);
         return var3;
      }
   }

   public static Object newInstance(ReflectorConstructor var0, Object... var1) {
      Constructor var2 = var0.method5767();
      return var2 == null ? null : var2.newInstance(var1);
   }

   public static boolean postForgeEvent(Object var0) {
      if (var0 == null) {
         return false;
      } else {
         Object var1 = getStaticField(field_Lsg21);
         if (var1 == null) {
            return false;
         } else {
            Object var2 = invokeObject(var1, field_Lsg5, var0);
            if (!(var2 instanceof Boolean)) {
               return false;
            } else {
               Boolean var3 = (Boolean)var2;
               return var3;
            }
         }
      }
   }

   public static float invokeFloat(Object var0, лу var1, Object... var2) {
      Method var3 = var1.7();
      if (var3 == null) {
         return 0.0F;
      } else {
         Float var4 = (Float)var3.invoke(var0, var2);
         return var4;
      }
   }

   public static boolean setStaticFieldInt(Мю var0, int var1) {
      return setFieldInt(null, var0, var1);
   }

   private static void handleMethodException(Throwable var0, Object var1, лу var2, Object[] var3) {
      if (var0 instanceof InvocationTargetException) {
         Throwable var4 = var0.getCause();
         if (var4 instanceof RuntimeException) {
            RuntimeException var5 = (RuntimeException)var4;
            throw var5;
         }

         OptiFineLogger.error("", var0);
      } else {
         OptiFineLogger.warn("*** Exception outside of method ***");
         OptiFineLogger.warn("Method deactivated: " + var2.7());
         var2.34();
         if (var0 instanceof IllegalArgumentException) {
            OptiFineLogger.warn("*** IllegalArgumentException ***");
            OptiFineLogger.warn("Method: " + var2.7());
            OptiFineLogger.warn("Object: " + var1);
            OptiFineLogger.warn("Parameter classes: " + ArrayUtil.objectArrayToString(getParamTypes(var3)));
            OptiFineLogger.warn("Parameters: " + ArrayUtil.objectArrayToString(var3));
         }

         OptiFineLogger.warn("", var0);
      }
   }

   private static Мю[] createFieldArray(ReflectClass var0, Class var1, int var2) {
      Мю[] var3 = new Мю[var2];

      for (int var4 = 0; var4 < var3.length; var4++) {
         var3[var4] = new Мю(var0, var1, var4);
      }

      return var3;
   }

   public static int getFieldIntDefault(Object var0, Мю var1, int var2) {
      Field var3 = var1.1();
      return var3 == null ? var2 : var3.getInt(var0);
   }

   private static boolean checkAvailability(String var0) {
      OptiFineLogMessage var2 = new OptiFineLogMessage(var0);
      KeybindListenerList.method4608(var2);
      return true;
   }

   public static String invokeString(Object var0, лу var1, Object... var2) {
      Method var3 = var1.7();
      return var3 == null ? null : (String)var3.invoke(var0, var2);
   }

   public static Object getEnumGroupFieldOnObject(Object var0, ReflectArrayField var1, int var2) {
      Мю var3 = var1.getFieldAccessor(var2);
      return var3 == null ? null : getField(var0, var3);
   }
}
