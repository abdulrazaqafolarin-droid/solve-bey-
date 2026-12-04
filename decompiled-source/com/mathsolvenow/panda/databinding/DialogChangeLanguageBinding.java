package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogChangeLanguageBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final FrameLayout layoutChangeLanguage;

    @NonNull
    public final RecyclerView rvLanguages;

    @NonNull
    public final ShapeTextView txtCancel;

    public DialogChangeLanguageBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull RecyclerView recyclerView, @NonNull ShapeTextView shapeTextView) {
        this.a = frameLayout;
        this.layoutChangeLanguage = frameLayout2;
        this.rvLanguages = recyclerView;
        this.txtCancel = shapeTextView;
    }

    @NonNull
    public static DialogChangeLanguageBinding bind(@NonNull View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.rv_languages;
        RecyclerView recyclerViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.rv_languages);
        if (recyclerViewFindChildViewById != null) {
            i = R.id.txt_cancel;
            ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.txt_cancel);
            if (shapeTextViewFindChildViewById != null) {
                return new DialogChangeLanguageBinding(frameLayout, frameLayout, recyclerViewFindChildViewById, shapeTextViewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogChangeLanguageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogChangeLanguageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_change_language, viewGroup, false);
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
