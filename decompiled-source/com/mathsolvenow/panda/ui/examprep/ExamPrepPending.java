package com.mathsolvenow.panda.ui.examprep;

import com.mathsolvenow.panda.ui.appweb.AppWebPayload;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExamPrepHostPolicy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepPending;", "", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;", "action", "", "uid", "", "time", "<init>", "(Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;Ljava/lang/String;J)V", "currentUid", AppWebPayload.PRESENTATION_PAGE, "now", "consume", "(Ljava/lang/String;Ljava/lang/String;J)Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;", "a", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;", "getAction", "()Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "J", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "consumed", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamPrepHostPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepHostPolicy.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepPending\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
public final class ExamPrepPending {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ExamPrepHostPolicy.Action action;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String uid;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long time;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean consumed;

    public ExamPrepPending(@NotNull ExamPrepHostPolicy.Action action, @NotNull String str, long j) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(str, "uid");
        this.action = action;
        this.uid = str;
        this.time = j;
    }

    @Nullable
    public final ExamPrepHostPolicy.Action consume(@NotNull String currentUid, @NotNull String page, long now) {
        Intrinsics.checkNotNullParameter(currentUid, "currentUid");
        Intrinsics.checkNotNullParameter(page, AppWebPayload.PRESENTATION_PAGE);
        if (this.consumed) {
            return null;
        }
        this.consumed = true;
        ExamPrepHostPolicy.Action action = this.action;
        if (!Intrinsics.areEqual(currentUid, this.uid) || !Intrinsics.areEqual(page, action.getPage())) {
            return null;
        }
        long j = now - this.time;
        if (0 > j || j >= 600001) {
            return null;
        }
        return action;
    }

    @NotNull
    public final ExamPrepHostPolicy.Action getAction() {
        return this.action;
    }
}
