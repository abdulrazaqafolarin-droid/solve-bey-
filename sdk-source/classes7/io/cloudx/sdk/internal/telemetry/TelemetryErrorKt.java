package io.cloudx.sdk.internal.telemetry;

import io.cloudx.sdk.CloudXError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TelemetryError.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toTelemetryError", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "Lio/cloudx/sdk/CloudXError;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TelemetryErrorKt {
    @NotNull
    public static final TelemetryError toTelemetryError(@NotNull CloudXError cloudXError) {
        Intrinsics.checkNotNullParameter(cloudXError, "<this>");
        int code = cloudXError.getCode().getCode();
        String message = cloudXError.getMessage();
        Throwable cause = cloudXError.getCause();
        return new TelemetryError(code, message, cause != null ? cause.toString() : null);
    }
}
