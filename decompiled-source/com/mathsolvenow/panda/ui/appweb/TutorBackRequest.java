package com.mathsolvenow.panda.ui.appweb;

import android.view.View;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TutorNativeBridge.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001!B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/TutorBackRequest;", "", "", "id", "Landroid/view/View;", "anchor", "Lkotlin/Function0;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "<init>", "(Ljava/lang/String;Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "schedule", "()V", "", "handled", "resolve", "(Z)V", "cancel", "a", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/view/View;", "c", "Lkotlin/jvm/functions/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "settled", "Ljava/lang/Runnable;", "e", "Ljava/lang/Runnable;", "timeout", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TutorBackRequest {
    public static final long TIMEOUT_MS = 500;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final View anchor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> close;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean settled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Runnable timeout;

    public TutorBackRequest(@NotNull String str, @NotNull View view, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(view, "anchor");
        Intrinsics.checkNotNullParameter(function0, CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
        this.id = str;
        this.anchor = view;
        this.close = function0;
        this.timeout = new Runnable() { // from class: com.mathsolvenow.panda.ui.appweb.w1
            @Override // java.lang.Runnable
            public final void run() {
                TutorBackRequest.b(this.a);
            }
        };
    }

    public static final void b(TutorBackRequest tutorBackRequest) {
        tutorBackRequest.resolve(false);
    }

    public final void cancel() {
        this.settled = true;
        this.anchor.removeCallbacks(this.timeout);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final void resolve(boolean handled) {
        if (this.settled) {
            return;
        }
        this.settled = true;
        this.anchor.removeCallbacks(this.timeout);
        if (handled) {
            return;
        }
        this.close.invoke();
    }

    public final void schedule() {
        this.anchor.postDelayed(this.timeout, 500L);
    }
}
