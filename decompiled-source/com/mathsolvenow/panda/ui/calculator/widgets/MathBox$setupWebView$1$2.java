package com.mathsolvenow.panda.ui.calculator.widgets;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.mathsolvenow.panda.ui.calculator.backend.MathModel;
import com.mathsolvenow.panda.ui.calculator.widgets.MathBox$setupWebView$1$2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MathBox.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"com/mathsolvenow/panda/ui/calculator/widgets/MathBox$setupWebView$1$2", "", "postMessage", "", "message", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MathBox$setupWebView$1$2 {
    public final /* synthetic */ MathBox a;

    public MathBox$setupWebView$1$2(MathBox mathBox) {
        this.a = mathBox;
    }

    public static final void b(MathBox mathBox, String str) {
        MathModel mathModel = mathBox.getMathModel();
        if (mathModel != null) {
            mathModel.updateExpression(str);
        }
        MathModel mathModel2 = mathBox.getMathModel();
        if (mathModel2 != null) {
            mathModel2.calcNumber();
        }
    }

    @JavascriptInterface
    public final void postMessage(final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        WebView webView = this.a.webView;
        if (webView != null) {
            final MathBox mathBox = this.a;
            webView.post(new Runnable() { // from class: f1.g
                @Override // java.lang.Runnable
                public final void run() {
                    MathBox$setupWebView$1$2.b(mathBox, message);
                }
            });
        }
    }
}
