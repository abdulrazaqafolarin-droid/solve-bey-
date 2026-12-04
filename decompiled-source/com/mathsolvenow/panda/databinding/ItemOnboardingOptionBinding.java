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
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemOnboardingOptionBinding implements ViewBinding {

    @NonNull
    public final ShapeLinearLayout a;

    @NonNull
    public final ShapeLinearLayout card;

    @NonNull
    public final AppCompatTextView detail;

    @NonNull
    public final AppCompatTextView emoji;

    @NonNull
    public final AppCompatImageView icon;

    @NonNull
    public final AppCompatTextView label;

    public ItemOnboardingOptionBinding(@NonNull ShapeLinearLayout shapeLinearLayout, @NonNull ShapeLinearLayout shapeLinearLayout2, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatTextView appCompatTextView3) {
        this.a = shapeLinearLayout;
        this.card = shapeLinearLayout2;
        this.detail = appCompatTextView;
        this.emoji = appCompatTextView2;
        this.icon = appCompatImageView;
        this.label = appCompatTextView3;
    }

    @NonNull
    public static ItemOnboardingOptionBinding bind(@NonNull View view) {
        ShapeLinearLayout shapeLinearLayout = (ShapeLinearLayout) view;
        int i = R.id.detail;
        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.detail);
        if (appCompatTextViewFindChildViewById != null) {
            i = R.id.emoji;
            AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.emoji);
            if (appCompatTextViewFindChildViewById2 != null) {
                i = 2131362427;
                AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, 2131362427);
                if (appCompatImageViewFindChildViewById != null) {
                    i = R.id.label;
                    AppCompatTextView appCompatTextViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.label);
                    if (appCompatTextViewFindChildViewById3 != null) {
                        return new ItemOnboardingOptionBinding(shapeLinearLayout, shapeLinearLayout, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2, appCompatImageViewFindChildViewById, appCompatTextViewFindChildViewById3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemOnboardingOptionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemOnboardingOptionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_onboarding_option, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeLinearLayout getRoot() {
        return this.a;
    }
}
