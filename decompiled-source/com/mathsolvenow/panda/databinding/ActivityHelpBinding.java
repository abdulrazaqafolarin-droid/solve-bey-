package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.TitleView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ActivityHelpBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final ShapeConstraintLayout bottomNav;

    @NonNull
    public final ShapeLinearLayout cardStepDetail;

    @NonNull
    public final LottieAnimationView ivStep1;

    @NonNull
    public final LinearLayout layoutHistory;

    @NonNull
    public final NestedScrollView layoutScroll;

    @NonNull
    public final AppCompatImageView navAiTutor;

    @NonNull
    public final View navHistory;

    @NonNull
    public final AppCompatImageView navMe;

    @NonNull
    public final AppCompatImageView navScan;

    @NonNull
    public final TitleView titleView;

    @NonNull
    public final TextView tvStep1Desc;

    @NonNull
    public final TextView tvStep1Title;

    @NonNull
    public final TextView tvStep2Desc;

    @NonNull
    public final TextView tvStep2Title;

    @NonNull
    public final TextView tvStep3Desc;

    @NonNull
    public final TextView tvStep3Title;

    public ActivityHelpBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull ShapeLinearLayout shapeLinearLayout, @NonNull LottieAnimationView lottieAnimationView, @NonNull LinearLayout linearLayout, @NonNull NestedScrollView nestedScrollView, @NonNull AppCompatImageView appCompatImageView, @NonNull View view, @NonNull AppCompatImageView appCompatImageView2, @NonNull AppCompatImageView appCompatImageView3, @NonNull TitleView titleView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6) {
        this.a = constraintLayout;
        this.bottomNav = shapeConstraintLayout;
        this.cardStepDetail = shapeLinearLayout;
        this.ivStep1 = lottieAnimationView;
        this.layoutHistory = linearLayout;
        this.layoutScroll = nestedScrollView;
        this.navAiTutor = appCompatImageView;
        this.navHistory = view;
        this.navMe = appCompatImageView2;
        this.navScan = appCompatImageView3;
        this.titleView = titleView;
        this.tvStep1Desc = textView;
        this.tvStep1Title = textView2;
        this.tvStep2Desc = textView3;
        this.tvStep2Title = textView4;
        this.tvStep3Desc = textView5;
        this.tvStep3Title = textView6;
    }

    @NonNull
    public static ActivityHelpBinding bind(@NonNull View view) {
        int i = R.id.bottomNav;
        ShapeConstraintLayout shapeConstraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.bottomNav);
        if (shapeConstraintLayoutFindChildViewById != null) {
            i = R.id.cardStepDetail;
            ShapeLinearLayout shapeLinearLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.cardStepDetail);
            if (shapeLinearLayoutFindChildViewById != null) {
                i = R.id.ivStep1;
                LottieAnimationView lottieAnimationViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivStep1);
                if (lottieAnimationViewFindChildViewById != null) {
                    i = R.id.layoutHistory;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.layoutHistory);
                    if (linearLayout != null) {
                        i = R.id.layoutScroll;
                        NestedScrollView nestedScrollViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutScroll);
                        if (nestedScrollViewFindChildViewById != null) {
                            i = R.id.navAiTutor;
                            AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.navAiTutor);
                            if (appCompatImageViewFindChildViewById != null) {
                                i = R.id.navHistory;
                                View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.navHistory);
                                if (viewFindChildViewById != null) {
                                    i = R.id.navMe;
                                    AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.navMe);
                                    if (appCompatImageViewFindChildViewById2 != null) {
                                        i = R.id.navScan;
                                        AppCompatImageView appCompatImageViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.navScan);
                                        if (appCompatImageViewFindChildViewById3 != null) {
                                            i = R.id.titleView;
                                            TitleView titleView = (TitleView) ViewBindings.findChildViewById(view, R.id.titleView);
                                            if (titleView != null) {
                                                i = R.id.tvStep1Desc;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.tvStep1Desc);
                                                if (textView != null) {
                                                    i = R.id.tvStep1Title;
                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.tvStep1Title);
                                                    if (textView2 != null) {
                                                        i = R.id.tvStep2Desc;
                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.tvStep2Desc);
                                                        if (textView3 != null) {
                                                            i = R.id.tvStep2Title;
                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.tvStep2Title);
                                                            if (textView4 != null) {
                                                                i = R.id.tvStep3Desc;
                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R.id.tvStep3Desc);
                                                                if (textView5 != null) {
                                                                    i = R.id.tvStep3Title;
                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R.id.tvStep3Title);
                                                                    if (textView6 != null) {
                                                                        return new ActivityHelpBinding((ConstraintLayout) view, shapeConstraintLayoutFindChildViewById, shapeLinearLayoutFindChildViewById, lottieAnimationViewFindChildViewById, linearLayout, nestedScrollViewFindChildViewById, appCompatImageViewFindChildViewById, viewFindChildViewById, appCompatImageViewFindChildViewById2, appCompatImageViewFindChildViewById3, titleView, textView, textView2, textView3, textView4, textView5, textView6);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityHelpBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityHelpBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_help, viewGroup, false);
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
