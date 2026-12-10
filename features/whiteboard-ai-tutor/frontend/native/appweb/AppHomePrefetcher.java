package com.mathsolvenow.panda.ui.appweb;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.annotation.MainThread;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.webkit.WebViewFeature;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.inmobi.media.core.config.models.CrashConfig;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.web.engine.WebEngine;
import com.mathsolvenow.web.page.WebPageContainer;
import com.mathsolvenow.web.page.WebPageExtension;
import com.mathsolvenow.web.page.WebPagePurpose;
import com.mathsolvenow.web.page.WebPageState;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppHomePrefetcher.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001UB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\rJA\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010 \u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\u0003J\u001f\u0010%\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010+J!\u0010,\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0016H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\bH\u0002¢\u0006\u0004\b0\u0010\u0003R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R \u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR \u0010F\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020D0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010<R\u0018\u0010I\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001b\u0010M\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u00103\u001a\u0004\bK\u0010LR\u0016\u0010P\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010T\u001a\u0004\u0018\u00010Q8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S¨\u0006V"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppHomePrefetcher;", "", "<init>", "()V", "Landroid/content/Context;", "appContext", "", "uid", "", "schedule", "(Landroid/content/Context;Ljava/lang/String;)V", "Lcom/mathsolvenow/panda/ui/appweb/AppHomePrefetcher$Scope;", "scopeFor$Solvely_v3_0_6_11_27_00_41_release", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppHomePrefetcher$Scope;", "scopeFor", "context", "", "now", "", "completed", "active", "lastAttempt", "", "shouldStart$Solvely_v3_0_6_11_27_00_41_release", "(Lcom/mathsolvenow/panda/ui/appweb/AppHomePrefetcher$Scope;JLjava/util/Set;Lcom/mathsolvenow/panda/ui/appweb/AppHomePrefetcher$Scope;Ljava/lang/Long;)Z", "shouldStart", "documentStartScript$Solvely_v3_0_6_11_27_00_41_release", "(Lcom/mathsolvenow/panda/ui/appweb/AppHomePrefetcher$Scope;)Ljava/lang/String;", "documentStartScript", "raw", "parseStatus$Solvely_v3_0_6_11_27_00_41_release", "(Ljava/lang/String;)Ljava/lang/String;", "parseStatus", "reason", "cancel", "(Ljava/lang/String;)V", "reset", "v", "(Landroid/content/Context;Lcom/mathsolvenow/panda/ui/appweb/AppHomePrefetcher$Scope;)V", "Lcom/mathsolvenow/web/engine/WebEngine;", "engine", "Lcom/mathsolvenow/web/page/WebPageExtension;", "t", "(Lcom/mathsolvenow/web/engine/WebEngine;Lcom/mathsolvenow/panda/ui/appweb/AppHomePrefetcher$Scope;)Lcom/mathsolvenow/web/page/WebPageExtension;", "s", "(Lcom/mathsolvenow/panda/ui/appweb/AppHomePrefetcher$Scope;Ljava/lang/String;)V", CampaignEx.JSON_KEY_AD_Q, "()Z", CampaignEx.JSON_KEY_AD_R, "Landroid/os/Handler;", "a", "Lkotlin/Lazy;", "m", "()Landroid/os/Handler;", "handler", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Set;", "", "c", "Ljava/util/Map;", "attemptedAt", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/panda/ui/appweb/AppHomePrefetcher$Scope;", "Lcom/mathsolvenow/web/page/WebPageContainer;", "e", "Lcom/mathsolvenow/web/page/WebPageContainer;", "container", "Ljava/lang/Runnable;", "f", "pendingDisposals", "g", "Ljava/lang/Runnable;", "scheduled", "h", "n", "()Ljava/lang/Runnable;", "timeout", "i", "Z", "observing", "Landroid/webkit/WebView;", "o", "()Landroid/webkit/WebView;", "webView", "Scope", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@MainThread
@SourceDebugExtension({"SMAP\nAppHomePrefetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppHomePrefetcher.kt\ncom/mathsolvenow/panda/ui/appweb/AppHomePrefetcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1#2:199\n*E\n"})
public final class AppHomePrefetcher {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public static Scope active;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public static WebPageContainer container;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public static Runnable scheduled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static boolean observing;

