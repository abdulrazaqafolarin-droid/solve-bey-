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
public final class ViewReanswerEntryBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final AppCompatImageView ivReAnswer;

    @NonNull
    public final ConstraintLayout layoutReAnswer;

    @NonNull
    public final AppCompatTextView tvReAnswerEntry;

    public ViewReanswerEntryBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull ConstraintLayout constraintLayout2, @NonNull AppCompatTextView appCompatTextView) {
        this.a = constraintLayout;
        this.ivReAnswer = appCompatImageView;
        this.layoutReAnswer = constraintLayout2;
        this.tvReAnswerEntry = appCompatTextView;
    }

    @NonNull
    public static ViewReanswerEntryBinding bind(@NonNull View view) {
        int i = R.id.ivReAnswer;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivReAnswer);
        if (appCompatImageViewFindChildViewById != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvReAnswerEntry);
            if (appCompatTextViewFindChildViewById != null) {
                return new ViewReanswerEntryBinding(constraintLayout, appCompatImageViewFindChildViewById, constraintLayout, appCompatTextViewFindChildViewById);
            }
            i = 2131363567;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewReanswerEntryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewReanswerEntryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_reanswer_entry, viewGroup, false);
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
