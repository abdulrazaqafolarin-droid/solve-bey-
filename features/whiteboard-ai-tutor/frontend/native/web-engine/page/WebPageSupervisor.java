package com.mathsolvenow.web.page;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.webkit.ScriptHandler;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.mathsolvenow.panda.ui.vip.VipBuySheet;
import com.mathsolvenow.web.engine.WebEngine;
import com.mathsolvenow.web.engine.WebEngineObserver;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: WebPageSupervisor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 Z2\u00020\u0001:\u0001ZBm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00040\u0006\u0012(\b\u0002\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\f0\u0006\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u0011J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u0015J'\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010\u0011J\u0019\u0010\"\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u0011J\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010\u0011J\u0017\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u0012H\u0002¢\u0006\u0004\b'\u0010\u0015J\u0017\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\"\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\"\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00101R4\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\f0\u0006\u0012\u0004\u0012\u00020\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00102R\u0014\u00105\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00104R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00106R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010<R\u0016\u0010?\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010<R\u0016\u0010A\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010<R\u0016\u0010D\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010CR\u0016\u0010H\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010CR\u0016\u0010J\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010<R\u0016\u0010L\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010<R\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010R\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010/R\u0018\u0010U\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010Y\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006["}, d2 = {"Lcom/mathsolvenow/web/page/WebPageSupervisor;", "Lcom/mathsolvenow/web/engine/WebEngineObserver;", "Lcom/mathsolvenow/web/page/RenderHealthSession;", "session", "", TtmlNode.ATTR_TTS_ORIGIN, "Lkotlin/Function1;", "", "trusted", "scene", "Lkotlin/Function2;", "Landroid/view/View;", "", "sampleSurface", "<init>", "(Lcom/mathsolvenow/web/page/RenderHealthSession;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "f", "()V", "Lcom/mathsolvenow/web/engine/WebEngine;", "value", "bind", "(Lcom/mathsolvenow/web/engine/WebEngine;)V", "url", "setVisible", "(ZLjava/lang/String;)V", "detach", "engine", "onStarted", "", "code", "http", "onError", "(Lcom/mathsolvenow/web/engine/WebEngine;IZ)V", "dispose", "e", "(Ljava/lang/String;)V", "j", CampaignEx.JSON_KEY_AD_K, "current", "g", "Lorg/json/JSONObject;", DataSchemeDataSource.SCHEME_DATA, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lorg/json/JSONObject;)V", "a", "Lcom/mathsolvenow/web/page/RenderHealthSession;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "Lcom/mathsolvenow/web/engine/WebEngine;", "Landroidx/webkit/ScriptHandler;", "h", "Landroidx/webkit/ScriptHandler;", "script", "i", "Z", "disposed", "visible", "polling", "l", "probing", "m", "I", "probeTicks", "n", VipBuySheet.DOCUMENT_KEY, "o", "lastRuntimeError", TtmlNode.TAG_P, "contentVisible", CampaignEx.JSON_KEY_AD_Q, "mainFrameFailed", "", CampaignEx.JSON_KEY_AD_R, "Ljava/lang/Object;", "surfaceRequest", "s", "surfaceUrl", "t", "Ljava/lang/Boolean;", "surfaceBlank", "Ljava/lang/Runnable;", "u", "Ljava/lang/Runnable;", "tick", "Companion", "web-page_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWebPageSupervisor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebPageSupervisor.kt\ncom/mathsolvenow/web/page/WebPageSupervisor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,255:1\n1#2:256\n*E\n"})
public final class WebPageSupervisor implements WebEngineObserver {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String v = "(function(){ if(window.top!==window || window.__solvelyRenderHealth) return;\n  var state=window.__solvelyRenderHealth={errors:0};\n  window.addEventListener('error',function(e){if(e.target===window)state.errors++;});\n  window.addEventListener('unhandledrejection',function(){state.errors++;});\n})();";

    @NotNull
    public static final String w = "(function(){ if(window.top!==window || window.__solvelyRenderHealth) return;\n  var state=window.__solvelyRenderHealth={errors:0};\n  window.addEventListener('error',function(e){if(e.target===window)state.errors++;});\n  window.addEventListener('unhandledrejection',function(){state.errors++;});\n})();(function(){\n  // 学习集子页会保留隐藏的详情页；只有详情页本身实际显示时才把它当采样根，否则检查整页。\n  var detail=document.querySelector('.ss-detail-page[data-active=\"true\"]');\n  if(detail) {\n    var box=detail.getBoundingClientRect();\n    if(box.width<2 || box.height<2 || detail.closest('[hidden],[aria-hidden=\"true\"]')) detail=null;\n    for(var up=detail && detail.parentElement;up;up=up.parentElement){\n      var us=getComputedStyle(up);\n      if(us.display==='none' || us.visibility==='hidden'){detail=null;break;}\n    }\n  }\n  var root=detail || document.querySelector('main,[role=\"main\"],#root,#app') || document.body;\n  var count=0, loading=false;\n  if(root) {\n    var nodes=root.querySelectorAll('p,h1,h2,h3,button,input,textarea,img,canvas,video,svg,a,span,div');\n    // 隐藏子树（如保留的详情页）先跳过且不占 600 个节点的测量额度，避免可见内容排在后面被截断；总遍历仍有上限。\n    for(var i=0,scanned=0;i<nodes.length && i<4000 && scanned<600 && count<8;i++) {\n      var n=nodes[i];\n      if(n.closest('[hidden],[aria-hidden=\"true\"]')) continue;\n      scanned++;\n      var r=n.getBoundingClientRect(), s=getComputedStyle(n);\n      if(r.width<2 || r.height<2 || r.bottom<=0 || r.top>=innerHeight || r.right<=0 || r.left>=innerWidth ||\n        s.visibility==='hidden' || s.display==='none' || Number(s.opacity)===0) continue;\n      var hidden=false;\n      for(var parent=n.parentElement;parent;parent=parent.parentElement){\n        var ps=getComputedStyle(parent);\n        if(ps.display==='none' || ps.visibility==='hidden' || Number(ps.opacity)===0){hidden=true;break;}\n        if(parent===root)break;\n      }\n      if(hidden)continue;\n      if(n.closest('[aria-busy=\"true\"],[role=\"progressbar\"],[class*=\"skeleton\"],[class*=\"spinner\"]')){loading=true;continue;}\n      var direct=Array.prototype.some.call(n.childNodes,function(c){return c.nodeType===3 && c.textContent.trim().length>0;});\n      if(direct || /^(INPUT|TEXTAREA|CANVAS|VIDEO)$/.test(n.tagName) ||\n        n.tagName==='IMG' && n.complete && n.naturalWidth>0) count++;\n    }\n  }\n  return JSON.stringify({visible:count>0,blank:count===0 && !loading,count:count,\n    errors:(window.__solvelyRenderHealth || {}).errors || 0});\n})();";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RenderHealthSession session;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String origin;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Boolean> trusted;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, String> scene;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function2<View, Function1<? super Boolean, Unit>, Unit> sampleSurface;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Handler handler;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public WebEngine engine;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public ScriptHandler script;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean disposed;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean visible;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean polling;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean probing;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int probeTicks;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int document;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int lastRuntimeError;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public boolean contentVisible;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean mainFrameFailed;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    public Object surfaceRequest;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    public String surfaceUrl;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    public Boolean surfaceBlank;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Runnable tick;

    /* JADX INFO: renamed from: com.mathsolvenow.web.page.WebPageSupervisor$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebPageSupervisor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<View, Function1<? super Boolean, ? extends Unit>, Unit> {
        public AnonymousClass1(Object obj) {
            super(2, obj, WebSurfaceProbe.class, "sample", "sample(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        public final void a(View view, Function1<? super Boolean, Unit> function1) {
            Intrinsics.checkNotNullParameter(view, "p0");
            Intrinsics.checkNotNullParameter(function1, "p1");
            ((WebSurfaceProbe) ((CallableReference) this).receiver).sample(view, function1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((View) obj, (Function1) obj2);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: WebPageSupervisor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mathsolvenow/web/page/WebPageSupervisor$Companion;", "", "<init>", "()V", "BOOTSTRAP", "", "SAMPLE", "getSAMPLE$web_page_release", "()Ljava/lang/String;", "web-page_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getSAMPLE$web_page_release() {
            return WebPageSupervisor.w;
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebPageSupervisor(@NotNull RenderHealthSession renderHealthSession, @NotNull String str, @NotNull Function1<? super String, Boolean> function1, @NotNull Function1<? super String, String> function2, @NotNull Function2<? super View, ? super Function1<? super Boolean, Unit>, Unit> function3) {
        Intrinsics.checkNotNullParameter(renderHealthSession, "session");
        Intrinsics.checkNotNullParameter(str, TtmlNode.ATTR_TTS_ORIGIN);
        Intrinsics.checkNotNullParameter(function1, "trusted");
        Intrinsics.checkNotNullParameter(function2, "scene");
        Intrinsics.checkNotNullParameter(function3, "sampleSurface");
        this.session = renderHealthSession;
        this.origin = str;
        this.trusted = function1;
        this.scene = function2;
        this.sampleSurface = function3;
        this.handler = new Handler(Looper.getMainLooper());
        this.tick = new Runnable() { // from class: com.mathsolvenow.web.page.u
            @Override // java.lang.Runnable
            public final void run() {
                WebPageSupervisor.l(this.a);
            }
        };
    }

    private final void f() {
        WebEngine webEngine;
        if (!this.polling || this.disposed || (webEngine = this.engine) == null) {
            return;
        }
        e(webEngine.getUrl());
        this.session.checkTimeout();
        if (((Boolean) this.trusted.invoke(webEngine.getUrl())).booleanValue()) {
            int i = this.probeTicks + 1;
            this.probeTicks = i;
            if (!this.mainFrameFailed && !this.probing) {
                if (i % (this.contentVisible ? 4 : 2) == 0) {
                    g(webEngine);
                }
            }
        }
        if (this.polling) {
            this.handler.postDelayed(this.tick, 500L);
        }
    }

    public static final void h(final WebPageSupervisor webPageSupervisor, final WebEngine webEngine, final int i, final String str, String str2) {
        Object obj;
        Boolean bool;
        if (webPageSupervisor.polling && !webPageSupervisor.disposed && webPageSupervisor.engine == webEngine && webPageSupervisor.document == i) {
            boolean z = false;
            webPageSupervisor.probing = false;
            if (!webPageSupervisor.mainFrameFailed && Intrinsics.areEqual(webEngine.getUrl(), str) && ((Boolean) webPageSupervisor.trusted.invoke(webEngine.getUrl())).booleanValue()) {
                try {
                    Result.Companion companion = Result.Companion;
                    if (str2 == null) {
                        str2 = "null";
                    }
                    Object objNextValue = new JSONTokener(str2).nextValue();
                    Intrinsics.checkNotNull(objNextValue, "null cannot be cast to non-null type kotlin.String");
                    obj = Result.constructor-impl(new JSONObject((String) objNextValue));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                final JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject == null) {
                    return;
                }
                webPageSupervisor.contentVisible = jSONObject.optBoolean("visible");
                if (!Intrinsics.areEqual(webPageSupervisor.surfaceUrl, str)) {
                    webPageSupervisor.surfaceUrl = str;
                    webPageSupervisor.surfaceRequest = null;
                    webPageSupervisor.surfaceBlank = null;
                }
                if (!jSONObject.optBoolean("visible") && !jSONObject.optBoolean("blank")) {
                    z = true;
                }
                if (!z && webPageSupervisor.surfaceRequest == null && ((bool = webPageSupervisor.surfaceBlank) == null || Intrinsics.areEqual(bool, Boolean.TRUE) || webPageSupervisor.probeTicks % 20 == 0)) {
                    final Object obj2 = new Object();
                    webPageSupervisor.surfaceRequest = obj2;
                    webPageSupervisor.sampleSurface.invoke(webEngine.getView(), new Function1() { // from class: com.mathsolvenow.web.page.w
                        public final Object invoke(Object obj3) {
                            return WebPageSupervisor.i(this.a, obj2, webEngine, i, str, jSONObject, (Boolean) obj3);
                        }
                    });
                } else {
                    if (z) {
                        webPageSupervisor.surfaceBlank = null;
                    }
                    webPageSupervisor.d(jSONObject);
                }
                int iOptInt = jSONObject.optInt("errors");
                if (iOptInt > webPageSupervisor.lastRuntimeError) {
                    webPageSupervisor.lastRuntimeError = iOptInt;
                    RenderHealthSession.error$default(webPageSupervisor.session, "javascript_runtime_error", "h5_runtime", null, 4, null);
                }
            }
        }
    }

    public static final Unit i(WebPageSupervisor webPageSupervisor, Object obj, WebEngine webEngine, int i, String str, JSONObject jSONObject, Boolean bool) {
        if (webPageSupervisor.surfaceRequest != obj) {
            return Unit.INSTANCE;
        }
        webPageSupervisor.surfaceRequest = null;
        if (!webPageSupervisor.polling || webPageSupervisor.disposed || webPageSupervisor.engine != webEngine || webPageSupervisor.document != i || !Intrinsics.areEqual(webEngine.getUrl(), str) || webPageSupervisor.mainFrameFailed) {
            webPageSupervisor.surfaceBlank = null;
            return Unit.INSTANCE;
        }
        webPageSupervisor.surfaceBlank = bool;
        webPageSupervisor.d(jSONObject);
        return Unit.INSTANCE;
    }

    public static final void l(WebPageSupervisor webPageSupervisor) {
        webPageSupervisor.f();
    }

    public static /* synthetic */ void setVisible$default(WebPageSupervisor webPageSupervisor, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            WebEngine webEngine = webPageSupervisor.engine;
            str = webEngine != null ? webEngine.getUrl() : null;
        }
        webPageSupervisor.setVisible(z, str);
    }

    public final void bind(@NotNull WebEngine value) {
        Object obj;
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.disposed) {
            return;
        }
        detach();
        this.engine = value;
        this.mainFrameFailed = false;
        WebView androidWebView = value.getAndroidWebView();
        if (androidWebView != null && WebViewFeature.isFeatureSupported("DOCUMENT_START_SCRIPT")) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(WebViewCompat.addDocumentStartJavaScript(androidWebView, v, SetsKt.setOf(this.origin)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            this.script = (ScriptHandler) obj;
        }
        j();
    }

    public final void d(JSONObject data) {
        this.session.sample(data.optBoolean("visible") && !Intrinsics.areEqual(this.surfaceBlank, Boolean.TRUE), data.optBoolean("blank") || Intrinsics.areEqual(this.surfaceBlank, Boolean.TRUE), data.optInt("count"), Intrinsics.areEqual(this.surfaceBlank, Boolean.TRUE) ? "surface_uniform" : "visible_dom");
    }

    public final void detach() {
        Unit unit;
        k();
        this.engine = null;
        try {
            Result.Companion companion = Result.Companion;
            ScriptHandler scriptHandler = this.script;
            if (scriptHandler != null) {
                scriptHandler.remove();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.script = null;
    }

    public final void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        detach();
        this.session.leave();
    }

    public final void e(String url) {
        if (((Boolean) this.trusted.invoke(url)).booleanValue()) {
            this.session.changeScene((String) this.scene.invoke(url));
        }
        this.session.enter();
    }

    public final void g(final WebEngine current) {
        final int i = this.document;
        final String url = current.getUrl();
        this.probing = true;
        this.session.probeStarted();
        current.evaluateJavascript(w, new ValueCallback() { // from class: com.mathsolvenow.web.page.v
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                WebPageSupervisor.h(this.a, current, i, url, (String) obj);
            }
        });
    }

    public final void j() {
        if (this.disposed || this.polling || !this.visible || this.engine == null || this.mainFrameFailed) {
            return;
        }
        this.polling = true;
        this.handler.post(this.tick);
    }

    public final void k() {
        this.polling = false;
        this.handler.removeCallbacks(this.tick);
        this.document++;
        this.probing = false;
        this.surfaceRequest = null;
        this.surfaceUrl = null;
        this.surfaceBlank = null;
        this.session.cancelProbe();
    }

    @Override // com.mathsolvenow.web.engine.WebEngineObserver
    public void onError(@NotNull WebEngine engine, int code, boolean http) {
        String str;
        Intrinsics.checkNotNullParameter(engine, "engine");
        if (this.engine != engine) {
            return;
        }
        this.mainFrameFailed = true;
        if (this.visible) {
            e(engine.getUrl());
        }
        if (http) {
            str = "http_main_frame";
        } else {
            str = code == -11 ? "ssl_error" : "load_main_frame";
        }
        RenderHealthSession.error$default(this.session, str, null, MapsKt.mapOf(TuplesKt.to("error_code", Integer.valueOf(code))), 2, null);
        k();
    }

    @Override // com.mathsolvenow.web.engine.WebEngineObserver
    public boolean onRendererGone(@NotNull WebEngine webEngine, boolean z) {
        return WebEngineObserver.DefaultImpls.onRendererGone(this, webEngine, z);
    }

    @Override // com.mathsolvenow.web.engine.WebEngineObserver
    public void onStarted(@NotNull WebEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        if (this.engine != engine) {
            return;
        }
        this.document++;
        this.probing = false;
        this.probeTicks = 0;
        this.lastRuntimeError = 0;
        this.contentVisible = false;
        this.mainFrameFailed = false;
        this.surfaceBlank = null;
        this.surfaceRequest = null;
        this.surfaceUrl = null;
        this.session.documentStarted();
        j();
    }

    public final void setVisible(boolean value, @Nullable String url) {
        this.visible = value;
        if (!value) {
            k();
            return;
        }
        if (this.engine == null || this.mainFrameFailed) {
            e(url);
        }
        j();
    }

    public /* synthetic */ WebPageSupervisor(RenderHealthSession renderHealthSession, String str, Function1 function1, Function1 function2, Function2 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(renderHealthSession, str, function1, function2, (i & 16) != 0 ? new AnonymousClass1(WebSurfaceProbe.INSTANCE) : function3);
    }
}
