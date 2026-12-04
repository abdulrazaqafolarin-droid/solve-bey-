package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemSolveLanguageBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final AppCompatTextView tvLanguageName;

    public ItemSolveLanguageBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull AppCompatTextView appCompatTextView) {
        this.a = shapeConstraintLayout;
        this.tvLanguageName = appCompatTextView;
    }

    @NonNull
    public static ItemSolveLanguageBinding bind(@NonNull View view) {
        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvLanguageName);
        if (appCompatTextViewFindChildViewById != null) {
            return new ItemSolveLanguageBinding((ShapeConstraintLayout) view, appCompatTextViewFindChildViewById);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.tvLanguageName)));
    }

    @NonNull
    public static ItemSolveLanguageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemSolveLanguageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_solve_language, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeConstraintLayout getRoot() {
        return this.a;
    }
}
