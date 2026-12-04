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
public final class ItemArtSingleHaveMisExplanationBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final LinearLayout layoutArtMisExplanation;

    @NonNull
    public final AppCompatTextView tvArtMisExceptionAnswerTitle;

    @NonNull
    public final AppCompatTextView tvArtSingleAnswerContent;

    @NonNull
    public final AppCompatTextView tvArtSingleAnswerTitle;

    @NonNull
    public final AppCompatTextView tvArtSingleExplanationContent;

    public ItemArtSingleHaveMisExplanationBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatTextView appCompatTextView3, @NonNull AppCompatTextView appCompatTextView4) {
        this.a = linearLayout;
        this.layoutArtMisExplanation = linearLayout2;
        this.tvArtMisExceptionAnswerTitle = appCompatTextView;
        this.tvArtSingleAnswerContent = appCompatTextView2;
        this.tvArtSingleAnswerTitle = appCompatTextView3;
        this.tvArtSingleExplanationContent = appCompatTextView4;
    }

    @NonNull
    public static ItemArtSingleHaveMisExplanationBinding bind(@NonNull View view) {
        int i = R.id.layoutArtMisExplanation;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.layoutArtMisExplanation);
        if (linearLayout != null) {
            i = R.id.tvArtMisExceptionAnswerTitle;
            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvArtMisExceptionAnswerTitle);
            if (appCompatTextViewFindChildViewById != null) {
                i = R.id.tvArtSingleAnswerContent;
                AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvArtSingleAnswerContent);
                if (appCompatTextViewFindChildViewById2 != null) {
                    i = R.id.tvArtSingleAnswerTitle;
                    AppCompatTextView appCompatTextViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.tvArtSingleAnswerTitle);
                    if (appCompatTextViewFindChildViewById3 != null) {
                        i = R.id.tvArtSingleExplanationContent;
                        AppCompatTextView appCompatTextViewFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.tvArtSingleExplanationContent);
                        if (appCompatTextViewFindChildViewById4 != null) {
                            return new ItemArtSingleHaveMisExplanationBinding((LinearLayout) view, linearLayout, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2, appCompatTextViewFindChildViewById3, appCompatTextViewFindChildViewById4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemArtSingleHaveMisExplanationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemArtSingleHaveMisExplanationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_art_single_have_mis_explanation, viewGroup, false);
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
