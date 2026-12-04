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
import org.json.JSONObject;

/* JADX INFO: compiled from: TeXViewV3.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0006\u001a\u00020\u0003H\u0007J\b\u0010\u0007\u001a\u00020\u0003H\u0007J\b\u0010\b\u001a\u00020\u0003H\u0007J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0007J8\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u000bH\u0007J&\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0007J\b\u0010\u0016\u001a\u00020\u0003H\u0007J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¨\u0006\u001f"}, d2 = {"com/mathsolvenow/panda/app/util/TeXViewV3$setupJavascriptInterface$1", "", "postMessage", "", "messageJson", "", "onReady", "onStepComplete", "onTypingComplete", "onHeightChange", "height", "", "onStepAsk", "qid", "stepId", CampaignEx.JSON_KEY_TITLE, "content", "stepHeight", "onStepAskClick", "titleStepId", "titleContent", "contentStepId", "onReAnswerClick", "onPerformanceMark", RewardPlus.NAME, "timeMs", "", "onScrollBoundaryChanged", "isAtTop", "", "isAtBottom", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeXViewV3$setupJavascriptInterface$1 {
    public final /* synthetic */ TeXViewV3 a;

    public TeXViewV3$setupJavascriptInterface$1(TeXViewV3 teXViewV3) {
        this.a = teXViewV3;
    }

    public static final void l(TeXViewV3 teXViewV3, int i) {
        TeXViewV3.Callback callback = teXViewV3.getCallback();
        if (callback != null) {
            callback.onHeightChange(i);
        }
    }

    public static final void m(TeXViewV3 teXViewV3) {
        TeXViewV3.Callback callback = teXViewV3.getCallback();
        if (callback != null) {
            callback.onReAnswerClick();
        }
    }

    public static final void n(TeXViewV3 teXViewV3) {
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "兼容 onReady 回调，已准备好");
        teXViewV3.isReady.set(true);
        teXViewV3.g();
        TeXViewV3.Callback callback = teXViewV3.getCallback();
        if (callback != null) {
            callback.onReady();
        }
    }

    public static final void o(TeXViewV3 teXViewV3, boolean z, boolean z2) {
        TeXViewV3.Callback callback = teXViewV3.getCallback();
        if (callback != null) {
            callback.onScrollBoundaryChanged(z, z2);
        }
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "📜 [Scroll] 边界状态变化: isAtTop=" + z + ", isAtBottom=" + z2);
    }

    public static final void p(TeXViewV3 teXViewV3, String str, String str2, String str3, String str4, int i) {
        TeXViewV3.Callback callback = teXViewV3.getCallback();
        if (callback != null) {
            callback.onStepAsk(str, str2, str3, str4, i);
        }
    }

    public static final void q(String str, String str2, TeXViewV3 teXViewV3, String str3) {
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "onStepAskClick: titleStepId=" + str + ", contentStepId=" + str2);
        TeXViewV3.Callback callback = teXViewV3.getCallback();
        if (callback != null) {
            callback.onStepAskClick(str, str3, str2);
        }
    }

    public static final void r(TeXViewV3 teXViewV3) {
        TeXViewV3.Callback callback = teXViewV3.getCallback();
        if (callback != null) {
            callback.onStepComplete();
        }
    }

    public static final void s(TeXViewV3 teXViewV3) {
        teXViewV3.setTypingRendering(false);
        TeXViewV3.Callback callback = teXViewV3.getCallback();
        if (callback != null) {
            callback.onTypingComplete();
        }
    }

    public static final void t(TeXViewV3 teXViewV3) {
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "markdown-renderer onReady，已准备好");
        teXViewV3.isReady.set(true);
        teXViewV3.g();
        TeXViewV3.Callback callback = teXViewV3.getCallback();
        if (callback != null) {
            callback.onReady();
        }
    }

    public static final void u(TeXViewV3 teXViewV3, JSONObject jSONObject) {
        teXViewV3.setTypingRendering(false);
        TeXViewV3.Callback callback = teXViewV3.getCallback();
        if (callback != null) {
            callback.onHeightChange(jSONObject.optInt("height", 0));
        }
    }

    public static final void v(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("error");
        LogUtils.INSTANCE.debugInfo("TeXViewV3", "markdown render error: " + strOptString);
        FirebaseLogger.INSTANCE.logEvent("texView_console_error", MapsKt.mapOf(TuplesKt.to("error", strOptString)));
    }

    @JavascriptInterface
    public final void onHeightChange(final int height) {
        final TeXViewV3 teXViewV3 = this.a;
        teXViewV3.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.n1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV3$setupJavascriptInterface$1.l(teXViewV3, height);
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
        logUtils.debugInfo("TeXViewV3", "⏱️ [Perf] " + name + ": " + str + "ms");
        if (timeMs > 3000.0d) {
            FirebaseLogger.INSTANCE.logEvent("webview_perf_slow", MapsKt.mapOf(new Pair[]{TuplesKt.to("mark", name), TuplesKt.to("time_ms", Integer.valueOf((int) timeMs))}));
        }
    }

    @JavascriptInterface
    public final void onReAnswerClick() {
        final TeXViewV3 teXViewV3 = this.a;
        teXViewV3.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.r1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV3$setupJavascriptInterface$1.m(teXViewV3);
            }
        });
    }

    @JavascriptInterface
    public final void onReady() {
        final TeXViewV3 teXViewV3 = this.a;
        teXViewV3.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.k1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV3$setupJavascriptInterface$1.n(teXViewV3);
            }
        });
    }

    @JavascriptInterface
    public final void onScrollBoundaryChanged(final boolean isAtTop, final boolean isAtBottom) {
        final TeXViewV3 teXViewV3 = this.a;
        teXViewV3.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.s1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV3$setupJavascriptInterface$1.o(teXViewV3, isAtTop, isAtBottom);
            }
        });
    }

    @JavascriptInterface
    public final void onStepAsk(final String qid, final String stepId, final String title, final String content, final int stepHeight) {
        final TeXViewV3 teXViewV3 = this.a;
        teXViewV3.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.t1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV3$setupJavascriptInterface$1.p(teXViewV3, qid, stepId, title, content, stepHeight);
            }
        });
    }

    @JavascriptInterface
    public final void onStepAskClick(final String titleStepId, final String titleContent, final String contentStepId) {
        final TeXViewV3 teXViewV3 = this.a;
        teXViewV3.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.q1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV3$setupJavascriptInterface$1.q(titleStepId, contentStepId, teXViewV3, titleContent);
            }
        });
    }

    @JavascriptInterface
    public final void onStepComplete() {
        final TeXViewV3 teXViewV3 = this.a;
        teXViewV3.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.o1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV3$setupJavascriptInterface$1.r(teXViewV3);
            }
        });
    }

    @JavascriptInterface
    public final void onTypingComplete() {
        final TeXViewV3 teXViewV3 = this.a;
        teXViewV3.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.p1
            @Override // java.lang.Runnable
            public final void run() {
                TeXViewV3$setupJavascriptInterface$1.s(teXViewV3);
            }
        });
    }

    @JavascriptInterface
    public final void postMessage(String messageJson) {
        Intrinsics.checkNotNullParameter(messageJson, "messageJson");
        try {
            JSONObject jSONObject = new JSONObject(messageJson);
            String strOptString = jSONObject.optString("type");
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("payload");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            if (strOptString != null) {
                int iHashCode = strOptString.hashCode();
                if (iHashCode == -1651626478) {
                    if (strOptString.equals("renderError")) {
                        this.a.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.m1
                            @Override // java.lang.Runnable
                            public final void run() {
                                TeXViewV3$setupJavascriptInterface$1.v(jSONObjectOptJSONObject);
                            }
                        });
                    }
                } else {
                    if (iHashCode == -1338265852) {
                        if (strOptString.equals("onReady")) {
                            final TeXViewV3 teXViewV3 = this.a;
                            teXViewV3.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.j1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TeXViewV3$setupJavascriptInterface$1.t(teXViewV3);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    if (iHashCode == 650387341 && strOptString.equals("heightChanged")) {
                        final TeXViewV3 teXViewV4 = this.a;
                        teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.l1
                            @Override // java.lang.Runnable
                            public final void run() {
                                TeXViewV3$setupJavascriptInterface$1.u(teXViewV4, jSONObjectOptJSONObject);
                            }
                        });
                    }
                }
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("TeXViewV3", "TeXViewH5Bridge postMessage parse error: " + e.getMessage());
        }
    }
}
