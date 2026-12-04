package com.mathsolvenow.web.page;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import androidx.webkit.JavaScriptReplyProxy;
import androidx.webkit.ScriptHandler;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.mathsolvenow.web.bridge.BridgeCancellation;
import com.mathsolvenow.web.bridge.BridgeRuntime;
import com.mathsolvenow.web.bridge.BridgeScheduler;
import com.mathsolvenow.web.engine.WebEngine;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.net.URI;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BridgeMounter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 92\u00020\u0001:\u00019BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u001a\u0010\u000e\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R(\u0010\u000e\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010\u001eR\u001a\u00108\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u0006:"}, d2 = {"Lcom/mathsolvenow/web/page/MessageBridgeMounter;", "Lcom/mathsolvenow/web/page/BridgeMounter;", "Lcom/mathsolvenow/web/engine/WebEngine;", "engine", "", "trustedOrigin", "objectName", "Lkotlin/Function0;", "", "canReceive", "canSend", "Lkotlin/Function2;", "Lcom/mathsolvenow/web/bridge/BridgeRuntime;", "", "onMessage", "<init>", "(Lcom/mathsolvenow/web/engine/WebEngine;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "mount", "()Z", "script", "replaceDocumentScript", "(Ljava/lang/String;)Z", "url", "injectDocumentScript", "(Ljava/lang/String;)V", "dispose", "()V", "a", "Lcom/mathsolvenow/web/engine/WebEngine;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function0;", "e", "f", "Lkotlin/jvm/functions/Function2;", "Landroid/os/Handler;", "g", "Landroid/os/Handler;", "handler", "h", "Z", "installed", "i", "disposed", "Landroidx/webkit/ScriptHandler;", "j", "Landroidx/webkit/ScriptHandler;", "documentScript", CampaignEx.JSON_KEY_AD_K, "fallbackDocumentScript", "l", "Lcom/mathsolvenow/web/bridge/BridgeRuntime;", "getRuntime", "()Lcom/mathsolvenow/web/bridge/BridgeRuntime;", "runtime", "Companion", "web-page_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MessageBridgeMounter implements BridgeMounter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Regex m = new Regex("^https://[^/?#]+", RegexOption.IGNORE_CASE);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WebEngine engine;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String trustedOrigin;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String objectName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> canReceive;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> canSend;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, BridgeRuntime, Unit> onMessage;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Handler handler;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean installed;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean disposed;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public ScriptHandler documentScript;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public String fallbackDocumentScript;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final BridgeRuntime runtime;

    /* JADX INFO: compiled from: BridgeMounter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eJ\u001f\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/web/page/MessageBridgeMounter$Companion;", "", "<init>", "()V", "HTTPS_AUTHORITY", "Lkotlin/text/Regex;", "fallbackScript", "", "script", "callbackUrl", "currentUrl", TtmlNode.ATTR_TTS_ORIGIN, "allowed", "", "fallbackScript$web_page_release", "sameOrigin", "url", "sameOrigin$web_page_release", "web-page_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBridgeMounter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BridgeMounter.kt\ncom/mathsolvenow/web/page/MessageBridgeMounter$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1#2:125\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final CharSequence b(char c) {
            String str = String.format("\\u%04x", Arrays.copyOf(new Object[]{Integer.valueOf(c)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @Nullable
        public final String fallbackScript$web_page_release(@Nullable String script, @Nullable String callbackUrl, @Nullable String currentUrl, @NotNull String origin, boolean allowed) {
            Intrinsics.checkNotNullParameter(origin, TtmlNode.ATTR_TTS_ORIGIN);
            if (script == null || !allowed || !sameOrigin$web_page_release(callbackUrl, origin) || !sameOrigin$web_page_release(currentUrl, origin)) {
                return null;
            }
            char[] charArray = origin.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            return "(function () { if (window.top !== window || window.location.origin !== new URL(\"" + ArraysKt.joinToString$default(charArray, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mathsolvenow.web.page.f
                public final Object invoke(Object obj) {
                    return MessageBridgeMounter.Companion.b(((Character) obj).charValue());
                }
            }, 30, (Object) null) + "\").origin) { return; }\n" + script + "\n})();";
        }

        public final boolean sameOrigin$web_page_release(@Nullable String url, @NotNull String origin) {
            Object obj;
            MatchResult matchResultFind$default;
            String value;
            String value2;
            int port;
            int port2;
            Intrinsics.checkNotNullParameter(origin, TtmlNode.ATTR_TTS_ORIGIN);
            try {
                Result.Companion companion = Result.Companion;
                Regex regex = MessageBridgeMounter.m;
                boolean z = false;
                if (url != null && (matchResultFind$default = Regex.find$default(regex, url, 0, 2, (Object) null)) != null && (value = matchResultFind$default.getValue()) != null) {
                    URI uri = new URI(value);
                    MatchResult matchResultFind$default2 = Regex.find$default(MessageBridgeMounter.m, origin, 0, 2, (Object) null);
                    if (matchResultFind$default2 != null && (value2 = matchResultFind$default2.getValue()) != null) {
                        URI uri2 = new URI(value2);
                        if (StringsKt.equals(uri.getScheme(), "https", true) && StringsKt.equals(uri2.getScheme(), "https", true) && uri.getHost() != null && StringsKt.equals(uri.getHost(), uri2.getHost(), true) && uri.getUserInfo() == null && uri2.getUserInfo() == null && -1 <= (port = uri.getPort()) && port < 65536 && -1 <= (port2 = uri2.getPort()) && port2 < 65536) {
                            int port3 = uri.getPort();
                            int i = 443;
                            if (port3 == -1) {
                                port3 = 443;
                            }
                            int port4 = uri2.getPort();
                            if (port4 != -1) {
                                i = port4;
                            }
                            if (port3 == i) {
                                z = true;
                            }
                        }
                        obj = Result.constructor-impl(Boolean.valueOf(z));
                        Boolean bool = Boolean.FALSE;
                        if (Result.isFailure-impl(obj)) {
                            obj = bool;
                        }
                        return ((Boolean) obj).booleanValue();
                    }
                }
                return false;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MessageBridgeMounter(@NotNull WebEngine webEngine, @NotNull String str, @NotNull String str2, @NotNull Function0<Boolean> function0, @NotNull Function0<Boolean> function1, @NotNull Function2<? super String, ? super BridgeRuntime, Unit> function2) {
        Intrinsics.checkNotNullParameter(webEngine, "engine");
        Intrinsics.checkNotNullParameter(str, "trustedOrigin");
        Intrinsics.checkNotNullParameter(str2, "objectName");
        Intrinsics.checkNotNullParameter(function0, "canReceive");
        Intrinsics.checkNotNullParameter(function1, "canSend");
        Intrinsics.checkNotNullParameter(function2, "onMessage");
        this.engine = webEngine;
        this.trustedOrigin = str;
        this.objectName = str2;
        this.canReceive = function0;
        this.canSend = function1;
        this.onMessage = function2;
        this.handler = new Handler(Looper.getMainLooper());
        this.runtime = new BridgeRuntime(new Function1() { // from class: com.mathsolvenow.web.page.b
            public final Object invoke(Object obj) {
                return MessageBridgeMounter.g(this.a, (String) obj);
            }
        }, new BridgeScheduler() { // from class: com.mathsolvenow.web.page.c
            @Override // com.mathsolvenow.web.bridge.BridgeScheduler
            public final BridgeCancellation schedule(long j, Function0 function3) {
                return MessageBridgeMounter.h(this.a, j, function3);
            }
        }, 0, 0, 12, null);
    }

    public static final void f(MessageBridgeMounter messageBridgeMounter, WebView webView, WebView webView2, WebMessageCompat webMessageCompat, Uri uri, boolean z, JavaScriptReplyProxy javaScriptReplyProxy) {
        Intrinsics.checkNotNullParameter(webView2, "source");
        Intrinsics.checkNotNullParameter(webMessageCompat, "message");
        Intrinsics.checkNotNullParameter(uri, TtmlNode.ATTR_TTS_ORIGIN);
        Intrinsics.checkNotNullParameter(javaScriptReplyProxy, "<unused var>");
        if (!messageBridgeMounter.disposed && webView2 == webView && z && webMessageCompat.getType() == 0) {
            Companion companion = INSTANCE;
            if (companion.sameOrigin$web_page_release(uri.toString(), messageBridgeMounter.trustedOrigin) && companion.sameOrigin$web_page_release(messageBridgeMounter.engine.getUrl(), messageBridgeMounter.trustedOrigin) && ((Boolean) messageBridgeMounter.canReceive.invoke()).booleanValue()) {
                messageBridgeMounter.onMessage.invoke(webMessageCompat.getData(), messageBridgeMounter.getRuntime());
            }
        }
    }

    public static final Unit g(MessageBridgeMounter messageBridgeMounter, String str) {
        Intrinsics.checkNotNullParameter(str, "script");
        if (messageBridgeMounter.disposed || !((Boolean) messageBridgeMounter.canSend.invoke()).booleanValue() || !INSTANCE.sameOrigin$web_page_release(messageBridgeMounter.engine.getUrl(), messageBridgeMounter.trustedOrigin)) {
            throw new IllegalStateException("Web bridge unavailable");
        }
        messageBridgeMounter.engine.evaluateJavascript(str, null);
        return Unit.INSTANCE;
    }

    public static final BridgeCancellation h(final MessageBridgeMounter messageBridgeMounter, long j, final Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "action");
        final Runnable runnable = new Runnable() { // from class: com.mathsolvenow.web.page.d
            @Override // java.lang.Runnable
            public final void run() {
                MessageBridgeMounter.i(function0);
            }
        };
        messageBridgeMounter.handler.postDelayed(runnable, j);
        return new BridgeCancellation() { // from class: com.mathsolvenow.web.page.e
            @Override // com.mathsolvenow.web.bridge.BridgeCancellation
            public final void cancel() {
                MessageBridgeMounter.j(this.a, runnable);
            }
        };
    }

    public static final void i(Function0 function0) {
        function0.invoke();
    }

    public static final void j(MessageBridgeMounter messageBridgeMounter, Runnable runnable) {
        messageBridgeMounter.handler.removeCallbacks(runnable);
    }

    @Override // com.mathsolvenow.web.page.BridgeMounter
    public void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        getRuntime().dispose();
        this.handler.removeCallbacksAndMessages(null);
        ScriptHandler scriptHandler = this.documentScript;
        if (scriptHandler != null) {
            scriptHandler.remove();
        }
        this.documentScript = null;
        this.fallbackDocumentScript = null;
        this.installed = false;
    }

    @Override // com.mathsolvenow.web.page.BridgeMounter
    @NotNull
    public BridgeRuntime getRuntime() {
        return this.runtime;
    }

    @Override // com.mathsolvenow.web.page.BridgeMounter
    public void injectDocumentScript(@Nullable String url) {
        String strFallbackScript$web_page_release;
        if (this.disposed || (strFallbackScript$web_page_release = INSTANCE.fallbackScript$web_page_release(this.fallbackDocumentScript, url, this.engine.getUrl(), this.trustedOrigin, ((Boolean) this.canReceive.invoke()).booleanValue())) == null) {
            return;
        }
        this.engine.evaluateJavascript(strFallbackScript$web_page_release, null);
    }

    @Override // com.mathsolvenow.web.page.BridgeMounter
    public boolean mount() {
        Object obj;
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.disposed) {
            return false;
        }
        if (this.installed) {
            return true;
        }
        final WebView androidWebView = this.engine.getAndroidWebView();
        if (androidWebView == null || !WebViewFeature.isFeatureSupported("WEB_MESSAGE_LISTENER")) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            WebViewCompat.addWebMessageListener(androidWebView, this.objectName, SetsKt.setOf(this.trustedOrigin), new WebViewCompat.WebMessageListener() { // from class: com.mathsolvenow.web.page.a
                public final void onPostMessage(WebView webView, WebMessageCompat webMessageCompat, Uri uri, boolean z, JavaScriptReplyProxy javaScriptReplyProxy) {
                    MessageBridgeMounter.f(this.a, androidWebView, webView, webMessageCompat, uri, z, javaScriptReplyProxy);
                }
            });
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        boolean z = Result.isSuccess-impl(obj);
        this.installed = z;
        return z;
    }

    @Override // com.mathsolvenow.web.page.BridgeMounter
    public boolean replaceDocumentScript(@Nullable String script) {
        WebView androidWebView;
        Object obj;
        if (this.disposed) {
            return false;
        }
        ScriptHandler scriptHandler = this.documentScript;
        if (scriptHandler != null) {
            scriptHandler.remove();
        }
        this.documentScript = null;
        this.fallbackDocumentScript = script;
        if (script != null && (androidWebView = this.engine.getAndroidWebView()) != null && WebViewFeature.isFeatureSupported("DOCUMENT_START_SCRIPT")) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(WebViewCompat.addDocumentStartJavaScript(androidWebView, script, SetsKt.setOf(this.trustedOrigin)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            this.documentScript = (ScriptHandler) (Result.isFailure-impl(obj) ? null : obj);
        }
        return true;
    }
}
