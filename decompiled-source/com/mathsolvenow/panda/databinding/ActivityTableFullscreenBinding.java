package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityTableFullscreenBinding extends ViewDataBinding {

    @NonNull
    public final AppCompatImageView btnClose;

    @NonNull
    public final AppCompatImageView btnMinimize;

    @NonNull
    public final AppCompatImageView btnRotate;

    @NonNull
    public final WebView tableWebView;

    public ActivityTableFullscreenBinding(Object obj, View view, int i, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, WebView webView) {
        super(obj, view, i);
        this.btnClose = appCompatImageView;
        this.btnMinimize = appCompatImageView2;
        this.btnRotate = appCompatImageView3;
        this.tableWebView = webView;
    }

    public static ActivityTableFullscreenBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityTableFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityTableFullscreenBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityTableFullscreenBinding) ViewDataBinding.bind(obj, view, R.layout.activity_table_fullscreen);
    }

    @NonNull
    @Deprecated
    public static ActivityTableFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityTableFullscreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_table_fullscreen, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityTableFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityTableFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityTableFullscreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_table_fullscreen, (ViewGroup) null, false, obj);
    }
}
