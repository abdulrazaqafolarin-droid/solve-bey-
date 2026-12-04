package com.mathsolvenow.panda.ui.welcome;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.activity.OnBackPressedCallback;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.databinding.ActivityVipModeContrastBinding;
import com.mathsolvenow.panda.ui.view.TitleView;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VipModeContrastActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0005R\u0016\u0010\u0015\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/VipModeContrastActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/welcome/SelectGuideViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityVipModeContrastBinding;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "u", "a", "Z", "mIsUS", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mIsGradeAdult", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VipModeContrastActivity extends BaseActivity<SelectGuideViewModel, ActivityVipModeContrastBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String IS_GRADE_ADULT = "isGradeAdult";

    @NotNull
    public static final String IS_US = "isUS";

    @NotNull
    public static final String LOG_TAG = "VipModeContrastActivity";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean mIsUS;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean mIsGradeAdult = true;

    /* JADX INFO: compiled from: VipModeContrastActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/VipModeContrastActivity$Companion;", "", "<init>", "()V", "IS_US", "", "IS_GRADE_ADULT", "LOG_TAG", "start", "", "context", "Landroid/content/Context;", "isUS", "", "isGradeAdult", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void start$default(Companion companion, Context context, boolean z, boolean z2, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = true;
            }
            companion.start(context, z, z2);
        }

        public final void start(@NotNull Context context, boolean isUS, boolean isGradeAdult) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) VipModeContrastActivity.class);
            intent.putExtra("isUS", isUS);
            intent.putExtra("isGradeAdult", isGradeAdult);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    public static final Unit s(VipModeContrastActivity vipModeContrastActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_Intro_Model_Free_Trial_Click);
        vipModeContrastActivity.u();
        return Unit.INSTANCE;
    }

    public static final Unit t(VipModeContrastActivity vipModeContrastActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_Intro_Model_Free_Trial_Click);
        vipModeContrastActivity.u();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        this.mIsUS = getIntent().getBooleanExtra("isUS", false);
        this.mIsGradeAdult = getIntent().getBooleanExtra("isGradeAdult", true);
        EdgeToEdgeExtKt.setAppearanceLightStatusBars(this, true);
        TitleView titleView = ((ActivityVipModeContrastBinding) getMDatabind()).titleView;
        Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
        ViewExtKt.clickNoRepeat$default(titleView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.welcome.l
            public final Object invoke(Object obj) {
                return VipModeContrastActivity.s(this.a, (View) obj);
            }
        }, 1, null);
        ShapeTextView shapeTextView = ((ActivityVipModeContrastBinding) getMDatabind()).btnBottom;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "btnBottom");
        ViewExtKt.clickNoRepeat$default(shapeTextView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.welcome.m
            public final Object invoke(Object obj) {
                return VipModeContrastActivity.t(this.a, (View) obj);
            }
        }, 1, null);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.mathsolvenow.panda.ui.welcome.VipModeContrastActivity.initView.3
            {
                super(true);
            }

            public void handleOnBackPressed() {
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_Intro_Model_Free_Trial_Click);
                VipModeContrastActivity.this.u();
            }
        });
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_Intro_Model_Show);
    }

    public boolean onKeyDown(int keyCode, @Nullable KeyEvent event) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.onboarding_Intro_Model_Free_Trial_Click);
        u();
        return super.onKeyDown(keyCode, event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u() {
        VipBuyMoreAIActivity.INSTANCE.start((Context) this, "onBoarding", this.mIsUS, this.mIsGradeAdult);
        finish();
    }
}
