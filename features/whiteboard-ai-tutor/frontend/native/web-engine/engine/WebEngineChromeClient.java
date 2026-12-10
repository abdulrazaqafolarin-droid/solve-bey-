package com.mathsolvenow.web.engine;

import android.net.Uri;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebEngine.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J,\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0016¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/web/engine/WebEngineChromeClient;", "", "onProgressChanged", "", "engine", "Lcom/mathsolvenow/web/engine/WebEngine;", "newProgress", "", "onReceivedTitle", CampaignEx.JSON_KEY_TITLE, "", "onPermissionRequest", "request", "Landroid/webkit/PermissionRequest;", "onPermissionRequestCanceled", "onShowFileChooser", "", "callback", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "params", "Landroid/webkit/WebChromeClient$FileChooserParams;", "web-engine_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WebEngineChromeClient {

    /* JADX INFO: compiled from: WebEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onPermissionRequest(@NotNull WebEngineChromeClient webEngineChromeClient, @NotNull PermissionRequest permissionRequest) {
            Intrinsics.checkNotNullParameter(permissionRequest, "request");
            permissionRequest.deny();
        }

        public static void onPermissionRequestCanceled(@NotNull WebEngineChromeClient webEngineChromeClient, @NotNull PermissionRequest permissionRequest) {
            Intrinsics.checkNotNullParameter(permissionRequest, "request");
        }

        public static void onProgressChanged(@NotNull WebEngineChromeClient webEngineChromeClient, @NotNull WebEngine webEngine, int i) {
            Intrinsics.checkNotNullParameter(webEngine, "engine");
        }

        public static void onReceivedTitle(@NotNull WebEngineChromeClient webEngineChromeClient, @NotNull WebEngine webEngine, @Nullable String str) {
            Intrinsics.checkNotNullParameter(webEngine, "engine");
        }

        public static boolean onShowFileChooser(@NotNull WebEngineChromeClient webEngineChromeClient, @NotNull WebEngine webEngine, @NotNull ValueCallback<Uri[]> valueCallback, @NotNull WebChromeClient.FileChooserParams fileChooserParams) {
            Intrinsics.checkNotNullParameter(webEngine, "engine");
            Intrinsics.checkNotNullParameter(valueCallback, "callback");
            Intrinsics.checkNotNullParameter(fileChooserParams, "params");
            return false;
        }
    }

    void onPermissionRequest(@NotNull PermissionRequest request);

    void onPermissionRequestCanceled(@NotNull PermissionRequest request);

    void onProgressChanged(@NotNull WebEngine engine, int newProgress);

    void onReceivedTitle(@NotNull WebEngine engine, @Nullable String title);

    boolean onShowFileChooser(@NotNull WebEngine engine, @NotNull ValueCallback<Uri[]> callback, @NotNull WebChromeClient.FileChooserParams params);
}
