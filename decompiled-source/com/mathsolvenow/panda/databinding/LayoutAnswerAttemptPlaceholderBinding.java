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
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.detail.HelpfulSolutionView;
import com.mathsolvenow.panda.ui.view.UpgradeVipView;
import me.grantland.widget.AutofitTextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class LayoutAnswerAttemptPlaceholderBinding extends ViewDataBinding {

    @NonNull
    public final ConstraintLayout animationLayout;

    @NonNull
    public final LinearLayout errorView;

    @NonNull
    public final HelpfulSolutionView helpfulSolutionView;

    @NonNull
    public final AppCompatImageView imgEorroView;

    @NonNull
    public final ConstraintLayout layoutAskHistory;

    @NonNull
    public final LinearLayout lySteps;

    @NonNull
    public final View placeholderView;

    @NonNull
    public final LottieAnimationView solveAnimationView;

    @NonNull
    public final AppCompatTextView tvAskHistory;

    @NonNull
    public final AutofitTextView tvSolveAnimation;

    @NonNull
    public final UpgradeVipView upgradeVipView;

    @NonNull
    public final View viewAskHistory;

    @NonNull
    public final View viewAskHistoryArrow;

    public LayoutAnswerAttemptPlaceholderBinding(Object obj, View view, int i, ConstraintLayout constraintLayout, LinearLayout linearLayout, HelpfulSolutionView helpfulSolutionView, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout2, LinearLayout linearLayout2, View view2, LottieAnimationView lottieAnimationView, AppCompatTextView appCompatTextView, AutofitTextView autofitTextView, UpgradeVipView upgradeVipView, View view3, View view4) {
        super(obj, view, i);
        this.animationLayout = constraintLayout;
        this.errorView = linearLayout;
        this.helpfulSolutionView = helpfulSolutionView;
        this.imgEorroView = appCompatImageView;
        this.layoutAskHistory = constraintLayout2;
        this.lySteps = linearLayout2;
        this.placeholderView = view2;
        this.solveAnimationView = lottieAnimationView;
        this.tvAskHistory = appCompatTextView;
        this.tvSolveAnimation = autofitTextView;
        this.upgradeVipView = upgradeVipView;
        this.viewAskHistory = view3;
        this.viewAskHistoryArrow = view4;
    }

    public static LayoutAnswerAttemptPlaceholderBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static LayoutAnswerAttemptPlaceholderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutAnswerAttemptPlaceholderBinding bind(@NonNull View view, @Nullable Object obj) {
        return (LayoutAnswerAttemptPlaceholderBinding) ViewDataBinding.bind(obj, view, R.layout.layout_answer_attempt_placeholder);
    }

    @NonNull
    @Deprecated
    public static LayoutAnswerAttemptPlaceholderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (LayoutAnswerAttemptPlaceholderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_answer_attempt_placeholder, viewGroup, z, obj);
    }

    @NonNull
    public static LayoutAnswerAttemptPlaceholderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LayoutAnswerAttemptPlaceholderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (LayoutAnswerAttemptPlaceholderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_answer_attempt_placeholder, (ViewGroup) null, false, obj);
    }
}
