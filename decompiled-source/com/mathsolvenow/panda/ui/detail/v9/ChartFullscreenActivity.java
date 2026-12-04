package com.mathsolvenow.panda.ui.detail.v9;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.app.util.MarkdownRendererWebView;
import com.mathsolvenow.panda.databinding.ActivityChartFullscreenBinding;
import com.mathsolvenow.panda.ui.detail.ActivityGraphModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: compiled from: ChartFullscreenActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u0000 $2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0019\u0010\u0012R\u001b\u0010\u001d\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0017R\u001b\u0010 \u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u0017R\u0016\u0010#\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/ChartFullscreenActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/detail/ActivityGraphModel;", "Lcom/mathsolvenow/panda/databinding/ActivityChartFullscreenBinding;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "", "hasFocus", "onWindowFocusChanged", "(Z)V", "onDestroy", "E", "", "w", "()Ljava/lang/String;", "landscape", "G", "a", "Lkotlin/Lazy;", "y", "engine", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "z", "scriptContent", "c", "Z", "isLandscape", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChartFullscreenActivity extends BaseActivity<ActivityGraphModel, ActivityChartFullscreenBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy engine = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.f2
        public final Object invoke() {
            return ChartFullscreenActivity.x(this.a);
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy scriptContent = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.g2
        public final Object invoke() {
            return ChartFullscreenActivity.F(this.a);
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean isLandscape;

    /* JADX INFO: compiled from: ChartFullscreenActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/ChartFullscreenActivity$Companion;", "", "<init>", "()V", "EXTRA_ENGINE", "", "EXTRA_SCRIPT", "TAG", "start", "", "context", "Landroid/content/Context;", "engine", "scriptContent", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void start(@NotNull Context context, @NotNull String engine, @NotNull String scriptContent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(engine, "engine");
            Intrinsics.checkNotNullParameter(scriptContent, "scriptContent");
            Intent intent = new Intent(context, (Class<?>) ChartFullscreenActivity.class);
            intent.putExtra("engine", engine);
            intent.putExtra("scriptContent", scriptContent);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A(ChartFullscreenActivity chartFullscreenActivity, View view) {
        chartFullscreenActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void B(ChartFullscreenActivity chartFullscreenActivity, View view) {
        chartFullscreenActivity.finish();
    }

    public static final void C(ChartFullscreenActivity chartFullscreenActivity, View view) throws JSONException {
        chartFullscreenActivity.E();
    }

    public static final void D(ChartFullscreenActivity chartFullscreenActivity, View view) {
        chartFullscreenActivity.G(!chartFullscreenActivity.isLandscape);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String F(ChartFullscreenActivity chartFullscreenActivity) {
        String stringExtra = chartFullscreenActivity.getIntent().getStringExtra("scriptContent");
        return stringExtra == null ? "" : stringExtra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String x(ChartFullscreenActivity chartFullscreenActivity) {
        String stringExtra = chartFullscreenActivity.getIntent().getStringExtra("engine");
        return stringExtra == null ? "jsxgraph" : stringExtra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E() throws JSONException {
        String strW = w();
        if (StringsKt.isBlank(strW)) {
            LogUtils.INSTANCE.debugInfo("ChartFullscreen", "scriptContent empty, finishing");
            finish();
            return;
        }
        int i = getResources().getDisplayMetrics().widthPixels;
        int i2 = getResources().getDisplayMetrics().heightPixels;
        Pair pair = this.isLandscape ? TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(i)) : TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        LogUtils.INSTANCE.debugInfo("ChartFullscreen", "renderChart engine=" + y() + " w=" + iIntValue + " h=" + iIntValue2);
        ((ActivityChartFullscreenBinding) getMDatabind()).chartView.renderMarkdown(strW, AppearanceManager.INSTANCE.isDarkMode(KtxKt.getAppContext()), iIntValue, LanguageUtil.INSTANCE.getLanguage());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SourceLockedOrientationActivity"})
    public final void G(boolean landscape) {
        this.isLandscape = landscape;
        setRequestedOrientation(!landscape ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        EdgeToEdgeExtKt.hideSystemBars(this);
        if (Intrinsics.areEqual(y(), "plotly")) {
            G(true);
            ((ActivityChartFullscreenBinding) getMDatabind()).btnRotate.setVisibility(8);
        }
        ((ActivityChartFullscreenBinding) getMDatabind()).btnClose.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.b2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChartFullscreenActivity.A(this.a, view);
            }
        });
        ((ActivityChartFullscreenBinding) getMDatabind()).btnMinimize.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.c2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChartFullscreenActivity.B(this.a, view);
            }
        });
        ((ActivityChartFullscreenBinding) getMDatabind()).btnReset.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.d2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                ChartFullscreenActivity.C(this.a, view);
            }
        });
        ((ActivityChartFullscreenBinding) getMDatabind()).btnRotate.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.e2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChartFullscreenActivity.D(this.a, view);
            }
        });
        ((ActivityChartFullscreenBinding) getMDatabind()).chartView.setCallback(new MarkdownRendererWebView.Callback() { // from class: com.mathsolvenow.panda.ui.detail.v9.ChartFullscreenActivity.initView.5
            @Override // com.mathsolvenow.panda.app.util.MarkdownRendererWebView.Callback
            public void onReady() throws JSONException {
                ChartFullscreenActivity.this.E();
            }

            @Override // com.mathsolvenow.panda.app.util.MarkdownRendererWebView.Callback
            public void onRenderError(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                LogUtils.INSTANCE.debugInfo("ChartFullscreen", "markdown render error: " + error);
            }

            @Override // com.mathsolvenow.panda.app.util.MarkdownRendererWebView.Callback
            public void onHeightChanged(int height) {
            }
        });
    }

    public void onConfigurationChanged(@NotNull Configuration newConfig) throws JSONException {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        EdgeToEdgeExtKt.hideSystemBars(this);
        E();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity
    public void onDestroy() {
        ((ActivityChartFullscreenBinding) getMDatabind()).chartView.release();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onWindowFocusChanged(boolean hasFocus) {
        super/*android.app.Activity*/.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            EdgeToEdgeExtKt.hideSystemBars(this);
        }
    }

    public final String w() {
        if (StringsKt.isBlank(z())) {
            return "";
        }
        if (Intrinsics.areEqual(y(), "plotly")) {
            return "```plotly\n" + z() + "\n```";
        }
        return "```jsxgraph\n" + z() + "\n```";
    }

    public final String y() {
        return (String) this.engine.getValue();
    }

    public final String z() {
        return (String) this.scriptContent.getValue();
    }
}
