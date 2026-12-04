package com.mathsolvenow.web.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: WebEngine.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\"\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"Lcom/mathsolvenow/web/engine/WebEngineObserver;", "", "onStarted", "", "engine", "Lcom/mathsolvenow/web/engine/WebEngine;", "onError", "code", "", "http", "", "onRendererGone", "didCrash", "web-engine_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WebEngineObserver {

    /* JADX INFO: compiled from: WebEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onError(@NotNull WebEngineObserver webEngineObserver, @NotNull WebEngine webEngine, int i, boolean z) {
            Intrinsics.checkNotNullParameter(webEngine, "engine");
        }

        public static /* synthetic */ void onError$default(WebEngineObserver webEngineObserver, WebEngine webEngine, int i, boolean z, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onError");
            }
            if ((i2 & 4) != 0) {
                z = false;
            }
            webEngineObserver.onError(webEngine, i, z);
        }

        public static boolean onRendererGone(@NotNull WebEngineObserver webEngineObserver, @NotNull WebEngine webEngine, boolean z) {
            Intrinsics.checkNotNullParameter(webEngine, "engine");
            return false;
        }

        public static void onStarted(@NotNull WebEngineObserver webEngineObserver, @NotNull WebEngine webEngine) {
            Intrinsics.checkNotNullParameter(webEngine, "engine");
        }
    }

    void onError(@NotNull WebEngine engine, int code, boolean http);

    boolean onRendererGone(@NotNull WebEngine engine, boolean didCrash);

    void onStarted(@NotNull WebEngine engine);
}
