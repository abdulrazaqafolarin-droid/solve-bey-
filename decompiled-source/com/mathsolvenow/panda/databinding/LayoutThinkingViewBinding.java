package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class LayoutThinkingViewBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final AppCompatImageView ivCheckAnswer;

    @NonNull
    public final AppCompatImageView ivCollapse;

    @NonNull
    public final AppCompatImageView ivThinkingIcon;

    @NonNull
    public final ShapeLinearLayout layoutShowAnswer;

    @NonNull
    public final ShapeConstraintLayout layoutThinking;

    @NonNull
    public final ConstraintLayout layoutThinkingContent;

    @NonNull
    public final ConstraintLayout layoutThinkingTitle;

    @NonNull
    public final ConstraintLayout layoutTitleLeft;

    @NonNull
    public final LottieAnimationView lottieThinkingTitle;

    @NonNull
    public final FrameLayout texViewThinkingContainer;

    @NonNull
    public final AppCompatTextView tvCheckAnswer;

    @NonNull
    public final TextView tvSeeAll;

    @NonNull
    public final AppCompatTextView tvThinkingTitle;

    @NonNull
    public final ShapeView viewGradientMask;

    public LayoutThinkingViewBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull AppCompatImageView appCompatImageView3, @NonNull ShapeLinearLayout shapeLinearLayout, @NonNull ShapeConstraintLayout shapeConstraintLayout2, @NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull LottieAnimationView lottieAnimationView, @NonNull FrameLayout frameLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull TextView textView, @NonNull AppCompatTextView appCompatTextView2, @NonNull ShapeView shapeView) {
        this.a = shapeConstraintLayout;
        this.ivCheckAnswer = appCompatImageView;
        this.ivCollapse = appCompatImageView2;
        this.ivThinkingIcon = appCompatImageView3;
        this.layoutShowAnswer = shapeLinearLayout;
        this.layoutThinking = shapeConstraintLayout2;
        this.layoutThinkingContent = constraintLayout;
        this.layoutThinkingTitle = constraintLayout2;
        this.layoutTitleLeft = constraintLayout3;
        this.lottieThinkingTitle = lottieAnimationView;
        this.texViewThinkingContainer = frameLayout;
        this.tvCheckAnswer = appCompatTextView;
        this.tvSeeAll = textView;
        this.tvThinkingTitle = appCompatTextView2;
        this.viewGradientMask = shapeView;
    }

    @NonNull
    public static LayoutThinkingViewBinding bind(@NonNull View view) {
        int i = R.id.ivCheckAnswer;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivCheckAnswer);
        if (appCompatImageViewFindChildViewById != null) {
            i = R.id.ivCollapse;
            AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.ivCollapse);
            if (appCompatImageViewFindChildViewById2 != null) {
                i = R.id.ivThinkingIcon;
                AppCompatImageView appCompatImageViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.ivThinkingIcon);
                if (appCompatImageViewFindChildViewById3 != null) {
                    i = R.id.layoutShowAnswer;
                    ShapeLinearLayout shapeLinearLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutShowAnswer);
                    if (shapeLinearLayoutFindChildViewById != null) {
                        ShapeConstraintLayout shapeConstraintLayout = (ShapeConstraintLayout) view;
                        i = R.id.layoutThinkingContent;
                        ConstraintLayout constraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutThinkingContent);
                        if (constraintLayoutFindChildViewById != null) {
                            i = R.id.layoutThinkingTitle;
                            ConstraintLayout constraintLayoutFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.layoutThinkingTitle);
                            if (constraintLayoutFindChildViewById2 != null) {
                                i = R.id.layoutTitleLeft;
                                ConstraintLayout constraintLayoutFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.layoutTitleLeft);
                                if (constraintLayoutFindChildViewById3 != null) {
                                    i = R.id.lottieThinkingTitle;
                                    LottieAnimationView lottieAnimationViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.lottieThinkingTitle);
                                    if (lottieAnimationViewFindChildViewById != null) {
                                        i = R.id.texViewThinkingContainer;
                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.texViewThinkingContainer);
                                        if (frameLayout != null) {
                                            i = R.id.tvCheckAnswer;
                                            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvCheckAnswer);
                                            if (appCompatTextViewFindChildViewById != null) {
                                                i = R.id.tvSeeAll;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.tvSeeAll);
                                                if (textView != null) {
                                                    i = R.id.tvThinkingTitle;
                                                    AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvThinkingTitle);
                                                    if (appCompatTextViewFindChildViewById2 != null) {
                                                        i = R.id.viewGradientMask;
                                                        ShapeView shapeViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.viewGradientMask);
                                                        if (shapeViewFindChildViewById != null) {
                                                            return new LayoutThinkingViewBinding(shapeConstraintLayout, appCompatImageViewFindChildViewById, appCompatImageViewFindChildViewById2, appCompatImageViewFindChildViewById3, shapeLinearLayoutFindChildViewById, shapeConstraintLayout, constraintLayoutFindChildViewById, constraintLayoutFindChildViewById2, constraintLayoutFindChildViewById3, lottieAnimationViewFindChildViewById, frameLayout, appCompatTextViewFindChildViewById, textView, appCompatTextViewFindChildViewById2, shapeViewFindChildViewById);
                                                        }
                                                    }
                                                }
                                            }
                                        }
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
    public static LayoutThinkingViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutThinkingViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_thinking_view, viewGroup, false);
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
