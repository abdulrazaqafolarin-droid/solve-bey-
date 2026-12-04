package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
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
public final class ItemReAnswerModelBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final ShapeConstraintLayout clItemRoot;

    @NonNull
    public final AppCompatImageView ivModelIcon;

    @NonNull
    public final LinearLayout layoutTitleContainer;

    @NonNull
    public final AppCompatTextView tvModelDescription;

    @NonNull
    public final AppCompatTextView tvModelTitle;

    @NonNull
    public final ShapeTextView tvProTag;

    public ItemReAnswerModelBinding(@NonNull LinearLayout linearLayout, @NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull LinearLayout linearLayout2, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull ShapeTextView shapeTextView) {
        this.a = linearLayout;
        this.clItemRoot = shapeConstraintLayout;
        this.ivModelIcon = appCompatImageView;
        this.layoutTitleContainer = linearLayout2;
        this.tvModelDescription = appCompatTextView;
        this.tvModelTitle = appCompatTextView2;
        this.tvProTag = shapeTextView;
    }

    @NonNull
    public static ItemReAnswerModelBinding bind(@NonNull View view) {
        int i = R.id.clItemRoot;
        ShapeConstraintLayout shapeConstraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.clItemRoot);
        if (shapeConstraintLayoutFindChildViewById != null) {
            i = R.id.ivModelIcon;
            AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivModelIcon);
            if (appCompatImageViewFindChildViewById != null) {
                i = R.id.layoutTitleContainer;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.layoutTitleContainer);
                if (linearLayout != null) {
                    i = R.id.tvModelDescription;
                    AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvModelDescription);
                    if (appCompatTextViewFindChildViewById != null) {
                        i = R.id.tvModelTitle;
                        AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvModelTitle);
                        if (appCompatTextViewFindChildViewById2 != null) {
                            i = R.id.tvProTag;
                            ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvProTag);
                            if (shapeTextViewFindChildViewById != null) {
                                return new ItemReAnswerModelBinding((LinearLayout) view, shapeConstraintLayoutFindChildViewById, appCompatImageViewFindChildViewById, linearLayout, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2, shapeTextViewFindChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemReAnswerModelBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemReAnswerModelBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_re_answer_model, viewGroup, false);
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
