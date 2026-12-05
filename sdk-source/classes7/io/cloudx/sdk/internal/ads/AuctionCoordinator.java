package io.cloudx.sdk.internal.ads;

import com.vungle.ads.internal.protos.Sdk;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.ads.CXAdapterDelegate;
import io.cloudx.sdk.internal.bid.Bid;
import io.cloudx.sdk.internal.bid.BidApi;
import io.cloudx.sdk.internal.bid.BidRequestProvider;
import io.cloudx.sdk.internal.bid.BidResponse;
import io.cloudx.sdk.internal.bid.SeatBid;
import io.cloudx.sdk.internal.telemetry.EventTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.TelemetryAuctionContext;
import io.cloudx.sdk.internal.telemetry.TelemetryMetric;
import io.cloudx.sdk.internal.tracker.EventTracker;
import io.cloudx.sdk.internal.tracker.TrackingFieldResolver;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.UtilsKt;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlin.time.TimedValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: AuctionCoordinator.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003Bo\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\"\u0010\u0017\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0014¢\u0006\u0004\b\u0018\u0010\u0019J&\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d0\u001c2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJM\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d*\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\"\u0010\u0017\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00142\u0006\u0010!\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R0\u0010\u0017\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lio/cloudx/sdk/internal/ads/AuctionCoordinator;", "Lio/cloudx/sdk/internal/ads/CXAdapterDelegate;", "T", "", "Lio/cloudx/sdk/internal/bid/BidRequestProvider;", "bidRequestProvider", "Lio/cloudx/sdk/internal/bid/BidRequestProvider$Params;", "bidRequestParams", "Lio/cloudx/sdk/internal/bid/BidApi;", "bidApi", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "eventTracker", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "eventTelemetryTracker", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "metricsTelemetryTracker", "Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;", "trackingFieldResolver", "", "adUnitName", "Lkotlin/Function2;", "Lio/cloudx/sdk/internal/ads/AdapterParams;", "Lkotlin/coroutines/Continuation;", "createAdapter", "<init>", "(Lio/cloudx/sdk/internal/bid/BidRequestProvider;Lio/cloudx/sdk/internal/bid/BidRequestProvider$Params;Lio/cloudx/sdk/internal/bid/BidApi;Lio/cloudx/sdk/internal/tracker/EventTracker;Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "", "loadStartTimeMs", "Lio/cloudx/sdk/internal/util/CXResult;", "Lio/cloudx/sdk/internal/ads/AuctionResponse;", "runAuction", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/cloudx/sdk/internal/bid/BidResponse;", "auctionId", "c", "(Lio/cloudx/sdk/internal/bid/BidResponse;Lio/cloudx/sdk/internal/bid/BidRequestProvider$Params;Lkotlin/jvm/functions/Function2;Ljava/lang/String;)Lio/cloudx/sdk/internal/ads/AuctionResponse;", "a", "Lio/cloudx/sdk/internal/bid/BidRequestProvider;", "b", "Lio/cloudx/sdk/internal/bid/BidRequestProvider$Params;", "Lio/cloudx/sdk/internal/bid/BidApi;", "d", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "e", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "f", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "g", "Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;", "h", "Ljava/lang/String;", "i", "Lkotlin/jvm/functions/Function2;", "Lio/cloudx/sdk/CloudXLogger;", "j", "Lio/cloudx/sdk/CloudXLogger;", "logger", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAuctionCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuctionCoordinator.kt\nio/cloudx/sdk/internal/ads/AuctionCoordinator\n+ 2 measureTime.kt\nkotlin/time/MeasureTimeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,128:1\n95#2:129\n135#2,3:130\n608#3:133\n*S KotlinDebug\n*F\n+ 1 AuctionCoordinator.kt\nio/cloudx/sdk/internal/ads/AuctionCoordinator\n*L\n54#1:129\n54#1:130,3\n118#1:133\n*E\n"})
public final class AuctionCoordinator<T extends CXAdapterDelegate> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final BidRequestProvider bidRequestProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final BidRequestProvider.Params bidRequestParams;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final BidApi bidApi;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EventTracker eventTracker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EventTelemetryTracker eventTelemetryTracker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final MetricsTelemetryTracker metricsTelemetryTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final TrackingFieldResolver trackingFieldResolver;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public final String adUnitName;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function2<AdapterParams, Continuation<? super T>, Object> createAdapter;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.AuctionCoordinator$runAuction$1, reason: invalid class name */
    /* JADX INFO: compiled from: AuctionCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.AuctionCoordinator", f = "AuctionCoordinator.kt", i = {0, 0, 1, 1, 1}, l = {45, 55}, m = "runAuction", n = {"auctionId", "bidToAuctionStart", "auctionId", "bidRequestJson", "mark$iv$iv"}, s = {"L$0", "J$0", "L$0", "L$1", "J$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ AuctionCoordinator<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AuctionCoordinator<T> auctionCoordinator, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = auctionCoordinator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return this.this$0.runAuction(0L, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AuctionCoordinator(@NotNull BidRequestProvider bidRequestProvider, @NotNull BidRequestProvider.Params bidRequestParams, @NotNull BidApi bidApi, @NotNull EventTracker eventTracker, @NotNull EventTelemetryTracker eventTelemetryTracker, @NotNull MetricsTelemetryTracker metricsTelemetryTracker, @NotNull TrackingFieldResolver trackingFieldResolver, @Nullable String str, @NotNull Function2<? super AdapterParams, ? super Continuation<? super T>, ? extends Object> createAdapter) {
        Intrinsics.checkNotNullParameter(bidRequestProvider, "bidRequestProvider");
        Intrinsics.checkNotNullParameter(bidRequestParams, "bidRequestParams");
        Intrinsics.checkNotNullParameter(bidApi, "bidApi");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        Intrinsics.checkNotNullParameter(eventTelemetryTracker, "eventTelemetryTracker");
        Intrinsics.checkNotNullParameter(metricsTelemetryTracker, "metricsTelemetryTracker");
        Intrinsics.checkNotNullParameter(trackingFieldResolver, "trackingFieldResolver");
        Intrinsics.checkNotNullParameter(createAdapter, "createAdapter");
        this.bidRequestProvider = bidRequestProvider;
        this.bidRequestParams = bidRequestParams;
        this.bidApi = bidApi;
        this.eventTracker = eventTracker;
        this.eventTelemetryTracker = eventTelemetryTracker;
        this.metricsTelemetryTracker = metricsTelemetryTracker;
        this.trackingFieldResolver = trackingFieldResolver;
        this.adUnitName = str;
        this.createAdapter = createAdapter;
        this.logger = CXLogger.INSTANCE.forComponent("AuctionCoordinator");
    }

    public static final Iterable d(SeatBid it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getBids();
    }

    public static final RankedBid e(Function2 function2, BidRequestProvider.Params params, String str, BidResponse bidResponse, Bid bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        return new RankedBid(bid, new AuctionCoordinator$toAuctionResponse$rankedBids$2$1(function2, params, bid, str, bidResponse, null));
    }

    public static /* synthetic */ Object runAuction$default(AuctionCoordinator auctionCoordinator, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        return auctionCoordinator.runAuction(j, continuation);
    }

    public final AuctionResponse<T> c(final BidResponse bidResponse, final BidRequestProvider.Params params, final Function2<? super AdapterParams, ? super Continuation<? super T>, ? extends Object> function2, final String str) {
        return new AuctionResponse<>(SequencesKt.toList(SequencesKt.sortedWith(SequencesKt.map(SequencesKt.flatMapIterable(CollectionsKt.asSequence(bidResponse.getSeatBids()), new Function1() { // from class: io.cloudx.sdk.internal.ads.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AuctionCoordinator.d((SeatBid) obj);
            }
        }), new Function1() { // from class: io.cloudx.sdk.internal.ads.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AuctionCoordinator.e(function2, params, str, bidResponse, (Bid) obj);
            }
        }), new Comparator() { // from class: io.cloudx.sdk.internal.ads.AuctionCoordinator$toAuctionResponse$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((RankedBid) t).getBid().getRank()), Integer.valueOf(((RankedBid) t2).getBid().getRank()));
            }
        })), str, bidResponse);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0106  */
    /* JADX WARN: Code duplicated, block: B:30:0x011d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0122  */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object runAuction(long j, @NotNull Continuation<? super CXResult<AuctionResponse<T>>> continuation) {
        AnonymousClass1 anonymousClass1;
        long jCurrentTimeMillis;
        String str;
        long j2;
        JSONObject jSONObject;
        String str2;
        CXResult cXResult;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                jCurrentTimeMillis = anonymousClass1.J$0;
                str = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = anonymousClass1.J$0;
                jSONObject = (JSONObject) anonymousClass1.L$1;
                String str3 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                str2 = str3;
            }
            TimedValue timedValue = new TimedValue((CXResult) obj, TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j2), (DefaultConstructorMarker) null);
            cXResult = (CXResult) timedValue.component1();
            long j3 = Duration.getInWholeMilliseconds-impl(timedValue.component2-UwyO8pc());
            this.trackingFieldResolver.setRequestData(str2, jSONObject);
            this.trackingFieldResolver.setSdkParam(str2, TrackingFieldResolver.SDK_PARAM_RESPONSE_IN_MILLIS, String.valueOf(j3));
            this.eventTracker.trackBidRequest(str2);
            this.eventTelemetryTracker.trackBidRequest(new TelemetryAuctionContext(str2, this.bidRequestParams.getAdUnitId(), this.bidRequestParams.getAdType().getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String(), this.adUnitName, null, null, null, 112, null));
            if (cXResult instanceof CXResult.Success) {
                return new CXResult.Success(c((BidResponse) ((CXResult.Success) cXResult).getValue(), this.bidRequestParams, this.createAdapter, str2));
            }
            if (cXResult instanceof CXResult.Failure) {
                return cXResult;
            }
            throw new NoWhenBranchMatchedException();
        }
        ResultKt.throwOnFailure(obj);
        String strRandomUUID = UtilsKt.randomUUID();
        if (j > 0) {
            this.metricsTelemetryTracker.track(new TelemetryMetric.LoadToBid(System.currentTimeMillis() - j));
        }
        jCurrentTimeMillis = System.currentTimeMillis();
        BidRequestProvider bidRequestProvider = this.bidRequestProvider;
        BidRequestProvider.Params params = this.bidRequestParams;
        anonymousClass1.L$0 = strRandomUUID;
        anonymousClass1.J$0 = jCurrentTimeMillis;
        anonymousClass1.label = 1;
        Object objCreateBidRequest = bidRequestProvider.createBidRequest(params, strRandomUUID, anonymousClass1);
        if (objCreateBidRequest == coroutine_suspended) {
            return coroutine_suspended;
        }
        str = strRandomUUID;
        obj = objCreateBidRequest;
        JSONObject jSONObject2 = (JSONObject) obj;
        this.metricsTelemetryTracker.track(new TelemetryMetric.BidToAuction(System.currentTimeMillis() - jCurrentTimeMillis));
        j2 = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
        BidApi bidApi = this.bidApi;
        String appKey = this.bidRequestParams.getAppKey();
        anonymousClass1.L$0 = str;
        anonymousClass1.L$1 = jSONObject2;
        anonymousClass1.J$0 = j2;
        anonymousClass1.label = 2;
        Object objRequestBid = bidApi.requestBid(appKey, jSONObject2, anonymousClass1);
        if (objRequestBid == coroutine_suspended) {
            return coroutine_suspended;
        }
        jSONObject = jSONObject2;
        obj = objRequestBid;
        str2 = str;
        TimedValue timedValue2 = new TimedValue((CXResult) obj, TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j2), (DefaultConstructorMarker) null);
        cXResult = (CXResult) timedValue2.component1();
        long j4 = Duration.getInWholeMilliseconds-impl(timedValue2.component2-UwyO8pc());
        this.trackingFieldResolver.setRequestData(str2, jSONObject);
        this.trackingFieldResolver.setSdkParam(str2, TrackingFieldResolver.SDK_PARAM_RESPONSE_IN_MILLIS, String.valueOf(j4));
        this.eventTracker.trackBidRequest(str2);
        this.eventTelemetryTracker.trackBidRequest(new TelemetryAuctionContext(str2, this.bidRequestParams.getAdUnitId(), this.bidRequestParams.getAdType().getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String(), this.adUnitName, null, null, null, 112, null));
        if (cXResult instanceof CXResult.Success) {
            return new CXResult.Success(c((BidResponse) ((CXResult.Success) cXResult).getValue(), this.bidRequestParams, this.createAdapter, str2));
        }
        if (cXResult instanceof CXResult.Failure) {
            return cXResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* synthetic */ AuctionCoordinator(BidRequestProvider bidRequestProvider, BidRequestProvider.Params params, BidApi bidApi, EventTracker eventTracker, EventTelemetryTracker eventTelemetryTracker, MetricsTelemetryTracker metricsTelemetryTracker, TrackingFieldResolver trackingFieldResolver, String str, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bidRequestProvider, params, bidApi, eventTracker, eventTelemetryTracker, metricsTelemetryTracker, trackingFieldResolver, (i & Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) != 0 ? null : str, function2);
    }
}
