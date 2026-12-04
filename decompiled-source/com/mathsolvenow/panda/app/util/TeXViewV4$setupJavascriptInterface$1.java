package com.mathsolvenow.panda.app.util;

import android.webkit.JavascriptInterface;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TeXViewV4.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0007J\b\u0010\u0004\u001a\u00020\u0003H\u0007J\b\u0010\u0005\u001a\u00020\u0003H\u0007J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0007J8\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\bH\u0007J&\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0007J\b\u0010\u0014\u001a\u00020\u0003H\u0007J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0007J\b\u0010\u0019\u001a\u00020\u0003H\u0007J\b\u0010\u001a\u001a\u00020\u0003H\u0007J\b\u0010\u001b\u001a\u00020\u0003H\u0007J\b\u0010\u001c\u001a\u00020\u0003H\u0007J\b\u0010\u001d\u001a\u00020\u0003H\u0007J\b\u0010\u001e\u001a\u00020\u0003H\u0007J\b\u0010\u001f\u001a\u00020\u0003H\u0007J\b\u0010 \u001a\u00020\u0003H\u0007J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u000bH\u0007¨\u0006#"}, d2 = {"com/mathsolvenow/panda/app/util/TeXViewV4$setupJavascriptInterface$1", "", "onReady", "", "onStepComplete", "onTypingComplete", "onHeightChange", "height", "", "onStepAsk", "qid", "", "stepId", CampaignEx.JSON_KEY_TITLE, "content", "stepHeight", "onStepAskClick", "titleStepId", "titleContent", "contentStepId", "onReAnswerClick", "onScrollBoundaryChanged", "isAtTop", "", "isAtBottom", "onUpgradeVipClick", "onHelpfulSolutionYesClick", "onHelpfulSolutionNoClick", "onHelpfulSolutionTellClick", "onAskHistoryClick", "onHelpfulSolutionVisible", "onGraphTypingComplete", "onGraphLoadError", "onGraphFullScreenClick", "graphDataJson", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeXViewV4$setupJavascriptInterface$1 {
    public final /* synthetic */ TeXViewV4 a;

    public TeXViewV4$setupJavascriptInterface$1(TeXViewV4 teXViewV4) {
        this.a = teXViewV4;
    }

    public static final void A(TeXViewV4 teXViewV4) {
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onReAnswerClick();
        }
    }

    public static final void B(TeXViewV4 teXViewV4) {
        if (teXViewV4.compatModeEnabled.get()) {
            LogUtils.INSTANCE.debugInfo("teXView4", "onReady 忽略（compat 模式已启用）");
            return;
        }
        LogUtils.INSTANCE.debugInfo("teXView4", "onReady 回调，已准备好，主线程，真正执行");
        teXViewV4.isReady.set(true);
        teXViewV4.o();
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onReady();
        }
    }

    public static final void C(TeXViewV4 teXViewV4, boolean z, boolean z2) {
        teXViewV4.scrollIsAtTop = z;
        teXViewV4.scrollIsAtBottom = z2;
        LogUtils.INSTANCE.debugInfo("teXView4", "📜 [Scroll] 边界状态: isAtTop=" + z + ", isAtBottom=" + z2);
    }

    public static final void D(TeXViewV4 teXViewV4, String str, String str2, String str3, String str4, int i) {
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onStepAsk(str, str2, str3, str4, i);
        }
    }

    public static final void E(String str, String str2, TeXViewV4 teXViewV4, String str3) {
        LogUtils.INSTANCE.debugInfo("teXView4", "onStepAskClick: titleStepId=" + str + ", contentStepId=" + str2);
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onStepAskClick(str, str3, str2);
        }
    }

    public static final void F(TeXViewV4 teXViewV4) {
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onStepComplete();
        }
    }

    public static final void G(TeXViewV4 teXViewV4) {
        teXViewV4.setTypingRendering(false);
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onTypingComplete();
        }
    }

    public static final void H(TeXViewV4 teXViewV4) {
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onUpgradeVipClick();
        }
    }

    public static final void r(TeXViewV4 teXViewV4) {
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onAskHistoryClick();
        }
    }

    public static final void s(TeXViewV4 teXViewV4, String str) {
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onGraphFullScreenClick(str);
        }
    }

    public static final void t(TeXViewV4 teXViewV4) {
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onGraphLoadError();
        }
    }

    public static final void u(TeXViewV4 teXViewV4) {
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onGraphTypingComplete();
        }
    }

    public static final void v(int i, TeXViewV4 teXViewV4) {
        if (i > 0) {
            teXViewV4.perfTracker.onFirstPaint();
        }
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onHeightChange(i);
        }
    }

    public static final void w(TeXViewV4 teXViewV4) {
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onHelpfulSolutionNoClick();
        }
    }

    public static final void x(TeXViewV4 teXViewV4) {
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onHelpfulSolutionTellClick();
        }
    }

    public static final void y(TeXViewV4 teXViewV4) {
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onHelpfulSolutionVisible();
        }
    }

    public static final void z(TeXViewV4 teXViewV4) {
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onHelpfulSolutionYesClick();
        }
    }

    @JavascriptInterface
    public final void onAskHistoryClick() {
        final TeXViewV4 teXViewV4 = this.a;
        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.h2
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV4$setupJavascriptInterface$1.r(teXViewV4);
            }
        });
    }

    @JavascriptInterface
    public final void onGraphFullScreenClick(final String graphDataJson) {
        Intrinsics.checkNotNullParameter(graphDataJson, "graphDataJson");
        LogUtils.INSTANCE.debugInfo("teXView4", "onGraphFullScreenClick native回调: graphDataJson=" + graphDataJson);
        final TeXViewV4 teXViewV4 = this.a;
        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.k2
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV4$setupJavascriptInterface$1.s(teXViewV4, graphDataJson);
            }
        });
    }

    @JavascriptInterface
    public final void onGraphLoadError() {
        final TeXViewV4 teXViewV4 = this.a;
        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.y1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV4$setupJavascriptInterface$1.t(teXViewV4);
            }
        });
    }

    @JavascriptInterface
    public final void onGraphTypingComplete() {
        final TeXViewV4 teXViewV4 = this.a;
        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.x1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV4$setupJavascriptInterface$1.u(teXViewV4);
            }
        });
    }

    @JavascriptInterface
    public final void onHeightChange(final int height) {
        final TeXViewV4 teXViewV4 = this.a;
        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.a2
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV4$setupJavascriptInterface$1.v(height, teXViewV4);
            }
        });
    }

    @JavascriptInterface
    public final void onHelpfulSolutionNoClick() {
        final TeXViewV4 teXViewV4 = this.a;
        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.d2
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV4$setupJavascriptInterface$1.w(teXViewV4);
            }
        });
    }

    @JavascriptInterface
    public final void onHelpfulSolutionTellClick() {
        final TeXViewV4 teXViewV4 = this.a;
        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.g2
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV4$setupJavascriptInterface$1.x(teXViewV4);
            }
        });
    }

    @JavascriptInterface
    public final void onHelpfulSolutionVisible() {
        LogUtils.INSTANCE.debugInfo("teXView4", "📜 onHelpfulSolutionVisible 底部view可见");
        final TeXViewV4 teXViewV4 = this.a;
        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.c2
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV4$setupJavascriptInterface$1.y(teXViewV4);
            }
        });
    }

    @JavascriptInterface
    public final void onHelpfulSolutionYesClick() {
        final TeXViewV4 teXViewV4 = this.a;
        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.j2
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV4$setupJavascriptInterface$1.z(teXViewV4);
            }
        });
    }

    @JavascriptInterface
    public final void onReAnswerClick() {
        final TeXViewV4 teXViewV4 = this.a;
        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.f2
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV4$setupJavascriptInterface$1.A(teXViewV4);
            }
        });
    }

    @JavascriptInterface
    public final void onReady() {
        if (this.a.compatModeEnabled.get()) {
            LogUtils.INSTANCE.debugInfo("teXView4", "onReady 回调被忽略（compat 模式已启用）");
            return;
        }
        LogUtils.INSTANCE.debugInfo("teXView4", "onReady 回调，已准备好");
        final TeXViewV4 teXViewV4 = this.a;
        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.i2
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV4$setupJavascriptInterface$1.B(teXViewV4);
            }
        });
    }

    @JavascriptInterface
    public final void onScrollBoundaryChanged(final boolean isAtTop, final boolean isAtBottom) {
        final TeXViewV4 teXViewV4 = this.a;
        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.z1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV4$setupJavascriptInterface$1.C(teXViewV4, isAtTop, isAtBottom);
            }
        });
    }

    @JavascriptInterface
    public final void onStepAsk(final String qid, final String stepId, final String title, final String content, final int stepHeight) {
        final TeXViewV4 teXViewV4 = this.a;
        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.e2
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV4$setupJavascriptInterface$1.D(teXViewV4, qid, stepId, title, content, stepHeight);
            }
        });
    }

    @JavascriptInterface
    public final void onStepAskClick(final String titleStepId, final String titleContent, final String contentStepId) {
        final TeXViewV4 teXViewV4 = this.a;
        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.b2
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV4$setupJavascriptInterface$1.E(titleStepId, contentStepId, teXViewV4, titleContent);
            }
        });
    }

    @JavascriptInterface
    public final void onStepComplete() {
        final TeXViewV4 teXViewV4 = this.a;
        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.l2
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV4$setupJavascriptInterface$1.F(teXViewV4);
            }
        });
    }

    @JavascriptInterface
    public final void onTypingComplete() {
        final TeXViewV4 teXViewV4 = this.a;
        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.w1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV4$setupJavascriptInterface$1.G(teXViewV4);
            }
        });
    }

    @JavascriptInterface
    public final void onUpgradeVipClick() {
        final TeXViewV4 teXViewV4 = this.a;
        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.v1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV4$setupJavascriptInterface$1.H(teXViewV4);
            }
        });
    }
}
