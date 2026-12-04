package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.flyjingfish.gradienttextviewlib.GradientTextView;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewVipPurchasedBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final AppCompatImageView ivPurchasedAi;

    @NonNull
    public final ShapeLinearLayout layoutPurchasedPlus;

    @NonNull
    public final ShapeTextView tvManageSubscription;

    @NonNull
    public final GradientTextView tvPurchasedMoth;

    @NonNull
    public final GradientTextView tvPurchasedMothUnit;

    @NonNull
    public final AppCompatTextView tvPurchasedTime;

    public ViewVipPurchasedBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull ShapeLinearLayout shapeLinearLayout, @NonNull ShapeTextView shapeTextView, @NonNull GradientTextView gradientTextView, @NonNull GradientTextView gradientTextView2, @NonNull AppCompatTextView appCompatTextView) {
        this.a = shapeConstraintLayout;
        this.ivPurchasedAi = appCompatImageView;
        this.layoutPurchasedPlus = shapeLinearLayout;
        this.tvManageSubscription = shapeTextView;
        this.tvPurchasedMoth = gradientTextView;
        this.tvPurchasedMothUnit = gradientTextView2;
        this.tvPurchasedTime = appCompatTextView;
    }

    @NonNull
    public static ViewVipPurchasedBinding bind(@NonNull View view) {
        int i = R.id.ivPurchasedAi;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivPurchasedAi);
        if (appCompatImageViewFindChildViewById != null) {
            i = R.id.layoutPurchasedPlus;
            ShapeLinearLayout shapeLinearLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutPurchasedPlus);
            if (shapeLinearLayoutFindChildViewById != null) {
                i = R.id.tvManageSubscription;
                ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvManageSubscription);
                if (shapeTextViewFindChildViewById != null) {
                    i = R.id.tvPurchasedMoth;
                    GradientTextView gradientTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvPurchasedMoth);
                    if (gradientTextViewFindChildViewById != null) {
                        i = R.id.tvPurchasedMothUnit;
                        GradientTextView gradientTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvPurchasedMothUnit);
                        if (gradientTextViewFindChildViewById2 != null) {
                            i = R.id.tvPurchasedTime;
                            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvPurchasedTime);
                            if (appCompatTextViewFindChildViewById != null) {
                                return new ViewVipPurchasedBinding((ShapeConstraintLayout) view, appCompatImageViewFindChildViewById, shapeLinearLayoutFindChildViewById, shapeTextViewFindChildViewById, gradientTextViewFindChildViewById, gradientTextViewFindChildViewById2, appCompatTextViewFindChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewVipPurchasedBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewVipPurchasedBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_vip_purchased, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeConstraintLayout getRoot() {
        return this.a;
    }
}
