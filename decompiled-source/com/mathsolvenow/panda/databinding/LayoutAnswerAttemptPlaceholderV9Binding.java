package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.mathsolvenow.panda.R;
import me.grantland.widget.AutofitTextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class LayoutAnswerAttemptPlaceholderV9Binding extends ViewDataBinding {

    @NonNull
    public final ConstraintLayout animationLayout;

    @NonNull
    public final LinearLayout errorView;

    @NonNull
    public final AppCompatImageView imgEorroView;

    @NonNull
    public final LottieAnimationView solveAnimationView;

    @NonNull
    public final FrameLayout texViewV4Container;

    @NonNull
    public final AutofitTextView tvSolveAnimation;

    public LayoutAnswerAttemptPlaceholderV9Binding(Object obj, View view, int i, ConstraintLayout constraintLayout, LinearLayout linearLayout, AppCompatImageView appCompatImageView, LottieAnimationView lottieAnimationView, FrameLayout frameLayout, AutofitTextView autofitTextView) {
        super(obj, view, i);
        this.animationLayout = constraintLayout;
        this.errorView = linearLayout;
        this.imgEorroView = appCompatImageView;
        this.solveAnimationView = lottieAnimationView;
        this.texViewV4Container = frameLayout;
        this.tvSolveAnimation = autofitTextView;
    }

    public static LayoutAnswerAttemptPlaceholderV9Binding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static LayoutAnswerAttemptPlaceholderV9Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutAnswerAttemptPlaceholderV9Binding bind(@NonNull View view, @Nullable Object obj) {
        return (LayoutAnswerAttemptPlaceholderV9Binding) ViewDataBinding.bind(obj, view, R.layout.layout_answer_attempt_placeholder_v9);
    }

    @NonNull
    @Deprecated
    public static LayoutAnswerAttemptPlaceholderV9Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (LayoutAnswerAttemptPlaceholderV9Binding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_answer_attempt_placeholder_v9, viewGroup, z, obj);
    }

    @NonNull
    public static LayoutAnswerAttemptPlaceholderV9Binding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LayoutAnswerAttemptPlaceholderV9Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (LayoutAnswerAttemptPlaceholderV9Binding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_answer_attempt_placeholder_v9, (ViewGroup) null, false, obj);
    }
}
