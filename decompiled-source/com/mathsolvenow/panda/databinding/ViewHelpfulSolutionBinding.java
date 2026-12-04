package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewHelpfulSolutionBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final LinearLayout btnNo;

    @NonNull
    public final LinearLayout btnYes;

    @NonNull
    public final LinearLayout llTellSolvely;

    @NonNull
    public final LinearLayout llThankYou;

    @NonNull
    public final TextView llThanksForYouFeddback;

    @NonNull
    public final LinearLayout llYesNoBtn;

    public ViewHelpfulSolutionBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull LinearLayout linearLayout4, @NonNull LinearLayout linearLayout5, @NonNull TextView textView, @NonNull LinearLayout linearLayout6) {
        this.a = linearLayout;
        this.btnNo = linearLayout2;
        this.btnYes = linearLayout3;
        this.llTellSolvely = linearLayout4;
        this.llThankYou = linearLayout5;
        this.llThanksForYouFeddback = textView;
        this.llYesNoBtn = linearLayout6;
    }

    @NonNull
    public static ViewHelpfulSolutionBinding bind(@NonNull View view) {
        int i = R.id.btn_no;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.btn_no);
        if (linearLayout != null) {
            i = R.id.btn_yes;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.btn_yes);
            if (linearLayout2 != null) {
                i = R.id.ll_tell_solvely;
                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.ll_tell_solvely);
                if (linearLayout3 != null) {
                    i = R.id.ll_thank_you;
                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.ll_thank_you);
                    if (linearLayout4 != null) {
                        i = R.id.ll_thanks_for_you_feddback;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.ll_thanks_for_you_feddback);
                        if (textView != null) {
                            i = R.id.ll_yes_no_btn;
                            LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.ll_yes_no_btn);
                            if (linearLayout5 != null) {
                                return new ViewHelpfulSolutionBinding((LinearLayout) view, linearLayout, linearLayout2, linearLayout3, linearLayout4, textView, linearLayout5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewHelpfulSolutionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewHelpfulSolutionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_helpful_solution, viewGroup, false);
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
