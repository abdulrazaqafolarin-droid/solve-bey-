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
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewVipPriceContrastBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final LinearLayout leftArea;

    @NonNull
    public final LinearLayout leftLogos;

    @NonNull
    public final AppCompatTextView leftPrice;

    @NonNull
    public final LinearLayout rightArea;

    @NonNull
    public final LinearLayout rightAreaParent;

    @NonNull
    public final AppCompatImageView rightLogoLayout;

    @NonNull
    public final AppCompatTextView rightPrice;

    @NonNull
    public final ShapeTextView vsLabel;

    public ViewVipPriceContrastBinding(@NonNull ConstraintLayout constraintLayout, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull AppCompatTextView appCompatTextView, @NonNull LinearLayout linearLayout3, @NonNull LinearLayout linearLayout4, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatTextView appCompatTextView2, @NonNull ShapeTextView shapeTextView) {
        this.a = constraintLayout;
        this.leftArea = linearLayout;
        this.leftLogos = linearLayout2;
        this.leftPrice = appCompatTextView;
        this.rightArea = linearLayout3;
        this.rightAreaParent = linearLayout4;
        this.rightLogoLayout = appCompatImageView;
        this.rightPrice = appCompatTextView2;
        this.vsLabel = shapeTextView;
    }

    @NonNull
    public static ViewVipPriceContrastBinding bind(@NonNull View view) {
        int i = R.id.leftArea;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.leftArea);
        if (linearLayout != null) {
            i = R.id.leftLogos;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.leftLogos);
            if (linearLayout2 != null) {
                i = R.id.leftPrice;
                AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.leftPrice);
                if (appCompatTextViewFindChildViewById != null) {
                    i = R.id.rightArea;
                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.rightArea);
                    if (linearLayout3 != null) {
                        i = R.id.rightAreaParent;
                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.rightAreaParent);
                        if (linearLayout4 != null) {
                            i = R.id.rightLogoLayout;
                            AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.rightLogoLayout);
                            if (appCompatImageViewFindChildViewById != null) {
                                i = R.id.rightPrice;
                                AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.rightPrice);
                                if (appCompatTextViewFindChildViewById2 != null) {
                                    i = R.id.vsLabel;
                                    ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.vsLabel);
                                    if (shapeTextViewFindChildViewById != null) {
                                        return new ViewVipPriceContrastBinding((ConstraintLayout) view, linearLayout, linearLayout2, appCompatTextViewFindChildViewById, linearLayout3, linearLayout4, appCompatImageViewFindChildViewById, appCompatTextViewFindChildViewById2, shapeTextViewFindChildViewById);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewVipPriceContrastBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewVipPriceContrastBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_vip_price_contrast, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
