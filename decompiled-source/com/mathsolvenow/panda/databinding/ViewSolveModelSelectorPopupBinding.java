package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewSolveModelSelectorPopupBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final ShapeLinearLayout modelSelectorCard;

    @NonNull
    public final LinearLayout modelSelectorContent;

    @NonNull
    public final FrameLayout modelSelectorOverlay;

    public ViewSolveModelSelectorPopupBinding(@NonNull FrameLayout frameLayout, @NonNull ShapeLinearLayout shapeLinearLayout, @NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout2) {
        this.a = frameLayout;
        this.modelSelectorCard = shapeLinearLayout;
        this.modelSelectorContent = linearLayout;
        this.modelSelectorOverlay = frameLayout2;
    }

    @NonNull
    public static ViewSolveModelSelectorPopupBinding bind(@NonNull View view) {
        int i = R.id.modelSelectorCard;
        ShapeLinearLayout shapeLinearLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.modelSelectorCard);
        if (shapeLinearLayoutFindChildViewById != null) {
            i = R.id.modelSelectorContent;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.modelSelectorContent);
            if (linearLayout != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                return new ViewSolveModelSelectorPopupBinding(frameLayout, shapeLinearLayoutFindChildViewById, linearLayout, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewSolveModelSelectorPopupBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewSolveModelSelectorPopupBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_solve_model_selector_popup, viewGroup, false);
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
