package com.mathsolvenow.panda.ui.calculator.widgets;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.webkit.WebSettingsCompat;
import androidx.webkit.WebViewFeature;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.ui.calculator.backend.MathModel;
import com.mathsolvenow.panda.ui.calculator.widgets.MathBox;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MathBox.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010!\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/mathsolvenow/panda/ui/calculator/widgets/MathBox;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/webkit/WebView;", "getWebView", "()Landroid/webkit/WebView;", "", "f", "()V", "", "isDark", "webView", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLandroid/webkit/WebView;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/webkit/WebView;Z)V", "c", "()Z", "a", "Landroid/webkit/WebView;", "Lcom/mathsolvenow/panda/ui/calculator/backend/MathModel;", "Lcom/mathsolvenow/panda/ui/calculator/backend/MathModel;", "getMathModel", "()Lcom/mathsolvenow/panda/ui/calculator/backend/MathModel;", "setMathModel", "(Lcom/mathsolvenow/panda/ui/calculator/backend/MathModel;)V", "mathModel", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MathBox extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public WebView webView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public MathModel mathModel;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MathBox(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void e(WebView webView, String str) {
        webView.evaluateJavascript(str, null);
    }

    public final void b(boolean isDark, WebView webView) {
        if (WebViewFeature.isFeatureSupported("ALGORITHMIC_DARKENING")) {
            WebSettingsCompat.setAlgorithmicDarkeningAllowed(webView.getSettings(), isDark);
        } else if (WebViewFeature.isFeatureSupported("FORCE_DARK")) {
            WebSettingsCompat.setForceDark(webView.getSettings(), isDark ? 2 : 0);
        } else {
            d(webView, isDark);
        }
    }

    public final boolean c() {
        return WebViewFeature.isFeatureSupported("ALGORITHMIC_DARKENING") || WebViewFeature.isFeatureSupported("FORCE_DARK");
    }

    public final void d(final WebView webView, boolean isDark) {
        try {
            final String str = "typeof setDarkMode==='function'&&setDarkMode(" + isDark + ")";
            webView.post(new Runnable() { // from class: f1.f
                @Override // java.lang.Runnable
                public final void run() {
                    MathBox.e(webView, str);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public final void f() {
        final WebView webView = new WebView(getContext());
        webView.setBackgroundColor(0);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient() { // from class: com.mathsolvenow.panda.ui.calculator.widgets.MathBox$setupWebView$1$1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
                Context context = webView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                boolean zIsDarkMode = appearanceManager.isDarkMode(context);
                if (view != null) {
                    MathBox mathBox = this;
                    if (mathBox.c()) {
                        return;
                    }
                    mathBox.d(view, zIsDarkMode);
                }
            }
        });
        webView.setWebChromeClient(new WebChromeClient());
        webView.addJavascriptInterface(new MathBox$setupWebView$1$2(this), "latexString");
        webView.addJavascriptInterface(new Object() { // from class: com.mathsolvenow.panda.ui.calculator.widgets.MathBox$setupWebView$1$3
            @JavascriptInterface
            public final void postMessage(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                MathModel mathModel = this.a.getMathModel();
                if (mathModel != null) {
                    mathModel.changeClearable(!Intrinsics.areEqual(message, "false"));
                }
            }
        }, "clearable");
        webView.loadUrl("file:///android_asset/html/homepage.html");
        AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
        Context context = webView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        b(appearanceManager.isDarkMode(context), webView);
        this.webView = webView;
        addView(webView);
    }

    @Nullable
    public final MathModel getMathModel() {
        return this.mathModel;
    }

    @Nullable
    public final WebView getWebView() {
        return this.webView;
    }

    public final void setMathModel(@Nullable MathModel mathModel) {
        this.mathModel = mathModel;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MathBox(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MathBox(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MathBox(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        f();
    }
}
