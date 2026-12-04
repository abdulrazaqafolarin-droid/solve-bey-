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
import androidx.viewpager2.widget.ViewPager2;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewNewHomeContentBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final AppCompatTextView allHistory;

    @NonNull
    public final AppCompatImageView emptyIcon;

    @NonNull
    public final ShapeTextView firstDot;

    @NonNull
    public final AppCompatTextView recentStatus;

    @NonNull
    public final ShapeTextView secondDot;

    @NonNull
    public final ShapeLinearLayout snapSolve;

    @NonNull
    public final ViewPager2 toolsPager;

    @NonNull
    public final ViewNewHomeTutorBinding tutor;

    public ViewNewHomeContentBinding(@NonNull LinearLayout linearLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatImageView appCompatImageView, @NonNull ShapeTextView shapeTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull ShapeTextView shapeTextView2, @NonNull ShapeLinearLayout shapeLinearLayout, @NonNull ViewPager2 viewPager2, @NonNull ViewNewHomeTutorBinding viewNewHomeTutorBinding) {
        this.a = linearLayout;
        this.allHistory = appCompatTextView;
        this.emptyIcon = appCompatImageView;
        this.firstDot = shapeTextView;
        this.recentStatus = appCompatTextView2;
        this.secondDot = shapeTextView2;
        this.snapSolve = shapeLinearLayout;
        this.toolsPager = viewPager2;
        this.tutor = viewNewHomeTutorBinding;
    }

    @NonNull
    public static ViewNewHomeContentBinding bind(@NonNull View view) {
        int i = R.id.allHistory;
        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.allHistory);
        if (appCompatTextViewFindChildViewById != null) {
            i = R.id.emptyIcon;
            AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.emptyIcon);
            if (appCompatImageViewFindChildViewById != null) {
                i = R.id.firstDot;
                ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.firstDot);
                if (shapeTextViewFindChildViewById != null) {
                    i = R.id.recentStatus;
                    AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.recentStatus);
                    if (appCompatTextViewFindChildViewById2 != null) {
                        i = R.id.secondDot;
                        ShapeTextView shapeTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.secondDot);
                        if (shapeTextViewFindChildViewById2 != null) {
                            i = R.id.snapSolve;
                            ShapeLinearLayout shapeLinearLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.snapSolve);
                            if (shapeLinearLayoutFindChildViewById != null) {
                                i = R.id.toolsPager;
                                ViewPager2 viewPager2FindChildViewById = ViewBindings.findChildViewById(view, R.id.toolsPager);
                                if (viewPager2FindChildViewById != null) {
                                    i = R.id.tutor;
                                    View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tutor);
                                    if (viewFindChildViewById != null) {
                                        return new ViewNewHomeContentBinding((LinearLayout) view, appCompatTextViewFindChildViewById, appCompatImageViewFindChildViewById, shapeTextViewFindChildViewById, appCompatTextViewFindChildViewById2, shapeTextViewFindChildViewById2, shapeLinearLayoutFindChildViewById, viewPager2FindChildViewById, ViewNewHomeTutorBinding.bind(viewFindChildViewById));
                                    }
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
    public static ViewNewHomeContentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewNewHomeContentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_new_home_content, viewGroup, false);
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
