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
public final class ViewFaqAreaBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final LinearLayout llFaqItems;

    @NonNull
    public final AppCompatTextView tvPrivacy;

    @NonNull
    public final AppCompatTextView tvTerms;

    public ViewFaqAreaBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2) {
        this.a = linearLayout;
        this.llFaqItems = linearLayout2;
        this.tvPrivacy = appCompatTextView;
        this.tvTerms = appCompatTextView2;
    }

    @NonNull
    public static ViewFaqAreaBinding bind(@NonNull View view) {
        int i = R.id.llFaqItems;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.llFaqItems);
        if (linearLayout != null) {
            i = R.id.tvPrivacy;
            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvPrivacy);
            if (appCompatTextViewFindChildViewById != null) {
                i = R.id.tvTerms;
                AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvTerms);
                if (appCompatTextViewFindChildViewById2 != null) {
                    return new ViewFaqAreaBinding((LinearLayout) view, linearLayout, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewFaqAreaBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewFaqAreaBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_faq_area, viewGroup, false);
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
