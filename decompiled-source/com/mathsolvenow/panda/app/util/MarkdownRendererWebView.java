package com.mathsolvenow.panda.app.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.webkit.ConsoleMessage;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.dokit.H5DevServerConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MarkdownRendererWebView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 32\u00020\u0001:\u000243B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u0017J\u000f\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u0017J\u000f\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u0017J\u000f\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u0017J\u000f\u0010\u001f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010\u0017R$\u0010&\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010(R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010(R\u0014\u0010+\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010(R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010/R\u0018\u00102\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00101¨\u00065"}, d2 = {"Lcom/mathsolvenow/panda/app/util/MarkdownRendererWebView;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "markdown", "", "darkMode", "containerWidth", "language", "", "renderMarkdown", "(Ljava/lang/String;ZILjava/lang/String;)V", "script", "evaluateJs", "(Ljava/lang/String;)V", "release", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "f", "h", "g", "Lcom/mathsolvenow/panda/app/util/MarkdownRendererWebView$Callback;", "Lcom/mathsolvenow/panda/app/util/MarkdownRendererWebView$Callback;", "getCallback", "()Lcom/mathsolvenow/panda/app/util/MarkdownRendererWebView$Callback;", "setCallback", "(Lcom/mathsolvenow/panda/app/util/MarkdownRendererWebView$Callback;)V", "callback", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pageLoaded", "bridgeReady", "readyDispatched", "Ljava/util/concurrent/atomic/AtomicLong;", "Ljava/util/concurrent/atomic/AtomicLong;", "renderNonce", "Ljava/lang/String;", "pendingPayload", "Ljava/lang/Boolean;", "pendingDarkMode", "Companion", "Callback", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"SetJavaScriptEnabled"})
public final class MarkdownRendererWebView extends WebView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Callback callback;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean pageLoaded;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean bridgeReady;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean readyDispatched;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong renderNonce;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public volatile String pendingPayload;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public volatile Boolean pendingDarkMode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MarkdownRendererWebView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a() {
        if (this.pageLoaded.get() && this.bridgeReady.get()) {
            Boolean bool = this.pendingDarkMode;
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                this.pendingDarkMode = null;
                evaluateJavascript("window.setMarkdownDarkMode && window.setMarkdownDarkMode(" + zBooleanValue + ");", null);
            }
            String str = this.pendingPayload;
            if (str != null) {
                this.pendingPayload = null;
                evaluateJavascript("(function(){try{if(typeof window.initMarkdownRenderer==='function'){window.initMarkdownRenderer(JSON.parse(" + JSONObject.quote(str) + "));}else{console.error('initMarkdownRenderer is unavailable');}}catch(e){console.error('initMarkdownRenderer error',e);}})();", null);
            }
            b();
        }
    }

    public final void b() {
        Callback callback;
        if (this.pageLoaded.get() && this.bridgeReady.get() && this.readyDispatched.compareAndSet(false, true) && (callback = this.callback) != null) {
            callback.onReady();
        }
    }

    public final void c() {
        AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String str = "platform=android&chartFullscreen=1&isDark=" + appearanceManager.isDarkMode(context) + "&debug=" + AppConstantInfo.INSTANCE.isDebug();
        String strDevUrlOrNull = H5DevServerConfig.INSTANCE.devUrlOrNull("markdown-renderer.html", str);
        if (strDevUrlOrNull == null) {
            strDevUrlOrNull = "file:///android_asset/flutter_tex/js/markdown/markdown-renderer.html?" + str;
        }
        loadUrl(strDevUrlOrNull);
    }

    public final void d() {
        g();
        h();
        f();
        e();
        c();
    }

    public final void e() {
        addJavascriptInterface(new MarkdownRendererWebView$setupJavascriptInterface$1(this), "TeXViewH5Bridge");
    }

    public final void evaluateJs(@NotNull String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        evaluateJavascript(script, null);
    }

    public final void f() {
        setWebChromeClient(new WebChromeClient() { // from class: com.mathsolvenow.panda.app.util.MarkdownRendererWebView$setupWebChromeClient$1
            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                Intrinsics.checkNotNullParameter(consoleMessage, "consoleMessage");
                ConsoleMessage.MessageLevel messageLevel = consoleMessage.messageLevel();
                String strMessage = consoleMessage.message();
                LogUtils.INSTANCE.debugInfo("MarkdownRendererWebView", "[Console][" + messageLevel + "] " + strMessage);
                return true;
            }
        });
    }

    public final void g() {
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setAllowFileAccessFromFileURLs(true);
        settings.setAllowUniversalAccessFromFileURLs(true);
        setLayerType(2, null);
        setVerticalScrollBarEnabled(true);
        setScrollBarStyle(0);
        setOverScrollMode(1);
        setBackgroundColor(0);
    }

    @Nullable
    public final Callback getCallback() {
        return this.callback;
    }

    public final void h() {
        setWebViewClient(new WebViewClient() { // from class: com.mathsolvenow.panda.app.util.MarkdownRendererWebView$setupWebViewClient$1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                this.a.pageLoaded.set(true);
                this.a.a();
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                super.onReceivedError(view, request, error);
                LogUtils logUtils = LogUtils.INSTANCE;
                Integer numValueOf = error != null ? Integer.valueOf(error.getErrorCode()) : null;
                CharSequence description = error != null ? error.getDescription() : null;
                logUtils.debugInfo("MarkdownRendererWebView", "onReceivedError code=" + numValueOf + ", desc=" + ((Object) description) + ", url=" + (request != null ? request.getUrl() : null));
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                Intrinsics.checkNotNullParameter(detail, "detail");
                this.a.release();
                this.a.d();
                return true;
            }
        });
    }

    public final void release() {
        try {
            this.callback = null;
            stopLoading();
            loadUrl("about:blank");
            removeJavascriptInterface("TeXViewH5Bridge");
            onPause();
            destroy();
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("MarkdownRendererWebView", "release error: " + e.getMessage());
        }
    }

    public final void renderMarkdown(@NotNull String markdown, boolean darkMode, int containerWidth, @NotNull String language) throws JSONException {
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(language, "language");
        long jIncrementAndGet = this.renderNonce.incrementAndGet();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("markdown", markdown);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("darkMode", darkMode);
        jSONObject2.put("containerWidth", containerWidth);
        jSONObject2.put("language", language);
        jSONObject2.put("renderNonce", jIncrementAndGet);
        jSONObject2.put("isFullscreen", true);
        Unit unit = Unit.INSTANCE;
        jSONObject.put("meta", jSONObject2);
        this.pendingPayload = jSONObject.toString();
        this.pendingDarkMode = Boolean.valueOf(darkMode);
        a();
    }

    public final void setCallback(@Nullable Callback callback) {
        this.callback = callback;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MarkdownRendererWebView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MarkdownRendererWebView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MarkdownRendererWebView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.pageLoaded = new AtomicBoolean(false);
        this.bridgeReady = new AtomicBoolean(false);
        this.readyDispatched = new AtomicBoolean(false);
        this.renderNonce = new AtomicLong(0L);
        d();
    }

    /* JADX INFO: compiled from: MarkdownRendererWebView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/app/util/MarkdownRendererWebView$Callback;", "", "onReady", "", "onHeightChanged", "height", "", "onRenderError", "error", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Callback {
        void onHeightChanged(int height);

        void onReady();

        void onRenderError(@NotNull String error);

        /* JADX INFO: compiled from: MarkdownRendererWebView.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onRenderError(@NotNull Callback callback, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "error");
            }

            public static void onReady(@NotNull Callback callback) {
            }

            public static void onHeightChanged(@NotNull Callback callback, int i) {
            }
        }
    }
}
