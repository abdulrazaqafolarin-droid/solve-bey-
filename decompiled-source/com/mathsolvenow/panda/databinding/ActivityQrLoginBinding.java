package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityQrLoginBinding extends ViewDataBinding {

    @NonNull
    public final AppCompatImageButton btnClose;

    @NonNull
    public final ShapeTextView btnLoginOnMobile;

    @NonNull
    public final ShapeTextView btnPermission;

    @NonNull
    public final ShapeTextView btnRetry;

    @NonNull
    public final FrameLayout cameraContainer;

    @NonNull
    public final PreviewView cameraPreview;

    @NonNull
    public final LinearLayout guide;

    @NonNull
    public final ConstraintLayout layoutRoot;

    @NonNull
    public final ShapeLinearLayout loginCard;

    @NonNull
    public final AppCompatImageView scanLine;

    @NonNull
    public final NestedScrollView scrollControls;

    @NonNull
    public final NestedScrollView successPanel;

    @NonNull
    public final ShapeTextView tvStatus;

    @NonNull
    public final AppCompatTextView tvStepTwo;

    @NonNull
    public final AppCompatTextView tvSuccessDescription;

    @NonNull
    public final AppCompatTextView tvSuccessEmail;

    @NonNull
    public final AppCompatTextView tvTitle;

    public ActivityQrLoginBinding(Object obj, View view, int i, AppCompatImageButton appCompatImageButton, ShapeTextView shapeTextView, ShapeTextView shapeTextView2, ShapeTextView shapeTextView3, FrameLayout frameLayout, PreviewView previewView, LinearLayout linearLayout, ConstraintLayout constraintLayout, ShapeLinearLayout shapeLinearLayout, AppCompatImageView appCompatImageView, NestedScrollView nestedScrollView, NestedScrollView nestedScrollView2, ShapeTextView shapeTextView4, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4) {
        super(obj, view, i);
        this.btnClose = appCompatImageButton;
        this.btnLoginOnMobile = shapeTextView;
        this.btnPermission = shapeTextView2;
        this.btnRetry = shapeTextView3;
        this.cameraContainer = frameLayout;
        this.cameraPreview = previewView;
        this.guide = linearLayout;
        this.layoutRoot = constraintLayout;
        this.loginCard = shapeLinearLayout;
        this.scanLine = appCompatImageView;
        this.scrollControls = nestedScrollView;
        this.successPanel = nestedScrollView2;
        this.tvStatus = shapeTextView4;
        this.tvStepTwo = appCompatTextView;
        this.tvSuccessDescription = appCompatTextView2;
        this.tvSuccessEmail = appCompatTextView3;
        this.tvTitle = appCompatTextView4;
    }

    public static ActivityQrLoginBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityQrLoginBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityQrLoginBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityQrLoginBinding) ViewDataBinding.bind(obj, view, R.layout.activity_qr_login);
    }

    @NonNull
    @Deprecated
    public static ActivityQrLoginBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityQrLoginBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_qr_login, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityQrLoginBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityQrLoginBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityQrLoginBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_qr_login, (ViewGroup) null, false, obj);
    }
}
