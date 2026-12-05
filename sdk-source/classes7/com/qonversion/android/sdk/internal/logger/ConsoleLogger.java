package com.qonversion.android.sdk.internal.logger;

import android.util.Log;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ConsoleLogger.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u000f"}, d2 = {"Lcom/qonversion/android/sdk/internal/logger/ConsoleLogger;", "Lcom/qonversion/android/sdk/internal/logger/Logger;", "()V", "debug", "", "message", "", MRAIDPresenter.ERROR, "format", "log", "logLevel", "", "release", "warn", "Companion", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ConsoleLogger implements Logger {

    @NotNull
    private static final String TAG = "Qonversion";

    private final String format(String message) {
        return "[Thread - " + Thread.currentThread().getName() + "] " + message;
    }

    private final void log(int logLevel, String message) {
        Log.println(logLevel, TAG, format(message));
    }

    @Override // com.qonversion.android.sdk.internal.logger.Logger
    public void debug(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.qonversion.android.sdk.internal.logger.Logger
    public void error(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        log(6, message);
    }

    @Override // com.qonversion.android.sdk.internal.logger.Logger
    public void release(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        log(4, message);
    }

    @Override // com.qonversion.android.sdk.internal.logger.Logger
    public void warn(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        log(5, message);
    }
}
