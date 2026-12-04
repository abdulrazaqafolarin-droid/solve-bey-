package com.mathsolvenow.web.engine;

import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebEngine.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010,\u001a\u00020-2\b\b\u0002\u0010.\u001a\u00020/H&J\u0010\u00100\u001a\u00020-2\u0006\u0010\n\u001a\u00020\u000bH&J\"\u00101\u001a\u00020-2\u0006\u00102\u001a\u00020\u000b2\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u000104H&J\b\u00105\u001a\u000206H&J\b\u00107\u001a\u00020-H&J\b\u00108\u001a\u00020-H&J\b\u00109\u001a\u00020-H&J\b\u0010:\u001a\u00020-H&J\u0010\u0010;\u001a\u00020-2\u0006\u0010<\u001a\u00020=H&J\b\u0010>\u001a\u00020-H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u0015X¦\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u001bX¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u0004\u0018\u00010!X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u0004\u0018\u00010'X¦\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006?"}, d2 = {"Lcom/mathsolvenow/web/engine/WebEngine;", "", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/view/View;", "getView", "()Landroid/view/View;", "androidWebView", "Landroid/webkit/WebView;", "getAndroidWebView", "()Landroid/webkit/WebView;", "url", "", "getUrl", "()Ljava/lang/String;", CampaignEx.JSON_KEY_TITLE, "getTitle", "capabilities", "Lcom/mathsolvenow/web/engine/WebEngineCapabilities;", "getCapabilities", "()Lcom/mathsolvenow/web/engine/WebEngineCapabilities;", "client", "Lcom/mathsolvenow/web/engine/WebEngineClient;", "getClient", "()Lcom/mathsolvenow/web/engine/WebEngineClient;", "setClient", "(Lcom/mathsolvenow/web/engine/WebEngineClient;)V", "chromeClient", "Lcom/mathsolvenow/web/engine/WebEngineChromeClient;", "getChromeClient", "()Lcom/mathsolvenow/web/engine/WebEngineChromeClient;", "setChromeClient", "(Lcom/mathsolvenow/web/engine/WebEngineChromeClient;)V", "downloadListener", "Lcom/mathsolvenow/web/engine/WebEngineDownloadListener;", "getDownloadListener", "()Lcom/mathsolvenow/web/engine/WebEngineDownloadListener;", "setDownloadListener", "(Lcom/mathsolvenow/web/engine/WebEngineDownloadListener;)V", "observer", "Lcom/mathsolvenow/web/engine/WebEngineObserver;", "getObserver", "()Lcom/mathsolvenow/web/engine/WebEngineObserver;", "setObserver", "(Lcom/mathsolvenow/web/engine/WebEngineObserver;)V", "configure", "", "settings", "Lcom/mathsolvenow/web/engine/WebEngineSettings;", "loadUrl", "evaluateJavascript", "script", "callback", "Landroid/webkit/ValueCallback;", "canGoBack", "", "goBack", "onResume", "onPause", "stopLoading", "setBackgroundColor", TtmlNode.ATTR_TTS_COLOR, "", "destroy", "web-engine_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WebEngine {

    /* JADX INFO: compiled from: WebEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void configure$default(WebEngine webEngine, WebEngineSettings webEngineSettings, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: configure");
            }
            if ((i & 1) != 0) {
                webEngineSettings = new WebEngineSettings(false, false, false, false, 0, false, null, 127, null);
            }
            webEngine.configure(webEngineSettings);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void evaluateJavascript$default(WebEngine webEngine, String str, ValueCallback valueCallback, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: evaluateJavascript");
            }
            if ((i & 2) != 0) {
                valueCallback = null;
            }
            webEngine.evaluateJavascript(str, valueCallback);
        }
    }

    boolean canGoBack();

    void configure(@NotNull WebEngineSettings settings);

    void destroy();

    void evaluateJavascript(@NotNull String script, @Nullable ValueCallback<String> callback);

    @Nullable
    WebView getAndroidWebView();

    @NotNull
    WebEngineCapabilities getCapabilities();

    @Nullable
    WebEngineChromeClient getChromeClient();

    @Nullable
    WebEngineClient getClient();

    @Nullable
    WebEngineDownloadListener getDownloadListener();

    @Nullable
    WebEngineObserver getObserver();

    @Nullable
    String getTitle();

    @Nullable
    String getUrl();

    @NotNull
    View getView();

    void goBack();

    void loadUrl(@NotNull String url);

    void onPause();

    void onResume();

    void setBackgroundColor(int color);

    void setChromeClient(@Nullable WebEngineChromeClient webEngineChromeClient);

    void setClient(@Nullable WebEngineClient webEngineClient);

    void setDownloadListener(@Nullable WebEngineDownloadListener webEngineDownloadListener);

    void setObserver(@Nullable WebEngineObserver webEngineObserver);

    void stopLoading();
}
