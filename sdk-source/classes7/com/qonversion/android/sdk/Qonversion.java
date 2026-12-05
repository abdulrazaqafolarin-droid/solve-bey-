package com.qonversion.android.sdk;

import android.app.Activity;
import android.net.Uri;
import android.util.Log;
import com.qonversion.android.sdk.dto.QAttributionProvider;
import com.qonversion.android.sdk.dto.QPurchaseOptions;
import com.qonversion.android.sdk.dto.products.QProduct;
import com.qonversion.android.sdk.dto.properties.QUserPropertyKey;
import com.qonversion.android.sdk.internal.InternalConfig;
import com.qonversion.android.sdk.internal.QonversionInternal;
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
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Qonversion.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 N2\u00020\u0001:\u0001NJ \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000bH&J$\u0010\f\u001a\u00020\u00032\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0012H&J\u001e\u0010\u0013\u001a\u00020\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\u0006\u0010\u0007\u001a\u00020\u0016H&J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000bH&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u001aH&J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u001eH&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0005H&J\u0018\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020!H&J\b\u0010\"\u001a\u00020\u0003H&J\b\u0010#\u001a\u00020$H&J\b\u0010%\u001a\u00020\u0003H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020'H'J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020)H&J(\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u0010\u0007\u001a\u00020\u0012H'J*\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u0001002\u0006\u0010\u0007\u001a\u000201H&J \u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010\u0007\u001a\u00020\u0012H'J \u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010\u0007\u001a\u000201H&J\u0018\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u000204H&J\u0010\u00105\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u000206H&J\u0018\u00105\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u000206H&J\u0010\u00108\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u000209H&J&\u00108\u001a\u00020\u00032\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\u0006\u0010;\u001a\u00020$2\u0006\u0010\u0007\u001a\u000209H&J\u0010\u0010<\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0012H&J\u0018\u0010=\u001a\u00020\u00032\u0006\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u0005H&J\u0010\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020BH&J\u0010\u0010C\u001a\u00020\u00032\u0006\u0010D\u001a\u00020EH'J\u0018\u0010F\u001a\u00020\u00032\u0006\u0010>\u001a\u00020G2\u0006\u0010?\u001a\u00020\u0005H&J\b\u0010H\u001a\u00020\u0003H'J\b\u0010I\u001a\u00020\u0003H&J(\u0010J\u001a\u00020\u00032\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u0010\u0007\u001a\u00020\u0012H'J\u0010\u0010K\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020!H&J\u0010\u0010L\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020MH&¨\u0006O"}, d2 = {"Lcom/qonversion/android/sdk/Qonversion;", "", "attachUserToExperiment", "", "experimentId", "", "groupId", "callback", "Lcom/qonversion/android/sdk/listeners/QonversionExperimentAttachCallback;", "attachUserToRemoteConfiguration", "remoteConfigurationId", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigurationAttachCallback;", "attribution", JsonStorageKeyNames.DATA_KEY, "", "provider", "Lcom/qonversion/android/sdk/dto/QAttributionProvider;", "checkEntitlements", "Lcom/qonversion/android/sdk/listeners/QonversionEntitlementsCallback;", "checkTrialIntroEligibility", "productIds", "", "Lcom/qonversion/android/sdk/listeners/QonversionEligibilityCallback;", "detachUserFromExperiment", "detachUserFromRemoteConfiguration", "forceSendProperties", "Lcom/qonversion/android/sdk/listeners/QonversionEmptyCallback;", "handleRedemptionLink", "uri", "Landroid/net/Uri;", "Lcom/qonversion/android/sdk/listeners/QonversionRedemptionCallback;", "identify", "userId", "Lcom/qonversion/android/sdk/listeners/QonversionUserCallback;", "invalidateRemoteConfigsCache", "isFallbackFileAccessible", "", "logout", "offerings", "Lcom/qonversion/android/sdk/listeners/QonversionOfferingsCallback;", "products", "Lcom/qonversion/android/sdk/listeners/QonversionProductsCallback;", "purchase", "context", "Landroid/app/Activity;", "product", "Lcom/qonversion/android/sdk/dto/products/QProduct;", "options", "Lcom/qonversion/android/sdk/dto/QPurchaseOptions;", "Lcom/qonversion/android/sdk/listeners/QonversionPurchaseCallback;", "reissueRedemption", "email", "Lcom/qonversion/android/sdk/listeners/QonversionReissueCallback;", "remoteConfig", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigCallback;", "contextKey", "remoteConfigList", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigListCallback;", "contextKeys", "includeEmptyContextKey", "restore", "setCustomUserProperty", "key", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "setDeferredPurchasesListener", "listener", "Lcom/qonversion/android/sdk/listeners/QDeferredPurchasesListener;", "setEntitlementsUpdateListener", "entitlementsUpdateListener", "Lcom/qonversion/android/sdk/listeners/QEntitlementsUpdateListener;", "setUserProperty", "Lcom/qonversion/android/sdk/dto/properties/QUserPropertyKey;", "syncHistoricalData", "syncPurchases", "updatePurchase", "userInfo", "userProperties", "Lcom/qonversion/android/sdk/listeners/QonversionUserPropertiesCallback;", "Companion", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface Qonversion {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @JvmName(name = "getSharedInstance")
    @NotNull
    static Qonversion getSharedInstance() {
        return INSTANCE.getSharedInstance();
    }

    @JvmStatic
    @NotNull
    static Qonversion initialize(@NotNull QonversionConfig qonversionConfig) {
        return INSTANCE.initialize(qonversionConfig);
    }

    void attachUserToExperiment(@NotNull String experimentId, @NotNull String groupId, @NotNull QonversionExperimentAttachCallback callback);

    void attachUserToRemoteConfiguration(@NotNull String remoteConfigurationId, @NotNull QonversionRemoteConfigurationAttachCallback callback);

    void attribution(@NotNull Map<String, ? extends Object> data, @NotNull QAttributionProvider provider);

    void checkEntitlements(@NotNull QonversionEntitlementsCallback callback);

    void checkTrialIntroEligibility(@NotNull List<String> productIds, @NotNull QonversionEligibilityCallback callback);

    void detachUserFromExperiment(@NotNull String experimentId, @NotNull QonversionExperimentAttachCallback callback);

    void detachUserFromRemoteConfiguration(@NotNull String remoteConfigurationId, @NotNull QonversionRemoteConfigurationAttachCallback callback);

    void forceSendProperties(@NotNull QonversionEmptyCallback callback);

    void handleRedemptionLink(@NotNull Uri uri, @NotNull QonversionRedemptionCallback callback);

    void identify(@NotNull String userId);

    void identify(@NotNull String userId, @NotNull QonversionUserCallback callback);

    void invalidateRemoteConfigsCache();

    boolean isFallbackFileAccessible();

    void logout();

    @Deprecated(message = "Offerings are deprecated. Manage paywall products with Remote Configs instead: https://documentation.qonversion.io/docs/migrate-offerings-to-remote-configs")
    void offerings(@NotNull QonversionOfferingsCallback callback);

    void products(@NotNull QonversionProductsCallback callback);

    @Deprecated(message = "Use purchase(context, product, options, callback: QonversionPurchaseCallback) instead")
    void purchase(@NotNull Activity context, @NotNull QProduct product, @NotNull QPurchaseOptions options, @NotNull QonversionEntitlementsCallback callback);

    void purchase(@NotNull Activity context, @NotNull QProduct product, @Nullable QPurchaseOptions options, @NotNull QonversionPurchaseCallback callback);

    @Deprecated(message = "Use purchase(context, product, callback: QonversionPurchaseCallback) instead")
    void purchase(@NotNull Activity context, @NotNull QProduct product, @NotNull QonversionEntitlementsCallback callback);

    void purchase(@NotNull Activity context, @NotNull QProduct product, @NotNull QonversionPurchaseCallback callback);

    void reissueRedemption(@NotNull String email, @NotNull QonversionReissueCallback callback);

    void remoteConfig(@NotNull QonversionRemoteConfigCallback callback);

    void remoteConfig(@NotNull String contextKey, @NotNull QonversionRemoteConfigCallback callback);

    void remoteConfigList(@NotNull QonversionRemoteConfigListCallback callback);

    void remoteConfigList(@NotNull List<String> contextKeys, boolean includeEmptyContextKey, @NotNull QonversionRemoteConfigListCallback callback);

    void restore(@NotNull QonversionEntitlementsCallback callback);

    void setCustomUserProperty(@NotNull String key, @NotNull String value);

    void setDeferredPurchasesListener(@NotNull QDeferredPurchasesListener listener);

    @Deprecated(message = "Use setDeferredPurchasesListener instead", replaceWith = @ReplaceWith(expression = "setDeferredPurchasesListener(listener)", imports = {}))
    void setEntitlementsUpdateListener(@NotNull QEntitlementsUpdateListener entitlementsUpdateListener);

    void setUserProperty(@NotNull QUserPropertyKey key, @NotNull String value);

    @Deprecated(message = "Due to the Google Play Billing Library 8 limitations, this method doesn't restore historical purchases anymore.")
    void syncHistoricalData();

    void syncPurchases();

    @Deprecated(message = "Use purchase(context, product, options, callback: QonversionPurchaseCallback) instead")
    void updatePurchase(@NotNull Activity context, @NotNull QProduct product, @NotNull QPurchaseOptions options, @NotNull QonversionEntitlementsCallback callback);

    void userInfo(@NotNull QonversionUserCallback callback);

    void userProperties(@NotNull QonversionUserPropertiesCallback callback);

    /* JADX INFO: compiled from: Qonversion.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u00048GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/qonversion/android/sdk/Qonversion$Companion;", "", "()V", "backingInstance", "Lcom/qonversion/android/sdk/Qonversion;", "shared", "getSharedInstance$annotations", "getSharedInstance", "()Lcom/qonversion/android/sdk/Qonversion;", MobileAdsBridgeBase.initializeMethodName, "config", "Lcom/qonversion/android/sdk/QonversionConfig;", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @Nullable
        private static Qonversion backingInstance;

        private Companion() {
        }

        @JvmName(name = "getSharedInstance")
        @NotNull
        public final Qonversion getSharedInstance() {
            Qonversion qonversion = backingInstance;
            if (qonversion != null) {
                return qonversion;
            }
            throw new UninitializedPropertyAccessException("Qonversion has not been initialized. You should call the initialize method before accessing the shared instance of Qonversion.");
        }

        @JvmStatic
        @NotNull
        public final Qonversion initialize(@NotNull QonversionConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            Qonversion qonversion = backingInstance;
            if (qonversion != null) {
                Log.e("Qonversion", "Qonversion has been initialized already. Multiple instances of Qonversion are not supported now.");
                return qonversion;
            }
            QonversionInternal qonversionInternal = new QonversionInternal(new InternalConfig(config), config.getApplication());
            backingInstance = qonversionInternal;
            return qonversionInternal;
        }

        @JvmStatic
        public static /* synthetic */ void getSharedInstance$annotations() {
        }
    }
}
