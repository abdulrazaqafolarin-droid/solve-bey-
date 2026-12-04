package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.login.LoginButton;
import com.mathsolvenow.panda.ui.login.LoginSubjectTypewriterView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityLoginBinding extends ViewDataBinding {

    @NonNull
    public final LoginButton btnEmail;

    @NonNull
    public final LoginButton btnEmailLink;

    @NonNull
    public final LoginButton btnFb;

    @NonNull
    public final LoginButton btnGp;

    @NonNull
    public final LoginButton btnQr;

    @NonNull
    public final AppCompatImageView ivApp;

    @NonNull
    public final AppCompatImageView ivBack;

    @NonNull
    public final AppCompatTextView tvHelp;

    @NonNull
    public final AppCompatTextView tvTerm;

    @NonNull
    public final LoginSubjectTypewriterView typewriterLoginSubject;

    public ActivityLoginBinding(Object obj, View view, int i, LoginButton loginButton, LoginButton loginButton2, LoginButton loginButton3, LoginButton loginButton4, LoginButton loginButton5, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, LoginSubjectTypewriterView loginSubjectTypewriterView) {
        super(obj, view, i);
        this.btnEmail = loginButton;
        this.btnEmailLink = loginButton2;
        this.btnFb = loginButton3;
        this.btnGp = loginButton4;
        this.btnQr = loginButton5;
        this.ivApp = appCompatImageView;
        this.ivBack = appCompatImageView2;
        this.tvHelp = appCompatTextView;
        this.tvTerm = appCompatTextView2;
        this.typewriterLoginSubject = loginSubjectTypewriterView;
    }

    public static ActivityLoginBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityLoginBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityLoginBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityLoginBinding) ViewDataBinding.bind(obj, view, R.layout.activity_login);
    }

    @NonNull
    @Deprecated
    public static ActivityLoginBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityLoginBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_login, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityLoginBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityLoginBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityLoginBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_login, (ViewGroup) null, false, obj);
    }
}
