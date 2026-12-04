package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewMeMoreItemBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final View divider;

    @NonNull
    public final AppCompatImageView ivArrow;

    @NonNull
    public final AppCompatImageView ivIcon;

    @NonNull
    public final TextView tvRightText;

    @NonNull
    public final TextView tvText;

    public ViewMeMoreItemBinding(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.a = constraintLayout;
        this.divider = view;
        this.ivArrow = appCompatImageView;
        this.ivIcon = appCompatImageView2;
        this.tvRightText = textView;
        this.tvText = textView2;
    }

    @NonNull
    public static ViewMeMoreItemBinding bind(@NonNull View view) {
        int i = R.id.divider;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.divider);
        if (viewFindChildViewById != null) {
            i = R.id.ivArrow;
            AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivArrow);
            if (appCompatImageViewFindChildViewById != null) {
                i = 2131362502;
                AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, 2131362502);
                if (appCompatImageViewFindChildViewById2 != null) {
                    i = R.id.tvRightText;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.tvRightText);
                    if (textView != null) {
                        i = 2131363598;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, 2131363598);
                        if (textView2 != null) {
                            return new ViewMeMoreItemBinding((ConstraintLayout) view, viewFindChildViewById, appCompatImageViewFindChildViewById, appCompatImageViewFindChildViewById2, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewMeMoreItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewMeMoreItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_me_more_item, viewGroup, false);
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
