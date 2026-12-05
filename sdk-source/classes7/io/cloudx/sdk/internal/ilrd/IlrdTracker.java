package io.cloudx.sdk.internal.ilrd;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.AdType;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.ads.AuctionResult;
import io.cloudx.sdk.internal.ilrd.model.IlrdEvent;
import io.cloudx.sdk.internal.ilrd.model.IlrdProviderEvent;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtils;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: IlrdTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 /2\u00020\u0001:\u0001/BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u0002*\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010 R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000b0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u00060"}, d2 = {"Lio/cloudx/sdk/internal/ilrd/IlrdTracker;", "", "", "accountId", JsonStorageKeyNames.SESSION_ID_KEY, "sdkVersion", "Lio/cloudx/sdk/internal/ilrd/IlrdService;", "ilrdService", "Lio/cloudx/sdk/internal/ilrd/IlrdTrackerApi;", "trackerApi", "Lkotlinx/coroutines/flow/SharedFlow;", "Lio/cloudx/sdk/internal/ads/AuctionResult;", "auctionResults", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/ilrd/IlrdService;Lio/cloudx/sdk/internal/ilrd/IlrdTrackerApi;Lkotlinx/coroutines/flow/SharedFlow;Lkotlinx/coroutines/CoroutineScope;)V", "", "stop", "()V", "Lio/cloudx/sdk/internal/ilrd/model/IlrdProviderEvent;", "providerEvent", "Lkotlinx/coroutines/Job;", "b", "(Lio/cloudx/sdk/internal/ilrd/model/IlrdProviderEvent;)Lkotlinx/coroutines/Job;", "Lio/cloudx/sdk/internal/AdType;", "adFormat", "a", "(Lio/cloudx/sdk/internal/AdType;)Lio/cloudx/sdk/internal/ads/AuctionResult;", "Lio/cloudx/sdk/internal/ilrd/model/IlrdEvent;", "c", "(Lio/cloudx/sdk/internal/ilrd/model/IlrdEvent;)Ljava/lang/String;", "Ljava/lang/String;", "d", "Lio/cloudx/sdk/internal/ilrd/IlrdService;", "e", "Lio/cloudx/sdk/internal/ilrd/IlrdTrackerApi;", "f", "Lkotlinx/coroutines/CoroutineScope;", "Lio/cloudx/sdk/CloudXLogger;", "g", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Ljava/util/concurrent/ConcurrentHashMap;", "h", "Ljava/util/concurrent/ConcurrentHashMap;", "noFillAuctions", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIlrdTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IlrdTracker.kt\nio/cloudx/sdk/internal/ilrd/IlrdTracker\n+ 2 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n24#2,5:154\n1#3:159\n*S KotlinDebug\n*F\n+ 1 IlrdTracker.kt\nio/cloudx/sdk/internal/ilrd/IlrdTracker\n*L\n51#1:154,5\n*E\n"})
public final class IlrdTracker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String accountId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String sessionId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String sdkVersion;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final IlrdService ilrdService;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final IlrdTrackerApi trackerApi;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<AdType, AuctionResult> noFillAuctions;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ilrd.IlrdTracker$3, reason: invalid class name */
    /* JADX INFO: compiled from: IlrdTracker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "result", "Lio/cloudx/sdk/internal/ads/AuctionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ilrd.IlrdTracker$3", f = "IlrdTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<AuctionResult, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AuctionResult auctionResult, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(auctionResult, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = IlrdTracker.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AuctionResult auctionResult = (AuctionResult) this.L$0;
            if (auctionResult.getFilled()) {
                IlrdTracker.this.noFillAuctions.remove(auctionResult.getAdType());
            } else {
                CloudXLogger.DefaultImpls.d$default(IlrdTracker.this.logger, "Caching no-fill auction: " + auctionResult, null, 2, null);
                IlrdTracker.this.noFillAuctions.put(auctionResult.getAdType(), auctionResult);
            }
            return Unit.INSTANCE;
        }
    }

    public IlrdTracker(@NotNull String accountId, @NotNull String sessionId, @NotNull String sdkVersion, @NotNull IlrdService ilrdService, @NotNull IlrdTrackerApi trackerApi, @NotNull SharedFlow<AuctionResult> auctionResults, @NotNull CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(ilrdService, "ilrdService");
        Intrinsics.checkNotNullParameter(trackerApi, "trackerApi");
        Intrinsics.checkNotNullParameter(auctionResults, "auctionResults");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.accountId = accountId;
        this.sessionId = sessionId;
        this.sdkVersion = sdkVersion;
        this.ilrdService = ilrdService;
        this.trackerApi = trackerApi;
        this.scope = scope;
        CloudXLogger cloudXLoggerForComponent = CXLogger.INSTANCE.forComponent("IlrdTracker");
        this.logger = cloudXLoggerForComponent;
        this.noFillAuctions = new ConcurrentHashMap<>();
        CXResult<Unit> cXResultSubscribe = ilrdService.subscribe();
        if (cXResultSubscribe instanceof CXResult.Success) {
            FlowKt.launchIn(FlowKt.onEach(ilrdService.getEvents(), new IlrdTracker$1$1(this, null)), scope);
        } else {
            if (!(cXResultSubscribe instanceof CXResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            CloudXLogger.DefaultImpls.w$default(cloudXLoggerForComponent, "ILRD subscribe failed: " + ((CXResult.Failure) cXResultSubscribe).getError().getFormattedMessage(), null, 2, null);
        }
        FlowKt.launchIn(FlowKt.onEach(auctionResults, new AnonymousClass3(null)), scope);
    }

    public final AuctionResult a(AdType adFormat) {
        if (adFormat == null) {
            return null;
        }
        return this.noFillAuctions.remove(adFormat);
    }

    public final Job b(IlrdProviderEvent providerEvent) {
        return BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new IlrdTracker$sendEvent$1(this, providerEvent, null), 3, (Object) null);
    }

    public final String c(IlrdEvent ilrdEvent) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("accountId", ilrdEvent.getAccountId());
        jSONObject.put(JsonStorageKeyNames.SESSION_ID_KEY, ilrdEvent.getSessionId());
        jSONObject.put("os", ilrdEvent.getOs());
        jSONObject.put("sdkVersion", ilrdEvent.getSdkVersion());
        String cxAuctionId = ilrdEvent.getCxAuctionId();
        if (cxAuctionId != null) {
            jSONObject.put("cxAuctionId", cxAuctionId);
        }
        String cxAdUnitId = ilrdEvent.getCxAdUnitId();
        if (cxAdUnitId != null) {
            jSONObject.put("cxAdUnitId", cxAdUnitId);
        }
        IlrdProviderEvent providerEvent = ilrdEvent.getProviderEvent();
        jSONObject.put("timestamp", providerEvent.getTimestamp());
        jSONObject.put("platform", providerEvent.getPlatform());
        Double revenue = providerEvent.getRevenue();
        if (revenue != null) {
            jSONObject.put("revenue", revenue.doubleValue());
        }
        String precision = providerEvent.getPrecision();
        if (precision != null) {
            jSONObject.put("precision", precision);
        }
        String countryCode = providerEvent.getCountryCode();
        if (countryCode != null) {
            jSONObject.put("countryCode", countryCode);
        }
        String networkName = providerEvent.getNetworkName();
        if (networkName != null) {
            jSONObject.put("networkName", networkName);
        }
        String adUnitId = providerEvent.getAdUnitId();
        if (adUnitId != null) {
            jSONObject.put(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, adUnitId);
        }
        String thirdPartyAdPlacementId = providerEvent.getThirdPartyAdPlacementId();
        if (thirdPartyAdPlacementId != null) {
            jSONObject.put("thirdPartyAdPlacementId", thirdPartyAdPlacementId);
        }
        String rawAdFormat = providerEvent.getRawAdFormat();
        if (rawAdFormat != null) {
            jSONObject.put("adFormat", rawAdFormat);
        }
        String creativeId = providerEvent.getCreativeId();
        if (creativeId != null) {
            jSONObject.put("creativeId", creativeId);
        }
        String networkPlacement = providerEvent.getNetworkPlacement();
        if (networkPlacement != null) {
            jSONObject.put("networkPlacement", networkPlacement);
        }
        String userSegment = providerEvent.getUserSegment();
        if (userSegment != null) {
            jSONObject.put("userSegment", userSegment);
        }
        String id = providerEvent.getId();
        if (id != null) {
            jSONObject.put("id", id);
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void stop() {
        this.ilrdService.unsubscribe();
        JobKt.cancelChildren$default(this.scope.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
    }

    public /* synthetic */ IlrdTracker(String str, String str2, String str3, IlrdService ilrdService, IlrdTrackerApi ilrdTrackerApi, SharedFlow sharedFlow, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, ilrdService, ilrdTrackerApi, sharedFlow, (i & 64) != 0 ? ThreadUtils.INSTANCE.createIOScope("IlrdTracker") : coroutineScope);
    }
}
