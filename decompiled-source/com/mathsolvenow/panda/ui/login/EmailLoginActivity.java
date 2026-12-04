package com.mathsolvenow.panda.ui.login;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.manager.LoginMethod;
import com.mathsolvenow.panda.databinding.ActivityEmailLoginBinding;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: EmailLoginActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00142\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J)\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0005¨\u0006\u0015"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/EmailLoginActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/login/LoginViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityEmailLoginBinding;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "createObserver", "", "requestCode", "resultCode", "Landroid/content/Intent;", DataSchemeDataSource.SCHEME_DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "A", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEmailLoginActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmailLoginActivity.kt\ncom/mathsolvenow/panda/ui/login/EmailLoginActivity\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,102:1\n65#2,16:103\n93#2,3:119\n65#2,16:122\n93#2,3:138\n256#3,2:141\n256#3,2:143\n*S KotlinDebug\n*F\n+ 1 EmailLoginActivity.kt\ncom/mathsolvenow/panda/ui/login/EmailLoginActivity\n*L\n30#1:103,16\n30#1:119,3\n35#1:122,16\n35#1:138,3\n59#1:141,2\n63#1:143,2\n*E\n"})
public final class EmailLoginActivity extends BaseActivity<LoginViewModel, ActivityEmailLoginBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: EmailLoginActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/EmailLoginActivity$Companion;", "", "<init>", "()V", "start", "", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void start(@NotNull ActivityResultLauncher<Intent> launcher, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(launcher, "launcher");
            Intrinsics.checkNotNullParameter(context, "context");
            launcher.launch(new Intent(context, (Class<?>) EmailLoginActivity.class));
        }

        public Companion() {
        }
    }

    public static final Unit B(Integer num) {
        Intrinsics.checkNotNull(num);
        ToastUtils.showShort(num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit C(EmailLoginActivity emailLoginActivity, Boolean bool) {
        if (bool.booleanValue()) {
            emailLoginActivity.setResult(-1);
            emailLoginActivity.finish();
        } else {
            ToastUtils.showShort(R.string.login_toast_loginfailed);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit D(EmailLoginActivity emailLoginActivity, Boolean bool) {
        AppCompatTextView appCompatTextView = ((ActivityEmailLoginBinding) emailLoginActivity.getMDatabind()).tvEmailError;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "tvEmailError");
        appCompatTextView.setVisibility(!bool.booleanValue() ? 0 : 8);
        emailLoginActivity.A();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit E(EmailLoginActivity emailLoginActivity, Boolean bool) {
        AppCompatTextView appCompatTextView = ((ActivityEmailLoginBinding) emailLoginActivity.getMDatabind()).tvPasswordError;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "tvPasswordError");
        appCompatTextView.setVisibility(!bool.booleanValue() ? 0 : 8);
        emailLoginActivity.A();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit F(EmailLoginActivity emailLoginActivity, Boolean bool) {
        ((ActivityEmailLoginBinding) emailLoginActivity.getMDatabind()).ivPwd.setImageResource(bool.booleanValue() ? R.mipmap.ic_pwd_open : R.mipmap.ic_pwd_close);
        ((ActivityEmailLoginBinding) emailLoginActivity.getMDatabind()).etPassword.setInputType(bool.booleanValue() ? 145 : TsExtractor.TS_STREAM_TYPE_AC3);
        AppCompatEditText appCompatEditText = ((ActivityEmailLoginBinding) emailLoginActivity.getMDatabind()).etPassword;
        Editable text = ((ActivityEmailLoginBinding) emailLoginActivity.getMDatabind()).etPassword.getText();
        appCompatEditText.setSelection(text != null ? text.length() : 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit G(EmailLoginActivity emailLoginActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        emailLoginActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit H(EmailLoginActivity emailLoginActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        ((LoginViewModel) emailLoginActivity.getMViewModel()).togglePasswordVisible();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit I(EmailLoginActivity emailLoginActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        ((LoginViewModel) emailLoginActivity.getMViewModel()).onEmailLogin(String.valueOf(((ActivityEmailLoginBinding) emailLoginActivity.getMDatabind()).etEmail.getText()), String.valueOf(((ActivityEmailLoginBinding) emailLoginActivity.getMDatabind()).etPassword.getText()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit J(EmailLoginActivity emailLoginActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        ((LoginViewModel) emailLoginActivity.getMViewModel()).login(LoginMethod.google.getMethod(), emailLoginActivity);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit K(EmailLoginActivity emailLoginActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        ((LoginViewModel) emailLoginActivity.getMViewModel()).login(LoginMethod.facebook.getMethod(), emailLoginActivity);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A() {
        Object value = ((LoginViewModel) getMViewModel()).isValidEmail().getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) && Intrinsics.areEqual(((LoginViewModel) getMViewModel()).isValidPassword().getValue(), bool)) {
            ((ActivityEmailLoginBinding) getMDatabind()).tvContinue.setEnabled(true);
        } else {
            ((ActivityEmailLoginBinding) getMDatabind()).tvContinue.setEnabled(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void createObserver() {
        super.createObserver();
        ((LoginViewModel) getMViewModel()).isValidEmail().observe(this, new EmailLoginActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.login.g
            public final Object invoke(Object obj) {
                return EmailLoginActivity.D(this.a, (Boolean) obj);
            }
        }));
        ((LoginViewModel) getMViewModel()).isValidPassword().observe(this, new EmailLoginActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.login.h
            public final Object invoke(Object obj) {
                return EmailLoginActivity.E(this.a, (Boolean) obj);
            }
        }));
        ((LoginViewModel) getMViewModel()).isPasswordVisible().observe(this, new EmailLoginActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.login.i
            public final Object invoke(Object obj) {
                return EmailLoginActivity.F(this.a, (Boolean) obj);
            }
        }));
        ((LoginViewModel) getMViewModel()).getEmailLoginError().observe(this, new EmailLoginActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.login.j
            public final Object invoke(Object obj) {
                return EmailLoginActivity.B((Integer) obj);
            }
        }));
        ((LoginViewModel) getMViewModel()).getLoginResult().observe(this, new EmailLoginActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.login.k
            public final Object invoke(Object obj) {
                return EmailLoginActivity.C(this.a, (Boolean) obj);
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        AppCompatImageView appCompatImageView = ((ActivityEmailLoginBinding) getMDatabind()).ivBack;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "ivBack");
        ViewExtKt.clickNoRepeat$default(appCompatImageView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.login.l
            public final Object invoke(Object obj) {
                return EmailLoginActivity.G(this.a, (View) obj);
            }
        }, 1, null);
        AppCompatEditText appCompatEditText = ((ActivityEmailLoginBinding) getMDatabind()).etEmail;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText, "etEmail");
        appCompatEditText.addTextChangedListener(new TextWatcher() { // from class: com.mathsolvenow.panda.ui.login.EmailLoginActivity$initView$$inlined$addTextChangedListener$default$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                ((LoginViewModel) this.a.getMViewModel()).isValidEmail(String.valueOf(s));
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        AppCompatEditText appCompatEditText2 = ((ActivityEmailLoginBinding) getMDatabind()).etPassword;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText2, "etPassword");
        appCompatEditText2.addTextChangedListener(new TextWatcher() { // from class: com.mathsolvenow.panda.ui.login.EmailLoginActivity$initView$$inlined$addTextChangedListener$default$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                ((LoginViewModel) this.a.getMViewModel()).isValidPassword(String.valueOf(s));
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        AppCompatImageView appCompatImageView2 = ((ActivityEmailLoginBinding) getMDatabind()).ivPwd;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "ivPwd");
        ViewExtKt.clickNoRepeat$default(appCompatImageView2, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.login.m
            public final Object invoke(Object obj) {
                return EmailLoginActivity.H(this.a, (View) obj);
            }
        }, 1, null);
        AppCompatTextView appCompatTextView = ((ActivityEmailLoginBinding) getMDatabind()).tvContinue;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "tvContinue");
        ViewExtKt.clickNoRepeat$default(appCompatTextView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.login.n
            public final Object invoke(Object obj) {
                return EmailLoginActivity.I(this.a, (View) obj);
            }
        }, 1, null);
        AppCompatImageView appCompatImageView3 = ((ActivityEmailLoginBinding) getMDatabind()).ivGp;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView3, "ivGp");
        ViewExtKt.clickNoRepeat$default(appCompatImageView3, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.login.o
            public final Object invoke(Object obj) {
                return EmailLoginActivity.J(this.a, (View) obj);
            }
        }, 1, null);
        AppCompatImageView appCompatImageView4 = ((ActivityEmailLoginBinding) getMDatabind()).ivFb;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView4, "ivFb");
        ViewExtKt.clickNoRepeat$default(appCompatImageView4, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.login.p
            public final Object invoke(Object obj) {
                return EmailLoginActivity.K(this.a, (View) obj);
            }
        }, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(requestCode, resultCode, data);
        ((LoginViewModel) getMViewModel()).handleOnActivityResult(requestCode, resultCode, data);
    }
}
