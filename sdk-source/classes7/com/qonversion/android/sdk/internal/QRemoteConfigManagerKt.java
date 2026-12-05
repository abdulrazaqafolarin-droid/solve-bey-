package com.qonversion.android.sdk.internal;

import com.qonversion.android.sdk.dto.QonversionError;
import com.qonversion.android.sdk.dto.QonversionErrorCode;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QRemoteConfigManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0018\u0010\u0002\u001a\u00020\u0003*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"EmptyContextKey", "", "shouldFireRemoteConfigFallback", "", "Lcom/qonversion/android/sdk/dto/QonversionError;", "getShouldFireRemoteConfigFallback", "(Lcom/qonversion/android/sdk/dto/QonversionError;)Z", "sdk_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class QRemoteConfigManagerKt {

    @Nullable
    private static final String EmptyContextKey = null;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getShouldFireRemoteConfigFallback(QonversionError qonversionError) {
        return UtilsKt.getShouldFireFallback(qonversionError) || qonversionError.getCode() == QonversionErrorCode.ApiRateLimitExceeded;
    }
}
