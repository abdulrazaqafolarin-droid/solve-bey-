package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.NoConflictEditText;
import com.mathsolvenow.panda.ui.view.SubmitButton;
import com.mathsolvenow.panda.ui.view.TextFlexboxLayout;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogSolutionNoFeedbackBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final SubmitButton btnSubmit;

    @NonNull
    public final NoConflictEditText etFeedback;

    @NonNull
    public final TextView icClose;

    @NonNull
    public final ImageView icNo;

    @NonNull
    public final TextFlexboxLayout tflFeedback;

    @NonNull
    public final TextView tvTitle;

    public DialogSolutionNoFeedbackBinding(@NonNull LinearLayout linearLayout, @NonNull SubmitButton submitButton, @NonNull NoConflictEditText noConflictEditText, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextFlexboxLayout textFlexboxLayout, @NonNull TextView textView2) {
        this.a = linearLayout;
        this.btnSubmit = submitButton;
        this.etFeedback = noConflictEditText;
        this.icClose = textView;
        this.icNo = imageView;
        this.tflFeedback = textFlexboxLayout;
        this.tvTitle = textView2;
    }

    @NonNull
    public static DialogSolutionNoFeedbackBinding bind(@NonNull View view) {
        int i = R.id.btn_submit;
        SubmitButton submitButton = (SubmitButton) ViewBindings.findChildViewById(view, R.id.btn_submit);
        if (submitButton != null) {
            i = R.id.et_feedback;
            NoConflictEditText noConflictEditText = (NoConflictEditText) ViewBindings.findChildViewById(view, R.id.et_feedback);
            if (noConflictEditText != null) {
                i = R.id.ic_close;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.ic_close);
                if (textView != null) {
                    i = R.id.ic_no;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.ic_no);
                    if (imageView != null) {
                        i = R.id.tfl_feedback;
                        TextFlexboxLayout textFlexboxLayout = (TextFlexboxLayout) ViewBindings.findChildViewById(view, R.id.tfl_feedback);
                        if (textFlexboxLayout != null) {
                            i = R.id.tv_title;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.tv_title);
                            if (textView2 != null) {
                                return new DialogSolutionNoFeedbackBinding((LinearLayout) view, submitButton, noConflictEditText, textView, imageView, textFlexboxLayout, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogSolutionNoFeedbackBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogSolutionNoFeedbackBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_solution_no_feedback, viewGroup, false);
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
