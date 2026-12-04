package com.mathsolvenow.panda.ui.login;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Observer;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.SpanUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.manager.LoginMethod;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import com.mathsolvenow.panda.data.model.bean.UserInfo;
import com.mathsolvenow.panda.databinding.ActivityLoginBinding;
import com.mathsolvenow.panda.ui.login.qr.QrLoginActivity;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LoginActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 &2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\u0005J)\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001e\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010!\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001dR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/LoginActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/login/LoginViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityLoginBinding;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "createObserver", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", DataSchemeDataSource.SCHEME_DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "E", "G", "", "url", "K", "(Ljava/lang/String;)V", "a", "Lkotlin/Lazy;", "C", "()Ljava/lang/String;", "privacyPolicyURLs", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "D", "termsOfServiceURLs", "Landroidx/activity/result/ActivityResultLauncher;", "c", "Landroidx/activity/result/ActivityResultLauncher;", "emailLoginLauncher", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoginActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginActivity.kt\ncom/mathsolvenow/panda/ui/login/LoginActivity\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,147:1\n29#2:148\n*S KotlinDebug\n*F\n+ 1 LoginActivity.kt\ncom/mathsolvenow/panda/ui/login/LoginActivity\n*L\n135#1:148\n*E\n"})
public final class LoginActivity extends BaseActivity<LoginViewModel, ActivityLoginBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy privacyPolicyURLs = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.login.t
        public final Object invoke() {
            return LoginActivity.L();
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy termsOfServiceURLs = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.login.u
        public final Object invoke() {
            return LoginActivity.M();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> emailLoginLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.login.v
        public final void onActivityResult(Object obj) {
            LoginActivity.B(this.a, (ActivityResult) obj);
        }
    });

    /* JADX INFO: compiled from: LoginActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/LoginActivity$Companion;", "", "<init>", "()V", "start", "", "context", "Landroid/content/Context;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void start(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) LoginActivity.class));
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A(LoginActivity loginActivity, UserInfo userInfo) {
        if (userInfo == null || userInfo.isAnonymous()) {
            return;
        }
        loginActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void B(LoginActivity loginActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "result");
        if (activityResult.getResultCode() == -1) {
            loginActivity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit F(LoginActivity loginActivity, String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        if (Intrinsics.areEqual(str, LoginMethod.email.getMethod())) {
            EmailLoginActivity.INSTANCE.start(loginActivity.emailLoginLauncher, loginActivity);
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(str, LoginMethod.emailLink.getMethod())) {
            EmailLinkLoginActivity.INSTANCE.start(loginActivity.emailLoginLauncher, loginActivity);
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(str, LoginMethod.qrcode.getMethod())) {
            loginActivity.emailLoginLauncher.launch(new Intent((Context) loginActivity, (Class<?>) QrLoginActivity.class));
            return Unit.INSTANCE;
        }
        ((LoginViewModel) loginActivity.getMViewModel()).login(str, loginActivity);
        return Unit.INSTANCE;
    }

    public static final void H(LoginActivity loginActivity, View view) {
        loginActivity.K(loginActivity.D());
    }

    public static final void I(LoginActivity loginActivity, View view) {
        loginActivity.K(loginActivity.C());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit J(LoginActivity loginActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        loginActivity.finish();
        return Unit.INSTANCE;
    }

    public static final String L() {
        return AppUrlConfig.INSTANCE.getPrivacyPolicyURL();
    }

    public static final String M() {
        return AppUrlConfig.INSTANCE.getTermsOfServiceURL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit z(LoginActivity loginActivity, Boolean bool) {
        if (!bool.booleanValue()) {
            ToastUtils.showShort(R.string.login_toast_loginfailed);
        } else if (UserManager.INSTANCE.isRealLoggedIn()) {
            loginActivity.finish();
        }
        return Unit.INSTANCE;
    }

    public final String C() {
        return (String) this.privacyPolicyURLs.getValue();
    }

    public final String D() {
        return (String) this.termsOfServiceURLs.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E() {
        Function1<? super String, Unit> function1 = new Function1() { // from class: com.mathsolvenow.panda.ui.login.y
            public final Object invoke(Object obj) {
                return LoginActivity.F(this.a, (String) obj);
            }
        };
        ((ActivityLoginBinding) getMDatabind()).btnGp.setLoginType(LoginMethod.google.getMethod());
        ((ActivityLoginBinding) getMDatabind()).btnFb.setLoginType(LoginMethod.facebook.getMethod());
        ((ActivityLoginBinding) getMDatabind()).btnEmail.setLoginType(LoginMethod.email.getMethod());
        ((ActivityLoginBinding) getMDatabind()).btnEmailLink.setLoginType(LoginMethod.emailLink.getMethod());
        ((ActivityLoginBinding) getMDatabind()).btnGp.setOnLoginClick(function1);
        ((ActivityLoginBinding) getMDatabind()).btnFb.setOnLoginClick(function1);
        ((ActivityLoginBinding) getMDatabind()).btnEmail.setOnLoginClick(function1);
        ((ActivityLoginBinding) getMDatabind()).btnEmailLink.setOnLoginClick(function1);
        ((ActivityLoginBinding) getMDatabind()).btnQr.setLoginType(LoginMethod.qrcode.getMethod());
        ((ActivityLoginBinding) getMDatabind()).btnQr.setOnLoginClick(function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G() {
        ((ActivityLoginBinding) getMDatabind()).tvTerm.setHighlightColor(0);
        SpanUtils.with(((ActivityLoginBinding) getMDatabind()).tvTerm).append(getString(R.string.login_copy_terms1) + " ").append(getString(R.string.login_copy_terms2)).setClickSpan(ColorUtils.getColor(R.color.c_aaaaaa), true, new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.login.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginActivity.H(this.a, view);
            }
        }).append(" " + getString(R.string.login_copy_terms3) + " ").append(getString(R.string.login_copy_terms4)).setClickSpan(ColorUtils.getColor(R.color.c_aaaaaa), true, new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.login.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginActivity.I(this.a, view);
            }
        }).setUnderline().create();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K(String url) {
        try {
            Result.Companion companion = Result.Companion;
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            intent.addFlags(268435456);
            startActivity(intent);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void createObserver() {
        super.createObserver();
        ((LoginViewModel) getMViewModel()).getLoginResult().observe(this, new LoginActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.login.q
            public final Object invoke(Object obj) {
                return LoginActivity.z(this.a, (Boolean) obj);
            }
        }));
        LiveEventBus.get(UserManager.KEY_USER_LOGIN, UserInfo.class).observe(this, new Observer() { // from class: com.mathsolvenow.panda.ui.login.r
            public final void onChanged(Object obj) {
                LoginActivity.A(this.a, (UserInfo) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        AppCompatImageView appCompatImageView = ((ActivityLoginBinding) getMDatabind()).ivBack;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "ivBack");
        ViewExtKt.clickNoRepeat$default(appCompatImageView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.login.s
            public final Object invoke(Object obj) {
                return LoginActivity.J(this.a, (View) obj);
            }
        }, 1, null);
        E();
        G();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(requestCode, resultCode, data);
        ((LoginViewModel) getMViewModel()).handleOnActivityResult(requestCode, resultCode, data);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        if (UserManager.INSTANCE.isRealLoggedIn()) {
            finish();
        }
    }
}
