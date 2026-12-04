package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivitySelectGuideBinding extends ViewDataBinding {

    @NonNull
    public final ConstraintLayout main;

    @NonNull
    public final RecyclerView recyclerView;

    @NonNull
    public final TextView tvSkip;

    @NonNull
    public final TextView tvTitle;

    public ActivitySelectGuideBinding(Object obj, View view, int i, ConstraintLayout constraintLayout, RecyclerView recyclerView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.main = constraintLayout;
        this.recyclerView = recyclerView;
        this.tvSkip = textView;
        this.tvTitle = textView2;
    }

    public static ActivitySelectGuideBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivitySelectGuideBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivitySelectGuideBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivitySelectGuideBinding) ViewDataBinding.bind(obj, view, R.layout.activity_select_guide);
    }

    @NonNull
    @Deprecated
    public static ActivitySelectGuideBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivitySelectGuideBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_select_guide, viewGroup, z, obj);
    }

    @NonNull
    public static ActivitySelectGuideBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivitySelectGuideBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivitySelectGuideBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_select_guide, (ViewGroup) null, false, obj);
    }
}
