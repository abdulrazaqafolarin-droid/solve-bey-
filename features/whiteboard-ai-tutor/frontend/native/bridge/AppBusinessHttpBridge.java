package com.mathsolvenow.panda.app.web;

import android.net.Uri;
import android.webkit.WebView;
import androidx.webkit.JavaScriptReplyProxy;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebViewCompat;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mathsolvenow.panda.app.network.AppBusinessNetwork;
import com.mathsolvenow.panda.ui.appweb.AppWebPayload;
import com.mathsolvenow.web.enhance.business.BusinessHttpCapability;
import com.mathsolvenow.web.enhance.business.BusinessHttpIdentity;
import com.mathsolvenow.web.enhance.business.BusinessHttpResponse;
import com.mathsolvenow.web.enhance.business.BusinessHttpTransport;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppBusinessHttpBridge.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 62\u00020\u0001:\u00016B\u009f\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\n0\f\u0012&\b\u0002\u0010\u0012\u001a \b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e\u0012*\b\u0002\u0010\u0015\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b\u001c\u0010\u0019J\r\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\n0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R2\u0010\u0012\u001a \b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R6\u0010\u0015\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010!R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/mathsolvenow/panda/app/web/AppBusinessHttpBridge;", "", "Landroid/webkit/WebView;", "web", "", TtmlNode.ATTR_TTS_ORIGIN, "uid", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function0;", "", "current", "Lkotlin/Function1;", "trustedPage", "Lkotlin/Function2;", "Lokhttp3/Request;", "Lkotlin/coroutines/Continuation;", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;", "before", "Lkotlin/Function3;", "", "after", "<init>", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V", "mount", "()V", "documentScript", "()Ljava/lang/String;", "reset", "dispose", "a", "Landroid/webkit/WebView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/CoroutineScope;", "e", "Lkotlin/jvm/functions/Function0;", "f", "Lkotlin/jvm/functions/Function1;", "g", "Lkotlin/jvm/functions/Function2;", "h", "Lkotlin/jvm/functions/Function3;", "i", "nonce", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpCapability;", "j", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpCapability;", "capability", CampaignEx.JSON_KEY_AD_K, "Z", "mounted", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppBusinessHttpBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBusinessHttpBridge.kt\ncom/mathsolvenow/panda/app/web/AppBusinessHttpBridge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,78:1\n1#2:79\n*E\n"})
public final class AppBusinessHttpBridge {

    @NotNull
    public static final String CHANNEL = "SolvelyBusinessTransport";

