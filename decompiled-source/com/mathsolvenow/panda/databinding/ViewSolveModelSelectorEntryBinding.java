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
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ViewSolveModelSelectorEntryBinding extends ViewDataBinding {

    @NonNull
    public final AppCompatImageView ivNavModelArrow;

    @NonNull
    public final AppCompatImageView ivNavModelIcon;

    @NonNull
    public final ShapeConstraintLayout navModelSelectorEntryRoot;

    @NonNull
    public final AppCompatTextView tvNavModelName;

    public ViewSolveModelSelectorEntryBinding(Object obj, View view, int i, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ShapeConstraintLayout shapeConstraintLayout, AppCompatTextView appCompatTextView) {
        super(obj, view, i);
        this.ivNavModelArrow = appCompatImageView;
        this.ivNavModelIcon = appCompatImageView2;
        this.navModelSelectorEntryRoot = shapeConstraintLayout;
        this.tvNavModelName = appCompatTextView;
    }

    public static ViewSolveModelSelectorEntryBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewSolveModelSelectorEntryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ViewSolveModelSelectorEntryBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewSolveModelSelectorEntryBinding) ViewDataBinding.bind(obj, view, R.layout.view_solve_model_selector_entry);
    }

    @NonNull
    @Deprecated
    public static ViewSolveModelSelectorEntryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ViewSolveModelSelectorEntryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_solve_model_selector_entry, viewGroup, z, obj);
    }

    @NonNull
    public static ViewSolveModelSelectorEntryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewSolveModelSelectorEntryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewSolveModelSelectorEntryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_solve_model_selector_entry, (ViewGroup) null, false, obj);
    }
}
