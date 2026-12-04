package com.mathsolvenow.web.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.DownloadListener;
import android.webkit.PermissionRequest;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.webkit.WebViewFeature;
import com.mathsolvenow.web.engine.SystemWebEngine;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SystemWebEngine.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u0018R\u001a\u0010&\u001a\u00020!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R$\u0010.\u001a\u0004\u0018\u00010'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00106\u001a\u0004\u0018\u00010/8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010>\u001a\u0004\u0018\u0001078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010F\u001a\u0004\u0018\u00010?8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0016\u0010Q\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010OR\u0014\u0010U\u001a\u00020R8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006V"}, d2 = {"Lcom/mathsolvenow/web/engine/SystemWebEngine;", "Lcom/mathsolvenow/web/engine/WebEngine;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/mathsolvenow/web/engine/WebEngineSettings;", "settings", "", "configure", "(Lcom/mathsolvenow/web/engine/WebEngineSettings;)V", "", "url", "loadUrl", "(Ljava/lang/String;)V", "script", "Landroid/webkit/ValueCallback;", "callback", "evaluateJavascript", "(Ljava/lang/String;Landroid/webkit/ValueCallback;)V", "", "canGoBack", "()Z", "goBack", "()V", "onResume", "onPause", "stopLoading", "", TtmlNode.ATTR_TTS_COLOR, "setBackgroundColor", "(I)V", "destroy", "Landroid/webkit/WebView;", "a", "Landroid/webkit/WebView;", "getAndroidWebView", "()Landroid/webkit/WebView;", "androidWebView", "Lcom/mathsolvenow/web/engine/WebEngineClient;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/web/engine/WebEngineClient;", "getClient", "()Lcom/mathsolvenow/web/engine/WebEngineClient;", "setClient", "(Lcom/mathsolvenow/web/engine/WebEngineClient;)V", "client", "Lcom/mathsolvenow/web/engine/WebEngineChromeClient;", "c", "Lcom/mathsolvenow/web/engine/WebEngineChromeClient;", "getChromeClient", "()Lcom/mathsolvenow/web/engine/WebEngineChromeClient;", "setChromeClient", "(Lcom/mathsolvenow/web/engine/WebEngineChromeClient;)V", "chromeClient", "Lcom/mathsolvenow/web/engine/WebEngineDownloadListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/web/engine/WebEngineDownloadListener;", "getDownloadListener", "()Lcom/mathsolvenow/web/engine/WebEngineDownloadListener;", "setDownloadListener", "(Lcom/mathsolvenow/web/engine/WebEngineDownloadListener;)V", "downloadListener", "Lcom/mathsolvenow/web/engine/WebEngineObserver;", "e", "Lcom/mathsolvenow/web/engine/WebEngineObserver;", "getObserver", "()Lcom/mathsolvenow/web/engine/WebEngineObserver;", "setObserver", "(Lcom/mathsolvenow/web/engine/WebEngineObserver;)V", "observer", "f", "Z", "destroyed", "Landroid/view/View;", "getView", "()Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "getUrl", "()Ljava/lang/String;", "getTitle", CampaignEx.JSON_KEY_TITLE, "Lcom/mathsolvenow/web/engine/WebEngineCapabilities;", "getCapabilities", "()Lcom/mathsolvenow/web/engine/WebEngineCapabilities;", "capabilities", "web-engine_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSystemWebEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemWebEngine.kt\ncom/mathsolvenow/web/engine/SystemWebEngine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,170:1\n1#2:171\n*E\n"})
public final class SystemWebEngine implements WebEngine {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WebView androidWebView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public WebEngineClient client;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public WebEngineChromeClient chromeClient;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public WebEngineDownloadListener downloadListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public WebEngineObserver observer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean destroyed;

    public SystemWebEngine(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.androidWebView = new WebView(context);
    }

