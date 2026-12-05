package io.cloudx.sdk.internal.telemetry;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.vungle.ads.internal.Constants;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.protos.Sdk;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCodeKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.store.CXPendingEventStore;
import io.cloudx.sdk.internal.time.TrustedClock;
import io.cloudx.sdk.internal.tracker.winloss.LossReason;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: EventTelemetryTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001^BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0015\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010\"\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#J9\u0010(\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J%\u0010*\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004¢\u0006\u0004\b*\u0010#J-\u0010-\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J5\u00101\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010/\u001a\u00020+2\u0006\u00100\u001a\u00020\u0004¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00042\b\u00104\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b5\u00106JB\u0010=\u001a\u00020\u00162\b\u00107\u001a\u0004\u0018\u00010\u00042\u0006\u00108\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0017\u0010<\u001a\u0013\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u001609¢\u0006\u0002\b;H\u0002¢\u0006\u0004\b=\u0010>J2\u0010?\u001a\u00020\u00162\b\u00107\u001a\u0004\u0018\u00010\u00042\u0017\u0010<\u001a\u0013\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u001609¢\u0006\u0002\b;H\u0002¢\u0006\u0004\b?\u0010@J4\u0010D\u001a\u00020\u00162\u0006\u00107\u001a\u00020\u00042\f\u0010B\u001a\b\u0012\u0004\u0012\u00020:0A2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000b0AH\u0082@¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010Y\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020[0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010S¨\u0006_"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "", "Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext;", "context", "", "configTelemetryPayload", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryEndpoints;", "endpoints", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryApi;", "api", "Lio/cloudx/sdk/internal/store/CXPendingEventStore;", "Lio/cloudx/sdk/internal/telemetry/PendingTelemetryEvent;", "pendingEventStore", "Lio/cloudx/sdk/internal/time/TrustedClock;", "trustedClock", "", "oncePerAuctionEvents", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext;Ljava/lang/String;Lio/cloudx/sdk/internal/telemetry/EventTelemetryEndpoints;Lio/cloudx/sdk/internal/telemetry/EventTelemetryApi;Lio/cloudx/sdk/internal/store/CXPendingEventStore;Lio/cloudx/sdk/internal/time/TrustedClock;Ljava/util/Set;Lkotlinx/coroutines/CoroutineScope;)V", "auctionId", "", "clearAuctionDedup", "(Ljava/lang/String;)V", "retryPendingEvents", "()V", "trackInit", "Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "auction", "trackBidRequest", "(Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;)V", "auctionTelemetryPayload", "bidTelemetryPayload", "trackLoadSuccess", "(Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;Ljava/lang/String;Ljava/lang/String;)V", "Lio/cloudx/sdk/internal/tracker/winloss/LossReason;", "lossReason", "Lio/cloudx/sdk/CloudXError;", MRAIDPresenter.ERROR, "trackLoss", "(Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/tracker/winloss/LossReason;Lio/cloudx/sdk/CloudXError;)V", "trackImpression", "", "clickCount", "trackClick", "(Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;Ljava/lang/String;Ljava/lang/String;I)V", "rewardAmount", "rewardLabel", "trackReward", "(Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "message", "details", "trackError", "(Ljava/lang/String;Ljava/lang/String;)V", "endpointUrl", "eventType", "Lkotlin/Function1;", "Lorg/json/JSONObject;", "Lkotlin/ExtensionFunctionType;", "block", "l", "(Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;Lkotlin/jvm/functions/Function1;)V", "k", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "payloads", "pendingEvents", "m", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext;", "b", "Ljava/lang/String;", "c", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryEndpoints;", "d", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryApi;", "e", "Lio/cloudx/sdk/internal/store/CXPendingEventStore;", "f", "Lio/cloudx/sdk/internal/time/TrustedClock;", "g", "Ljava/util/Set;", "h", "Lkotlinx/coroutines/CoroutineScope;", "Lio/cloudx/sdk/CloudXLogger;", "i", "Lio/cloudx/sdk/CloudXLogger;", "logger", "", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker$AuctionEventKey;", "j", "sentAuctionEvents", "AuctionEventKey", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventTelemetryTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventTelemetryTracker.kt\nio/cloudx/sdk/internal/telemetry/EventTelemetryTracker\n+ 2 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n46#2,2:215\n49#2:219\n1869#3,2:217\n1#4:220\n*S KotlinDebug\n*F\n+ 1 EventTelemetryTracker.kt\nio/cloudx/sdk/internal/telemetry/EventTelemetryTracker\n*L\n204#1:215,2\n204#1:219\n209#1:217,2\n*E\n"})
public final class EventTelemetryTracker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TelemetrySdkContext context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String configTelemetryPayload;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EventTelemetryEndpoints endpoints;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EventTelemetryApi api;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CXPendingEventStore<PendingTelemetryEvent> pendingEventStore;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TrustedClock trustedClock;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Set<String> oncePerAuctionEvents;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Set<AuctionEventKey> sentAuctionEvents;

    /* JADX INFO: compiled from: EventTelemetryTracker.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0013\u0010\b¨\u0006\u0014"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker$AuctionEventKey;", "", "", "auctionId", "eventType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "getEventType", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AuctionEventKey {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String auctionId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventType;

        public AuctionEventKey(@NotNull String auctionId, @NotNull String eventType) {
            Intrinsics.checkNotNullParameter(auctionId, "auctionId");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            this.auctionId = auctionId;
            this.eventType = eventType;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAuctionId() {
            return this.auctionId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AuctionEventKey)) {
                return false;
            }
            AuctionEventKey auctionEventKey = (AuctionEventKey) other;
            return Intrinsics.areEqual(this.auctionId, auctionEventKey.auctionId) && Intrinsics.areEqual(this.eventType, auctionEventKey.eventType);
        }

        public int hashCode() {
            return (this.auctionId.hashCode() * 31) + this.eventType.hashCode();
        }

        @NotNull
        public String toString() {
            return "AuctionEventKey(auctionId=" + this.auctionId + ", eventType=" + this.eventType + ')';
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.telemetry.EventTelemetryTracker$retryPendingEvents$1, reason: invalid class name */
    /* JADX INFO: compiled from: EventTelemetryTracker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.telemetry.EventTelemetryTracker$retryPendingEvents$1", f = "EventTelemetryTracker.kt", i = {0, 1}, l = {55, 61}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nEventTelemetryTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventTelemetryTracker.kt\nio/cloudx/sdk/internal/telemetry/EventTelemetryTracker$retryPendingEvents$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n1491#2:215\n1516#2,3:216\n1519#2,3:226\n1617#2,9:230\n1869#2:239\n1870#2:242\n1626#2:243\n384#3,7:219\n216#4:229\n217#4:244\n1#5:240\n1#5:241\n*S KotlinDebug\n*F\n+ 1 EventTelemetryTracker.kt\nio/cloudx/sdk/internal/telemetry/EventTelemetryTracker$retryPendingEvents$1\n*L\n58#1:215\n58#1:216,3\n58#1:226,3\n60#1:230,9\n60#1:239\n60#1:242\n60#1:243\n58#1:219,7\n58#1:229\n58#1:244\n60#1:241\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = EventTelemetryTracker.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:30:0x00de  */
        /* JADX WARN: Code duplicated, block: B:37:0x0105  */
        /* JADX WARN: Code duplicated, block: B:48:0x011c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:0: B:25:0x00b4->B:51:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:52:0x010a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:55:0x00d8 A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            CoroutineScope coroutineScope2;
            Iterator it;
            EventTelemetryTracker eventTelemetryTracker;
            String str;
            List<PendingTelemetryEvent> list;
            ArrayList arrayList;
            Object objM282constructorimpl;
            JSONObject jSONObject;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (Iterator) this.L$2;
                    eventTelemetryTracker = (EventTelemetryTracker) this.L$1;
                    coroutineScope2 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    str = (String) entry.getKey();
                    list = (List) entry.getValue();
                    arrayList = new ArrayList();
                    for (PendingTelemetryEvent pendingTelemetryEvent : list) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM282constructorimpl = Result.m282constructorimpl(new JSONObject(pendingTelemetryEvent.getEvent()));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m287isFailureimpl(objM282constructorimpl)) {
                            objM282constructorimpl = null;
                        }
                        jSONObject = (JSONObject) objM282constructorimpl;
                        if (jSONObject != null) {
                            arrayList.add(jSONObject);
                        }
                    }
                    this.L$0 = coroutineScope2;
                    this.L$1 = eventTelemetryTracker;
                    this.L$2 = it;
                    this.label = 2;
                    if (eventTelemetryTracker.m(str, arrayList, list, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            CXPendingEventStore cXPendingEventStore = EventTelemetryTracker.this.pendingEventStore;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = cXPendingEventStore.readAllAndClear(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            List list2 = (List) obj;
            if (list2.isEmpty()) {
                return Unit.INSTANCE;
            }
            CloudXLogger.DefaultImpls.d$default(EventTelemetryTracker.this.logger, "Retrying " + list2.size() + " pending telemetry events", null, 2, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : list2) {
                String endpointUrl = ((PendingTelemetryEvent) obj2).getEndpointUrl();
                Object arrayList2 = linkedHashMap.get(endpointUrl);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(endpointUrl, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            EventTelemetryTracker eventTelemetryTracker2 = EventTelemetryTracker.this;
            coroutineScope2 = coroutineScope;
            it = linkedHashMap.entrySet().iterator();
            eventTelemetryTracker = eventTelemetryTracker2;
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                str = (String) entry2.getKey();
                list = (List) entry2.getValue();
                arrayList = new ArrayList();
                while (r7.hasNext()) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM282constructorimpl = Result.m282constructorimpl(new JSONObject(pendingTelemetryEvent.getEvent()));
                    if (Result.m287isFailureimpl(objM282constructorimpl)) {
                        objM282constructorimpl = null;
                    }
                    jSONObject = (JSONObject) objM282constructorimpl;
                    if (jSONObject != null) {
                        arrayList.add(jSONObject);
                    }
                }
                this.L$0 = coroutineScope2;
                this.L$1 = eventTelemetryTracker;
                this.L$2 = it;
                this.label = 2;
                if (eventTelemetryTracker.m(str, arrayList, list, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public EventTelemetryTracker(@NotNull TelemetrySdkContext context, @NotNull String configTelemetryPayload, @NotNull EventTelemetryEndpoints endpoints, @NotNull EventTelemetryApi api, @NotNull CXPendingEventStore<PendingTelemetryEvent> pendingEventStore, @NotNull TrustedClock trustedClock, @NotNull Set<String> oncePerAuctionEvents, @NotNull CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configTelemetryPayload, "configTelemetryPayload");
        Intrinsics.checkNotNullParameter(endpoints, "endpoints");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(pendingEventStore, "pendingEventStore");
        Intrinsics.checkNotNullParameter(trustedClock, "trustedClock");
        Intrinsics.checkNotNullParameter(oncePerAuctionEvents, "oncePerAuctionEvents");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.context = context;
        this.configTelemetryPayload = configTelemetryPayload;
        this.endpoints = endpoints;
        this.api = api;
        this.pendingEventStore = pendingEventStore;
        this.trustedClock = trustedClock;
        this.oncePerAuctionEvents = oncePerAuctionEvents;
        this.scope = scope;
        this.logger = CXLogger.INSTANCE.forComponent("EventTelemetryTracker");
        this.sentAuctionEvents = new LinkedHashSet();
    }

    public static final boolean j(String str, AuctionEventKey it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getAuctionId(), str);
    }

    public static final Unit n(TelemetryAuctionContext telemetryAuctionContext, JSONObject postAuctionEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(postAuctionEvent, "$this$postAuctionEvent");
        postAuctionEvent.put("auction", telemetryAuctionContext.toJson());
        return Unit.INSTANCE;
    }

    public static final Unit o(TelemetryAuctionContext telemetryAuctionContext, String str, String str2, int i, JSONObject postAuctionEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(postAuctionEvent, "$this$postAuctionEvent");
        postAuctionEvent.put("auction", telemetryAuctionContext.toJson());
        if (str.length() > 0) {
            postAuctionEvent.put("auctionTelemetryPayload", str);
        }
        if (str2.length() > 0) {
            postAuctionEvent.put("bidTelemetryPayload", str2);
        }
        postAuctionEvent.put("clickCount", i);
        return Unit.INSTANCE;
    }

    public static final Unit p(String str, String str2, JSONObject postAsync) throws JSONException {
        Intrinsics.checkNotNullParameter(postAsync, "$this$postAsync");
        postAsync.put("message", str);
        if (str2 != null) {
            if (StringsKt.isBlank(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                postAsync.put("details", str2);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit q(TelemetryAuctionContext telemetryAuctionContext, String str, String str2, JSONObject postAuctionEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(postAuctionEvent, "$this$postAuctionEvent");
        postAuctionEvent.put("auction", telemetryAuctionContext.toJson());
        if (str.length() > 0) {
            postAuctionEvent.put("auctionTelemetryPayload", str);
        }
        if (str2.length() > 0) {
            postAuctionEvent.put("bidTelemetryPayload", str2);
        }
        return Unit.INSTANCE;
    }

    public static final Unit r(JSONObject postAsync) {
        Intrinsics.checkNotNullParameter(postAsync, "$this$postAsync");
        return Unit.INSTANCE;
    }

    public static final Unit s(TelemetryAuctionContext telemetryAuctionContext, String str, String str2, JSONObject postAuctionEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(postAuctionEvent, "$this$postAuctionEvent");
        postAuctionEvent.put("auction", telemetryAuctionContext.toJson());
        if (str.length() > 0) {
            postAuctionEvent.put("auctionTelemetryPayload", str);
        }
        if (str2.length() > 0) {
            postAuctionEvent.put("bidTelemetryPayload", str2);
        }
        return Unit.INSTANCE;
    }

    public static final Unit t(TelemetryAuctionContext telemetryAuctionContext, String str, String str2, LossReason lossReason, CloudXError cloudXError, JSONObject postAuctionEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(postAuctionEvent, "$this$postAuctionEvent");
        postAuctionEvent.put("auction", telemetryAuctionContext.toJson());
        if (str.length() > 0) {
            postAuctionEvent.put("auctionTelemetryPayload", str);
        }
        if (str2.length() > 0) {
            postAuctionEvent.put("bidTelemetryPayload", str2);
        }
        postAuctionEvent.put("lossReason", lossReason.getCode());
        if (cloudXError != null) {
            postAuctionEvent.put("errorCode", cloudXError.getCode().getCode());
            postAuctionEvent.put("errorMessage", cloudXError.getMessage());
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void trackLoss$default(EventTelemetryTracker eventTelemetryTracker, TelemetryAuctionContext telemetryAuctionContext, String str, String str2, LossReason lossReason, CloudXError cloudXError, int i, Object obj) {
        if ((i & 16) != 0) {
            cloudXError = null;
        }
        eventTelemetryTracker.trackLoss(telemetryAuctionContext, str, str2, lossReason, cloudXError);
    }

    public static final Unit u(TelemetryAuctionContext telemetryAuctionContext, String str, String str2, int i, String str3, JSONObject postAuctionEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(postAuctionEvent, "$this$postAuctionEvent");
        postAuctionEvent.put("auction", telemetryAuctionContext.toJson());
        if (str.length() > 0) {
            postAuctionEvent.put("auctionTelemetryPayload", str);
        }
        if (str2.length() > 0) {
            postAuctionEvent.put("bidTelemetryPayload", str2);
        }
        postAuctionEvent.put("rewardAmount", i);
        postAuctionEvent.put("rewardLabel", str3);
        return Unit.INSTANCE;
    }

    public final void clearAuctionDedup(@NotNull final String auctionId) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        synchronized (this.sentAuctionEvents) {
            CollectionsKt.removeAll(this.sentAuctionEvents, new Function1() { // from class: io.cloudx.sdk.internal.telemetry.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(EventTelemetryTracker.j(auctionId, (EventTelemetryTracker.AuctionEventKey) obj));
                }
            });
        }
    }

    public final void k(String endpointUrl, Function1<? super JSONObject, Unit> block) {
        if (endpointUrl == null) {
            return;
        }
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new EventTelemetryTracker$postAsync$1(this, endpointUrl, this.trustedClock.now(), block, null), 3, (Object) null);
    }

    public final void l(String endpointUrl, String eventType, TelemetryAuctionContext auction, Function1<? super JSONObject, Unit> block) {
        if (this.oncePerAuctionEvents.contains(eventType)) {
            AuctionEventKey auctionEventKey = new AuctionEventKey(auction.getAuctionId(), eventType);
            synchronized (this.sentAuctionEvents) {
                if (!this.sentAuctionEvents.add(auctionEventKey)) {
                    CloudXLogger.DefaultImpls.d$default(this.logger, "Suppressing duplicate " + eventType + " for auction " + auction.getAuctionId(), null, 2, null);
                    return;
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        k(endpointUrl, block);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[LOOP:0: B:25:0x00b4->B:35:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(String str, List<? extends JSONObject> list, List<PendingTelemetryEvent> list2, Continuation<? super Unit> continuation) {
        EventTelemetryTracker$sendAndPersistOnFailure$1 eventTelemetryTracker$sendAndPersistOnFailure$1;
        Iterator it;
        CXResult cXResult;
        PendingTelemetryEvent pendingTelemetryEvent;
        CXPendingEventStore<PendingTelemetryEvent> cXPendingEventStore;
        if (continuation instanceof EventTelemetryTracker$sendAndPersistOnFailure$1) {
            eventTelemetryTracker$sendAndPersistOnFailure$1 = (EventTelemetryTracker$sendAndPersistOnFailure$1) continuation;
            int i = eventTelemetryTracker$sendAndPersistOnFailure$1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                eventTelemetryTracker$sendAndPersistOnFailure$1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                eventTelemetryTracker$sendAndPersistOnFailure$1 = new EventTelemetryTracker$sendAndPersistOnFailure$1(this, continuation);
            }
        } else {
            eventTelemetryTracker$sendAndPersistOnFailure$1 = new EventTelemetryTracker$sendAndPersistOnFailure$1(this, continuation);
        }
        Object objPost = eventTelemetryTracker$sendAndPersistOnFailure$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eventTelemetryTracker$sendAndPersistOnFailure$1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                list2 = (List) eventTelemetryTracker$sendAndPersistOnFailure$1.L$0;
                ResultKt.throwOnFailure(objPost);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) eventTelemetryTracker$sendAndPersistOnFailure$1.L$1;
                cXResult = (CXResult) eventTelemetryTracker$sendAndPersistOnFailure$1.L$0;
                ResultKt.throwOnFailure(objPost);
            }
            while (it.hasNext()) {
                pendingTelemetryEvent = (PendingTelemetryEvent) it.next();
                cXPendingEventStore = this.pendingEventStore;
                eventTelemetryTracker$sendAndPersistOnFailure$1.L$0 = cXResult;
                eventTelemetryTracker$sendAndPersistOnFailure$1.L$1 = it;
                eventTelemetryTracker$sendAndPersistOnFailure$1.label = 2;
                if (cXPendingEventStore.append(pendingTelemetryEvent, eventTelemetryTracker$sendAndPersistOnFailure$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objPost);
        EventTelemetryApi eventTelemetryApi = this.api;
        eventTelemetryTracker$sendAndPersistOnFailure$1.L$0 = list2;
        eventTelemetryTracker$sendAndPersistOnFailure$1.label = 1;
        objPost = eventTelemetryApi.post(str, list, eventTelemetryTracker$sendAndPersistOnFailure$1);
        if (objPost == coroutine_suspended) {
            return coroutine_suspended;
        }
        CXResult cXResult2 = (CXResult) objPost;
        if (cXResult2 instanceof CXResult.Failure) {
            if (CloudXErrorCodeKt.isNonRetryableClientError(((CXResult.Failure) cXResult2).getError().getCode())) {
                CloudXLogger.DefaultImpls.w$default(this.logger, "Discarding " + list2.size() + " telemetry events after client error", null, 2, null);
            } else {
                CloudXLogger.DefaultImpls.d$default(this.logger, "Persisting " + list2.size() + " failed telemetry events for retry", null, 2, null);
                it = list2.iterator();
                cXResult = cXResult2;
                while (it.hasNext()) {
                    pendingTelemetryEvent = (PendingTelemetryEvent) it.next();
                    cXPendingEventStore = this.pendingEventStore;
                    eventTelemetryTracker$sendAndPersistOnFailure$1.L$0 = cXResult;
                    eventTelemetryTracker$sendAndPersistOnFailure$1.L$1 = it;
                    eventTelemetryTracker$sendAndPersistOnFailure$1.label = 2;
                    if (cXPendingEventStore.append(pendingTelemetryEvent, eventTelemetryTracker$sendAndPersistOnFailure$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final void retryPendingEvents() {
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final void trackBidRequest(@NotNull final TelemetryAuctionContext auction) {
        Intrinsics.checkNotNullParameter(auction, "auction");
        l(this.endpoints.getBidReq(), "bidReq", auction, new Function1() { // from class: io.cloudx.sdk.internal.telemetry.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EventTelemetryTracker.n(auction, (JSONObject) obj);
            }
        });
    }

    public final void trackClick(@NotNull final TelemetryAuctionContext auction, @NotNull final String auctionTelemetryPayload, @NotNull final String bidTelemetryPayload, final int clickCount) {
        Intrinsics.checkNotNullParameter(auction, "auction");
        Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
        Intrinsics.checkNotNullParameter(bidTelemetryPayload, "bidTelemetryPayload");
        l(this.endpoints.getClick(), TTEDPEventConstants.EDP_EVENT_NAME_CLICK, auction, new Function1() { // from class: io.cloudx.sdk.internal.telemetry.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EventTelemetryTracker.o(auction, auctionTelemetryPayload, bidTelemetryPayload, clickCount, (JSONObject) obj);
            }
        });
    }

    public final void trackError(@NotNull final String message, @Nullable final String details) {
        Intrinsics.checkNotNullParameter(message, "message");
        k(this.endpoints.getError(), new Function1() { // from class: io.cloudx.sdk.internal.telemetry.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EventTelemetryTracker.p(message, details, (JSONObject) obj);
            }
        });
    }

    public final void trackImpression(@NotNull final TelemetryAuctionContext auction, @NotNull final String auctionTelemetryPayload, @NotNull final String bidTelemetryPayload) {
        Intrinsics.checkNotNullParameter(auction, "auction");
        Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
        Intrinsics.checkNotNullParameter(bidTelemetryPayload, "bidTelemetryPayload");
        l(this.endpoints.getImpression(), Constants.IMPRESSION, auction, new Function1() { // from class: io.cloudx.sdk.internal.telemetry.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EventTelemetryTracker.q(auction, auctionTelemetryPayload, bidTelemetryPayload, (JSONObject) obj);
            }
        });
    }

    public final void trackInit() {
        k(this.endpoints.getInit(), new Function1() { // from class: io.cloudx.sdk.internal.telemetry.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EventTelemetryTracker.r((JSONObject) obj);
            }
        });
    }

    public final void trackLoadSuccess(@NotNull final TelemetryAuctionContext auction, @NotNull final String auctionTelemetryPayload, @NotNull final String bidTelemetryPayload) {
        Intrinsics.checkNotNullParameter(auction, "auction");
        Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
        Intrinsics.checkNotNullParameter(bidTelemetryPayload, "bidTelemetryPayload");
        l(this.endpoints.getLoadSuccess(), "loadSuccess", auction, new Function1() { // from class: io.cloudx.sdk.internal.telemetry.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EventTelemetryTracker.s(auction, auctionTelemetryPayload, bidTelemetryPayload, (JSONObject) obj);
            }
        });
    }

    public final void trackLoss(@NotNull final TelemetryAuctionContext auction, @NotNull final String auctionTelemetryPayload, @NotNull final String bidTelemetryPayload, @NotNull final LossReason lossReason, @Nullable final CloudXError error) {
        Intrinsics.checkNotNullParameter(auction, "auction");
        Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
        Intrinsics.checkNotNullParameter(bidTelemetryPayload, "bidTelemetryPayload");
        Intrinsics.checkNotNullParameter(lossReason, "lossReason");
        l(this.endpoints.getLoss(), "loss", auction, new Function1() { // from class: io.cloudx.sdk.internal.telemetry.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EventTelemetryTracker.t(auction, auctionTelemetryPayload, bidTelemetryPayload, lossReason, error, (JSONObject) obj);
            }
        });
    }

    public final void trackReward(@NotNull final TelemetryAuctionContext auction, @NotNull final String auctionTelemetryPayload, @NotNull final String bidTelemetryPayload, final int rewardAmount, @NotNull final String rewardLabel) {
        Intrinsics.checkNotNullParameter(auction, "auction");
        Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
        Intrinsics.checkNotNullParameter(bidTelemetryPayload, "bidTelemetryPayload");
        Intrinsics.checkNotNullParameter(rewardLabel, "rewardLabel");
        l(this.endpoints.getReward(), "reward", auction, new Function1() { // from class: io.cloudx.sdk.internal.telemetry.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EventTelemetryTracker.u(auction, auctionTelemetryPayload, bidTelemetryPayload, rewardAmount, rewardLabel, (JSONObject) obj);
            }
        });
    }

    public /* synthetic */ EventTelemetryTracker(TelemetrySdkContext telemetrySdkContext, String str, EventTelemetryEndpoints eventTelemetryEndpoints, EventTelemetryApi eventTelemetryApi, CXPendingEventStore cXPendingEventStore, TrustedClock trustedClock, Set set, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(telemetrySdkContext, str, eventTelemetryEndpoints, eventTelemetryApi, cXPendingEventStore, trustedClock, (i & 64) != 0 ? SetsKt.emptySet() : set, (i & Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) != 0 ? ThreadUtils.INSTANCE.createIOScope("EventTelemetryTracker") : coroutineScope);
    }
}
