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
public final class ItemArtMoreMisExceptionBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final AppCompatTextView tvArtMisExceptionAnswerContent;

    @NonNull
    public final AppCompatTextView tvArtMisExplanationContent;

    public ItemArtMoreMisExceptionBinding(@NonNull LinearLayout linearLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2) {
        this.a = linearLayout;
        this.tvArtMisExceptionAnswerContent = appCompatTextView;
        this.tvArtMisExplanationContent = appCompatTextView2;
    }

    @NonNull
    public static ItemArtMoreMisExceptionBinding bind(@NonNull View view) {
        int i = R.id.tvArtMisExceptionAnswerContent;
        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvArtMisExceptionAnswerContent);
        if (appCompatTextViewFindChildViewById != null) {
            i = R.id.tvArtMisExplanationContent;
            AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvArtMisExplanationContent);
            if (appCompatTextViewFindChildViewById2 != null) {
                return new ItemArtMoreMisExceptionBinding((LinearLayout) view, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemArtMoreMisExceptionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemArtMoreMisExceptionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_art_more_mis_exception, viewGroup, false);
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
