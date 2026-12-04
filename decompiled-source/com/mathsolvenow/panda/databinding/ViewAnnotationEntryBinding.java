package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.detail.v9.AnnotationCircleLoaderView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ViewAnnotationEntryBinding extends ViewDataBinding {

    @NonNull
    public final FrameLayout annotationEntryRoot;

    @NonNull
    public final LinearLayout failedContainer;

    @NonNull
    public final LinearLayout failureInfoContainer;

    @NonNull
    public final AppCompatTextView failureText;

    @NonNull
    public final AnnotationCircleLoaderView loadingView;

    @NonNull
    public final LinearLayout mainContainer;

    @NonNull
    public final FrameLayout retryButton;

    @NonNull
    public final AppCompatTextView titleText;

    public ViewAnnotationEntryBinding(Object obj, View view, int i, FrameLayout frameLayout, LinearLayout linearLayout, LinearLayout linearLayout2, AppCompatTextView appCompatTextView, AnnotationCircleLoaderView annotationCircleLoaderView, LinearLayout linearLayout3, FrameLayout frameLayout2, AppCompatTextView appCompatTextView2) {
        super(obj, view, i);
        this.annotationEntryRoot = frameLayout;
        this.failedContainer = linearLayout;
        this.failureInfoContainer = linearLayout2;
        this.failureText = appCompatTextView;
        this.loadingView = annotationCircleLoaderView;
        this.mainContainer = linearLayout3;
        this.retryButton = frameLayout2;
        this.titleText = appCompatTextView2;
    }

    public static ViewAnnotationEntryBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewAnnotationEntryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ViewAnnotationEntryBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewAnnotationEntryBinding) ViewDataBinding.bind(obj, view, R.layout.view_annotation_entry);
    }

    @NonNull
    @Deprecated
    public static ViewAnnotationEntryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ViewAnnotationEntryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_annotation_entry, viewGroup, z, obj);
    }

    @NonNull
    public static ViewAnnotationEntryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewAnnotationEntryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewAnnotationEntryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_annotation_entry, (ViewGroup) null, false, obj);
    }
}
