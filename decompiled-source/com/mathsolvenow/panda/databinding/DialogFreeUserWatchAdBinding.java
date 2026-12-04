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
public final class DialogFreeUserWatchAdBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final AppCompatImageView ivClose;

    @NonNull
    public final View layoutClose;

    @NonNull
    public final ShapeTextView tvContinue;

    @NonNull
    public final AppCompatTextView tvTitle;

    public DialogFreeUserWatchAdBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull View view, @NonNull ShapeTextView shapeTextView, @NonNull AppCompatTextView appCompatTextView) {
        this.a = shapeConstraintLayout;
        this.ivClose = appCompatImageView;
        this.layoutClose = view;
        this.tvContinue = shapeTextView;
        this.tvTitle = appCompatTextView;
    }

    @NonNull
    public static DialogFreeUserWatchAdBinding bind(@NonNull View view) {
        int i = R.id.ivClose;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivClose);
        if (appCompatImageViewFindChildViewById != null) {
            i = R.id.layoutClose;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutClose);
            if (viewFindChildViewById != null) {
                i = R.id.tvContinue;
                ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvContinue);
                if (shapeTextViewFindChildViewById != null) {
                    i = 2131363600;
                    AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, 2131363600);
                    if (appCompatTextViewFindChildViewById != null) {
                        return new DialogFreeUserWatchAdBinding((ShapeConstraintLayout) view, appCompatImageViewFindChildViewById, viewFindChildViewById, shapeTextViewFindChildViewById, appCompatTextViewFindChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogFreeUserWatchAdBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogFreeUserWatchAdBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_free_user_watch_ad, viewGroup, false);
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
