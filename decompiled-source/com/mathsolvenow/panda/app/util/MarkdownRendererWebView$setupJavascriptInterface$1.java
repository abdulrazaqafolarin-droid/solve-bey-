package com.mathsolvenow.panda.app.util;

import android.webkit.JavascriptInterface;
import com.mathsolvenow.libbase.util.LogUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: MarkdownRendererWebView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"com/mathsolvenow/panda/app/util/MarkdownRendererWebView$setupJavascriptInterface$1", "", "postMessage", "", "messageJson", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MarkdownRendererWebView$setupJavascriptInterface$1 {
    public final /* synthetic */ MarkdownRendererWebView a;

    public MarkdownRendererWebView$setupJavascriptInterface$1(MarkdownRendererWebView markdownRendererWebView) {
        this.a = markdownRendererWebView;
    }

    public static final void d(MarkdownRendererWebView markdownRendererWebView) {
        markdownRendererWebView.bridgeReady.set(true);
        markdownRendererWebView.a();
    }

    public static final void e(MarkdownRendererWebView markdownRendererWebView, JSONObject jSONObject) {
        MarkdownRendererWebView.Callback callback = markdownRendererWebView.getCallback();
        if (callback != null) {
            callback.onHeightChanged(jSONObject.optInt("height", 0));
        }
    }

    public static final void f(MarkdownRendererWebView markdownRendererWebView, JSONObject jSONObject) {
        MarkdownRendererWebView.Callback callback = markdownRendererWebView.getCallback();
        if (callback != null) {
            String strOptString = jSONObject.optString("error");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            callback.onRenderError(strOptString);
        }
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
                        final MarkdownRendererWebView markdownRendererWebView = this.a;
                        markdownRendererWebView.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.k
                            @Override // java.lang.Runnable
                            public final void run() {
                                MarkdownRendererWebView$setupJavascriptInterface$1.f(markdownRendererWebView, jSONObjectOptJSONObject);
                            }
                        });
                        return;
                    }
                    return;
                }
                if (iHashCode == -1338265852) {
                    if (strOptString.equals("onReady")) {
                        final MarkdownRendererWebView markdownRendererWebView2 = this.a;
                        markdownRendererWebView2.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.i
                            @Override // java.lang.Runnable
                            public final void run() {
                                MarkdownRendererWebView$setupJavascriptInterface$1.d(markdownRendererWebView2);
                            }
                        });
                        return;
                    }
                    return;
                }
                if (iHashCode == 650387341 && strOptString.equals("heightChanged")) {
                    final MarkdownRendererWebView markdownRendererWebView3 = this.a;
                    markdownRendererWebView3.post(new Runnable() { // from class: com.mathsolvenow.panda.app.util.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            MarkdownRendererWebView$setupJavascriptInterface$1.e(markdownRendererWebView3, jSONObjectOptJSONObject);
                        }
                    });
                }
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("MarkdownRendererWebView", "postMessage parse error: " + e.getMessage());
        }
    }
}
