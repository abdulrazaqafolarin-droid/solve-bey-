package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogOcrEditBinding implements ViewBinding {

    @NonNull
    public final ShapeLinearLayout a;

    @NonNull
    public final ShapeTextView btnEdit;

    @NonNull
    public final TextView btnNext;

    @NonNull
    public final AppCompatEditText etQuestion;

    @NonNull
    public final LinearLayout layoutFuzzy;

    @NonNull
    public final RecyclerView rvSuggestions;

    public DialogOcrEditBinding(@NonNull ShapeLinearLayout shapeLinearLayout, @NonNull ShapeTextView shapeTextView, @NonNull TextView textView, @NonNull AppCompatEditText appCompatEditText, @NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView) {
        this.a = shapeLinearLayout;
        this.btnEdit = shapeTextView;
        this.btnNext = textView;
        this.etQuestion = appCompatEditText;
        this.layoutFuzzy = linearLayout;
        this.rvSuggestions = recyclerView;
    }

    @NonNull
    public static DialogOcrEditBinding bind(@NonNull View view) {
        int i = R.id.btn_edit;
        ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btn_edit);
        if (shapeTextViewFindChildViewById != null) {
            i = R.id.btn_next;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.btn_next);
            if (textView != null) {
                i = R.id.et_question;
                AppCompatEditText appCompatEditTextFindChildViewById = ViewBindings.findChildViewById(view, R.id.et_question);
                if (appCompatEditTextFindChildViewById != null) {
                    i = R.id.layout_fuzzy;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.layout_fuzzy);
                    if (linearLayout != null) {
                        i = R.id.rv_suggestions;
                        RecyclerView recyclerViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.rv_suggestions);
                        if (recyclerViewFindChildViewById != null) {
                            return new DialogOcrEditBinding((ShapeLinearLayout) view, shapeTextViewFindChildViewById, textView, appCompatEditTextFindChildViewById, linearLayout, recyclerViewFindChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogOcrEditBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogOcrEditBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_ocr_edit, viewGroup, false);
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
