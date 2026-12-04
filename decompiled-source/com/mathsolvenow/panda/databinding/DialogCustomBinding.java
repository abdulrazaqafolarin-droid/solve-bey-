package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogCustomBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final AppCompatTextView actionButton;

    @NonNull
    public final TextView bottomText;

    @NonNull
    public final View closeButton;

    @NonNull
    public final TextView dialogContent;

    @NonNull
    public final TextView dialogTitle;

    @NonNull
    public final ImageView introImage;

    @NonNull
    public final ConstraintLayout layoutDialogReviewContent;

    public DialogCustomBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull TextView textView, @NonNull View view, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2) {
        this.a = constraintLayout;
        this.actionButton = appCompatTextView;
        this.bottomText = textView;
        this.closeButton = view;
        this.dialogContent = textView2;
        this.dialogTitle = textView3;
        this.introImage = imageView;
        this.layoutDialogReviewContent = constraintLayout2;
    }

    @NonNull
    public static DialogCustomBinding bind(@NonNull View view) {
        int i = R.id.actionButton;
        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.actionButton);
        if (appCompatTextViewFindChildViewById != null) {
            i = R.id.bottomText;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.bottomText);
            if (textView != null) {
                i = R.id.closeButton;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.closeButton);
                if (viewFindChildViewById != null) {
                    i = R.id.dialogContent;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.dialogContent);
                    if (textView2 != null) {
                        i = R.id.dialogTitle;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.dialogTitle);
                        if (textView3 != null) {
                            i = R.id.introImage;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.introImage);
                            if (imageView != null) {
                                i = R.id.layoutDialogReviewContent;
                                ConstraintLayout constraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutDialogReviewContent);
                                if (constraintLayoutFindChildViewById != null) {
                                    return new DialogCustomBinding((ConstraintLayout) view, appCompatTextViewFindChildViewById, textView, viewFindChildViewById, textView2, textView3, imageView, constraintLayoutFindChildViewById);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogCustomBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogCustomBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_custom, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
