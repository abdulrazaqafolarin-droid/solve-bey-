package io.cloudx.sdk.internal.ads;

import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.AdType;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.ads.CXAdapterDelegate;
import io.cloudx.sdk.internal.bid.Bid;
import io.cloudx.sdk.internal.telemetry.EventTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.TelemetryAuctionContext;
import io.cloudx.sdk.internal.telemetry.TelemetryErrorKt;
import io.cloudx.sdk.internal.telemetry.TelemetryMetric;
import io.cloudx.sdk.internal.tracker.EventTracker;
import io.cloudx.sdk.internal.tracker.metrics.MetricsData;
import io.cloudx.sdk.internal.tracker.metrics.MetricsTracker;
import io.cloudx.sdk.internal.tracker.metrics.MetricsType;
import io.cloudx.sdk.internal.tracker.winloss.BidLifecycleEvent;
import io.cloudx.sdk.internal.tracker.winloss.LossReason;
import io.cloudx.sdk.internal.tracker.winloss.WinLossTracker;
import io.cloudx.sdk.internal.util.CXResult;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdLoader.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 U*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0002VUBa\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001dJ \u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\b\b\u0002\u0010\u001e\u001a\u00020\tH\u0086@¢\u0006\u0004\b \u0010!J$\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"H\u0082@¢\u0006\u0004\b$\u0010%J+\u0010(\u001a\u00020\u00192\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0002¢\u0006\u0004\b(\u0010)J1\u0010,\u001a\u00020\u00192\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"2\u0012\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000&0*H\u0002¢\u0006\u0004\b,\u0010-J3\u00100\u001a\u00020\u00192\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J%\u00104\u001a\u000203*\b\u0012\u0004\u0012\u00028\u00000\"2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b4\u00105J4\u00109\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u001c\u00108\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000007\u0012\u0006\u0012\u0004\u0018\u00010\u000306H\u0082@¢\u0006\u0004\b9\u0010:J=\u0010<\u001a\u00020\u00192\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&2\u0006\u0010;\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010>R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010>R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010?R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010@R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010AR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010BR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010ER\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR$\u0010T\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S¨\u0006W"}, d2 = {"Lio/cloudx/sdk/internal/ads/AdLoader;", "Lio/cloudx/sdk/internal/ads/CXAdapterDelegate;", "T", "", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "adUnitName", "Lio/cloudx/sdk/internal/ads/AuctionCoordinator;", "auctionCoordinator", "", "adapterLoadTimeoutMillis", "Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;", "winLossTracker", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "eventTracker", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "eventTelemetryTracker", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "metricsTracker", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "metricsTelemetryTracker", "Lio/cloudx/sdk/internal/AdType;", "adType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/ads/AuctionCoordinator;JLio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;Lio/cloudx/sdk/internal/tracker/EventTracker;Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;Lio/cloudx/sdk/internal/AdType;)V", "", "clearAuctionDedup", "()V", "auctionId", "(Ljava/lang/String;)V", "loadStartTimeMs", "Lio/cloudx/sdk/internal/util/CXResult;", "load", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/cloudx/sdk/internal/ads/AuctionResponse;", "auctionResponse", "b", "(Lio/cloudx/sdk/internal/ads/AuctionResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/cloudx/sdk/internal/ads/RankedBid;", "rankedBid", "e", "(Lio/cloudx/sdk/internal/ads/AuctionResponse;Lio/cloudx/sdk/internal/ads/RankedBid;)V", "", "losers", "d", "(Lio/cloudx/sdk/internal/ads/AuctionResponse;Ljava/util/List;)V", "Lio/cloudx/sdk/CloudXError;", MRAIDPresenter.ERROR, "c", "(Lio/cloudx/sdk/internal/ads/AuctionResponse;Lio/cloudx/sdk/internal/ads/RankedBid;Lio/cloudx/sdk/CloudXError;)V", "winningBidderName", "Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "f", "(Lio/cloudx/sdk/internal/ads/AuctionResponse;Ljava/lang/String;)Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "createAdapter", "a", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "durationMs", "h", "(Lio/cloudx/sdk/internal/ads/AuctionResponse;Lio/cloudx/sdk/internal/ads/RankedBid;JLio/cloudx/sdk/CloudXError;)V", "Ljava/lang/String;", "Lio/cloudx/sdk/internal/ads/AuctionCoordinator;", "J", "Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "g", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "i", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "j", "Lio/cloudx/sdk/internal/AdType;", "Lio/cloudx/sdk/CloudXLogger;", "k", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Lio/cloudx/sdk/internal/ads/AdLoader$AuctionSnapshot;", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "l", "Lio/cloudx/sdk/internal/ads/AdLoader$AuctionSnapshot;", "getLastAuctionSnapshot", "()Lio/cloudx/sdk/internal/ads/AdLoader$AuctionSnapshot;", "lastAuctionSnapshot", "Companion", "AuctionSnapshot", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdLoader.kt\nio/cloudx/sdk/internal/ads/AdLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,315:1\n1#2:316\n68#3,3:317\n1869#4,2:320\n*S KotlinDebug\n*F\n+ 1 AdLoader.kt\nio/cloudx/sdk/internal/ads/AdLoader\n*L\n86#1:317,3\n166#1:320,2\n*E\n"})
public final class AdLoader<T extends CXAdapterDelegate> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final MutableSharedFlow<AuctionResult> m;

    @NotNull
    public static final SharedFlow<AuctionResult> n;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String adUnitId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final String adUnitName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AuctionCoordinator<T> auctionCoordinator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long adapterLoadTimeoutMillis;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final WinLossTracker winLossTracker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final EventTracker eventTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final EventTelemetryTracker eventTelemetryTracker;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final MetricsTracker metricsTracker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MetricsTelemetryTracker metricsTelemetryTracker;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final AdType adType;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public volatile AuctionSnapshot lastAuctionSnapshot;

    /* JADX INFO: compiled from: AdLoader.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lio/cloudx/sdk/internal/ads/AdLoader$AuctionSnapshot;", "", "Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "context", "", "telemetryPayload", "<init>", "(Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;Ljava/lang/String;)V", "component1", "()Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "component2", "()Ljava/lang/String;", "copy", "(Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;Ljava/lang/String;)Lio/cloudx/sdk/internal/ads/AdLoader$AuctionSnapshot;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "getContext", "b", "Ljava/lang/String;", "getTelemetryPayload", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AuctionSnapshot {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final TelemetryAuctionContext context;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String telemetryPayload;

        /* JADX WARN: Multi-variable type inference failed */
        public AuctionSnapshot() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ AuctionSnapshot copy$default(AuctionSnapshot auctionSnapshot, TelemetryAuctionContext telemetryAuctionContext, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                telemetryAuctionContext = auctionSnapshot.context;
            }
            if ((i & 2) != 0) {
                str = auctionSnapshot.telemetryPayload;
            }
            return auctionSnapshot.copy(telemetryAuctionContext, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TelemetryAuctionContext getContext() {
            return this.context;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTelemetryPayload() {
            return this.telemetryPayload;
        }

        @NotNull
        public final AuctionSnapshot copy(@Nullable TelemetryAuctionContext context, @NotNull String telemetryPayload) {
            Intrinsics.checkNotNullParameter(telemetryPayload, "telemetryPayload");
            return new AuctionSnapshot(context, telemetryPayload);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AuctionSnapshot)) {
                return false;
            }
            AuctionSnapshot auctionSnapshot = (AuctionSnapshot) other;
            return Intrinsics.areEqual(this.context, auctionSnapshot.context) && Intrinsics.areEqual(this.telemetryPayload, auctionSnapshot.telemetryPayload);
        }

        @Nullable
        public final TelemetryAuctionContext getContext() {
            return this.context;
        }

        @NotNull
        public final String getTelemetryPayload() {
            return this.telemetryPayload;
        }

        public int hashCode() {
            TelemetryAuctionContext telemetryAuctionContext = this.context;
            return ((telemetryAuctionContext == null ? 0 : telemetryAuctionContext.hashCode()) * 31) + this.telemetryPayload.hashCode();
        }

        @NotNull
        public String toString() {
            return "AuctionSnapshot(context=" + this.context + ", telemetryPayload=" + this.telemetryPayload + ')';
        }

        public AuctionSnapshot(@Nullable TelemetryAuctionContext telemetryAuctionContext, @NotNull String telemetryPayload) {
            Intrinsics.checkNotNullParameter(telemetryPayload, "telemetryPayload");
            this.context = telemetryAuctionContext;
            this.telemetryPayload = telemetryPayload;
        }

        public /* synthetic */ AuctionSnapshot(TelemetryAuctionContext telemetryAuctionContext, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : telemetryAuctionContext, (i & 2) != 0 ? "" : str);
        }
    }

    /* JADX INFO: compiled from: AdLoader.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/cloudx/sdk/internal/ads/AdLoader$Companion;", "", "<init>", "()V", "_auctionResults", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lio/cloudx/sdk/internal/ads/AuctionResult;", "auctionResults", "Lkotlinx/coroutines/flow/SharedFlow;", "getAuctionResults", "()Lkotlinx/coroutines/flow/SharedFlow;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SharedFlow<AuctionResult> getAuctionResults() {
            return AdLoader.n;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.AdLoader$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: AdLoader.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.AdLoader", f = "AdLoader.kt", i = {1}, l = {86, 87}, m = "load", n = {"response"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ AdLoader<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AdLoader<T> adLoader, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = adLoader;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return this.this$0.load(0L, this);
        }
    }

    static {
        MutableSharedFlow<AuctionResult> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(0, 1, BufferOverflow.DROP_OLDEST);
        m = MutableSharedFlow;
        n = FlowKt.asSharedFlow(MutableSharedFlow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdLoader(@NotNull String adUnitId, @Nullable String str, @NotNull AuctionCoordinator<T> auctionCoordinator, long j, @NotNull WinLossTracker winLossTracker, @NotNull EventTracker eventTracker, @NotNull EventTelemetryTracker eventTelemetryTracker, @NotNull MetricsTracker metricsTracker, @NotNull MetricsTelemetryTracker metricsTelemetryTracker, @NotNull AdType adType) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(auctionCoordinator, "auctionCoordinator");
        Intrinsics.checkNotNullParameter(winLossTracker, "winLossTracker");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        Intrinsics.checkNotNullParameter(eventTelemetryTracker, "eventTelemetryTracker");
        Intrinsics.checkNotNullParameter(metricsTracker, "metricsTracker");
        Intrinsics.checkNotNullParameter(metricsTelemetryTracker, "metricsTelemetryTracker");
        Intrinsics.checkNotNullParameter(adType, "adType");
        this.adUnitId = adUnitId;
        this.adUnitName = str;
        this.auctionCoordinator = auctionCoordinator;
        this.adapterLoadTimeoutMillis = j;
        this.winLossTracker = winLossTracker;
        this.eventTracker = eventTracker;
        this.eventTelemetryTracker = eventTelemetryTracker;
        this.metricsTracker = metricsTracker;
        this.metricsTelemetryTracker = metricsTelemetryTracker;
        this.adType = adType;
        this.logger = CXLogger.INSTANCE.forAdUnit("AdLoader", adUnitId);
        this.lastAuctionSnapshot = new AuctionSnapshot(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TelemetryAuctionContext g(AdLoader adLoader, AuctionResponse auctionResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return adLoader.f(auctionResponse, str);
    }

    public static /* synthetic */ Object load$default(AdLoader adLoader, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        return adLoader.load(j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a0 A[Catch: all -> 0x0035, Exception -> 0x0038, CancellationException -> 0x003b, TimeoutCancellationException -> 0x003e, TryCatch #5 {all -> 0x0035, blocks: (B:13:0x0031, B:41:0x0098, B:43:0x00a0, B:44:0x00a6, B:46:0x00b2, B:47:0x00bd, B:59:0x00e0, B:62:0x0128, B:63:0x0129), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a6 A[Catch: all -> 0x0035, Exception -> 0x0038, CancellationException -> 0x003b, TimeoutCancellationException -> 0x003e, TryCatch #5 {all -> 0x0035, blocks: (B:13:0x0031, B:41:0x0098, B:43:0x00a0, B:44:0x00a6, B:46:0x00b2, B:47:0x00bd, B:59:0x00e0, B:62:0x0128, B:63:0x0129), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b2 A[Catch: all -> 0x0035, Exception -> 0x0038, CancellationException -> 0x003b, TimeoutCancellationException -> 0x003e, TryCatch #5 {all -> 0x0035, blocks: (B:13:0x0031, B:41:0x0098, B:43:0x00a0, B:44:0x00a6, B:46:0x00b2, B:47:0x00bd, B:59:0x00e0, B:62:0x0128, B:63:0x0129), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0127  */
    /* JADX WARN: Code duplicated, block: B:65:0x016b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [io.cloudx.sdk.internal.ads.AdLoader$createAndLoadAdapter$1, java.lang.Object, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v7, types: [io.cloudx.sdk.CloudXDestroyable] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public final Object a(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super CXResult<? extends T>> continuation) throws Throwable {
        CXAdapterDelegate adLoader$createAndLoadAdapter$1;
        CXAdapterDelegate cXAdapterDelegate;
        CXAdapterDelegate cXAdapterDelegate2;
        int i;
        TimeoutCancellationException e;
        Exception e2;
        Object failure;
        boolean zBooleanValue;
        CloudXError cloudXError$default;
        if (continuation instanceof AdLoader$createAndLoadAdapter$1) {
            AdLoader$createAndLoadAdapter$1 adLoader$createAndLoadAdapter$2 = (AdLoader$createAndLoadAdapter$1) continuation;
            int i2 = adLoader$createAndLoadAdapter$2.label;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                adLoader$createAndLoadAdapter$2.label = i2 - IntCompanionObject.MIN_VALUE;
                adLoader$createAndLoadAdapter$1 = adLoader$createAndLoadAdapter$2;
            } else {
                adLoader$createAndLoadAdapter$1 = new AdLoader$createAndLoadAdapter$1(this, continuation);
            }
        } else {
            adLoader$createAndLoadAdapter$1 = new AdLoader$createAndLoadAdapter$1(this, continuation);
        }
        Object objInvoke = ((AdLoader$createAndLoadAdapter$1) adLoader$createAndLoadAdapter$1).result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = ((AdLoader$createAndLoadAdapter$1) adLoader$createAndLoadAdapter$1).label;
        try {
            try {
                try {
                    if (i3 == 0) {
                        ResultKt.throwOnFailure(objInvoke);
                        ((AdLoader$createAndLoadAdapter$1) adLoader$createAndLoadAdapter$1).label = 1;
                        objInvoke = function1.invoke((Object) adLoader$createAndLoadAdapter$1);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i = ((AdLoader$createAndLoadAdapter$1) adLoader$createAndLoadAdapter$1).I$0;
                            cXAdapterDelegate2 = (CXAdapterDelegate) ((AdLoader$createAndLoadAdapter$1) adLoader$createAndLoadAdapter$1).L$0;
                            try {
                                ResultKt.throwOnFailure(objInvoke);
                                zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                if (zBooleanValue) {
                                    failure = new CXResult.Success(cXAdapterDelegate2);
                                } else {
                                    cloudXError$default = (CloudXError) cXAdapterDelegate2.getLastErrorEvent().getValue();
                                    if (cloudXError$default == null) {
                                        cloudXError$default = CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getINTERNAL_ERROR(), null, null, 3, null);
                                    }
                                    failure = new CXResult.Failure(cloudXError$default);
                                }
                                if (zBooleanValue) {
                                    return failure;
                                }
                            } catch (Exception e3) {
                                e2 = e3;
                                this.logger.e("Load failed", e2);
                                CloudXError cloudXError = CloudXErrorKt.toCloudXError(CloudXErrorCode.INSTANCE.getINTERNAL_ERROR(), "Adapter loading failed: " + e2.getMessage(), e2);
                                this.eventTracker.trackError(cloudXError.getMessage(), ExceptionsKt.stackTraceToString(e2));
                                this.eventTelemetryTracker.trackError(cloudXError.getMessage(), ExceptionsKt.stackTraceToString(e2));
                                failure = new CXResult.Failure(cloudXError);
                                if (i == 0) {
                                    return failure;
                                }
                            } catch (TimeoutCancellationException e4) {
                                e = e4;
                                this.logger.w("Load timeout " + this.adapterLoadTimeoutMillis + "ms", e);
                                CXResult.Failure failure2 = new CXResult.Failure(CloudXErrorKt.toCloudXError(CloudXErrorCode.INSTANCE.getADAPTER_LOAD_TIMEOUT(), "Adapter load timeout after " + this.adapterLoadTimeoutMillis + "ms", e));
                                if (i == 0) {
                                    cXAdapterDelegate2.destroy();
                                }
                                return failure2;
                            } catch (CancellationException e5) {
                                throw e5;
                            }
                            cXAdapterDelegate2.destroy();
                            return failure;
                        }
                        ResultKt.throwOnFailure(objInvoke);
                    }
                    CloudXLogger.DefaultImpls.d$default(this.logger, "Loading adapter (timeout=" + this.adapterLoadTimeoutMillis + "ms)", null, 2, null);
                    long j = this.adapterLoadTimeoutMillis;
                    AdLoader$createAndLoadAdapter$2 adLoader$createAndLoadAdapter$3 = new AdLoader$createAndLoadAdapter$2(cXAdapterDelegate, null);
                    ((AdLoader$createAndLoadAdapter$1) adLoader$createAndLoadAdapter$1).L$0 = cXAdapterDelegate;
                    ((AdLoader$createAndLoadAdapter$1) adLoader$createAndLoadAdapter$1).I$0 = 0;
                    ((AdLoader$createAndLoadAdapter$1) adLoader$createAndLoadAdapter$1).label = 2;
                    Object objWithTimeout = TimeoutKt.withTimeout(j, adLoader$createAndLoadAdapter$3, (Continuation) adLoader$createAndLoadAdapter$1);
                    if (objWithTimeout == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    cXAdapterDelegate2 = cXAdapterDelegate;
                    objInvoke = objWithTimeout;
                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                    if (zBooleanValue) {
                        failure = new CXResult.Success(cXAdapterDelegate2);
                    } else {
                        cloudXError$default = (CloudXError) cXAdapterDelegate2.getLastErrorEvent().getValue();
                        if (cloudXError$default == null) {
                            cloudXError$default = CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getINTERNAL_ERROR(), null, null, 3, null);
                        }
                        failure = new CXResult.Failure(cloudXError$default);
                    }
                    if (zBooleanValue) {
                        return failure;
                    }
                    cXAdapterDelegate2.destroy();
                    return failure;
                } catch (Exception e6) {
                    cXAdapterDelegate2 = cXAdapterDelegate;
                    i = 0;
                    e2 = e6;
                    this.logger.e("Load failed", e2);
                    CloudXError cloudXError2 = CloudXErrorKt.toCloudXError(CloudXErrorCode.INSTANCE.getINTERNAL_ERROR(), "Adapter loading failed: " + e2.getMessage(), e2);
                    this.eventTracker.trackError(cloudXError2.getMessage(), ExceptionsKt.stackTraceToString(e2));
                    this.eventTelemetryTracker.trackError(cloudXError2.getMessage(), ExceptionsKt.stackTraceToString(e2));
                    failure = new CXResult.Failure(cloudXError2);
                    if (i == 0) {
                        return failure;
                    }
                } catch (TimeoutCancellationException e7) {
                    cXAdapterDelegate2 = cXAdapterDelegate;
                    i = 0;
                    e = e7;
                    this.logger.w("Load timeout " + this.adapterLoadTimeoutMillis + "ms", e);
                    CXResult.Failure failure3 = new CXResult.Failure(CloudXErrorKt.toCloudXError(CloudXErrorCode.INSTANCE.getADAPTER_LOAD_TIMEOUT(), "Adapter load timeout after " + this.adapterLoadTimeoutMillis + "ms", e));
                    if (i == 0) {
                        cXAdapterDelegate2.destroy();
                    }
                    return failure3;
                } catch (CancellationException e8) {
                    throw e8;
                } catch (Throwable th) {
                    adLoader$createAndLoadAdapter$1 = cXAdapterDelegate;
                    function1 = null;
                    th = th;
                    if (function1 == null) {
                        adLoader$createAndLoadAdapter$1.destroy();
                    }
                    throw th;
                }
                cXAdapterDelegate = (CXAdapterDelegate) objInvoke;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (CancellationException e9) {
            throw e9;
        } catch (Exception e10) {
            this.logger.e("Failed to create ad", e10);
            CloudXError cloudXError3 = CloudXErrorKt.toCloudXError(CloudXErrorCode.INSTANCE.getADAPTER_INITIALIZATION_ERROR(), "Adapter creation failed: " + e10.getMessage(), e10);
            this.eventTracker.trackError(cloudXError3.getMessage(), ExceptionsKt.stackTraceToString(e10));
            this.eventTelemetryTracker.trackError(cloudXError3.getMessage(), ExceptionsKt.stackTraceToString(e10));
            return new CXResult.Failure(cloudXError3);
        }
    }

    public final Object b(AuctionResponse<T> auctionResponse, Continuation<? super CXResult<? extends T>> continuation) {
        return CoroutineScopeKt.coroutineScope(new AdLoader$loadWinner$2(auctionResponse, this, null), continuation);
    }

    public final void c(AuctionResponse<T> auctionResponse, RankedBid<T> rankedBid, CloudXError error) {
        WinLossTracker winLossTracker = this.winLossTracker;
        String auctionId = auctionResponse.getAuctionId();
        Bid bid = rankedBid.getBid();
        BidLifecycleEvent bidLifecycleEvent = BidLifecycleEvent.LOSS;
        LossReason lossReason = LossReason.INTERNAL_ERROR;
        winLossTracker.sendEvent(auctionId, bid, bidLifecycleEvent, lossReason, error);
        this.eventTelemetryTracker.trackLoss(g(this, auctionResponse, null, 1, null), auctionResponse.getBidResponse().getAuctionTelemetryPayload(), rankedBid.getBid().getBidTelemetryPayload(), lossReason, error);
    }

    public final void clearAuctionDedup() {
        String auctionId;
        TelemetryAuctionContext context = this.lastAuctionSnapshot.getContext();
        if (context == null || (auctionId = context.getAuctionId()) == null) {
            return;
        }
        this.eventTelemetryTracker.clearAuctionDedup(auctionId);
    }

    public final void d(AuctionResponse<T> auctionResponse, List<RankedBid<T>> losers) {
        Iterator<T> it = losers.iterator();
        while (it.hasNext()) {
            RankedBid rankedBid = (RankedBid) it.next();
            WinLossTracker winLossTracker = this.winLossTracker;
            String auctionId = auctionResponse.getAuctionId();
            Bid bid = rankedBid.getBid();
            BidLifecycleEvent bidLifecycleEvent = BidLifecycleEvent.LOSS;
            LossReason lossReason = LossReason.LOST_TO_HIGHER_BID;
            WinLossTracker.sendEvent$default(winLossTracker, auctionId, bid, bidLifecycleEvent, lossReason, null, 16, null);
            EventTelemetryTracker.trackLoss$default(this.eventTelemetryTracker, g(this, auctionResponse, null, 1, null), auctionResponse.getBidResponse().getAuctionTelemetryPayload(), rankedBid.getBid().getBidTelemetryPayload(), lossReason, null, 16, null);
        }
    }

    public final void e(AuctionResponse<T> auctionResponse, RankedBid<T> rankedBid) {
        this.lastAuctionSnapshot = new AuctionSnapshot(f(auctionResponse, rankedBid.getBid().getAdNetwork().getNetworkName()), auctionResponse.getBidResponse().getAuctionTelemetryPayload());
        WinLossTracker.sendEvent$default(this.winLossTracker, auctionResponse.getAuctionId(), rankedBid.getBid(), BidLifecycleEvent.LOAD_SUCCESS, LossReason.BID_WON, null, 16, null);
        EventTelemetryTracker eventTelemetryTracker = this.eventTelemetryTracker;
        TelemetryAuctionContext context = this.lastAuctionSnapshot.getContext();
        Intrinsics.checkNotNull(context);
        eventTelemetryTracker.trackLoadSuccess(context, auctionResponse.getBidResponse().getAuctionTelemetryPayload(), rankedBid.getBid().getBidTelemetryPayload());
    }

    public final TelemetryAuctionContext f(AuctionResponse<T> auctionResponse, String str) {
        return new TelemetryAuctionContext(auctionResponse.getAuctionId(), this.adUnitId, this.adType.getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String(), this.adUnitName, null, null, str, 48, null);
    }

    @NotNull
    public final AuctionSnapshot getLastAuctionSnapshot() {
        return this.lastAuctionSnapshot;
    }

    public final void h(AuctionResponse<T> auctionResponse, RankedBid<T> rankedBid, long durationMs, CloudXError error) {
        MetricsData metricsDataBidId = new MetricsData().durationMs(durationMs).adNetwork(rankedBid.getBid().getAdNetwork()).adFormat(this.adType).adUnitId(this.adUnitId).bidRank(rankedBid.getBid().getRank()).bidId(rankedBid.getBid().getId());
        if (error != null) {
            metricsDataBidId.error(error);
        }
        this.metricsTracker.trackNetworkCall(MetricsType.Network.AdapterLoad.INSTANCE, metricsDataBidId);
        this.metricsTelemetryTracker.track(new TelemetryMetric.AdapterLoad(g(this, auctionResponse, null, 1, null), auctionResponse.getBidResponse().getAuctionTelemetryPayload(), rankedBid.getBid().getBidTelemetryPayload(), durationMs, error != null ? TelemetryErrorKt.toTelemetryError(error) : null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final Object load(long j, @NotNull Continuation<? super CXResult<? extends T>> continuation) {
        AnonymousClass1 anonymousClass1;
        AuctionResponse<T> auctionResponse;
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
        Object objRunAuction = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(objRunAuction);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                auctionResponse = (AuctionResponse) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objRunAuction);
            }
            CXResult cXResult = (CXResult) objRunAuction;
            m.tryEmit(new AuctionResult(this.adType, auctionResponse.getAuctionId(), this.adUnitId, cXResult.isSuccess()));
            return cXResult;
        }
        ResultKt.throwOnFailure(objRunAuction);
        this.lastAuctionSnapshot = new AuctionSnapshot(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        AuctionCoordinator<T> auctionCoordinator = this.auctionCoordinator;
        anonymousClass1.label = 1;
        objRunAuction = auctionCoordinator.runAuction(j, anonymousClass1);
        if (objRunAuction == coroutine_suspended) {
            return coroutine_suspended;
        }
        CXResult cXResult2 = (CXResult) objRunAuction;
        if (!(cXResult2 instanceof CXResult.Success)) {
            if (cXResult2 instanceof CXResult.Failure) {
                return cXResult2;
            }
            throw new NoWhenBranchMatchedException();
        }
        auctionResponse = (AuctionResponse) ((CXResult.Success) cXResult2).getValue();
        anonymousClass1.L$0 = auctionResponse;
        anonymousClass1.label = 2;
        objRunAuction = b(auctionResponse, anonymousClass1);
        if (objRunAuction == coroutine_suspended) {
            return coroutine_suspended;
        }
        CXResult cXResult3 = (CXResult) objRunAuction;
        m.tryEmit(new AuctionResult(this.adType, auctionResponse.getAuctionId(), this.adUnitId, cXResult3.isSuccess()));
        return cXResult3;
    }

    public final void clearAuctionDedup(@NotNull String auctionId) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        this.eventTelemetryTracker.clearAuctionDedup(auctionId);
    }

    public /* synthetic */ AdLoader(String str, String str2, AuctionCoordinator auctionCoordinator, long j, WinLossTracker winLossTracker, EventTracker eventTracker, EventTelemetryTracker eventTelemetryTracker, MetricsTracker metricsTracker, MetricsTelemetryTracker metricsTelemetryTracker, AdType adType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, auctionCoordinator, j, winLossTracker, eventTracker, eventTelemetryTracker, metricsTracker, metricsTelemetryTracker, adType);
    }
}
