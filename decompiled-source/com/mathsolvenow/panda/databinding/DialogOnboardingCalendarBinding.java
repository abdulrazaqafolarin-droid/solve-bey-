package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogOnboardingCalendarBinding implements ViewBinding {

    @NonNull
    public final ShapeLinearLayout a;

    @NonNull
    public final ShapeFrameLayout close;

    @NonNull
    public final ShapeTextView confirm;

    @NonNull
    public final RecyclerView days;

    @NonNull
    public final AppCompatTextView month;

    @NonNull
    public final AppCompatImageView next;

    @NonNull
    public final AppCompatImageView previous;

    @NonNull
    public final LinearLayout weekdays;

    public DialogOnboardingCalendarBinding(@NonNull ShapeLinearLayout shapeLinearLayout, @NonNull ShapeFrameLayout shapeFrameLayout, @NonNull ShapeTextView shapeTextView, @NonNull RecyclerView recyclerView, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull LinearLayout linearLayout) {
        this.a = shapeLinearLayout;
        this.close = shapeFrameLayout;
        this.confirm = shapeTextView;
        this.days = recyclerView;
        this.month = appCompatTextView;
        this.next = appCompatImageView;
        this.previous = appCompatImageView2;
        this.weekdays = linearLayout;
    }

    @NonNull
    public static DialogOnboardingCalendarBinding bind(@NonNull View view) {
        int i = R.id.close;
        ShapeFrameLayout shapeFrameLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.close);
        if (shapeFrameLayoutFindChildViewById != null) {
            i = R.id.confirm;
            ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.confirm);
            if (shapeTextViewFindChildViewById != null) {
                i = R.id.days;
                RecyclerView recyclerViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.days);
                if (recyclerViewFindChildViewById != null) {
                    i = R.id.month;
                    AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.month);
                    if (appCompatTextViewFindChildViewById != null) {
                        i = R.id.next;
                        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.next);
                        if (appCompatImageViewFindChildViewById != null) {
                            i = R.id.previous;
                            AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.previous);
                            if (appCompatImageViewFindChildViewById2 != null) {
                                i = R.id.weekdays;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.weekdays);
                                if (linearLayout != null) {
                                    return new DialogOnboardingCalendarBinding((ShapeLinearLayout) view, shapeFrameLayoutFindChildViewById, shapeTextViewFindChildViewById, recyclerViewFindChildViewById, appCompatTextViewFindChildViewById, appCompatImageViewFindChildViewById, appCompatImageViewFindChildViewById2, linearLayout);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogOnboardingCalendarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogOnboardingCalendarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_onboarding_calendar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeLinearLayout getRoot() {
        return this.a;
    }
}
