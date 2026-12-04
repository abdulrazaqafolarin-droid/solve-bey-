package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.CustomProgressBar;
import com.mathsolvenow.panda.ui.view.MultiPhotoOcrUCropView;
import com.mathsolvenow.panda.ui.view.TypewriterTextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityOcrBinding extends ViewDataBinding {

    @NonNull
    public final TextView back;

    @NonNull
    public final AppCompatImageView bgView;

    @NonNull
    public final TextView btnSnapAnother;

    @NonNull
    public final CardView cardView;

    @NonNull
    public final AppCompatImageView cropView;

    @NonNull
    public final Group groupOldOcr;

    @NonNull
    public final AppCompatImageView iv1;

    @NonNull
    public final AppCompatImageView iv2;

    @NonNull
    public final ConstraintLayout lyTulin;

    @NonNull
    public final View masked;

    @NonNull
    public final MultiPhotoOcrUCropView multiPhotoOcrCropView;

    @NonNull
    public final CustomProgressBar pbProgress;

    @NonNull
    public final AppCompatImageView scanView;

    @NonNull
    public final TypewriterTextView tvResult;

    @NonNull
    public final View viewTopStatus;

    public ActivityOcrBinding(Object obj, View view, int i, TextView textView, AppCompatImageView appCompatImageView, TextView textView2, CardView cardView, AppCompatImageView appCompatImageView2, Group group, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, ConstraintLayout constraintLayout, View view2, MultiPhotoOcrUCropView multiPhotoOcrUCropView, CustomProgressBar customProgressBar, AppCompatImageView appCompatImageView5, TypewriterTextView typewriterTextView, View view3) {
        super(obj, view, i);
        this.back = textView;
        this.bgView = appCompatImageView;
        this.btnSnapAnother = textView2;
        this.cardView = cardView;
        this.cropView = appCompatImageView2;
        this.groupOldOcr = group;
        this.iv1 = appCompatImageView3;
        this.iv2 = appCompatImageView4;
        this.lyTulin = constraintLayout;
        this.masked = view2;
        this.multiPhotoOcrCropView = multiPhotoOcrUCropView;
        this.pbProgress = customProgressBar;
        this.scanView = appCompatImageView5;
        this.tvResult = typewriterTextView;
        this.viewTopStatus = view3;
    }

    public static ActivityOcrBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityOcrBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityOcrBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityOcrBinding) ViewDataBinding.bind(obj, view, R.layout.activity_ocr);
    }

    @NonNull
    @Deprecated
    public static ActivityOcrBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityOcrBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_ocr, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityOcrBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityOcrBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityOcrBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_ocr, (ViewGroup) null, false, obj);
    }
}
