package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.TitleView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityAboutMeBinding extends ViewDataBinding {

    @NonNull
    public final Barrier barrierCore;

    @NonNull
    public final Barrier barrierFeatures;

    @NonNull
    public final Barrier barrierWhy;

    @NonNull
    public final AppCompatImageView ivAboutTop;

    @NonNull
    public final AppCompatImageView ivCore;

    @NonNull
    public final AppCompatImageView ivFeatures;

    @NonNull
    public final AppCompatImageView ivWhy;

    @NonNull
    public final ShapeLinearLayout layoutCore;

    @NonNull
    public final ShapeLinearLayout layoutFeatures;

    @NonNull
    public final NestedScrollView layoutScroll;

    @NonNull
    public final ShapeLinearLayout layoutWhy;

    @NonNull
    public final ConstraintLayout main;

    @NonNull
    public final TitleView titleView;

    @NonNull
    public final AppCompatTextView tvAboutBottom;

    @NonNull
    public final AppCompatTextView tvCore;

    @NonNull
    public final AppCompatTextView tvFeatures;

    @NonNull
    public final AppCompatTextView tvPrivacy;

    @NonNull
    public final AppCompatTextView tvTerms;

    @NonNull
    public final AppCompatTextView tvTitleDes;

    @NonNull
    public final AppCompatTextView tvTitleTop;

    @NonNull
    public final AppCompatTextView tvWhy;

    @NonNull
    public final AppCompatTextView tvWhyDes;

    public ActivityAboutMeBinding(Object obj, View view, int i, Barrier barrier, Barrier barrier2, Barrier barrier3, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, ShapeLinearLayout shapeLinearLayout, ShapeLinearLayout shapeLinearLayout2, NestedScrollView nestedScrollView, ShapeLinearLayout shapeLinearLayout3, ConstraintLayout constraintLayout, TitleView titleView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5, AppCompatTextView appCompatTextView6, AppCompatTextView appCompatTextView7, AppCompatTextView appCompatTextView8, AppCompatTextView appCompatTextView9) {
        super(obj, view, i);
        this.barrierCore = barrier;
        this.barrierFeatures = barrier2;
        this.barrierWhy = barrier3;
        this.ivAboutTop = appCompatImageView;
        this.ivCore = appCompatImageView2;
        this.ivFeatures = appCompatImageView3;
        this.ivWhy = appCompatImageView4;
        this.layoutCore = shapeLinearLayout;
        this.layoutFeatures = shapeLinearLayout2;
        this.layoutScroll = nestedScrollView;
        this.layoutWhy = shapeLinearLayout3;
        this.main = constraintLayout;
        this.titleView = titleView;
        this.tvAboutBottom = appCompatTextView;
        this.tvCore = appCompatTextView2;
        this.tvFeatures = appCompatTextView3;
        this.tvPrivacy = appCompatTextView4;
        this.tvTerms = appCompatTextView5;
        this.tvTitleDes = appCompatTextView6;
        this.tvTitleTop = appCompatTextView7;
        this.tvWhy = appCompatTextView8;
        this.tvWhyDes = appCompatTextView9;
    }

    public static ActivityAboutMeBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityAboutMeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityAboutMeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityAboutMeBinding) ViewDataBinding.bind(obj, view, R.layout.activity_about_me);
    }

    @NonNull
    @Deprecated
    public static ActivityAboutMeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityAboutMeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_about_me, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityAboutMeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityAboutMeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityAboutMeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_about_me, (ViewGroup) null, false, obj);
    }
}
