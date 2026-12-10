package com.mathsolvenow.panda.ui.appweb;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.webkit.JavaScriptReplyProxy;
import androidx.webkit.ScriptHandler;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebViewCompat;
import com.mathsolvenow.web.engine.WebEngine;
import com.mathsolvenow.web.engine.WebEngineChromeClient;
import com.mathsolvenow.web.engine.WebEngineClient;
import com.mathsolvenow.web.engine.WebEngineDownloadListener;
import com.mathsolvenow.web.page.WebPageContainer;
import com.mathsolvenow.web.page.WebPageExtension;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppHomePrefetcher.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007*\u0002\u0000\u0011\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/mathsolvenow/panda/ui/appweb/AppHomePrefetcher$prefetchProtocol$1", "Lcom/mathsolvenow/web/page/WebPageExtension;", "Lkotlin/Function0;", "", "ready", "", "mount", "(Lkotlin/jvm/functions/Function0;)Z", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "a", "Z", "closed", "Landroidx/webkit/ScriptHandler;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/webkit/ScriptHandler;", "script", "com/mathsolvenow/panda/ui/appweb/AppHomePrefetcher$prefetchProtocol$1$client$1", "c", "Lcom/mathsolvenow/panda/ui/appweb/AppHomePrefetcher$prefetchProtocol$1$client$1;", "getClient", "()Lcom/mathsolvenow/panda/ui/appweb/AppHomePrefetcher$prefetchProtocol$1$client$1;", "client", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppHomePrefetcher$prefetchProtocol$1 implements WebPageExtension {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean closed;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ScriptHandler script;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final AppHomePrefetcher$prefetchProtocol$1$client$1 client;
    public final /* synthetic */ AppHomePrefetcher.Scope d;
    public final /* synthetic */ WebEngine e;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.mathsolvenow.panda.ui.appweb.AppHomePrefetcher$prefetchProtocol$1$client$1] */
    public AppHomePrefetcher$prefetchProtocol$1(final AppHomePrefetcher.Scope scope, WebEngine webEngine) {
        this.d = scope;
        this.e = webEngine;
        this.client = new WebEngineClient() { // from class: com.mathsolvenow.panda.ui.appweb.AppHomePrefetcher$prefetchProtocol$1$client$1
            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void doUpdateVisitedHistory(WebEngine webEngine2, String str, boolean z) {
                WebEngineClient.DefaultImpls.doUpdateVisitedHistory(this, webEngine2, str, z);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onMainFrameError(WebEngine webEngine2, int i, boolean z) {
                WebEngineClient.DefaultImpls.onMainFrameError(this, webEngine2, i, z);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onPageCommitVisible(WebEngine webEngine2, String str) {
                WebEngineClient.DefaultImpls.onPageCommitVisible(this, webEngine2, str);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onPageFinished(WebEngine webEngine2, String str) {
                WebEngineClient.DefaultImpls.onPageFinished(this, webEngine2, str);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onPageStarted(WebEngine webEngine2, String str, Bitmap bitmap) {
                WebEngineClient.DefaultImpls.onPageStarted(this, webEngine2, str, bitmap);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onReceivedError(WebEngine webEngine2, WebResourceRequest webResourceRequest, int i, CharSequence charSequence) {
                WebEngineClient.DefaultImpls.onReceivedError(this, webEngine2, webResourceRequest, i, charSequence);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public WebResourceResponse shouldInterceptRequest(WebEngine webEngine2, WebResourceRequest webResourceRequest) {
                return WebEngineClient.DefaultImpls.shouldInterceptRequest(this, webEngine2, webResourceRequest);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public boolean shouldOverrideUrlLoading(WebEngine engine, WebResourceRequest request) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(request, "request");
                if (!request.isForMainFrame() || Intrinsics.areEqual(request.getUrl().toString(), scope.getEntryUrl())) {
                    return false;
                }
                AppHomePrefetcher.INSTANCE.cancel("navigation");
                return true;
            }
        };
    }

    public static final void b(AppHomePrefetcher$prefetchProtocol$1 appHomePrefetcher$prefetchProtocol$1, AppHomePrefetcher.Scope scope, WebView webView, WebMessageCompat webMessageCompat, Uri uri, boolean z, JavaScriptReplyProxy javaScriptReplyProxy) {
        Intrinsics.checkNotNullParameter(webView, "source");
        Intrinsics.checkNotNullParameter(webMessageCompat, "message");
        Intrinsics.checkNotNullParameter(uri, TtmlNode.ATTR_TTS_ORIGIN);
        Intrinsics.checkNotNullParameter(javaScriptReplyProxy, "<unused var>");
        if (appHomePrefetcher$prefetchProtocol$1.closed) {
            return;
        }
        AppHomePrefetcher appHomePrefetcher = AppHomePrefetcher.INSTANCE;
        if (appHomePrefetcher.o() == webView && z && Intrinsics.areEqual(uri.toString(), scope.getOrigin()) && webMessageCompat.getType() == 0) {
            appHomePrefetcher.s(scope, webMessageCompat.getData());
        }
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public void close() {
        this.closed = true;
        ScriptHandler scriptHandler = this.script;
        if (scriptHandler != null) {
            scriptHandler.remove();
        }
        this.script = null;
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    /* JADX INFO: renamed from: getChromeClient */
    public WebEngineChromeClient getChrome() {
        return WebPageExtension.DefaultImpls.getChromeClient(this);
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public WebEngineDownloadListener getDownloadListener() {
        return WebPageExtension.DefaultImpls.getDownloadListener(this);
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public void injectDocumentScript(String str) {
        WebPageExtension.DefaultImpls.injectDocumentScript(this, str);
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public boolean mount(Function0<Unit> ready) {
        Intrinsics.checkNotNullParameter(ready, "ready");
        WebView androidWebView = this.e.getAndroidWebView();
        if (androidWebView == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Set of = SetsKt.setOf(this.d.getOrigin());
        final AppHomePrefetcher.Scope scope = this.d;
        WebViewCompat.addWebMessageListener(androidWebView, "AppHomePrefetch", of, new WebViewCompat.WebMessageListener() { // from class: com.mathsolvenow.panda.ui.appweb.k
            public final void onPostMessage(WebView webView, WebMessageCompat webMessageCompat, Uri uri, boolean z, JavaScriptReplyProxy javaScriptReplyProxy) {
                AppHomePrefetcher$prefetchProtocol$1.b(this.a, scope, webView, webMessageCompat, uri, z, javaScriptReplyProxy);
            }
        });
        this.script = WebViewCompat.addDocumentStartJavaScript(androidWebView, AppHomePrefetcher.INSTANCE.documentStartScript$Solvely_v3_0_6_11_27_00_41_release(this.d), SetsKt.setOf(this.d.getOrigin()));
        WebPageContainer webPageContainer = AppHomePrefetcher.container;
        if (webPageContainer != null) {
            WebPageContainer.load$default(webPageContainer, this.d.getEntryUrl(), null, 2, null);
        }
        ready.invoke();
        return true;
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public void onBrowserNavigation(String str) {
        WebPageExtension.DefaultImpls.onBrowserNavigation(this, str);
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public void onDocumentChanged() {
        WebPageExtension.DefaultImpls.onDocumentChanged(this);
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public AppHomePrefetcher$prefetchProtocol$1$client$1 getClient() {
        return this.client;
    }
}
