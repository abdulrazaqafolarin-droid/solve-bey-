package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemStudySetPurposeBinding implements ViewBinding {

    @NonNull
    public final ShapeLinearLayout a;

    @NonNull
    public final AppCompatImageView icon;

    @NonNull
    public final AppCompatTextView title;

    public ItemStudySetPurposeBinding(@NonNull ShapeLinearLayout shapeLinearLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatTextView appCompatTextView) {
        this.a = shapeLinearLayout;
        this.icon = appCompatImageView;
        this.title = appCompatTextView;
    }

    @NonNull
    public static ItemStudySetPurposeBinding bind(@NonNull View view) {
        int i = 2131362427;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, 2131362427);
        if (appCompatImageViewFindChildViewById != null) {
            i = 2131363429;
            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, 2131363429);
            if (appCompatTextViewFindChildViewById != null) {
                return new ItemStudySetPurposeBinding((ShapeLinearLayout) view, appCompatImageViewFindChildViewById, appCompatTextViewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemStudySetPurposeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemStudySetPurposeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_study_set_purpose, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeLinearLayout getRoot() {
        return this.a;
    }
}
