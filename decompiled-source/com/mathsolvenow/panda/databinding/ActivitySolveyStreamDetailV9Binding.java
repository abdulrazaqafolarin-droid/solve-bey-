package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.detail.v9.AnnotationEntryView;
import com.mathsolvenow.panda.ui.detail.v9.ThinkingView;
import com.mathsolvenow.panda.ui.view.AnswerFeedbackButtonsView;
import com.mathsolvenow.panda.ui.view.RoundCornerImageView;
import com.mathsolvenow.panda.ui.view.SolvelyInputView;
import eightbitlab.com.blurview.BlurView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivitySolveyStreamDetailV9Binding extends ViewDataBinding {

    @NonNull
    public final AnnotationEntryView annotationEntryView;

    @NonNull
    public final AnswerFeedbackButtonsView answerFeedbackButtons;

    @NonNull
    public final ViewPager2 answersPager;

    @NonNull
    public final AppBarLayout appBarLayout;

    @NonNull
    public final BlurView blurOcclusion;

    @NonNull
    public final AppCompatImageView btnBack;

    @NonNull
    public final ShapeTextView btnStartVip;

    @NonNull
    public final AppCompatImageView ivVipTop;

    @NonNull
    public final ConstraintLayout layoutAnswerOcclusion;

    @NonNull
    public final ShapeFrameLayout layoutAnswersPager;

    @NonNull
    public final ShapeFrameLayout layoutImage;

    @NonNull
    public final ViewLanguageSwitchButtonBinding layoutLanguageSwitch;

    @NonNull
    public final ShapeConstraintLayout layoutSendAsk;

    @NonNull
    public final ConstraintLayout layoutSolveRoot;

    @NonNull
    public final ShapeConstraintLayout layoutTop;

    @NonNull
    public final ShapeConstraintLayout multiModelContainer;

    @NonNull
    public final ViewSolveModelSelectorEntryBinding navModelSelectorEntry;

    @NonNull
    public final CoordinatorLayout solveRootView;

    @NonNull
    public final SolvelyInputView solvelyInputView;

    @NonNull
    public final ThinkingView thinkingView;

    @NonNull
    public final ShapeTextView tvPhotoIndicator;

    @NonNull
    public final AppCompatTextView tvVip;

    @NonNull
    public final RoundCornerImageView viewImage;

    @NonNull
    public final ViewPager2 vpMultiPhoto;

    public ActivitySolveyStreamDetailV9Binding(Object obj, View view, int i, AnnotationEntryView annotationEntryView, AnswerFeedbackButtonsView answerFeedbackButtonsView, ViewPager2 viewPager2, AppBarLayout appBarLayout, BlurView blurView, AppCompatImageView appCompatImageView, ShapeTextView shapeTextView, AppCompatImageView appCompatImageView2, ConstraintLayout constraintLayout, ShapeFrameLayout shapeFrameLayout, ShapeFrameLayout shapeFrameLayout2, ViewLanguageSwitchButtonBinding viewLanguageSwitchButtonBinding, ShapeConstraintLayout shapeConstraintLayout, ConstraintLayout constraintLayout2, ShapeConstraintLayout shapeConstraintLayout2, ShapeConstraintLayout shapeConstraintLayout3, ViewSolveModelSelectorEntryBinding viewSolveModelSelectorEntryBinding, CoordinatorLayout coordinatorLayout, SolvelyInputView solvelyInputView, ThinkingView thinkingView, ShapeTextView shapeTextView2, AppCompatTextView appCompatTextView, RoundCornerImageView roundCornerImageView, ViewPager2 viewPager3) {
        super(obj, view, i);
        this.annotationEntryView = annotationEntryView;
        this.answerFeedbackButtons = answerFeedbackButtonsView;
        this.answersPager = viewPager2;
        this.appBarLayout = appBarLayout;
        this.blurOcclusion = blurView;
        this.btnBack = appCompatImageView;
        this.btnStartVip = shapeTextView;
        this.ivVipTop = appCompatImageView2;
        this.layoutAnswerOcclusion = constraintLayout;
        this.layoutAnswersPager = shapeFrameLayout;
        this.layoutImage = shapeFrameLayout2;
        this.layoutLanguageSwitch = viewLanguageSwitchButtonBinding;
        this.layoutSendAsk = shapeConstraintLayout;
        this.layoutSolveRoot = constraintLayout2;
        this.layoutTop = shapeConstraintLayout2;
        this.multiModelContainer = shapeConstraintLayout3;
        this.navModelSelectorEntry = viewSolveModelSelectorEntryBinding;
        this.solveRootView = coordinatorLayout;
        this.solvelyInputView = solvelyInputView;
        this.thinkingView = thinkingView;
        this.tvPhotoIndicator = shapeTextView2;
        this.tvVip = appCompatTextView;
        this.viewImage = roundCornerImageView;
        this.vpMultiPhoto = viewPager3;
    }

    public static ActivitySolveyStreamDetailV9Binding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivitySolveyStreamDetailV9Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivitySolveyStreamDetailV9Binding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivitySolveyStreamDetailV9Binding) ViewDataBinding.bind(obj, view, R.layout.activity_solvey_stream_detail_v9);
    }

    @NonNull
    @Deprecated
    public static ActivitySolveyStreamDetailV9Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivitySolveyStreamDetailV9Binding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_solvey_stream_detail_v9, viewGroup, z, obj);
    }

    @NonNull
    public static ActivitySolveyStreamDetailV9Binding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivitySolveyStreamDetailV9Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivitySolveyStreamDetailV9Binding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_solvey_stream_detail_v9, (ViewGroup) null, false, obj);
    }
}
