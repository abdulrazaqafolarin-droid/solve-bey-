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
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemOnboardingStatBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final AppCompatTextView caption;

    @NonNull
    public final AppCompatImageView leftLaurel;

    @NonNull
    public final AppCompatTextView number;

    @NonNull
    public final AppCompatImageView rightLaurel;

    @NonNull
    public final AppCompatImageView stars;

    public ItemOnboardingStatBinding(@NonNull LinearLayout linearLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatImageView appCompatImageView2, @NonNull AppCompatImageView appCompatImageView3) {
        this.a = linearLayout;
        this.caption = appCompatTextView;
        this.leftLaurel = appCompatImageView;
        this.number = appCompatTextView2;
        this.rightLaurel = appCompatImageView2;
        this.stars = appCompatImageView3;
    }

    @NonNull
    public static ItemOnboardingStatBinding bind(@NonNull View view) {
        int i = R.id.caption;
        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.caption);
        if (appCompatTextViewFindChildViewById != null) {
            i = R.id.leftLaurel;
            AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.leftLaurel);
            if (appCompatImageViewFindChildViewById != null) {
                i = R.id.number;
                AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.number);
                if (appCompatTextViewFindChildViewById2 != null) {
                    i = R.id.rightLaurel;
                    AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.rightLaurel);
                    if (appCompatImageViewFindChildViewById2 != null) {
                        i = R.id.stars;
                        AppCompatImageView appCompatImageViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.stars);
                        if (appCompatImageViewFindChildViewById3 != null) {
                            return new ItemOnboardingStatBinding((LinearLayout) view, appCompatTextViewFindChildViewById, appCompatImageViewFindChildViewById, appCompatTextViewFindChildViewById2, appCompatImageViewFindChildViewById2, appCompatImageViewFindChildViewById3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemOnboardingStatBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemOnboardingStatBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_onboarding_stat, viewGroup, false);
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
