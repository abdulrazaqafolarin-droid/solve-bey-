package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.TeXViewV4;
import com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationPhotoView;
import com.mathsolvenow.panda.ui.view.TopRoundedClipLayout;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityVisualAnnotationFullscreenBinding extends ViewDataBinding {

    @NonNull
    public final TopRoundedClipLayout annotationWebContainer;

    @NonNull
    public final TeXViewV4 annotationWebView;

    @NonNull
    public final AppCompatImageView btnClose;

    @NonNull
    public final FrameLayout dragArea;

    @NonNull
    public final View dragIndicator;

    @NonNull
    public final VisualAnnotationPhotoView photoView;

    @NonNull
    public final ConstraintLayout rootLayout;

    @NonNull
    public final AppCompatTextView titleText;

    @NonNull
    public final ConstraintLayout topBar;

    public ActivityVisualAnnotationFullscreenBinding(Object obj, View view, int i, TopRoundedClipLayout topRoundedClipLayout, TeXViewV4 teXViewV4, AppCompatImageView appCompatImageView, FrameLayout frameLayout, View view2, VisualAnnotationPhotoView visualAnnotationPhotoView, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, ConstraintLayout constraintLayout2) {
        super(obj, view, i);
        this.annotationWebContainer = topRoundedClipLayout;
        this.annotationWebView = teXViewV4;
        this.btnClose = appCompatImageView;
        this.dragArea = frameLayout;
        this.dragIndicator = view2;
        this.photoView = visualAnnotationPhotoView;
        this.rootLayout = constraintLayout;
        this.titleText = appCompatTextView;
        this.topBar = constraintLayout2;
    }

    public static ActivityVisualAnnotationFullscreenBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityVisualAnnotationFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityVisualAnnotationFullscreenBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityVisualAnnotationFullscreenBinding) ViewDataBinding.bind(obj, view, R.layout.activity_visual_annotation_fullscreen);
    }

    @NonNull
    @Deprecated
    public static ActivityVisualAnnotationFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityVisualAnnotationFullscreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_visual_annotation_fullscreen, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityVisualAnnotationFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityVisualAnnotationFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityVisualAnnotationFullscreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_visual_annotation_fullscreen, (ViewGroup) null, false, obj);
    }
}
