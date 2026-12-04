package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.RoundCornerImageView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemStudySetPhotoBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final ShapeFrameLayout frame;

    @NonNull
    public final RoundCornerImageView image;

    public ItemStudySetPhotoBinding(@NonNull FrameLayout frameLayout, @NonNull ShapeFrameLayout shapeFrameLayout, @NonNull RoundCornerImageView roundCornerImageView) {
        this.a = frameLayout;
        this.frame = shapeFrameLayout;
        this.image = roundCornerImageView;
    }

    @NonNull
    public static ItemStudySetPhotoBinding bind(@NonNull View view) {
        int i = R.id.frame;
        ShapeFrameLayout shapeFrameLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.frame);
        if (shapeFrameLayoutFindChildViewById != null) {
            i = 2131362436;
            RoundCornerImageView roundCornerImageView = (RoundCornerImageView) ViewBindings.findChildViewById(view, 2131362436);
            if (roundCornerImageView != null) {
                return new ItemStudySetPhotoBinding((FrameLayout) view, shapeFrameLayoutFindChildViewById, roundCornerImageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemStudySetPhotoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemStudySetPhotoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_study_set_photo, viewGroup, false);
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
