package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogBudgetNoInternetBinding implements ViewBinding {

    @NonNull
    public final RelativeLayout a;

    @NonNull
    public final TextView button;

    @NonNull
    public final TextView closeButton;

    @NonNull
    public final TextView content;

    @NonNull
    public final TextView title;

    public DialogBudgetNoInternetBinding(@NonNull RelativeLayout relativeLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.a = relativeLayout;
        this.button = textView;
        this.closeButton = textView2;
        this.content = textView3;
        this.title = textView4;
    }

    @NonNull
    public static DialogBudgetNoInternetBinding bind(@NonNull View view) {
        int i = R.id.button;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.button);
        if (textView != null) {
            i = R.id.close_button;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.close_button);
            if (textView2 != null) {
                i = 2131362166;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, 2131362166);
                if (textView3 != null) {
                    i = 2131363429;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, 2131363429);
                    if (textView4 != null) {
                        return new DialogBudgetNoInternetBinding((RelativeLayout) view, textView, textView2, textView3, textView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogBudgetNoInternetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogBudgetNoInternetBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_budget_no_internet, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public RelativeLayout getRoot() {
        return this.a;
    }
}
