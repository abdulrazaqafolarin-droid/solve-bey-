package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import com.hjq.shape.view.ShapeView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityVipBuySuccessBinding extends ViewDataBinding {

    @NonNull
    public final View backButton;

    @NonNull
    public final ShapeTextView btnStartSolve;

    @NonNull
    public final AppCompatImageView ivTopIcon;

    @NonNull
    public final ShapeFrameLayout layoutPlus;

    @NonNull
    public final ConstraintLayout main;

    @NonNull
    public final AppCompatTextView tvSolve;

    @NonNull
    public final AppCompatTextView tvTitleHave;

    @NonNull
    public final ShapeView viewBottom;

    public ActivityVipBuySuccessBinding(Object obj, View view, int i, View view2, ShapeTextView shapeTextView, AppCompatImageView appCompatImageView, ShapeFrameLayout shapeFrameLayout, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, ShapeView shapeView) {
        super(obj, view, i);
        this.backButton = view2;
        this.btnStartSolve = shapeTextView;
        this.ivTopIcon = appCompatImageView;
        this.layoutPlus = shapeFrameLayout;
        this.main = constraintLayout;
        this.tvSolve = appCompatTextView;
        this.tvTitleHave = appCompatTextView2;
        this.viewBottom = shapeView;
    }

    public static ActivityVipBuySuccessBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityVipBuySuccessBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityVipBuySuccessBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityVipBuySuccessBinding) ViewDataBinding.bind(obj, view, R.layout.activity_vip_buy_success);
    }

    @NonNull
    @Deprecated
    public static ActivityVipBuySuccessBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityVipBuySuccessBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_vip_buy_success, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityVipBuySuccessBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityVipBuySuccessBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityVipBuySuccessBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_vip_buy_success, (ViewGroup) null, false, obj);
    }
}
