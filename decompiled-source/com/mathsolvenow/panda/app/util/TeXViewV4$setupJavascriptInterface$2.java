package com.mathsolvenow.panda.app.util;

import android.webkit.JavascriptInterface;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.VisualAnnotationAnalytics;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: TeXViewV4.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"com/mathsolvenow/panda/app/util/TeXViewV4$setupJavascriptInterface$2", "", "postMessage", "", "messageJson", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTeXViewV4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeXViewV4.kt\ncom/mathsolvenow/panda/app/util/TeXViewV4$setupJavascriptInterface$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1093:1\n1#2:1094\n*E\n"})
public final class TeXViewV4$setupJavascriptInterface$2 {
    public final /* synthetic */ TeXViewV4 a;

    public TeXViewV4$setupJavascriptInterface$2(TeXViewV4 teXViewV4) {
        this.a = teXViewV4;
    }

    public static final void j(TeXViewV4 teXViewV4) {
        LogUtils.INSTANCE.debugInfo("teXView4", "[TeXViewH5Bridge] onReady — React bridge 已就绪");
        teXViewV4.isReady.set(true);
        teXViewV4.o();
        teXViewV4.n();
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onReady();
        }
    }

    public static final void k(JSONObject jSONObject, TeXViewV4 teXViewV4) {
        int iOptInt = jSONObject.optInt("height", 0);
        if (iOptInt > 0) {
            teXViewV4.perfTracker.onFirstPaint();
        }
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onHeightChange(iOptInt);
        }
    }

    public static final void l(TeXViewV4 teXViewV4, JSONObject jSONObject) {
        teXViewV4.setTableScrolling(jSONObject.optBoolean("scrolling", false));
    }

    public static final void m(TeXViewV4 teXViewV4, JSONObject jSONObject) {
        teXViewV4.s(jSONObject);
    }

    public static final void n(TeXViewV4 teXViewV4, JSONObject jSONObject) {
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onScrollToOffset(RangesKt.coerceAtLeast((int) jSONObject.optDouble("top", 0.0d), 0), jSONObject.optBoolean("animated", false));
        }
    }

    public static final void o(TeXViewV4 teXViewV4, JSONObject jSONObject) {
        teXViewV4.t(jSONObject);
    }

    public static final void p(TeXViewV4 teXViewV4, JSONObject jSONObject) {
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            String strOptString = jSONObject.optString("key");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() <= 0) {
                strOptString = null;
            }
            String strOptString2 = jSONObject.optString(CampaignEx.JSON_KEY_TITLE);
            Intrinsics.checkNotNull(strOptString2);
            callback.onSectionTabClick(strOptString, strOptString2.length() > 0 ? strOptString2 : null);
        }
    }

    public static final void q(TeXViewV4 teXViewV4, JSONObject jSONObject) {
        TeXViewV4.Callback callback = teXViewV4.getCallback();
        if (callback != null) {
            callback.onH5Analytics(jSONObject);
        }
    }

    public static final void r(JSONObject jSONObject, TeXViewV4 teXViewV4) {
        TeXViewV4.Callback callback;
        LogUtils.INSTANCE.debugInfo("teXView4", "[TeXViewH5Bridge] graphAnalytics payload=" + jSONObject);
        String strOptString = jSONObject.optString("event");
        if (Intrinsics.areEqual(strOptString, "success")) {
            TeXViewV4.Callback callback2 = teXViewV4.getCallback();
            if (callback2 != null) {
                callback2.onGraphTypingComplete();
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(strOptString, VisualAnnotationAnalytics.RESULT_FAIL) || (callback = teXViewV4.getCallback()) == null) {
            return;
        }
        callback.onGraphLoadError();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JavascriptInterface
    public final void postMessage(String messageJson) {
        Intrinsics.checkNotNullParameter(messageJson, "messageJson");
        try {
            JSONObject jSONObject = new JSONObject(messageJson);
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("payload");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            LogUtils.INSTANCE.debugInfo("teXView4", "[TeXViewH5Bridge] postMessage：" + messageJson);
            String strOptString = jSONObject.optString("type");
            if (strOptString != null) {
                switch (strOptString.hashCode()) {
                    case -1693017210:
                        if (strOptString.equals("analytics")) {
                            final TeXViewV4 teXViewV4 = this.a;
                            teXViewV4.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.s2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TeXViewV4$setupJavascriptInterface$2.q(teXViewV4, jSONObjectOptJSONObject);
                                }
                            });
                        }
                        break;
                    case -1351902487:
                        if (strOptString.equals("onClick")) {
                            final TeXViewV4 teXViewV5 = this.a;
                            teXViewV5.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.o2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TeXViewV4$setupJavascriptInterface$2.m(teXViewV5, jSONObjectOptJSONObject);
                                }
                            });
                        }
                        break;
                    case -1338265852:
                        if (strOptString.equals("onReady")) {
                            final TeXViewV4 teXViewV6 = this.a;
                            teXViewV6.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.m2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TeXViewV4$setupJavascriptInterface$2.j(teXViewV6);
                                }
                            });
                        }
                        break;
                    case -1299859208:
                        if (strOptString.equals("sectionTabClick")) {
                            final TeXViewV4 teXViewV7 = this.a;
                            teXViewV7.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.r2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TeXViewV4$setupJavascriptInterface$2.p(teXViewV7, jSONObjectOptJSONObject);
                                }
                            });
                        }
                        break;
                    case -574651173:
                        if (strOptString.equals("scrollToOffset")) {
                            final TeXViewV4 teXViewV8 = this.a;
                            teXViewV8.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.p2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TeXViewV4$setupJavascriptInterface$2.n(teXViewV8, jSONObjectOptJSONObject);
                                }
                            });
                        }
                        break;
                    case 105871684:
                        if (strOptString.equals("onTap")) {
                            final TeXViewV4 teXViewV9 = this.a;
                            teXViewV9.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.q2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TeXViewV4$setupJavascriptInterface$2.o(teXViewV9, jSONObjectOptJSONObject);
                                }
                            });
                        }
                        break;
                    case 578986697:
                        if (strOptString.equals("setTableScrolling")) {
                            final TeXViewV4 teXViewV10 = this.a;
                            teXViewV10.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.u2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TeXViewV4$setupJavascriptInterface$2.l(teXViewV10, jSONObjectOptJSONObject);
                                }
                            });
                        }
                        break;
                    case 650387341:
                        if (strOptString.equals("heightChanged")) {
                            final TeXViewV4 teXViewV11 = this.a;
                            teXViewV11.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.n2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TeXViewV4$setupJavascriptInterface$2.k(jSONObjectOptJSONObject, teXViewV11);
                                }
                            });
                        }
                        break;
                    case 1968280024:
                        if (strOptString.equals("graphAnalytics")) {
                            final TeXViewV4 teXViewV12 = this.a;
                            teXViewV12.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.t2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TeXViewV4$setupJavascriptInterface$2.r(jSONObjectOptJSONObject, teXViewV12);
                                }
                            });
                        }
                        break;
                    default:
                        break;
                }
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("teXView4", "[TeXViewH5Bridge] postMessage 解析失败: " + e.getMessage());
        }
    }
}
