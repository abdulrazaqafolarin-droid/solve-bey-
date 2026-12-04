package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewOnboardingLogoRowBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final AppCompatImageView strip;

    @NonNull
    public final FrameLayout viewport;

    public ViewOnboardingLogoRowBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull FrameLayout frameLayout) {
        this.a = constraintLayout;
        this.strip = appCompatImageView;
        this.viewport = frameLayout;
    }

    @NonNull
    public static ViewOnboardingLogoRowBinding bind(@NonNull View view) {
        int i = R.id.strip;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.strip);
        if (appCompatImageViewFindChildViewById != null) {
            i = R.id.viewport;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.viewport);
            if (frameLayout != null) {
                return new ViewOnboardingLogoRowBinding((ConstraintLayout) view, appCompatImageViewFindChildViewById, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewOnboardingLogoRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewOnboardingLogoRowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_onboarding_logo_row, viewGroup, false);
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
