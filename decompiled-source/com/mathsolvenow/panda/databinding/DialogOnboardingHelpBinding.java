package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogOnboardingHelpBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final ShapeTextView btnStart;

    @NonNull
    public final LottieAnimationView lottieView;

    @NonNull
    public final TextView tvContent;

    @NonNull
    public final TextView tvTitle;

    @NonNull
    public final View viewClose;

    public DialogOnboardingHelpBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull ShapeTextView shapeTextView, @NonNull LottieAnimationView lottieAnimationView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull View view) {
        this.a = shapeConstraintLayout;
        this.btnStart = shapeTextView;
        this.lottieView = lottieAnimationView;
        this.tvContent = textView;
        this.tvTitle = textView2;
        this.viewClose = view;
    }

    @NonNull
    public static DialogOnboardingHelpBinding bind(@NonNull View view) {
        int i = R.id.btnStart;
        ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnStart);
        if (shapeTextViewFindChildViewById != null) {
            i = R.id.lottieView;
            LottieAnimationView lottieAnimationViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.lottieView);
            if (lottieAnimationViewFindChildViewById != null) {
                i = R.id.tvContent;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.tvContent);
                if (textView != null) {
                    i = 2131363600;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, 2131363600);
                    if (textView2 != null) {
                        i = R.id.viewClose;
                        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.viewClose);
                        if (viewFindChildViewById != null) {
                            return new DialogOnboardingHelpBinding((ShapeConstraintLayout) view, shapeTextViewFindChildViewById, lottieAnimationViewFindChildViewById, textView, textView2, viewFindChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogOnboardingHelpBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogOnboardingHelpBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_onboarding_help, viewGroup, false);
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
