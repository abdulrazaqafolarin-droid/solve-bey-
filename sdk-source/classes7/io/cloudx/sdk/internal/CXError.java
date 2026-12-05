package io.cloudx.sdk.internal;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CXError.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000fR\u0014\u0010%\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\r¨\u0006&"}, d2 = {"Lio/cloudx/sdk/internal/CXError;", "Lio/cloudx/sdk/CloudXError;", "Lio/cloudx/sdk/CloudXErrorCode;", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", "message", "", "cause", "<init>", "(Lio/cloudx/sdk/CloudXErrorCode;Ljava/lang/String;Ljava/lang/Throwable;)V", "component1", "()Lio/cloudx/sdk/CloudXErrorCode;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/lang/Throwable;", "copy", "(Lio/cloudx/sdk/CloudXErrorCode;Ljava/lang/String;Ljava/lang/Throwable;)Lio/cloudx/sdk/internal/CXError;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/cloudx/sdk/CloudXErrorCode;", "getCode", "b", "Ljava/lang/String;", "getMessage", "c", "Ljava/lang/Throwable;", "getCause", "getFormattedMessage", "formattedMessage", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CXError implements CloudXError {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final CloudXErrorCode code;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Throwable cause;

    public CXError(@NotNull CloudXErrorCode code, @NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = code;
        this.message = message;
        this.cause = th;
    }

    public static /* synthetic */ CXError copy$default(CXError cXError, CloudXErrorCode cloudXErrorCode, String str, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            cloudXErrorCode = cXError.code;
        }
        if ((i & 2) != 0) {
            str = cXError.message;
        }
        if ((i & 4) != 0) {
            th = cXError.cause;
        }
        return cXError.copy(cloudXErrorCode, str, th);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CloudXErrorCode getCode() {
        return this.code;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Throwable getCause() {
        return this.cause;
    }

    @NotNull
    public final CXError copy(@NotNull CloudXErrorCode code, @NotNull String message, @Nullable Throwable cause) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        return new CXError(code, message, cause);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CXError)) {
            return false;
        }
        CXError cXError = (CXError) other;
        return Intrinsics.areEqual(this.code, cXError.code) && Intrinsics.areEqual(this.message, cXError.message) && Intrinsics.areEqual(this.cause, cXError.cause);
    }

    @Override // io.cloudx.sdk.CloudXError
    @Nullable
    public Throwable getCause() {
        return this.cause;
    }

    @Override // io.cloudx.sdk.CloudXError
    @NotNull
    public CloudXErrorCode getCode() {
        return this.code;
    }

    @Override // io.cloudx.sdk.CloudXError
    @NotNull
    public String getFormattedMessage() {
        return getCode().getName() + " (" + getCode().getCode() + "): " + getMessage();
    }

    @Override // io.cloudx.sdk.CloudXError
    @NotNull
    public String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int iHashCode = ((this.code.hashCode() * 31) + this.message.hashCode()) * 31;
        Throwable th = this.cause;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    @NotNull
    public String toString() {
        return "CXError(code=" + this.code + ", message=" + this.message + ", cause=" + this.cause + ')';
    }
}
