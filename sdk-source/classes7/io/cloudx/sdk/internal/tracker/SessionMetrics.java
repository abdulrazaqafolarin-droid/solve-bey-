package io.cloudx.sdk.internal.tracker;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SessionMetricsTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JO\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006#"}, d2 = {"Lio/cloudx/sdk/internal/tracker/SessionMetrics;", "", "totalImpressionCount", "", "bannerImpressionCount", "mrecImpressionCount", "interstitialImpressionCount", "rewardedImpressionCount", "nativeImpressionCount", "durationSeconds", "<init>", "(FFFFFFF)V", "getTotalImpressionCount", "()F", "getBannerImpressionCount", "getMrecImpressionCount", "getInterstitialImpressionCount", "getRewardedImpressionCount", "getNativeImpressionCount", "getDurationSeconds", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SessionMetrics {
    private final float bannerImpressionCount;
    private final float durationSeconds;
    private final float interstitialImpressionCount;
    private final float mrecImpressionCount;
    private final float nativeImpressionCount;
    private final float rewardedImpressionCount;
    private final float totalImpressionCount;

    public SessionMetrics(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.totalImpressionCount = f;
        this.bannerImpressionCount = f2;
        this.mrecImpressionCount = f3;
        this.interstitialImpressionCount = f4;
        this.rewardedImpressionCount = f5;
        this.nativeImpressionCount = f6;
        this.durationSeconds = f7;
    }

    public static /* synthetic */ SessionMetrics copy$default(SessionMetrics sessionMetrics, float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, Object obj) {
        if ((i & 1) != 0) {
            f = sessionMetrics.totalImpressionCount;
        }
        if ((i & 2) != 0) {
            f2 = sessionMetrics.bannerImpressionCount;
        }
        float f8 = f2;
        if ((i & 4) != 0) {
            f3 = sessionMetrics.mrecImpressionCount;
        }
        float f9 = f3;
        if ((i & 8) != 0) {
            f4 = sessionMetrics.interstitialImpressionCount;
        }
        float f10 = f4;
        if ((i & 16) != 0) {
            f5 = sessionMetrics.rewardedImpressionCount;
        }
        float f11 = f5;
        if ((i & 32) != 0) {
            f6 = sessionMetrics.nativeImpressionCount;
        }
        float f12 = f6;
        if ((i & 64) != 0) {
            f7 = sessionMetrics.durationSeconds;
        }
        return sessionMetrics.copy(f, f8, f9, f10, f11, f12, f7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getTotalImpressionCount() {
        return this.totalImpressionCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getBannerImpressionCount() {
        return this.bannerImpressionCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getMrecImpressionCount() {
        return this.mrecImpressionCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getInterstitialImpressionCount() {
        return this.interstitialImpressionCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getRewardedImpressionCount() {
        return this.rewardedImpressionCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getNativeImpressionCount() {
        return this.nativeImpressionCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getDurationSeconds() {
        return this.durationSeconds;
    }

    @NotNull
    public final SessionMetrics copy(float totalImpressionCount, float bannerImpressionCount, float mrecImpressionCount, float interstitialImpressionCount, float rewardedImpressionCount, float nativeImpressionCount, float durationSeconds) {
        return new SessionMetrics(totalImpressionCount, bannerImpressionCount, mrecImpressionCount, interstitialImpressionCount, rewardedImpressionCount, nativeImpressionCount, durationSeconds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionMetrics)) {
            return false;
        }
        SessionMetrics sessionMetrics = (SessionMetrics) other;
        return Float.compare(this.totalImpressionCount, sessionMetrics.totalImpressionCount) == 0 && Float.compare(this.bannerImpressionCount, sessionMetrics.bannerImpressionCount) == 0 && Float.compare(this.mrecImpressionCount, sessionMetrics.mrecImpressionCount) == 0 && Float.compare(this.interstitialImpressionCount, sessionMetrics.interstitialImpressionCount) == 0 && Float.compare(this.rewardedImpressionCount, sessionMetrics.rewardedImpressionCount) == 0 && Float.compare(this.nativeImpressionCount, sessionMetrics.nativeImpressionCount) == 0 && Float.compare(this.durationSeconds, sessionMetrics.durationSeconds) == 0;
    }

    public final float getBannerImpressionCount() {
        return this.bannerImpressionCount;
    }

    public final float getDurationSeconds() {
        return this.durationSeconds;
    }

    public final float getInterstitialImpressionCount() {
        return this.interstitialImpressionCount;
    }

    public final float getMrecImpressionCount() {
        return this.mrecImpressionCount;
    }

    public final float getNativeImpressionCount() {
        return this.nativeImpressionCount;
    }

    public final float getRewardedImpressionCount() {
        return this.rewardedImpressionCount;
    }

    public final float getTotalImpressionCount() {
        return this.totalImpressionCount;
    }

    public int hashCode() {
        return (((((((((((Float.hashCode(this.totalImpressionCount) * 31) + Float.hashCode(this.bannerImpressionCount)) * 31) + Float.hashCode(this.mrecImpressionCount)) * 31) + Float.hashCode(this.interstitialImpressionCount)) * 31) + Float.hashCode(this.rewardedImpressionCount)) * 31) + Float.hashCode(this.nativeImpressionCount)) * 31) + Float.hashCode(this.durationSeconds);
    }

    @NotNull
    public String toString() {
        return "SessionMetrics(totalImpressionCount=" + this.totalImpressionCount + ", bannerImpressionCount=" + this.bannerImpressionCount + ", mrecImpressionCount=" + this.mrecImpressionCount + ", interstitialImpressionCount=" + this.interstitialImpressionCount + ", rewardedImpressionCount=" + this.rewardedImpressionCount + ", nativeImpressionCount=" + this.nativeImpressionCount + ", durationSeconds=" + this.durationSeconds + ')';
    }
}
