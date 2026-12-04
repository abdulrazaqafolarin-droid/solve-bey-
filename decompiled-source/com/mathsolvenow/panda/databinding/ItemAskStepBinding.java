package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.TeXView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemAskStepBinding implements ViewBinding {

    @NonNull
    public final ShapeFrameLayout a;

    @NonNull
    public final View placeholderView;

    @NonNull
    public final TeXView webAskStep;

    public ItemAskStepBinding(@NonNull ShapeFrameLayout shapeFrameLayout, @NonNull View view, @NonNull TeXView teXView) {
        this.a = shapeFrameLayout;
        this.placeholderView = view;
        this.webAskStep = teXView;
    }

    @NonNull
    public static ItemAskStepBinding bind(@NonNull View view) {
        int i = R.id.placeholderView;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.placeholderView);
        if (viewFindChildViewById != null) {
            i = R.id.webAskStep;
            TeXView teXView = (TeXView) ViewBindings.findChildViewById(view, R.id.webAskStep);
            if (teXView != null) {
                return new ItemAskStepBinding((ShapeFrameLayout) view, viewFindChildViewById, teXView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemAskStepBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemAskStepBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_ask_step, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeFrameLayout getRoot() {
        return this.a;
    }
}
