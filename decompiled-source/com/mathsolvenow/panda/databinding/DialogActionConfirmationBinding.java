package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogActionConfirmationBinding implements ViewBinding {

    @NonNull
    public final ShapeLinearLayout a;

    @NonNull
    public final ShapeTextView continueButton;

    @NonNull
    public final AppCompatTextView exitButton;

    @NonNull
    public final AppCompatTextView message;

    @NonNull
    public final AppCompatTextView title;

    public DialogActionConfirmationBinding(@NonNull ShapeLinearLayout shapeLinearLayout, @NonNull ShapeTextView shapeTextView, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatTextView appCompatTextView3) {
        this.a = shapeLinearLayout;
        this.continueButton = shapeTextView;
        this.exitButton = appCompatTextView;
        this.message = appCompatTextView2;
        this.title = appCompatTextView3;
    }

    @NonNull
    public static DialogActionConfirmationBinding bind(@NonNull View view) {
        int i = R.id.continueButton;
        ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.continueButton);
        if (shapeTextViewFindChildViewById != null) {
            i = R.id.exitButton;
            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.exitButton);
            if (appCompatTextViewFindChildViewById != null) {
                i = 2131362959;
                AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, 2131362959);
                if (appCompatTextViewFindChildViewById2 != null) {
                    i = 2131363429;
                    AppCompatTextView appCompatTextViewFindChildViewById3 = ViewBindings.findChildViewById(view, 2131363429);
                    if (appCompatTextViewFindChildViewById3 != null) {
                        return new DialogActionConfirmationBinding((ShapeLinearLayout) view, shapeTextViewFindChildViewById, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2, appCompatTextViewFindChildViewById3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogActionConfirmationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogActionConfirmationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_action_confirmation, viewGroup, false);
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
