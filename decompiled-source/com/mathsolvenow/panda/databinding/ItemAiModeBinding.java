package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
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
public final class ItemAiModeBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final ShapeConstraintLayout clItemRoot;

    @NonNull
    public final AppCompatImageView ivModeIcon;

    @NonNull
    public final TextView tvModeDescription;

    @NonNull
    public final AppCompatTextView tvModeTitle;

    @NonNull
    public final ShapeTextView tvProTag;

    @NonNull
    public final View vDivider;

    public ItemAiModeBinding(@NonNull LinearLayout linearLayout, @NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull TextView textView, @NonNull AppCompatTextView appCompatTextView, @NonNull ShapeTextView shapeTextView, @NonNull View view) {
        this.a = linearLayout;
        this.clItemRoot = shapeConstraintLayout;
        this.ivModeIcon = appCompatImageView;
        this.tvModeDescription = textView;
        this.tvModeTitle = appCompatTextView;
        this.tvProTag = shapeTextView;
        this.vDivider = view;
    }

    @NonNull
    public static ItemAiModeBinding bind(@NonNull View view) {
        int i = R.id.clItemRoot;
        ShapeConstraintLayout shapeConstraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.clItemRoot);
        if (shapeConstraintLayoutFindChildViewById != null) {
            i = R.id.ivModeIcon;
            AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivModeIcon);
            if (appCompatImageViewFindChildViewById != null) {
                i = R.id.tvModeDescription;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.tvModeDescription);
                if (textView != null) {
                    i = R.id.tvModeTitle;
                    AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvModeTitle);
                    if (appCompatTextViewFindChildViewById != null) {
                        i = R.id.tvProTag;
                        ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvProTag);
                        if (shapeTextViewFindChildViewById != null) {
                            i = R.id.vDivider;
                            View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.vDivider);
                            if (viewFindChildViewById != null) {
                                return new ItemAiModeBinding((LinearLayout) view, shapeConstraintLayoutFindChildViewById, appCompatImageViewFindChildViewById, textView, appCompatTextViewFindChildViewById, shapeTextViewFindChildViewById, viewFindChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemAiModeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemAiModeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_ai_mode, viewGroup, false);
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
