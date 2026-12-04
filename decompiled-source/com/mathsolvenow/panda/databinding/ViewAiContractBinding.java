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
import com.mathsolvenow.panda.ui.view.PriceContrastView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewAiContractBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final PriceContrastView priceContrastView;

    @NonNull
    public final ShapeTextView saveBanner;

    public ViewAiContractBinding(@NonNull FrameLayout frameLayout, @NonNull PriceContrastView priceContrastView, @NonNull ShapeTextView shapeTextView) {
        this.a = frameLayout;
        this.priceContrastView = priceContrastView;
        this.saveBanner = shapeTextView;
    }

    @NonNull
    public static ViewAiContractBinding bind(@NonNull View view) {
        int i = R.id.priceContrastView;
        PriceContrastView priceContrastView = (PriceContrastView) ViewBindings.findChildViewById(view, R.id.priceContrastView);
        if (priceContrastView != null) {
            i = R.id.saveBanner;
            ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.saveBanner);
            if (shapeTextViewFindChildViewById != null) {
                return new ViewAiContractBinding((FrameLayout) view, priceContrastView, shapeTextViewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewAiContractBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewAiContractBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_ai_contract, viewGroup, false);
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
