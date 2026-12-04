package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityEmailLoginBinding extends ViewDataBinding {

    @NonNull
    public final AppCompatEditText etEmail;

    @NonNull
    public final AppCompatEditText etPassword;

    @NonNull
    public final AppCompatImageView ivBack;

    @NonNull
    public final AppCompatImageView ivClear;

    @NonNull
    public final AppCompatImageView ivFb;

    @NonNull
    public final AppCompatImageView ivGp;

    @NonNull
    public final AppCompatImageView ivPwd;

    @NonNull
    public final LinearLayoutCompat lcPassword;

    @NonNull
    public final AppCompatTextView tvContinue;

    @NonNull
    public final AppCompatTextView tvEmail;

    @NonNull
    public final AppCompatTextView tvEmailError;

    @NonNull
    public final AppCompatTextView tvOtherLogin;

    @NonNull
    public final AppCompatTextView tvPassword;

    @NonNull
    public final AppCompatTextView tvPasswordError;

    @NonNull
    public final AppCompatTextView tvTitle;

    public ActivityEmailLoginBinding(Object obj, View view, int i, AppCompatEditText appCompatEditText, AppCompatEditText appCompatEditText2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, AppCompatImageView appCompatImageView5, LinearLayoutCompat linearLayoutCompat, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5, AppCompatTextView appCompatTextView6, AppCompatTextView appCompatTextView7) {
        super(obj, view, i);
        this.etEmail = appCompatEditText;
        this.etPassword = appCompatEditText2;
        this.ivBack = appCompatImageView;
        this.ivClear = appCompatImageView2;
        this.ivFb = appCompatImageView3;
        this.ivGp = appCompatImageView4;
        this.ivPwd = appCompatImageView5;
        this.lcPassword = linearLayoutCompat;
        this.tvContinue = appCompatTextView;
        this.tvEmail = appCompatTextView2;
        this.tvEmailError = appCompatTextView3;
        this.tvOtherLogin = appCompatTextView4;
        this.tvPassword = appCompatTextView5;
        this.tvPasswordError = appCompatTextView6;
        this.tvTitle = appCompatTextView7;
    }

    public static ActivityEmailLoginBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityEmailLoginBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityEmailLoginBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityEmailLoginBinding) ViewDataBinding.bind(obj, view, R.layout.activity_email_login);
    }

    @NonNull
    @Deprecated
    public static ActivityEmailLoginBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityEmailLoginBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_email_login, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityEmailLoginBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityEmailLoginBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityEmailLoginBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_email_login, (ViewGroup) null, false, obj);
    }
}
