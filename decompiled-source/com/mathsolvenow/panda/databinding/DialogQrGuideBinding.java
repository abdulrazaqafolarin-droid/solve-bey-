package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogQrGuideBinding implements ViewBinding {

    @NonNull
    public final ShapeLinearLayout a;

    @NonNull
    public final AppCompatImageButton close;

    public DialogQrGuideBinding(@NonNull ShapeLinearLayout shapeLinearLayout, @NonNull AppCompatImageButton appCompatImageButton) {
        this.a = shapeLinearLayout;
        this.close = appCompatImageButton;
    }

    @NonNull
    public static DialogQrGuideBinding bind(@NonNull View view) {
        AppCompatImageButton appCompatImageButtonFindChildViewById = ViewBindings.findChildViewById(view, R.id.close);
        if (appCompatImageButtonFindChildViewById != null) {
            return new DialogQrGuideBinding((ShapeLinearLayout) view, appCompatImageButtonFindChildViewById);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.close)));
    }

    @NonNull
    public static DialogQrGuideBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogQrGuideBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_qr_guide, viewGroup, false);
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
