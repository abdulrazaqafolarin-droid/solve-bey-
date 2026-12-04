package com.mathsolvenow.panda.ui.appweb;

import com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadService;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppWebPlatformPolicy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJO\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebPlatformPolicy;", "", "<init>", "()V", "", "mainFrame", "", "sourceOrigin", "currentUrl", "trustedOrigin", "sessionValid", DownloadService.KEY_FOREGROUND, "acceptsBridge", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Z", "tutor", "", "resources", "acceptsMicrophone", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/Set;)Z", "", "requestGeneration", "currentGeneration", "sameDocument", "(JJZ)Z", "hidden", "visibilityScript", "(ZZ)Ljava/lang/String;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppWebPlatformPolicy {

    @NotNull
    public static final AppWebPlatformPolicy INSTANCE = new AppWebPlatformPolicy();

    public final boolean acceptsBridge(boolean mainFrame, @Nullable String sourceOrigin, @Nullable String currentUrl, @NotNull String trustedOrigin, boolean sessionValid, boolean foreground) {
        Intrinsics.checkNotNullParameter(trustedOrigin, "trustedOrigin");
        if (mainFrame && sessionValid && foreground) {
            AppWebUrls appWebUrls = AppWebUrls.INSTANCE;
            if (appWebUrls.isSameOrigin(sourceOrigin, trustedOrigin) && appWebUrls.isSameOrigin(currentUrl, trustedOrigin)) {
                return true;
            }
        }
        return false;
    }

    public final boolean acceptsMicrophone(boolean tutor, @Nullable String sourceOrigin, @Nullable String currentUrl, @NotNull String trustedOrigin, boolean sessionValid, boolean foreground, @NotNull Set<String> resources) {
        Intrinsics.checkNotNullParameter(trustedOrigin, "trustedOrigin");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return tutor && Intrinsics.areEqual(resources, SetsKt.setOf("android.webkit.resource.AUDIO_CAPTURE")) && acceptsBridge(true, sourceOrigin, currentUrl, trustedOrigin, sessionValid, foreground);
    }

    public final boolean sameDocument(long requestGeneration, long currentGeneration, boolean sessionValid) {
        return requestGeneration == currentGeneration && sessionValid;
    }

    @NotNull
    public final String visibilityScript(boolean hidden, boolean tutor) {
        String str;
        boolean z = !hidden;
        String str2 = hidden ? "hidden" : "visible";
        if (tutor) {
            str = "window.dispatchEvent(new CustomEvent('solvely:tutor-visibility', { detail: { hidden: " + hidden + " } }));";
        } else {
            str = "";
        }
        return StringsKt.trimIndent("\n        (function () {\n          var data = window.__SOLVELY_APP_DATA__;\n          if (data && data.env === 'android-webview') {\n            data.isVisible = " + z + ";\n            data.visibility = '" + str2 + "';\n          }\n          window.dispatchEvent(new CustomEvent('solvely:visibility-change', { detail: { hidden: " + hidden + " } }));\n          " + str + "\n          if (" + hidden + ") {\n            document.querySelectorAll('audio, video').forEach(function (media) {\n              media.pause();\n              if (media.srcObject && media.srcObject.getTracks) {\n                media.srcObject.getTracks().forEach(function (track) { track.stop(); });\n              }\n            });\n          }\n        })();\n    ");
    }
}
