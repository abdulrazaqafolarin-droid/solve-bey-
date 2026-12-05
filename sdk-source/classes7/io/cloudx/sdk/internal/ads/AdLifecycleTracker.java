package io.cloudx.sdk.internal.ads;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXReward;
import io.cloudx.sdk.internal.AdType;
import io.cloudx.sdk.internal.bid.Bid;
import io.cloudx.sdk.internal.telemetry.EventTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.TelemetryAuctionContext;
import io.cloudx.sdk.internal.telemetry.TelemetryErrorKt;
import io.cloudx.sdk.internal.telemetry.TelemetryMetric;
import io.cloudx.sdk.internal.tracker.EventTracker;
import io.cloudx.sdk.internal.tracker.SessionMetricsTracker;
import io.cloudx.sdk.internal.tracker.metrics.MetricsData;
import io.cloudx.sdk.internal.tracker.metrics.MetricsTracker;
import io.cloudx.sdk.internal.tracker.metrics.MetricsType;
import io.cloudx.sdk.internal.tracker.winloss.BidLifecycleEvent;
import io.cloudx.sdk.internal.tracker.winloss.LossReason;
import io.cloudx.sdk.internal.tracker.winloss.WinLossTracker;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdLifecycleTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0000\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001d\u001a\u00020\u001a2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010 \u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J-\u0010$\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b$\u0010%J'\u0010'\u001a\u00020&2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00105R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0015\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00105¨\u0006<"}, d2 = {"Lio/cloudx/sdk/internal/ads/AdLifecycleTracker;", "", "Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;", "sessionMetricsTracker", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "metricsTracker", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "eventTracker", "Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;", "winLossTracker", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "eventTelemetryTracker", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "metricsTelemetryTracker", "", "auctionId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "Lio/cloudx/sdk/internal/bid/Bid;", "bid", "Lio/cloudx/sdk/internal/AdType;", "adType", "auctionTelemetryPayload", "<init>", "(Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;Lio/cloudx/sdk/internal/tracker/EventTracker;Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/bid/Bid;Lio/cloudx/sdk/internal/AdType;Ljava/lang/String;)V", "placement", "customData", "", "trackImpression", "(Ljava/lang/String;Ljava/lang/String;)V", "trackClick", "Lio/cloudx/sdk/CloudXError;", MRAIDPresenter.ERROR, "trackError", "(Lio/cloudx/sdk/CloudXError;)V", "Lio/cloudx/sdk/CloudXReward;", "reward", "trackReward", "(Lio/cloudx/sdk/CloudXReward;Ljava/lang/String;Ljava/lang/String;)V", "Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;", "b", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "c", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "d", "Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;", "e", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "f", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "g", "Ljava/lang/String;", "h", "i", "Lio/cloudx/sdk/internal/bid/Bid;", "j", "Lio/cloudx/sdk/internal/AdType;", "k", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdLifecycleTracker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SessionMetricsTracker sessionMetricsTracker;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final MetricsTracker metricsTracker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EventTracker eventTracker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final WinLossTracker winLossTracker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EventTelemetryTracker eventTelemetryTracker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final MetricsTelemetryTracker metricsTelemetryTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String auctionId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final String adUnitId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Bid bid;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final AdType adType;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String auctionTelemetryPayload;

    public AdLifecycleTracker(@NotNull SessionMetricsTracker sessionMetricsTracker, @NotNull MetricsTracker metricsTracker, @NotNull EventTracker eventTracker, @NotNull WinLossTracker winLossTracker, @NotNull EventTelemetryTracker eventTelemetryTracker, @NotNull MetricsTelemetryTracker metricsTelemetryTracker, @NotNull String auctionId, @NotNull String adUnitId, @NotNull Bid bid, @NotNull AdType adType, @NotNull String auctionTelemetryPayload) {
        Intrinsics.checkNotNullParameter(sessionMetricsTracker, "sessionMetricsTracker");
        Intrinsics.checkNotNullParameter(metricsTracker, "metricsTracker");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        Intrinsics.checkNotNullParameter(winLossTracker, "winLossTracker");
        Intrinsics.checkNotNullParameter(eventTelemetryTracker, "eventTelemetryTracker");
        Intrinsics.checkNotNullParameter(metricsTelemetryTracker, "metricsTelemetryTracker");
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
        this.sessionMetricsTracker = sessionMetricsTracker;
        this.metricsTracker = metricsTracker;
        this.eventTracker = eventTracker;
        this.winLossTracker = winLossTracker;
        this.eventTelemetryTracker = eventTelemetryTracker;
        this.metricsTelemetryTracker = metricsTelemetryTracker;
        this.auctionId = auctionId;
        this.adUnitId = adUnitId;
        this.bid = bid;
        this.adType = adType;
        this.auctionTelemetryPayload = auctionTelemetryPayload;
    }

    public static /* synthetic */ TelemetryAuctionContext b(AdLifecycleTracker adLifecycleTracker, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return adLifecycleTracker.a(str, str2);
    }

    public static /* synthetic */ void trackClick$default(AdLifecycleTracker adLifecycleTracker, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        adLifecycleTracker.trackClick(str, str2);
    }

    public static /* synthetic */ void trackImpression$default(AdLifecycleTracker adLifecycleTracker, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        adLifecycleTracker.trackImpression(str, str2);
    }

    public static /* synthetic */ void trackReward$default(AdLifecycleTracker adLifecycleTracker, CloudXReward cloudXReward, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        adLifecycleTracker.trackReward(cloudXReward, str, str2);
    }

    public final TelemetryAuctionContext a(String placement, String customData) {
        return new TelemetryAuctionContext(this.auctionId, this.adUnitId, this.adType.getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String(), null, placement, customData, null, 72, null);
    }

    public final void trackClick(@Nullable String placement, @Nullable String customData) {
        int iIncrementAndGetClickCount = this.sessionMetricsTracker.incrementAndGetClickCount(this.auctionId);
        this.eventTracker.trackClick(this.auctionId, this.bid.getId(), iIncrementAndGetClickCount);
        WinLossTracker.sendEvent$default(this.winLossTracker, this.auctionId, this.bid, BidLifecycleEvent.CLICK, LossReason.BID_WON, null, 16, null);
        this.eventTelemetryTracker.trackClick(a(placement, customData), this.auctionTelemetryPayload, this.bid.getBidTelemetryPayload(), iIncrementAndGetClickCount);
    }

    public final void trackError(@NotNull CloudXError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.metricsTracker.trackNetworkCall(MetricsType.Network.AdapterError.INSTANCE, new MetricsData().adNetwork(this.bid.getAdNetwork()).adFormat(this.adType).adUnitId(this.adUnitId).bidId(this.bid.getId()).bidRank(this.bid.getRank()).error(error));
        this.metricsTelemetryTracker.track(new TelemetryMetric.AdapterError(b(this, null, null, 3, null), this.auctionTelemetryPayload, this.bid.getBidTelemetryPayload(), TelemetryErrorKt.toTelemetryError(error)));
        EventTelemetryTracker eventTelemetryTracker = this.eventTelemetryTracker;
        String message = error.getMessage();
        Throwable cause = error.getCause();
        eventTelemetryTracker.trackError(message, cause != null ? ExceptionsKt.stackTraceToString(cause) : null);
    }

    public final void trackImpression(@Nullable String placement, @Nullable String customData) {
        this.sessionMetricsTracker.recordImpression(this.adType);
        Long lMaybeRecordFirstImpression = this.sessionMetricsTracker.maybeRecordFirstImpression();
        if (lMaybeRecordFirstImpression != null) {
            long jLongValue = lMaybeRecordFirstImpression.longValue();
            this.metricsTracker.trackNetworkCall(MetricsType.Network.TimeToFirstAd.INSTANCE, new MetricsData().durationMs(jLongValue));
            this.metricsTelemetryTracker.track(new TelemetryMetric.TimeToFirstAd(jLongValue));
        }
        this.eventTracker.trackImpression(this.auctionId, this.bid.getId());
        WinLossTracker.sendEvent$default(this.winLossTracker, this.auctionId, this.bid, BidLifecycleEvent.RENDER_SUCCESS, LossReason.BID_WON, null, 16, null);
        this.eventTelemetryTracker.trackImpression(a(placement, customData), this.auctionTelemetryPayload, this.bid.getBidTelemetryPayload());
    }

    public final void trackReward(@NotNull CloudXReward reward, @Nullable String placement, @Nullable String customData) {
        Intrinsics.checkNotNullParameter(reward, "reward");
        WinLossTracker.sendEvent$default(this.winLossTracker, this.auctionId, this.bid, BidLifecycleEvent.REWARD_EARNED, LossReason.BID_WON, null, 16, null);
        this.eventTelemetryTracker.trackReward(a(placement, customData), this.auctionTelemetryPayload, this.bid.getBidTelemetryPayload(), reward.getAmount(), reward.getLabel());
    }
}
