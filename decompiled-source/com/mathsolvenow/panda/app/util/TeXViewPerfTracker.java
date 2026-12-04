package com.mathsolvenow.panda.app.util;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.webkit.WebView;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TeXViewPerfTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 42\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\bJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\bJ\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\bJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010 R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010#R\u0016\u0010&\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010(\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010#R\u0016\u0010*\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010#R\u0016\u0010,\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010\u001bR\u0016\u0010/\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/mathsolvenow/panda/app/util/TeXViewPerfTracker;", "", "", "isCompat", "<init>", "(Z)V", "", "onLoadStart", "()V", "markUsageStart", "Landroid/webkit/WebView;", "webView", "onPageStarted", "(Landroid/webkit/WebView;)V", "onPageFinished", "onFirstPaint", "", "errorType", "onError", "(Ljava/lang/String;)V", "cancel", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "outcome", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "(Landroid/webkit/WebView;)Ljava/lang/String;", "a", "Z", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "reported", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "", "J", "tLoadStart", "e", "tPageStarted", "f", "tPageFinished", "g", "tFirstPaint", "h", "firstPaintPending", "i", "Ljava/lang/String;", "webViewVersion", "Ljava/lang/Runnable;", "j", "Ljava/lang/Runnable;", "shellTimeoutRunnable", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeXViewPerfTracker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean isCompat;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public volatile long tLoadStart;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public volatile long tPageStarted;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public volatile long tPageFinished;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public volatile long tFirstPaint;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public volatile boolean firstPaintPending;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean reported = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public volatile String webViewVersion = "";

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Runnable shellTimeoutRunnable = new Runnable() { // from class: com.mathsolvenow.panda.app.util.s0
        @Override // java.lang.Runnable
        public final void run() {
            TeXViewPerfTracker.e(this.a);
        }
    };

    public TeXViewPerfTracker(boolean z) {
        this.isCompat = z;
    }

    public static final void e(TeXViewPerfTracker teXViewPerfTracker) {
        teXViewPerfTracker.d("timeout_shell");
    }

    public final void b() {
        this.handler.removeCallbacks(this.shellTimeoutRunnable);
    }

    public final String c(WebView webView) {
        List groupValues;
        String str;
        try {
            Regex regex = new Regex("Chrome/([\\d.]+)");
            String userAgentString = webView.getSettings().getUserAgentString();
            Intrinsics.checkNotNullExpressionValue(userAgentString, "getUserAgentString(...)");
            MatchResult matchResultFind$default = Regex.find$default(regex, userAgentString, 0, 2, (Object) null);
            return (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = (String) groupValues.get(1)) == null) ? "" : str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final void cancel() {
        b();
    }

    public final void d(String outcome) {
        long jElapsedRealtime;
        Pair<String, String> pair;
        if (this.reported.compareAndSet(false, true)) {
            long j = (this.tPageFinished <= 0 || this.tPageStarted <= 0) ? -1L : this.tPageFinished - this.tPageStarted;
            if (this.tFirstPaint <= 0 || this.tPageFinished <= 0) {
                jElapsedRealtime = this.tFirstPaint > 0 ? this.tFirstPaint : SystemClock.elapsedRealtime();
            } else {
                jElapsedRealtime = Math.max(this.tFirstPaint, this.tPageFinished);
            }
            long j2 = this.tLoadStart > 0 ? jElapsedRealtime - this.tLoadStart : -1L;
            try {
                pair = DeviceUtil.INSTANCE.getDeviceMemoryInfo(KtxKt.getAppContext());
            } catch (Exception unused) {
                pair = new Pair<>("", "");
            }
            long j3 = j;
            Map<String, ? extends Object> mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("outcome", outcome), TuplesKt.to("is_compat", String.valueOf(this.isCompat)), TuplesKt.to("dur_shell_ms", String.valueOf(j)), TuplesKt.to("dur_total_ms", String.valueOf(j2)), TuplesKt.to("android_ver", Build.VERSION.RELEASE), TuplesKt.to("sdk_int", String.valueOf(Build.VERSION.SDK_INT)), TuplesKt.to("manufacturer", Build.MANUFACTURER), TuplesKt.to("model", Build.MODEL), TuplesKt.to("webview_ver", this.webViewVersion), TuplesKt.to("total_memory", pair.getFirst()), TuplesKt.to("avail_memory", pair.getSecond())});
            LogUtils.INSTANCE.debugInfo("TexViewPerf", "report: outcome=" + outcome + " total=" + j2 + "ms shell=" + j3 + "ms");
            FirebaseLogger.INSTANCE.logEvent("texview_v4_load_report", mapMapOf);
        }
    }

    public final void markUsageStart() {
        if (this.reported.get()) {
            return;
        }
        this.tLoadStart = SystemClock.elapsedRealtime();
        LogUtils.INSTANCE.debugInfo("TexViewPerf", "markUsageStart (reset dur_total_ms origin)");
    }

    public final void onError(@NotNull String errorType) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        b();
        d(errorType);
    }

    public final void onFirstPaint() {
        if (this.reported.get()) {
            return;
        }
        if (this.tPageStarted == 0) {
            LogUtils.INSTANCE.debugInfo("TexViewPerf", "onFirstPaint ignored (新页面尚未 onPageStarted，疑似旧页面残留事件)");
            return;
        }
        if (this.tFirstPaint == 0) {
            this.tFirstPaint = SystemClock.elapsedRealtime();
        }
        if (this.tPageFinished == 0) {
            this.firstPaintPending = true;
            LogUtils.INSTANCE.debugInfo("TexViewPerf", "onFirstPaint pending（等待 onPageFinished）");
        } else {
            b();
            d("success");
        }
    }

    public final void onLoadStart() {
        this.tLoadStart = SystemClock.elapsedRealtime();
        LogUtils.INSTANCE.debugInfo("TexViewPerf", "onLoadStart isCompat=" + this.isCompat);
    }

    public final void onPageFinished() {
        this.tPageFinished = SystemClock.elapsedRealtime();
        this.handler.removeCallbacks(this.shellTimeoutRunnable);
        LogUtils.INSTANCE.debugInfo("TexViewPerf", "onPageFinished shell=" + (this.tPageFinished - this.tPageStarted) + "ms");
        if (this.firstPaintPending) {
            this.firstPaintPending = false;
            d("success");
        }
    }

    public final void onPageStarted(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.tPageStarted = SystemClock.elapsedRealtime();
        if (this.webViewVersion.length() == 0) {
            this.webViewVersion = c(webView);
        }
        this.handler.removeCallbacks(this.shellTimeoutRunnable);
        this.handler.postDelayed(this.shellTimeoutRunnable, 8000L);
        LogUtils.INSTANCE.debugInfo("TexViewPerf", "onPageStarted +" + (this.tPageStarted - this.tLoadStart) + "ms");
    }
}
