package com.mathsolvenow.panda.app.util;

import android.webkit.JavascriptInterface;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: TeXViewV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0007J\b\u0010\u0004\u001a\u00020\u0003H\u0007J\b\u0010\u0005\u001a\u00020\u0003H\u0007J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0007J8\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\bH\u0007J&\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0007J\b\u0010\u0014\u001a\u00020\u0003H\u0007J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0007J \u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0007¨\u0006!"}, d2 = {"com/mathsolvenow/panda/app/util/TeXViewV2$setupJavascriptInterface$1", "", "onReady", "", "onStepComplete", "onTypingComplete", "onHeightChange", "height", "", "onStepAsk", "qid", "", "stepId", CampaignEx.JSON_KEY_TITLE, "content", "stepHeight", "onStepAskClick", "titleStepId", "titleContent", "contentStepId", "onReAnswerClick", "onPerformanceMark", RewardPlus.NAME, "timeMs", "", "onScrollBoundaryChanged", "isAtTop", "", "isAtBottom", "onContentHeightStatus", "exceedsMax", "contentHeight", "maxHeight", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeXViewV2$setupJavascriptInterface$1 {
    public final /* synthetic */ TeXViewV2 a;

    public TeXViewV2$setupJavascriptInterface$1(TeXViewV2 teXViewV2) {
        this.a = teXViewV2;
    }

    public static final void j(TeXViewV2 teXViewV2, boolean z, int i, int i2) {
        teXViewV2.contentHeightExceedsMax = z;
        LogUtils.INSTANCE.debugInfo("TeXViewV2", "📏 [onContentHeightStatus] JS回调 - exceedsMax=" + z + ", contentHeight=" + i + ", maxHeight=" + i2 + ", 需要内部滚动=" + z);
        if (z) {
            teXViewV2.setVerticalScrollBarEnabled(true);
        }
    }

    public static final void k(TeXViewV2 teXViewV2, int i) {
        TeXViewV2.Callback callback = teXViewV2.getCallback();
        if (callback != null) {
            callback.onHeightChange(i);
        }
    }

    public static final void l(TeXViewV2 teXViewV2) {
        TeXViewV2.Callback callback = teXViewV2.getCallback();
        if (callback != null) {
            callback.onReAnswerClick();
        }
    }

    public static final void m(TeXViewV2 teXViewV2) {
        teXViewV2.isReady.set(true);
        teXViewV2.d();
        TeXViewV2.Callback callback = teXViewV2.getCallback();
        if (callback != null) {
            callback.onReady();
        }
    }

    public static final void n(TeXViewV2 teXViewV2, boolean z, boolean z2) {
        teXViewV2.scrollIsAtTop = z;
        teXViewV2.scrollIsAtBottom = z2;
        teXViewV2.autoScrollEnabled = true;
        LogUtils.INSTANCE.debugInfo("TeXViewV2", "📜 [Scroll] 边界状态: isAtTop=" + z + ", isAtBottom=" + z2);
    }

    public static final void o(TeXViewV2 teXViewV2, String str, String str2, String str3, String str4, int i) {
        TeXViewV2.Callback callback = teXViewV2.getCallback();
        if (callback != null) {
            callback.onStepAsk(str, str2, str3, str4, i);
        }
    }

    public static final void p(String str, String str2, TeXViewV2 teXViewV2, String str3) {
        LogUtils.INSTANCE.debugInfo("TeXViewV2", "onStepAskClick: titleStepId=" + str + ", contentStepId=" + str2);
        TeXViewV2.Callback callback = teXViewV2.getCallback();
        if (callback != null) {
            callback.onStepAskClick(str, str3, str2);
        }
    }

    public static final void q(TeXViewV2 teXViewV2) {
        TeXViewV2.Callback callback = teXViewV2.getCallback();
        if (callback != null) {
            callback.onStepComplete();
        }
    }

    public static final void r(TeXViewV2 teXViewV2) {
        teXViewV2.setTypingRendering(false);
        TeXViewV2.Callback callback = teXViewV2.getCallback();
        if (callback != null) {
            callback.onTypingComplete();
        }
    }

    @JavascriptInterface
    public final void onContentHeightStatus(final boolean exceedsMax, final int contentHeight, final int maxHeight) {
        final TeXViewV2 teXViewV2 = this.a;
        teXViewV2.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.b1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV2$setupJavascriptInterface$1.j(teXViewV2, exceedsMax, contentHeight, maxHeight);
            }
        });
    }

    @JavascriptInterface
    public final void onHeightChange(final int height) {
        final TeXViewV2 teXViewV2 = this.a;
        teXViewV2.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.e1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV2$setupJavascriptInterface$1.k(teXViewV2, height);
            }
        });
    }

    @JavascriptInterface
    public final void onPerformanceMark(String name, double timeMs) {
        Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
        LogUtils logUtils = LogUtils.INSTANCE;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(timeMs)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        logUtils.debugInfo("TeXViewV2", "⏱️ [Perf] " + name + ": " + str + "ms");
        if (timeMs > 3000.0d) {
            FirebaseLogger.INSTANCE.logEvent("webview_perf_slow", MapsKt.mapOf(new Pair[]{TuplesKt.to("mark", name), TuplesKt.to("time_ms", Integer.valueOf((int) timeMs))}));
        }
    }

    @JavascriptInterface
    public final void onReAnswerClick() {
        final TeXViewV2 teXViewV2 = this.a;
        teXViewV2.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.f1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV2$setupJavascriptInterface$1.l(teXViewV2);
            }
        });
    }

    @JavascriptInterface
    public final void onReady() {
        final TeXViewV2 teXViewV2 = this.a;
        teXViewV2.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.x0
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV2$setupJavascriptInterface$1.m(teXViewV2);
            }
        });
    }

    @JavascriptInterface
    public final void onScrollBoundaryChanged(final boolean isAtTop, final boolean isAtBottom) {
        final TeXViewV2 teXViewV2 = this.a;
        teXViewV2.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.c1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV2$setupJavascriptInterface$1.n(teXViewV2, isAtTop, isAtBottom);
            }
        });
    }

    @JavascriptInterface
    public final void onStepAsk(final String qid, final String stepId, final String title, final String content, final int stepHeight) {
        final TeXViewV2 teXViewV2 = this.a;
        teXViewV2.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.a1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV2$setupJavascriptInterface$1.o(teXViewV2, qid, stepId, title, content, stepHeight);
            }
        });
    }

    @JavascriptInterface
    public final void onStepAskClick(final String titleStepId, final String titleContent, final String contentStepId) {
        final TeXViewV2 teXViewV2 = this.a;
        teXViewV2.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.d1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV2$setupJavascriptInterface$1.p(titleStepId, contentStepId, teXViewV2, titleContent);
            }
        });
    }

    @JavascriptInterface
    public final void onStepComplete() {
        final TeXViewV2 teXViewV2 = this.a;
        teXViewV2.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.z0
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV2$setupJavascriptInterface$1.q(teXViewV2);
            }
        });
    }

    @JavascriptInterface
    public final void onTypingComplete() {
        final TeXViewV2 teXViewV2 = this.a;
        teXViewV2.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.y0
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV2$setupJavascriptInterface$1.r(teXViewV2);
            }
        });
    }
}
