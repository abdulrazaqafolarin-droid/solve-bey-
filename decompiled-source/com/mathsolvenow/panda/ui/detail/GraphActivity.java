package com.mathsolvenow.panda.ui.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.WindowCompat;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.app.util.TeXView;
import com.mathsolvenow.panda.databinding.ActivityGraphBinding;
import com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GraphActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/GraphActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/detail/ActivityGraphModel;", "Lcom/mathsolvenow/panda/databinding/ActivityGraphBinding;", "<init>", "()V", "", "t", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "", GraphActivity.GRAPH_DATA, "s", "(Ljava/lang/String;)V", "u", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GraphActivity extends BaseActivity<ActivityGraphModel, ActivityGraphBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String GRAPH_DATA = "graphData";

    @NotNull
    public static final String LOG_TAG = "图表大图";

    /* JADX INFO: compiled from: GraphActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/GraphActivity$Companion;", "", "<init>", "()V", "GRAPH_DATA", "", "LOG_TAG", "start", "", "context", "Landroid/content/Context;", "askData", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void start(@NotNull Context context, @NotNull String askData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(askData, "askData");
            Intent intent = new Intent(context, (Class<?>) GraphActivity.class);
            intent.putExtra(GraphActivity.GRAPH_DATA, askData);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void t() {
        boolean z = !AppearanceManager.INSTANCE.isDarkMode(this);
        EdgeToEdgeExtKt.setAppearanceLightStatusBars(this, z);
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView()).setAppearanceLightNavigationBars(z);
        ConstraintLayout constraintLayout = ((ActivityGraphBinding) getMDatabind()).main;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "main");
        EdgeToEdgeExtKt.applySystemBarsInsets$default(constraintLayout, false, false, false, true, false, false, false, 112, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void v(GraphActivity graphActivity, View view) {
        graphActivity.finish();
    }

    public static final void w(GraphActivity graphActivity, String str) {
        Intrinsics.checkNotNull(str);
        graphActivity.s(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        final String stringExtra = getIntent().getStringExtra(GRAPH_DATA);
        if (TextUtils.isEmpty(stringExtra)) {
            ToastUtils.showShort(StringUtils.getString(R.string.try_again), new Object[0]);
            finish();
        } else {
            t();
            u();
            ((ActivityGraphBinding) getMDatabind()).graphView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.l1
                @Override // java.lang.Runnable
                public final void run() {
                    GraphActivity.w(this.a, stringExtra);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s(String graphData) {
        int width = ((ActivityGraphBinding) getMDatabind()).graphView.getWidth() > 0 ? ((ActivityGraphBinding) getMDatabind()).graphView.getWidth() : getResources().getDisplayMetrics().widthPixels;
        int height = ((ActivityGraphBinding) getMDatabind()).graphView.getHeight() > 0 ? ((ActivityGraphBinding) getMDatabind()).graphView.getHeight() : getResources().getDisplayMetrics().heightPixels - ((ActivityGraphBinding) getMDatabind()).titleView.getHeight();
        String language = LanguageUtil.INSTANCE.getLanguage();
        AppResolveDetailViewModelV2 appResolveDetailViewModelV2 = App.INSTANCE.getAppResolveDetailViewModelV2();
        if (graphData == null) {
            graphData = "";
        }
        String andBuildGraphData = appResolveDetailViewModelV2.parseAndBuildGraphData(graphData, width, height, language, true);
        LogUtils.INSTANCE.debugInfo(LOG_TAG, "添加画图题,graphDataJson:" + andBuildGraphData);
        if (andBuildGraphData != null) {
            ((ActivityGraphBinding) getMDatabind()).graphView.addGraphContent(andBuildGraphData);
            ((ActivityGraphBinding) getMDatabind()).graphView.setTypingListener(new TeXView.TypingListener() { // from class: com.mathsolvenow.panda.ui.detail.GraphActivity$initGraphView$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.mathsolvenow.panda.app.util.TeXView.TypingListener
                public void onTypingComplete() {
                    ((ActivityGraphBinding) this.a.getMDatabind()).groupGraphLoading.setVisibility(8);
                }
            });
        }
        ((ActivityGraphBinding) getMDatabind()).groupGraphLoading.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u() {
        ((ActivityGraphBinding) getMDatabind()).titleView.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GraphActivity.v(this.a, view);
            }
        });
    }
}
