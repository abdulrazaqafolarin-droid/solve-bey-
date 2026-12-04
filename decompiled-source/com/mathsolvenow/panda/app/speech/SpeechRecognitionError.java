package com.mathsolvenow.panda.app.speech;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SpeechRecognitionResult.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\f¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionError;", "", "Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionErrorType;", "errorType", "", "errorCode", "errorMessage", "<init>", "(Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionErrorType;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionErrorType;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionErrorType;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionError;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionErrorType;", "getErrorType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getErrorCode", "c", "getErrorMessage", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SpeechRecognitionError {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final SpeechRecognitionErrorType errorType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    public SpeechRecognitionError(@NotNull SpeechRecognitionErrorType speechRecognitionErrorType, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(speechRecognitionErrorType, "errorType");
        Intrinsics.checkNotNullParameter(str, "errorCode");
        Intrinsics.checkNotNullParameter(str2, "errorMessage");
        this.errorType = speechRecognitionErrorType;
        this.errorCode = str;
        this.errorMessage = str2;
    }

    public static /* synthetic */ SpeechRecognitionError copy$default(SpeechRecognitionError speechRecognitionError, SpeechRecognitionErrorType speechRecognitionErrorType, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            speechRecognitionErrorType = speechRecognitionError.errorType;
        }
        if ((i & 2) != 0) {
            str = speechRecognitionError.errorCode;
        }
        if ((i & 4) != 0) {
            str2 = speechRecognitionError.errorMessage;
        }
        return speechRecognitionError.copy(speechRecognitionErrorType, str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SpeechRecognitionErrorType getErrorType() {
        return this.errorType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final SpeechRecognitionError copy(@NotNull SpeechRecognitionErrorType errorType, @NotNull String errorCode, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return new SpeechRecognitionError(errorType, errorCode, errorMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeechRecognitionError)) {
            return false;
        }
        SpeechRecognitionError speechRecognitionError = (SpeechRecognitionError) other;
        return this.errorType == speechRecognitionError.errorType && Intrinsics.areEqual(this.errorCode, speechRecognitionError.errorCode) && Intrinsics.areEqual(this.errorMessage, speechRecognitionError.errorMessage);
    }

    @NotNull
    public final String getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final SpeechRecognitionErrorType getErrorType() {
        return this.errorType;
    }

    public int hashCode() {
        return (((this.errorType.hashCode() * 31) + this.errorCode.hashCode()) * 31) + this.errorMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "SpeechRecognitionError(errorType=" + this.errorType + ", errorCode=" + this.errorCode + ", errorMessage=" + this.errorMessage + ")";
    }

    public /* synthetic */ SpeechRecognitionError(SpeechRecognitionErrorType speechRecognitionErrorType, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(speechRecognitionErrorType, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2);
    }
}
