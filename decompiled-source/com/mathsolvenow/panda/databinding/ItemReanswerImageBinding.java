package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.RoundCornerImageView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemReanswerImageBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final View btnRemove;

    @NonNull
    public final AppCompatImageView btnRemoveView;

    @NonNull
    public final RoundCornerImageView ivThumb;

    @NonNull
    public final ShapeFrameLayout layoutThumb;

    public ItemReanswerImageBinding(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull AppCompatImageView appCompatImageView, @NonNull RoundCornerImageView roundCornerImageView, @NonNull ShapeFrameLayout shapeFrameLayout) {
        this.a = constraintLayout;
        this.btnRemove = view;
        this.btnRemoveView = appCompatImageView;
        this.ivThumb = roundCornerImageView;
        this.layoutThumb = shapeFrameLayout;
    }

    @NonNull
    public static ItemReanswerImageBinding bind(@NonNull View view) {
        int i = R.id.btnRemove;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnRemove);
        if (viewFindChildViewById != null) {
            i = R.id.btnRemoveView;
            AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnRemoveView);
            if (appCompatImageViewFindChildViewById != null) {
                i = R.id.ivThumb;
                RoundCornerImageView roundCornerImageView = (RoundCornerImageView) ViewBindings.findChildViewById(view, R.id.ivThumb);
                if (roundCornerImageView != null) {
                    i = R.id.layoutThumb;
                    ShapeFrameLayout shapeFrameLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutThumb);
                    if (shapeFrameLayoutFindChildViewById != null) {
                        return new ItemReanswerImageBinding((ConstraintLayout) view, viewFindChildViewById, appCompatImageViewFindChildViewById, roundCornerImageView, shapeFrameLayoutFindChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemReanswerImageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemReanswerImageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_reanswer_image, viewGroup, false);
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
