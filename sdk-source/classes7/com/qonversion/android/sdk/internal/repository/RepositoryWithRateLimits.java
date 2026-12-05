package com.qonversion.android.sdk.internal.repository;

import com.qonversion.android.sdk.dto.QonversionError;
import com.qonversion.android.sdk.dto.QonversionErrorCode;
import com.qonversion.android.sdk.dto.properties.QUserProperty;
import com.qonversion.android.sdk.internal.api.RateLimiter;
import com.qonversion.android.sdk.internal.api.RequestTrigger;
import com.qonversion.android.sdk.internal.api.RequestType;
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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RepositoryWithRateLimits.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016JY\u0010\u0010\u001a\u00020\u00072\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\t2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00162#\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0018H\u0016JA\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00162!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00070\u0018H\u0016J\u0018\u0010 \u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010!\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016J&\u0010\"\u001a\u00020\u00072\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0$2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020'H\u0016JE\u0010(\u001a\u00020\u00072\u0018\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0$\u0012\u0004\u0012\u00020\u00070\u00182!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00070\u0018H\u0016J^\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u00070\u00182!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00070\u0018H\u0016J\u0010\u0010.\u001a\u00020\u00072\u0006\u0010/\u001a\u000200H\u0016J2\u00101\u001a\u00020\u00072\u0006\u0010%\u001a\u00020&2\u0006\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\t2\u0006\u00104\u001a\u0002052\u0006\u0010\u000b\u001a\u000206H\u0016J\u001a\u00107\u001a\u00020\u00072\b\u00108\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u000209H\u0016J\u0010\u0010:\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020;H\u0016J&\u0010:\u001a\u00020\u00072\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\t0$2\u0006\u0010=\u001a\u00020>2\u0006\u0010\u000b\u001a\u00020;H\u0016J.\u0010?\u001a\u00020\u00072\u0006\u0010%\u001a\u00020&2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A0$2\u0006\u00104\u001a\u0002052\u0006\u0010\u000b\u001a\u000206H\u0016JS\u0010B\u001a\u00020\u00072\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\u00070\u00182!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00070\u0018H\u0016JI\u0010E\u001a\u00020\u00072\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020I2!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00070\u00182\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0016H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/qonversion/android/sdk/internal/repository/RepositoryWithRateLimits;", "Lcom/qonversion/android/sdk/internal/repository/QRepository;", "repository", "rateLimiter", "Lcom/qonversion/android/sdk/internal/api/RateLimiter;", "(Lcom/qonversion/android/sdk/internal/repository/QRepository;Lcom/qonversion/android/sdk/internal/api/RateLimiter;)V", "attachUserToExperiment", "", "experimentId", "", "groupId", "callback", "Lcom/qonversion/android/sdk/listeners/QonversionExperimentAttachCallback;", "attachUserToRemoteConfiguration", "remoteConfigurationId", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigurationAttachCallback;", "attribution", "conversionInfo", "", "", "from", "onSuccess", "Lkotlin/Function0;", "onError", "Lkotlin/Function1;", "Lcom/qonversion/android/sdk/dto/QonversionError;", "Lkotlin/ParameterName;", MediationMetaData.KEY_NAME, MRAIDPresenter.ERROR, "crashReport", "crashData", "Lcom/qonversion/android/sdk/internal/dto/request/CrashRequest;", "detachUserFromExperiment", "detachUserFromRemoteConfiguration", "eligibilityForProductIds", "productIds", "", "installDate", "", "Lcom/qonversion/android/sdk/listeners/QonversionEligibilityCallback;", "getProperties", "Lcom/qonversion/android/sdk/dto/properties/QUserProperty;", "identify", "userId", "currentUserId", "identityId", "init", "requestData", "Lcom/qonversion/android/sdk/internal/dto/request/data/InitRequestData;", "purchase", "Lcom/qonversion/android/sdk/internal/dto/purchase/Purchase;", "qProductId", "requestTrigger", "Lcom/qonversion/android/sdk/internal/api/RequestTrigger;", "Lcom/qonversion/android/sdk/listeners/QonversionLaunchCallback;", "remoteConfig", "contextKey", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigCallback;", "remoteConfigList", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigListCallback;", "contextKeys", "includeEmptyContextKey", "", "restore", "historyRecords", "Lcom/qonversion/android/sdk/internal/dto/purchase/PurchaseRecord;", "sendProperties", "properties", "Lcom/qonversion/android/sdk/internal/dto/SendPropertiesResult;", "withRateLimitCheck", "requestType", "Lcom/qonversion/android/sdk/internal/api/RequestType;", "hash", "", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RepositoryWithRateLimits implements QRepository {

    @NotNull
    private final RateLimiter rateLimiter;

    @NotNull
    private final QRepository repository;

    public RepositoryWithRateLimits(@NotNull QRepository repository, @NotNull RateLimiter rateLimiter) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(rateLimiter, "rateLimiter");
        this.repository = repository;
        this.rateLimiter = rateLimiter;
    }

    private final void withRateLimitCheck(RequestType requestType, int hash, Function1<? super QonversionError, Unit> onError, Function0<Unit> onSuccess) {
        if (this.rateLimiter.isRateLimitExceeded(requestType, hash)) {
            onError.invoke(new QonversionError(QonversionErrorCode.ApiRateLimitExceeded, null, null, 6, null));
        } else {
            this.rateLimiter.saveRequest(requestType, hash);
            onSuccess.invoke();
        }
    }

    @Override // com.qonversion.android.sdk.internal.repository.QRepository
    public void attachUserToExperiment(@NotNull final String experimentId, @NotNull final String groupId, @NotNull final QonversionExperimentAttachCallback callback) {
        Intrinsics.checkNotNullParameter(experimentId, "experimentId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        withRateLimitCheck(RequestType.AttachUserToExperiment, (experimentId + groupId).hashCode(), new Function1<QonversionError, Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.attachUserToExperiment.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(QonversionError qonversionError) {
                invoke2(qonversionError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onError(error);
            }
        }, new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.attachUserToExperiment.2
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
                RepositoryWithRateLimits.this.repository.attachUserToExperiment(experimentId, groupId, callback);
            }
        });
    }

    @Override // com.qonversion.android.sdk.internal.repository.QRepository
    public void attachUserToRemoteConfiguration(@NotNull final String remoteConfigurationId, @NotNull final QonversionRemoteConfigurationAttachCallback callback) {
        Intrinsics.checkNotNullParameter(remoteConfigurationId, "remoteConfigurationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        withRateLimitCheck(RequestType.AttachUserToRemoteConfiguration, remoteConfigurationId.hashCode(), new Function1<QonversionError, Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.attachUserToRemoteConfiguration.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(QonversionError qonversionError) {
                invoke2(qonversionError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onError(error);
            }
        }, new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.attachUserToRemoteConfiguration.2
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
                RepositoryWithRateLimits.this.repository.attachUserToRemoteConfiguration(remoteConfigurationId, callback);
            }
        });
    }

    @Override // com.qonversion.android.sdk.internal.repository.QRepository
    public void attribution(@NotNull final Map<String, ? extends Object> conversionInfo, @NotNull final String from, @Nullable final Function0<Unit> onSuccess, @Nullable final Function1<? super QonversionError, Unit> onError) {
        Intrinsics.checkNotNullParameter(conversionInfo, "conversionInfo");
        Intrinsics.checkNotNullParameter(from, "from");
        withRateLimitCheck(RequestType.Attribution, conversionInfo.hashCode() + from.hashCode(), new Function1<QonversionError, Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.attribution.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(QonversionError qonversionError) {
                invoke2(qonversionError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Function1<QonversionError, Unit> function1 = onError;
                if (function1 != null) {
                    function1.invoke(error);
                }
            }
        }, new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.attribution.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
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
                RepositoryWithRateLimits.this.repository.attribution(conversionInfo, from, onSuccess, onError);
            }
        });
    }

    @Override // com.qonversion.android.sdk.internal.repository.QRepository
    public void crashReport(@NotNull CrashRequest crashData, @NotNull Function0<Unit> onSuccess, @NotNull Function1<? super QonversionError, Unit> onError) {
        Intrinsics.checkNotNullParameter(crashData, "crashData");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.repository.crashReport(crashData, onSuccess, onError);
    }

    @Override // com.qonversion.android.sdk.internal.repository.QRepository
    public void detachUserFromExperiment(@NotNull final String experimentId, @NotNull final QonversionExperimentAttachCallback callback) {
        Intrinsics.checkNotNullParameter(experimentId, "experimentId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        withRateLimitCheck(RequestType.DetachUserFromExperiment, experimentId.hashCode(), new Function1<QonversionError, Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.detachUserFromExperiment.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(QonversionError qonversionError) {
                invoke2(qonversionError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onError(error);
            }
        }, new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.detachUserFromExperiment.2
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
                RepositoryWithRateLimits.this.repository.detachUserFromExperiment(experimentId, callback);
            }
        });
    }

    @Override // com.qonversion.android.sdk.internal.repository.QRepository
    public void detachUserFromRemoteConfiguration(@NotNull final String remoteConfigurationId, @NotNull final QonversionRemoteConfigurationAttachCallback callback) {
        Intrinsics.checkNotNullParameter(remoteConfigurationId, "remoteConfigurationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        withRateLimitCheck(RequestType.DetachUserFromRemoteConfiguration, remoteConfigurationId.hashCode(), new Function1<QonversionError, Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.detachUserFromRemoteConfiguration.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(QonversionError qonversionError) {
                invoke2(qonversionError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onError(error);
            }
        }, new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.detachUserFromRemoteConfiguration.2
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
                RepositoryWithRateLimits.this.repository.detachUserFromRemoteConfiguration(remoteConfigurationId, callback);
            }
        });
    }

    @Override // com.qonversion.android.sdk.internal.repository.QRepository
    public void eligibilityForProductIds(@NotNull final List<String> productIds, final long installDate, @NotNull final QonversionEligibilityCallback callback) {
        Intrinsics.checkNotNullParameter(productIds, "productIds");
        Intrinsics.checkNotNullParameter(callback, "callback");
        withRateLimitCheck(RequestType.EligibilityForProductIds, productIds.hashCode() + Long.hashCode(installDate), new Function1<QonversionError, Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.eligibilityForProductIds.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(QonversionError qonversionError) {
                invoke2(qonversionError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onError(error);
            }
        }, new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.eligibilityForProductIds.2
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
                RepositoryWithRateLimits.this.repository.eligibilityForProductIds(productIds, installDate, callback);
            }
        });
    }

    @Override // com.qonversion.android.sdk.internal.repository.QRepository
    public void getProperties(@NotNull final Function1<? super List<QUserProperty>, Unit> onSuccess, @NotNull final Function1<? super QonversionError, Unit> onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        withRateLimitCheck(RequestType.GetProperties, 0, onError, new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.getProperties.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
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
                RepositoryWithRateLimits.this.repository.getProperties(onSuccess, onError);
            }
        });
    }

    @Override // com.qonversion.android.sdk.internal.repository.QRepository
    public void identify(@NotNull final String userId, @NotNull final String currentUserId, @NotNull final Function1<? super String, Unit> onSuccess, @NotNull final Function1<? super QonversionError, Unit> onError) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        withRateLimitCheck(RequestType.Identify, (userId + currentUserId).hashCode(), onError, new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.identify.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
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
                RepositoryWithRateLimits.this.repository.identify(userId, currentUserId, onSuccess, onError);
            }
        });
    }

    @Override // com.qonversion.android.sdk.internal.repository.QRepository
    public void init(@NotNull final InitRequestData requestData) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        withRateLimitCheck(RequestType.Init, requestData.hashCode(), new Function1<QonversionError, Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.init.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(QonversionError qonversionError) {
                invoke2(qonversionError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                QonversionLaunchCallback callback = requestData.getCallback();
                if (callback != null) {
                    callback.onError(error);
                }
            }
        }, new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.init.2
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
                RepositoryWithRateLimits.this.repository.init(requestData);
            }
        });
    }

    @Override // com.qonversion.android.sdk.internal.repository.QRepository
    public void purchase(final long installDate, @NotNull final Purchase purchase, @Nullable final String qProductId, @NotNull final RequestTrigger requestTrigger, @NotNull final QonversionLaunchCallback callback) {
        Intrinsics.checkNotNullParameter(purchase, "purchase");
        Intrinsics.checkNotNullParameter(requestTrigger, "requestTrigger");
        Intrinsics.checkNotNullParameter(callback, "callback");
        withRateLimitCheck(RequestType.Purchase, purchase.hashCode() + (qProductId + installDate).hashCode(), new Function1<QonversionError, Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.purchase.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(QonversionError qonversionError) {
                invoke2(qonversionError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onError(error);
            }
        }, new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.purchase.2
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
                RepositoryWithRateLimits.this.repository.purchase(installDate, purchase, qProductId, requestTrigger, callback);
            }
        });
    }

    @Override // com.qonversion.android.sdk.internal.repository.QRepository
    public void remoteConfig(@Nullable final String contextKey, @NotNull final QonversionRemoteConfigCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        withRateLimitCheck(RequestType.RemoteConfig, contextKey != null ? contextKey.hashCode() : 0, new Function1<QonversionError, Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.remoteConfig.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(QonversionError qonversionError) {
                invoke2(qonversionError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onError(error);
            }
        }, new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.remoteConfig.2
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
                RepositoryWithRateLimits.this.repository.remoteConfig(contextKey, callback);
            }
        });
    }

    @Override // com.qonversion.android.sdk.internal.repository.QRepository
    public void remoteConfigList(@NotNull final List<String> contextKeys, final boolean includeEmptyContextKey, @NotNull final QonversionRemoteConfigListCallback callback) {
        Intrinsics.checkNotNullParameter(contextKeys, "contextKeys");
        Intrinsics.checkNotNullParameter(callback, "callback");
        withRateLimitCheck(RequestType.RemoteConfigList, contextKeys.hashCode(), new Function1<QonversionError, Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.remoteConfigList.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(QonversionError qonversionError) {
                invoke2(qonversionError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onError(error);
            }
        }, new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.remoteConfigList.2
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
                RepositoryWithRateLimits.this.repository.remoteConfigList(contextKeys, includeEmptyContextKey, callback);
            }
        });
    }

    @Override // com.qonversion.android.sdk.internal.repository.QRepository
    public void restore(final long installDate, @NotNull final List<PurchaseRecord> historyRecords, @NotNull final RequestTrigger requestTrigger, @NotNull final QonversionLaunchCallback callback) {
        Intrinsics.checkNotNullParameter(historyRecords, "historyRecords");
        Intrinsics.checkNotNullParameter(requestTrigger, "requestTrigger");
        Intrinsics.checkNotNullParameter(callback, "callback");
        withRateLimitCheck(RequestType.Restore, Long.hashCode(installDate) + historyRecords.hashCode(), new Function1<QonversionError, Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.restore.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(QonversionError qonversionError) {
                invoke2(qonversionError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onError(error);
            }
        }, new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.restore.2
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
                RepositoryWithRateLimits.this.repository.restore(installDate, historyRecords, requestTrigger, callback);
            }
        });
    }

    @Override // com.qonversion.android.sdk.internal.repository.QRepository
    public void sendProperties(@NotNull Map<String, String> properties, @NotNull Function1<? super SendPropertiesResult, Unit> onSuccess, @NotNull Function1<? super QonversionError, Unit> onError) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.repository.sendProperties(properties, onSuccess, onError);
    }

    @Override // com.qonversion.android.sdk.internal.repository.QRepository
    public void remoteConfigList(@NotNull final QonversionRemoteConfigListCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        withRateLimitCheck(RequestType.RemoteConfigList, 0, new Function1<QonversionError, Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.remoteConfigList.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(QonversionError qonversionError) {
                invoke2(qonversionError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onError(error);
            }
        }, new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.repository.RepositoryWithRateLimits.remoteConfigList.4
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
                RepositoryWithRateLimits.this.repository.remoteConfigList(callback);
            }
        });
    }
}
