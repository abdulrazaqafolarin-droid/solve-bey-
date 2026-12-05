package com.qonversion.android.sdk.internal;

import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.qonversion.android.sdk.Qonversion;
import com.qonversion.android.sdk.dto.QAttributionProvider;
import com.qonversion.android.sdk.dto.QPurchaseOptions;
import com.qonversion.android.sdk.dto.QPurchaseResult;
import com.qonversion.android.sdk.dto.QPurchaseResultStatus;
import com.qonversion.android.sdk.dto.QRemoteConfig;
import com.qonversion.android.sdk.dto.QRemoteConfigList;
import com.qonversion.android.sdk.dto.QUser;
import com.qonversion.android.sdk.dto.QonversionError;
import com.qonversion.android.sdk.dto.QonversionErrorCode;
import com.qonversion.android.sdk.dto.eligibility.QEligibility;
import com.qonversion.android.sdk.dto.entitlements.QEntitlement;
import com.qonversion.android.sdk.dto.offerings.QOfferings;
import com.qonversion.android.sdk.dto.products.QProduct;
import com.qonversion.android.sdk.dto.properties.QUserPropertyKey;
import com.qonversion.android.sdk.dto.redemption.ReissueResult;
import com.qonversion.android.sdk.internal.api.RequestTrigger;
import com.qonversion.android.sdk.internal.di.QDependencyInjector;
import com.qonversion.android.sdk.internal.dto.purchase.PurchaseOptionsInternal;
import com.qonversion.android.sdk.internal.logger.ConsoleLogger;
import com.qonversion.android.sdk.internal.logger.ExceptionManager;
import com.qonversion.android.sdk.internal.logger.QExceptionManager;
import com.qonversion.android.sdk.internal.provider.AppStateProvider;
import com.qonversion.android.sdk.internal.redemption.RedemptionManager;
import com.qonversion.android.sdk.internal.repository.QRepository;
import com.qonversion.android.sdk.internal.services.QFallbacksService;
import com.qonversion.android.sdk.internal.services.QUserInfoService;
import com.qonversion.android.sdk.internal.storage.Cache;
import com.qonversion.android.sdk.internal.storage.LaunchResultCacheWrapper;
import com.qonversion.android.sdk.internal.storage.PurchasesCache;
import com.qonversion.android.sdk.internal.storage.SharedPreferencesCache;
import com.qonversion.android.sdk.listeners.QDeferredPurchasesListener;
import com.qonversion.android.sdk.listeners.QEntitlementsUpdateListener;
import com.qonversion.android.sdk.listeners.QonversionEligibilityCallback;
import com.qonversion.android.sdk.listeners.QonversionEmptyCallback;
import com.qonversion.android.sdk.listeners.QonversionEntitlementsCallback;
import com.qonversion.android.sdk.listeners.QonversionExperimentAttachCallback;
import com.qonversion.android.sdk.listeners.QonversionOfferingsCallback;
import com.qonversion.android.sdk.listeners.QonversionProductsCallback;
import com.qonversion.android.sdk.listeners.QonversionPurchaseCallback;
import com.qonversion.android.sdk.listeners.QonversionRedemptionCallback;
import com.qonversion.android.sdk.listeners.QonversionReissueCallback;
import com.qonversion.android.sdk.listeners.QonversionRemoteConfigCallback;
import com.qonversion.android.sdk.listeners.QonversionRemoteConfigListCallback;
import com.qonversion.android.sdk.listeners.QonversionRemoteConfigurationAttachCallback;
import com.qonversion.android.sdk.listeners.QonversionUserCallback;
import com.qonversion.android.sdk.listeners.QonversionUserPropertiesCallback;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QonversionInternal.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000²\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ \u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020)H\u0016J\u0018\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020&2\u0006\u0010(\u001a\u00020,H\u0016J$\u0010-\u001a\u00020$2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u0002000/2\u0006\u00101\u001a\u000202H\u0016J\u0010\u00103\u001a\u00020$2\u0006\u0010(\u001a\u000204H\u0016J\u001e\u00105\u001a\u00020$2\f\u00106\u001a\b\u0012\u0004\u0012\u00020&072\u0006\u0010(\u001a\u000208H\u0016J\u0018\u00109\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010(\u001a\u00020)H\u0016J\u0018\u0010:\u001a\u00020$2\u0006\u0010+\u001a\u00020&2\u0006\u0010(\u001a\u00020,H\u0016J\u0010\u0010;\u001a\u00020$2\u0006\u0010(\u001a\u00020<H\u0016J\u0018\u0010=\u001a\u00020$2\u0006\u0010>\u001a\u00020?2\u0006\u0010(\u001a\u00020@H\u0016J\u0010\u0010A\u001a\u00020$2\u0006\u0010B\u001a\u00020&H\u0016J\u0018\u0010A\u001a\u00020$2\u0006\u0010B\u001a\u00020&2\u0006\u0010(\u001a\u00020CH\u0016J\b\u0010D\u001a\u00020$H\u0016J\b\u0010E\u001a\u00020FH\u0016J\u001a\u0010G\u001a\u00020$2\b\u0010H\u001a\u0004\u0018\u00010&2\u0006\u0010(\u001a\u00020IH\u0002J\b\u0010J\u001a\u00020$H\u0016J\u0010\u0010K\u001a\u0002042\u0006\u0010(\u001a\u000204H\u0002J\u0010\u0010L\u001a\u00020M2\u0006\u0010(\u001a\u00020MH\u0002J\u0010\u0010N\u001a\u00020C2\u0006\u0010(\u001a\u00020CH\u0002J\u0010\u0010O\u001a\u00020$2\u0006\u0010(\u001a\u00020PH\u0016J\b\u0010Q\u001a\u00020$H\u0016J\b\u0010R\u001a\u00020$H\u0016J\u0016\u0010S\u001a\u00020$2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020$0UH\u0002J\u0010\u0010V\u001a\u00020$2\u0006\u0010(\u001a\u00020WH\u0016J(\u0010X\u001a\u00020$2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020^2\u0006\u0010(\u001a\u000204H\u0016J*\u0010X\u001a\u00020$2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\\2\b\u0010]\u001a\u0004\u0018\u00010^2\u0006\u0010(\u001a\u00020MH\u0016J \u0010X\u001a\u00020$2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\\2\u0006\u0010(\u001a\u000204H\u0016J \u0010X\u001a\u00020$2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\\2\u0006\u0010(\u001a\u00020MH\u0016J\u0018\u0010_\u001a\u00020$2\u0006\u0010`\u001a\u00020&2\u0006\u0010(\u001a\u00020aH\u0016J\u0010\u0010b\u001a\u00020$2\u0006\u0010(\u001a\u00020IH\u0016J\u0018\u0010b\u001a\u00020$2\u0006\u0010H\u001a\u00020&2\u0006\u0010(\u001a\u00020IH\u0016J\u0010\u0010c\u001a\u00020$2\u0006\u0010(\u001a\u00020dH\u0016J&\u0010c\u001a\u00020$2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020&072\u0006\u0010f\u001a\u00020F2\u0006\u0010(\u001a\u00020dH\u0016J\u0010\u0010g\u001a\u00020$2\u0006\u0010(\u001a\u000204H\u0016J\u0018\u0010h\u001a\u00020$2\u0006\u0010i\u001a\u00020&2\u0006\u0010j\u001a\u00020&H\u0016J\u0010\u0010k\u001a\u00020$2\u0006\u0010l\u001a\u00020mH\u0016J\u0010\u0010n\u001a\u00020$2\u0006\u0010o\u001a\u00020pH\u0016J\u0018\u0010q\u001a\u00020$2\u0006\u0010i\u001a\u00020r2\u0006\u0010j\u001a\u00020&H\u0016J\b\u0010s\u001a\u00020$H\u0017J\b\u0010t\u001a\u00020$H\u0016J(\u0010u\u001a\u00020$2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020^2\u0006\u0010(\u001a\u000204H\u0016J\u0010\u0010v\u001a\u00020$2\u0006\u0010(\u001a\u00020CH\u0016J\u0010\u0010w\u001a\u00020$2\u0006\u0010(\u001a\u00020xH\u0016J\f\u0010y\u001a\u00020M*\u000204H\u0002R\u001a\u0010\t\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006z"}, d2 = {"Lcom/qonversion/android/sdk/internal/QonversionInternal;", "Lcom/qonversion/android/sdk/Qonversion;", "Lcom/qonversion/android/sdk/internal/LifecycleDelegate;", "Lcom/qonversion/android/sdk/internal/provider/AppStateProvider;", "internalConfig", "Lcom/qonversion/android/sdk/internal/InternalConfig;", "application", "Landroid/app/Application;", "(Lcom/qonversion/android/sdk/internal/InternalConfig;Landroid/app/Application;)V", "appState", "Lcom/qonversion/android/sdk/internal/AppState;", "getAppState", "()Lcom/qonversion/android/sdk/internal/AppState;", "setAppState", "(Lcom/qonversion/android/sdk/internal/AppState;)V", "attributionManager", "Lcom/qonversion/android/sdk/internal/QAttributionManager;", "exceptionManager", "Lcom/qonversion/android/sdk/internal/logger/ExceptionManager;", "fallbackService", "Lcom/qonversion/android/sdk/internal/services/QFallbacksService;", "handler", "Landroid/os/Handler;", "logger", "Lcom/qonversion/android/sdk/internal/logger/ConsoleLogger;", "productCenterManager", "Lcom/qonversion/android/sdk/internal/QProductCenterManager;", "redemptionManager", "Lcom/qonversion/android/sdk/internal/redemption/RedemptionManager;", "remoteConfigManager", "Lcom/qonversion/android/sdk/internal/QRemoteConfigManager;", "sharedPreferencesCache", "Lcom/qonversion/android/sdk/internal/storage/SharedPreferencesCache;", "userPropertiesManager", "Lcom/qonversion/android/sdk/internal/QUserPropertiesManager;", "attachUserToExperiment", "", "experimentId", "", "groupId", "callback", "Lcom/qonversion/android/sdk/listeners/QonversionExperimentAttachCallback;", "attachUserToRemoteConfiguration", "remoteConfigurationId", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigurationAttachCallback;", "attribution", JsonStorageKeyNames.DATA_KEY, "", "", "provider", "Lcom/qonversion/android/sdk/dto/QAttributionProvider;", "checkEntitlements", "Lcom/qonversion/android/sdk/listeners/QonversionEntitlementsCallback;", "checkTrialIntroEligibility", "productIds", "", "Lcom/qonversion/android/sdk/listeners/QonversionEligibilityCallback;", "detachUserFromExperiment", "detachUserFromRemoteConfiguration", "forceSendProperties", "Lcom/qonversion/android/sdk/listeners/QonversionEmptyCallback;", "handleRedemptionLink", "uri", "Landroid/net/Uri;", "Lcom/qonversion/android/sdk/listeners/QonversionRedemptionCallback;", "identify", "userId", "Lcom/qonversion/android/sdk/listeners/QonversionUserCallback;", "invalidateRemoteConfigsCache", "isFallbackFileAccessible", "", "loadRemoteConfig", "contextKey", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigCallback;", "logout", "mainEntitlementsCallback", "mainPurchaseResultCallback", "Lcom/qonversion/android/sdk/listeners/QonversionPurchaseCallback;", "mainUserCallback", "offerings", "Lcom/qonversion/android/sdk/listeners/QonversionOfferingsCallback;", "onAppBackground", "onAppForeground", "postToMainThread", "runnable", "Lkotlin/Function0;", "products", "Lcom/qonversion/android/sdk/listeners/QonversionProductsCallback;", "purchase", "context", "Landroid/app/Activity;", "product", "Lcom/qonversion/android/sdk/dto/products/QProduct;", "options", "Lcom/qonversion/android/sdk/dto/QPurchaseOptions;", "reissueRedemption", "email", "Lcom/qonversion/android/sdk/listeners/QonversionReissueCallback;", "remoteConfig", "remoteConfigList", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigListCallback;", "contextKeys", "includeEmptyContextKey", "restore", "setCustomUserProperty", "key", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "setDeferredPurchasesListener", "listener", "Lcom/qonversion/android/sdk/listeners/QDeferredPurchasesListener;", "setEntitlementsUpdateListener", "entitlementsUpdateListener", "Lcom/qonversion/android/sdk/listeners/QEntitlementsUpdateListener;", "setUserProperty", "Lcom/qonversion/android/sdk/dto/properties/QUserPropertyKey;", "syncHistoricalData", "syncPurchases", "updatePurchase", "userInfo", "userProperties", "Lcom/qonversion/android/sdk/listeners/QonversionUserPropertiesCallback;", "toPurchaseResultCallback", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class QonversionInternal implements Qonversion, LifecycleDelegate, AppStateProvider {

    @NotNull
    private AppState appState;

    @NotNull
    private QAttributionManager attributionManager;

    @NotNull
    private ExceptionManager exceptionManager;

    @NotNull
    private QFallbacksService fallbackService;

    @NotNull
    private final Handler handler;

    @NotNull
    private ConsoleLogger logger;

    @NotNull
    private QProductCenterManager productCenterManager;

    @NotNull
    private final RedemptionManager redemptionManager;

    @NotNull
    private QRemoteConfigManager remoteConfigManager;

    @NotNull
    private SharedPreferencesCache sharedPreferencesCache;

    @NotNull
    private QUserPropertiesManager userPropertiesManager;

    public QonversionInternal(@NotNull InternalConfig internalConfig, @NotNull Application application) {
        Intrinsics.checkNotNullParameter(internalConfig, "internalConfig");
        Intrinsics.checkNotNullParameter(application, "application");
        this.logger = new ConsoleLogger();
        this.handler = new Handler(Looper.getMainLooper());
        this.appState = AppState.Background;
        QDependencyInjector qDependencyInjector = QDependencyInjector.INSTANCE;
        qDependencyInjector.buildAppComponent$sdk_release(application, internalConfig, this);
        QExceptionManager qExceptionManagerExceptionManager = qDependencyInjector.getAppComponent$sdk_release().exceptionManager();
        qExceptionManagerExceptionManager.initialize(application);
        this.exceptionManager = qExceptionManagerExceptionManager;
        QRepository qRepositoryRepository = qDependencyInjector.getAppComponent$sdk_release().repository();
        PurchasesCache purchasesCache = qDependencyInjector.getAppComponent$sdk_release().purchasesCache();
        QHandledPurchasesCache qHandledPurchasesCacheHandledPurchasesCache = qDependencyInjector.getAppComponent$sdk_release().handledPurchasesCache();
        LaunchResultCacheWrapper launchResultCacheWrapper = qDependencyInjector.getAppComponent$sdk_release().launchResultCacheWrapper();
        QUserInfoService qUserInfoServiceUserInfoService = qDependencyInjector.getAppComponent$sdk_release().userInfoService();
        QIdentityManager qIdentityManagerIdentityManager = qDependencyInjector.getAppComponent$sdk_release().identityManager();
        this.sharedPreferencesCache = qDependencyInjector.getAppComponent$sdk_release().sharedPreferencesCache();
        internalConfig.setUid(qUserInfoServiceUserInfoService.obtainUserId());
        this.fallbackService = qDependencyInjector.getAppComponent$sdk_release().fallbacksService();
        this.userPropertiesManager = qDependencyInjector.getAppComponent$sdk_release().userPropertiesManager();
        QRemoteConfigManager qRemoteConfigManagerRemoteConfigManager = qDependencyInjector.getAppComponent$sdk_release().remoteConfigManager();
        this.attributionManager = new QAttributionManager(qRepositoryRepository, this);
        QProductCenterManager qProductCenterManagerCreateProductCenterManager = new QonversionFactory(application, this.logger).createProductCenterManager(qRepositoryRepository, purchasesCache, qHandledPurchasesCacheHandledPurchasesCache, launchResultCacheWrapper, qUserInfoServiceUserInfoService, qIdentityManagerIdentityManager, internalConfig, this, qRemoteConfigManagerRemoteConfigManager);
        qRemoteConfigManagerRemoteConfigManager.setUserStateProvider(qProductCenterManagerCreateProductCenterManager);
        this.productCenterManager = qProductCenterManagerCreateProductCenterManager;
        this.remoteConfigManager = qRemoteConfigManagerRemoteConfigManager;
        this.userPropertiesManager.setProductCenterManager$sdk_release(qProductCenterManagerCreateProductCenterManager);
        if (internalConfig.getPrimaryConfig().getSendFbAttribution()) {
            this.userPropertiesManager.sendFacebookAttribution();
        }
        this.remoteConfigManager.setUserPropertiesManager(this.userPropertiesManager);
        final AppLifecycleHandler appLifecycleHandler = new AppLifecycleHandler(this);
        postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal.3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ProcessLifecycleOwner.get().getLifecycle().addObserver(appLifecycleHandler);
            }
        });
        this.redemptionManager = new RedemptionManager(qDependencyInjector.getAppComponent$sdk_release().api(), internalConfig, this.logger, this.sharedPreferencesCache, new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal.4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                QProductCenterManager.launch$default(QonversionInternal.this.productCenterManager, RequestTrigger.ActualizePermissions, null, 2, null);
            }
        });
        QProductCenterManager.launch$default(this.productCenterManager, RequestTrigger.Init, null, 2, null);
    }

    private final void loadRemoteConfig(String contextKey, final QonversionRemoteConfigCallback callback) {
        this.remoteConfigManager.loadRemoteConfig(contextKey, new QonversionRemoteConfigCallback() { // from class: com.qonversion.android.sdk.internal.QonversionInternal.loadRemoteConfig.1
            @Override // com.qonversion.android.sdk.listeners.QonversionRemoteConfigCallback
            public void onError(@NotNull final QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                QonversionInternal qonversionInternal = QonversionInternal.this;
                final QonversionRemoteConfigCallback qonversionRemoteConfigCallback = callback;
                qonversionInternal.postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal$loadRemoteConfig$1$onError$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        qonversionRemoteConfigCallback.onError(error);
                    }
                });
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionRemoteConfigCallback
            public void onSuccess(@NotNull final QRemoteConfig remoteConfig) {
                Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
                QonversionInternal qonversionInternal = QonversionInternal.this;
                final QonversionRemoteConfigCallback qonversionRemoteConfigCallback = callback;
                qonversionInternal.postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal$loadRemoteConfig$1$onSuccess$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        qonversionRemoteConfigCallback.onSuccess(remoteConfig);
                    }
                });
            }
        });
    }

    private final QonversionEntitlementsCallback mainEntitlementsCallback(final QonversionEntitlementsCallback callback) {
        return new QonversionEntitlementsCallback() { // from class: com.qonversion.android.sdk.internal.QonversionInternal.mainEntitlementsCallback.1
            @Override // com.qonversion.android.sdk.listeners.QonversionEntitlementsCallback
            public void onError(@NotNull final QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                QonversionInternal qonversionInternal = QonversionInternal.this;
                final QonversionEntitlementsCallback qonversionEntitlementsCallback = callback;
                qonversionInternal.postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal$mainEntitlementsCallback$1$onError$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        qonversionEntitlementsCallback.onError(error);
                    }
                });
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionEntitlementsCallback
            public void onSuccess(@NotNull final Map<String, QEntitlement> entitlements) {
                Intrinsics.checkNotNullParameter(entitlements, "entitlements");
                QonversionInternal qonversionInternal = QonversionInternal.this;
                final QonversionEntitlementsCallback qonversionEntitlementsCallback = callback;
                qonversionInternal.postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal$mainEntitlementsCallback$1$onSuccess$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        qonversionEntitlementsCallback.onSuccess(entitlements);
                    }
                });
            }
        };
    }

    private final QonversionPurchaseCallback mainPurchaseResultCallback(final QonversionPurchaseCallback callback) {
        return new QonversionPurchaseCallback() { // from class: com.qonversion.android.sdk.internal.QonversionInternal.mainPurchaseResultCallback.1
            @Override // com.qonversion.android.sdk.listeners.QonversionPurchaseCallback
            public void onResult(@NotNull final QPurchaseResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                QonversionInternal qonversionInternal = QonversionInternal.this;
                final QonversionPurchaseCallback qonversionPurchaseCallback = callback;
                qonversionInternal.postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal$mainPurchaseResultCallback$1$onResult$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        qonversionPurchaseCallback.onResult(result);
                    }
                });
            }
        };
    }

    private final QonversionUserCallback mainUserCallback(final QonversionUserCallback callback) {
        return new QonversionUserCallback() { // from class: com.qonversion.android.sdk.internal.QonversionInternal.mainUserCallback.1
            @Override // com.qonversion.android.sdk.listeners.QonversionUserCallback
            public void onError(@NotNull final QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                QonversionInternal qonversionInternal = QonversionInternal.this;
                final QonversionUserCallback qonversionUserCallback = callback;
                qonversionInternal.postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal$mainUserCallback$1$onError$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        qonversionUserCallback.onError(error);
                    }
                });
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionUserCallback
            public void onSuccess(@NotNull final QUser user) {
                Intrinsics.checkNotNullParameter(user, "user");
                QonversionInternal qonversionInternal = QonversionInternal.this;
                final QonversionUserCallback qonversionUserCallback = callback;
                qonversionInternal.postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal$mainUserCallback$1$onSuccess$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        qonversionUserCallback.onSuccess(user);
                    }
                });
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postToMainThread(final Function0<Unit> runnable) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            runnable.invoke();
        } else {
            this.handler.post(new Runnable() { // from class: com.qonversion.android.sdk.internal.e
                @Override // java.lang.Runnable
                public final void run() {
                    QonversionInternal.postToMainThread$lambda$2(runnable);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postToMainThread$lambda$2(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    private final QonversionPurchaseCallback toPurchaseResultCallback(final QonversionEntitlementsCallback qonversionEntitlementsCallback) {
        return mainPurchaseResultCallback(new QonversionPurchaseCallback() { // from class: com.qonversion.android.sdk.internal.QonversionInternal$toPurchaseResultCallback$purchaseResultCallback$1

            /* JADX INFO: compiled from: QonversionInternal.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[QPurchaseResultStatus.values().length];
                    try {
                        iArr[QPurchaseResultStatus.Success.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[QPurchaseResultStatus.Pending.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[QPurchaseResultStatus.UserCanceled.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[QPurchaseResultStatus.Error.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionPurchaseCallback
            public void onResult(@NotNull QPurchaseResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                int i = WhenMappings.$EnumSwitchMapping$0[result.getStatus().ordinal()];
                if (i == 1) {
                    qonversionEntitlementsCallback.onSuccess(result.getEntitlements());
                    return;
                }
                if (i == 2) {
                    qonversionEntitlementsCallback.onError(new QonversionError(QonversionErrorCode.PurchasePending, null, null, 6, null));
                    return;
                }
                if (i == 3) {
                    qonversionEntitlementsCallback.onError(new QonversionError(QonversionErrorCode.PurchaseCanceled, null, null, 6, null));
                } else {
                    if (i != 4) {
                        return;
                    }
                    QonversionError error = result.getError();
                    if (error == null) {
                        error = new QonversionError(QonversionErrorCode.Unknown, null, null, 6, null);
                    }
                    qonversionEntitlementsCallback.onError(error);
                }
            }
        });
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void attachUserToExperiment(@NotNull String experimentId, @NotNull String groupId, @NotNull QonversionExperimentAttachCallback callback) {
        Intrinsics.checkNotNullParameter(experimentId, "experimentId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteConfigManager.attachUserToExperiment(experimentId, groupId, callback);
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void attachUserToRemoteConfiguration(@NotNull String remoteConfigurationId, @NotNull QonversionRemoteConfigurationAttachCallback callback) {
        Intrinsics.checkNotNullParameter(remoteConfigurationId, "remoteConfigurationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteConfigManager.attachUserToRemoteConfiguration(remoteConfigurationId, callback);
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void attribution(@NotNull Map<String, ? extends Object> data, @NotNull QAttributionProvider provider) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.attributionManager.attribution(data, provider);
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void checkEntitlements(@NotNull QonversionEntitlementsCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.productCenterManager.checkEntitlements(mainEntitlementsCallback(callback));
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void checkTrialIntroEligibility(@NotNull List<String> productIds, @NotNull final QonversionEligibilityCallback callback) {
        Intrinsics.checkNotNullParameter(productIds, "productIds");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.productCenterManager.checkTrialIntroEligibilityForProductIds(productIds, new QonversionEligibilityCallback() { // from class: com.qonversion.android.sdk.internal.QonversionInternal.checkTrialIntroEligibility.1
            @Override // com.qonversion.android.sdk.listeners.QonversionEligibilityCallback
            public void onError(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onError(error);
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionEligibilityCallback
            public void onSuccess(@NotNull Map<String, QEligibility> eligibilities) {
                Intrinsics.checkNotNullParameter(eligibilities, "eligibilities");
                callback.onSuccess(eligibilities);
            }
        });
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void detachUserFromExperiment(@NotNull String experimentId, @NotNull QonversionExperimentAttachCallback callback) {
        Intrinsics.checkNotNullParameter(experimentId, "experimentId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteConfigManager.detachUserFromExperiment(experimentId, callback);
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void detachUserFromRemoteConfiguration(@NotNull String remoteConfigurationId, @NotNull QonversionRemoteConfigurationAttachCallback callback) {
        Intrinsics.checkNotNullParameter(remoteConfigurationId, "remoteConfigurationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteConfigManager.detachUserFromRemoteConfiguration(remoteConfigurationId, callback);
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void forceSendProperties(@NotNull QonversionEmptyCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.userPropertiesManager.forceSendProperties(callback);
    }

    @Override // com.qonversion.android.sdk.internal.provider.AppStateProvider
    @NotNull
    public AppState getAppState() {
        return this.appState;
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void handleRedemptionLink(@NotNull Uri uri, @NotNull QonversionRedemptionCallback callback) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.redemptionManager.handleRedemptionLink(uri, callback);
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void identify(@NotNull String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        QProductCenterManager.identify$default(this.productCenterManager, userId, null, 2, null);
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void invalidateRemoteConfigsCache() {
        this.remoteConfigManager.invalidateRemoteConfigsCache();
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public boolean isFallbackFileAccessible() {
        return this.fallbackService.obtainFallbackData() != null;
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void logout() {
        this.productCenterManager.logout();
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void offerings(@NotNull final QonversionOfferingsCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.productCenterManager.offerings(new QonversionOfferingsCallback() { // from class: com.qonversion.android.sdk.internal.QonversionInternal.offerings.1
            @Override // com.qonversion.android.sdk.listeners.QonversionOfferingsCallback
            public void onError(@NotNull final QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                QonversionInternal qonversionInternal = QonversionInternal.this;
                final QonversionOfferingsCallback qonversionOfferingsCallback = callback;
                qonversionInternal.postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal$offerings$1$onError$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        qonversionOfferingsCallback.onError(error);
                    }
                });
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionOfferingsCallback
            public void onSuccess(@NotNull final QOfferings offerings) {
                Intrinsics.checkNotNullParameter(offerings, "offerings");
                QonversionInternal qonversionInternal = QonversionInternal.this;
                final QonversionOfferingsCallback qonversionOfferingsCallback = callback;
                qonversionInternal.postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal$offerings$1$onSuccess$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        qonversionOfferingsCallback.onSuccess(offerings);
                    }
                });
            }
        });
    }

    @Override // com.qonversion.android.sdk.internal.LifecycleDelegate
    public void onAppBackground() {
        setAppState(AppState.Background);
        this.userPropertiesManager.onAppBackground();
    }

    @Override // com.qonversion.android.sdk.internal.LifecycleDelegate
    public void onAppForeground() {
        setAppState(AppState.Foreground);
        this.userPropertiesManager.onAppForeground();
        this.productCenterManager.onAppForeground();
        this.attributionManager.onAppForeground();
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void products(@NotNull final QonversionProductsCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.productCenterManager.loadProducts(new QonversionProductsCallback() { // from class: com.qonversion.android.sdk.internal.QonversionInternal.products.1
            @Override // com.qonversion.android.sdk.listeners.QonversionProductsCallback
            public void onError(@NotNull final QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                QonversionInternal qonversionInternal = QonversionInternal.this;
                final QonversionProductsCallback qonversionProductsCallback = callback;
                qonversionInternal.postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal$products$1$onError$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        qonversionProductsCallback.onError(error);
                    }
                });
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionProductsCallback
            public void onSuccess(@NotNull final Map<String, QProduct> products) {
                Intrinsics.checkNotNullParameter(products, "products");
                QonversionInternal qonversionInternal = QonversionInternal.this;
                final QonversionProductsCallback qonversionProductsCallback = callback;
                qonversionInternal.postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal$products$1$onSuccess$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        qonversionProductsCallback.onSuccess(products);
                    }
                });
            }
        });
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void purchase(@NotNull Activity context, @NotNull QProduct product, @NotNull QPurchaseOptions options, @NotNull QonversionEntitlementsCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.productCenterManager.purchaseProduct(context, new PurchaseOptionsInternal(product, options), toPurchaseResultCallback(callback));
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void reissueRedemption(@NotNull String email, @NotNull final QonversionReissueCallback callback) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.redemptionManager.requestReissue(email, new Function1<ReissueResult, Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal.reissueRedemption.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ReissueResult reissueResult) {
                invoke2(reissueResult);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ReissueResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                callback.onResult(result);
            }
        });
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void remoteConfig(@NotNull QonversionRemoteConfigCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        loadRemoteConfig(null, callback);
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void remoteConfigList(@NotNull List<String> contextKeys, boolean includeEmptyContextKey, @NotNull final QonversionRemoteConfigListCallback callback) {
        Intrinsics.checkNotNullParameter(contextKeys, "contextKeys");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteConfigManager.loadRemoteConfigList(contextKeys, includeEmptyContextKey, new QonversionRemoteConfigListCallback() { // from class: com.qonversion.android.sdk.internal.QonversionInternal.remoteConfigList.1
            @Override // com.qonversion.android.sdk.listeners.QonversionRemoteConfigListCallback
            public void onError(@NotNull final QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                QonversionInternal qonversionInternal = QonversionInternal.this;
                final QonversionRemoteConfigListCallback qonversionRemoteConfigListCallback = callback;
                qonversionInternal.postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal$remoteConfigList$1$onError$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        qonversionRemoteConfigListCallback.onError(error);
                    }
                });
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionRemoteConfigListCallback
            public void onSuccess(@NotNull final QRemoteConfigList remoteConfigList) {
                Intrinsics.checkNotNullParameter(remoteConfigList, "remoteConfigList");
                QonversionInternal qonversionInternal = QonversionInternal.this;
                final QonversionRemoteConfigListCallback qonversionRemoteConfigListCallback = callback;
                qonversionInternal.postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal$remoteConfigList$1$onSuccess$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        qonversionRemoteConfigListCallback.onSuccess(remoteConfigList);
                    }
                });
            }
        });
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void restore(@NotNull QonversionEntitlementsCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.productCenterManager.restore(RequestTrigger.Restore, mainEntitlementsCallback(callback));
    }

    public void setAppState(@NotNull AppState appState) {
        Intrinsics.checkNotNullParameter(appState, "<set-?>");
        this.appState = appState;
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void setCustomUserProperty(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.userPropertiesManager.setCustomUserProperty(key, value);
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void setDeferredPurchasesListener(@NotNull QDeferredPurchasesListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.productCenterManager.setDeferredPurchasesListener(listener);
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void setEntitlementsUpdateListener(@NotNull QEntitlementsUpdateListener entitlementsUpdateListener) {
        Intrinsics.checkNotNullParameter(entitlementsUpdateListener, "entitlementsUpdateListener");
        this.productCenterManager.setEntitlementsUpdateListener(entitlementsUpdateListener);
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void setUserProperty(@NotNull QUserPropertyKey key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.userPropertiesManager.setUserProperty(key, value);
    }

    @Override // com.qonversion.android.sdk.Qonversion
    @Deprecated(message = "Due to the Google Play Billing Library 8 limitations, this method doesn't restore historical purchases anymore.")
    public void syncHistoricalData() {
        if (Cache.DefaultImpls.getBool$default(this.sharedPreferencesCache, Constants.IS_HISTORICAL_DATA_SYNCED, false, 2, null)) {
            return;
        }
        this.productCenterManager.restore(RequestTrigger.SyncHistoricalData, new QonversionEntitlementsCallback() { // from class: com.qonversion.android.sdk.internal.QonversionInternal.syncHistoricalData.1
            @Override // com.qonversion.android.sdk.listeners.QonversionEntitlementsCallback
            public void onError(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                QonversionInternal.this.logger.error("Historical data sync failed.");
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionEntitlementsCallback
            public void onSuccess(@NotNull Map<String, QEntitlement> entitlements) {
                Intrinsics.checkNotNullParameter(entitlements, "entitlements");
                QonversionInternal.this.sharedPreferencesCache.putBool(Constants.IS_HISTORICAL_DATA_SYNCED, true);
            }
        });
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void syncPurchases() {
        this.productCenterManager.syncPurchases();
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void updatePurchase(@NotNull Activity context, @NotNull QProduct product, @NotNull QPurchaseOptions options, @NotNull QonversionEntitlementsCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.productCenterManager.purchaseProduct(context, new PurchaseOptionsInternal(product, options), toPurchaseResultCallback(callback));
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void userInfo(@NotNull QonversionUserCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.productCenterManager.getUserInfo(mainUserCallback(callback));
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void userProperties(@NotNull QonversionUserPropertiesCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.userPropertiesManager.userProperties(callback);
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void identify(@NotNull String userId, @NotNull QonversionUserCallback callback) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.productCenterManager.identify(userId, callback);
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void remoteConfig(@NotNull String contextKey, @NotNull QonversionRemoteConfigCallback callback) {
        Intrinsics.checkNotNullParameter(contextKey, "contextKey");
        Intrinsics.checkNotNullParameter(callback, "callback");
        loadRemoteConfig(contextKey, callback);
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void remoteConfigList(@NotNull final QonversionRemoteConfigListCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteConfigManager.loadRemoteConfigList(new QonversionRemoteConfigListCallback() { // from class: com.qonversion.android.sdk.internal.QonversionInternal.remoteConfigList.2
            @Override // com.qonversion.android.sdk.listeners.QonversionRemoteConfigListCallback
            public void onError(@NotNull final QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                QonversionInternal qonversionInternal = QonversionInternal.this;
                final QonversionRemoteConfigListCallback qonversionRemoteConfigListCallback = callback;
                qonversionInternal.postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal$remoteConfigList$2$onError$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        qonversionRemoteConfigListCallback.onError(error);
                    }
                });
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionRemoteConfigListCallback
            public void onSuccess(@NotNull final QRemoteConfigList remoteConfigList) {
                Intrinsics.checkNotNullParameter(remoteConfigList, "remoteConfigList");
                QonversionInternal qonversionInternal = QonversionInternal.this;
                final QonversionRemoteConfigListCallback qonversionRemoteConfigListCallback = callback;
                qonversionInternal.postToMainThread(new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.QonversionInternal$remoteConfigList$2$onSuccess$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        qonversionRemoteConfigListCallback.onSuccess(remoteConfigList);
                    }
                });
            }
        });
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void purchase(@NotNull Activity context, @NotNull QProduct product, @NotNull QonversionEntitlementsCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.productCenterManager.purchaseProduct(context, new PurchaseOptionsInternal(product, (QPurchaseOptions) null, 2, (DefaultConstructorMarker) null), toPurchaseResultCallback(callback));
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void purchase(@NotNull Activity context, @NotNull QProduct product, @Nullable QPurchaseOptions options, @NotNull QonversionPurchaseCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.productCenterManager.purchaseProduct(context, new PurchaseOptionsInternal(product, options), mainPurchaseResultCallback(callback));
    }

    @Override // com.qonversion.android.sdk.Qonversion
    public void purchase(@NotNull Activity context, @NotNull QProduct product, @NotNull QonversionPurchaseCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(callback, "callback");
        purchase(context, product, (QPurchaseOptions) null, mainPurchaseResultCallback(callback));
    }
}
