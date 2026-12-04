package com.mathsolvenow.panda.ui.main.home;

import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.ui.examprep.ExamPrepLocation;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RecentDeleteAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\f\u0018\u00002\u00020\u0001B/\u0012&\b\u0002\u0010\u0006\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fJ)\u0010\u0013\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\fJ+\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00032\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR2\u0010\u0006\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/RecentDeleteAnalytics;", "", "Lkotlin/Function2;", "", "", "", "rawSink", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "record", "confirmShown", "(Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;)V", "cancelled", "confirmed", "", "success", "", "error", "result", "(Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;ZLjava/lang/Throwable;)V", "failedPlanShown", RewardPlus.NAME, "params", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/util/Map;)V", "a", "(Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;)Ljava/lang/String;", "Lkotlin/jvm/functions/Function2;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentDeleteAnalytics {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, Map<String, ? extends Object>, Unit> rawSink;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.home.RecentDeleteAnalytics$1, reason: invalid class name */
    /* JADX INFO: compiled from: RecentDeleteAnalytics.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<String, Map<String, ? extends Object>, Unit> {
        public AnonymousClass1(Object obj) {
            super(2, obj, FirebaseLogger.class, "logEvent", "logEvent(Ljava/lang/String;Ljava/util/Map;)V", 0);
        }

        public final void a(String str, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(str, "p0");
            Intrinsics.checkNotNullParameter(map, "p1");
            ((FirebaseLogger) ((CallableReference) this).receiver).logEvent(str, map);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((String) obj, (Map) obj2);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RecentDeleteAnalytics() {
        Function2 function2 = null;
        this(function2, 1, function2);
    }

    public static /* synthetic */ void result$default(RecentDeleteAnalytics recentDeleteAnalytics, RecentLearning recentLearning, boolean z, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        recentDeleteAnalytics.result(recentLearning, z, th);
    }

    public final String a(RecentLearning record) {
        String epId;
        return (record.getKind() != RecentLearning.Kind.EXAM_PREP || (epId = record.getEpId()) == null) ? record.getId() : epId;
    }

    public final void b(String name, Map<String, ? extends Object> params) {
        try {
            this.rawSink.invoke(name, params);
        } catch (RuntimeException unused) {
        }
    }

    public final void cancelled(@NotNull RecentLearning record) {
        Intrinsics.checkNotNullParameter(record, "record");
        b("AS_Deck_Delete_Cancel", MapsKt.mapOf(TuplesKt.to("deckId", a(record))));
    }

    public final void confirmShown(@NotNull RecentLearning record) {
        Intrinsics.checkNotNullParameter(record, "record");
        b("AS_Deck_Delete", MapsKt.mapOf(TuplesKt.to("deckId", a(record))));
    }

    public final void confirmed(@NotNull RecentLearning record) {
        Intrinsics.checkNotNullParameter(record, "record");
        b("AS_Deck_Delete_OK", MapsKt.mapOf(TuplesKt.to("deckId", a(record))));
    }

    public final void failedPlanShown(@NotNull RecentLearning record) {
        String epId;
        String outlineId;
        String status;
        Intrinsics.checkNotNullParameter(record, "record");
        if (record.getKind() == RecentLearning.Kind.EXAM_PREP && record.getFailed()) {
            ExamPrepLocation location = record.getLocation();
            if ((location == null || (epId = location.getEpId()) == null) && (epId = record.getEpId()) == null) {
                return;
            }
            Pair pair = TuplesKt.to("plan_id", epId);
            Pair pair2 = TuplesKt.to("ep_id", epId);
            if (location == null || (outlineId = location.getOutlineId()) == null) {
                outlineId = "";
            }
            Pair pair3 = TuplesKt.to("outline_id", outlineId);
            if (location == null || (status = location.getStatus()) == null) {
                status = "FAIL";
            }
            b("study_plan_list_view", MapsKt.mapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to("status", status)}));
        }
    }

    public final void result(@NotNull RecentLearning record, boolean success, @Nullable Throwable error) {
        Intrinsics.checkNotNullParameter(record, "record");
        if (record.getKind() == RecentLearning.Kind.EXAM_PREP) {
            b("study_plan_delete_result", MapsKt.mapOf(new Pair[]{TuplesKt.to("ep_id", a(record)), TuplesKt.to("result", success ? "success" : "failed")}));
        } else if (success) {
            b("AS_Deck_Delete_API_Success", MapsKt.mapOf(TuplesKt.to("deckId", record.getId())));
        } else {
            b("AS_Deck_Delete_API_Failed", MapsKt.mapOf(new Pair[]{TuplesKt.to("deckId", record.getId()), TuplesKt.to("error", error != null ? error.getClass().getSimpleName() : "unknown")}));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecentDeleteAnalytics(@NotNull Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "rawSink");
        this.rawSink = function2;
    }

    public /* synthetic */ RecentDeleteAnalytics(Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new AnonymousClass1(FirebaseLogger.INSTANCE) : function2);
    }
}