    @NotNull
    public static final String HANDLER = "SolvelyBusiness";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WebView web;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String origin;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String uid;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> current;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Boolean> trustedPage;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function2<Request, Continuation<? super BusinessHttpResponse>, Object> before;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function3<Request, BusinessHttpResponse, Continuation<? super Unit>, Object> after;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public String nonce;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public BusinessHttpCapability capability;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean mounted;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.web.AppBusinessHttpBridge$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppBusinessHttpBridge.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lokhttp3/Request;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.web.AppBusinessHttpBridge$1", f = "AppBusinessHttpBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<Request, Continuation, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Request request, Continuation continuation) {
            return create(request, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.web.AppBusinessHttpBridge$2, reason: invalid class name */
    /* JADX INFO: compiled from: AppBusinessHttpBridge.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "<unused var>", "Lokhttp3/Request;", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.web.AppBusinessHttpBridge$2", f = "AppBusinessHttpBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<Request, BusinessHttpResponse, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Request request, BusinessHttpResponse businessHttpResponse, Continuation<? super Unit> continuation) {
            return new AnonymousClass2(continuation).invokeSuspend(Unit.INSTANCE);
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
    public AppBusinessHttpBridge(@NotNull WebView webView, @NotNull String str, @NotNull String str2, @NotNull CoroutineScope coroutineScope, @NotNull Function0<Boolean> function0, @NotNull Function1<? super String, Boolean> function1, @NotNull Function2<? super Request, ? super Continuation<? super BusinessHttpResponse>, ? extends Object> function2, @NotNull Function3<? super Request, ? super BusinessHttpResponse, ? super Continuation<? super Unit>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(webView, "web");
        Intrinsics.checkNotNullParameter(str, TtmlNode.ATTR_TTS_ORIGIN);
        Intrinsics.checkNotNullParameter(str2, "uid");
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        Intrinsics.checkNotNullParameter(function0, "current");
        Intrinsics.checkNotNullParameter(function1, "trustedPage");
        Intrinsics.checkNotNullParameter(function2, "before");
        Intrinsics.checkNotNullParameter(function3, "after");
        this.web = webView;
        this.origin = str;
        this.uid = str2;
        this.scope = coroutineScope;
        this.current = function0;
        this.trustedPage = function1;
        this.before = function2;
        this.after = function3;
        this.nonce = "";
    }

    public static final boolean d(AppBusinessHttpBridge appBusinessHttpBridge, String str) {
        return appBusinessHttpBridge.mounted && Intrinsics.areEqual(appBusinessHttpBridge.nonce, str) && ((Boolean) appBusinessHttpBridge.current.invoke()).booleanValue();
    }

    public static final Unit e(AppBusinessHttpBridge appBusinessHttpBridge, String str, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "reply");
        if (Intrinsics.areEqual(appBusinessHttpBridge.nonce, str) && ((Boolean) appBusinessHttpBridge.current.invoke()).booleanValue() && ((Boolean) appBusinessHttpBridge.trustedPage.invoke(appBusinessHttpBridge.web.getUrl())).booleanValue()) {
            String strResolverCall = WebkitBridgeScripts.INSTANCE.resolverCall(HANDLER, jsonObject);
            appBusinessHttpBridge.web.evaluateJavascript("if(window.__SOLVELY_HTTP_DOCUMENT__===" + new Gson().toJson(str) + "){" + strResolverCall + "}", null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c5  */
    public static final void f(AppBusinessHttpBridge appBusinessHttpBridge, WebView webView, WebMessageCompat webMessageCompat, Uri uri, boolean z, JavaScriptReplyProxy javaScriptReplyProxy) {
        String data;
        Object obj;
        Object obj2;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        BusinessHttpCapability businessHttpCapability;
        boolean z2;
        Intrinsics.checkNotNullParameter(webView, "source");
        Intrinsics.checkNotNullParameter(webMessageCompat, "message");
        Intrinsics.checkNotNullParameter(uri, "sender");
        Intrinsics.checkNotNullParameter(javaScriptReplyProxy, "<unused var>");
        if (appBusinessHttpBridge.mounted && webView == appBusinessHttpBridge.web && z && Intrinsics.areEqual(uri.toString(), appBusinessHttpBridge.origin) && webMessageCompat.getType() == 0 && ((Boolean) appBusinessHttpBridge.current.invoke()).booleanValue() && ((Boolean) appBusinessHttpBridge.trustedPage.invoke(appBusinessHttpBridge.web.getUrl())).booleanValue() && (data = webMessageCompat.getData()) != null) {
            if (data.length() > 2097152) {
                data = null;
            }
            if (data == null) {
                return;
            }
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(JsonParser.parseString(data).getAsJsonObject());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JsonObject jsonObject = (JsonObject) obj;
            if (jsonObject == null) {
                return;
            }
            try {
                JsonElement jsonElement2 = jsonObject.get("nonce");
                if (Intrinsics.areEqual(jsonElement2 != null ? jsonElement2.getAsString() : null, appBusinessHttpBridge.nonce)) {
                    JsonElement jsonElement3 = jsonObject.get(AppWebPayload.PRESENTATION_PAGE);
                    if (Intrinsics.areEqual(jsonElement3 != null ? jsonElement3.getAsString() : null, appBusinessHttpBridge.web.getUrl())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                obj2 = Result.constructor-impl(Boolean.valueOf(z2));
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            Boolean bool = Boolean.FALSE;
            if (Result.isFailure-impl(obj2)) {
                obj2 = bool;
            }
            if (((Boolean) obj2).booleanValue() && (jsonElement = jsonObject.get("message")) != null) {
                JsonElement jsonElement4 = jsonElement.isJsonObject() ? jsonElement : null;
                if (jsonElement4 == null || (asJsonObject = jsonElement4.getAsJsonObject()) == null || (businessHttpCapability = appBusinessHttpBridge.capability) == null) {
                    return;
                }
                businessHttpCapability.accept(asJsonObject);
            }
        }
    }

    public final void dispose() {
        this.mounted = false;
        reset();
    }

    @NotNull
    public final String documentScript() {
        reset();
        final String string = UUID.randomUUID().toString();
        this.nonce = string;
        this.capability = new BusinessHttpCapability(this.scope, new BusinessHttpTransport(AppBusinessNetwork.INSTANCE.getClient()), new BusinessHttpIdentity(this.uid, new Function0() { // from class: com.mathsolvenow.panda.app.web.a
            public final Object invoke() {
                return Boolean.valueOf(AppBusinessHttpBridge.d(this.a, string));
            }
        }), new Function1() { // from class: com.mathsolvenow.panda.app.web.b
            public final Object invoke(Object obj) {
                return AppBusinessHttpBridge.e(this.a, string, (JsonObject) obj);
            }
        }, this.before, this.after);
        return StringsKt.trimIndent("\n            if(window.top===window && location.origin===" + new Gson().toJson(this.origin) + ") {\n              window.__SOLVELY_HTTP_DOCUMENT__=" + new Gson().toJson(string) + ";\n              window.__SOLVELY_HTTP__={version:1};\n              window.webkit=window.webkit||{};\n              window.webkit.messageHandlers=window.webkit.messageHandlers||{};\n              window.webkit.messageHandlers.SolvelyBusiness={postMessage:function(message){\n                SolvelyBusinessTransport.postMessage(JSON.stringify({nonce:" + new Gson().toJson(string) + ",page:location.href,message:message}));\n              }};\n            }\n        ");
    }

    public final void mount() {
        if (this.mounted) {
            throw new IllegalStateException("Check failed.");
        }
        WebViewCompat.addWebMessageListener(this.web, CHANNEL, SetsKt.setOf(this.origin), new WebViewCompat.WebMessageListener() { // from class: com.mathsolvenow.panda.app.web.c
            public final void onPostMessage(WebView webView, WebMessageCompat webMessageCompat, Uri uri, boolean z, JavaScriptReplyProxy javaScriptReplyProxy) {
                AppBusinessHttpBridge.f(this.a, webView, webMessageCompat, uri, z, javaScriptReplyProxy);
            }
        });
        this.mounted = true;
    }

    public final void reset() {
        this.nonce = "";
        BusinessHttpCapability businessHttpCapability = this.capability;
        if (businessHttpCapability != null) {
            businessHttpCapability.close();
        }
        this.capability = null;
    }

    public /* synthetic */ AppBusinessHttpBridge(WebView webView, String str, String str2, CoroutineScope coroutineScope, Function0 function0, Function1 function1, Function2 function2, Function3 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(webView, str, str2, coroutineScope, function0, function1, (i & 64) != 0 ? new AnonymousClass1(null) : function2, (i & 128) != 0 ? new AnonymousClass2(null) : function3);
    }
}
