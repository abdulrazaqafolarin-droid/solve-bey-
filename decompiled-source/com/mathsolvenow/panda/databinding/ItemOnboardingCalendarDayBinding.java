package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemOnboardingCalendarDayBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final ShapeTextView dayNumber;

    public ItemOnboardingCalendarDayBinding(@NonNull FrameLayout frameLayout, @NonNull ShapeTextView shapeTextView) {
        this.a = frameLayout;
        this.dayNumber = shapeTextView;
    }

    @NonNull
    public static ItemOnboardingCalendarDayBinding bind(@NonNull View view) {
        ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.dayNumber);
        if (shapeTextViewFindChildViewById != null) {
            return new ItemOnboardingCalendarDayBinding((FrameLayout) view, shapeTextViewFindChildViewById);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.dayNumber)));
    }

    @NonNull
    public static ItemOnboardingCalendarDayBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemOnboardingCalendarDayBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_onboarding_calendar_day, viewGroup, false);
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
