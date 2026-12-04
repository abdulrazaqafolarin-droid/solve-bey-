package com.mathsolvenow.panda.ui.appweb;

import ai.solvely.bugtags.Bugtags;
import android.os.SystemClock;
import android.webkit.WebView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.mathsolvenow.panda.app.web.AppBusinessHttpBridge;
import com.mathsolvenow.panda.ui.appweb.AppWebFragment.AppWebChromeClient;
import com.mathsolvenow.web.engine.WebEngine;
import com.mathsolvenow.web.engine.WebEngineDownloadListener;
import com.mathsolvenow.web.page.MessageBridgeMounter;
import com.mathsolvenow.web.page.RemotePageProtocol;
import com.mathsolvenow.web.page.WebPageExtension;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AppWebFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000?\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\tR\u001e\u0010\u0016\u001a\u00060\u0010R\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u001c\u001a\u00060\u0017R\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\"\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"com/mathsolvenow/panda/ui/appweb/AppWebFragment$remoteProtocol$1", "Lcom/mathsolvenow/web/page/WebPageExtension;", "Lkotlin/Function0;", "", "ready", "", "mount", "(Lkotlin/jvm/functions/Function0;)Z", "onDocumentChanged", "()V", "", "url", "injectDocumentScript", "(Ljava/lang/String;)V", "onBrowserNavigation", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$AppWebClient;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment;", "a", "Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$AppWebClient;", "getClient", "()Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$AppWebClient;", "client", "Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$AppWebChromeClient;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$AppWebChromeClient;", "getChromeClient", "()Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment$AppWebChromeClient;", "chromeClient", "Lcom/mathsolvenow/web/engine/WebEngineDownloadListener;", "c", "Lcom/mathsolvenow/web/engine/WebEngineDownloadListener;", "getDownloadListener", "()Lcom/mathsolvenow/web/engine/WebEngineDownloadListener;", "downloadListener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppWebFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebFragment.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebFragment$remoteProtocol$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1302:1\n1#2:1303\n*E\n"})
public final class AppWebFragment$remoteProtocol$1 implements WebPageExtension {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AppWebFragment.AppWebClient client;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final AppWebFragment.AppWebChromeClient chromeClient;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final WebEngineDownloadListener downloadListener;
    public final /* synthetic */ AppWebFragment d;
    public final /* synthetic */ RemotePageProtocol e;
    public final /* synthetic */ WebEngine f;
    public final /* synthetic */ MessageBridgeMounter g;

    public AppWebFragment$remoteProtocol$1(final AppWebFragment appWebFragment, RemotePageProtocol remotePageProtocol, WebEngine webEngine, MessageBridgeMounter messageBridgeMounter) {
        this.d = appWebFragment;
        this.e = remotePageProtocol;
        this.f = webEngine;
        this.g = messageBridgeMounter;
        this.client = new AppWebFragment.AppWebClient(appWebFragment, remotePageProtocol);
        this.chromeClient = appWebFragment.new AppWebChromeClient();
        this.downloadListener = new WebEngineDownloadListener() { // from class: com.mathsolvenow.panda.ui.appweb.l1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.mathsolvenow.web.engine.WebEngineDownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) throws NoWhenBranchMatchedException {
                AppWebFragment$remoteProtocol$1.d(appWebFragment, str, str2, str3, str4, j);
            }
        };
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void d(AppWebFragment appWebFragment, String str, String str2, String str3, String str4, long j) throws NoWhenBranchMatchedException {
        appWebFragment.e0(appWebFragment.b0().onUserLinkRequest(AppWebNavigation.INSTANCE.forDownload(str), appWebFragment.n0(), SystemClock.uptimeMillis()));
    }

    public static final boolean e(AppWebFragment appWebFragment, WebEngine webEngine) {
        return appWebFragment.d0() == webEngine && appWebFragment.binding != null && !appWebFragment.mainFrameFailed && appWebFragment.b0().isSessionValid();
    }

    public static final boolean f(AppWebFragment appWebFragment, String str) {
        return AppWebUrls.INSTANCE.isSameOrigin(str, appWebFragment.b0().getH5Origin());
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public void close() {
        Unit unit;
        AppWebFragment appWebFragment = this.d;
        try {
            Result.Companion companion = Result.Companion;
            AppBusinessHttpBridge appBusinessHttpBridge = appWebFragment.businessHttp;
            if (appBusinessHttpBridge != null) {
                appBusinessHttpBridge.dispose();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.d.businessHttp = null;
        this.d.bridgeInstalled = false;
        try {
            this.e.dispose();
        } finally {
            if (this.d.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String == this.e) {
                this.d.com.mathsolvenow.panda.ui.appweb.AppWebPayload.PRESENTATION_PAGE java.lang.String = null;
            }
        }
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public WebEngineDownloadListener getDownloadListener() {
        return this.downloadListener;
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public void injectDocumentScript(String url) {
        this.g.injectDocumentScript(url);
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public boolean mount(Function0<Unit> ready) {
        WebView androidWebView;
        Intrinsics.checkNotNullParameter(ready, "ready");
        this.d.mainFrameFailed = false;
        WebView androidWebView2 = this.f.getAndroidWebView();
        if (androidWebView2 != null) {
            Bugtags.attachWebView(androidWebView2, SetsKt.setOf(this.d.b0().getH5Origin()));
        }
        this.d.bridgeInstalled = this.g.mount();
        if (this.d.b0().getDestination().getSupportsNativePayment() && !this.d.bridgeInstalled) {
            return false;
        }
        if (this.d.bridgeInstalled && (androidWebView = this.f.getAndroidWebView()) != null) {
            final AppWebFragment appWebFragment = this.d;
            final WebEngine webEngine = this.f;
            String h5Origin = appWebFragment.b0().getH5Origin();
            String sessionUid = appWebFragment.b0().getSessionUid();
            LifecycleOwner viewLifecycleOwner = appWebFragment.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            AppBusinessHttpBridge appBusinessHttpBridge = new AppBusinessHttpBridge(androidWebView, h5Origin, sessionUid, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.j1
                public final Object invoke() {
                    return Boolean.valueOf(AppWebFragment$remoteProtocol$1.e(appWebFragment, webEngine));
                }
            }, new Function1() { // from class: com.mathsolvenow.panda.ui.appweb.k1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(AppWebFragment$remoteProtocol$1.f(appWebFragment, (String) obj));
                }
            }, null, null, PsExtractor.AUDIO_STREAM, null);
            appBusinessHttpBridge.mount();
            appWebFragment.businessHttp = appBusinessHttpBridge;
        }
        AppWebFragment appWebFragment2 = this.d;
        appWebFragment2.p0(appWebFragment2.b0().startUrl());
        ready.invoke();
        return true;
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public void onBrowserNavigation(String url) {
        this.d.mainFrameFailed = false;
        RemotePageProtocol remotePageProtocol = this.e;
        AppWebFragment appWebFragment = this.d;
        if (url == null) {
            url = "";
        }
        remotePageProtocol.configureDocument(appWebFragment.V(url));
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public void onDocumentChanged() {
        this.d.l0();
        this.e.beginDocument();
        this.d.b0().onDocumentNavigation();
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public AppWebFragment.AppWebChromeClient getChromeClient() {
        return this.chromeClient;
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public AppWebFragment.AppWebClient getClient() {
        return this.client;
    }
}
