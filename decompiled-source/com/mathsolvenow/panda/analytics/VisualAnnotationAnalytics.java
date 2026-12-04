package com.mathsolvenow.panda.analytics;

import com.mathsolvenow.panda.app.service.VisualAnnotationAutoTriggerTracker;
import com.mathsolvenow.panda.data.model.bean.CommonGenerationState;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VisualAnnotationAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0011J&\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0005J\u0016\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/analytics/VisualAnnotationAnalytics;", "", "<init>", "()V", "RESULT_SUCCESS", "", "RESULT_FAIL", "RESULT_NOT_SUPPORTED", "SOURCE_MANUAL", "SOURCE_AUTO", "SOURCE_UNKNOWN", "logEntryExpose", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "annotationStatus", "extra", "", "logGenerateResult", "result", "source", "normalizeResult", "status", "resolveSource", "previousStatus", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VisualAnnotationAnalytics {

    @NotNull
    public static final VisualAnnotationAnalytics INSTANCE = new VisualAnnotationAnalytics();

    @NotNull
    public static final String RESULT_FAIL = "fail";

    @NotNull
    public static final String RESULT_NOT_SUPPORTED = "notSupported";

    @NotNull
    public static final String RESULT_SUCCESS = "success";

    @NotNull
    public static final String SOURCE_AUTO = "auto";

    @NotNull
    public static final String SOURCE_MANUAL = "manual";

    @NotNull
    public static final String SOURCE_UNKNOWN = "unknown";

    /* JADX INFO: compiled from: VisualAnnotationAnalytics.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CommonGenerationState.values().length];
            try {
                iArr[CommonGenerationState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CommonGenerationState.NOT_SUPPORTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CommonGenerationState.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CommonGenerationState.GENERATING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void logEntryExpose$default(VisualAnnotationAnalytics visualAnnotationAnalytics, String str, String str2, String str3, Map map, int i, Object obj) {
        if ((i & 8) != 0) {
            map = MapsKt.emptyMap();
        }
        visualAnnotationAnalytics.logEntryExpose(str, str2, str3, map);
    }

    public final void logEntryExpose(@NotNull String questionId, @NotNull String answerId, @NotNull String annotationStatus, @NotNull Map<String, ? extends Object> extra) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(annotationStatus, "annotationStatus");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Map<String, ? extends Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId), TuplesKt.to("answerId", answerId), TuplesKt.to("annotation_status", annotationStatus)});
        mapMutableMapOf.putAll(extra);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.annotation_entry_expose, mapMutableMapOf);
    }

    public final void logGenerateResult(@NotNull String questionId, @NotNull String answerId, @NotNull String result, @NotNull String source) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(source, "source");
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.annotation_generate_result, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId), TuplesKt.to("answerId", answerId), TuplesKt.to("result", result), TuplesKt.to("source", source)}));
    }

    @Nullable
    public final String normalizeResult(@NotNull String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        int i = WhenMappings.$EnumSwitchMapping$0[CommonGenerationState.INSTANCE.fromRaw(status).ordinal()];
        if (i == 1) {
            return "success";
        }
        if (i == 2) {
            return "notSupported";
        }
        if (i != 3) {
            return null;
        }
        return RESULT_FAIL;
    }

    @NotNull
    public final String resolveSource(@NotNull String answerId, @NotNull String previousStatus) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(previousStatus, "previousStatus");
        if (VisualAnnotationAutoTriggerTracker.INSTANCE.isAutoTriggered(answerId)) {
            return SOURCE_AUTO;
        }
        return WhenMappings.$EnumSwitchMapping$0[CommonGenerationState.INSTANCE.fromRaw(previousStatus).ordinal()] == 4 ? SOURCE_MANUAL : "unknown";
    }
}
