package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewOnboardingMediaBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final LottieAnimationView animation;

    @NonNull
    public final LinearLayout captions;

    @NonNull
    public final AppCompatTextView subtitle;

    @NonNull
    public final AppCompatTextView title;

    @NonNull
    public final VideoView video;

    @NonNull
    public final FrameLayout viewport;

    public ViewOnboardingMediaBinding(@NonNull FrameLayout frameLayout, @NonNull LottieAnimationView lottieAnimationView, @NonNull LinearLayout linearLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull VideoView videoView, @NonNull FrameLayout frameLayout2) {
        this.a = frameLayout;
        this.animation = lottieAnimationView;
        this.captions = linearLayout;
        this.subtitle = appCompatTextView;
        this.title = appCompatTextView2;
        this.video = videoView;
        this.viewport = frameLayout2;
    }

    @NonNull
    public static ViewOnboardingMediaBinding bind(@NonNull View view) {
        int i = R.id.animation;
        LottieAnimationView lottieAnimationViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.animation);
        if (lottieAnimationViewFindChildViewById != null) {
            i = R.id.captions;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.captions);
            if (linearLayout != null) {
                i = R.id.subtitle;
                AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.subtitle);
                if (appCompatTextViewFindChildViewById != null) {
                    i = 2131363429;
                    AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, 2131363429);
                    if (appCompatTextViewFindChildViewById2 != null) {
                        i = R.id.video;
                        VideoView videoView = (VideoView) ViewBindings.findChildViewById(view, R.id.video);
                        if (videoView != null) {
                            i = R.id.viewport;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.viewport);
                            if (frameLayout != null) {
                                return new ViewOnboardingMediaBinding((FrameLayout) view, lottieAnimationViewFindChildViewById, linearLayout, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2, videoView, frameLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewOnboardingMediaBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewOnboardingMediaBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_onboarding_media, viewGroup, false);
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
