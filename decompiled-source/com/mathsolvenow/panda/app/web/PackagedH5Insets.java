package com.mathsolvenow.panda.app.web;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.mathsolvenow.panda.app.util.NotchModeUtil;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PackagedH5Insets.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010!\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/mathsolvenow/panda/app/web/PackagedH5Insets;", "", "Landroid/webkit/WebView;", "web", "Lkotlin/Function1;", "", "", "onTopChanged", "<init>", "(Landroid/webkit/WebView;Lkotlin/jvm/functions/Function1;)V", "attach", "()V", "", "url", "pageUrl", "(Ljava/lang/String;)Ljava/lang/String;", "topInset", "()I", "dispose", "a", "Landroid/webkit/WebView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "Landroid/view/View;", "c", "Landroid/view/View;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "initialLeft", "e", "initialRight", "f", "initialBottom", "Landroidx/core/view/WindowInsetsCompat;", "g", "Landroidx/core/view/WindowInsetsCompat;", "latestInsets", "h", "Ljava/lang/Integer;", "top", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPackagedH5Insets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PackagedH5Insets.kt\ncom/mathsolvenow/panda/app/web/PackagedH5Insets\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,69:1\n1#2:70\n157#3,8:71\n157#3,8:79\n*S KotlinDebug\n*F\n+ 1 PackagedH5Insets.kt\ncom/mathsolvenow/panda/app/web/PackagedH5Insets\n*L\n62#1:71,8\n30#1:79,8\n*E\n"})
public final class PackagedH5Insets {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WebView web;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, Unit> onTopChanged;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final View content;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int initialLeft;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int initialRight;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int initialBottom;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public WindowInsetsCompat latestInsets;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public Integer top;

    /* JADX WARN: Multi-variable type inference failed */
    public PackagedH5Insets(@NotNull WebView webView, @NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(webView, "web");
        Intrinsics.checkNotNullParameter(function1, "onTopChanged");
        this.web = webView;
        this.onTopChanged = function1;
        Object parent = webView.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            throw new IllegalStateException("包内 WebView 必须先加入容器");
        }
        this.content = view;
        this.initialLeft = view.getPaddingLeft();
        this.initialRight = view.getPaddingRight();
        this.initialBottom = view.getPaddingBottom();
    }

    public static final WindowInsetsCompat b(PackagedH5Insets packagedH5Insets, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        packagedH5Insets.latestInsets = windowInsetsCompat;
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars() | WindowInsetsCompat.Type.displayCutout() | WindowInsetsCompat.Type.ime());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        View view2 = packagedH5Insets.content;
        view2.setPadding(packagedH5Insets.initialLeft + insets.left, view2.getPaddingTop(), packagedH5Insets.initialRight + insets.right, packagedH5Insets.initialBottom + insets.bottom);
        int i = packagedH5Insets.topInset();
        Integer num = packagedH5Insets.top;
        if (num == null || i != num.intValue()) {
            packagedH5Insets.top = Integer.valueOf(i);
            packagedH5Insets.onTopChanged.invoke(Integer.valueOf(i));
        }
        return windowInsetsCompat.inset(insets.left, 0, insets.right, insets.bottom);
    }

    public final void attach() {
        ViewCompat.setOnApplyWindowInsetsListener(this.content, new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.app.web.h
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return PackagedH5Insets.b(this.a, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(this.content);
    }

    public final void dispose() {
        ViewCompat.setOnApplyWindowInsetsListener(this.content, (OnApplyWindowInsetsListener) null);
        View view = this.content;
        view.setPadding(this.initialLeft, view.getPaddingTop(), this.initialRight, this.initialBottom);
    }

    @NotNull
    public final String pageUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        int i = topInset();
        this.top = Integer.valueOf(i);
        String string = Uri.parse(url).buildUpon().appendQueryParameter("safeAreaTop", String.valueOf(i)).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final int topInset() {
        int statusBarHeight;
        Insets insets;
        WindowInsetsCompat rootWindowInsets = this.latestInsets;
        if (rootWindowInsets == null && (rootWindowInsets = ViewCompat.getRootWindowInsets(this.content)) == null) {
            rootWindowInsets = Build.VERSION.SDK_INT >= 30 ? WindowInsetsCompat.toWindowInsetsCompat(com.flyjingfish.openimagelib.utils.d.a(androidx.window.layout.c.a((WindowManager) this.web.getContext().getSystemService(WindowManager.class)))) : null;
        }
        if (rootWindowInsets == null || (insets = rootWindowInsets.getInsets(WindowInsetsCompat.Type.statusBars() | WindowInsetsCompat.Type.displayCutout())) == null) {
            NotchModeUtil notchModeUtil = NotchModeUtil.INSTANCE;
            Context context = this.web.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            statusBarHeight = notchModeUtil.getStatusBarHeight(context);
        } else {
            statusBarHeight = insets.top;
        }
        return PackagedH5InsetsKt.packagedH5TopInsetCssPixels(statusBarHeight, this.web.getResources().getDisplayMetrics().density);
    }
}
