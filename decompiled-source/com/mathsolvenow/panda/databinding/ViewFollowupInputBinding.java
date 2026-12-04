package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.hjq.shape.view.ShapeEditText;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewFollowupInputBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final ShapeEditText followupEditText;

    @NonNull
    public final LottieAnimationView followupLottieView;

    public ViewFollowupInputBinding(@NonNull FrameLayout frameLayout, @NonNull ShapeEditText shapeEditText, @NonNull LottieAnimationView lottieAnimationView) {
        this.a = frameLayout;
        this.followupEditText = shapeEditText;
        this.followupLottieView = lottieAnimationView;
    }

    @NonNull
    public static ViewFollowupInputBinding bind(@NonNull View view) {
        int i = R.id.followupEditText;
        ShapeEditText shapeEditTextFindChildViewById = ViewBindings.findChildViewById(view, R.id.followupEditText);
        if (shapeEditTextFindChildViewById != null) {
            i = R.id.followupLottieView;
            LottieAnimationView lottieAnimationViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.followupLottieView);
            if (lottieAnimationViewFindChildViewById != null) {
                return new ViewFollowupInputBinding((FrameLayout) view, shapeEditTextFindChildViewById, lottieAnimationViewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewFollowupInputBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewFollowupInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_followup_input, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public FrameLayout getRoot() {
        return this.a;
    }
}
