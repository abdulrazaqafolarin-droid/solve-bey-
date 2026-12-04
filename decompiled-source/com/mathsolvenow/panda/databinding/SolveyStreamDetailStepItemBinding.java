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
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.TeXView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class SolveyStreamDetailStepItemBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final TeXView latexViewTitle;

    @NonNull
    public final ConstraintLayout layoutItem;

    @NonNull
    public final ShapeTextView tvStepNumber;

    @NonNull
    public final AppCompatImageView viewDoubt;

    @NonNull
    public final View viewLine;

    @NonNull
    public final View viewLineLast;

    public SolveyStreamDetailStepItemBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TeXView teXView, @NonNull ConstraintLayout constraintLayout2, @NonNull ShapeTextView shapeTextView, @NonNull AppCompatImageView appCompatImageView, @NonNull View view, @NonNull View view2) {
        this.a = constraintLayout;
        this.latexViewTitle = teXView;
        this.layoutItem = constraintLayout2;
        this.tvStepNumber = shapeTextView;
        this.viewDoubt = appCompatImageView;
        this.viewLine = view;
        this.viewLineLast = view2;
    }

    @NonNull
    public static SolveyStreamDetailStepItemBinding bind(@NonNull View view) {
        int i = R.id.latexViewTitle;
        TeXView teXView = (TeXView) ViewBindings.findChildViewById(view, R.id.latexViewTitle);
        if (teXView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.tvStepNumber;
            ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvStepNumber);
            if (shapeTextViewFindChildViewById != null) {
                i = R.id.viewDoubt;
                AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.viewDoubt);
                if (appCompatImageViewFindChildViewById != null) {
                    i = R.id.viewLine;
                    View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.viewLine);
                    if (viewFindChildViewById != null) {
                        i = R.id.viewLineLast;
                        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.viewLineLast);
                        if (viewFindChildViewById2 != null) {
                            return new SolveyStreamDetailStepItemBinding(constraintLayout, teXView, constraintLayout, shapeTextViewFindChildViewById, appCompatImageViewFindChildViewById, viewFindChildViewById, viewFindChildViewById2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static SolveyStreamDetailStepItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SolveyStreamDetailStepItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.solvey_stream_detail_step_item, viewGroup, false);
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
