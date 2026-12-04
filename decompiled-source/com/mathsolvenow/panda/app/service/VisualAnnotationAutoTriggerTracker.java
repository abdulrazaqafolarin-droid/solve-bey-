package com.mathsolvenow.panda.app.service;

import com.mathsolvenow.panda.data.model.bean.CommonGenerationState;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VisualAnnotationAutoTriggerTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010#\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\bJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\fJ\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0003J\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/app/service/VisualAnnotationAutoTriggerTracker;", "", "<init>", "()V", "", "answerId", "", "mark", "(Ljava/lang/String;)V", "markAsUserTriggered", "", "isAutoTriggered", "(Ljava/lang/String;)Z", "consume", "markWaiting", "clearWaiting", "isWaiting", "clearAllWaiting", "dbStatus", "resolveDisplayStatus", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "a", "Ljava/util/Set;", "autoTriggeredAnswerIds", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "waitingAnswerIds", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVisualAnnotationAutoTriggerTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VisualAnnotationAutoTriggerTracker.kt\ncom/mathsolvenow/panda/app/service/VisualAnnotationAutoTriggerTracker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,86:1\n1#2:87\n*E\n"})
public final class VisualAnnotationAutoTriggerTracker {

    @NotNull
    public static final VisualAnnotationAutoTriggerTracker INSTANCE = new VisualAnnotationAutoTriggerTracker();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> autoTriggeredAnswerIds = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> waitingAnswerIds = new LinkedHashSet();

    public final synchronized void clearAllWaiting() {
        waitingAnswerIds.clear();
    }

    public final synchronized void clearWaiting(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        if (StringsKt.isBlank(answerId)) {
            return;
        }
        waitingAnswerIds.remove(answerId);
    }

    public final synchronized boolean consume(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        if (StringsKt.isBlank(answerId)) {
            return false;
        }
        clearWaiting(answerId);
        return autoTriggeredAnswerIds.remove(answerId);
    }

    public final synchronized boolean isAutoTriggered(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        if (StringsKt.isBlank(answerId)) {
            return false;
        }
        return autoTriggeredAnswerIds.contains(answerId);
    }

    public final synchronized boolean isWaiting(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        if (StringsKt.isBlank(answerId)) {
            return false;
        }
        return waitingAnswerIds.contains(answerId);
    }

    public final synchronized void mark(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        if (StringsKt.isBlank(answerId)) {
            return;
        }
        autoTriggeredAnswerIds.add(answerId);
    }

    public final synchronized void markAsUserTriggered(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        if (StringsKt.isBlank(answerId)) {
            return;
        }
        autoTriggeredAnswerIds.remove(answerId);
    }

    public final synchronized void markWaiting(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        if (StringsKt.isBlank(answerId)) {
            return;
        }
        autoTriggeredAnswerIds.remove(answerId);
        waitingAnswerIds.add(answerId);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002e A[Catch: all -> 0x0020, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0010, B:7:0x0018, B:13:0x0024, B:18:0x002e), top: B:23:0x0001 }] */
    @NotNull
    public final synchronized String resolveDisplayStatus(@NotNull String answerId, @Nullable String dbStatus) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        if (CommonGenerationState.INSTANCE.fromRaw(dbStatus) == CommonGenerationState.GENERATING && !waitingAnswerIds.contains(answerId)) {
            return CommonGenerationState.NOT_STARTED.getRawValue();
        }
        if (dbStatus == null) {
            dbStatus = CommonGenerationState.NOT_STARTED.getRawValue();
        } else {
            if (StringsKt.isBlank(dbStatus)) {
                dbStatus = null;
            }
            if (dbStatus == null) {
                dbStatus = CommonGenerationState.NOT_STARTED.getRawValue();
            }
        }
        return dbStatus;
    }
}
