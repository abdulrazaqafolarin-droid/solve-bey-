package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeRecyclerView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogSolveReanswerBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final AppCompatImageView ivClose;

    @NonNull
    public final LinearLayout layoutTitle;

    @NonNull
    public final ShapeRecyclerView rvModels;

    @NonNull
    public final AppCompatTextView tvSubtitle;

    @NonNull
    public final AppCompatTextView tvTitle;

    @NonNull
    public final View viewBottomSafeArea;

    public DialogSolveReanswerBinding(@NonNull FrameLayout frameLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull LinearLayout linearLayout, @NonNull ShapeRecyclerView shapeRecyclerView, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull View view) {
        this.a = frameLayout;
        this.ivClose = appCompatImageView;
        this.layoutTitle = linearLayout;
        this.rvModels = shapeRecyclerView;
        this.tvSubtitle = appCompatTextView;
        this.tvTitle = appCompatTextView2;
        this.viewBottomSafeArea = view;
    }

    @NonNull
    public static DialogSolveReanswerBinding bind(@NonNull View view) {
        int i = R.id.ivClose;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivClose);
        if (appCompatImageViewFindChildViewById != null) {
            i = R.id.layoutTitle;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.layoutTitle);
            if (linearLayout != null) {
                i = R.id.rvModels;
                ShapeRecyclerView shapeRecyclerViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.rvModels);
                if (shapeRecyclerViewFindChildViewById != null) {
                    i = R.id.tvSubtitle;
                    AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvSubtitle);
                    if (appCompatTextViewFindChildViewById != null) {
                        i = 2131363600;
                        AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, 2131363600);
                        if (appCompatTextViewFindChildViewById2 != null) {
                            i = R.id.viewBottomSafeArea;
                            View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.viewBottomSafeArea);
                            if (viewFindChildViewById != null) {
                                return new DialogSolveReanswerBinding((FrameLayout) view, appCompatImageViewFindChildViewById, linearLayout, shapeRecyclerViewFindChildViewById, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2, viewFindChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogSolveReanswerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogSolveReanswerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_solve_reanswer, viewGroup, false);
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
