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
public final class LayoutArtSingleQuestionBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final LinearLayout layoutException;

    @NonNull
    public final LinearLayout layoutFN;

    @NonNull
    public final ReAnswerEntryView reAnswerEntry;

    @NonNull
    public final AppCompatTextView tvArtSingleFN;

    @NonNull
    public final AppCompatTextView tvSingleExplanationTitle;

    public LayoutArtSingleQuestionBinding(@NonNull ConstraintLayout constraintLayout, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ReAnswerEntryView reAnswerEntryView, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2) {
        this.a = constraintLayout;
        this.layoutException = linearLayout;
        this.layoutFN = linearLayout2;
        this.reAnswerEntry = reAnswerEntryView;
        this.tvArtSingleFN = appCompatTextView;
        this.tvSingleExplanationTitle = appCompatTextView2;
    }

    @NonNull
    public static LayoutArtSingleQuestionBinding bind(@NonNull View view) {
        int i = R.id.layoutException;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.layoutException);
        if (linearLayout != null) {
            i = R.id.layoutFN;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.layoutFN);
            if (linearLayout2 != null) {
                i = R.id.reAnswerEntry;
                ReAnswerEntryView reAnswerEntryView = (ReAnswerEntryView) ViewBindings.findChildViewById(view, R.id.reAnswerEntry);
                if (reAnswerEntryView != null) {
                    i = R.id.tvArtSingleFN;
                    AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvArtSingleFN);
                    if (appCompatTextViewFindChildViewById != null) {
                        i = R.id.tvSingleExplanationTitle;
                        AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvSingleExplanationTitle);
                        if (appCompatTextViewFindChildViewById2 != null) {
                            return new LayoutArtSingleQuestionBinding((ConstraintLayout) view, linearLayout, linearLayout2, reAnswerEntryView, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutArtSingleQuestionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutArtSingleQuestionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_art_single_question, viewGroup, false);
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
