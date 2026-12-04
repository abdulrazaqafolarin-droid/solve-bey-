package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.yalantis.ucrop.view.UCropView;
import me.grantland.widget.AutofitTextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class OcrUcropMultiPhotoViewBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final LinearLayout bottomBar;

    @NonNull
    public final LinearLayout btnAddMore;

    @NonNull
    public final AppCompatImageView btnClose;

    @NonNull
    public final AutofitTextView btnConfirm;

    @NonNull
    public final AppCompatImageView btnRotate;

    @NonNull
    public final UCropView cropView;

    @NonNull
    public final AppCompatImageView ivAIArrow;

    @NonNull
    public final AppCompatImageView ivAIType;

    @NonNull
    public final ShapeFrameLayout layoutConfirm;

    @NonNull
    public final ShapeLinearLayout layoutMoreAI;

    @NonNull
    public final ShapeLinearLayout layoutPro;

    @NonNull
    public final AppCompatTextView tvAIType;

    @NonNull
    public final ShapeTextView tvLimitTip;

    public OcrUcropMultiPhotoViewBinding(@NonNull ConstraintLayout constraintLayout, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull AppCompatImageView appCompatImageView, @NonNull AutofitTextView autofitTextView, @NonNull AppCompatImageView appCompatImageView2, @NonNull UCropView uCropView, @NonNull AppCompatImageView appCompatImageView3, @NonNull AppCompatImageView appCompatImageView4, @NonNull ShapeFrameLayout shapeFrameLayout, @NonNull ShapeLinearLayout shapeLinearLayout, @NonNull ShapeLinearLayout shapeLinearLayout2, @NonNull AppCompatTextView appCompatTextView, @NonNull ShapeTextView shapeTextView) {
        this.a = constraintLayout;
        this.bottomBar = linearLayout;
        this.btnAddMore = linearLayout2;
        this.btnClose = appCompatImageView;
        this.btnConfirm = autofitTextView;
        this.btnRotate = appCompatImageView2;
        this.cropView = uCropView;
        this.ivAIArrow = appCompatImageView3;
        this.ivAIType = appCompatImageView4;
        this.layoutConfirm = shapeFrameLayout;
        this.layoutMoreAI = shapeLinearLayout;
        this.layoutPro = shapeLinearLayout2;
        this.tvAIType = appCompatTextView;
        this.tvLimitTip = shapeTextView;
    }

    @NonNull
    public static OcrUcropMultiPhotoViewBinding bind(@NonNull View view) {
        int i = R.id.bottomBar;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.bottomBar);
        if (linearLayout != null) {
            i = R.id.btnAddMore;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.btnAddMore);
            if (linearLayout2 != null) {
                i = R.id.btnClose;
                AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnClose);
                if (appCompatImageViewFindChildViewById != null) {
                    i = R.id.btnConfirm;
                    AutofitTextView autofitTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnConfirm);
                    if (autofitTextViewFindChildViewById != null) {
                        i = R.id.btnRotate;
                        AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.btnRotate);
                        if (appCompatImageViewFindChildViewById2 != null) {
                            i = R.id.cropView;
                            UCropView uCropViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.cropView);
                            if (uCropViewFindChildViewById != null) {
                                i = R.id.ivAIArrow;
                                AppCompatImageView appCompatImageViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.ivAIArrow);
                                if (appCompatImageViewFindChildViewById3 != null) {
                                    i = R.id.ivAIType;
                                    AppCompatImageView appCompatImageViewFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.ivAIType);
                                    if (appCompatImageViewFindChildViewById4 != null) {
                                        i = R.id.layoutConfirm;
                                        ShapeFrameLayout shapeFrameLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutConfirm);
                                        if (shapeFrameLayoutFindChildViewById != null) {
                                            i = R.id.layoutMoreAI;
                                            ShapeLinearLayout shapeLinearLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutMoreAI);
                                            if (shapeLinearLayoutFindChildViewById != null) {
                                                i = R.id.layoutPro;
                                                ShapeLinearLayout shapeLinearLayoutFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.layoutPro);
                                                if (shapeLinearLayoutFindChildViewById2 != null) {
                                                    i = R.id.tvAIType;
                                                    AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvAIType);
                                                    if (appCompatTextViewFindChildViewById != null) {
                                                        i = R.id.tvLimitTip;
                                                        ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvLimitTip);
                                                        if (shapeTextViewFindChildViewById != null) {
                                                            return new OcrUcropMultiPhotoViewBinding((ConstraintLayout) view, linearLayout, linearLayout2, appCompatImageViewFindChildViewById, autofitTextViewFindChildViewById, appCompatImageViewFindChildViewById2, uCropViewFindChildViewById, appCompatImageViewFindChildViewById3, appCompatImageViewFindChildViewById4, shapeFrameLayoutFindChildViewById, shapeLinearLayoutFindChildViewById, shapeLinearLayoutFindChildViewById2, appCompatTextViewFindChildViewById, shapeTextViewFindChildViewById);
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
    public static OcrUcropMultiPhotoViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static OcrUcropMultiPhotoViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ocr_ucrop_multi_photo_view, viewGroup, false);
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
