package com.mathsolvenow.panda.ui.appweb;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TutorSpeechResult.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J!\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/TutorSpeechResult;", "", "<init>", "()V", "", MimeTypes.BASE_TYPE_TEXT, "", "append", "(Ljava/lang/String;)V", "markFailed", "", "stopped", "apiOnly", "localText", "(ZZ)Ljava/lang/String;", "", "a", "Ljava/util/List;", "segments", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "failed", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTutorSpeechResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TutorSpeechResult.kt\ncom/mathsolvenow/panda/ui/appweb/TutorSpeechResult\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,20:1\n1#2:21\n*E\n"})
public final class TutorSpeechResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<String> segments = new ArrayList();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean failed;

    public static /* synthetic */ String localText$default(TutorSpeechResult tutorSpeechResult, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        return tutorSpeechResult.localText(z, z2);
    }

    public final void append(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, MimeTypes.BASE_TYPE_TEXT);
        String string = StringsKt.trim(text).toString();
        if (string.length() <= 0) {
            string = null;
        }
        if (string != null) {
            this.segments.add(string);
        }
    }

    @Nullable
    public final String localText(boolean stopped, boolean apiOnly) {
        String strJoinToString$default = CollectionsKt.joinToString$default(this.segments, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (apiOnly || !stopped || this.failed || StringsKt.isBlank(strJoinToString$default)) {
            return null;
        }
        return strJoinToString$default;
    }

    public final void markFailed() {
        this.failed = true;
    }
}
