package io.cloudx.sdk.internal.util;

import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CXResult.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\u001a\u001b\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0002H\u0002¢\u0006\u0002\u0010\u0003\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006\u001a$\u0010\u0004\u001a\u00020\u0005*\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007¨\u0006\f"}, d2 = {"toSuccess", "Lio/cloudx/sdk/internal/util/CXResult$Success;", "R", "(Ljava/lang/Object;)Lio/cloudx/sdk/internal/util/CXResult$Success;", "toFailure", "Lio/cloudx/sdk/internal/util/CXResult$Failure;", "Lio/cloudx/sdk/CloudXError;", "Lio/cloudx/sdk/CloudXErrorCode;", "message", "", "cause", "", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CXResultKt {
    @JvmOverloads
    @NotNull
    public static final CXResult.Failure toFailure(@NotNull CloudXErrorCode cloudXErrorCode) {
        Intrinsics.checkNotNullParameter(cloudXErrorCode, "<this>");
        return toFailure$default(cloudXErrorCode, null, null, 3, null);
    }

    public static /* synthetic */ CXResult.Failure toFailure$default(CloudXErrorCode cloudXErrorCode, String str, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        return toFailure(cloudXErrorCode, str, th);
    }

    @NotNull
    public static final <R> CXResult.Success<R> toSuccess(R r) {
        return new CXResult.Success<>(r);
    }

    @JvmOverloads
    @NotNull
    public static final CXResult.Failure toFailure(@NotNull CloudXErrorCode cloudXErrorCode, @Nullable String str) {
        Intrinsics.checkNotNullParameter(cloudXErrorCode, "<this>");
        return toFailure$default(cloudXErrorCode, str, null, 2, null);
    }

    @NotNull
    public static final CXResult.Failure toFailure(@NotNull CloudXError cloudXError) {
        Intrinsics.checkNotNullParameter(cloudXError, "<this>");
        return new CXResult.Failure(cloudXError);
    }

    @JvmOverloads
    @NotNull
    public static final CXResult.Failure toFailure(@NotNull CloudXErrorCode cloudXErrorCode, @Nullable String str, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(cloudXErrorCode, "<this>");
        return toFailure(CloudXErrorKt.toCloudXError(cloudXErrorCode, str, th));
    }
}
