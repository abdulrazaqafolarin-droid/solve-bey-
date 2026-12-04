package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.AnswerFeedbackButtonsView;
import com.mathsolvenow.panda.ui.view.RoundCornerImageView;
import com.mathsolvenow.panda.ui.view.SolvelyInputView;
import eightbitlab.com.blurview.BlurView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivitySolveyStreamDetailBinding extends ViewDataBinding {

    @NonNull
    public final AnswerFeedbackButtonsView answerFeedbackButtons;

    @NonNull
    public final TabLayout answersIndicator;

    @NonNull
    public final ViewPager2 answersPager;

    @NonNull
    public final BlurView blurOcclusion;

    @NonNull
    public final TextView btnBack;

    @NonNull
    public final ShapeTextView btnStartVip;

    @NonNull
    public final AppCompatImageView ivMoreAISparkle;

    @NonNull
    public final AppCompatImageView ivVipTop;

    @NonNull
    public final ConstraintLayout layoutAnswerOcclusion;

    @NonNull
    public final ShapeFrameLayout layoutImage;

    @NonNull
    public final ViewLanguageSwitchButtonBinding layoutLanguageSwitch;

    @NonNull
    public final ConstraintLayout layoutSendAsk;

    @NonNull
    public final FrameLayout layoutTab;

    @NonNull
    public final ShapeConstraintLayout layoutTop;

    @NonNull
    public final ShapeConstraintLayout multiModelContainer;

    @NonNull
    public final TabLayout multiModelTabLayout;

    @NonNull
    public final RelativeLayout solveRootView;

    @NonNull
    public final NestedScrollView solveScrollView;

    @NonNull
    public final SolvelyInputView solvelyInputView;

    @NonNull
    public final AppCompatTextView tvCurrentModelName;

    @NonNull
    public final AppCompatTextView tvVip;

    @NonNull
    public final RoundCornerImageView viewImage;

    @NonNull
    public final View viewTop;

    public ActivitySolveyStreamDetailBinding(Object obj, View view, int i, AnswerFeedbackButtonsView answerFeedbackButtonsView, TabLayout tabLayout, ViewPager2 viewPager2, BlurView blurView, TextView textView, ShapeTextView shapeTextView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ConstraintLayout constraintLayout, ShapeFrameLayout shapeFrameLayout, ViewLanguageSwitchButtonBinding viewLanguageSwitchButtonBinding, ConstraintLayout constraintLayout2, FrameLayout frameLayout, ShapeConstraintLayout shapeConstraintLayout, ShapeConstraintLayout shapeConstraintLayout2, TabLayout tabLayout2, RelativeLayout relativeLayout, NestedScrollView nestedScrollView, SolvelyInputView solvelyInputView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, RoundCornerImageView roundCornerImageView, View view2) {
        super(obj, view, i);
        this.answerFeedbackButtons = answerFeedbackButtonsView;
        this.answersIndicator = tabLayout;
        this.answersPager = viewPager2;
        this.blurOcclusion = blurView;
        this.btnBack = textView;
        this.btnStartVip = shapeTextView;
        this.ivMoreAISparkle = appCompatImageView;
        this.ivVipTop = appCompatImageView2;
        this.layoutAnswerOcclusion = constraintLayout;
        this.layoutImage = shapeFrameLayout;
        this.layoutLanguageSwitch = viewLanguageSwitchButtonBinding;
        this.layoutSendAsk = constraintLayout2;
        this.layoutTab = frameLayout;
        this.layoutTop = shapeConstraintLayout;
        this.multiModelContainer = shapeConstraintLayout2;
        this.multiModelTabLayout = tabLayout2;
        this.solveRootView = relativeLayout;
        this.solveScrollView = nestedScrollView;
        this.solvelyInputView = solvelyInputView;
        this.tvCurrentModelName = appCompatTextView;
        this.tvVip = appCompatTextView2;
        this.viewImage = roundCornerImageView;
        this.viewTop = view2;
    }

    public static ActivitySolveyStreamDetailBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivitySolveyStreamDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivitySolveyStreamDetailBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivitySolveyStreamDetailBinding) ViewDataBinding.bind(obj, view, R.layout.activity_solvey_stream_detail);
    }

    @NonNull
    @Deprecated
    public static ActivitySolveyStreamDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivitySolveyStreamDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_solvey_stream_detail, viewGroup, z, obj);
    }

    @NonNull
    public static ActivitySolveyStreamDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivitySolveyStreamDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivitySolveyStreamDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_solvey_stream_detail, (ViewGroup) null, false, obj);
    }
}
