package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewOnboardingSocialBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final LinearLayout dots;

    @NonNull
    public final ViewPager2 reviews;

    @NonNull
    public final LinearLayout stats;

    public ViewOnboardingSocialBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ViewPager2 viewPager2, @NonNull LinearLayout linearLayout3) {
        this.a = linearLayout;
        this.dots = linearLayout2;
        this.reviews = viewPager2;
        this.stats = linearLayout3;
    }

    @NonNull
    public static ViewOnboardingSocialBinding bind(@NonNull View view) {
        int i = R.id.dots;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.dots);
        if (linearLayout != null) {
            i = R.id.reviews;
            ViewPager2 viewPager2FindChildViewById = ViewBindings.findChildViewById(view, R.id.reviews);
            if (viewPager2FindChildViewById != null) {
                i = R.id.stats;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.stats);
                if (linearLayout2 != null) {
                    return new ViewOnboardingSocialBinding((LinearLayout) view, linearLayout, viewPager2FindChildViewById, linearLayout2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewOnboardingSocialBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewOnboardingSocialBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_onboarding_social, viewGroup, false);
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
