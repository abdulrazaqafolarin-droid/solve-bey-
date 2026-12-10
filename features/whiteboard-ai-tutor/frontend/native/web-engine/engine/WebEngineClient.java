package com.mathsolvenow.web.engine;

import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebEngine.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\"\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u0003H\u0016J(\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\"\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u0003H\u0016¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/web/engine/WebEngineClient;", "", "shouldOverrideUrlLoading", "", "engine", "Lcom/mathsolvenow/web/engine/WebEngine;", "request", "Landroid/webkit/WebResourceRequest;", "shouldInterceptRequest", "Landroid/webkit/WebResourceResponse;", "onPageStarted", "", "url", "", "favicon", "Landroid/graphics/Bitmap;", "onPageCommitVisible", "onPageFinished", "doUpdateVisitedHistory", "isReload", "onReceivedError", "errorCode", "", "description", "", "onMainFrameError", "code", "http", "web-engine_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WebEngineClient {

    /* JADX INFO: compiled from: WebEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void doUpdateVisitedHistory(@NotNull WebEngineClient webEngineClient, @NotNull WebEngine webEngine, @Nullable String str, boolean z) {
            Intrinsics.checkNotNullParameter(webEngine, "engine");
        }

        public static void onMainFrameError(@NotNull WebEngineClient webEngineClient, @NotNull WebEngine webEngine, int i, boolean z) {
            Intrinsics.checkNotNullParameter(webEngine, "engine");
        }

        public static /* synthetic */ void onMainFrameError$default(WebEngineClient webEngineClient, WebEngine webEngine, int i, boolean z, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onMainFrameError");
            }
            if ((i2 & 4) != 0) {
                z = false;
            }
            webEngineClient.onMainFrameError(webEngine, i, z);
        }

        public static void onPageCommitVisible(@NotNull WebEngineClient webEngineClient, @NotNull WebEngine webEngine, @Nullable String str) {
            Intrinsics.checkNotNullParameter(webEngine, "engine");
        }

        public static void onPageFinished(@NotNull WebEngineClient webEngineClient, @NotNull WebEngine webEngine, @Nullable String str) {
            Intrinsics.checkNotNullParameter(webEngine, "engine");
        }

        public static void onPageStarted(@NotNull WebEngineClient webEngineClient, @NotNull WebEngine webEngine, @Nullable String str, @Nullable Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(webEngine, "engine");
        }

        public static void onReceivedError(@NotNull WebEngineClient webEngineClient, @NotNull WebEngine webEngine, @NotNull WebResourceRequest webResourceRequest, int i, @NotNull CharSequence charSequence) {
            Intrinsics.checkNotNullParameter(webEngine, "engine");
            Intrinsics.checkNotNullParameter(webResourceRequest, "request");
            Intrinsics.checkNotNullParameter(charSequence, "description");
        }

        @Nullable
        public static WebResourceResponse shouldInterceptRequest(@NotNull WebEngineClient webEngineClient, @NotNull WebEngine webEngine, @NotNull WebResourceRequest webResourceRequest) {
            Intrinsics.checkNotNullParameter(webEngine, "engine");
            Intrinsics.checkNotNullParameter(webResourceRequest, "request");
            return null;
        }

        public static boolean shouldOverrideUrlLoading(@NotNull WebEngineClient webEngineClient, @NotNull WebEngine webEngine, @NotNull WebResourceRequest webResourceRequest) {
            Intrinsics.checkNotNullParameter(webEngine, "engine");
            Intrinsics.checkNotNullParameter(webResourceRequest, "request");
            return false;
        }
    }

    void doUpdateVisitedHistory(@NotNull WebEngine engine, @Nullable String url, boolean isReload);

    void onMainFrameError(@NotNull WebEngine engine, int code, boolean http);

    void onPageCommitVisible(@NotNull WebEngine engine, @Nullable String url);

    void onPageFinished(@NotNull WebEngine engine, @Nullable String url);

    void onPageStarted(@NotNull WebEngine engine, @Nullable String url, @Nullable Bitmap favicon);

    void onReceivedError(@NotNull WebEngine engine, @NotNull WebResourceRequest request, int errorCode, @NotNull CharSequence description);

    @Nullable
    WebResourceResponse shouldInterceptRequest(@NotNull WebEngine engine, @NotNull WebResourceRequest request);

    boolean shouldOverrideUrlLoading(@NotNull WebEngine engine, @NotNull WebResourceRequest request);
}
