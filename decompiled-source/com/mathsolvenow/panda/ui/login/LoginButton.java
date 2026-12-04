package com.mathsolvenow.panda.ui.login;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.ColorUtils;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.manager.LoginMethod;
import com.mathsolvenow.panda.databinding.ViewLoginButtonBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LoginButton.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR.\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/ui/login/LoginButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/mathsolvenow/panda/databinding/ViewLoginButtonBinding;", "a", "Lcom/mathsolvenow/panda/databinding/ViewLoginButtonBinding;", "binding", "Lkotlin/Function1;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "getOnLoginClick", "()Lkotlin/jvm/functions/Function1;", "setOnLoginClick", "(Lkotlin/jvm/functions/Function1;)V", "onLoginClick", "value", "c", "Ljava/lang/String;", "getLoginType", "()Ljava/lang/String;", "setLoginType", "(Ljava/lang/String;)V", "loginType", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoginButton extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewLoginButtonBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Function1<? super String, Unit> onLoginClick;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public String loginType;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LoginButton(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Unit c(LoginButton loginButton, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        loginButton.onLoginClick.invoke(loginButton.loginType);
        return Unit.INSTANCE;
    }

    public static final Unit d(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    @NotNull
    public final String getLoginType() {
        return this.loginType;
    }

    @NotNull
    public final Function1<String, Unit> getOnLoginClick() {
        return this.onLoginClick;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setLoginType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.loginType = str;
        if (Intrinsics.areEqual(str, LoginMethod.qrcode.getMethod())) {
            this.binding.ivLogin.setImageResource(R.drawable.ic_login_qr);
            this.binding.tvLogin.setTextColor(ColorUtils.getColor(R.color.c_111111));
            this.binding.tvLogin.setText(getContext().getString(R.string.login_method_qr));
            setBackgroundResource(R.drawable.bg_login_email);
            return;
        }
        if (Intrinsics.areEqual(str, LoginMethod.google.getMethod())) {
            this.binding.ivLogin.setImageResource(R.mipmap.continue_with_google);
            this.binding.tvLogin.setTextColor(ColorUtils.getColor(R.color.c_111111));
            this.binding.tvLogin.setText(getContext().getString(R.string.login_method_google));
            setBackgroundResource(R.drawable.bg_login_gp);
            return;
        }
        if (Intrinsics.areEqual(str, LoginMethod.facebook.getMethod())) {
            this.binding.ivLogin.setImageResource(R.mipmap.continue_with_facebook);
            this.binding.tvLogin.setTextColor(ColorUtils.getColor(R.color.c_111111));
            this.binding.tvLogin.setText(getContext().getString(R.string.login_method_facebook));
            setBackgroundResource(R.drawable.bg_login_fb);
            return;
        }
        if (Intrinsics.areEqual(str, LoginMethod.email.getMethod())) {
            this.binding.ivLogin.setImageResource(R.mipmap.continue_with_email);
            this.binding.tvLogin.setTextColor(ColorUtils.getColor(R.color.c_111111));
            this.binding.tvLogin.setText(getContext().getString(R.string.login_method_email_password));
            setBackgroundResource(R.drawable.bg_login_email);
            return;
        }
        if (Intrinsics.areEqual(str, LoginMethod.emailLink.getMethod())) {
            this.binding.ivLogin.setImageResource(R.mipmap.continue_with_email_link);
            this.binding.tvLogin.setTextColor(ColorUtils.getColor(R.color.c_111111));
            this.binding.tvLogin.setText(getContext().getString(R.string.login_method_email_link));
            setBackgroundResource(R.drawable.bg_login_email);
        }
    }

    public final void setOnLoginClick(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onLoginClick = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LoginButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ LoginButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public LoginButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewLoginButtonBinding viewLoginButtonBindingInflate = ViewLoginButtonBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewLoginButtonBindingInflate, "inflate(...)");
        this.binding = viewLoginButtonBindingInflate;
        ViewExtKt.clickNoRepeat$default(this, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.login.z
            public final Object invoke(Object obj) {
                return LoginButton.c(this.a, (View) obj);
            }
        }, 1, null);
        this.onLoginClick = new Function1() { // from class: com.mathsolvenow.panda.ui.login.a0
            public final Object invoke(Object obj) {
                return LoginButton.d((String) obj);
            }
        };
        this.loginType = "";
    }
}
