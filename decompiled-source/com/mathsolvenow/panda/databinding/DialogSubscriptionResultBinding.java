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
public final class DialogSubscriptionResultBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final ShapeTextView btnOk;

    @NonNull
    public final AppCompatImageView ivClose;

    @NonNull
    public final AppCompatImageView ivResult;

    @NonNull
    public final AppCompatTextView tvDescription;

    @NonNull
    public final AppCompatTextView tvTitle;

    public DialogSubscriptionResultBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull ShapeTextView shapeTextView, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2) {
        this.a = shapeConstraintLayout;
        this.btnOk = shapeTextView;
        this.ivClose = appCompatImageView;
        this.ivResult = appCompatImageView2;
        this.tvDescription = appCompatTextView;
        this.tvTitle = appCompatTextView2;
    }

    @NonNull
    public static DialogSubscriptionResultBinding bind(@NonNull View view) {
        int i = R.id.btnOk;
        ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnOk);
        if (shapeTextViewFindChildViewById != null) {
            i = R.id.ivClose;
            AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivClose);
            if (appCompatImageViewFindChildViewById != null) {
                i = R.id.ivResult;
                AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.ivResult);
                if (appCompatImageViewFindChildViewById2 != null) {
                    i = R.id.tvDescription;
                    AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvDescription);
                    if (appCompatTextViewFindChildViewById != null) {
                        i = 2131363600;
                        AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, 2131363600);
                        if (appCompatTextViewFindChildViewById2 != null) {
                            return new DialogSubscriptionResultBinding((ShapeConstraintLayout) view, shapeTextViewFindChildViewById, appCompatImageViewFindChildViewById, appCompatImageViewFindChildViewById2, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogSubscriptionResultBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogSubscriptionResultBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_subscription_result, viewGroup, false);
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
