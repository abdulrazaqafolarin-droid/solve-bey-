package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.RoundCornerImageView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemOnboardingReviewBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final AppCompatTextView author;

    @NonNull
    public final RoundCornerImageView avatar;

    @NonNull
    public final AppCompatTextView body;

    @NonNull
    public final AppCompatImageView examStars;

    @NonNull
    public final AppCompatTextView identity;

    @NonNull
    public final ShapeLinearLayout reviewCard;

    @NonNull
    public final LinearLayout stars;

    @NonNull
    public final AppCompatTextView title;

    public ItemOnboardingReviewBinding(@NonNull FrameLayout frameLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull RoundCornerImageView roundCornerImageView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatTextView appCompatTextView3, @NonNull ShapeLinearLayout shapeLinearLayout, @NonNull LinearLayout linearLayout, @NonNull AppCompatTextView appCompatTextView4) {
        this.a = frameLayout;
        this.author = appCompatTextView;
        this.avatar = roundCornerImageView;
        this.body = appCompatTextView2;
        this.examStars = appCompatImageView;
        this.identity = appCompatTextView3;
        this.reviewCard = shapeLinearLayout;
        this.stars = linearLayout;
        this.title = appCompatTextView4;
    }

    @NonNull
    public static ItemOnboardingReviewBinding bind(@NonNull View view) {
        int i = R.id.author;
        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.author);
        if (appCompatTextViewFindChildViewById != null) {
            i = R.id.avatar;
            RoundCornerImageView roundCornerImageView = (RoundCornerImageView) ViewBindings.findChildViewById(view, R.id.avatar);
            if (roundCornerImageView != null) {
                i = R.id.body;
                AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.body);
                if (appCompatTextViewFindChildViewById2 != null) {
                    i = R.id.examStars;
                    AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.examStars);
                    if (appCompatImageViewFindChildViewById != null) {
                        i = R.id.identity;
                        AppCompatTextView appCompatTextViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.identity);
                        if (appCompatTextViewFindChildViewById3 != null) {
                            i = R.id.reviewCard;
                            ShapeLinearLayout shapeLinearLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.reviewCard);
                            if (shapeLinearLayoutFindChildViewById != null) {
                                i = R.id.stars;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.stars);
                                if (linearLayout != null) {
                                    i = 2131363429;
                                    AppCompatTextView appCompatTextViewFindChildViewById4 = ViewBindings.findChildViewById(view, 2131363429);
                                    if (appCompatTextViewFindChildViewById4 != null) {
                                        return new ItemOnboardingReviewBinding((FrameLayout) view, appCompatTextViewFindChildViewById, roundCornerImageView, appCompatTextViewFindChildViewById2, appCompatImageViewFindChildViewById, appCompatTextViewFindChildViewById3, shapeLinearLayoutFindChildViewById, linearLayout, appCompatTextViewFindChildViewById4);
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
    public static ItemOnboardingReviewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemOnboardingReviewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_onboarding_review, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public FrameLayout getRoot() {
        return this.a;
    }
}
