package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.AIModeContrastView;
import com.mathsolvenow.panda.ui.view.TitleView;
import com.mathsolvenow.panda.ui.view.VipAIContrastView;
import me.grantland.widget.AutofitTextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityVipMoreAiBuyBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayout bottomButtonArea;

    @NonNull
    public final ShapeTextView btnStartTrial;

    @NonNull
    public final Group ivTopIcon;

    @NonNull
    public final AppCompatImageView ivTopIconCenter;

    @NonNull
    public final AppCompatImageView ivTopIconRight;

    @NonNull
    public final ShapeLinearLayout layoutPlan12OfferCard;

    @NonNull
    public final ShapeLinearLayout layoutPlan1OfferCard;

    @NonNull
    public final LinearLayout layoutPlanModule;

    @NonNull
    public final ConstraintLayout layoutVipRoot;

    @NonNull
    public final View placeholderView;

    @NonNull
    public final ShapeLinearLayout plan12Months;

    @NonNull
    public final ShapeLinearLayout plan1Month;

    @NonNull
    public final ShapeLinearLayout plan6Month;

    @NonNull
    public final VipAIContrastView priceContrastView;

    @NonNull
    public final NestedScrollView scrollView;

    @NonNull
    public final TitleView titleView;

    @NonNull
    public final ConstraintLayout topInfoArea;

    @NonNull
    public final AutofitTextView tv12MothFree;

    @NonNull
    public final AutofitTextView tv1MothFree;

    @NonNull
    public final AutofitTextView tv3MothFree;

    @NonNull
    public final AppCompatTextView tvCancelTips;

    @NonNull
    public final AutofitTextView tvPlan12MothPrice;

    @NonNull
    public final AutofitTextView tvPlan12Price;

    @NonNull
    public final AppCompatTextView tvPlan12TimeUnit;

    @NonNull
    public final AppCompatTextView tvPlan12Unit;

    @NonNull
    public final AutofitTextView tvPlan1MothPrice;

    @NonNull
    public final AutofitTextView tvPlan1Price;

    @NonNull
    public final AppCompatTextView tvPlan1TimeUnit;

    @NonNull
    public final AppCompatTextView tvPlan1Unit;

    @NonNull
    public final AutofitTextView tvPlan3MothPrice;

    @NonNull
    public final AutofitTextView tvPlan3Price;

    @NonNull
    public final AppCompatTextView tvPlan3TimeUnit;

    @NonNull
    public final AppCompatTextView tvPlan3Unit;

    @NonNull
    public final AppCompatTextView tvSubTitle;

    @NonNull
    public final AppCompatTextView tvTitle;

    @NonNull
    public final AppCompatTextView tvVipDescription;

    @NonNull
    public final AIModeContrastView viewFAQ;

    @NonNull
    public final View viewTop;

    public ActivityVipMoreAiBuyBinding(Object obj, View view, int i, LinearLayout linearLayout, ShapeTextView shapeTextView, Group group, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ShapeLinearLayout shapeLinearLayout, ShapeLinearLayout shapeLinearLayout2, LinearLayout linearLayout2, ConstraintLayout constraintLayout, View view2, ShapeLinearLayout shapeLinearLayout3, ShapeLinearLayout shapeLinearLayout4, ShapeLinearLayout shapeLinearLayout5, VipAIContrastView vipAIContrastView, NestedScrollView nestedScrollView, TitleView titleView, ConstraintLayout constraintLayout2, AutofitTextView autofitTextView, AutofitTextView autofitTextView2, AutofitTextView autofitTextView3, AppCompatTextView appCompatTextView, AutofitTextView autofitTextView4, AutofitTextView autofitTextView5, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AutofitTextView autofitTextView6, AutofitTextView autofitTextView7, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5, AutofitTextView autofitTextView8, AutofitTextView autofitTextView9, AppCompatTextView appCompatTextView6, AppCompatTextView appCompatTextView7, AppCompatTextView appCompatTextView8, AppCompatTextView appCompatTextView9, AppCompatTextView appCompatTextView10, AIModeContrastView aIModeContrastView, View view3) {
        super(obj, view, i);
        this.bottomButtonArea = linearLayout;
        this.btnStartTrial = shapeTextView;
        this.ivTopIcon = group;
        this.ivTopIconCenter = appCompatImageView;
        this.ivTopIconRight = appCompatImageView2;
        this.layoutPlan12OfferCard = shapeLinearLayout;
        this.layoutPlan1OfferCard = shapeLinearLayout2;
        this.layoutPlanModule = linearLayout2;
        this.layoutVipRoot = constraintLayout;
        this.placeholderView = view2;
        this.plan12Months = shapeLinearLayout3;
        this.plan1Month = shapeLinearLayout4;
        this.plan6Month = shapeLinearLayout5;
        this.priceContrastView = vipAIContrastView;
        this.scrollView = nestedScrollView;
        this.titleView = titleView;
        this.topInfoArea = constraintLayout2;
        this.tv12MothFree = autofitTextView;
        this.tv1MothFree = autofitTextView2;
        this.tv3MothFree = autofitTextView3;
        this.tvCancelTips = appCompatTextView;
        this.tvPlan12MothPrice = autofitTextView4;
        this.tvPlan12Price = autofitTextView5;
        this.tvPlan12TimeUnit = appCompatTextView2;
        this.tvPlan12Unit = appCompatTextView3;
        this.tvPlan1MothPrice = autofitTextView6;
        this.tvPlan1Price = autofitTextView7;
        this.tvPlan1TimeUnit = appCompatTextView4;
        this.tvPlan1Unit = appCompatTextView5;
        this.tvPlan3MothPrice = autofitTextView8;
        this.tvPlan3Price = autofitTextView9;
        this.tvPlan3TimeUnit = appCompatTextView6;
        this.tvPlan3Unit = appCompatTextView7;
        this.tvSubTitle = appCompatTextView8;
        this.tvTitle = appCompatTextView9;
        this.tvVipDescription = appCompatTextView10;
        this.viewFAQ = aIModeContrastView;
        this.viewTop = view3;
    }

    public static ActivityVipMoreAiBuyBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityVipMoreAiBuyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityVipMoreAiBuyBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityVipMoreAiBuyBinding) ViewDataBinding.bind(obj, view, R.layout.activity_vip_more_ai_buy);
    }

    @NonNull
    @Deprecated
    public static ActivityVipMoreAiBuyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityVipMoreAiBuyBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_vip_more_ai_buy, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityVipMoreAiBuyBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityVipMoreAiBuyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityVipMoreAiBuyBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_vip_more_ai_buy, (ViewGroup) null, false, obj);
    }
}
