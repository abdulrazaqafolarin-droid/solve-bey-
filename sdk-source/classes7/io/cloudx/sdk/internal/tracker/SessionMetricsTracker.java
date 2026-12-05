package io.cloudx.sdk.internal.tracker;

import io.cloudx.sdk.internal.AdType;
import io.cloudx.sdk.internal.util.UtilsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SessionMetricsTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\bJ\u000e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000bJ\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;", "", "<init>", "()V", "sessionStartTimeMillis", "", "impressionCounts", "", "Lio/cloudx/sdk/internal/AdType;", "", "clickCountsByAuctionId", "", "firstImpressionRecorded", "", "maybeRecordFirstImpression", "()Ljava/lang/Long;", "recordImpression", "", "adType", "incrementAndGetClickCount", "auctionId", "getMetrics", "Lio/cloudx/sdk/internal/tracker/SessionMetrics;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionMetricsTracker {
    private boolean firstImpressionRecorded;
    private final long sessionStartTimeMillis = UtilsKt.utcNowEpochMillis();

    @NotNull
    private final Map<AdType, Integer> impressionCounts = MapsKt.withDefaultMutable(new LinkedHashMap(), new Function1() { // from class: io.cloudx.sdk.internal.tracker.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Integer.valueOf(SessionMetricsTracker.impressionCounts$lambda$0((AdType) obj));
        }
    });

    @NotNull
    private final Map<String, Integer> clickCountsByAuctionId = MapsKt.withDefaultMutable(new LinkedHashMap(), new Function1() { // from class: io.cloudx.sdk.internal.tracker.b
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Integer.valueOf(SessionMetricsTracker.clickCountsByAuctionId$lambda$1((String) obj));
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final int clickCountsByAuctionId$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int impressionCounts$lambda$0(AdType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }

    @NotNull
    public final synchronized SessionMetrics getMetrics() {
        return new SessionMetrics(CollectionsKt.sumOfInt(this.impressionCounts.values()), ((Number) MapsKt.getValue(this.impressionCounts, AdType.Banner.Standard.INSTANCE)).intValue(), ((Number) MapsKt.getValue(this.impressionCounts, AdType.Banner.MREC.INSTANCE)).intValue(), ((Number) MapsKt.getValue(this.impressionCounts, AdType.Interstitial.INSTANCE)).intValue(), ((Number) MapsKt.getValue(this.impressionCounts, AdType.Rewarded.INSTANCE)).intValue(), ((Number) MapsKt.getValue(this.impressionCounts, AdType.Native.INSTANCE)).intValue(), TimeUnit.MILLISECONDS.toSeconds(UtilsKt.utcNowEpochMillis() - this.sessionStartTimeMillis));
    }

    public final synchronized int incrementAndGetClickCount(@NotNull String auctionId) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        iIntValue = ((Number) MapsKt.getValue(this.clickCountsByAuctionId, auctionId)).intValue() + 1;
        this.clickCountsByAuctionId.put(auctionId, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    @Nullable
    public final synchronized Long maybeRecordFirstImpression() {
        if (this.firstImpressionRecorded) {
            return null;
        }
        this.firstImpressionRecorded = true;
        return Long.valueOf(UtilsKt.utcNowEpochMillis() - this.sessionStartTimeMillis);
    }

    public final synchronized void recordImpression(@NotNull AdType adType) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        Map<AdType, Integer> map = this.impressionCounts;
        map.put(adType, Integer.valueOf(((Number) MapsKt.getValue(map, adType)).intValue() + 1));
    }
}
