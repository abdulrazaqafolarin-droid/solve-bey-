package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityQuestionVideoFullscreenBinding extends ViewDataBinding {

    @NonNull
    public final AppCompatImageView btnClose;

    @NonNull
    public final AppCompatTextView errorText;

    @NonNull
    public final AppCompatTextView feedbackAskingText;

    @NonNull
    public final ShapeLinearLayout feedbackAskingView;

    @NonNull
    public final AppCompatTextView feedbackCancelButton;

    @NonNull
    public final AppCompatTextView feedbackNegativeText;

    @NonNull
    public final ShapeLinearLayout feedbackNegativeView;

    @NonNull
    public final ShapeTextView feedbackOptionDetail;

    @NonNull
    public final ShapeTextView feedbackOptionFast;

    @NonNull
    public final ShapeTextView feedbackOptionGlitch;

    @NonNull
    public final ShapeTextView feedbackOptionQuality;

    @NonNull
    public final ShapeTextView feedbackOptionUnderstand;

    @NonNull
    public final ShapeTextView feedbackOptionWrong;

    @NonNull
    public final LinearLayout feedbackOptionsLayout;

    @NonNull
    public final FrameLayout feedbackOverlay;

    @NonNull
    public final ShapeConstraintLayout feedbackPopupContainer;

    @NonNull
    public final AppCompatTextView feedbackPopupTitle;

    @NonNull
    public final ShapeLinearLayout feedbackPositiveView;

    @NonNull
    public final ShapeTextView feedbackSendButton;

    @NonNull
    public final ShapeLinearLayout feedbackThanksView;

    @NonNull
    public final AppCompatImageView feedbackThumbDown;

    @NonNull
    public final AppCompatImageView feedbackThumbUp;

    @NonNull
    public final ProgressBar loadingProgress;

    @NonNull
    public final AppCompatTextView logoText;

    @NonNull
    public final ConstraintLayout rootLayout;

    @NonNull
    public final WebView videoWebView;

    public ActivityQuestionVideoFullscreenBinding(Object obj, View view, int i, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, ShapeLinearLayout shapeLinearLayout, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, ShapeLinearLayout shapeLinearLayout2, ShapeTextView shapeTextView, ShapeTextView shapeTextView2, ShapeTextView shapeTextView3, ShapeTextView shapeTextView4, ShapeTextView shapeTextView5, ShapeTextView shapeTextView6, LinearLayout linearLayout, FrameLayout frameLayout, ShapeConstraintLayout shapeConstraintLayout, AppCompatTextView appCompatTextView5, ShapeLinearLayout shapeLinearLayout3, ShapeTextView shapeTextView7, ShapeLinearLayout shapeLinearLayout4, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, ProgressBar progressBar, AppCompatTextView appCompatTextView6, ConstraintLayout constraintLayout, WebView webView) {
        super(obj, view, i);
        this.btnClose = appCompatImageView;
        this.errorText = appCompatTextView;
        this.feedbackAskingText = appCompatTextView2;
        this.feedbackAskingView = shapeLinearLayout;
        this.feedbackCancelButton = appCompatTextView3;
        this.feedbackNegativeText = appCompatTextView4;
        this.feedbackNegativeView = shapeLinearLayout2;
        this.feedbackOptionDetail = shapeTextView;
        this.feedbackOptionFast = shapeTextView2;
        this.feedbackOptionGlitch = shapeTextView3;
        this.feedbackOptionQuality = shapeTextView4;
        this.feedbackOptionUnderstand = shapeTextView5;
        this.feedbackOptionWrong = shapeTextView6;
        this.feedbackOptionsLayout = linearLayout;
        this.feedbackOverlay = frameLayout;
        this.feedbackPopupContainer = shapeConstraintLayout;
        this.feedbackPopupTitle = appCompatTextView5;
        this.feedbackPositiveView = shapeLinearLayout3;
        this.feedbackSendButton = shapeTextView7;
        this.feedbackThanksView = shapeLinearLayout4;
        this.feedbackThumbDown = appCompatImageView2;
        this.feedbackThumbUp = appCompatImageView3;
        this.loadingProgress = progressBar;
        this.logoText = appCompatTextView6;
        this.rootLayout = constraintLayout;
        this.videoWebView = webView;
    }

    public static ActivityQuestionVideoFullscreenBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityQuestionVideoFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityQuestionVideoFullscreenBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityQuestionVideoFullscreenBinding) ViewDataBinding.bind(obj, view, R.layout.activity_question_video_fullscreen);
    }

    @NonNull
    @Deprecated
    public static ActivityQuestionVideoFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityQuestionVideoFullscreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_question_video_fullscreen, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityQuestionVideoFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityQuestionVideoFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityQuestionVideoFullscreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_question_video_fullscreen, (ViewGroup) null, false, obj);
    }
}
