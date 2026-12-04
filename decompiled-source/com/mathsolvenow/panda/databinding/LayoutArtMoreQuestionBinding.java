package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.detail.ReAnswerEntryView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class LayoutArtMoreQuestionBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final LinearLayout layoutFN;

    @NonNull
    public final LinearLayout layoutQuestion;

    @NonNull
    public final ReAnswerEntryView reAnswerEntry;

    @NonNull
    public final AppCompatTextView tvArtMoreFN;

    public LayoutArtMoreQuestionBinding(@NonNull ConstraintLayout constraintLayout, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ReAnswerEntryView reAnswerEntryView, @NonNull AppCompatTextView appCompatTextView) {
        this.a = constraintLayout;
        this.layoutFN = linearLayout;
        this.layoutQuestion = linearLayout2;
        this.reAnswerEntry = reAnswerEntryView;
        this.tvArtMoreFN = appCompatTextView;
    }

    @NonNull
    public static LayoutArtMoreQuestionBinding bind(@NonNull View view) {
        int i = R.id.layoutFN;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.layoutFN);
        if (linearLayout != null) {
            i = R.id.layoutQuestion;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.layoutQuestion);
            if (linearLayout2 != null) {
                i = R.id.reAnswerEntry;
                ReAnswerEntryView reAnswerEntryView = (ReAnswerEntryView) ViewBindings.findChildViewById(view, R.id.reAnswerEntry);
                if (reAnswerEntryView != null) {
                    i = R.id.tvArtMoreFN;
                    AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvArtMoreFN);
                    if (appCompatTextViewFindChildViewById != null) {
                        return new LayoutArtMoreQuestionBinding((ConstraintLayout) view, linearLayout, linearLayout2, reAnswerEntryView, appCompatTextViewFindChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutArtMoreQuestionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutArtMoreQuestionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_art_more_question, viewGroup, false);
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
