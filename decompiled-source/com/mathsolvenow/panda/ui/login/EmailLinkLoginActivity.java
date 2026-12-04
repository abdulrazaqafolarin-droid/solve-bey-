package com.mathsolvenow.panda.ui.login;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.ActivityEmailLinkLoginBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: EmailLinkLoginActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/EmailLinkLoginActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/login/LoginViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityEmailLinkLoginBinding;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "createObserver", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "A", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEmailLinkLoginActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmailLinkLoginActivity.kt\ncom/mathsolvenow/panda/ui/login/EmailLinkLoginActivity\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,74:1\n65#2,16:75\n93#2,3:91\n256#3,2:94\n256#3,2:96\n*S KotlinDebug\n*F\n+ 1 EmailLinkLoginActivity.kt\ncom/mathsolvenow/panda/ui/login/EmailLinkLoginActivity\n*L\n30#1:75,16\n30#1:91,3\n42#1:94,2\n47#1:96,2\n*E\n"})
public final class EmailLinkLoginActivity extends BaseActivity<LoginViewModel, ActivityEmailLinkLoginBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: EmailLinkLoginActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/EmailLinkLoginActivity$Companion;", "", "<init>", "()V", "start", "", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void start(@NotNull ActivityResultLauncher<Intent> launcher, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(launcher, "launcher");
            Intrinsics.checkNotNullParameter(context, "context");
            launcher.launch(new Intent(context, (Class<?>) EmailLinkLoginActivity.class));
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit B(EmailLinkLoginActivity emailLinkLoginActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        emailLinkLoginActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit C(EmailLinkLoginActivity emailLinkLoginActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        ((LoginViewModel) emailLinkLoginActivity.getMViewModel()).sendEmailLink(String.valueOf(((ActivityEmailLinkLoginBinding) emailLinkLoginActivity.getMDatabind()).etEmail.getText()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit w(EmailLinkLoginActivity emailLinkLoginActivity, Boolean bool) {
        AppCompatTextView appCompatTextView = ((ActivityEmailLinkLoginBinding) emailLinkLoginActivity.getMDatabind()).tvEmailError;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "tvEmailError");
        appCompatTextView.setVisibility(!bool.booleanValue() ? 0 : 8);
        ((ActivityEmailLinkLoginBinding) emailLinkLoginActivity.getMDatabind()).tvSendLink.setEnabled(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit x(EmailLinkLoginActivity emailLinkLoginActivity, Boolean bool) {
        ToastUtils.showShort(R.string.login_email_link_sent);
        AppCompatTextView appCompatTextView = ((ActivityEmailLinkLoginBinding) emailLinkLoginActivity.getMDatabind()).tvWaiting;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "tvWaiting");
        appCompatTextView.setVisibility(0);
        return Unit.INSTANCE;
    }

    public static final Unit y(Integer num) {
        Intrinsics.checkNotNull(num);
        ToastUtils.showShort(num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit z(EmailLinkLoginActivity emailLinkLoginActivity, Boolean bool) {
        if (bool.booleanValue()) {
            emailLinkLoginActivity.setResult(-1);
            emailLinkLoginActivity.finish();
        } else {
            ToastUtils.showShort(R.string.login_toast_loginfailed);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(Intent intent) {
        Uri data;
        String action = intent != null ? intent.getAction() : null;
        if (action == null) {
            action = "";
        }
        String string = (intent == null || (data = intent.getData()) == null) ? null : data.toString();
        Log.d("EmailLinkAuth", "EmailLinkLoginActivity received action=" + action + ", data=" + (string != null ? string : ""));
        ((LoginViewModel) getMViewModel()).handleEmailLink(intent != null ? intent.getData() : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void createObserver() {
        super.createObserver();
        ((LoginViewModel) getMViewModel()).isValidEmail().observe(this, new EmailLinkLoginActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.login.c
            public final Object invoke(Object obj) {
                return EmailLinkLoginActivity.w(this.a, (Boolean) obj);
            }
        }));
        ((LoginViewModel) getMViewModel()).getEmailLinkSent().observe(this, new EmailLinkLoginActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.login.d
            public final Object invoke(Object obj) {
                return EmailLinkLoginActivity.x(this.a, (Boolean) obj);
            }
        }));
        ((LoginViewModel) getMViewModel()).getEmailLinkError().observe(this, new EmailLinkLoginActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.login.e
            public final Object invoke(Object obj) {
                return EmailLinkLoginActivity.y((Integer) obj);
            }
        }));
        ((LoginViewModel) getMViewModel()).getLoginResult().observe(this, new EmailLinkLoginActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.login.f
            public final Object invoke(Object obj) {
                return EmailLinkLoginActivity.z(this.a, (Boolean) obj);
            }
        }));
        A(getIntent());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        AppCompatImageView appCompatImageView = ((ActivityEmailLinkLoginBinding) getMDatabind()).ivBack;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "ivBack");
        ViewExtKt.clickNoRepeat$default(appCompatImageView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.login.a
            public final Object invoke(Object obj) {
                return EmailLinkLoginActivity.B(this.a, (View) obj);
            }
        }, 1, null);
        AppCompatEditText appCompatEditText = ((ActivityEmailLinkLoginBinding) getMDatabind()).etEmail;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText, "etEmail");
        appCompatEditText.addTextChangedListener(new TextWatcher() { // from class: com.mathsolvenow.panda.ui.login.EmailLinkLoginActivity$initView$$inlined$addTextChangedListener$default$1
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
        AppCompatTextView appCompatTextView = ((ActivityEmailLinkLoginBinding) getMDatabind()).tvSendLink;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "tvSendLink");
        ViewExtKt.clickNoRepeat$default(appCompatTextView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.login.b
            public final Object invoke(Object obj) {
                return EmailLinkLoginActivity.C(this.a, (View) obj);
            }
        }, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*androidx.activity.ComponentActivity*/.onNewIntent(intent);
        setIntent(intent);
        A(intent);
    }
}
