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
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemAskUserBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final AppCompatTextView tvAskUserMsg;

    @NonNull
    public final AppCompatTextView tvAskUserName;

    @NonNull
    public final AppCompatImageView viewAskHead;

    public ItemAskUserBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatImageView appCompatImageView) {
        this.a = constraintLayout;
        this.tvAskUserMsg = appCompatTextView;
        this.tvAskUserName = appCompatTextView2;
        this.viewAskHead = appCompatImageView;
    }

    @NonNull
    public static ItemAskUserBinding bind(@NonNull View view) {
        int i = R.id.tvAskUserMsg;
        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvAskUserMsg);
        if (appCompatTextViewFindChildViewById != null) {
            i = R.id.tvAskUserName;
            AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvAskUserName);
            if (appCompatTextViewFindChildViewById2 != null) {
                i = R.id.viewAskHead;
                AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.viewAskHead);
                if (appCompatImageViewFindChildViewById != null) {
                    return new ItemAskUserBinding((ConstraintLayout) view, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2, appCompatImageViewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemAskUserBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemAskUserBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_ask_user, viewGroup, false);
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
