package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ActivityNewOnboardingBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final AppCompatImageView back;

    @NonNull
    public final LinearLayout buttonBar;

    @NonNull
    public final ShapeTextView continueButton;

    @NonNull
    public final ViewOnboardingDateSummaryBinding dateSummary;

    @NonNull
    public final ViewOnboardingMediaBinding media;

    @NonNull
    public final Space mediaSpacer;

    @NonNull
    public final LinearLayout navigation;

    @NonNull
    public final LinearLayout options;

    @NonNull
    public final ShapeFrameLayout progress;

    @NonNull
    public final ShapeFrameLayout progressTrack;

    @NonNull
    public final FrameLayout root;

    @NonNull
    public final LinearLayout safeContent;

    @NonNull
    public final AppCompatEditText search;

    @NonNull
    public final ShapeFrameLayout searchBox;

    @NonNull
    public final LinearLayout searchResults;

    @NonNull
    public final AppCompatTextView searchStatus;

    @NonNull
    public final LinearLayout stepContent;

    @NonNull
    public final ScrollView stepScroll;

    @NonNull
    public final AppCompatTextView stepSubtitle;

    @NonNull
    public final AppCompatTextView stepTitle;

    @NonNull
    public final ViewOnboardingWelcomeBinding welcome;

    public ActivityNewOnboardingBinding(@NonNull FrameLayout frameLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull LinearLayout linearLayout, @NonNull ShapeTextView shapeTextView, @NonNull ViewOnboardingDateSummaryBinding viewOnboardingDateSummaryBinding, @NonNull ViewOnboardingMediaBinding viewOnboardingMediaBinding, @NonNull Space space, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull ShapeFrameLayout shapeFrameLayout, @NonNull ShapeFrameLayout shapeFrameLayout2, @NonNull FrameLayout frameLayout2, @NonNull LinearLayout linearLayout4, @NonNull AppCompatEditText appCompatEditText, @NonNull ShapeFrameLayout shapeFrameLayout3, @NonNull LinearLayout linearLayout5, @NonNull AppCompatTextView appCompatTextView, @NonNull LinearLayout linearLayout6, @NonNull ScrollView scrollView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatTextView appCompatTextView3, @NonNull ViewOnboardingWelcomeBinding viewOnboardingWelcomeBinding) {
        this.a = frameLayout;
        this.back = appCompatImageView;
        this.buttonBar = linearLayout;
        this.continueButton = shapeTextView;
        this.dateSummary = viewOnboardingDateSummaryBinding;
        this.media = viewOnboardingMediaBinding;
        this.mediaSpacer = space;
        this.navigation = linearLayout2;
        this.options = linearLayout3;
        this.progress = shapeFrameLayout;
        this.progressTrack = shapeFrameLayout2;
        this.root = frameLayout2;
        this.safeContent = linearLayout4;
        this.search = appCompatEditText;
        this.searchBox = shapeFrameLayout3;
        this.searchResults = linearLayout5;
        this.searchStatus = appCompatTextView;
        this.stepContent = linearLayout6;
        this.stepScroll = scrollView;
        this.stepSubtitle = appCompatTextView2;
        this.stepTitle = appCompatTextView3;
        this.welcome = viewOnboardingWelcomeBinding;
    }

    @NonNull
    public static ActivityNewOnboardingBinding bind(@NonNull View view) {
        int i = R.id.back;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.back);
        if (appCompatImageViewFindChildViewById != null) {
            i = R.id.buttonBar;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.buttonBar);
            if (linearLayout != null) {
                i = R.id.continueButton;
                ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.continueButton);
                if (shapeTextViewFindChildViewById != null) {
                    i = R.id.dateSummary;
                    View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.dateSummary);
                    if (viewFindChildViewById != null) {
                        ViewOnboardingDateSummaryBinding viewOnboardingDateSummaryBindingBind = ViewOnboardingDateSummaryBinding.bind(viewFindChildViewById);
                        i = R.id.media;
                        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.media);
                        if (viewFindChildViewById2 != null) {
                            ViewOnboardingMediaBinding viewOnboardingMediaBindingBind = ViewOnboardingMediaBinding.bind(viewFindChildViewById2);
                            i = R.id.mediaSpacer;
                            Space space = (Space) ViewBindings.findChildViewById(view, R.id.mediaSpacer);
                            if (space != null) {
                                i = R.id.navigation;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.navigation);
                                if (linearLayout2 != null) {
                                    i = R.id.options;
                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.options);
                                    if (linearLayout3 != null) {
                                        i = R.id.progress;
                                        ShapeFrameLayout shapeFrameLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.progress);
                                        if (shapeFrameLayoutFindChildViewById != null) {
                                            i = R.id.progressTrack;
                                            ShapeFrameLayout shapeFrameLayoutFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.progressTrack);
                                            if (shapeFrameLayoutFindChildViewById2 != null) {
                                                FrameLayout frameLayout = (FrameLayout) view;
                                                i = R.id.safeContent;
                                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.safeContent);
                                                if (linearLayout4 != null) {
                                                    i = R.id.search;
                                                    AppCompatEditText appCompatEditTextFindChildViewById = ViewBindings.findChildViewById(view, R.id.search);
                                                    if (appCompatEditTextFindChildViewById != null) {
                                                        i = R.id.searchBox;
                                                        ShapeFrameLayout shapeFrameLayoutFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.searchBox);
                                                        if (shapeFrameLayoutFindChildViewById3 != null) {
                                                            i = R.id.searchResults;
                                                            LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.searchResults);
                                                            if (linearLayout5 != null) {
                                                                i = R.id.searchStatus;
                                                                AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.searchStatus);
                                                                if (appCompatTextViewFindChildViewById != null) {
                                                                    i = R.id.stepContent;
                                                                    LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.stepContent);
                                                                    if (linearLayout6 != null) {
                                                                        i = R.id.stepScroll;
                                                                        ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, R.id.stepScroll);
                                                                        if (scrollView != null) {
                                                                            i = R.id.stepSubtitle;
                                                                            AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.stepSubtitle);
                                                                            if (appCompatTextViewFindChildViewById2 != null) {
                                                                                i = R.id.stepTitle;
                                                                                AppCompatTextView appCompatTextViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.stepTitle);
                                                                                if (appCompatTextViewFindChildViewById3 != null) {
                                                                                    i = R.id.welcome;
                                                                                    View viewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.welcome);
                                                                                    if (viewFindChildViewById3 != null) {
                                                                                        return new ActivityNewOnboardingBinding(frameLayout, appCompatImageViewFindChildViewById, linearLayout, shapeTextViewFindChildViewById, viewOnboardingDateSummaryBindingBind, viewOnboardingMediaBindingBind, space, linearLayout2, linearLayout3, shapeFrameLayoutFindChildViewById, shapeFrameLayoutFindChildViewById2, frameLayout, linearLayout4, appCompatEditTextFindChildViewById, shapeFrameLayoutFindChildViewById3, linearLayout5, appCompatTextViewFindChildViewById, linearLayout6, scrollView, appCompatTextViewFindChildViewById2, appCompatTextViewFindChildViewById3, ViewOnboardingWelcomeBinding.bind(viewFindChildViewById3));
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityNewOnboardingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityNewOnboardingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_new_onboarding, viewGroup, false);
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
