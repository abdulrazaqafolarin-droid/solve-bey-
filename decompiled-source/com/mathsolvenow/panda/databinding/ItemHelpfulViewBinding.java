package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemHelpfulViewBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final AppCompatImageView ivNo;

    @NonNull
    public final AppCompatImageView ivYes;

    @NonNull
    public final AppCompatTextView tvArtQuestionNumber;

    public ItemHelpfulViewBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull AppCompatTextView appCompatTextView) {
        this.a = constraintLayout;
        this.ivNo = appCompatImageView;
        this.ivYes = appCompatImageView2;
        this.tvArtQuestionNumber = appCompatTextView;
    }

    @NonNull
    public static ItemHelpfulViewBinding bind(@NonNull View view) {
        int i = R.id.ivNo;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivNo);
        if (appCompatImageViewFindChildViewById != null) {
            i = R.id.ivYes;
            AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.ivYes);
            if (appCompatImageViewFindChildViewById2 != null) {
                i = R.id.tvArtQuestionNumber;
                AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvArtQuestionNumber);
                if (appCompatTextViewFindChildViewById != null) {
                    return new ItemHelpfulViewBinding((ConstraintLayout) view, appCompatImageViewFindChildViewById, appCompatImageViewFindChildViewById2, appCompatTextViewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemHelpfulViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemHelpfulViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_helpful_view, viewGroup, false);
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
