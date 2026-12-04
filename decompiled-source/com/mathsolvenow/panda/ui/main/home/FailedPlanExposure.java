package com.mathsolvenow.panda.ui.main.home;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RecentDeleteAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/FailedPlanExposure;", "", "Lcom/mathsolvenow/panda/ui/main/home/RecentDeleteAnalytics;", "analytics", "<init>", "(Lcom/mathsolvenow/panda/ui/main/home/RecentDeleteAnalytics;)V", "", "visible", "", "setPageVisible", "(Z)V", "", "uid", "", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "records", "rowsShown", "(Ljava/lang/String;Ljava/util/List;)V", "a", "Lcom/mathsolvenow/panda/ui/main/home/RecentDeleteAnalytics;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "owner", "c", "Z", "pageVisible", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/Set;", "seen", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FailedPlanExposure {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RecentDeleteAnalytics analytics;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public String owner;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean pageVisible;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Set<String> seen;

    /* JADX WARN: Illegal instructions before constructor call */
    public FailedPlanExposure() {
        RecentDeleteAnalytics recentDeleteAnalytics = null;
        this(recentDeleteAnalytics, 1, recentDeleteAnalytics);
    }

    public final void rowsShown(@Nullable String uid, @NotNull List<RecentLearning> records) {
        Intrinsics.checkNotNullParameter(records, "records");
        if (!this.pageVisible || uid == null) {
            return;
        }
        if (!Intrinsics.areEqual(this.owner, uid)) {
            this.owner = uid;
            this.seen.clear();
        }
        for (RecentLearning recentLearning : records) {
            if (recentLearning.getKind() == RecentLearning.Kind.EXAM_PREP && recentLearning.getFailed()) {
                Set<String> set = this.seen;
                String epId = recentLearning.getEpId();
                if (epId == null) {
                    epId = recentLearning.getId();
                }
                if (set.add(epId)) {
                    this.analytics.failedPlanShown(recentLearning);
                }
            }
        }
    }

    public final void setPageVisible(boolean visible) {
        if (visible && !this.pageVisible) {
            this.seen.clear();
        }
        this.pageVisible = visible;
    }

    public FailedPlanExposure(@NotNull RecentDeleteAnalytics recentDeleteAnalytics) {
        Intrinsics.checkNotNullParameter(recentDeleteAnalytics, "analytics");
        this.analytics = recentDeleteAnalytics;
        this.seen = new LinkedHashSet();
    }

    public /* synthetic */ FailedPlanExposure(RecentDeleteAnalytics recentDeleteAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new RecentDeleteAnalytics(null, 1, null) : recentDeleteAnalytics);
    }
}