    public static final void b(SystemWebEngine systemWebEngine, String str, String str2, String str3, String str4, long j) {
        WebEngineDownloadListener downloadListener = systemWebEngine.getDownloadListener();
        if (downloadListener != null) {
            downloadListener.onDownloadStart(str, str2, str3, str4, j);
        }
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    public boolean canGoBack() {
        return getAndroidWebView().canGoBack();
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    @SuppressLint({"SetJavaScriptEnabled"})
    public void configure(@NotNull WebEngineSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        WebSettings settings2 = getAndroidWebView().getSettings();
        settings2.setJavaScriptEnabled(settings.getJavaScriptEnabled());
        settings2.setDomStorageEnabled(settings.getDomStorageEnabled());
        settings2.setCacheMode(settings.getCacheMode());
        settings2.setJavaScriptCanOpenWindowsAutomatically(false);
        settings2.setSupportMultipleWindows(false);
        settings2.setMediaPlaybackRequiresUserGesture(settings.getMediaRequiresGesture());
        settings2.setAllowFileAccess(false);
        settings2.setAllowContentAccess(false);
        settings2.setBlockNetworkLoads(settings.getBlockNetworkLoads());
        settings2.setMixedContentMode(1);
        settings2.setSafeBrowsingEnabled(true);
        Integer backgroundColor = settings.getBackgroundColor();
        if (backgroundColor != null) {
            getAndroidWebView().setBackgroundColor(backgroundColor.intValue());
        }
        WebView.setWebContentsDebuggingEnabled(settings.getDebuggingEnabled());
        getAndroidWebView().setWebViewClient(new WebViewClient() { // from class: com.mathsolvenow.web.engine.SystemWebEngine.configure.3
            @Override // android.webkit.WebViewClient
            public void doUpdateVisitedHistory(WebView view, String url, boolean isReload) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                WebEngineClient client = SystemWebEngine.this.getClient();
                if (client != null) {
                    client.doUpdateVisitedHistory(SystemWebEngine.this, url, isReload);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageCommitVisible(WebView view, String url) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                WebEngineClient client = SystemWebEngine.this.getClient();
                if (client != null) {
                    client.onPageCommitVisible(SystemWebEngine.this, url);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                WebEngineClient client = SystemWebEngine.this.getClient();
                if (client != null) {
                    client.onPageFinished(SystemWebEngine.this, url);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                WebEngineObserver observer = SystemWebEngine.this.getObserver();
                if (observer != null) {
                    observer.onStarted(SystemWebEngine.this);
                }
                WebEngineClient client = SystemWebEngine.this.getClient();
                if (client != null) {
                    client.onPageStarted(SystemWebEngine.this, url, favicon);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(error, "error");
                if (request.isForMainFrame()) {
                    WebEngineObserver observer = SystemWebEngine.this.getObserver();
                    if (observer != null) {
                        WebEngineObserver.DefaultImpls.onError$default(observer, SystemWebEngine.this, error.getErrorCode(), false, 4, null);
                    }
                    WebEngineClient client = SystemWebEngine.this.getClient();
                    if (client != null) {
                        WebEngineClient.DefaultImpls.onMainFrameError$default(client, SystemWebEngine.this, error.getErrorCode(), false, 4, null);
                    }
                }
                WebEngineClient client2 = SystemWebEngine.this.getClient();
                if (client2 != null) {
                    SystemWebEngine systemWebEngine = SystemWebEngine.this;
                    int errorCode = error.getErrorCode();
                    CharSequence description = error.getDescription();
                    Intrinsics.checkNotNullExpressionValue(description, "getDescription(...)");
                    client2.onReceivedError(systemWebEngine, request, errorCode, description);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse response) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                if (request.isForMainFrame()) {
                    WebEngineObserver observer = SystemWebEngine.this.getObserver();
                    if (observer != null) {
                        observer.onError(SystemWebEngine.this, response.getStatusCode(), true);
                    }
                    WebEngineClient client = SystemWebEngine.this.getClient();
                    if (client != null) {
                        client.onMainFrameError(SystemWebEngine.this, response.getStatusCode(), true);
                    }
                }
                super.onReceivedHttpError(view, request, response);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(error, "error");
                if (Intrinsics.areEqual(error.getUrl(), view.getUrl())) {
                    WebEngineObserver observer = SystemWebEngine.this.getObserver();
                    if (observer != null) {
                        WebEngineObserver.DefaultImpls.onError$default(observer, SystemWebEngine.this, -11, false, 4, null);
                    }
                    WebEngineClient client = SystemWebEngine.this.getClient();
                    if (client != null) {
                        WebEngineClient.DefaultImpls.onMainFrameError$default(client, SystemWebEngine.this, -11, false, 4, null);
                    }
                }
                super.onReceivedSslError(view, handler, error);
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                Object obj;
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                Intrinsics.checkNotNullParameter(detail, "detail");
                if (SystemWebEngine.this.destroyed) {
                    return true;
                }
                WebEngine webEngine = SystemWebEngine.this;
                try {
                    Result.Companion companion = Result.Companion;
                    WebEngineObserver observer = webEngine.getObserver();
                    boolean z = false;
                    if (observer != null && observer.onRendererGone(webEngine, detail.didCrash())) {
                        z = true;
                    }
                    obj = Result.constructor-impl(Boolean.valueOf(z));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Boolean bool = Boolean.FALSE;
                if (Result.isFailure-impl(obj)) {
                    obj = bool;
                }
                if (!((Boolean) obj).booleanValue()) {
                    try {
                        SystemWebEngine.this.destroy();
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion3 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th2));
                    }
                }
                return true;
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                Intrinsics.checkNotNullParameter(request, "request");
                WebEngineClient client = SystemWebEngine.this.getClient();
                if (client != null) {
                    return client.shouldInterceptRequest(SystemWebEngine.this, request);
                }
                return null;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                Intrinsics.checkNotNullParameter(request, "request");
                WebEngineClient client = SystemWebEngine.this.getClient();
                if (client != null) {
                    return client.shouldOverrideUrlLoading(SystemWebEngine.this, request);
                }
                return false;
            }
        });
        getAndroidWebView().setWebChromeClient(new WebChromeClient() { // from class: com.mathsolvenow.web.engine.SystemWebEngine.configure.4
            @Override // android.webkit.WebChromeClient
            public void onPermissionRequest(PermissionRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
                WebEngineChromeClient chromeClient = SystemWebEngine.this.getChromeClient();
                if (chromeClient == null) {
                    request.deny();
                } else {
                    chromeClient.onPermissionRequest(request);
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onPermissionRequestCanceled(PermissionRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
                WebEngineChromeClient chromeClient = SystemWebEngine.this.getChromeClient();
                if (chromeClient != null) {
                    chromeClient.onPermissionRequestCanceled(request);
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int newProgress) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                WebEngineChromeClient chromeClient = SystemWebEngine.this.getChromeClient();
                if (chromeClient != null) {
                    chromeClient.onProgressChanged(SystemWebEngine.this, newProgress);
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView view, String title) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                WebEngineChromeClient chromeClient = SystemWebEngine.this.getChromeClient();
                if (chromeClient != null) {
                    chromeClient.onReceivedTitle(SystemWebEngine.this, title);
                }
            }

            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> callback, WebChromeClient.FileChooserParams params) {
                Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(params, "params");
                WebEngineChromeClient chromeClient = SystemWebEngine.this.getChromeClient();
                if (chromeClient != null) {
                    return chromeClient.onShowFileChooser(SystemWebEngine.this, callback, params);
                }
                return false;
            }
        });
        getAndroidWebView().setDownloadListener(new DownloadListener() { // from class: i1.a
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                SystemWebEngine.b(this.a, str, str2, str3, str4, j);
            }
        });
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    public void destroy() {
        Unit unit;
        if (this.destroyed) {
            return;
        }
        this.destroyed = true;
        setObserver(null);
        setClient(null);
        setChromeClient(null);
        setDownloadListener(null);
        try {
            Result.Companion companion = Result.Companion;
            getAndroidWebView().getSettings().setJavaScriptEnabled(false);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            getAndroidWebView().stopLoading();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        try {
            ViewParent parent = getAndroidWebView().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(getAndroidWebView());
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th3));
        }
        try {
            getAndroidWebView().setWebChromeClient(null);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th4) {
            Result.Companion companion5 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th4));
        }
        try {
            getAndroidWebView().setDownloadListener(null);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th5) {
            Result.Companion companion6 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th5));
        }
        try {
            getAndroidWebView().destroy();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th6) {
            Result.Companion companion7 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th6));
        }
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    public void evaluateJavascript(@NotNull String script, @Nullable ValueCallback<String> callback) {
        Intrinsics.checkNotNullParameter(script, "script");
        getAndroidWebView().evaluateJavascript(script, callback);
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    @NotNull
    public WebView getAndroidWebView() {
        return this.androidWebView;
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    @NotNull
    public WebEngineCapabilities getCapabilities() {
        return new WebEngineCapabilities(WebViewFeature.isFeatureSupported("DOCUMENT_START_SCRIPT"), WebViewFeature.isFeatureSupported("WEB_MESSAGE_LISTENER"), WebViewFeature.isFeatureSupported("MULTI_PROFILE"));
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    @Nullable
    public WebEngineChromeClient getChromeClient() {
        return this.chromeClient;
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    @Nullable
    public WebEngineClient getClient() {
        return this.client;
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    @Nullable
    public WebEngineDownloadListener getDownloadListener() {
        return this.downloadListener;
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    @Nullable
    public WebEngineObserver getObserver() {
        return this.observer;
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    @Nullable
    public String getTitle() {
        return getAndroidWebView().getTitle();
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    @Nullable
    public String getUrl() {
        return getAndroidWebView().getUrl();
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    @NotNull
    public View getView() {
        return getAndroidWebView();
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    public void goBack() {
        getAndroidWebView().goBack();
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    public void loadUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        getAndroidWebView().loadUrl(url);
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    public void onPause() {
        getAndroidWebView().onPause();
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    public void onResume() {
        getAndroidWebView().onResume();
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    public void setBackgroundColor(int color) {
        getAndroidWebView().setBackgroundColor(color);
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    public void setChromeClient(@Nullable WebEngineChromeClient webEngineChromeClient) {
        this.chromeClient = webEngineChromeClient;
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    public void setClient(@Nullable WebEngineClient webEngineClient) {
        this.client = webEngineClient;
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    public void setDownloadListener(@Nullable WebEngineDownloadListener webEngineDownloadListener) {
        this.downloadListener = webEngineDownloadListener;
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    public void setObserver(@Nullable WebEngineObserver webEngineObserver) {
        this.observer = webEngineObserver;
    }

    @Override // com.mathsolvenow.web.engine.WebEngine
    public void stopLoading() {
        getAndroidWebView().stopLoading();
    }
}
