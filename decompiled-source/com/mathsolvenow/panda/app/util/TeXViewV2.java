package com.mathsolvenow.panda.app.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.ConsoleMessage;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mathsolvenow.libbase.ext.util.CommonExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2Kt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: TeXViewV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\r\b\u0007\u0018\u0000 i2\u00020\u0001:\u0002ijB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0011\u0010\fJ#\u0010\u0015\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\fJ\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\fJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\fJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\n¢\u0006\u0004\b \u0010\fJ\r\u0010!\u001a\u00020\n¢\u0006\u0004\b!\u0010\fJ\r\u0010\"\u001a\u00020\n¢\u0006\u0004\b\"\u0010\fJ\u000f\u0010#\u001a\u00020\nH\u0014¢\u0006\u0004\b#\u0010\fJ\u0015\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020$¢\u0006\u0004\b)\u0010'J\r\u0010*\u001a\u00020\n¢\u0006\u0004\b*\u0010\fJ\u0015\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u001d¢\u0006\u0004\b,\u0010-J)\u00101\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u00132\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n0/¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u00020\n2\u0006\u00103\u001a\u00020\u001d¢\u0006\u0004\b4\u0010-J!\u00107\u001a\u00020\n2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001305¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u00020\u001d¢\u0006\u0004\b:\u0010-J\r\u0010;\u001a\u00020\n¢\u0006\u0004\b;\u0010\fJ\r\u0010<\u001a\u00020\u001d¢\u0006\u0004\b<\u0010\u001fJ\u0017\u0010>\u001a\u00020\n2\b\b\u0002\u0010=\u001a\u00020\u001d¢\u0006\u0004\b>\u0010-J\r\u0010?\u001a\u00020\n¢\u0006\u0004\b?\u0010\fJ\u0015\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u0006¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020CH\u0017¢\u0006\u0004\bD\u0010ER$\u00100\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010O\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010\u001f\"\u0004\bP\u0010-R\u0014\u0010S\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010RR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010RR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00130U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010VR\u001b\u0010\\\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u0016\u0010]\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010NR\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010b\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010`R\u0016\u0010c\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010NR\u0014\u0010e\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000b\u0010dR\u0016\u0010f\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010NR\u0016\u0010g\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010NR\u0016\u0010h\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010N¨\u0006k"}, d2 = {"Lcom/mathsolvenow/panda/app/util/TeXViewV2;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", CampaignEx.JSON_KEY_AD_K, "()V", "g", "l", "m", "o", "n", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "url", "j", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "script", "e", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "i", "c", "", "getContentHeightExceedsMax", "()Z", "onFragmentResume", "onFragmentPause", "onFragmentDestroyView", "onDetachedFromWindow", "Lorg/json/JSONObject;", "options", "initOptions", "(Lorg/json/JSONObject;)V", "event", "applyEvent", "clear", "isDark", "updateDarkMode", "(Z)V", "stepId", "Lkotlin/Function1;", "callback", "getStepContentText", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "visible", "setReAnswerVisible", "", "i18nStrings", "setI18nStrings", "(Ljava/util/Map;)V", "enabled", "setAutoScrollEnabled", "resetAutoScroll", "isAutoScrollEnabled", "force", "scrollToBottom", "scrollToTop", "deltaY", "scrollBy", "(I)V", "Landroid/view/MotionEvent;", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lcom/mathsolvenow/panda/app/util/TeXViewV2$Callback;", "a", "Lcom/mathsolvenow/panda/app/util/TeXViewV2$Callback;", "getCallback", "()Lcom/mathsolvenow/panda/app/util/TeXViewV2$Callback;", "setCallback", "(Lcom/mathsolvenow/panda/app/util/TeXViewV2$Callback;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "isTypingRendering", "setTypingRendering", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pageLoaded", "isReady", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "queue", "f", "Lkotlin/Lazy;", "getMaxHeight", "()I", "maxHeight", "autoScrollEnabled", "", "h", "F", "touchStartX", "touchStartY", "shouldInterceptVertical", "I", "minScrollDistance", "contentHeightExceedsMax", "scrollIsAtTop", "scrollIsAtBottom", "Companion", "Callback", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"SetJavaScriptEnabled"})
public final class TeXViewV2 extends WebView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Callback callback;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean isTypingRendering;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean pageLoaded;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean isReady;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentLinkedQueue<String> queue;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy maxHeight;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean autoScrollEnabled;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public float touchStartX;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public float touchStartY;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean shouldInterceptVertical;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final int minScrollDistance;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean contentHeightExceedsMax;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean scrollIsAtTop;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean scrollIsAtBottom;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TeXViewV2(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void f(Function1 function1, String str) {
        String strReplace$default;
        String string;
        String strRemoveSurrounding;
        if (str == null || (string = StringsKt.trim(str).toString()) == null || (strRemoveSurrounding = StringsKt.removeSurrounding(string, "\"")) == null || (strReplace$default = StringsKt.replace$default(strRemoveSurrounding, "\\n", "\n", false, 4, (Object) null)) == null) {
            strReplace$default = "";
        }
        function1.invoke(strReplace$default);
    }

    private final int getMaxHeight() {
        return ((Number) this.maxHeight.getValue()).intValue();
    }

    public static final int h(TeXViewV2 teXViewV2) {
        return CommonExtKt.px2dp(teXViewV2, Preferences.INSTANCE.getGlobal().getInt(SolveyStreamDetailActivityV2Kt.GL_MAX_SIZE, Build.VERSION.SDK_INT > 29 ? 16300 : 8100) - 100);
    }

    public static /* synthetic */ void scrollToBottom$default(TeXViewV2 teXViewV2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        teXViewV2.scrollToBottom(z);
    }

    public final void applyEvent(@NotNull JSONObject event) {
        Intrinsics.checkNotNullParameter(event, "event");
        e("window.TexV2 && window.TexV2.applyEvent(" + event + ");");
    }

    public final void c() {
        if (this.autoScrollEnabled) {
            this.autoScrollEnabled = false;
            LogUtils.INSTANCE.debugInfo("TeXViewV2", "autoScrollEnabled -> false (user scroll detected)");
        }
    }

    public final void clear() {
        LogUtils.INSTANCE.debugInfo("TeXViewV2", "🧹 [clear] 清空H5内容");
        this.isTypingRendering = true;
        e("window.TexV2 && window.TexV2.clear();");
    }

    public final void d() {
        while (true) {
            String strPoll = this.queue.poll();
            if (strPoll == null) {
                return;
            } else {
                evaluateJavascript(strPoll, null);
            }
        }
    }

    public final void e(String script) {
        if (this.isReady.get()) {
            evaluateJavascript(script, null);
        } else {
            this.queue.add(script);
        }
    }

    public final void g() {
        AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zIsDarkMode = appearanceManager.isDarkMode(context);
        loadUrl("file:///android_asset/flutter_tex/js/texview_v2/TeXView.html?maxHeight=" + getMaxHeight() + "&isDark=" + zIsDarkMode + "&debug=" + AppConstantInfo.INSTANCE.isDebug());
    }

    @Nullable
    public final Callback getCallback() {
        return this.callback;
    }

    public final boolean getContentHeightExceedsMax() {
        return this.contentHeightExceedsMax;
    }

    public final void getStepContentText(@NotNull String stepId, @NotNull final Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(stepId, "stepId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        evaluateJavascript("window.TexV2 && window.TexV2.getStepContentText('" + stepId + "');", new ValueCallback() { // from class: com.mathsolvenow.panda.app.util.w0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                TeXViewV2.f(callback, (String) obj);
            }
        });
    }

    public final void i() {
        try {
            TeXViewMonitor.INSTANCE.onWebViewDestroy(this);
            this.queue.clear();
            getSettings().setJavaScriptEnabled(false);
            stopLoading();
            clearFormData();
            clearHistory();
            destroy();
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(TeXView.TAG, "removeView error: " + e.getMessage());
        }
    }

    public final void initOptions(@NotNull JSONObject options) {
        Intrinsics.checkNotNullParameter(options, "options");
        e("window.TexV2 && window.TexV2.init(" + options + ");");
    }

    /* JADX INFO: renamed from: isAutoScrollEnabled, reason: from getter */
    public final boolean getAutoScrollEnabled() {
        return this.autoScrollEnabled;
    }

    /* JADX INFO: renamed from: isTypingRendering, reason: from getter */
    public final boolean getIsTypingRendering() {
        return this.isTypingRendering;
    }

    public final void j(WebView view, String url) {
        if (this.pageLoaded.get()) {
            return;
        }
        this.pageLoaded.set(true);
        if (view == null || url == null) {
            return;
        }
        TeXViewMonitor.INSTANCE.onPageFinished(view, url);
    }

    public final void k() {
        n();
        o();
        m();
        l();
        g();
    }

    public final void l() {
        addJavascriptInterface(new TeXViewV2$setupJavascriptInterface$1(this), "NativeBridge");
    }

    public final void m() {
        setWebChromeClient(new WebChromeClient() { // from class: com.mathsolvenow.panda.app.util.TeXViewV2$setupWebChromeClient$1
            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                Intrinsics.checkNotNullParameter(consoleMessage, "consoleMessage");
                ConsoleMessage.MessageLevel messageLevel = consoleMessage.messageLevel();
                String strMessage = consoleMessage.message();
                LogUtils.INSTANCE.debugInfo("TeXViewV2", "[Console][" + messageLevel + "] " + strMessage);
                if (messageLevel != ConsoleMessage.MessageLevel.ERROR) {
                    return true;
                }
                FirebaseLogger.INSTANCE.logEvent("texView_console_error", MapsKt.mapOf(TuplesKt.to("error", strMessage)));
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                LogUtils.INSTANCE.debugInfo(TeXView.TAG, "[onProgressChanged] newProgress:[" + newProgress + "]");
                if (newProgress == 100) {
                    TeXViewV2 teXViewV2 = this.a;
                    teXViewV2.j(view, teXViewV2.getUrl());
                }
            }
        });
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public final void n() {
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setSupportZoom(false);
        WebView.setWebContentsDebuggingEnabled(AppConstantInfo.INSTANCE.isDebug());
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

    public final void o() {
        setWebViewClient(new WebViewClient() { // from class: com.mathsolvenow.panda.app.util.TeXViewV2$setupWebViewClient$1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                this.a.j(view, url);
                LogUtils.INSTANCE.debugInfo("TeXViewV2", "onPageFinish 页面加载完成: " + url);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                if (view == null || url == null) {
                    return;
                }
                TeXViewMonitor.INSTANCE.onPageStarted(view, url, true);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                String string;
                super.onReceivedError(view, request, error);
                Integer numValueOf = error != null ? Integer.valueOf(error.getErrorCode()) : null;
                CharSequence description = error != null ? error.getDescription() : null;
                LogUtils.INSTANCE.debugInfo(TeXView.TAG, "Error loading page: code=" + numValueOf + ", desc=" + ((Object) description) + ", url=" + (request != null ? request.getUrl() : null) + ", isForMainFrame=" + (request != null ? Boolean.valueOf(request.isForMainFrame()) : null));
                FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                if (request == null || (string = Boolean.valueOf(request.isForMainFrame()).toString()) == null) {
                    string = "unknown";
                }
                firebaseLogger.logEvent("texview_received_error", MapsKt.mapOf(new Pair[]{TuplesKt.to("isForMainFrame", string), TuplesKt.to("isSingleWeb", Boolean.TRUE)}));
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
                String string;
                super.onReceivedHttpError(view, request, errorResponse);
                LogUtils.INSTANCE.debugInfo(TeXView.TAG, "onReceivedHttpError - url: " + (request != null ? request.getUrl() : null) + ", statusCode: " + (errorResponse != null ? Integer.valueOf(errorResponse.getStatusCode()) : null));
                FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                if (request == null || (string = Boolean.valueOf(request.isForMainFrame()).toString()) == null) {
                    string = "unknown";
                }
                firebaseLogger.logEvent("texview_received_http_error", MapsKt.mapOf(new Pair[]{TuplesKt.to("isForMainFrame", string), TuplesKt.to("isSingleWeb", Boolean.TRUE)}));
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                Intrinsics.checkNotNullParameter(detail, "detail");
                this.a.i();
                this.a.k();
                return true;
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            onPause();
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("TeXViewV2", "onDetachedFromWindow error: " + e.getMessage());
        }
    }

    public final void onFragmentDestroyView() {
        if (isAttachedToWindow()) {
            i();
            LogUtils.INSTANCE.debugInfo("TeXViewV2", "onFragmentDestroyView - WebView onDestroy called");
        }
    }

    public final void onFragmentPause() {
        if (isAttachedToWindow()) {
            onPause();
            LogUtils.INSTANCE.debugInfo("TeXViewV2", "onFragmentPause - WebView onPause called");
        }
    }

    public final void onFragmentResume() {
        if (isAttachedToWindow()) {
            onResume();
            LogUtils.INSTANCE.debugInfo("TeXViewV2", "onFragmentResume - WebView onResume called");
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b7  */
    @Override // android.webkit.WebView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        boolean z = true;
        if (action == 0) {
            LogUtils.INSTANCE.debugInfo("TeXViewV2", "📜 [Scroll] ACTION_DOWN: isAtTop=" + this.scrollIsAtTop + ", isAtBottom=" + this.scrollIsAtBottom);
            this.touchStartX = event.getX();
            this.touchStartY = event.getY();
            this.shouldInterceptVertical = false;
            if (!this.contentHeightExceedsMax || this.scrollIsAtTop || this.scrollIsAtBottom) {
                requestDisallowInterceptTouchEvent(false);
            } else {
                requestDisallowInterceptTouchEvent(true);
                this.shouldInterceptVertical = true;
            }
        } else if (action == 1) {
            this.shouldInterceptVertical = false;
            requestDisallowInterceptTouchEvent(false);
        } else if (action == 2) {
            float fAbs = Math.abs(event.getX() - this.touchStartX);
            float fAbs2 = Math.abs(event.getY() - this.touchStartY);
            boolean z2 = fAbs2 > fAbs;
            LogUtils.INSTANCE.debugInfo("TeXViewV2", "📜 [Scroll] ACTION_MOVE: deltaX=" + fAbs + ", deltaY=" + fAbs2 + ",isVerticalScroll:" + z2);
            if (z2) {
                if (fAbs2 > this.minScrollDistance && event.getY() - this.touchStartY > 0.0f) {
                    c();
                }
                if (this.contentHeightExceedsMax) {
                    float y = event.getY() - this.touchStartY;
                    boolean z3 = y > 0.0f;
                    boolean z4 = y < 0.0f;
                    if ((this.scrollIsAtTop && z3) || (this.scrollIsAtBottom && z4)) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                this.shouldInterceptVertical = z;
                requestDisallowInterceptTouchEvent(z);
            } else if (fAbs > this.minScrollDistance) {
                c();
                this.shouldInterceptVertical = true;
                requestDisallowInterceptTouchEvent(true);
            }
        } else if (action != 3) {
            requestDisallowInterceptTouchEvent(false);
        } else {
            this.shouldInterceptVertical = false;
            requestDisallowInterceptTouchEvent(false);
        }
        return super.onTouchEvent(event);
    }

    public final void resetAutoScroll() {
        if (this.autoScrollEnabled) {
            return;
        }
        this.autoScrollEnabled = true;
        LogUtils.INSTANCE.debugInfo("TeXViewV2", "resetAutoScroll -> true");
    }

    public final void scrollBy(int deltaY) {
        e("window.TexV2 && window.TexV2.scrollBy(" + deltaY + ");");
        LogUtils.INSTANCE.debugInfo("TeXViewV2", "scrollBy: 调用JS滚动距离=" + deltaY);
    }

    public final void scrollToBottom(boolean force) {
        if (!force && !this.autoScrollEnabled) {
            LogUtils.INSTANCE.debugInfo("TeXViewV2", "scrollToBottom skipped, autoScrollEnabled=false");
        } else {
            e("window.TexV2 && window.TexV2.scrollToBottom();");
            LogUtils.INSTANCE.debugInfo("TeXViewV2", "scrollToBottom: 调用JS滚动到底部");
        }
    }

    public final void scrollToTop() {
        e("window.TexV2 && window.TexV2.scrollToTop();");
        LogUtils.INSTANCE.debugInfo("TeXViewV2", "scrollToTop: 调用JS滚动到顶部");
    }

    public final void setAutoScrollEnabled(boolean enabled) {
        this.autoScrollEnabled = enabled;
        LogUtils.INSTANCE.debugInfo("TeXViewV2", "autoScrollEnabled -> " + enabled);
    }

    public final void setCallback(@Nullable Callback callback) {
        this.callback = callback;
    }

    public final void setI18nStrings(@NotNull Map<String, String> i18nStrings) {
        Intrinsics.checkNotNullParameter(i18nStrings, "i18nStrings");
        String string = new JSONObject(i18nStrings).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        e("window.TexV2 && window.TexV2.setI18nStrings(" + string + ");");
        LogUtils.INSTANCE.debugInfo("TeXViewV2", "setI18nStrings: " + string);
    }

    public final void setReAnswerVisible(boolean visible) {
        e("window.TexV2 && window.TexV2.setReAnswerVisible(" + visible + ");");
        LogUtils.INSTANCE.debugInfo("TeXViewV2", "setReAnswerVisible: " + visible);
    }

    public final void setTypingRendering(boolean z) {
        this.isTypingRendering = z;
    }

    public final void updateDarkMode(boolean isDark) {
        e("window.TexV2 && window.TexV2.setDarkMode(" + isDark + ");");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TeXViewV2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TeXViewV2(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TeXViewV2(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isTypingRendering = true;
        this.pageLoaded = new AtomicBoolean(false);
        this.isReady = new AtomicBoolean(false);
        this.queue = new ConcurrentLinkedQueue<>();
        this.maxHeight = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.util.v0
            public final Object invoke() {
                return Integer.valueOf(TeXViewV2.h(this.a));
            }
        });
        this.autoScrollEnabled = true;
        k();
        this.minScrollDistance = 3;
        this.scrollIsAtTop = true;
    }

    /* JADX INFO: compiled from: TeXViewV2.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J8\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\bH\u0016J&\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016¨\u0006\u0015"}, d2 = {"Lcom/mathsolvenow/panda/app/util/TeXViewV2$Callback;", "", "onReady", "", "onStepComplete", "onTypingComplete", "onHeightChange", "height", "", "onStepAsk", "qid", "", "stepId", CampaignEx.JSON_KEY_TITLE, "content", "stepHeight", "onStepAskClick", "titleStepId", "titleContent", "contentStepId", "onReAnswerClick", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Callback {
        void onHeightChange(int height);

        void onReAnswerClick();

        void onReady();

        void onStepAsk(@Nullable String qid, @Nullable String stepId, @Nullable String title, @Nullable String content, int stepHeight);

        void onStepAskClick(@Nullable String titleStepId, @Nullable String titleContent, @Nullable String contentStepId);

        void onStepComplete();

        void onTypingComplete();

        /* JADX INFO: compiled from: TeXViewV2.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onReAnswerClick(@NotNull Callback callback) {
            }

            public static void onReady(@NotNull Callback callback) {
            }

            public static void onStepComplete(@NotNull Callback callback) {
            }

            public static void onTypingComplete(@NotNull Callback callback) {
            }

            public static void onHeightChange(@NotNull Callback callback, int i) {
            }

            public static void onStepAskClick(@NotNull Callback callback, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            }

            public static void onStepAsk(@NotNull Callback callback, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i) {
            }
        }
    }
}
