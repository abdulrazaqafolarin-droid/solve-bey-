package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogCancelSubscriptionBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final AppCompatTextView btnConfirmCancel;

    @NonNull
    public final ShapeTextView btnKeep;

    @NonNull
    public final AppCompatImageView ivClose;

    @NonNull
    public final AppCompatTextView tvMessage;

    @NonNull
    public final AppCompatTextView tvTitle;

    public DialogCancelSubscriptionBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull ShapeTextView shapeTextView, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatTextView appCompatTextView3) {
        this.a = shapeConstraintLayout;
        this.btnConfirmCancel = appCompatTextView;
        this.btnKeep = shapeTextView;
        this.ivClose = appCompatImageView;
        this.tvMessage = appCompatTextView2;
        this.tvTitle = appCompatTextView3;
    }

    @NonNull
    public static DialogCancelSubscriptionBinding bind(@NonNull View view) {
        int i = R.id.btnConfirmCancel;
        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnConfirmCancel);
        if (appCompatTextViewFindChildViewById != null) {
            i = R.id.btnKeep;
            ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnKeep);
            if (shapeTextViewFindChildViewById != null) {
                i = R.id.ivClose;
                AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivClose);
                if (appCompatImageViewFindChildViewById != null) {
                    i = R.id.tvMessage;
                    AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvMessage);
                    if (appCompatTextViewFindChildViewById2 != null) {
                        i = 2131363600;
                        AppCompatTextView appCompatTextViewFindChildViewById3 = ViewBindings.findChildViewById(view, 2131363600);
                        if (appCompatTextViewFindChildViewById3 != null) {
                            return new DialogCancelSubscriptionBinding((ShapeConstraintLayout) view, appCompatTextViewFindChildViewById, shapeTextViewFindChildViewById, appCompatImageViewFindChildViewById, appCompatTextViewFindChildViewById2, appCompatTextViewFindChildViewById3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogCancelSubscriptionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogCancelSubscriptionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_cancel_subscription, viewGroup, false);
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
