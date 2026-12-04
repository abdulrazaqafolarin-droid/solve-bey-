package com.mathsolvenow.panda.ui.calculator.widgets;

import android.animation.ValueAnimator;
import android.webkit.WebView;
import androidx.lifecycle.ViewModel;
import com.mathsolvenow.panda.ui.calculator.widgets.MathBoxController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MathBox.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u0011\u001a\u00020\tJ\u000e\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\rJ\u0006\u0010\u0014\u001a\u00020\tJ\u0006\u0010\u0015\u001a\u00020\tJ\u000e\u0010\u0016\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/ui/calculator/widgets/MathBoxController;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "webViewController", "Landroid/webkit/WebView;", "clearAnimationController", "Landroid/animation/ValueAnimator;", "setWebViewController", "", "controller", "addExpression", "msg", "", "isOperator", "", "addString", "equal", "addKey", "key", "deleteExpression", "deleteAllExpression", "setClearAnimationController", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MathBoxController extends ViewModel {

    @Nullable
    private ValueAnimator clearAnimationController;

    @Nullable
    private WebView webViewController;

    public static /* synthetic */ void addExpression$default(MathBoxController mathBoxController, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        mathBoxController.addExpression(str, z);
    }

    public static final void g(WebView webView, String str) {
        webView.evaluateJavascript(str, null);
    }

    public static final void h(WebView webView, String str) {
        webView.evaluateJavascript(str, null);
    }

    public static final void i(WebView webView, String str) {
        webView.evaluateJavascript(str, null);
    }

    public static final void j(WebView webView, String str) {
        webView.evaluateJavascript(str, null);
    }

    public static final void k(WebView webView, String str) {
        webView.evaluateJavascript(str, null);
    }

    public static final void l(WebView webView, String str) {
        webView.evaluateJavascript(str, null);
    }

    public final void addExpression(@NotNull String msg, boolean isOperator) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        final WebView webView = this.webViewController;
        if (webView != null) {
            final String str = "addCmd('" + msg + "', {isOperator: " + isOperator + "})";
            webView.post(new Runnable() { // from class: f1.h
                @Override // java.lang.Runnable
                public final void run() {
                    MathBoxController.g(webView, str);
                }
            });
            addKey("Left");
            addKey("Right");
        }
    }

    public final void addKey(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        final WebView webView = this.webViewController;
        if (webView != null) {
            final String str = "simulateKey('" + key + "')";
            webView.post(new Runnable() { // from class: f1.l
                @Override // java.lang.Runnable
                public final void run() {
                    MathBoxController.h(webView, str);
                }
            });
        }
    }

    public final void addString(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        final WebView webView = this.webViewController;
        if (webView != null) {
            final String str = "addString('" + msg + "')";
            webView.post(new Runnable() { // from class: f1.j
                @Override // java.lang.Runnable
                public final void run() {
                    MathBoxController.i(webView, str);
                }
            });
            addKey("Left");
            addKey("Right");
        }
    }

    public final void deleteAllExpression() {
        final WebView webView = this.webViewController;
        if (webView != null) {
            final String str = "delAll()";
            webView.post(new Runnable() { // from class: f1.i
                @Override // java.lang.Runnable
                public final void run() {
                    MathBoxController.j(webView, str);
                }
            });
        }
    }

    public final void deleteExpression() {
        final WebView webView = this.webViewController;
        if (webView != null) {
            final String str = "delString()";
            webView.post(new Runnable() { // from class: f1.m
                @Override // java.lang.Runnable
                public final void run() {
                    MathBoxController.k(webView, str);
                }
            });
        }
    }

    public final void equal() {
        final WebView webView = this.webViewController;
        if (webView != null) {
            final String str = "equal()";
            webView.post(new Runnable() { // from class: f1.k
                @Override // java.lang.Runnable
                public final void run() {
                    MathBoxController.l(webView, str);
                }
            });
        }
    }

    public final void setClearAnimationController(@NotNull ValueAnimator controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.clearAnimationController = controller;
    }

    public final void setWebViewController(@NotNull WebView controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.webViewController = controller;
    }
}
