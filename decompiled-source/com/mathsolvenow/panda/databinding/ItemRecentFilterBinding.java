package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemRecentFilterBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final AppCompatImageView checked;

    @NonNull
    public final AppCompatTextView title;

    public ItemRecentFilterBinding(@NonNull LinearLayout linearLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatTextView appCompatTextView) {
        this.a = linearLayout;
        this.checked = appCompatImageView;
        this.title = appCompatTextView;
    }

    @NonNull
    public static ItemRecentFilterBinding bind(@NonNull View view) {
        int i = 2131362127;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, 2131362127);
        if (appCompatImageViewFindChildViewById != null) {
            i = 2131363429;
            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, 2131363429);
            if (appCompatTextViewFindChildViewById != null) {
                return new ItemRecentFilterBinding((LinearLayout) view, appCompatImageViewFindChildViewById, appCompatTextViewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemRecentFilterBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemRecentFilterBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_recent_filter, viewGroup, false);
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
