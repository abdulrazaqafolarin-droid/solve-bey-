package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.FaqAreaView;
import com.mathsolvenow.panda.ui.view.StatusBarHolderLinearLayout;
import com.mathsolvenow.panda.ui.view.TitleView;
import com.mathsolvenow.panda.ui.view.VipPurchasedView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityVipPurchasedBinding extends ViewDataBinding {

    @NonNull
    public final FrameLayout groupDivider;

    @NonNull
    public final LayoutVipIntroduceMoreAiBinding layoutIntroduceMoreAi;

    @NonNull
    public final StatusBarHolderLinearLayout layoutVipRoot;

    @NonNull
    public final ConstraintLayout main;

    @NonNull
    public final TitleView titleView;

    @NonNull
    public final AppCompatTextView tvBenefits;

    @NonNull
    public final FaqAreaView viewFAQ;

    @NonNull
    public final VipPurchasedView vipPurchasedView;

    public ActivityVipPurchasedBinding(Object obj, View view, int i, FrameLayout frameLayout, LayoutVipIntroduceMoreAiBinding layoutVipIntroduceMoreAiBinding, StatusBarHolderLinearLayout statusBarHolderLinearLayout, ConstraintLayout constraintLayout, TitleView titleView, AppCompatTextView appCompatTextView, FaqAreaView faqAreaView, VipPurchasedView vipPurchasedView) {
        super(obj, view, i);
        this.groupDivider = frameLayout;
        this.layoutIntroduceMoreAi = layoutVipIntroduceMoreAiBinding;
        this.layoutVipRoot = statusBarHolderLinearLayout;
        this.main = constraintLayout;
        this.titleView = titleView;
        this.tvBenefits = appCompatTextView;
        this.viewFAQ = faqAreaView;
        this.vipPurchasedView = vipPurchasedView;
    }

    public static ActivityVipPurchasedBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityVipPurchasedBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityVipPurchasedBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityVipPurchasedBinding) ViewDataBinding.bind(obj, view, R.layout.activity_vip_purchased);
    }

    @NonNull
    @Deprecated
    public static ActivityVipPurchasedBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityVipPurchasedBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_vip_purchased, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityVipPurchasedBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityVipPurchasedBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityVipPurchasedBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_vip_purchased, (ViewGroup) null, false, obj);
    }
}
