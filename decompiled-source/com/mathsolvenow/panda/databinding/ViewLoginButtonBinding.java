package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import me.grantland.widget.AutofitTextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ViewLoginButtonBinding extends ViewDataBinding {

    @NonNull
    public final AppCompatImageView ivLogin;

    @NonNull
    public final AutofitTextView tvLogin;

    public ViewLoginButtonBinding(Object obj, View view, int i, AppCompatImageView appCompatImageView, AutofitTextView autofitTextView) {
        super(obj, view, i);
        this.ivLogin = appCompatImageView;
        this.tvLogin = autofitTextView;
    }

    public static ViewLoginButtonBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewLoginButtonBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ViewLoginButtonBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewLoginButtonBinding) ViewDataBinding.bind(obj, view, R.layout.view_login_button);
    }

    @NonNull
    @Deprecated
    public static ViewLoginButtonBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ViewLoginButtonBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_login_button, viewGroup, z, obj);
    }

    @NonNull
    public static ViewLoginButtonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewLoginButtonBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewLoginButtonBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_login_button, (ViewGroup) null, false, obj);
    }
}
