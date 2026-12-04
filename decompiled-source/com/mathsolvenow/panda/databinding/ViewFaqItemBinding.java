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
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewFaqItemBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final AppCompatImageView ivArrow;

    @NonNull
    public final LinearLayout llAnswerItems;

    @NonNull
    public final AppCompatTextView tvQuestion;

    @NonNull
    public final View viewQuestion;

    public ViewFaqItemBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull LinearLayout linearLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull View view) {
        this.a = constraintLayout;
        this.ivArrow = appCompatImageView;
        this.llAnswerItems = linearLayout;
        this.tvQuestion = appCompatTextView;
        this.viewQuestion = view;
    }

    @NonNull
    public static ViewFaqItemBinding bind(@NonNull View view) {
        int i = R.id.ivArrow;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivArrow);
        if (appCompatImageViewFindChildViewById != null) {
            i = R.id.llAnswerItems;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.llAnswerItems);
            if (linearLayout != null) {
                i = R.id.tvQuestion;
                AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvQuestion);
                if (appCompatTextViewFindChildViewById != null) {
                    i = R.id.viewQuestion;
                    View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.viewQuestion);
                    if (viewFindChildViewById != null) {
                        return new ViewFaqItemBinding((ConstraintLayout) view, appCompatImageViewFindChildViewById, linearLayout, appCompatTextViewFindChildViewById, viewFindChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewFaqItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewFaqItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_faq_item, viewGroup, false);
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
