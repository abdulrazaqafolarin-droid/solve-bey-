package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.flyjingfish.gradienttextviewlib.GradientTextView;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.MeMoreItemView;
import com.mathsolvenow.panda.ui.view.RoundCornerImageView;
import com.mathsolvenow.panda.ui.view.VipPurchasedView;
import me.grantland.widget.AutofitTextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class FragmentMeBinding extends ViewDataBinding {

    @NonNull
    public final ShapeTextView btnLogin;

    @NonNull
    public final AppCompatImageButton btnScan;

    @NonNull
    public final ConstraintLayout headerContainer;

    @NonNull
    public final MeMoreItemView itemAbout;

    @NonNull
    public final MeMoreItemView itemAppearance;

    @NonNull
    public final MeMoreItemView itemFeedback;

    @NonNull
    public final MeMoreItemView itemLanguage;

    @NonNull
    public final MeMoreItemView itemLogout;

    @NonNull
    public final RoundCornerImageView ivAvatar;

    @NonNull
    public final View ivTop;

    @NonNull
    public final ShapeLinearLayout layoutBuy;

    @NonNull
    public final ShapeConstraintLayout layoutNotVip;

    @NonNull
    public final ShapeLinearLayout layoutPlus;

    @NonNull
    public final AutofitTextView tvBuy;

    @NonNull
    public final TextView tvUserName;

    @NonNull
    public final GradientTextView tvVipTitle;

    @NonNull
    public final VipPurchasedView vipPurchasedView;

    public FragmentMeBinding(Object obj, View view, int i, ShapeTextView shapeTextView, AppCompatImageButton appCompatImageButton, ConstraintLayout constraintLayout, MeMoreItemView meMoreItemView, MeMoreItemView meMoreItemView2, MeMoreItemView meMoreItemView3, MeMoreItemView meMoreItemView4, MeMoreItemView meMoreItemView5, RoundCornerImageView roundCornerImageView, View view2, ShapeLinearLayout shapeLinearLayout, ShapeConstraintLayout shapeConstraintLayout, ShapeLinearLayout shapeLinearLayout2, AutofitTextView autofitTextView, TextView textView, GradientTextView gradientTextView, VipPurchasedView vipPurchasedView) {
        super(obj, view, i);
        this.btnLogin = shapeTextView;
        this.btnScan = appCompatImageButton;
        this.headerContainer = constraintLayout;
        this.itemAbout = meMoreItemView;
        this.itemAppearance = meMoreItemView2;
        this.itemFeedback = meMoreItemView3;
        this.itemLanguage = meMoreItemView4;
        this.itemLogout = meMoreItemView5;
        this.ivAvatar = roundCornerImageView;
        this.ivTop = view2;
        this.layoutBuy = shapeLinearLayout;
        this.layoutNotVip = shapeConstraintLayout;
        this.layoutPlus = shapeLinearLayout2;
        this.tvBuy = autofitTextView;
        this.tvUserName = textView;
        this.tvVipTitle = gradientTextView;
        this.vipPurchasedView = vipPurchasedView;
    }

    public static FragmentMeBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentMeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentMeBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_me);
    }

    @NonNull
    @Deprecated
    public static FragmentMeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentMeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_me, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentMeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentMeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentMeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_me, (ViewGroup) null, false, obj);
    }
}
