package io.cloudx.sdk.internal;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CXLogHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, d2 = {"Lio/cloudx/sdk/internal/CXLogHandler;", "", "onAdded", "", "log", "entry", "Lio/cloudx/sdk/internal/CXLogger$LogEntry;", "onRemoved", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CXLogHandler {
    void log(@NotNull CXLogger.LogEntry entry);

    void onAdded();

    void onRemoved();

    /* JADX INFO: compiled from: CXLogHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onAdded(@NotNull CXLogHandler cXLogHandler) {
        }

        public static void onRemoved(@NotNull CXLogHandler cXLogHandler) {
        }
    }
}
