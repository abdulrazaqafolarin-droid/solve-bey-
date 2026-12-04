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
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogExitMultiPhotoBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final ShapeTextView btnContinue;

    @NonNull
    public final AppCompatTextView btnExit;

    @NonNull
    public final AppCompatTextView tvMessage;

    @NonNull
    public final AppCompatTextView tvTitle;

    public DialogExitMultiPhotoBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull ShapeTextView shapeTextView, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatTextView appCompatTextView3) {
        this.a = shapeConstraintLayout;
        this.btnContinue = shapeTextView;
        this.btnExit = appCompatTextView;
        this.tvMessage = appCompatTextView2;
        this.tvTitle = appCompatTextView3;
    }

    @NonNull
    public static DialogExitMultiPhotoBinding bind(@NonNull View view) {
        int i = R.id.btnContinue;
        ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnContinue);
        if (shapeTextViewFindChildViewById != null) {
            i = R.id.btnExit;
            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnExit);
            if (appCompatTextViewFindChildViewById != null) {
                i = R.id.tvMessage;
                AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvMessage);
                if (appCompatTextViewFindChildViewById2 != null) {
                    i = 2131363600;
                    AppCompatTextView appCompatTextViewFindChildViewById3 = ViewBindings.findChildViewById(view, 2131363600);
                    if (appCompatTextViewFindChildViewById3 != null) {
                        return new DialogExitMultiPhotoBinding((ShapeConstraintLayout) view, shapeTextViewFindChildViewById, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2, appCompatTextViewFindChildViewById3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogExitMultiPhotoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogExitMultiPhotoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_exit_multi_photo, viewGroup, false);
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
