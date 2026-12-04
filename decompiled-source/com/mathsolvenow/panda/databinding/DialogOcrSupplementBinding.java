package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogOcrSupplementBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final TextView btnSkip;

    @NonNull
    public final ShapeTextView btnSolve;

    @NonNull
    public final AppCompatEditText etInstructions;

    @NonNull
    public final TextView tvSubtitle;

    @NonNull
    public final TextView tvTitle;

    public DialogOcrSupplementBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull TextView textView, @NonNull ShapeTextView shapeTextView, @NonNull AppCompatEditText appCompatEditText, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.a = shapeConstraintLayout;
        this.btnSkip = textView;
        this.btnSolve = shapeTextView;
        this.etInstructions = appCompatEditText;
        this.tvSubtitle = textView2;
        this.tvTitle = textView3;
    }

    @NonNull
    public static DialogOcrSupplementBinding bind(@NonNull View view) {
        int i = R.id.btn_skip;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.btn_skip);
        if (textView != null) {
            i = R.id.btn_solve;
            ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btn_solve);
            if (shapeTextViewFindChildViewById != null) {
                i = R.id.et_instructions;
                AppCompatEditText appCompatEditTextFindChildViewById = ViewBindings.findChildViewById(view, R.id.et_instructions);
                if (appCompatEditTextFindChildViewById != null) {
                    i = R.id.tv_subtitle;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.tv_subtitle);
                    if (textView2 != null) {
                        i = R.id.tv_title;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.tv_title);
                        if (textView3 != null) {
                            return new DialogOcrSupplementBinding((ShapeConstraintLayout) view, textView, shapeTextViewFindChildViewById, appCompatEditTextFindChildViewById, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogOcrSupplementBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogOcrSupplementBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_ocr_supplement, viewGroup, false);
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
