package com.mathsolvenow.panda.ui.vip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedCallback;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.libbaseimpl.ext.NumberExtKt;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.databinding.ActivityVipBuySuccessBinding;
import com.mathsolvenow.panda.ui.main.MainActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VipBuySuccessActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipBuySuccessActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/vip/VipBuyViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityVipBuySuccessBinding;", "<init>", "()V", "", "t", "", "navigationBarContrastEnforced", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "", "a", "Ljava/lang/String;", "mFrom", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVipBuySuccessActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VipBuySuccessActivity.kt\ncom/mathsolvenow/panda/ui/vip/VipBuySuccessActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,104:1\n326#2,4:105\n326#2,4:109\n*S KotlinDebug\n*F\n+ 1 VipBuySuccessActivity.kt\ncom/mathsolvenow/panda/ui/vip/VipBuySuccessActivity\n*L\n93#1:105,4\n96#1:109,4\n*E\n"})
public final class VipBuySuccessActivity extends BaseActivity<VipBuyViewModel, ActivityVipBuySuccessBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String FROM_KEY = "from";

    @NotNull
    public static final String FROM_ONBOARDING = "onBoarding";

    @NotNull
    public static final String FROM_WELCOME = "welcome";

    @NotNull
    public static final String LOG_TAG = "VipBuySuccess";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String mFrom = "";

    /* JADX INFO: compiled from: VipBuySuccessActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipBuySuccessActivity$Companion;", "", "<init>", "()V", "LOG_TAG", "", "FROM_KEY", "FROM_ONBOARDING", "FROM_WELCOME", "start", "", "context", "Landroid/content/Context;", "from", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void start(@NotNull Context context, @NotNull String from) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(from, "from");
            Intent intent = new Intent(context, (Class<?>) VipBuySuccessActivity.class);
            intent.putExtra("from", from);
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
        final int dp = NumberExtKt.getDp(12);
        final int dp2 = NumberExtKt.getDp(24);
        ViewCompat.setOnApplyWindowInsetsListener(((ActivityVipBuySuccessBinding) getMDatabind()).main, new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.vip.t
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return VipBuySuccessActivity.u(this.a, dp, dp2, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(((ActivityVipBuySuccessBinding) getMDatabind()).main);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final WindowInsetsCompat u(VipBuySuccessActivity vipBuySuccessActivity, int i, int i2, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        View view2 = ((ActivityVipBuySuccessBinding) vipBuySuccessActivity.getMDatabind()).backButton;
        Intrinsics.checkNotNullExpressionValue(view2, "backButton");
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = i + insets.top;
        view2.setLayoutParams(layoutParams2);
        ShapeTextView shapeTextView = ((ActivityVipBuySuccessBinding) vipBuySuccessActivity.getMDatabind()).btnStartSolve;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "btnStartSolve");
        ViewGroup.LayoutParams layoutParams3 = shapeTextView.getLayoutParams();
        if (layoutParams3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = i2 + insets.bottom;
        shapeTextView.setLayoutParams(layoutParams4);
        return windowInsetsCompat;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit v(VipBuySuccessActivity vipBuySuccessActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        if (Intrinsics.areEqual(vipBuySuccessActivity.mFrom, "onBoarding") || Intrinsics.areEqual(vipBuySuccessActivity.mFrom, FROM_WELCOME)) {
            MainActivity.Companion.start$default(MainActivity.INSTANCE, vipBuySuccessActivity, null, 2, null);
        }
        vipBuySuccessActivity.finish();
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Subscrib_Success_Page_Solve_Click);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit w(VipBuySuccessActivity vipBuySuccessActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        if (Intrinsics.areEqual(vipBuySuccessActivity.mFrom, "onBoarding") || Intrinsics.areEqual(vipBuySuccessActivity.mFrom, FROM_WELCOME)) {
            MainActivity.Companion.start$default(MainActivity.INSTANCE, vipBuySuccessActivity, null, 2, null);
        }
        vipBuySuccessActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        t();
        String stringExtra = getIntent().getStringExtra("from");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mFrom = stringExtra;
        ShapeTextView shapeTextView = ((ActivityVipBuySuccessBinding) getMDatabind()).btnStartSolve;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "btnStartSolve");
        ViewExtKt.clickNoRepeat$default(shapeTextView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.vip.r
            public final Object invoke(Object obj) {
                return VipBuySuccessActivity.v(this.a, (View) obj);
            }
        }, 1, null);
        View view = ((ActivityVipBuySuccessBinding) getMDatabind()).backButton;
        Intrinsics.checkNotNullExpressionValue(view, "backButton");
        ViewExtKt.clickNoRepeat$default(view, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.vip.s
            public final Object invoke(Object obj) {
                return VipBuySuccessActivity.w(this.a, (View) obj);
            }
        }, 1, null);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.mathsolvenow.panda.ui.vip.VipBuySuccessActivity.initView.3
            {
                super(true);
            }

            public void handleOnBackPressed() {
                if (Intrinsics.areEqual(VipBuySuccessActivity.this.mFrom, "onBoarding") || Intrinsics.areEqual(VipBuySuccessActivity.this.mFrom, VipBuySuccessActivity.FROM_WELCOME)) {
                    MainActivity.Companion.start$default(MainActivity.INSTANCE, VipBuySuccessActivity.this, null, 2, null);
                }
                VipBuySuccessActivity.this.finish();
            }
        });
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Subscrib_Success_Page_Show);
    }

    @Override // com.mathsolvenow.libbase.activity.BaseVmActivity
    public boolean navigationBarContrastEnforced() {
        return false;
    }
}
