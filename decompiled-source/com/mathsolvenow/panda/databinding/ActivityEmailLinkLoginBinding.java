package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityEmailLinkLoginBinding extends ViewDataBinding {

    @NonNull
    public final AppCompatEditText etEmail;

    @NonNull
    public final AppCompatImageView ivBack;

    @NonNull
    public final AppCompatTextView tvDesc;

    @NonNull
    public final AppCompatTextView tvEmail;

    @NonNull
    public final AppCompatTextView tvEmailError;

    @NonNull
    public final AppCompatTextView tvSendLink;

    @NonNull
    public final AppCompatTextView tvTitle;

    @NonNull
    public final AppCompatTextView tvWaiting;

    public ActivityEmailLinkLoginBinding(Object obj, View view, int i, AppCompatEditText appCompatEditText, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5, AppCompatTextView appCompatTextView6) {
        super(obj, view, i);
        this.etEmail = appCompatEditText;
        this.ivBack = appCompatImageView;
        this.tvDesc = appCompatTextView;
        this.tvEmail = appCompatTextView2;
        this.tvEmailError = appCompatTextView3;
        this.tvSendLink = appCompatTextView4;
        this.tvTitle = appCompatTextView5;
        this.tvWaiting = appCompatTextView6;
    }

    public static ActivityEmailLinkLoginBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityEmailLinkLoginBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityEmailLinkLoginBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityEmailLinkLoginBinding) ViewDataBinding.bind(obj, view, R.layout.activity_email_link_login);
    }

    @NonNull
    @Deprecated
    public static ActivityEmailLinkLoginBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityEmailLinkLoginBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_email_link_login, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityEmailLinkLoginBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityEmailLinkLoginBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityEmailLinkLoginBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_email_link_login, (ViewGroup) null, false, obj);
    }
}