    @NotNull
    public static final AppHomePrefetcher INSTANCE = new AppHomePrefetcher();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Lazy handler = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.b
        public final Object invoke() {
            return AppHomePrefetcher.p();
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<Scope> completed = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Map<Scope, Long> attemptedAt = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Map<WebPageContainer, Runnable> pendingDisposals = new LinkedHashMap();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Lazy timeout = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.c
        public final Object invoke() {
            return AppHomePrefetcher.A();
        }
    });

    /* JADX INFO: compiled from: AppHomePrefetcher.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\tR\u0011\u0010\u001e\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppHomePrefetcher$Scope;", "", "", "uid", TtmlNode.ATTR_TTS_ORIGIN, "language", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppHomePrefetcher$Scope;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getUid", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getOrigin", "c", "getLanguage", "getEntryUrl", "entryUrl", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Scope {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String origin;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String language;

        public Scope(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "uid");
            Intrinsics.checkNotNullParameter(str2, TtmlNode.ATTR_TTS_ORIGIN);
            Intrinsics.checkNotNullParameter(str3, "language");
            this.uid = str;
            this.origin = str2;
            this.language = str3;
        }

        public static /* synthetic */ Scope copy$default(Scope scope, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = scope.uid;
            }
            if ((i & 2) != 0) {
                str2 = scope.origin;
            }
            if ((i & 4) != 0) {
                str3 = scope.language;
            }
            return scope.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUid() {
            return this.uid;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOrigin() {
            return this.origin;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        @NotNull
        public final Scope copy(@NotNull String uid, @NotNull String origin, @NotNull String language) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            Intrinsics.checkNotNullParameter(origin, TtmlNode.ATTR_TTS_ORIGIN);
            Intrinsics.checkNotNullParameter(language, "language");
            return new Scope(uid, origin, language);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Scope)) {
                return false;
            }
            Scope scope = (Scope) other;
            return Intrinsics.areEqual(this.uid, scope.uid) && Intrinsics.areEqual(this.origin, scope.origin) && Intrinsics.areEqual(this.language, scope.language);
        }

        @NotNull
        public final String getEntryUrl() {
            return this.origin + "/home/app-home-prefetch.html";
        }

        @NotNull
        public final String getLanguage() {
            return this.language;
        }

        @NotNull
        public final String getOrigin() {
            return this.origin;
        }

        @NotNull
        public final String getUid() {
            return this.uid;
        }

        public int hashCode() {
            return (((this.uid.hashCode() * 31) + this.origin.hashCode()) * 31) + this.language.hashCode();
        }

        @NotNull
        public String toString() {
            return "Scope(uid=" + this.uid + ", origin=" + this.origin + ", language=" + this.language + ")";
        }
    }

    public static final Runnable A() {
        return new Runnable() { // from class: com.mathsolvenow.panda.ui.appweb.i
            @Override // java.lang.Runnable
            public final void run() {
                AppHomePrefetcher.B();
            }
        };
    }

    public static final void B() {
        INSTANCE.cancel("timeout");
    }

    public static final void k(WebPageContainer webPageContainer) {
        Runnable runnableRemove = pendingDisposals.remove(webPageContainer);
        if (runnableRemove == null) {
            return;
        }
        INSTANCE.m().removeCallbacks(runnableRemove);
        webPageContainer.dispose();
    }

    public static final void l(Runnable runnable, String str) {
        runnable.run();
    }

    public static final Handler p() {
        return new Handler(Looper.getMainLooper());
    }

    public static final void u(Context context, Scope scope) {
        scheduled = null;
        INSTANCE.v(context, scope);
    }

    public static final Unit w(Scope scope, WebPageState webPageState) {
        Intrinsics.checkNotNullParameter(webPageState, "it");
        if (webPageState == WebPageState.FAILED && Intrinsics.areEqual(active, scope)) {
            INSTANCE.cancel("load_failed");
        }
        return Unit.INSTANCE;
    }

    public static final boolean x(final Scope scope, final WebEngine webEngine, final Function0 function0) {
        Intrinsics.checkNotNullParameter(webEngine, "engine");
        Intrinsics.checkNotNullParameter(function0, "ready");
        WebView androidWebView = webEngine.getAndroidWebView();
        return androidWebView != null && AppWebSessions.INSTANCE.prepare(androidWebView, scope.getUid(), new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.j
            public final Object invoke() {
                return AppHomePrefetcher.y(scope, webEngine, function0);
            }
        });
    }

    public static final Unit y(Scope scope, WebEngine webEngine, Function0 function0) {
        if (Intrinsics.areEqual(active, scope) && Intrinsics.areEqual(INSTANCE.scopeFor$Solvely_v3_0_6_11_27_00_41_release(scope.getUid()), scope)) {
            WebPageContainer webPageContainer = container;
            if ((webPageContainer != null ? webPageContainer.getEngine() : null) == webEngine) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static final WebPageExtension z(Scope scope, WebEngine webEngine) {
        Intrinsics.checkNotNullParameter(webEngine, "engine");
        return INSTANCE.t(webEngine, scope);
    }

    public final void cancel(@NotNull String reason) {
        Object obj;
        Intrinsics.checkNotNullParameter(reason, "reason");
        m().removeCallbacks(n());
        Runnable runnable = scheduled;
        if (runnable != null) {
            m().removeCallbacks(runnable);
        }
        Unit unit = null;
        scheduled = null;
        final WebPageContainer webPageContainer = container;
        if (webPageContainer == null) {
            active = null;
            return;
        }
        container = null;
        active = null;
        LogUtils.INSTANCE.debugInfo("AppHomePrefetcher", "prefetch finished: " + reason);
        final Runnable runnable2 = new Runnable() { // from class: com.mathsolvenow.panda.ui.appweb.d
            @Override // java.lang.Runnable
            public final void run() {
                AppHomePrefetcher.k(webPageContainer);
            }
        };
        pendingDisposals.put(webPageContainer, runnable2);
        if (webPageContainer.getEngine() == null) {
            runnable2.run();
            return;
        }
        m().postDelayed(runnable2, 1000L);
        try {
            Result.Companion companion = Result.Companion;
            WebEngine engine = webPageContainer.getEngine();
            if (engine != null) {
                engine.evaluateJavascript("window.__SOLVELY_CANCEL_HOME_PREFETCH__ && window.__SOLVELY_CANCEL_HOME_PREFETCH__()", new ValueCallback() { // from class: com.mathsolvenow.panda.ui.appweb.e
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj2) {
                        AppHomePrefetcher.l(runnable2, (String) obj2);
                    }
                });
                unit = Unit.INSTANCE;
            }
            obj = Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            runnable2.run();
        }
    }

    @NotNull
    public final String documentStartScript$Solvely_v3_0_6_11_27_00_41_release(@NotNull Scope context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("env", AppWebPayload.ENV_ANDROID_WEBVIEW);
        jsonObject.addProperty("platform", "android");
        jsonObject.addProperty("uid", context.getUid());
        jsonObject.addProperty("uiLanguage", context.getLanguage());
        jsonObject.addProperty("prefetchOnly", Boolean.TRUE);
        return "if (window.top === window) { window.__SOLVELY_APP_DATA__ = " + new Gson().toJson(jsonObject) + "; }";
    }

    public final Handler m() {
        return (Handler) handler.getValue();
    }

    public final Runnable n() {
        return (Runnable) timeout.getValue();
    }

    public final WebView o() {
        WebEngine engine;
        WebPageContainer webPageContainer = container;
        if (webPageContainer == null || (engine = webPageContainer.getEngine()) == null) {
            return null;
        }
        return engine.getAndroidWebView();
    }

    @Nullable
    public final String parseStatus$Solvely_v3_0_6_11_27_00_41_release(@Nullable String raw) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            if (raw == null) {
                return null;
            }
            JsonElement jsonElement = JsonParser.parseString(raw).getAsJsonObject().get("status");
            obj = Result.constructor-impl(jsonElement != null ? jsonElement.getAsString() : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            return null;
        }
        if (Intrinsics.areEqual(str, V9EventType.Command.DONE) || Intrinsics.areEqual(str, "failed")) {
            return str;
        }
        return null;
    }

    public final boolean q() {
        return ProcessLifecycleOwner.Companion.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED);
    }

    public final void r() {
        if (observing) {
            return;
        }
        observing = true;
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.mathsolvenow.panda.ui.appweb.AppHomePrefetcher$observeProcess$1
            public void onStop(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                AppHomePrefetcher.INSTANCE.cancel("background");
            }
        });
    }

    public final void reset() {
        cancel("reset");
        completed.clear();
        attemptedAt.clear();
    }

    public final void s(Scope context, String raw) {
        if (Intrinsics.areEqual(active, context) && Intrinsics.areEqual(scopeFor$Solvely_v3_0_6_11_27_00_41_release(context.getUid()), context)) {
            String status$Solvely_v3_0_6_11_27_00_41_release = parseStatus$Solvely_v3_0_6_11_27_00_41_release(raw);
            if (Intrinsics.areEqual(status$Solvely_v3_0_6_11_27_00_41_release, V9EventType.Command.DONE)) {
                completed.add(context);
                cancel(V9EventType.Command.DONE);
            } else if (Intrinsics.areEqual(status$Solvely_v3_0_6_11_27_00_41_release, "failed")) {
                cancel("failed");
            }
        }
    }

    public final void schedule(@NotNull final Context appContext, @Nullable String uid) {
        final Scope scopeScopeFor$Solvely_v3_0_6_11_27_00_41_release;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        r();
        Runnable runnable = scheduled;
        if (runnable != null) {
            m().removeCallbacks(runnable);
        }
        if (uid == null || (scopeScopeFor$Solvely_v3_0_6_11_27_00_41_release = INSTANCE.scopeFor$Solvely_v3_0_6_11_27_00_41_release(uid)) == null) {
            cancel("signed_out");
            return;
        }
        Runnable runnable2 = new Runnable() { // from class: com.mathsolvenow.panda.ui.appweb.a
            @Override // java.lang.Runnable
            public final void run() {
                AppHomePrefetcher.u(appContext, scopeScopeFor$Solvely_v3_0_6_11_27_00_41_release);
            }
        };
        scheduled = runnable2;
        m().postDelayed(runnable2, 300L);
    }

    @Nullable
    public final Scope scopeFor$Solvely_v3_0_6_11_27_00_41_release(@NotNull String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (StringsKt.isBlank(uid) || !UserManager.INSTANCE.isRealLoggedIn()) {
            return null;
        }
        return new Scope(uid, AppWebUrls.INSTANCE.h5Origin(AppConstantInfo.INSTANCE.getNetEnvironment()), LanguageUtil.INSTANCE.getLanguage());
    }

    public final boolean shouldStart$Solvely_v3_0_6_11_27_00_41_release(@NotNull Scope context, long now, @NotNull Set<Scope> completed2, @Nullable Scope active2, @Nullable Long lastAttempt) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(completed2, "completed");
        return (completed2.contains(context) || Intrinsics.areEqual(active2, context) || (lastAttempt != null && now - lastAttempt.longValue() < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL)) ? false : true;
    }

    public final WebPageExtension t(WebEngine engine, Scope context) {
        return new AppHomePrefetcher$prefetchProtocol$1(context, engine);
    }

    public final void v(Context appContext, final Scope context) {
        if (q() && Intrinsics.areEqual(scopeFor$Solvely_v3_0_6_11_27_00_41_release(context.getUid()), context)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Set<Scope> set = completed;
            Scope scope = active;
            Map<Scope, Long> map = attemptedAt;
            if (shouldStart$Solvely_v3_0_6_11_27_00_41_release(context, jElapsedRealtime, set, scope, map.get(context)) && WebViewFeature.isFeatureSupported("DOCUMENT_START_SCRIPT") && WebViewFeature.isFeatureSupported("WEB_MESSAGE_LISTENER")) {
                if (active != null) {
                    cancel("context_changed");
                }
                map.put(context, Long.valueOf(jElapsedRealtime));
                active = context;
                WebPageContainer webPageContainer = new WebPageContainer(appContext, ProcessLifecycleOwner.Companion.get(), null, WebPagePurpose.PREFETCH, null, null, new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.f
                    public final Object invoke(Object obj, Object obj2) {
                        return Boolean.valueOf(AppHomePrefetcher.x(context, (WebEngine) obj, (Function0) obj2));
                    }
                }, new Function1() { // from class: com.mathsolvenow.panda.ui.appweb.g
                    public final Object invoke(Object obj) {
                        return AppHomePrefetcher.z(context, (WebEngine) obj);
                    }
                }, new Function1() { // from class: com.mathsolvenow.panda.ui.appweb.h
                    public final Object invoke(Object obj) {
                        return AppHomePrefetcher.w(context, (WebPageState) obj);
                    }
                }, 52, null);
                container = webPageContainer;
                m().postDelayed(n(), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
                webPageContainer.start();
            }
        }
    }
}
