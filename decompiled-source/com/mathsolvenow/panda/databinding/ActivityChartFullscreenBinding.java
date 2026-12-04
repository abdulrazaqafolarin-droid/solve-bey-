package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.MarkdownRendererWebView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityChartFullscreenBinding extends ViewDataBinding {

    @NonNull
    public final AppCompatImageView btnClose;

    @NonNull
    public final AppCompatImageView btnMinimize;

    @NonNull
    public final AppCompatImageView btnReset;

    @NonNull
    public final AppCompatImageView btnRotate;

    @NonNull
    public final MarkdownRendererWebView chartView;

    @NonNull
    public final ConstraintLayout rootLayout;

    public ActivityChartFullscreenBinding(Object obj, View view, int i, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, MarkdownRendererWebView markdownRendererWebView, ConstraintLayout constraintLayout) {
        super(obj, view, i);
        this.btnClose = appCompatImageView;
        this.btnMinimize = appCompatImageView2;
        this.btnReset = appCompatImageView3;
        this.btnRotate = appCompatImageView4;
        this.chartView = markdownRendererWebView;
        this.rootLayout = constraintLayout;
    }

    public static ActivityChartFullscreenBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityChartFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityChartFullscreenBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityChartFullscreenBinding) ViewDataBinding.bind(obj, view, R.layout.activity_chart_fullscreen);
    }

    @NonNull
    @Deprecated
    public static ActivityChartFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityChartFullscreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_chart_fullscreen, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityChartFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityChartFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityChartFullscreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_chart_fullscreen, (ViewGroup) null, false, obj);
    }
}
