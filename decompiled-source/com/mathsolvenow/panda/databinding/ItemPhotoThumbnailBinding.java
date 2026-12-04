package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.RoundCornerImageView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemPhotoThumbnailBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final AppCompatImageView ivDelete;

    @NonNull
    public final RoundCornerImageView ivThumbnail;

    @NonNull
    public final ShapeFrameLayout layoutDelete;

    @NonNull
    public final ShapeFrameLayout layoutThumbnail;

    public ItemPhotoThumbnailBinding(@NonNull FrameLayout frameLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull RoundCornerImageView roundCornerImageView, @NonNull ShapeFrameLayout shapeFrameLayout, @NonNull ShapeFrameLayout shapeFrameLayout2) {
        this.a = frameLayout;
        this.ivDelete = appCompatImageView;
        this.ivThumbnail = roundCornerImageView;
        this.layoutDelete = shapeFrameLayout;
        this.layoutThumbnail = shapeFrameLayout2;
    }

    @NonNull
    public static ItemPhotoThumbnailBinding bind(@NonNull View view) {
        int i = R.id.ivDelete;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivDelete);
        if (appCompatImageViewFindChildViewById != null) {
            i = R.id.ivThumbnail;
            RoundCornerImageView roundCornerImageView = (RoundCornerImageView) ViewBindings.findChildViewById(view, R.id.ivThumbnail);
            if (roundCornerImageView != null) {
                i = R.id.layoutDelete;
                ShapeFrameLayout shapeFrameLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutDelete);
                if (shapeFrameLayoutFindChildViewById != null) {
                    i = R.id.layoutThumbnail;
                    ShapeFrameLayout shapeFrameLayoutFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.layoutThumbnail);
                    if (shapeFrameLayoutFindChildViewById2 != null) {
                        return new ItemPhotoThumbnailBinding((FrameLayout) view, appCompatImageViewFindChildViewById, roundCornerImageView, shapeFrameLayoutFindChildViewById, shapeFrameLayoutFindChildViewById2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemPhotoThumbnailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemPhotoThumbnailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_photo_thumbnail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public FrameLayout getRoot() {
        return this.a;
    }
}
