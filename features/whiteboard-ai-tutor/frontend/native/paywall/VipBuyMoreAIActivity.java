package com.mathsolvenow.panda.ui.vip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResultLauncher;
import androidx.fragment.app.FragmentTransaction;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.databinding.ActivityVipBuyHostBinding;
import com.mathsolvenow.panda.ui.main.MainActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VipBuyMoreAIActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u0013B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0014J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0016¨\u0006\u0014"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipBuyMoreAIActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityVipBuyHostBinding;", "Lcom/mathsolvenow/panda/ui/vip/VipBuyFragment$Host;", "<init>", "()V", "navigationBarContrastEnforced", "", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "onPaymentResult", "result", "", "onPaywallClosed", "purchased", "routeToHome", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VipBuyMoreAIActivity extends BaseActivity<BaseViewModel, ActivityVipBuyHostBinding> implements VipBuyFragment.Host {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String FROM_ANSWER = "answerpage";

    @NotNull
    public static final String FROM_ANSWER_ASK = "answer_ask";

    @NotNull
    public static final String FROM_ANSWER_BLUR = "answer_blur";

    @NotNull
    public static final String FROM_ANSWER_DIALOG_SWITCH_MODEL = "dialog_switch_model";

    @NotNull
    public static final String FROM_ANSWER_MORE_DETAIL = "answer_more_detail";

    @NotNull
    public static final String FROM_ANSWER_SIMPLIFY = "answer_simplify";

    @NotNull
    public static final String FROM_ANSWER_STEP = "answer_step";

    @NotNull
    public static final String FROM_ANSWER_SWITCH_MODEL = "switch_model";

    @NotNull
    public static final String FROM_ASK_PAGE_ASK = "ask_page_ask";

    @NotNull
    public static final String FROM_HOME = "home";

    @NotNull
    public static final String FROM_KEY = "from";

    @NotNull
    public static final String FROM_MY = "my";

    @NotNull
    public static final String FROM_OCR = "ocr";

    @NotNull
    public static final String FROM_OCR_MODEL_LIST = "model_list";

    @NotNull
    public static final String FROM_OCR_MULTIPLE_LIMIT = "ocr_multiple_limit";

    @NotNull
    public static final String FROM_ONBOARDING = "onBoarding";

    @NotNull
    public static final String IS_GRADE_ADULT = "isGradeAdult";

    @NotNull
    public static final String IS_US = "isUS";

    @NotNull
    public static final String LOG_TAG = "vipBuy";

    @NotNull
    public static final String PAYMENT_RESULT_KEY = "paymentResult";

    /* JADX INFO: compiled from: VipBuyMoreAIActivity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0005J*\u0010!\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020#J.\u0010!\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipBuyMoreAIActivity$Companion;", "", "<init>", "()V", "IS_GRADE_ADULT", "", "LOG_TAG", "FROM_KEY", "IS_US", "FROM_HOME", "FROM_ANSWER", "FROM_ANSWER_BLUR", "FROM_OCR", "FROM_ONBOARDING", "FROM_MY", "FROM_OCR_MODEL_LIST", "FROM_ANSWER_SWITCH_MODEL", "FROM_ANSWER_DIALOG_SWITCH_MODEL", "FROM_ANSWER_MORE_DETAIL", "FROM_ANSWER_SIMPLIFY", "FROM_ANSWER_STEP", "FROM_ANSWER_ASK", "FROM_ASK_PAGE_ASK", "FROM_OCR_MULTIPLE_LIMIT", "PAYMENT_RESULT_KEY", "startForTutor", "", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "from", "start", "isUS", "", "isGradeAdult", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void start$default(Companion companion, Context context, String str, boolean z, boolean z2, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                z2 = true;
            }
            companion.start(context, str, z, z2);
        }

        public final void start(@NotNull Context context, @NotNull String from, boolean isUS, boolean isGradeAdult) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(from, "from");
            Intent intent = new Intent(context, (Class<?>) VipBuyMoreAIActivity.class);
            intent.putExtra("from", from);
            intent.putExtra("isUS", isUS);
            intent.putExtra("isGradeAdult", isGradeAdult);
            context.startActivity(intent);
        }

        public final void startForTutor(@NotNull ActivityResultLauncher<Intent> launcher, @NotNull Context context, @NotNull String from) {
            Intrinsics.checkNotNullParameter(launcher, "launcher");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(from, "from");
            Intent intent = new Intent(context, (Class<?>) VipBuyMoreAIActivity.class);
            intent.putExtra("from", from);
            intent.putExtra("tutorPaymentResult", true);
            launcher.launch(intent);
        }

        public Companion() {
        }

        public static /* synthetic */ void start$default(Companion companion, ActivityResultLauncher activityResultLauncher, Context context, String str, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = false;
            }
            companion.start((ActivityResultLauncher<Intent>) activityResultLauncher, context, str, z);
        }

        public final void start(@NotNull ActivityResultLauncher<Intent> launcher, @NotNull Context context, @NotNull String from, boolean isUS) {
            Intrinsics.checkNotNullParameter(launcher, "launcher");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(from, "from");
            Intent intent = new Intent(context, (Class<?>) VipBuyMoreAIActivity.class);
            intent.putExtra("from", from);
            intent.putExtra("isUS", isUS);
            launcher.launch(intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        if (savedInstanceState == null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            int id = ((ActivityVipBuyHostBinding) getMDatabind()).paywallContainer.getId();
            VipBuyFragment.Companion companion = VipBuyFragment.INSTANCE;
            String stringExtra = getIntent().getStringExtra("from");
            if (stringExtra == null) {
                stringExtra = "";
            }
            fragmentTransactionBeginTransaction.replace(id, VipBuyFragment.Companion.newInstance$default(companion, stringExtra, getIntent().getBooleanExtra("isUS", false), false, 4, null)).commit();
        }
    }

    @Override // com.mathsolvenow.libbase.activity.BaseVmActivity
    public boolean navigationBarContrastEnforced() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.ui.vip.VipBuyFragment.Host
    public void onPaymentResult(@NotNull String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intent intentPutExtra = new Intent().putExtra(PAYMENT_RESULT_KEY, result);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        boolean booleanExtra = getIntent().getBooleanExtra("tutorPaymentResult", false);
        if (booleanExtra) {
            intentPutExtra.putExtra("tutorPaymentResult", result);
        }
        setResult((booleanExtra || Intrinsics.areEqual(result, "purchased")) ? -1 : 0, intentPutExtra);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.ui.vip.VipBuyFragment.Host
    public void onPaywallClosed(boolean purchased, boolean routeToHome) {
        if (purchased) {
            VipBuySuccessActivity.Companion companion = VipBuySuccessActivity.INSTANCE;
            String stringExtra = getIntent().getStringExtra("from");
            if (stringExtra == null) {
                stringExtra = "";
            }
            companion.start(this, stringExtra);
        } else if (routeToHome) {
            MainActivity.Companion.start$default(MainActivity.INSTANCE, this, null, 2, null);
        }
        finish();
    }

    @Override // com.mathsolvenow.panda.ui.vip.VipBuyFragment.Host
    public void onPurchaseStateChanged(boolean z) {
        VipBuyFragment.Host.DefaultImpls.onPurchaseStateChanged(this, z);
    }
}
