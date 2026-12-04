package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogOcrFialBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final View ivBack;

    @NonNull
    public final AppCompatTextView tvOcrFailContent;

    @NonNull
    public final AppCompatTextView tvOcrFailTitle;

    @NonNull
    public final ShapeTextView tvRetake;

    public DialogOcrFialBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull View view, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull ShapeTextView shapeTextView) {
        this.a = shapeConstraintLayout;
        this.ivBack = view;
        this.tvOcrFailContent = appCompatTextView;
        this.tvOcrFailTitle = appCompatTextView2;
        this.tvRetake = shapeTextView;
    }

    @NonNull
    public static DialogOcrFialBinding bind(@NonNull View view) {
        int i = R.id.ivBack;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivBack);
        if (viewFindChildViewById != null) {
            i = R.id.tvOcrFailContent;
            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvOcrFailContent);
            if (appCompatTextViewFindChildViewById != null) {
                i = R.id.tvOcrFailTitle;
                AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvOcrFailTitle);
                if (appCompatTextViewFindChildViewById2 != null) {
                    i = R.id.tvRetake;
                    ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvRetake);
                    if (shapeTextViewFindChildViewById != null) {
                        return new DialogOcrFialBinding((ShapeConstraintLayout) view, viewFindChildViewById, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2, shapeTextViewFindChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogOcrFialBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogOcrFialBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_ocr_fial, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeConstraintLayout getRoot() {
        return this.a;
    }
}
