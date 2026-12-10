package com.mathsolvenow.panda.ui.appweb;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppWebPlatformPolicy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebDocumentResult;", "T", "", "", "generation", "Lkotlin/Function1;", "", "callback", "<init>", "(JLkotlin/jvm/functions/Function1;)V", "currentGeneration", "", "sessionValid", "result", CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "(JZLjava/lang/Object;)V", "cancel", "()V", "a", "J", "getGeneration", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "c", "Z", "completed", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppWebPlatformPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebPlatformPolicy.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebDocumentResult\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,52:1\n1#2:53\n*E\n"})
public final class AppWebDocumentResult<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long generation;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<T, Unit> callback;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean completed;

    /* JADX WARN: Multi-variable type inference failed */
    public AppWebDocumentResult(long j, @NotNull Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "callback");
        this.generation = j;
        this.callback = function1;
    }

    public final void cancel() {
        complete(this.generation, true, null);
    }

    public final void complete(long currentGeneration, boolean sessionValid, @Nullable T result) {
        if (this.completed) {
            return;
        }
        this.completed = true;
        Function1<T, Unit> function1 = this.callback;
        if (!AppWebPlatformPolicy.INSTANCE.sameDocument(this.generation, currentGeneration, sessionValid)) {
            result = null;
        }
        function1.invoke(result);
    }

    public final long getGeneration() {
        return this.generation;
    }
}
