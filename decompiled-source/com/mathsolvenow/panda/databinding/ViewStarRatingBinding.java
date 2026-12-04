package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewStarRatingBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final LinearLayout layoutStar;

    @NonNull
    public final LottieAnimationView lottieStar;

    @NonNull
    public final AppCompatImageView star1;

    @NonNull
    public final AppCompatImageView star2;

    @NonNull
    public final AppCompatImageView star3;

    @NonNull
    public final AppCompatImageView star4;

    @NonNull
    public final AppCompatImageView star5;

    @NonNull
    public final FrameLayout starRatingRoot;

    public ViewStarRatingBinding(@NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout, @NonNull LottieAnimationView lottieAnimationView, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull AppCompatImageView appCompatImageView3, @NonNull AppCompatImageView appCompatImageView4, @NonNull AppCompatImageView appCompatImageView5, @NonNull FrameLayout frameLayout2) {
        this.a = frameLayout;
        this.layoutStar = linearLayout;
        this.lottieStar = lottieAnimationView;
        this.star1 = appCompatImageView;
        this.star2 = appCompatImageView2;
        this.star3 = appCompatImageView3;
        this.star4 = appCompatImageView4;
        this.star5 = appCompatImageView5;
        this.starRatingRoot = frameLayout2;
    }

    @NonNull
    public static ViewStarRatingBinding bind(@NonNull View view) {
        int i = R.id.layoutStar;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.layoutStar);
        if (linearLayout != null) {
            i = R.id.lottieStar;
            LottieAnimationView lottieAnimationViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.lottieStar);
            if (lottieAnimationViewFindChildViewById != null) {
                i = R.id.star1;
                AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.star1);
                if (appCompatImageViewFindChildViewById != null) {
                    i = R.id.star2;
                    AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.star2);
                    if (appCompatImageViewFindChildViewById2 != null) {
                        i = R.id.star3;
                        AppCompatImageView appCompatImageViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.star3);
                        if (appCompatImageViewFindChildViewById3 != null) {
                            i = R.id.star4;
                            AppCompatImageView appCompatImageViewFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.star4);
                            if (appCompatImageViewFindChildViewById4 != null) {
                                i = R.id.star5;
                                AppCompatImageView appCompatImageViewFindChildViewById5 = ViewBindings.findChildViewById(view, R.id.star5);
                                if (appCompatImageViewFindChildViewById5 != null) {
                                    FrameLayout frameLayout = (FrameLayout) view;
                                    return new ViewStarRatingBinding(frameLayout, linearLayout, lottieAnimationViewFindChildViewById, appCompatImageViewFindChildViewById, appCompatImageViewFindChildViewById2, appCompatImageViewFindChildViewById3, appCompatImageViewFindChildViewById4, appCompatImageViewFindChildViewById5, frameLayout);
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
    public static ViewStarRatingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewStarRatingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_star_rating, viewGroup, false);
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
