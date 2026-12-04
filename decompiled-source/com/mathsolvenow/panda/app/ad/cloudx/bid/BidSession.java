package com.mathsolvenow.panda.app.ad.cloudx.bid;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BidSession.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001!B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010JE\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\r2*\u0010\u0013\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00120\u0011\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/bid/BidSession;", "", "<init>", "()V", "", "floorAtStart", "", "countryTier", "Lcom/mathsolvenow/panda/app/ad/cloudx/bid/BidSession$Snapshot;", "start", "(Ljava/lang/Double;Ljava/lang/String;)Lcom/mathsolvenow/panda/app/ad/cloudx/bid/BidSession$Snapshot;", "get", "()Lcom/mathsolvenow/panda/app/ad/cloudx/bid/BidSession$Snapshot;", "", "params", "decorate", "(Ljava/util/Map;)Ljava/util/Map;", "", "Lkotlin/Pair;", "pairs", "decoratedParams", "([Lkotlin/Pair;)Ljava/util/Map;", "", "decorateIfOcrAdEvent", "(Ljava/util/Map;)V", "PARAMS_BID_SESSION_ID", "Ljava/lang/String;", "PARAMS_COUNTRY_TIER", "PARAMS_FLOOR_AT_START", "Ljava/util/concurrent/atomic/AtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "current", "Snapshot", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BidSession {

    @NotNull
    public static final String PARAMS_BID_SESSION_ID = "bid_session_id";

    @NotNull
    public static final String PARAMS_COUNTRY_TIER = "country_tier";

    @NotNull
    public static final String PARAMS_FLOOR_AT_START = "floor_at_start";

    @NotNull
    public static final BidSession INSTANCE = new BidSession();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final AtomicReference<Snapshot> current = new AtomicReference<>();

    /* JADX INFO: compiled from: BidSession.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J:\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011¨\u0006'"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/bid/BidSession$Snapshot;", "", "", "bidSessionId", "", "floorAtStart", "countryTier", "", "startedAt", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;J)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "component3", "component4", "()J", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;J)Lcom/mathsolvenow/panda/app/ad/cloudx/bid/BidSession$Snapshot;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getBidSessionId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Double;", "getFloorAtStart", "c", "getCountryTier", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "getStartedAt", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Snapshot {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String bidSessionId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Double floorAtStart;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String countryTier;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final long startedAt;

        public Snapshot(@NotNull String str, @Nullable Double d, @NotNull String str2, long j) {
            Intrinsics.checkNotNullParameter(str, "bidSessionId");
            Intrinsics.checkNotNullParameter(str2, "countryTier");
            this.bidSessionId = str;
            this.floorAtStart = d;
            this.countryTier = str2;
            this.startedAt = j;
        }

        public static /* synthetic */ Snapshot copy$default(Snapshot snapshot, String str, Double d, String str2, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = snapshot.bidSessionId;
            }
            if ((i & 2) != 0) {
                d = snapshot.floorAtStart;
            }
            Double d2 = d;
            if ((i & 4) != 0) {
                str2 = snapshot.countryTier;
            }
            String str3 = str2;
            if ((i & 8) != 0) {
                j = snapshot.startedAt;
            }
            return snapshot.copy(str, d2, str3, j);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBidSessionId() {
            return this.bidSessionId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Double getFloorAtStart() {
            return this.floorAtStart;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCountryTier() {
            return this.countryTier;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getStartedAt() {
            return this.startedAt;
        }

        @NotNull
        public final Snapshot copy(@NotNull String bidSessionId, @Nullable Double floorAtStart, @NotNull String countryTier, long startedAt) {
            Intrinsics.checkNotNullParameter(bidSessionId, "bidSessionId");
            Intrinsics.checkNotNullParameter(countryTier, "countryTier");
            return new Snapshot(bidSessionId, floorAtStart, countryTier, startedAt);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Snapshot)) {
                return false;
            }
            Snapshot snapshot = (Snapshot) other;
            return Intrinsics.areEqual(this.bidSessionId, snapshot.bidSessionId) && Intrinsics.areEqual(this.floorAtStart, snapshot.floorAtStart) && Intrinsics.areEqual(this.countryTier, snapshot.countryTier) && this.startedAt == snapshot.startedAt;
        }

        @NotNull
        public final String getBidSessionId() {
            return this.bidSessionId;
        }

        @NotNull
        public final String getCountryTier() {
            return this.countryTier;
        }

        @Nullable
        public final Double getFloorAtStart() {
            return this.floorAtStart;
        }

        public final long getStartedAt() {
            return this.startedAt;
        }

        public int hashCode() {
            int iHashCode = this.bidSessionId.hashCode() * 31;
            Double d = this.floorAtStart;
            return ((((iHashCode + (d == null ? 0 : d.hashCode())) * 31) + this.countryTier.hashCode()) * 31) + Long.hashCode(this.startedAt);
        }

        @NotNull
        public String toString() {
            return "Snapshot(bidSessionId=" + this.bidSessionId + ", floorAtStart=" + this.floorAtStart + ", countryTier=" + this.countryTier + ", startedAt=" + this.startedAt + ")";
        }
    }

    @NotNull
    public final Map<String, Object> decorate(@NotNull Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Snapshot snapshot = current.get();
        if (snapshot != null) {
            params.put(PARAMS_BID_SESSION_ID, snapshot.getBidSessionId());
            params.put(PARAMS_COUNTRY_TIER, snapshot.getCountryTier());
            Double floorAtStart = snapshot.getFloorAtStart();
            params.put(PARAMS_FLOOR_AT_START, Double.valueOf(floorAtStart != null ? floorAtStart.doubleValue() : 0.0d));
        }
        return params;
    }

    public final void decorateIfOcrAdEvent(@NotNull Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get(FirebaseEvent.PARAMS_AD_POSITION);
        String str = obj instanceof String ? (String) obj : null;
        if (str != null && Intrinsics.areEqual(str, AdPosition.Ocr.getValue())) {
            decorate(params);
        }
    }

    @NotNull
    public final Map<String, Object> decoratedParams(@NotNull Pair<String, ? extends Object>... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        return decorate(MapsKt.mutableMapOf((Pair[]) Arrays.copyOf(pairs, pairs.length)));
    }

    @Nullable
    public final Snapshot get() {
        return current.get();
    }

    @NotNull
    public final Snapshot start(@Nullable Double floorAtStart, @NotNull String countryTier) {
        Intrinsics.checkNotNullParameter(countryTier, "countryTier");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strTake = StringsKt.take(string, 8);
        Snapshot snapshot = new Snapshot(strTake, floorAtStart, countryTier, System.currentTimeMillis());
        current.set(snapshot);
        LogUtils.INSTANCE.debugInfo("广告服务-CXbid-Session", "新比价会话 sid=" + strTake + " floor=" + floorAtStart + " tier=" + countryTier);
        return snapshot;
    }
}
