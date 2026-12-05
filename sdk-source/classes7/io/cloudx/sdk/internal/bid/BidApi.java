package io.cloudx.sdk.internal.bid;

import android.content.Context;
import io.cloudx.sdk.internal.httpclient.CXRequestType;
import io.cloudx.sdk.internal.httpclient.CloudXHttpClient;
import io.cloudx.sdk.internal.httpclient.HttpExtensionsKt;
import io.cloudx.sdk.internal.httpclient.RetryStrategy;
import io.cloudx.sdk.internal.telemetry.EventTelemetryTracker;
import io.cloudx.sdk.internal.tracker.EventTracker;
import io.cloudx.sdk.internal.tracker.TrackingFieldResolver;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtilsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: BidApi.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J&\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001d\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lio/cloudx/sdk/internal/bid/BidApi;", "", "Landroid/content/Context;", "context", "", "endpointUrl", "", "timeoutMillis", "", "maxRetries", "Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;", "trackingFieldResolver", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "eventTracker", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "eventTelemetryTracker", "Lio/cloudx/sdk/internal/bid/BidResponseOverrideLoader;", "bidResponseOverrideLoader", "Lokhttp3/OkHttpClient;", "httpClient", "<init>", "(Landroid/content/Context;Ljava/lang/String;JILio/cloudx/sdk/internal/tracker/TrackingFieldResolver;Lio/cloudx/sdk/internal/tracker/EventTracker;Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;Lio/cloudx/sdk/internal/bid/BidResponseOverrideLoader;Lokhttp3/OkHttpClient;)V", "appKey", "Lorg/json/JSONObject;", "bidRequest", "Lio/cloudx/sdk/internal/util/CXResult;", "Lio/cloudx/sdk/internal/bid/BidResponse;", "requestBid", "(Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "json", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/String;", "b", "J", "c", "I", "d", "Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;", "e", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "f", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "g", "Lio/cloudx/sdk/internal/bid/BidResponseOverrideLoader;", "h", "Lokhttp3/OkHttpClient;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBidApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BidApi.kt\nio/cloudx/sdk/internal/bid/BidApi\n+ 2 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt\n*L\n1#1,71:1\n66#2:72\n80#2:73\n*S KotlinDebug\n*F\n+ 1 BidApi.kt\nio/cloudx/sdk/internal/bid/BidApi\n*L\n51#1:72\n51#1:73\n*E\n"})
public final class BidApi {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String endpointUrl;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long timeoutMillis;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int maxRetries;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TrackingFieldResolver trackingFieldResolver;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EventTracker eventTracker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final EventTelemetryTracker eventTelemetryTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final BidResponseOverrideLoader bidResponseOverrideLoader;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final OkHttpClient httpClient;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.bid.BidApi$requestBid$1, reason: invalid class name */
    /* JADX INFO: compiled from: BidApi.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.bid.BidApi", f = "BidApi.kt", i = {0, 0}, l = {39, 40, 72}, m = "requestBid", n = {"appKey", "bidRequest"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return BidApi.this.requestBid(null, null, this);
        }
    }

    public BidApi(@NotNull Context context, @NotNull String endpointUrl, long j, int i, @NotNull TrackingFieldResolver trackingFieldResolver, @NotNull EventTracker eventTracker, @NotNull EventTelemetryTracker eventTelemetryTracker, @NotNull BidResponseOverrideLoader bidResponseOverrideLoader, @NotNull OkHttpClient httpClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(endpointUrl, "endpointUrl");
        Intrinsics.checkNotNullParameter(trackingFieldResolver, "trackingFieldResolver");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        Intrinsics.checkNotNullParameter(eventTelemetryTracker, "eventTelemetryTracker");
        Intrinsics.checkNotNullParameter(bidResponseOverrideLoader, "bidResponseOverrideLoader");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.endpointUrl = endpointUrl;
        this.timeoutMillis = j;
        this.maxRetries = i;
        this.trackingFieldResolver = trackingFieldResolver;
        this.eventTracker = eventTracker;
        this.eventTelemetryTracker = eventTelemetryTracker;
        this.bidResponseOverrideLoader = bidResponseOverrideLoader;
        this.httpClient = httpClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, Continuation<? super CXResult<BidResponse>> continuation) {
        BidApi$parseSuccessBid$1 bidApi$parseSuccessBid$1;
        if (continuation instanceof BidApi$parseSuccessBid$1) {
            bidApi$parseSuccessBid$1 = (BidApi$parseSuccessBid$1) continuation;
            int i = bidApi$parseSuccessBid$1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                bidApi$parseSuccessBid$1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                bidApi$parseSuccessBid$1 = new BidApi$parseSuccessBid$1(this, continuation);
            }
        } else {
            bidApi$parseSuccessBid$1 = new BidApi$parseSuccessBid$1(this, continuation);
        }
        Object objJsonToBidResponse = bidApi$parseSuccessBid$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bidApi$parseSuccessBid$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objJsonToBidResponse);
            EventTracker eventTracker = this.eventTracker;
            EventTelemetryTracker eventTelemetryTracker = this.eventTelemetryTracker;
            bidApi$parseSuccessBid$1.L$0 = str;
            bidApi$parseSuccessBid$1.label = 1;
            objJsonToBidResponse = JsonToBidResponseKt.jsonToBidResponse(str, eventTracker, eventTelemetryTracker, bidApi$parseSuccessBid$1);
            if (objJsonToBidResponse == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) bidApi$parseSuccessBid$1.L$0;
            ResultKt.throwOnFailure(objJsonToBidResponse);
        }
        CXResult cXResult = (CXResult) objJsonToBidResponse;
        if (cXResult instanceof CXResult.Success) {
            this.trackingFieldResolver.setResponseData(((BidResponse) ((CXResult.Success) cXResult).getValue()).getAuctionId(), new JSONObject(str));
        }
        return objJsonToBidResponse;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Nullable
    public final Object requestBid(@NotNull String str, @NotNull JSONObject jSONObject, @NotNull Continuation<? super CXResult<BidResponse>> continuation) {
        AnonymousClass1 anonymousClass1;
        String str2;
        JSONObject jSONObject2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objLoadBidResponseOverride = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLoadBidResponseOverride);
            BidResponseOverrideLoader bidResponseOverrideLoader = this.bidResponseOverrideLoader;
            str2 = str;
            anonymousClass2.L$0 = str2;
            jSONObject2 = jSONObject;
            anonymousClass2.L$1 = jSONObject2;
            anonymousClass2.label = 1;
            objLoadBidResponseOverride = bidResponseOverrideLoader.loadBidResponseOverride(anonymousClass2);
            if (objLoadBidResponseOverride == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    ResultKt.throwOnFailure(objLoadBidResponseOverride);
                }
                if (i2 == 3) {
                    ResultKt.throwOnFailure(objLoadBidResponseOverride);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            JSONObject jSONObject3 = (JSONObject) anonymousClass2.L$1;
            String str3 = (String) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objLoadBidResponseOverride);
            jSONObject2 = jSONObject3;
            str2 = str3;
        }
        CXResult cXResult = (CXResult) objLoadBidResponseOverride;
        if (cXResult instanceof CXResult.Success) {
            String str4 = (String) ((CXResult.Success) cXResult).getValue();
            anonymousClass2.L$0 = null;
            anonymousClass2.L$1 = null;
            anonymousClass2.label = 2;
            objLoadBidResponseOverride = a(str4, anonymousClass2);
            return objLoadBidResponseOverride == coroutine_suspended ? coroutine_suspended : objLoadBidResponseOverride;
        }
        if (cXResult instanceof CXResult.Failure) {
            return cXResult;
        }
        if (cXResult != null) {
            throw new NoWhenBranchMatchedException();
        }
        Request.Builder builderTag = HttpExtensionsKt.withBearerAuth(new Request.Builder().url(this.endpointUrl), str2).tag(CXRequestType.class, CXRequestType.BID);
        RequestBody.Companion companion = RequestBody.Companion;
        String string = jSONObject2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        BidApi$requestBid$$inlined$executeRequest$1 bidApi$requestBid$$inlined$executeRequest$1 = new BidApi$requestBid$$inlined$executeRequest$1(this.httpClient, builderTag.post(companion.create(string, HttpExtensionsKt.getJSON_MEDIA_TYPE())).build(), new RetryStrategy.Constant(this.maxRetries, 0L, 0L, 6, null), Boxing.boxLong(this.timeoutMillis), null, this, HttpExtensionsKt.standardCloudXNoContentHandler());
        anonymousClass2.L$0 = null;
        anonymousClass2.L$1 = null;
        anonymousClass2.label = 3;
        objLoadBidResponseOverride = ThreadUtilsKt.withIOContext(bidApi$requestBid$$inlined$executeRequest$1, anonymousClass2);
        return objLoadBidResponseOverride == coroutine_suspended ? coroutine_suspended : objLoadBidResponseOverride;
    }

    public /* synthetic */ BidApi(Context context, String str, long j, int i, TrackingFieldResolver trackingFieldResolver, EventTracker eventTracker, EventTelemetryTracker eventTelemetryTracker, BidResponseOverrideLoader bidResponseOverrideLoader, OkHttpClient okHttpClient, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, j, i, trackingFieldResolver, eventTracker, eventTelemetryTracker, bidResponseOverrideLoader, (i2 & 256) != 0 ? CloudXHttpClient.INSTANCE.instance(context) : okHttpClient);
    }
}
