package io.cloudx.sdk;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXErrorCode.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0004"}, d2 = {"isNonRetryableClientError", "", "Lio/cloudx/sdk/CloudXErrorCode;", "(Lio/cloudx/sdk/CloudXErrorCode;)Z", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CloudXErrorCodeKt {
    public static final boolean isNonRetryableClientError(@NotNull CloudXErrorCode cloudXErrorCode) {
        Intrinsics.checkNotNullParameter(cloudXErrorCode, "<this>");
        return Intrinsics.areEqual(cloudXErrorCode, CloudXErrorCode.INSTANCE.getNETWORK_CLIENT_ERROR());
    }
}
