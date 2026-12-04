package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.TitleView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityAppWebBinding extends ViewDataBinding {

    @NonNull
    public final AppCompatTextView btnRetry;

    @NonNull
    public final AppCompatTextView btnTutorVoiceCancel;

    @NonNull
    public final AppCompatImageView ivTutorVoiceLoading;

    @NonNull
    public final LinearLayout layoutError;

    @NonNull
    public final LinearLayout layoutRoot;

    @NonNull
    public final FrameLayout layoutTutorVoiceLoading;

    @NonNull
    public final FrameLayout layoutWebContainer;

    @NonNull
    public final ProgressBar progressLoading;

    @NonNull
    public final TitleView titleView;

    @NonNull
    public final AppCompatTextView tvError;

    public ActivityAppWebBinding(Object obj, View view, int i, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatImageView appCompatImageView, LinearLayout linearLayout, LinearLayout linearLayout2, FrameLayout frameLayout, FrameLayout frameLayout2, ProgressBar progressBar, TitleView titleView, AppCompatTextView appCompatTextView3) {
        super(obj, view, i);
        this.btnRetry = appCompatTextView;
        this.btnTutorVoiceCancel = appCompatTextView2;
        this.ivTutorVoiceLoading = appCompatImageView;
        this.layoutError = linearLayout;
        this.layoutRoot = linearLayout2;
        this.layoutTutorVoiceLoading = frameLayout;
        this.layoutWebContainer = frameLayout2;
        this.progressLoading = progressBar;
        this.titleView = titleView;
        this.tvError = appCompatTextView3;
    }

    public static ActivityAppWebBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityAppWebBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityAppWebBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityAppWebBinding) ViewDataBinding.bind(obj, view, R.layout.activity_app_web);
    }

    @NonNull
    @Deprecated
    public static ActivityAppWebBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityAppWebBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_app_web, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityAppWebBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityAppWebBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityAppWebBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_app_web, (ViewGroup) null, false, obj);
    }
}
