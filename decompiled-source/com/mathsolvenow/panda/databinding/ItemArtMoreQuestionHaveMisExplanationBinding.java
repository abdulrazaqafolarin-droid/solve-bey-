package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemArtMoreQuestionHaveMisExplanationBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final LinearLayout layoutMisException;

    @NonNull
    public final AppCompatTextView tvArtMisExceptionAnswerTitle;

    @NonNull
    public final AppCompatTextView tvArtQuestionAnswerContent;

    @NonNull
    public final AppCompatTextView tvArtQuestionAnswerTitle;

    @NonNull
    public final AppCompatTextView tvArtQuestionExplanationContent;

    @NonNull
    public final AppCompatTextView tvArtQuestionTitle;

    public ItemArtMoreQuestionHaveMisExplanationBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatTextView appCompatTextView3, @NonNull AppCompatTextView appCompatTextView4, @NonNull AppCompatTextView appCompatTextView5) {
        this.a = linearLayout;
        this.layoutMisException = linearLayout2;
        this.tvArtMisExceptionAnswerTitle = appCompatTextView;
        this.tvArtQuestionAnswerContent = appCompatTextView2;
        this.tvArtQuestionAnswerTitle = appCompatTextView3;
        this.tvArtQuestionExplanationContent = appCompatTextView4;
        this.tvArtQuestionTitle = appCompatTextView5;
    }

    @NonNull
    public static ItemArtMoreQuestionHaveMisExplanationBinding bind(@NonNull View view) {
        int i = R.id.layoutMisException;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.layoutMisException);
        if (linearLayout != null) {
            i = R.id.tvArtMisExceptionAnswerTitle;
            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvArtMisExceptionAnswerTitle);
            if (appCompatTextViewFindChildViewById != null) {
                i = R.id.tvArtQuestionAnswerContent;
                AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvArtQuestionAnswerContent);
                if (appCompatTextViewFindChildViewById2 != null) {
                    i = R.id.tvArtQuestionAnswerTitle;
                    AppCompatTextView appCompatTextViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.tvArtQuestionAnswerTitle);
                    if (appCompatTextViewFindChildViewById3 != null) {
                        i = R.id.tvArtQuestionExplanationContent;
                        AppCompatTextView appCompatTextViewFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.tvArtQuestionExplanationContent);
                        if (appCompatTextViewFindChildViewById4 != null) {
                            i = R.id.tvArtQuestionTitle;
                            AppCompatTextView appCompatTextViewFindChildViewById5 = ViewBindings.findChildViewById(view, R.id.tvArtQuestionTitle);
                            if (appCompatTextViewFindChildViewById5 != null) {
                                return new ItemArtMoreQuestionHaveMisExplanationBinding((LinearLayout) view, linearLayout, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2, appCompatTextViewFindChildViewById3, appCompatTextViewFindChildViewById4, appCompatTextViewFindChildViewById5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemArtMoreQuestionHaveMisExplanationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemArtMoreQuestionHaveMisExplanationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_art_more_question_have_mis_explanation, viewGroup, false);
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
