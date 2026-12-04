package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemStudySetPdfBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final AppCompatImageView image;

    @NonNull
    public final ProgressBar loading;

    @NonNull
    public final AppCompatTextView number;

    @NonNull
    public final AppCompatImageView selected;

    @NonNull
    public final ShapeFrameLayout selectionCircle;

    public ItemStudySetPdfBinding(@NonNull LinearLayout linearLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull ProgressBar progressBar, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatImageView appCompatImageView2, @NonNull ShapeFrameLayout shapeFrameLayout) {
        this.a = linearLayout;
        this.image = appCompatImageView;
        this.loading = progressBar;
        this.number = appCompatTextView;
        this.selected = appCompatImageView2;
        this.selectionCircle = shapeFrameLayout;
    }

    @NonNull
    public static ItemStudySetPdfBinding bind(@NonNull View view) {
        int i = 2131362436;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, 2131362436);
        if (appCompatImageViewFindChildViewById != null) {
            i = R.id.loading;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, R.id.loading);
            if (progressBar != null) {
                i = R.id.number;
                AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.number);
                if (appCompatTextViewFindChildViewById != null) {
                    i = 2131363272;
                    AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, 2131363272);
                    if (appCompatImageViewFindChildViewById2 != null) {
                        i = R.id.selectionCircle;
                        ShapeFrameLayout shapeFrameLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.selectionCircle);
                        if (shapeFrameLayoutFindChildViewById != null) {
                            return new ItemStudySetPdfBinding((LinearLayout) view, appCompatImageViewFindChildViewById, progressBar, appCompatTextViewFindChildViewById, appCompatImageViewFindChildViewById2, shapeFrameLayoutFindChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemStudySetPdfBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemStudySetPdfBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_study_set_pdf, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public LinearLayout getRoot() {
        return this.a;
    }
}
