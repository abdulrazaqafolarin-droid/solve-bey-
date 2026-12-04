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
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemSolveModelSelectorRowBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final AppCompatImageView ivModelCheck;

    @NonNull
    public final AppCompatImageView ivModelIcon;

    @NonNull
    public final LinearLayout layoutModelText;

    @NonNull
    public final LinearLayout layoutModelTitle;

    @NonNull
    public final ConstraintLayout modelRowRoot;

    @NonNull
    public final AppCompatTextView tvModelDescription;

    @NonNull
    public final ShapeTextView tvModelTag;

    @NonNull
    public final AppCompatTextView tvModelTitle;

    public ItemSolveModelSelectorRowBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ConstraintLayout constraintLayout2, @NonNull AppCompatTextView appCompatTextView, @NonNull ShapeTextView shapeTextView, @NonNull AppCompatTextView appCompatTextView2) {
        this.a = constraintLayout;
        this.ivModelCheck = appCompatImageView;
        this.ivModelIcon = appCompatImageView2;
        this.layoutModelText = linearLayout;
        this.layoutModelTitle = linearLayout2;
        this.modelRowRoot = constraintLayout2;
        this.tvModelDescription = appCompatTextView;
        this.tvModelTag = shapeTextView;
        this.tvModelTitle = appCompatTextView2;
    }

    @NonNull
    public static ItemSolveModelSelectorRowBinding bind(@NonNull View view) {
        int i = R.id.ivModelCheck;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivModelCheck);
        if (appCompatImageViewFindChildViewById != null) {
            i = R.id.ivModelIcon;
            AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.ivModelIcon);
            if (appCompatImageViewFindChildViewById2 != null) {
                i = R.id.layoutModelText;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.layoutModelText);
                if (linearLayout != null) {
                    i = R.id.layoutModelTitle;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.layoutModelTitle);
                    if (linearLayout2 != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i = R.id.tvModelDescription;
                        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvModelDescription);
                        if (appCompatTextViewFindChildViewById != null) {
                            i = R.id.tvModelTag;
                            ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvModelTag);
                            if (shapeTextViewFindChildViewById != null) {
                                i = R.id.tvModelTitle;
                                AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvModelTitle);
                                if (appCompatTextViewFindChildViewById2 != null) {
                                    return new ItemSolveModelSelectorRowBinding(constraintLayout, appCompatImageViewFindChildViewById, appCompatImageViewFindChildViewById2, linearLayout, linearLayout2, constraintLayout, appCompatTextViewFindChildViewById, shapeTextViewFindChildViewById, appCompatTextViewFindChildViewById2);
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
    public static ItemSolveModelSelectorRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemSolveModelSelectorRowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_solve_model_selector_row, viewGroup, false);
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
