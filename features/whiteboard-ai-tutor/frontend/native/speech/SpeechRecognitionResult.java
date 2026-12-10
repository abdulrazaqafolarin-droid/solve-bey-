package com.mathsolvenow.panda.app.speech;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SpeechRecognitionResult.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\t\u0010\u0013¨\u0006)"}, d2 = {"Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionResult;", "", "", MimeTypes.BASE_TYPE_TEXT, "", "offsetMs", "durationMs", "resultId", "", "isFinal", "<init>", "(Ljava/lang/String;JJLjava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()J", "component3", "component4", "component5", "()Z", "copy", "(Ljava/lang/String;JJLjava/lang/String;Z)Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionResult;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getText", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getOffsetMs", "c", "getDurationMs", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getResultId", "e", "Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SpeechRecognitionResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long offsetMs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long durationMs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String resultId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isFinal;

    public SpeechRecognitionResult(@NotNull String str, long j, long j2, @NotNull String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, MimeTypes.BASE_TYPE_TEXT);
        Intrinsics.checkNotNullParameter(str2, "resultId");
        this.text = str;
        this.offsetMs = j;
        this.durationMs = j2;
        this.resultId = str2;
        this.isFinal = z;
    }

    public static /* synthetic */ SpeechRecognitionResult copy$default(SpeechRecognitionResult speechRecognitionResult, String str, long j, long j2, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = speechRecognitionResult.text;
        }
        if ((i & 2) != 0) {
            j = speechRecognitionResult.offsetMs;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            j2 = speechRecognitionResult.durationMs;
        }
        long j4 = j2;
        if ((i & 8) != 0) {
            str2 = speechRecognitionResult.resultId;
        }
        String str3 = str2;
        if ((i & 16) != 0) {
            z = speechRecognitionResult.isFinal;
        }
        return speechRecognitionResult.copy(str, j3, j4, str3, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getOffsetMs() {
        return this.offsetMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getDurationMs() {
        return this.durationMs;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResultId() {
        return this.resultId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsFinal() {
        return this.isFinal;
    }

    @NotNull
    public final SpeechRecognitionResult copy(@NotNull String text, long offsetMs, long durationMs, @NotNull String resultId, boolean isFinal) {
        Intrinsics.checkNotNullParameter(text, MimeTypes.BASE_TYPE_TEXT);
        Intrinsics.checkNotNullParameter(resultId, "resultId");
        return new SpeechRecognitionResult(text, offsetMs, durationMs, resultId, isFinal);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeechRecognitionResult)) {
            return false;
        }
        SpeechRecognitionResult speechRecognitionResult = (SpeechRecognitionResult) other;
        return Intrinsics.areEqual(this.text, speechRecognitionResult.text) && this.offsetMs == speechRecognitionResult.offsetMs && this.durationMs == speechRecognitionResult.durationMs && Intrinsics.areEqual(this.resultId, speechRecognitionResult.resultId) && this.isFinal == speechRecognitionResult.isFinal;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final long getOffsetMs() {
        return this.offsetMs;
    }

    @NotNull
    public final String getResultId() {
        return this.resultId;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (((((((this.text.hashCode() * 31) + Long.hashCode(this.offsetMs)) * 31) + Long.hashCode(this.durationMs)) * 31) + this.resultId.hashCode()) * 31) + Boolean.hashCode(this.isFinal);
    }

    public final boolean isFinal() {
        return this.isFinal;
    }

    @NotNull
    public String toString() {
        return "SpeechRecognitionResult(text=" + this.text + ", offsetMs=" + this.offsetMs + ", durationMs=" + this.durationMs + ", resultId=" + this.resultId + ", isFinal=" + this.isFinal + ")";
    }

    public /* synthetic */ SpeechRecognitionResult(String str, long j, long j2, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? 0L : j, (i & 4) == 0 ? j2 : 0L, (i & 8) != 0 ? "" : str2, (i & 16) != 0 ? false : z);
    }
}
