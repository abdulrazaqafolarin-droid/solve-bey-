package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewOnboardingWelcomeBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final LinearLayout content;

    @NonNull
    public final ViewOnboardingLogoRowBinding logo1;

    @NonNull
    public final ViewOnboardingLogoRowBinding logo2;

    @NonNull
    public final ViewOnboardingLogoRowBinding logo3;

    @NonNull
    public final ScrollView scroll;

    public ViewOnboardingWelcomeBinding(@NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout, @NonNull ViewOnboardingLogoRowBinding viewOnboardingLogoRowBinding, @NonNull ViewOnboardingLogoRowBinding viewOnboardingLogoRowBinding2, @NonNull ViewOnboardingLogoRowBinding viewOnboardingLogoRowBinding3, @NonNull ScrollView scrollView) {
        this.a = frameLayout;
        this.content = linearLayout;
        this.logo1 = viewOnboardingLogoRowBinding;
        this.logo2 = viewOnboardingLogoRowBinding2;
        this.logo3 = viewOnboardingLogoRowBinding3;
        this.scroll = scrollView;
    }

    @NonNull
    public static ViewOnboardingWelcomeBinding bind(@NonNull View view) {
        int i = 2131362166;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, 2131362166);
        if (linearLayout != null) {
            i = R.id.logo1;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.logo1);
            if (viewFindChildViewById != null) {
                ViewOnboardingLogoRowBinding viewOnboardingLogoRowBindingBind = ViewOnboardingLogoRowBinding.bind(viewFindChildViewById);
                i = R.id.logo2;
                View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.logo2);
                if (viewFindChildViewById2 != null) {
                    ViewOnboardingLogoRowBinding viewOnboardingLogoRowBindingBind2 = ViewOnboardingLogoRowBinding.bind(viewFindChildViewById2);
                    i = R.id.logo3;
                    View viewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.logo3);
                    if (viewFindChildViewById3 != null) {
                        ViewOnboardingLogoRowBinding viewOnboardingLogoRowBindingBind3 = ViewOnboardingLogoRowBinding.bind(viewFindChildViewById3);
                        i = R.id.scroll;
                        ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, R.id.scroll);
                        if (scrollView != null) {
                            return new ViewOnboardingWelcomeBinding((FrameLayout) view, linearLayout, viewOnboardingLogoRowBindingBind, viewOnboardingLogoRowBindingBind2, viewOnboardingLogoRowBindingBind3, scrollView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewOnboardingWelcomeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewOnboardingWelcomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_onboarding_welcome, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public FrameLayout getRoot() {
        return this.a;
    }
}
