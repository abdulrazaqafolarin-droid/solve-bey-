package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogManageSubscriptionBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final AppCompatTextView btnCancel;

    @NonNull
    public final ShapeTextView btnPrimary;

    @NonNull
    public final ConstraintLayout cardInfo;

    @NonNull
    public final View divider;

    @NonNull
    public final AppCompatImageView ivClose;

    @NonNull
    public final AppCompatTextView tvDateLabel;

    @NonNull
    public final AppCompatTextView tvDateValue;

    @NonNull
    public final AppCompatTextView tvStatusLabel;

    @NonNull
    public final AppCompatTextView tvStatusValue;

    @NonNull
    public final AppCompatTextView tvTitle;

    public DialogManageSubscriptionBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull ShapeTextView shapeTextView, @NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatTextView appCompatTextView3, @NonNull AppCompatTextView appCompatTextView4, @NonNull AppCompatTextView appCompatTextView5, @NonNull AppCompatTextView appCompatTextView6) {
        this.a = shapeConstraintLayout;
        this.btnCancel = appCompatTextView;
        this.btnPrimary = shapeTextView;
        this.cardInfo = constraintLayout;
        this.divider = view;
        this.ivClose = appCompatImageView;
        this.tvDateLabel = appCompatTextView2;
        this.tvDateValue = appCompatTextView3;
        this.tvStatusLabel = appCompatTextView4;
        this.tvStatusValue = appCompatTextView5;
        this.tvTitle = appCompatTextView6;
    }

    @NonNull
    public static DialogManageSubscriptionBinding bind(@NonNull View view) {
        int i = R.id.btnCancel;
        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnCancel);
        if (appCompatTextViewFindChildViewById != null) {
            i = R.id.btnPrimary;
            ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnPrimary);
            if (shapeTextViewFindChildViewById != null) {
                i = R.id.cardInfo;
                ConstraintLayout constraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.cardInfo);
                if (constraintLayoutFindChildViewById != null) {
                    i = R.id.divider;
                    View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.divider);
                    if (viewFindChildViewById != null) {
                        i = R.id.ivClose;
                        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivClose);
                        if (appCompatImageViewFindChildViewById != null) {
                            i = R.id.tvDateLabel;
                            AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvDateLabel);
                            if (appCompatTextViewFindChildViewById2 != null) {
                                i = R.id.tvDateValue;
                                AppCompatTextView appCompatTextViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.tvDateValue);
                                if (appCompatTextViewFindChildViewById3 != null) {
                                    i = R.id.tvStatusLabel;
                                    AppCompatTextView appCompatTextViewFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.tvStatusLabel);
                                    if (appCompatTextViewFindChildViewById4 != null) {
                                        i = R.id.tvStatusValue;
                                        AppCompatTextView appCompatTextViewFindChildViewById5 = ViewBindings.findChildViewById(view, R.id.tvStatusValue);
                                        if (appCompatTextViewFindChildViewById5 != null) {
                                            i = 2131363600;
                                            AppCompatTextView appCompatTextViewFindChildViewById6 = ViewBindings.findChildViewById(view, 2131363600);
                                            if (appCompatTextViewFindChildViewById6 != null) {
                                                return new DialogManageSubscriptionBinding((ShapeConstraintLayout) view, appCompatTextViewFindChildViewById, shapeTextViewFindChildViewById, constraintLayoutFindChildViewById, viewFindChildViewById, appCompatImageViewFindChildViewById, appCompatTextViewFindChildViewById2, appCompatTextViewFindChildViewById3, appCompatTextViewFindChildViewById4, appCompatTextViewFindChildViewById5, appCompatTextViewFindChildViewById6);
                                            }
                                        }
                                    }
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
    public static DialogManageSubscriptionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogManageSubscriptionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_manage_subscription, viewGroup, false);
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
