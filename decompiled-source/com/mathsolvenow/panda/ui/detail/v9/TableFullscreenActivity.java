package com.mathsolvenow.panda.ui.detail.v9;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.databinding.ActivityTableFullscreenBinding;
import com.mathsolvenow.panda.ui.detail.ActivityGraphModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TableFullscreenActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \"2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019R\u001b\u0010\u001e\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0019R\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/TableFullscreenActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/detail/ActivityGraphModel;", "Lcom/mathsolvenow/panda/databinding/ActivityTableFullscreenBinding;", "<init>", "()V", "", "landscape", "", "B", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "hasFocus", "onWindowFocusChanged", "onDestroy", "A", "", "v", "()Ljava/lang/String;", "u", "a", "Lkotlin/Lazy;", "w", "tableHtml", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "isLandscape", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TableFullscreenActivity extends BaseActivity<ActivityGraphModel, ActivityTableFullscreenBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy tableHtml = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.h4
        public final Object invoke() {
            return TableFullscreenActivity.C(this.a);
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean isLandscape;

    /* JADX INFO: compiled from: TableFullscreenActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/TableFullscreenActivity$Companion;", "", "<init>", "()V", "EXTRA_HTML", "", "TAG", "start", "", "context", "Landroid/content/Context;", "tableHtml", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void start(@NotNull Context context, @NotNull String tableHtml) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(tableHtml, "tableHtml");
            Intent intent = new Intent(context, (Class<?>) TableFullscreenActivity.class);
            intent.putExtra("tableHtml", tableHtml);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SourceLockedOrientationActivity"})
    private final void B(boolean landscape) {
        this.isLandscape = landscape;
        setRequestedOrientation(!landscape ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String C(TableFullscreenActivity tableFullscreenActivity) {
        String stringExtra = tableFullscreenActivity.getIntent().getStringExtra("tableHtml");
        return stringExtra == null ? "" : stringExtra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void x(TableFullscreenActivity tableFullscreenActivity, View view) {
        tableFullscreenActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void y(TableFullscreenActivity tableFullscreenActivity, View view) {
        tableFullscreenActivity.finish();
    }

    public static final void z(TableFullscreenActivity tableFullscreenActivity, View view) {
        tableFullscreenActivity.B(!tableFullscreenActivity.isLandscape);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A() {
        String strU = u();
        if (!StringsKt.isBlank(strU)) {
            ((ActivityTableFullscreenBinding) getMDatabind()).tableWebView.loadDataWithBaseURL(null, strU, "text/html", C.UTF8_NAME, null);
        } else {
            LogUtils.INSTANCE.debugInfo("TableFullscreen", "tableHtml empty, finishing");
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        EdgeToEdgeExtKt.hideSystemBars(this);
        ((ActivityTableFullscreenBinding) getMDatabind()).btnClose.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.i4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TableFullscreenActivity.x(this.a, view);
            }
        });
        ((ActivityTableFullscreenBinding) getMDatabind()).btnMinimize.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.j4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TableFullscreenActivity.y(this.a, view);
            }
        });
        ((ActivityTableFullscreenBinding) getMDatabind()).btnRotate.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.k4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TableFullscreenActivity.z(this.a, view);
            }
        });
        WebView webView = ((ActivityTableFullscreenBinding) getMDatabind()).tableWebView;
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setSupportZoom(true);
        webView.getSettings().setBuiltInZoomControls(true);
        webView.getSettings().setDisplayZoomControls(false);
        A();
    }

    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        EdgeToEdgeExtKt.hideSystemBars(this);
        A();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity
    public void onDestroy() {
        WebView webView = ((ActivityTableFullscreenBinding) getMDatabind()).tableWebView;
        webView.stopLoading();
        webView.loadUrl("about:blank");
        webView.onPause();
        webView.destroy();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onWindowFocusChanged(boolean hasFocus) {
        super/*android.app.Activity*/.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            EdgeToEdgeExtKt.hideSystemBars(this);
        }
    }

    public final String u() {
        String strV = v();
        if (StringsKt.isBlank(strV)) {
            return "";
        }
        boolean zIsDarkMode = AppearanceManager.INSTANCE.isDarkMode(KtxKt.getAppContext());
        String str = zIsDarkMode ? "#1c1c1e" : "#ffffff";
        String str2 = zIsDarkMode ? "#ffffff" : "#000000";
        String str3 = zIsDarkMode ? "#3a3a3c" : "#e0e0e0";
        return StringsKt.trimIndent("\n        <!DOCTYPE html>\n        <html>\n        <head>\n          <meta charset=\"utf-8\"/>\n          <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"/>\n          <style>\n            * { box-sizing: border-box; margin: 0; padding: 0; }\n            body {\n              background: " + str + ";\n              color: " + str2 + ";\n              font-family: -apple-system, BlinkMacSystemFont, \"Inter\", sans-serif;\n              padding: 0;\n            }\n            .table-wrapper {\n              width: 100%;\n              border: 1px solid " + str3 + ";\n              border-radius: 12px;\n              overflow: hidden;\n              background: " + str + ";\n            }\n            .table-scroll-content {\n              width: 100%;\n              overflow-x: auto;\n              overflow-y: auto;\n              -webkit-overflow-scrolling: touch;\n            }\n            table {\n              width: auto;\n              min-width: 100%;\n              border-collapse: collapse;\n              color: " + str2 + ";\n            }\n            th, td {\n              border: 1px solid " + str3 + ";\n              padding: 10px 12px;\n              text-align: left;\n              white-space: nowrap;\n              font-size: 14px;\n            }\n            th {\n              background: " + (zIsDarkMode ? "#2a2a2d" : "#f5f7fa") + ";\n              font-weight: 600;\n              position: sticky;\n              top: 0;\n              z-index: 2;\n            }\n            tbody tr:nth-child(even) td {\n              background: " + (zIsDarkMode ? "#232327" : "#fafbfc") + ";\n            }\n            .table-fullscreen-btn { display: none !important; }\n          </style>\n        </head>\n        <body>\n          " + strV + "\n        </body>\n        </html>\n        ");
    }

    public final String v() {
        if (StringsKt.isBlank(w())) {
            return "";
        }
        if (StringsKt.contains$default(w(), "table-wrapper", false, 2, (Object) null)) {
            return w();
        }
        return StringsKt.trimIndent("\n            <div class=\"table-wrapper\">\n              <div class=\"table-scroll-content\">\n                " + w() + "\n              </div>\n            </div>\n            ");
    }

    public final String w() {
        return (String) this.tableHtml.getValue();
    }
}
