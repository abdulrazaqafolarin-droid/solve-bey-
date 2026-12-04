package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.Barrier;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.RoundCornerImageView;
import com.yalantis.ucrop.view.UCropView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityMultiPhotoBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayout bottomRow;

    @NonNull
    public final AppCompatImageView btnClose;

    @NonNull
    public final AppCompatImageView btnEditDelete;

    @NonNull
    public final AppCompatImageView btnFlash;

    @NonNull
    public final LinearLayout btnPhotos;

    @NonNull
    public final AppCompatImageView btnRotate;

    @NonNull
    public final AppCompatImageView btnShutter;

    @NonNull
    public final AppCompatImageView btnShutterCrop;

    @NonNull
    public final ShapeTextView btnSolve;

    @NonNull
    public final LinearLayout cameraBar;

    @NonNull
    public final UCropView editCropView;

    @NonNull
    public final LinearLayout firstPhotoContainer;

    @NonNull
    public final RoundCornerImageView ivFirstThumbnail;

    @NonNull
    public final ShapeFrameLayout layoutFirstThumbnail;

    @NonNull
    public final PreviewView previewView;

    @NonNull
    public final RecyclerView rvThumbnails;

    @NonNull
    public final Barrier topBarBarrier;

    @NonNull
    public final ShapeTextView viewFirstSeparator;

    public ActivityMultiPhotoBinding(Object obj, View view, int i, LinearLayout linearLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, LinearLayout linearLayout2, AppCompatImageView appCompatImageView4, AppCompatImageView appCompatImageView5, AppCompatImageView appCompatImageView6, ShapeTextView shapeTextView, LinearLayout linearLayout3, UCropView uCropView, LinearLayout linearLayout4, RoundCornerImageView roundCornerImageView, ShapeFrameLayout shapeFrameLayout, PreviewView previewView, RecyclerView recyclerView, Barrier barrier, ShapeTextView shapeTextView2) {
        super(obj, view, i);
        this.bottomRow = linearLayout;
        this.btnClose = appCompatImageView;
        this.btnEditDelete = appCompatImageView2;
        this.btnFlash = appCompatImageView3;
        this.btnPhotos = linearLayout2;
        this.btnRotate = appCompatImageView4;
        this.btnShutter = appCompatImageView5;
        this.btnShutterCrop = appCompatImageView6;
        this.btnSolve = shapeTextView;
        this.cameraBar = linearLayout3;
        this.editCropView = uCropView;
        this.firstPhotoContainer = linearLayout4;
        this.ivFirstThumbnail = roundCornerImageView;
        this.layoutFirstThumbnail = shapeFrameLayout;
        this.previewView = previewView;
        this.rvThumbnails = recyclerView;
        this.topBarBarrier = barrier;
        this.viewFirstSeparator = shapeTextView2;
    }

    public static ActivityMultiPhotoBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityMultiPhotoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityMultiPhotoBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityMultiPhotoBinding) ViewDataBinding.bind(obj, view, R.layout.activity_multi_photo);
    }

    @NonNull
    @Deprecated
    public static ActivityMultiPhotoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityMultiPhotoBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_multi_photo, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityMultiPhotoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityMultiPhotoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityMultiPhotoBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_multi_photo, (ViewGroup) null, false, obj);
    }
}
