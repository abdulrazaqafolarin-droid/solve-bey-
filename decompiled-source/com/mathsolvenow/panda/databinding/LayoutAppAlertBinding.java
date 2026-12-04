package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class LayoutAppAlertBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final TextView close;

    @NonNull
    public final TextView content;

    @NonNull
    public final AppCompatImageView icon;

    @NonNull
    public final AppCompatTextView title;

    public LayoutAppAlertBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatTextView appCompatTextView) {
        this.a = linearLayout;
        this.close = textView;
        this.content = textView2;
        this.icon = appCompatImageView;
        this.title = appCompatTextView;
    }

    @NonNull
    public static LayoutAppAlertBinding bind(@NonNull View view) {
        int i = R.id.close;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.close);
        if (textView != null) {
            i = 2131362166;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, 2131362166);
            if (textView2 != null) {
                i = 2131362427;
                AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, 2131362427);
                if (appCompatImageViewFindChildViewById != null) {
                    i = 2131363429;
                    AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, 2131363429);
                    if (appCompatTextViewFindChildViewById != null) {
                        return new LayoutAppAlertBinding((LinearLayout) view, textView, textView2, appCompatImageViewFindChildViewById, appCompatTextViewFindChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutAppAlertBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutAppAlertBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_app_alert, viewGroup, false);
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
