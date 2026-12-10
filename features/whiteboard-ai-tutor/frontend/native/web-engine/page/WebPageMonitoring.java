package com.mathsolvenow.web.page;

import com.mathsolvenow.panda.ui.appweb.AppWebUrls;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebPageContainer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u0005\u0012&\b\u0002\u0010\u0010\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u000f\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u001e\u0010\u0016\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u001c\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J.\u0010\u001c\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u000f\u0012\u0004\u0012\u00020\f0\u000eHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ¤\u0001\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00060\u00052\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00020\u00052\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u00052&\b\u0002\u0010\u0010\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u000f\u0012\u0004\u0012\u00020\f0\u000eHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0014J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010\u0014R%\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0017R%\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b/\u0010-\u001a\u0004\b0\u0010\u0017R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u001aR#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u00058\u0006¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b5\u0010\u0017R5\u0010\u0010\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u000f\u0012\u0004\u0012\u00020\f0\u000e8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u001d¨\u00069"}, d2 = {"Lcom/mathsolvenow/web/page/WebPageMonitoring;", "", "", "initialScene", TtmlNode.ATTR_TTS_ORIGIN, "Lkotlin/Function1;", "", "trusted", "scene", "Lkotlin/Function0;", "", "activeMs", "", "visibility", "Lkotlin/Function2;", "", "report", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lkotlin/jvm/functions/Function1;", "component4", "component5", "()Lkotlin/jvm/functions/Function0;", "component6", "component7", "()Lkotlin/jvm/functions/Function2;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Lcom/mathsolvenow/web/page/WebPageMonitoring;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getInitialScene", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getOrigin", "c", "Lkotlin/jvm/functions/Function1;", "getTrusted", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getScene", "e", "Lkotlin/jvm/functions/Function0;", "getActiveMs", "f", "getVisibility", "g", "Lkotlin/jvm/functions/Function2;", "getReport", "web-page_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WebPageMonitoring {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String initialScene;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String origin;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<String, Boolean> trusted;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<String, String> scene;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final Function0<Long> activeMs;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Boolean, Unit> visibility;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<String, Map<String, ? extends Object>, Unit> report;

    public WebPageMonitoring() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WebPageMonitoring copy$default(WebPageMonitoring webPageMonitoring, String str, String str2, Function1 function1, Function1 function2, Function0 function0, Function1 function3, Function2 function4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webPageMonitoring.initialScene;
        }
        if ((i & 2) != 0) {
            str2 = webPageMonitoring.origin;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            function1 = webPageMonitoring.trusted;
        }
        Function1 function5 = function1;
        if ((i & 8) != 0) {
            function2 = webPageMonitoring.scene;
        }
        Function1 function6 = function2;
        if ((i & 16) != 0) {
            function0 = webPageMonitoring.activeMs;
        }
        Function0 function7 = function0;
        if ((i & 32) != 0) {
            function3 = webPageMonitoring.visibility;
        }
        Function1 function8 = function3;
        if ((i & 64) != 0) {
            function4 = webPageMonitoring.report;
        }
        return webPageMonitoring.copy(str, str3, function5, function6, function7, function8, function4);
    }

    public static final boolean e(String str, String str2) {
        return MessageBridgeMounter.INSTANCE.sameOrigin$web_page_release(str2, str);
    }

    public static final Unit g(boolean z) {
        return Unit.INSTANCE;
    }

    public static final Unit h(String str, Map map) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(map, "<unused var>");
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInitialScene() {
        return this.initialScene;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    @NotNull
    public final Function1<String, Boolean> component3() {
        return this.trusted;
    }

    @NotNull
    public final Function1<String, String> component4() {
        return this.scene;
    }

    @Nullable
    public final Function0<Long> component5() {
        return this.activeMs;
    }

    @NotNull
    public final Function1<Boolean, Unit> component6() {
        return this.visibility;
    }

    @NotNull
    public final Function2<String, Map<String, ? extends Object>, Unit> component7() {
        return this.report;
    }

    @NotNull
    public final WebPageMonitoring copy(@NotNull String initialScene, @NotNull String origin, @NotNull Function1<? super String, Boolean> trusted, @NotNull Function1<? super String, String> scene, @Nullable Function0<Long> activeMs, @NotNull Function1<? super Boolean, Unit> visibility, @NotNull Function2<? super String, ? super Map<String, ? extends Object>, Unit> report) {
        Intrinsics.checkNotNullParameter(initialScene, "initialScene");
        Intrinsics.checkNotNullParameter(origin, TtmlNode.ATTR_TTS_ORIGIN);
        Intrinsics.checkNotNullParameter(trusted, "trusted");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(report, "report");
        return new WebPageMonitoring(initialScene, origin, trusted, scene, activeMs, visibility, report);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebPageMonitoring)) {
            return false;
        }
        WebPageMonitoring webPageMonitoring = (WebPageMonitoring) other;
        return Intrinsics.areEqual(this.initialScene, webPageMonitoring.initialScene) && Intrinsics.areEqual(this.origin, webPageMonitoring.origin) && Intrinsics.areEqual(this.trusted, webPageMonitoring.trusted) && Intrinsics.areEqual(this.scene, webPageMonitoring.scene) && Intrinsics.areEqual(this.activeMs, webPageMonitoring.activeMs) && Intrinsics.areEqual(this.visibility, webPageMonitoring.visibility) && Intrinsics.areEqual(this.report, webPageMonitoring.report);
    }

    @Nullable
    public final Function0<Long> getActiveMs() {
        return this.activeMs;
    }

    @NotNull
    public final String getInitialScene() {
        return this.initialScene;
    }

    @NotNull
    public final String getOrigin() {
        return this.origin;
    }

    @NotNull
    public final Function2<String, Map<String, ? extends Object>, Unit> getReport() {
        return this.report;
    }

    @NotNull
    public final Function1<String, String> getScene() {
        return this.scene;
    }

    @NotNull
    public final Function1<String, Boolean> getTrusted() {
        return this.trusted;
    }

    @NotNull
    public final Function1<Boolean, Unit> getVisibility() {
        return this.visibility;
    }

    public int hashCode() {
        int iHashCode = ((((((this.initialScene.hashCode() * 31) + this.origin.hashCode()) * 31) + this.trusted.hashCode()) * 31) + this.scene.hashCode()) * 31;
        Function0<Long> function0 = this.activeMs;
        return ((((iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31) + this.visibility.hashCode()) * 31) + this.report.hashCode();
    }

    @NotNull
    public String toString() {
        return "WebPageMonitoring(initialScene=" + this.initialScene + ", origin=" + this.origin + ", trusted=" + this.trusted + ", scene=" + this.scene + ", activeMs=" + this.activeMs + ", visibility=" + this.visibility + ", report=" + this.report + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebPageMonitoring(@NotNull String str, @NotNull String str2, @NotNull Function1<? super String, Boolean> function1, @NotNull Function1<? super String, String> function2, @Nullable Function0<Long> function0, @NotNull Function1<? super Boolean, Unit> function3, @NotNull Function2<? super String, ? super Map<String, ? extends Object>, Unit> function4) {
        Intrinsics.checkNotNullParameter(str, "initialScene");
        Intrinsics.checkNotNullParameter(str2, TtmlNode.ATTR_TTS_ORIGIN);
        Intrinsics.checkNotNullParameter(function1, "trusted");
        Intrinsics.checkNotNullParameter(function2, "scene");
        Intrinsics.checkNotNullParameter(function3, "visibility");
        Intrinsics.checkNotNullParameter(function4, "report");
        this.initialScene = str;
        this.origin = str2;
        this.trusted = function1;
        this.scene = function2;
        this.activeMs = function0;
        this.visibility = function3;
        this.report = function4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WebPageMonitoring(final String str, String str2, Function1 function1, Function1 function2, Function0 function0, Function1 function3, Function2 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? "web" : str;
        final String str3 = (i & 2) != 0 ? AppWebUrls.H5_ORIGIN_PROD : str2;
        this(str, str3, (i & 4) != 0 ? new Function1() { // from class: com.mathsolvenow.web.page.p
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WebPageMonitoring.e(str3, (String) obj));
            }
        } : function1, (i & 8) != 0 ? new Function1() { // from class: com.mathsolvenow.web.page.q
            public final Object invoke(Object obj) {
                return WebPageMonitoring.f(str, (String) obj);
            }
        } : function2, (i & 16) != 0 ? null : function0, (i & 32) != 0 ? new Function1() { // from class: com.mathsolvenow.web.page.s
            public final Object invoke(Object obj) {
                return WebPageMonitoring.g(((Boolean) obj).booleanValue());
            }
        } : function3, (i & 64) != 0 ? new Function2() { // from class: com.mathsolvenow.web.page.t
            public final Object invoke(Object obj, Object obj2) {
                return WebPageMonitoring.h((String) obj, (Map) obj2);
            }
        } : function4);
    }

    public static final String f(String str, String str2) {
        return str;
    }
}
