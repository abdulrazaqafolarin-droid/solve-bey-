package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.GridOverlayView;
import com.mathsolvenow.panda.ui.view.SelectView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class FragmentScanBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayout btnCalculator;

    @NonNull
    public final ImageView btnPhoto;

    @NonNull
    public final AppCompatImageView btnQ;

    @NonNull
    public final AppCompatImageView btnS;

    @NonNull
    public final AppCompatImageButton btnSave;

    @NonNull
    public final AppCompatImageButton btnSaveLoading;

    @NonNull
    public final GridOverlayView gridOverlayView;

    @NonNull
    public final AppCompatImageView icBottomRight;

    @NonNull
    public final ImageView ivCar;

    @NonNull
    public final AppCompatImageView ivPhotoFocus;

    @NonNull
    public final ShapeLinearLayout layoutModeSwitch;

    @NonNull
    public final FrameLayout layoutVip;

    @NonNull
    public final LinearLayout lyBottomButton;

    @NonNull
    public final LinearLayout lyGwc;

    @NonNull
    public final SelectView maskedNewSelectView;

    @NonNull
    public final Group ocrTensorFlow;

    @NonNull
    public final PreviewView previewView;

    @NonNull
    public final AppCompatImageButton solveCalculator;

    @NonNull
    public final AppCompatImageButton solveChat;

    @NonNull
    public final ShapeFrameLayout solveClose;

    @NonNull
    public final AppCompatImageButton solveHistory;

    @NonNull
    public final LinearLayout solveToolbar;

    @NonNull
    public final TextView tvBottomRight;

    @NonNull
    public final TextView tvCoinsGpt3;

    @NonNull
    public final TextView tvGwcCount;

    @NonNull
    public final TextView tvLogin;

    @NonNull
    public final ShapeTextView tvModeMultiple;

    @NonNull
    public final ShapeTextView tvModeSingle;

    @NonNull
    public final AppCompatTextView tvPhotoHint;

    @NonNull
    public final ShapeTextView tvVip;

    @NonNull
    public final LinearLayout viewPhotos;

    public FragmentScanBinding(Object obj, View view, int i, LinearLayout linearLayout, ImageView imageView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageButton appCompatImageButton, AppCompatImageButton appCompatImageButton2, GridOverlayView gridOverlayView, AppCompatImageView appCompatImageView3, ImageView imageView2, AppCompatImageView appCompatImageView4, ShapeLinearLayout shapeLinearLayout, FrameLayout frameLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, SelectView selectView, Group group, PreviewView previewView, AppCompatImageButton appCompatImageButton3, AppCompatImageButton appCompatImageButton4, ShapeFrameLayout shapeFrameLayout, AppCompatImageButton appCompatImageButton5, LinearLayout linearLayout4, TextView textView, TextView textView2, TextView textView3, TextView textView4, ShapeTextView shapeTextView, ShapeTextView shapeTextView2, AppCompatTextView appCompatTextView, ShapeTextView shapeTextView3, LinearLayout linearLayout5) {
        super(obj, view, i);
        this.btnCalculator = linearLayout;
        this.btnPhoto = imageView;
        this.btnQ = appCompatImageView;
        this.btnS = appCompatImageView2;
        this.btnSave = appCompatImageButton;
        this.btnSaveLoading = appCompatImageButton2;
        this.gridOverlayView = gridOverlayView;
        this.icBottomRight = appCompatImageView3;
        this.ivCar = imageView2;
        this.ivPhotoFocus = appCompatImageView4;
        this.layoutModeSwitch = shapeLinearLayout;
        this.layoutVip = frameLayout;
        this.lyBottomButton = linearLayout2;
        this.lyGwc = linearLayout3;
        this.maskedNewSelectView = selectView;
        this.ocrTensorFlow = group;
        this.previewView = previewView;
        this.solveCalculator = appCompatImageButton3;
        this.solveChat = appCompatImageButton4;
        this.solveClose = shapeFrameLayout;
        this.solveHistory = appCompatImageButton5;
        this.solveToolbar = linearLayout4;
        this.tvBottomRight = textView;
        this.tvCoinsGpt3 = textView2;
        this.tvGwcCount = textView3;
        this.tvLogin = textView4;
        this.tvModeMultiple = shapeTextView;
        this.tvModeSingle = shapeTextView2;
        this.tvPhotoHint = appCompatTextView;
        this.tvVip = shapeTextView3;
        this.viewPhotos = linearLayout5;
    }

    public static FragmentScanBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentScanBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentScanBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentScanBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_scan);
    }

    @NonNull
    @Deprecated
    public static FragmentScanBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentScanBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_scan, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentScanBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentScanBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentScanBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_scan, (ViewGroup) null, false, obj);
    }
}
