package io.cloudx.sdk;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import io.cloudx.sdk.internal.CXError;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXError.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u001a&\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007\u001a$\u0010\b\u001a\u00020\u0001*\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007\u001a\n\u0010\b\u001a\u00020\u0001*\u00020\u0007¨\u0006\t"}, d2 = {"CloudXError", "Lio/cloudx/sdk/CloudXError;", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "Lio/cloudx/sdk/CloudXErrorCode;", "message", "", "cause", "", "toCloudXError", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CloudXErrorKt {
    @JvmOverloads
    @NotNull
    public static final CloudXError CloudXError(@NotNull CloudXErrorCode code) {
        Intrinsics.checkNotNullParameter(code, "code");
        return CloudXError$default(code, null, null, 6, null);
    }

    public static /* synthetic */ CloudXError CloudXError$default(CloudXErrorCode cloudXErrorCode, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            str = cloudXErrorCode.getDescription();
        }
        if ((i & 4) != 0) {
            th = null;
        }
        return CloudXError(cloudXErrorCode, str, th);
    }

    @JvmOverloads
    @NotNull
    public static final CloudXError toCloudXError(@NotNull CloudXErrorCode cloudXErrorCode) {
        Intrinsics.checkNotNullParameter(cloudXErrorCode, "<this>");
        return toCloudXError$default(cloudXErrorCode, null, null, 3, null);
    }

    public static /* synthetic */ CloudXError toCloudXError$default(CloudXErrorCode cloudXErrorCode, String str, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        return toCloudXError(cloudXErrorCode, str, th);
    }

    @JvmOverloads
    @NotNull
    public static final CloudXError CloudXError(@NotNull CloudXErrorCode code, @NotNull String message) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        return CloudXError$default(code, message, null, 4, null);
    }

    @JvmOverloads
    @NotNull
    public static final CloudXError toCloudXError(@NotNull CloudXErrorCode cloudXErrorCode, @Nullable String str) {
        Intrinsics.checkNotNullParameter(cloudXErrorCode, "<this>");
        return toCloudXError$default(cloudXErrorCode, str, null, 2, null);
    }

    @JvmOverloads
    @NotNull
    public static final CloudXError CloudXError(@NotNull CloudXErrorCode code, @NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        return new CXError(code, message, th);
    }

    @JvmOverloads
    @NotNull
    public static final CloudXError toCloudXError(@NotNull CloudXErrorCode cloudXErrorCode, @Nullable String str, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(cloudXErrorCode, "<this>");
        if (str == null) {
            str = cloudXErrorCode.getDescription();
        }
        return CloudXError(cloudXErrorCode, str, th);
    }

    @NotNull
    public static final CloudXError toCloudXError(@NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return CloudXError(CloudXErrorCode.INSTANCE.getINTERNAL_ERROR(), "Internal error: " + th.getMessage(), th);
    }
}
