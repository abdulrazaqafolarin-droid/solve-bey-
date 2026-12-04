package com.mathsolvenow.panda.ui.appweb;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TutorNativeBridge.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/TutorPaymentReturn;", "", "", "requestId", "source", "uid", "", "generation", "startedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "currentUid", "currentGeneration", "now", "result", CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "(Ljava/lang/String;JJLjava/lang/String;)Ljava/lang/String;", "a", "Ljava/lang/String;", "getRequestId", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getSource", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "e", "", "f", "Z", "completed", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TutorPaymentReturn {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String requestId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String source;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String uid;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long generation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long startedAt;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean completed;

    public TutorPaymentReturn(@NotNull String str, @NotNull String str2, @NotNull String str3, long j, long j2) {
        Intrinsics.checkNotNullParameter(str, "requestId");
        Intrinsics.checkNotNullParameter(str2, "source");
        Intrinsics.checkNotNullParameter(str3, "uid");
        this.requestId = str;
        this.source = str2;
        this.uid = str3;
        this.generation = j;
        this.startedAt = j2;
    }

    @Nullable
    public final String complete(@NotNull String currentUid, long currentGeneration, long now, @NotNull String result) {
        Intrinsics.checkNotNullParameter(currentUid, "currentUid");
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.completed) {
            return null;
        }
        this.completed = true;
        if (Intrinsics.areEqual(currentUid, this.uid) && currentGeneration == this.generation) {
            long j = now - this.startedAt;
            if (0 > j || j >= 600001 || !SetsKt.setOf(new String[]{"purchased", "dismissed", "failed"}).contains(result)) {
                return null;
            }
            return TutorNativeBridge.INSTANCE.paymentScript(this.requestId, this.source, result);
        }
        return null;
    }

    @NotNull
    public final String getRequestId() {
        return this.requestId;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }
}
