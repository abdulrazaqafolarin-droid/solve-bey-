package com.mathsolvenow.panda.app.web;

import ai.solvely.bugtags.Bugtags;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.webkit.JavaScriptReplyProxy;
import androidx.webkit.ScriptHandler;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebViewAssetLoader;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.mathsolvenow.web.engine.WebEngine;
import com.mathsolvenow.web.engine.WebEngineChromeClient;
import com.mathsolvenow.web.engine.WebEngineClient;
import com.mathsolvenow.web.engine.WebEngineDownloadListener;
import com.mathsolvenow.web.enhance.business.BusinessHttpResponse;
import com.mathsolvenow.web.page.WebPageExtension;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PackagedH5Page.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0085\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\t0\u000b\u0012\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\t0\u000b\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000b\u0012&\b\u0002\u0010\u0018\u001a \b\u0001\u0012\u0004\u0012\u00020\u0014\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0013\u0012*\b\u0002\u0010\u001b\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0019\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\b\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\b\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\b¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0011H\u0002¢\u0006\u0004\b%\u0010&J=\u0010)\u001a\u00020\u001a2 \u0010'\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u001a0\u000b0\u000e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001a0\b¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\u00020\t2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001a0\bH\u0016¢\u0006\u0004\b,\u0010-J\u001d\u00100\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0004¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u001aH\u0016¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\u001a2\b\u0010.\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u001a¢\u0006\u0004\b6\u00103J\u0015\u00107\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0004¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u001aH\u0016¢\u0006\u0004\b9\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\"\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010CR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\"\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010CR2\u0010\u0018\u001a \b\u0001\u0012\u0004\u0012\u00020\u0014\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR6\u0010\u001b\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010AR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010AR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010AR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR$\u0010X\u001a\u00020\t2\u0006\u0010S\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0016\u0010Z\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010UR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010=R\u0014\u0010f\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010eR0\u0010'\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u001a0\u000b0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010FR\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001a0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010AR$\u0010n\u001a\u0004\u0018\u00010g8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR(\u0010s\u001a\u0004\u0018\u00010o2\b\u0010S\u001a\u0004\u0018\u00010o8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b0\u0010p\u001a\u0004\bq\u0010rR\u0016\u0010u\u001a\u0004\u0018\u00010g8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bt\u0010k¨\u0006v"}, d2 = {"Lcom/mathsolvenow/panda/app/web/PackagedProtocol;", "Lcom/mathsolvenow/web/page/WebPageExtension;", "Lcom/mathsolvenow/web/engine/WebEngine;", "engine", "", "uid", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Lkotlin/Function0;", "", "current", "Lkotlin/Function1;", "trustedPage", "allowedAsset", "", "headers", "Landroid/webkit/WebResourceRequest;", "Landroid/webkit/WebResourceResponse;", "localResource", "Lkotlin/Function2;", "Lokhttp3/Request;", "Lkotlin/coroutines/Continuation;", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;", "", "httpBefore", "Lkotlin/Function3;", "", "httpAfter", "onLoaded", "onInvalid", "onDocumentInvalidated", "<init>", "(Lcom/mathsolvenow/web/engine/WebEngine;Ljava/lang/String;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "top", "C", "(I)V", "u", "()Landroid/webkit/WebResourceResponse;", "listeners", "onReady", "t", "(Ljava/util/Map;Lkotlin/jvm/functions/Function0;)V", "ready", "mount", "(Lkotlin/jvm/functions/Function0;)Z", "url", "bootstrap", "x", "(Ljava/lang/String;Ljava/lang/String;)V", "onDocumentChanged", "()V", "onBrowserNavigation", "(Ljava/lang/String;)V", "s", "A", "(Ljava/lang/String;)Ljava/lang/String;", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "a", "Lcom/mathsolvenow/web/engine/WebEngine;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "Landroidx/lifecycle/LifecycleOwner;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function0;", "e", "Lkotlin/jvm/functions/Function1;", "f", "g", "Ljava/util/Map;", "h", "i", "Lkotlin/jvm/functions/Function2;", "j", "Lkotlin/jvm/functions/Function3;", CampaignEx.JSON_KEY_AD_K, "l", "m", "Landroid/webkit/WebView;", "n", "Landroid/webkit/WebView;", "web", "value", "o", "Z", "v", "()Z", "loaded", TtmlNode.TAG_P, "disposed", "Lcom/mathsolvenow/panda/app/web/PackagedH5Insets;", CampaignEx.JSON_KEY_AD_Q, "Lcom/mathsolvenow/panda/app/web/PackagedH5Insets;", "insets", "Landroidx/webkit/ScriptHandler;", CampaignEx.JSON_KEY_AD_R, "Landroidx/webkit/ScriptHandler;", "script", "fallbackBootstrap", "Lcom/mathsolvenow/panda/app/web/AppBusinessHttpBridge;", "Lcom/mathsolvenow/panda/app/web/AppBusinessHttpBridge;", "http", "Lcom/mathsolvenow/web/engine/WebEngineChromeClient;", "w", "Lcom/mathsolvenow/web/engine/WebEngineChromeClient;", "getChrome", "()Lcom/mathsolvenow/web/engine/WebEngineChromeClient;", "B", "(Lcom/mathsolvenow/web/engine/WebEngineChromeClient;)V", "chrome", "Lcom/mathsolvenow/web/engine/WebEngineClient;", "Lcom/mathsolvenow/web/engine/WebEngineClient;", "getClient", "()Lcom/mathsolvenow/web/engine/WebEngineClient;", "client", "getChromeClient", "chromeClient", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPackagedH5Page.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PackagedH5Page.kt\ncom/mathsolvenow/panda/app/web/PackagedProtocol\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,252:1\n216#2,2:253\n1#3:255\n*S KotlinDebug\n*F\n+ 1 PackagedH5Page.kt\ncom/mathsolvenow/panda/app/web/PackagedProtocol\n*L\n105#1:253,2\n*E\n"})
final class PackagedProtocol implements WebPageExtension {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WebEngine engine;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String uid;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final LifecycleOwner owner;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> current;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Boolean> trustedPage;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Boolean> allowedAsset;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> headers;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function1<WebResourceRequest, WebResourceResponse> localResource;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function2<Request, Continuation<? super BusinessHttpResponse>, Object> httpBefore;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function3<Request, BusinessHttpResponse, Continuation<? super Unit>, Object> httpAfter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onLoaded;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onInvalid;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onDocumentInvalidated;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final WebView web;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public boolean loaded;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public boolean disposed;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final PackagedH5Insets insets;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    public ScriptHandler script;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    public volatile String fallbackBootstrap;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final AppBusinessHttpBridge http;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public Map<String, ? extends Function1<? super String, Unit>> listeners;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> onReady;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @Nullable
    public WebEngineChromeClient chrome;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @Nullable
    public WebEngineClient client;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.web.PackagedProtocol$1, reason: invalid class name */
    /* JADX INFO: compiled from: PackagedH5Page.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    final class AnonymousClass1 implements Function1 {
        public static final AnonymousClass1 a = new AnonymousClass1();

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(WebResourceRequest webResourceRequest) {
            Intrinsics.checkNotNullParameter(webResourceRequest, "it");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.web.PackagedProtocol$2, reason: invalid class name */
    /* JADX INFO: compiled from: PackagedH5Page.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lokhttp3/Request;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.web.PackagedProtocol$2", f = "PackagedH5Page.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass2 extends SuspendLambda implements Function2<Request, Continuation, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Request request, Continuation continuation) {
            return create(request, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.web.PackagedProtocol$3, reason: invalid class name */
    /* JADX INFO: compiled from: PackagedH5Page.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "<unused var>", "Lokhttp3/Request;", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.web.PackagedProtocol$3", f = "PackagedH5Page.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass3 extends SuspendLambda implements Function3<Request, BusinessHttpResponse, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Request request, BusinessHttpResponse businessHttpResponse, Continuation<? super Unit> continuation) {
            return new AnonymousClass3(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PackagedProtocol(@NotNull WebEngine webEngine, @NotNull String str, @NotNull LifecycleOwner lifecycleOwner, @NotNull Function0<Boolean> function0, @NotNull Function1<? super String, Boolean> function1, @NotNull Function1<? super String, Boolean> function2, @NotNull Map<String, String> map, @NotNull Function1<? super WebResourceRequest, ? extends WebResourceResponse> function3, @NotNull Function2<? super Request, ? super Continuation<? super BusinessHttpResponse>, ? extends Object> function4, @NotNull Function3<? super Request, ? super BusinessHttpResponse, ? super Continuation<? super Unit>, ? extends Object> function5, @NotNull Function0<Unit> function6, @NotNull Function0<Unit> function7, @NotNull Function0<Unit> function8) {
        Intrinsics.checkNotNullParameter(webEngine, "engine");
        Intrinsics.checkNotNullParameter(str, "uid");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        Intrinsics.checkNotNullParameter(function0, "current");
        Intrinsics.checkNotNullParameter(function1, "trustedPage");
        Intrinsics.checkNotNullParameter(function2, "allowedAsset");
        Intrinsics.checkNotNullParameter(map, "headers");
        Intrinsics.checkNotNullParameter(function3, "localResource");
        Intrinsics.checkNotNullParameter(function4, "httpBefore");
        Intrinsics.checkNotNullParameter(function5, "httpAfter");
        Intrinsics.checkNotNullParameter(function6, "onLoaded");
        Intrinsics.checkNotNullParameter(function7, "onInvalid");
        Intrinsics.checkNotNullParameter(function8, "onDocumentInvalidated");
        this.engine = webEngine;
        this.uid = str;
        this.owner = lifecycleOwner;
        this.current = function0;
        this.trustedPage = function1;
        this.allowedAsset = function2;
        this.headers = map;
        this.localResource = function3;
        this.httpBefore = function4;
        this.httpAfter = function5;
        this.onLoaded = function6;
        this.onInvalid = function7;
        this.onDocumentInvalidated = function8;
        WebView androidWebView = webEngine.getAndroidWebView();
        if (androidWebView == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.web = androidWebView;
        this.insets = new PackagedH5Insets(androidWebView, new PackagedProtocol$insets$1(this));
        this.http = new AppBusinessHttpBridge(androidWebView, LocalH5Assets.INSTANCE.getORIGIN(), str, LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), new Function0() { // from class: com.mathsolvenow.panda.app.web.r
            public final Object invoke() {
                return Boolean.valueOf(PackagedProtocol.w(this.a));
            }
        }, function1, new PackagedProtocol$http$2(this, null), new PackagedProtocol$http$3(this, null));
        this.listeners = MapsKt.emptyMap();
        this.onReady = new Function0() { // from class: com.mathsolvenow.panda.app.web.s
            public final Object invoke() {
                return PackagedProtocol.z();
            }
        };
    }

    public static final boolean w(PackagedProtocol packagedProtocol) {
        return !packagedProtocol.disposed && ((Boolean) packagedProtocol.current.invoke()).booleanValue();
    }

    public static final void y(PackagedProtocol packagedProtocol, Function1 function1, WebView webView, WebMessageCompat webMessageCompat, Uri uri, boolean z, JavaScriptReplyProxy javaScriptReplyProxy) {
        Intrinsics.checkNotNullParameter(webView, "source");
        Intrinsics.checkNotNullParameter(webMessageCompat, "message");
        Intrinsics.checkNotNullParameter(uri, TtmlNode.ATTR_TTS_ORIGIN);
        Intrinsics.checkNotNullParameter(javaScriptReplyProxy, "<unused var>");
        if (!packagedProtocol.disposed && webView == packagedProtocol.web && z && webMessageCompat.getType() == 0 && Intrinsics.areEqual(uri.toString(), LocalH5Assets.INSTANCE.getORIGIN()) && ((Boolean) packagedProtocol.trustedPage.invoke(packagedProtocol.web.getUrl())).booleanValue() && ((Boolean) packagedProtocol.current.invoke()).booleanValue()) {
            function1.invoke(webMessageCompat.getData());
        }
    }

    public static final Unit z() {
        return Unit.INSTANCE;
    }

    @NotNull
    public final String A(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.insets.pageUrl(url);
    }

    public final void B(@Nullable WebEngineChromeClient webEngineChromeClient) {
        this.chrome = webEngineChromeClient;
    }

    public final void C(int top) {
        if (this.loaded && !this.disposed && ((Boolean) this.current.invoke()).booleanValue() && ((Boolean) this.trustedPage.invoke(this.web.getUrl())).booleanValue()) {
            this.web.evaluateJavascript("window.dispatchEvent(new CustomEvent('solvely:safe-area-changed',{detail:{top:" + top + "}}));", null);
        }
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public void close() {
        Unit unit;
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        try {
            Result.Companion companion = Result.Companion;
            this.onDocumentInvalidated.invoke();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            this.insets.dispose();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        try {
            this.http.dispose();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th3));
        }
        try {
            ScriptHandler scriptHandler = this.script;
            if (scriptHandler != null) {
                scriptHandler.remove();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th4) {
            Result.Companion companion5 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th4));
        }
        this.script = null;
        this.fallbackBootstrap = null;
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    @Nullable
    /* JADX INFO: renamed from: getChromeClient, reason: from getter */
    public WebEngineChromeClient getChrome() {
        return this.chrome;
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    @Nullable
    public WebEngineClient getClient() {
        return this.client;
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    @Nullable
    public WebEngineDownloadListener getDownloadListener() {
        return WebPageExtension.DefaultImpls.getDownloadListener(this);
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public void injectDocumentScript(@Nullable String str) {
        WebPageExtension.DefaultImpls.injectDocumentScript(this, str);
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public boolean mount(@NotNull Function0<Unit> ready) {
        Intrinsics.checkNotNullParameter(ready, "ready");
        this.insets.attach();
        this.http.mount();
        WebView webView = this.web;
        LocalH5Assets localH5Assets = LocalH5Assets.INSTANCE;
        Bugtags.attachWebView(webView, SetsKt.setOf(localH5Assets.getORIGIN()));
        Context context = this.web.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final WebViewAssetLoader webViewAssetLoaderCreateAssetLoader = localH5Assets.createAssetLoader(context);
        this.client = new WebEngineClient() { // from class: com.mathsolvenow.panda.app.web.PackagedProtocol.mount.1
            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void doUpdateVisitedHistory(WebEngine webEngine, String str, boolean z) {
                WebEngineClient.DefaultImpls.doUpdateVisitedHistory(this, webEngine, str, z);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onMainFrameError(WebEngine webEngine, int i, boolean z) {
                WebEngineClient.DefaultImpls.onMainFrameError(this, webEngine, i, z);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onPageCommitVisible(WebEngine webEngine, String str) {
                WebEngineClient.DefaultImpls.onPageCommitVisible(this, webEngine, str);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onPageFinished(WebEngine engine, String url) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                if (PackagedProtocol.this.disposed || PackagedProtocol.this.getLoaded() || !((Boolean) PackagedProtocol.this.trustedPage.invoke(url)).booleanValue() || !((Boolean) PackagedProtocol.this.current.invoke()).booleanValue()) {
                    return;
                }
                PackagedProtocol.this.loaded = true;
                if (!Intrinsics.areEqual(Uri.parse(url).getQueryParameter("safeAreaTop"), String.valueOf(PackagedProtocol.this.insets.topInset()))) {
                    PackagedProtocol packagedProtocol = PackagedProtocol.this;
                    packagedProtocol.C(packagedProtocol.insets.topInset());
                }
                PackagedProtocol.this.onLoaded.invoke();
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onPageStarted(WebEngine engine, String url, Bitmap favicon) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                if (PackagedProtocol.this.disposed || ((Boolean) PackagedProtocol.this.trustedPage.invoke(url)).booleanValue()) {
                    return;
                }
                engine.stopLoading();
                PackagedProtocol.this.onInvalid.invoke();
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public void onReceivedError(WebEngine webEngine, WebResourceRequest webResourceRequest, int i, CharSequence charSequence) {
                WebEngineClient.DefaultImpls.onReceivedError(this, webEngine, webResourceRequest, i, charSequence);
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public WebResourceResponse shouldInterceptRequest(WebEngine engine, WebResourceRequest request) {
                WebResourceResponse webResourceResponseShouldInterceptRequest;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(request, "request");
                if (!Intrinsics.areEqual(request.getUrl().getHost(), "appassets.androidplatform.net")) {
                    return null;
                }
                if (PackagedProtocol.this.disposed || !((Boolean) PackagedProtocol.this.current.invoke()).booleanValue()) {
                    return PackagedProtocol.this.u();
                }
                WebResourceResponse webResourceResponse = (WebResourceResponse) PackagedProtocol.this.localResource.invoke(request);
                if (webResourceResponse != null) {
                    return webResourceResponse;
                }
                if (((Boolean) PackagedProtocol.this.allowedAsset.invoke(request.getUrl().getPath())).booleanValue() && (webResourceResponseShouldInterceptRequest = webViewAssetLoaderCreateAssetLoader.shouldInterceptRequest(request.getUrl())) != null) {
                    if (((Boolean) PackagedProtocol.this.trustedPage.invoke(request.getUrl().toString())).booleanValue()) {
                        String str = PackagedProtocol.this.fallbackBootstrap;
                        if (str != null) {
                            InputStream data = webResourceResponseShouldInterceptRequest.getData();
                            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                            Charset charset = Charsets.UTF_8;
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(data, charset), 8192);
                            try {
                                String text = TextStreamsKt.readText(bufferedReader);
                                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                                byte[] bytes = PackagedH5Bootstrap.INSTANCE.document(text, str).getBytes(charset);
                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                webResourceResponseShouldInterceptRequest.setData(new ByteArrayInputStream(bytes));
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(bufferedReader, th);
                                    throw th2;
                                }
                            }
                        }
                        webResourceResponseShouldInterceptRequest.setResponseHeaders(PackagedProtocol.this.headers);
                    }
                    return webResourceResponseShouldInterceptRequest;
                }
                return PackagedProtocol.this.u();
            }

            @Override // com.mathsolvenow.web.engine.WebEngineClient
            public boolean shouldOverrideUrlLoading(WebEngine engine, WebResourceRequest request) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(request, "request");
                return (request.isForMainFrame() && ((Boolean) PackagedProtocol.this.trustedPage.invoke(request.getUrl().toString())).booleanValue()) ? false : true;
            }
        };
        for (Map.Entry<String, ? extends Function1<? super String, Unit>> entry : this.listeners.entrySet()) {
            String key = entry.getKey();
            final Function1<? super String, Unit> value = entry.getValue();
            WebViewCompat.addWebMessageListener(this.web, key, SetsKt.setOf(LocalH5Assets.INSTANCE.getORIGIN()), new WebViewCompat.WebMessageListener() { // from class: com.mathsolvenow.panda.app.web.q
                public final void onPostMessage(WebView webView2, WebMessageCompat webMessageCompat, Uri uri, boolean z, JavaScriptReplyProxy javaScriptReplyProxy) {
                    PackagedProtocol.y(this.a, value, webView2, webMessageCompat, uri, z, javaScriptReplyProxy);
                }
            });
        }
        this.onReady.invoke();
        ready.invoke();
        return true;
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public void onBrowserNavigation(@Nullable String url) {
        this.engine.stopLoading();
        this.onInvalid.invoke();
    }

    @Override // com.mathsolvenow.web.page.WebPageExtension
    public void onDocumentChanged() {
        this.loaded = false;
        this.http.reset();
    }

    public final void s() {
        this.loaded = false;
        this.http.reset();
    }

    public final void t(@NotNull Map<String, ? extends Function1<? super String, Unit>> listeners, @NotNull Function0<Unit> onReady) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        this.listeners = listeners;
        this.onReady = onReady;
    }

    public final WebResourceResponse u() {
        return new WebResourceResponse("text/plain", C.UTF8_NAME, 403, "Forbidden", MapsKt.emptyMap(), new ByteArrayInputStream(new byte[0]));
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getLoaded() {
        return this.loaded;
    }

    public final void x(@NotNull String url, @NotNull String bootstrap) {
        Object obj;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bootstrap, "bootstrap");
        if (this.disposed || !((Boolean) this.current.invoke()).booleanValue() || !((Boolean) this.trustedPage.invoke(url)).booleanValue()) {
            throw new IllegalStateException("Check failed.");
        }
        this.loaded = false;
        ScriptHandler scriptHandler = this.script;
        if (scriptHandler != null) {
            scriptHandler.remove();
        }
        this.script = null;
        String str = bootstrap + "\n" + this.http.documentScript();
        this.fallbackBootstrap = str;
        if (WebViewFeature.isFeatureSupported("DOCUMENT_START_SCRIPT")) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(WebViewCompat.addDocumentStartJavaScript(this.web, str, SetsKt.setOf(LocalH5Assets.INSTANCE.getORIGIN())));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            ScriptHandler scriptHandler2 = (ScriptHandler) obj;
            this.script = scriptHandler2;
            if (scriptHandler2 != null) {
                this.fallbackBootstrap = null;
            }
        }
    }
}
