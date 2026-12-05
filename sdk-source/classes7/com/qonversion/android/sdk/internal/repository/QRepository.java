package com.qonversion.android.sdk.internal.repository;

import com.qonversion.android.sdk.dto.QonversionError;
import com.qonversion.android.sdk.dto.properties.QUserProperty;
import com.qonversion.android.sdk.internal.api.RequestTrigger;
import com.qonversion.android.sdk.internal.dto.SendPropertiesResult;
import com.qonversion.android.sdk.internal.dto.purchase.Purchase;
import com.qonversion.android.sdk.internal.dto.purchase.PurchaseRecord;
import com.qonversion.android.sdk.internal.dto.request.CrashRequest;
import com.qonversion.android.sdk.internal.dto.request.data.InitRequestData;
import com.qonversion.android.sdk.listeners.QonversionEligibilityCallback;
import com.qonversion.android.sdk.listeners.QonversionExperimentAttachCallback;
import com.qonversion.android.sdk.listeners.QonversionLaunchCallback;
import com.qonversion.android.sdk.listeners.QonversionRemoteConfigCallback;
import com.qonversion.android.sdk.listeners.QonversionRemoteConfigListCallback;
import com.qonversion.android.sdk.listeners.QonversionRemoteConfigurationAttachCallback;
import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QRepository.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000bH&J]\u0010\f\u001a\u00020\u00032\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00112%\b\u0002\u0010\u0012\u001a\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013H&JA\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00112!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00030\u0013H&J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000bH&J&\u0010\u001d\u001a\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0007\u001a\u00020\"H&JE\u0010#\u001a\u00020\u00032\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u001f\u0012\u0004\u0012\u00020\u00030\u00132!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00030\u0013H&J^\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00030\u00132!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00030\u0013H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020+H&J2\u0010,\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!2\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u00052\u0006\u0010/\u001a\u0002002\u0006\u0010\u0007\u001a\u000201H&J\u001a\u00102\u001a\u00020\u00032\b\u00103\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u000204H&J\u0010\u00105\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u000206H&J&\u00105\u001a\u00020\u00032\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00050\u001f2\u0006\u00108\u001a\u0002092\u0006\u0010\u0007\u001a\u000206H&J.\u0010:\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u001f2\u0006\u0010/\u001a\u0002002\u0006\u0010\u0007\u001a\u000201H&JS\u0010=\u001a\u00020\u00032\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020\u00030\u00132!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00030\u0013H&¨\u0006@"}, d2 = {"Lcom/qonversion/android/sdk/internal/repository/QRepository;", "", "attachUserToExperiment", "", "experimentId", "", "groupId", "callback", "Lcom/qonversion/android/sdk/listeners/QonversionExperimentAttachCallback;", "attachUserToRemoteConfiguration", "remoteConfigurationId", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigurationAttachCallback;", "attribution", "conversionInfo", "", "from", "onSuccess", "Lkotlin/Function0;", "onError", "Lkotlin/Function1;", "Lcom/qonversion/android/sdk/dto/QonversionError;", "Lkotlin/ParameterName;", MediationMetaData.KEY_NAME, MRAIDPresenter.ERROR, "crashReport", "crashData", "Lcom/qonversion/android/sdk/internal/dto/request/CrashRequest;", "detachUserFromExperiment", "detachUserFromRemoteConfiguration", "eligibilityForProductIds", "productIds", "", "installDate", "", "Lcom/qonversion/android/sdk/listeners/QonversionEligibilityCallback;", "getProperties", "Lcom/qonversion/android/sdk/dto/properties/QUserProperty;", "identify", "userId", "currentUserId", "identityId", "init", "requestData", "Lcom/qonversion/android/sdk/internal/dto/request/data/InitRequestData;", "purchase", "Lcom/qonversion/android/sdk/internal/dto/purchase/Purchase;", "qProductId", "requestTrigger", "Lcom/qonversion/android/sdk/internal/api/RequestTrigger;", "Lcom/qonversion/android/sdk/listeners/QonversionLaunchCallback;", "remoteConfig", "contextKey", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigCallback;", "remoteConfigList", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigListCallback;", "contextKeys", "includeEmptyContextKey", "", "restore", "historyRecords", "Lcom/qonversion/android/sdk/internal/dto/purchase/PurchaseRecord;", "sendProperties", "properties", "Lcom/qonversion/android/sdk/internal/dto/SendPropertiesResult;", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QRepository {

    /* JADX INFO: compiled from: QRepository.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void attribution$default(QRepository qRepository, Map map, String str, Function0 function0, Function1 function1, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attribution");
            }
            if ((i & 4) != 0) {
                function0 = null;
            }
            if ((i & 8) != 0) {
                function1 = null;
            }
            qRepository.attribution(map, str, function0, function1);
        }
    }

    void attachUserToExperiment(@NotNull String experimentId, @NotNull String groupId, @NotNull QonversionExperimentAttachCallback callback);

    void attachUserToRemoteConfiguration(@NotNull String remoteConfigurationId, @NotNull QonversionRemoteConfigurationAttachCallback callback);

    void attribution(@NotNull Map<String, ? extends Object> conversionInfo, @NotNull String from, @Nullable Function0<Unit> onSuccess, @Nullable Function1<? super QonversionError, Unit> onError);

    void crashReport(@NotNull CrashRequest crashData, @NotNull Function0<Unit> onSuccess, @NotNull Function1<? super QonversionError, Unit> onError);

    void detachUserFromExperiment(@NotNull String experimentId, @NotNull QonversionExperimentAttachCallback callback);

    void detachUserFromRemoteConfiguration(@NotNull String remoteConfigurationId, @NotNull QonversionRemoteConfigurationAttachCallback callback);

    void eligibilityForProductIds(@NotNull List<String> productIds, long installDate, @NotNull QonversionEligibilityCallback callback);

    void getProperties(@NotNull Function1<? super List<QUserProperty>, Unit> onSuccess, @NotNull Function1<? super QonversionError, Unit> onError);

    void identify(@NotNull String userId, @NotNull String currentUserId, @NotNull Function1<? super String, Unit> onSuccess, @NotNull Function1<? super QonversionError, Unit> onError);

    void init(@NotNull InitRequestData requestData);

    void purchase(long installDate, @NotNull Purchase purchase, @Nullable String qProductId, @NotNull RequestTrigger requestTrigger, @NotNull QonversionLaunchCallback callback);

    void remoteConfig(@Nullable String contextKey, @NotNull QonversionRemoteConfigCallback callback);

    void remoteConfigList(@NotNull QonversionRemoteConfigListCallback callback);

    void remoteConfigList(@NotNull List<String> contextKeys, boolean includeEmptyContextKey, @NotNull QonversionRemoteConfigListCallback callback);

    void restore(long installDate, @NotNull List<PurchaseRecord> historyRecords, @NotNull RequestTrigger requestTrigger, @NotNull QonversionLaunchCallback callback);

    void sendProperties(@NotNull Map<String, String> properties, @NotNull Function1<? super SendPropertiesResult, Unit> onSuccess, @NotNull Function1<? super QonversionError, Unit> onError);
}
