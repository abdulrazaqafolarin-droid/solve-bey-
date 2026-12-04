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
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class TabModelOptionBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final AppCompatImageView ivModelIcon;

    @NonNull
    public final ShapeConstraintLayout layoutModelItem;

    @NonNull
    public final AppCompatTextView tvModelTitle;

    @NonNull
    public final ShapeTextView tvProTag;

    public TabModelOptionBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull ShapeConstraintLayout shapeConstraintLayout2, @NonNull AppCompatTextView appCompatTextView, @NonNull ShapeTextView shapeTextView) {
        this.a = shapeConstraintLayout;
        this.ivModelIcon = appCompatImageView;
        this.layoutModelItem = shapeConstraintLayout2;
        this.tvModelTitle = appCompatTextView;
        this.tvProTag = shapeTextView;
    }

    @NonNull
    public static TabModelOptionBinding bind(@NonNull View view) {
        int i = R.id.ivModelIcon;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivModelIcon);
        if (appCompatImageViewFindChildViewById != null) {
            i = R.id.layoutModelItem;
            ShapeConstraintLayout shapeConstraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutModelItem);
            if (shapeConstraintLayoutFindChildViewById != null) {
                i = R.id.tvModelTitle;
                AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvModelTitle);
                if (appCompatTextViewFindChildViewById != null) {
                    i = R.id.tvProTag;
                    ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvProTag);
                    if (shapeTextViewFindChildViewById != null) {
                        return new TabModelOptionBinding((ShapeConstraintLayout) view, appCompatImageViewFindChildViewById, shapeConstraintLayoutFindChildViewById, appCompatTextViewFindChildViewById, shapeTextViewFindChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static TabModelOptionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TabModelOptionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.tab_model_option, viewGroup, false);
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
