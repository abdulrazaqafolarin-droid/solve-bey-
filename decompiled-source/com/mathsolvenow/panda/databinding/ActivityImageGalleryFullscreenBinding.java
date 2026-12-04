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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityImageGalleryFullscreenBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayout bottomInfoContainer;

    @NonNull
    public final AppCompatImageView btnClose;

    @NonNull
    public final AppCompatTextView descriptionText;

    @NonNull
    public final AppCompatImageView dislikeButton;

    @NonNull
    public final FrameLayout dislikeContainer;

    @NonNull
    public final LinearLayout domainContainer;

    @NonNull
    public final AppCompatTextView domainLabel;

    @NonNull
    public final AppCompatImageView domainLogo;

    @NonNull
    public final LinearLayout feedbackContainer;

    @NonNull
    public final AppCompatTextView feedbackLabel;

    @NonNull
    public final ViewPager2 imagePager;

    @NonNull
    public final AppCompatImageView likeButton;

    @NonNull
    public final FrameLayout likeContainer;

    @NonNull
    public final AppCompatTextView pageLabel;

    @NonNull
    public final ConstraintLayout rootLayout;

    public ActivityImageGalleryFullscreenBinding(Object obj, View view, int i, LinearLayout linearLayout, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, AppCompatImageView appCompatImageView2, FrameLayout frameLayout, LinearLayout linearLayout2, AppCompatTextView appCompatTextView2, AppCompatImageView appCompatImageView3, LinearLayout linearLayout3, AppCompatTextView appCompatTextView3, ViewPager2 viewPager2, AppCompatImageView appCompatImageView4, FrameLayout frameLayout2, AppCompatTextView appCompatTextView4, ConstraintLayout constraintLayout) {
        super(obj, view, i);
        this.bottomInfoContainer = linearLayout;
        this.btnClose = appCompatImageView;
        this.descriptionText = appCompatTextView;
        this.dislikeButton = appCompatImageView2;
        this.dislikeContainer = frameLayout;
        this.domainContainer = linearLayout2;
        this.domainLabel = appCompatTextView2;
        this.domainLogo = appCompatImageView3;
        this.feedbackContainer = linearLayout3;
        this.feedbackLabel = appCompatTextView3;
        this.imagePager = viewPager2;
        this.likeButton = appCompatImageView4;
        this.likeContainer = frameLayout2;
        this.pageLabel = appCompatTextView4;
        this.rootLayout = constraintLayout;
    }

    public static ActivityImageGalleryFullscreenBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityImageGalleryFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityImageGalleryFullscreenBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityImageGalleryFullscreenBinding) ViewDataBinding.bind(obj, view, R.layout.activity_image_gallery_fullscreen);
    }

    @NonNull
    @Deprecated
    public static ActivityImageGalleryFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityImageGalleryFullscreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_image_gallery_fullscreen, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityImageGalleryFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityImageGalleryFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityImageGalleryFullscreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_image_gallery_fullscreen, (ViewGroup) null, false, obj);
    }
}
